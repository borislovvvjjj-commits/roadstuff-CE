package net.killermapper.roadstuff.items;

import net.killermapper.roadstuff.RoadStuff;
import net.killermapper.roadstuff.blocks.ModBlocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.oredict.OreDictionary;

public final class ModItems {
    public static ItemMulti bitumen;
    public static ItemMulti ironPart;
    public static Item paint;

    private ModItems() {
    }

    public static void create() {
        if (bitumen != null) {
            return;
        }
        bitumen = setup(new ItemMulti("itemBitumen", "itemLiquidBitumen"), "itembitumen", "bitumen");
        ironPart = setup(new ItemMulti("itemIronStick", "itemIronPlate"), "itemironpart", "ironPart");
        paint = setup(new ItemBrush(), "itempaint", "paint");
    }

    private static <T extends Item> T setup(T item, String registry, String key) {
        item.setRegistryName(RoadStuff.MODID, registry);
        item.setTranslationKey(key);
        item.setCreativeTab(RoadStuff.TAB);
        return item;
    }

    public static void registerOres() {
        OreDictionary.registerOre("dustBitumen", new ItemStack(bitumen, 1, 0));
        OreDictionary.registerOre("oreBitumen", new ItemStack(ModBlocks.bitumenOre));
        OreDictionary.registerOre("blockBitumen", new ItemStack(ModBlocks.bitumenBlock));
        OreDictionary.registerOre("stickIron", new ItemStack(ironPart, 1, 0));
        OreDictionary.registerOre("plateIron", new ItemStack(ironPart, 1, 1));
    }

    public static void addSmelting() {
        GameRegistry.addSmelting(new ItemStack(bitumen, 1, 0), new ItemStack(bitumen, 1, 1), 0.35F);
        GameRegistry.addSmelting(new ItemStack(ModBlocks.bitumenOre), new ItemStack(bitumen, 8, 0), 0.35F);
    }
}
