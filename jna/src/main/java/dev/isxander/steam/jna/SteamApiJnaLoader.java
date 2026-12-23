package dev.isxander.steam.jna;

import dev.isxander.steam.SteamApi;
import dev.isxander.steam.SteamApiLoader;

public final class SteamApiJnaLoader implements SteamApiLoader {
    @Override
    public String name() {
        return "jna";
    }

    @Override
    public SteamApi create() {
        return new SteamApiJna();
    }

    @Override
    public SteamApi create(int appId) {
        return new SteamApiJna(appId);
    }
}
