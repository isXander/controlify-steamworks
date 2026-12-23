package dev.isxander.steam.test;

import dev.isxander.steam.SteamApi;
import dev.isxander.steam.SteamApiLoader;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.ServiceLoader;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Never initialises Steam, which would tell a running client that a game has started. */
class SteamApiTest {
    private static final String BACKEND = System.getProperty("steam.test.backend");

    @Test
    void loadsLibraryAndResolvesEveryFunction() {
        List<SteamApiLoader> loaders = ServiceLoader.load(SteamApiLoader.class).stream()
                .map(ServiceLoader.Provider::get).toList();
        assertEquals(List.of(BACKEND), loaders.stream().map(SteamApiLoader::name).toList());

        // The first call binds all functions of the library
        SteamApi steam = loaders.get(0).create();
        boolean running = steam.SteamAPI_IsSteamRunning();
        System.out.println(BACKEND + " on Java " + Runtime.version().feature() + ": Steam running: " + running);
        assertEquals(running, steam.SteamAPI_IsSteamRunning());
    }
}
