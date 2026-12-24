package dev.isxander.steam.test;

import dev.isxander.steam.SteamApi;
import dev.isxander.steam.SteamApiLoader;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.ServiceLoader;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Never initialises Steam, which would tell a running client that a game has started. */
public abstract class SteamApiContract {
    private final String backend;

    protected SteamApiContract(String backend) {
        this.backend = backend;
    }

    @Test
    void loadsLibraryAndResolvesEveryFunction() {
        List<SteamApiLoader> loaders = ServiceLoader.load(SteamApiLoader.class).stream()
                .map(ServiceLoader.Provider::get).toList();
        assertEquals(List.of(backend), loaders.stream().map(SteamApiLoader::name).toList());

        // The first call binds all functions of the library
        SteamApi steam = loaders.get(0).create();
        assertEquals(steam.SteamAPI_IsSteamRunning(), steam.SteamAPI_IsSteamRunning());
    }
}
