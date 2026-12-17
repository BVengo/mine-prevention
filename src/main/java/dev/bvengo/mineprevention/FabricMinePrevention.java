package dev.bvengo.mineprevention;

//? if fabric {
import net.fabricmc.api.ModInitializer;

/** Fabric common entry point. */
public final class FabricMinePrevention implements ModInitializer {
    @Override
    public void onInitialize() {
        MinePreventionMod.LOGGER.info("Initialised the '{}' mod!", MinePreventionMod.MOD_ID);
    }
}
//?}
