package net.killermapper.roadstuff;

import net.killermapper.roadstuff.blocks.ModBlocks;
import net.killermapper.roadstuff.items.ModItems;
import net.killermapper.roadstuff.sign.PacketSignType;
import net.killermapper.roadstuff.sign.TileEntityTrafficSign;
import net.killermapper.roadstuff.world.OreGeneration;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;

@Mod(modid = RoadStuff.MODID, name = "Road Stuff", version = "1.0.3-1.12.2", acceptedMinecraftVersions = "[1.12.2]")
public class RoadStuff {
    public static final String MODID = "roadstuff";

    @Mod.Instance(MODID)
    public static RoadStuff instance;

    @SidedProxy(clientSide = "net.killermapper.roadstuff.client.ClientProxy",
            serverSide = "net.killermapper.roadstuff.CommonProxy")
    public static CommonProxy proxy;

    public static SimpleNetworkWrapper network;
    public static boolean enableBitumen = true;
    public static boolean enableDebug = false;

    public static final CreativeTabs TAB = new CreativeTabs("RoadStuff") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ModBlocks.cone);
        }
    };

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        Configuration config = new Configuration(event.getSuggestedConfigurationFile());
        enableBitumen = config.get("general.OreGeneration", "Enables bitumen generation in the world", true).getBoolean(true);
        enableDebug = config.get("general.Debug", "Enables Debug Mode", false).getBoolean(false);
        if (config.hasChanged()) {
            config.save();
        }
        network = NetworkRegistry.INSTANCE.newSimpleChannel(MODID);
        network.registerMessage(PacketSignType.Handler.class, PacketSignType.class, 0, Side.SERVER);
        GameRegistry.registerWorldGenerator(new OreGeneration(), 0);
        GameRegistry.registerTileEntity(TileEntityTrafficSign.class, new ResourceLocation(MODID, "trafficsign"));
        proxy.preInit();
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        ModItems.addSmelting();
    }
}
