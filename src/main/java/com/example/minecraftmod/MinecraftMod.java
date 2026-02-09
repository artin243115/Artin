package com.example.minecraftmod;

import com.example.minecraftmod.block.ModBlocks;
import com.example.minecraftmod.item.ModItems;
import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(MinecraftMod.MOD_ID)
public class MinecraftMod {
    public static final String MOD_ID = "minecraftmod";
    public static final Logger LOGGER = LogUtils.getLogger();

    public MinecraftMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);

        MinecraftForge.EVENT_BUS.register(this);
    }
}
