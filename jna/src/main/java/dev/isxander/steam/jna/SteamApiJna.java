package dev.isxander.steam.jna;

import com.sun.jna.Function;
import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.NativeLibrary;
import com.sun.jna.Platform;
import com.sun.jna.Pointer;
import com.sun.jna.WString;
import dev.isxander.steam.SteamApi;
import dev.isxander.steam.internal.SteamNatives;

import java.lang.ref.Reference;

public class SteamApiJna implements SteamApi {
    /// `typedef char SteamErrMsg[1024];`
    private static final long STEAM_ERR_MSG_SIZE = 1024;

    /// Uses the app ID from the environment or `steam_appid.txt`.
    public SteamApiJna() {
    }

    /// Sets the `SteamAppId` and `SteamGameId` environment variables of the current process so that
    /// `steam_appid.txt` is not needed. Must be constructed before the first call to [#SteamAPI_InitFlat].
    public SteamApiJna(int appId) {
        String id = Integer.toString(appId);
        setEnv("SteamAppId", id);
        setEnv("SteamGameId", id);
    }

    /// Steam natives, loaded on first use so environment variables can be set beforehand.
    private static final class Natives {
        static {
            if (Native.POINTER_SIZE != Long.BYTES) {
                throw new UnsupportedOperationException("The JNA backend requires a 64-bit JVM");
            }
            Native.register(Natives.class, NativeLibrary.getInstance(SteamNatives.extractLibrary().toString()));
        }

        /// `ESteamAPIInitResult SteamAPI_InitFlat(SteamErrMsg *pOutErrMsg);`
        static native int SteamAPI_InitFlat(long pOutErrMsg);

        /// `bool SteamAPI_IsSteamRunning()`. C's `bool` is one byte, but JNA's `boolean` is an `int`.
        static native byte SteamAPI_IsSteamRunning();
    }

    /// Java cannot change its own environment, so this calls `setenv` from libc,
    /// or `SetEnvironmentVariableW` from kernel32 on Windows.
    private static void setEnv(String name, String value) {
        boolean ok;
        if (Platform.isWindows()) {
            // BOOL SetEnvironmentVariableW(LPCWSTR lpName, LPCWSTR lpValue);
            ok = Function.getFunction("kernel32", "SetEnvironmentVariableW")
                    .invokeInt(new Object[]{new WString(name), new WString(value)}) != 0;
        } else {
            // int setenv(const char *name, const char *value, int overwrite);
            ok = NativeLibrary.getProcess().getFunction("setenv")
                    .invokeInt(new Object[]{name, value, 1}) == 0;
        }
        if (!ok) {
            throw new IllegalStateException("Failed to set environment variable " + name);
        }
    }

    @Override
    public int SteamAPI_InitFlat(String[] pOutErrMsg) {
        try {
            Memory errMsg = new Memory(STEAM_ERR_MSG_SIZE);
            try {
                errMsg.clear();
                int result = Natives.SteamAPI_InitFlat(Pointer.nativeValue(errMsg));
                if (pOutErrMsg != null && pOutErrMsg.length > 0) {
                    pOutErrMsg[0] = errMsg.getString(0, "UTF-8");
                }
                return result;
            } finally {
                Reference.reachabilityFence(errMsg);
            }
        } catch (Throwable t) {
            throw new RuntimeException("Failed to invoke SteamAPI_InitFlat", t);
        }
    }

    @Override
    public boolean SteamAPI_IsSteamRunning() {
        try {
            return Natives.SteamAPI_IsSteamRunning() != 0;
        } catch (Throwable t) {
            throw new RuntimeException("Failed to invoke SteamAPI_IsSteamRunning", t);
        }
    }
}
