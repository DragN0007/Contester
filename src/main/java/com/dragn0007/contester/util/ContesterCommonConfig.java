package com.dragn0007.contester.util;

import net.minecraftforge.common.ForgeConfigSpec;

public class ContesterCommonConfig {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;

    static {
        BUILDER.push("General");
        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}
