package com.example.minecraftmod.block;

import com.example.minecraftmod.MinecraftMod;
import com.example.minecraftmod.item.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, MinecraftMod.MOD_ID);

    // Custom Blocks
    public static final RegistryObject<Block> RUBY_BLOCK = BLOCKS.register("ruby_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(Blocks.DIAMOND_BLOCK.defaultMapColor())
                    .strength(5.0f, 6.0f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.METAL)));

    public static final RegistryObject<Block> RUBY_ORE = BLOCKS.register("ruby_ore",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(Blocks.DEEPSLATE.defaultMapColor())
                    .strength(4.5f, 5.0f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.DEEPSLATE)));

    public static final RegistryObject<Block> DEEPSLATE_RUBY_ORE = BLOCKS.register("deepslate_ruby_ore",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(Blocks.DEEPSLATE.defaultMapColor())
                    .strength(5.0f, 6.0f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.DEEPSLATE)));

    public static final RegistryObject<Block> RUBY_STAIRS = BLOCKS.register("ruby_stairs",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(Blocks.DIAMOND_BLOCK.defaultMapColor())
                    .strength(5.0f, 6.0f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.METAL)));

    public static final RegistryObject<Block> RUBY_SLAB = BLOCKS.register("ruby_slab",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(Blocks.DIAMOND_BLOCK.defaultMapColor())
                    .strength(5.0f, 6.0f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.METAL)));

    public static final RegistryObject<Block> RUBY_WALL = BLOCKS.register("ruby_wall",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(Blocks.DIAMOND_BLOCK.defaultMapColor())
                    .strength(5.0f, 6.0f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.METAL)));

    // Register Block Items
    public static void registerBlockItems(IEventBus eventBus) {
        ModItems.ITEMS.register("ruby_block",
                () -> new BlockItem(RUBY_BLOCK.get(), new Item.Properties()));
        ModItems.ITEMS.register("ruby_ore",
                () -> new BlockItem(RUBY_ORE.get(), new Item.Properties()));
        ModItems.ITEMS.register("deepslate_ruby_ore",
                () -> new BlockItem(DEEPSLATE_RUBY_ORE.get(), new Item.Properties()));
        ModItems.ITEMS.register("ruby_stairs",
                () -> new BlockItem(RUBY_STAIRS.get(), new Item.Properties()));
        ModItems.ITEMS.register("ruby_slab",
                () -> new BlockItem(RUBY_SLAB.get(), new Item.Properties()));
        ModItems.ITEMS.register("ruby_wall",
                () -> new BlockItem(RUBY_WALL.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
        registerBlockItems(eventBus);
    }
}
