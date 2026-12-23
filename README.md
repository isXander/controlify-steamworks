# Controlify Steamworks

*Steamworks API bindings intended for [Controlify](https://github.com/isXander/Controlify)*

| Artifact (`dev.isxander.steam:`) | Contents |
| --- | --- |
| `controlify-steamworks-api` | `SteamApi`, `SteamApiLoader` and the Steam natives. Java 21. |
| `controlify-steamworks` | `SteamApiFfm`, using the Foreign Function & Memory API. Java 25. |
| `controlify-steamworks-jna` | `SteamApiJna`, using JNA 5.14.0 or later, which Minecraft provides. Java 21. |

Both backends depend on the API artifact, so include it as well when bundling one of them.
Construct a backend directly, or find it by name (`ffm` or `jna`) with `ServiceLoader<SteamApiLoader>`.

`./gradlew :tests:check` tests JNA on Java 21 and FFM on Java 25. It does not initialise Steam.
