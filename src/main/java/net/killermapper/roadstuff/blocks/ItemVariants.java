package net.killermapper.roadstuff.blocks;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

/** ItemBlock with one name and tooltip per metadata variant. */
public class ItemVariants extends ItemBlock {
    private final String desc;
    private final String[] names;

    ItemVariants(Block block, String desc, String... names) {
        super(block);
        this.desc = desc;
        this.names = names;
        setMaxDamage(0);
        setHasSubtypes(true);
    }

    public int variants() {
        return names.length;
    }

    @Override
    public int getMetadata(int damage) {
        return damage;
    }

    @Override
    public String getTranslationKey(ItemStack stack) {
        int meta = stack.getMetadata();
        return super.getTranslationKey() + "." + names[meta >= 0 && meta < names.length ? meta : 0];
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void addInformation(ItemStack stack, @Nullable World world, List<String> tooltip, ITooltipFlag flag) {
        String key = desc + "." + stack.getMetadata();
        if (!desc.isEmpty() && I18n.hasKey(key)) {
            tooltip.add(I18n.format(key));
        }
    }
}
