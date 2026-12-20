package pl.tiktokmc;

import net.minecraft.client.gui.GuiGraphics;

/**
 * JEDYNE miejsce, które dotyka biblioteki MCEF Modern (net.dimaskama.mcef.api.*).
 *
 * Reszta moda (klawisz, ekran, przekazywanie wejścia) jest niezależna od MCEF,
 * więc jeśli API biblioteki się zmieni, poprawiasz tylko ten plik.
 *
 * STAN: szkielet. Metody są puste, bo nie mogłem sprawdzić dokładnych sygnatur
 * API MCEF Modern dla 1.21.11 (serwer Maven biblioteki był dla mnie niedostępny).
 * Wzorzec do skopiowania: testmod w repo https://github.com/DimasKama/mcef-modern
 * (katalog src/testmod). Z tego co udało się potwierdzić, klasy to
 * net.dimaskama.mcef.api.MCEFApi i net.dimaskama.mcef.api.MCEFBrowser, a przepływ jest taki:
 *
 *   1. Inicjalizacja MCEF jest asynchroniczna (przy pierwszym uruchomieniu pobiera Chromium,
 *      ok. 150-200 MB). Trzeba odpytywać o gotowość bez blokowania wątku renderowania
 *      i pokazywać postęp.
 *   2. Po inicjalizacji tworzysz przeglądarkę z adresem URL i od razu ustawiasz jej rozmiar.
 *   3. Co klatkę rysujesz teksturę przeglądarki na ekranie (blit).
 *   4. Zdarzenia myszki/klawiatury/kółka przekazujesz do przeglądarki.
 *   5. Na koniec zamykasz przeglądarkę (inaczej wycieka pamięć).
 *
 * Każda metoda poniżej odpowiada jednemu z tych punktów.
 */
public class MCEFBridge {
    private final String url;
    private String status = "TikTok MC: integracja z MCEF nie jest jeszcze podpięta (zobacz MCEFBridge.java)";

    public MCEFBridge(String url) {
        this.url = url;
        // TODO(1+2): odpal asynchroniczną inicjalizację MCEF, a gdy skończy -
        //            utwórz przeglądarkę dla `url` (i zapisz ją w polu klasy).
        //            W `status` ustawiaj tekst postępu, np. "Pobieranie Chromium 42%".
    }

    /** Czy przeglądarka istnieje i ma teksturę do narysowania. */
    public boolean isReady() {
        return false; // TODO: zwróć true, gdy przeglądarka jest utworzona
    }

    /** Tekst pokazywany na środku ekranu, dopóki isReady() == false. */
    public String statusMessage() {
        return status;
    }

    /** Rozmiar w pikselach GUI. Przy dużym UI scale możesz pomnożyć przez skalę okna dla ostrzejszego obrazu. */
    public void resize(int width, int height) {
        // TODO: browser.resize(width, height)
    }

    /** Rysuje aktualną klatkę przeglądarki w prostokącie (x, y, w, h). */
    public void render(GuiGraphics graphics, int x, int y, int w, int h) {
        // TODO(3): narysuj teksturę przeglądarki (blit). W MCEF Modern to tekstura/widok tekstury
        //          z blaze3d, a nie zwykłe Identifier - zobacz testmod.
    }

    // --- wejście -----------------------------------------------------------

    public void mouseMove(double x, double y) {
        // TODO(4)
    }

    public void mousePress(double x, double y, int button) {
        // TODO(4)
    }

    public void mouseRelease(double x, double y, int button) {
        // TODO(4)
    }

    public void mouseWheel(double x, double y, double delta) {
        // TODO(4): kółko myszy przełącza filmiki w TikToku
    }

    public void keyPress(int glfwKey, int scancode, int modifiers) {
        // TODO(4)
    }

    public void keyRelease(int glfwKey, int scancode, int modifiers) {
        // TODO(4)
    }

    public void charTyped(char c, int modifiers) {
        // TODO(4)
    }

    public void close() {
        // TODO(5): zamknij przeglądarkę i zwolnij zasoby
    }
}
