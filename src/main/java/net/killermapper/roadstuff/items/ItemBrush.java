package net.killermapper.roadstuff.items;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;

/** Debug tool from the original mod. */
public class ItemBrush extends Item {
    @Override
    public EnumActionResult onItemUse(EntityPlayer player, World world, BlockPos pos, EnumHand hand,
            EnumFacing facing, float hitX, float hitY, float hitZ) {
        IBlockState state = world.getBlockState(pos);
        if (!world.isRemote) {
            player.sendMessage(new TextComponentString("[RoadStuff] ID " + state.getBlock().getRegistryName()));
            player.sendMessage(new TextComponentString("[RoadStuff] side " + facing));
            player.sendMessage(new TextComponentString("[RoadStuff] metadata " + state.getBlock().getMetaFromState(state)));
        }
        return state.getBlock().rotateBlock(world, pos, facing) ? EnumActionResult.SUCCESS : EnumActionResult.PASS;
    }

    @Override
    public void addInformation(ItemStack stack, @Nullable World world, List<String> tooltip, ITooltipFlag flag) {
        tooltip.add(TextFormatting.BOLD + "This is only for debugging!");
        tooltip.add("It has no craft or any use. Even for Bob Ross.");
    }
}
