package dev.bvengo.mineprevention;

//? if neoforge {
/*import dev.bvengo.mineprevention.config.ConfigParser;
import dev.bvengo.mineprevention.ui.ConfigsScreen;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;

// Registers NeoForge client configuration and input hooks.
@Mod(value = MinePreventionMod.MOD_ID, dist = Dist.CLIENT)
public final class NeoForgeMinePreventionClient {
    public NeoForgeMinePreventionClient(IEventBus modEventBus, ModContainer container) {
        ConfigParser.setConfigDirectory(FMLPaths.CONFIGDIR.get());
        container.registerExtensionPoint(IConfigScreenFactory.class,
                (IConfigScreenFactory) (mod, parent) -> new ConfigsScreen());

        modEventBus.addListener(this::registerKeyMappings);
        modEventBus.addListener(this::onClientSetup);
        NeoForge.EVENT_BUS.addListener(this::onClientTick);
    }

    private void registerKeyMappings(RegisterKeyMappingsEvent event) {
        KeyMapping.Category category = new KeyMapping.Category(
                Identifier.fromNamespaceAndPath(MinePreventionMod.MOD_ID, "category"));
        event.registerCategory(category);
        event.register(MinePreventionClientMod.createKeyMapping(category));
    }

    private void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(MinePreventionClientMod::initialise);
    }

    private void onClientTick(ClientTickEvent.Post event) {
        MinePreventionClientMod.onEndTick(Minecraft.getInstance());
    }
}
*///?}
