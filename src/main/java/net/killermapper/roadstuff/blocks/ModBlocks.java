package net.killermapper.roadstuff.blocks;

import java.util.ArrayList;
import java.util.List;
import net.killermapper.roadstuff.RoadStuff;
import net.killermapper.roadstuff.sign.BlockTrafficSign;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public final class ModBlocks {
    /** All blocks in registration order. */
    public static final List<Block> BLOCKS = new ArrayList<>();
    /** Item forms; double slabs have one too, but it is hidden from the creative tab. */
    public static final List<ItemBlock> ITEMS = new ArrayList<>();

    public static Block bitumenOre;
    public static Block bitumenBlock;
    public static Block cone;
    public static Block trafficSign;
    public static Block reflector;

    private ModBlocks() {
    }

    public static void create() {
        if (!BLOCKS.isEmpty()) {
            return;
        }
        GeneratedBlocks.create();

        bitumenOre = add(new BlockBitumenOre(), "bitumenore", "bitumenOre", 1.5F, 10.0F, 0);
        item(new ItemBlock(bitumenOre));
        bitumenBlock = add(new BlockPlain(), "bitumenblock", "bitumenBlock", 1.0F, 5.0F, 0);
        item(new ItemBlock(bitumenBlock));
        cone = add(new BlockCone(), "cone", "cone", 1.0F, 1.0F, 0);
        item(new ItemVariants(cone, "", "cone01", "cone02", "cone03"));
        trafficSign = add(new BlockTrafficSign(), "trafficsign", "trafficSign", 1.0F, 1.0F, 1);
        item(new ItemVariants(trafficSign, "", "signpost", "sign"));
        reflector = add(new BlockReflector(), "reflector", "reflector", 1.0F, 1.0F, 0);
        item(new ItemVariants(reflector, "", "whitereflector", "yellowreflector",
                "illuminatedwhitereflector", "illuminatedyellowreflector"));
    }

    static void road(String registry, String key, String desc, String[] names, int[][] placement) {
        Block block = add(new BlockRoad(names.length, placement), registry, key, 1.0F, 5.0F, 1);
        item(new ItemVariants(block, desc, names));
    }

    static void slab(String single, String dbl, String key, String desc, String[] names, int[][] rotation) {
        BlockRoadSlab half = add(new BlockRoadSlab(false, names.length, rotation), single, key, 1.0F, 5.0F, 1);
        BlockRoadSlab full = add(new BlockRoadSlab(true, names.length, rotation), dbl, key, 1.0F, 5.0F, 1);
        half.pair(half, full);
        full.pair(half, full);
        item(new ItemRoadSlab(half, desc, names));
        item(new ItemVariants(full, desc, names));
    }

    private static <T extends Block> T add(T block, String registry, String key,
            float hardness, float resistance, int harvestLevel) {
        block.setRegistryName(RoadStuff.MODID, registry);
        block.setTranslationKey(key);
        block.setHardness(hardness);
        block.setResistance(resistance);
        block.setHarvestLevel("pickaxe", harvestLevel);
        if (!registry.startsWith("doubleslab")) {
            block.setCreativeTab(RoadStuff.TAB);
        }
        BLOCKS.add(block);
        return block;
    }

    private static void item(ItemBlock item) {
        item.setRegistryName(item.getBlock().getRegistryName());
        ITEMS.add(item);
    }
}
