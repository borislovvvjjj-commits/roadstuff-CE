package net.killermapper.roadstuff.items;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public class ItemMulti extends Item {
    private final String[] names;

    ItemMulti(String... names) {
        this.names = names;
        setHasSubtypes(true);
    }

    public int variants() {
        return names.length;
    }

    @Override
    public String getTranslationKey(ItemStack stack) {
        int meta = stack.getMetadata();
        return super.getTranslationKey() + "." + names[meta >= 0 && meta < names.length ? meta : 0];
    }

    @Override
    public void getSubItems(CreativeTabs tab, NonNullList<ItemStack> items) {
        if (isInCreativeTab(tab)) {
            for (int i = 0; i < names.length; i++) {
                items.add(new ItemStack(this, 1, i));
            }
        }
    }
}
