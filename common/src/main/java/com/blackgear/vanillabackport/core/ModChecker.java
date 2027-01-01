package com.blackgear.vanillabackport.core;

import com.blackgear.platform.core.Environment;

public class ModChecker {
    public static final boolean BETTER_COMBAT = Environment.hasModLoaded("bettercombat");
    public static final boolean COMBATIFY = Environment.hasModLoaded("combatify");
    public static final boolean CAVERNS_AND_CHASMS = Environment.hasModLoaded("caverns_and_chasms");
    public static final boolean FRIENDS_AND_FOES = Environment.hasModLoaded("friendsandfoes");
    public static final boolean QUARK = Environment.hasModLoaded("quark");
    public static final boolean BACKPORTED_WOLVES = Environment.hasModLoaded("backported_wolves");
    public static final boolean TINY_TAKEOVER = Environment.hasModLoaded("tiny_takeover_backport");
    public static final boolean EVERY_COMPAT = Environment.hasModLoaded("everycomp");
}