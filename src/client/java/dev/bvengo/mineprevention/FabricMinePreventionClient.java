package dev.bvengo.mineprevention;

//? if fabric {
import dev.bvengo.mineprevention.config.ConfigParser;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

/** Registers Fabric client configuration and input hooks. */
public final class FabricMinePreventionClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ConfigParser.setConfigDirectory(FabricLoader.getInstance().getConfigDir());

        KeyMapping.Category category = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath(MinePreventionMod.MOD_ID, "category"));
        KeyMappingHelper.registerKeyMapping(MinePreventionClientMod.createKeyMapping(category));
        ClientTickEvents.END_CLIENT_TICK.register(MinePreventionClientMod::onEndTick);

        MinePreventionClientMod.initialise();
    }
}
//?}
