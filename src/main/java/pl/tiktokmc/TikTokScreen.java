package pl.tiktokmc;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

/**
 * Pełnoekranowy ekran z przeglądarką. Cała logika Minecrafta jest tutaj,
 * a wszystko co dotyczy MCEF siedzi w {@link MCEFBridge}.
 *
 * Esc zamyka ekran (i zwalnia przeglądarkę). Reszta wejścia leci do strony.
 */
public class TikTokScreen extends Screen {
    private static final String START_URL = "https://www.tiktok.com/";

    private MCEFBridge browser;

    public TikTokScreen() {
        super(Component.translatable("screen.tiktokmc.title"));
    }

    @Override
    protected void init() {
        if (browser == null) {
            browser = new MCEFBridge(START_URL);
        }
        browser.resize(width, height);
    }

    @Override
    public void resize(int newWidth, int newHeight) {
        super.resize(newWidth, newHeight);
        if (browser != null) {
            browser.resize(newWidth, newHeight);
        }
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        graphics.fill(0, 0, width, height, 0xFF000000);

        if (browser != null && browser.isReady()) {
            browser.render(graphics, 0, 0, width, height);
        } else {
            String msg = browser == null ? "..." : browser.statusMessage();
            graphics.drawCenteredString(font, msg, width / 2, height / 2, 0xFFFFFFFF);
        }
    }

    // --- wejście: myszka ---------------------------------------------------

    @Override
    public void mouseMoved(double x, double y) {
        if (browser != null && browser.isReady()) browser.mouseMove(x, y);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (browser != null && browser.isReady()) {
            browser.mousePress(event.x(), event.y(), event.button());
            return true;
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        if (browser != null && browser.isReady()) {
            browser.mouseRelease(event.x(), event.y(), event.button());
            return true;
        }
        return super.mouseReleased(event);
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double dragX, double dragY) {
        if (browser != null && browser.isReady()) {
            browser.mouseMove(event.x(), event.y());
            return true;
        }
        return super.mouseDragged(event, dragX, dragY);
    }

    @Override
    public boolean mouseScrolled(double x, double y, double scrollX, double scrollY) {
        if (browser != null && browser.isReady()) {
            // TikTok przełącza filmiki kółkiem myszy
            browser.mouseWheel(x, y, scrollY);
            return true;
        }
        return super.mouseScrolled(x, y, scrollX, scrollY);
    }

    // --- wejście: klawiatura -----------------------------------------------

    @Override
    public boolean keyPressed(KeyEvent event) {
        // Esc zamyka ekran - obsługa domyślna z klasy Screen
        if (event.key() == GLFW.GLFW_KEY_ESCAPE) {
            return super.keyPressed(event);
        }
        if (browser != null && browser.isReady()) {
            browser.keyPress(event.key(), event.scancode(), event.modifiers());
            return true;
        }
        return super.keyPressed(event);
    }

    @Override
    public boolean keyReleased(KeyEvent event) {
        if (browser != null && browser.isReady()) {
            browser.keyRelease(event.key(), event.scancode(), event.modifiers());
            return true;
        }
        return super.keyReleased(event);
    }

    @Override
    public boolean charTyped(CharacterEvent event) {
        if (browser != null && browser.isReady()) {
            browser.charTyped((char) event.codepoint(), event.modifiers());
            return true;
        }
        return super.charTyped(event);
    }

    // --- sprzątanie --------------------------------------------------------

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void removed() {
        if (browser != null) {
            browser.close();
            browser = null;
        }
        super.removed();
    }
}
