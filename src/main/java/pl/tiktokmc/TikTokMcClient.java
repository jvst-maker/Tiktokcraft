package pl.tiktokmc;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

/**
 * Wejście moda (tylko klient). Rejestruje klawisz, który otwiera ekran z TikTokiem.
 *
 * Uwaga (MC 1.21.11): kategorie klawiszy to teraz obiekt KeyMapping.Category,
 * a ResourceLocation zmieniło nazwę na Identifier. Jeśli IDE podświetli to na czerwono,
 * sprawdź podpowiedzi dla KeyMapping.Category.
 */
public class TikTokMcClient implements ClientModInitializer {
    public static final String MOD_ID = "tiktokmc";

    private static KeyMapping openKey;

    @Override
    public void onInitializeClient() {
        KeyMapping.Category category =
                KeyMapping.Category.register(Identifier.fromNamespaceAndPath(MOD_ID, "main"));

        openKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.tiktokmc.open",
                InputConstants.KEY_K,
                category
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openKey.consumeClick()) {
                if (client.screen == null) {
                    client.setScreen(new TikTokScreen());
                }
            }
        });
    }
}
