package dev.bvengo.mineprevention;

import com.mojang.blaze3d.platform.InputConstants;
import dev.bvengo.mineprevention.config.Configs;
import dev.bvengo.mineprevention.ui.ConfigsScreen;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;

/** Client configuration and input behaviour shared by both loaders. */
public final class MinePreventionClientMod {
    public static final Configs CONFIGS = Configs.load();

    private static KeyMapping openConfigScreen;

    private MinePreventionClientMod() {
    }

    /** Creates the key mapping after the loader has registered its category. */
    public static KeyMapping createKeyMapping(KeyMapping.Category category) {
        openConfigScreen = new KeyMapping(
                MinePreventionMod.MOD_ID + ".key.open_settings",
                //? if >=26.3 {
                InputConstants.Type.KEYBOARD,
                //?} else {
                /*InputConstants.Type.KEYSYM,
                *///?}
                InputConstants.KEY_M,
                category);

        return openConfigScreen;
    }

    /** Refreshes the configured block rules once the client is ready. */
    public static void initialise() {
        CONFIGS.update();
        MinePreventionMod.LOGGER.info("Initialised the '{}' client!", MinePreventionMod.MOD_ID);
    }

    /** Consumes each key press once, opening the editor only when no screen is open. */
    public static void onEndTick(Minecraft client) {
        if (openConfigScreen == null) {
            return;
        }

        while (openConfigScreen.consumeClick()) {
            //? if >=26.2 {
            if (client.gui.screen() == null) {
                client.gui.setScreen(new ConfigsScreen());
            }
            //?} else {
            /*if (client.screen == null) {
                client.setScreen(new ConfigsScreen());
            }
            *///?}
        }
    }
}
