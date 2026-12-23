package dev.isxander.steam;

/// Creates a [SteamApi] backend. Discovered with [java.util.ServiceLoader].
public interface SteamApiLoader {
    /// The name of the backend: `ffm` (Java 25) or `jna` (Java 21).
    String name();

    /// Uses the app ID from the environment or `steam_appid.txt`.
    SteamApi create();

    /// Sets the `SteamAppId` and `SteamGameId` environment variables of the current process so that
    /// `steam_appid.txt` is not needed. Must be called before the first call to [SteamApi#SteamAPI_InitFlat].
    SteamApi create(int appId);
}
