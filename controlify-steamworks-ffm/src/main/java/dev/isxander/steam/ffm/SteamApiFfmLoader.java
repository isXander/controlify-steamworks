package dev.isxander.steam.ffm;

import dev.isxander.steam.SteamApi;
import dev.isxander.steam.SteamApiLoader;

public final class SteamApiFfmLoader implements SteamApiLoader {
    @Override
    public String name() {
        return "ffm";
    }

    @Override
    public SteamApi create() {
        return new SteamApiFfm();
    }

    @Override
    public SteamApi create(int appId) {
        return new SteamApiFfm(appId);
    }
}
