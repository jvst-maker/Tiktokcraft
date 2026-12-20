# TikTok MC (Fabric, Minecraft 1.21.11)

Mod kliencki: klawisz **K** otwiera pełnoekranową przeglądarkę Chromium (przez bibliotekę
MCEF Modern) załadowaną na tiktok.com. Esc zamyka. Kółko myszy przewija filmiki.

## Struktura

- `TikTokMcClient` - wejście moda i klawisz.
- `TikTokScreen` - ekran Minecrafta, przekazuje mysz/klawiaturę do przeglądarki.
- `MCEFBridge` - cienka warstwa do MCEF Modern. **Tu są jeszcze puste metody (TODO).**

## Budowanie

Wymagane: JDK 21 i Gradle (albo IntelliJ z wtyczką Minecraft Development).

1. W `gradle.properties` wpisz `mcef_modern_version` (wersja dla 1.21.11 z Modrinth).
2. Wygeneruj wrapper: `gradle wrapper --gradle-version 9.2.1`
3. Uruchom grę deweloperską: `./gradlew runClient`
4. Zbuduj jar: `./gradlew build` (wynik w `build/libs/`).

Do zwykłej gry potrzebujesz w folderze `mods`: Fabric API, MCEF Modern i ten mod.
Przy pierwszym uruchomieniu MCEF pobierze Chromium (ok. 150-200 MB).
