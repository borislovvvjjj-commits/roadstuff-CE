package net.killermapper.roadstuff;

import net.killermapper.roadstuff.blocks.ModBlocks;
import net.killermapper.roadstuff.items.ModItems;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = RoadStuff.MODID)
public final class Registration {
    @SubscribeEvent
    public static void blocks(RegistryEvent.Register<Block> event) {
        ModBlocks.create();
        for (Block block : ModBlocks.BLOCKS) {
            event.getRegistry().register(block);
        }
    }

    @SubscribeEvent
    public static void items(RegistryEvent.Register<Item> event) {
        ModItems.create();
        for (ItemBlock item : ModBlocks.ITEMS) {
            event.getRegistry().register(item);
        }
        event.getRegistry().registerAll(ModItems.bitumen, ModItems.ironPart, ModItems.paint);
        ModItems.registerOres();
    }
}
