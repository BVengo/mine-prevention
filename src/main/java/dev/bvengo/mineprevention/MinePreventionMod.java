package dev.bvengo.mineprevention;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Common mod identity, safe to load on a dedicated server. */
public final class MinePreventionMod {
    public static final String MOD_ID = "mineprevention";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private MinePreventionMod() {
    }
}
