package net.killermapper.roadstuff.client;

import net.killermapper.roadstuff.CommonProxy;
import net.killermapper.roadstuff.RoadStuff;
import net.killermapper.roadstuff.blocks.ItemVariants;
import net.killermapper.roadstuff.blocks.ModBlocks;
import net.killermapper.roadstuff.items.ItemMulti;
import net.killermapper.roadstuff.items.ModItems;
import net.killermapper.roadstuff.sign.TileEntityTrafficSign;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class ClientProxy extends CommonProxy {
    @Override
    public void preInit() {
        MinecraftForge.EVENT_BUS.register(this);
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityTrafficSign.class, new RenderTrafficSign());
    }

    @Override
    public void openSignGui(TileEntityTrafficSign tile) {
        Minecraft.getMinecraft().displayGuiScreen(new GuiTrafficSign(tile));
    }

    @SubscribeEvent
    public void models(ModelRegistryEvent event) {
        for (ItemBlock item : ModBlocks.ITEMS) {
            // Double slabs are not obtainable normally and reuse the half slab models.
            String name = item.getRegistryName().getPath().replaceFirst("^doubleslab", "singleslab");
            int variants = item instanceof ItemVariants ? ((ItemVariants) item).variants() : 1;
            for (int i = 0; i < variants; i++) {
                model(item, i, name);
            }
        }
        multi(ModItems.bitumen);
        multi(ModItems.ironPart);
        model(ModItems.paint, 0, "itempaint");
    }

    private static void multi(ItemMulti item) {
        for (int i = 0; i < item.variants(); i++) {
            model(item, i, item.getRegistryName().getPath());
        }
    }

    private static void model(Item item, int meta, String name) {
        ModelLoader.setCustomModelResourceLocation(item, meta,
                new ModelResourceLocation(new ResourceLocation(RoadStuff.MODID, name + "_" + meta), "inventory"));
    }
}
