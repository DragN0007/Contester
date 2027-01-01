package com.dragn0007.contester;

import com.dragn0007.contester.util.ContesterCommonConfig;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(Contester.MODID)
public class Contester {
    public static final String MODID = "contester";
    public Contester() {
        IEventBus eventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, ContesterCommonConfig.SPEC, MODID + "-common.toml");
        MinecraftForge.EVENT_BUS.register(this);
    }
}