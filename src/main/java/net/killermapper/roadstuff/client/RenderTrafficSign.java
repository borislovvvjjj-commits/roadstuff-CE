package net.killermapper.roadstuff.client;

import net.killermapper.roadstuff.RoadStuff;
import net.killermapper.roadstuff.blocks.BlockMeta;
import net.killermapper.roadstuff.sign.BlockTrafficSign;
import net.killermapper.roadstuff.sign.SignTypes;
import net.killermapper.roadstuff.sign.TileEntityTrafficSign;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;

public class RenderTrafficSign extends TileEntitySpecialRenderer<TileEntityTrafficSign> {
    private static final ResourceLocation POST = texture("signpost");
    private static final ResourceLocation BASE = texture("signbase");
    private static final EnumFacing[] FRONT = {EnumFacing.SOUTH, EnumFacing.WEST, EnumFacing.NORTH, EnumFacing.EAST};

    private static ResourceLocation texture(String name) {
        return new ResourceLocation(RoadStuff.MODID, "textures/blocks/sign/" + name + ".png");
    }

    private static ResourceLocation face(int shape, int type) {
        if (type == 0 || !SignTypes.valid(shape, type)) {
            return BASE;
        }
        String folder = SignTypes.SHAPES[shape];
        return texture(folder + "/" + folder + type);
    }

    /** Misc signs have their own back sides, one per group of pictures. */
    private static ResourceLocation back(int shape, int type) {
        if (type == 0) {
            return BASE;
        }
        if (shape != 5) {
            return POST;
        }
        int group = type < 5 ? 1 : type <= 8 ? 2 : type <= 32 ? 3 : type <= 40 ? 4
                : type <= 45 ? 5 : type <= 47 ? 6 : type <= 50 ? 7 : 8;
        return texture("misc/misc" + group + "b");
    }

    @Override
    public void render(TileEntityTrafficSign sign, double x, double y, double z, float partialTicks,
            int destroyStage, float alpha) {
        IBlockState state = sign.getWorld().getBlockState(sign.getPos());
        if (!(state.getBlock() instanceof BlockTrafficSign)) {
            return;
        }
        int direction = sign.getDirection();
        int shape = SignTypes.valid(sign.getShape(), sign.getType()) ? sign.getShape() : 0;
        int type = sign.getType();

        GlStateManager.pushMatrix();
        GlStateManager.translate(x, y, z);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.enableAlpha();
        RenderHelper.enableStandardItemLighting();

        float postTop = SignTypes.isLow(shape, type) ? 0.5F : 1.0F;
        for (float[] box : SignBoxes.POSTS[direction]) {
            for (EnumFacing side : EnumFacing.VALUES) {
                quad(box, postTop, side, POST);
            }
        }
        if (state.getValue(BlockMeta.META) != 0) {
            EnumFacing front = FRONT[direction];
            ResourceLocation frontTexture = face(shape, type);
            ResourceLocation backTexture = back(shape, type);
            for (float[] box : SignBoxes.PLATES[direction][shape]) {
                for (EnumFacing side : EnumFacing.VALUES) {
                    ResourceLocation tex = side == front ? frontTexture
                            : side == front.getOpposite() ? backTexture : POST;
                    quad(box, box[4], side, tex);
                }
            }
        }
        GlStateManager.popMatrix();
    }

    /** One face of a box; texture coordinates follow the block position, upright as seen from outside. */
    private void quad(float[] b, float maxY, EnumFacing side, ResourceLocation texture) {
        float x0 = b[0], y0 = b[1], z0 = b[2], x1 = b[3], y1 = maxY, z1 = b[5];
        float[][] v;
        switch (side) {
            case DOWN:
                v = new float[][] {{x0, y0, z0}, {x1, y0, z0}, {x1, y0, z1}, {x0, y0, z1}};
                break;
            case UP:
                v = new float[][] {{x0, y1, z0}, {x0, y1, z1}, {x1, y1, z1}, {x1, y1, z0}};
                break;
            case NORTH:
                v = new float[][] {{x1, y1, z0}, {x1, y0, z0}, {x0, y0, z0}, {x0, y1, z0}};
                break;
            case SOUTH:
                v = new float[][] {{x0, y1, z1}, {x0, y0, z1}, {x1, y0, z1}, {x1, y1, z1}};
                break;
            case WEST:
                v = new float[][] {{x0, y1, z0}, {x0, y0, z0}, {x0, y0, z1}, {x0, y1, z1}};
                break;
            default:
                v = new float[][] {{x1, y1, z1}, {x1, y0, z1}, {x1, y0, z0}, {x1, y1, z0}};
                break;
        }
        bindTexture(texture);
        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder buffer = tessellator.getBuffer();
        buffer.begin(7, DefaultVertexFormats.POSITION_TEX_NORMAL);
        for (float[] p : v) {
            float u;
            float w;
            switch (side) {
                case NORTH:
                    u = 1 - p[0];
                    w = 1 - p[1];
                    break;
                case SOUTH:
                    u = p[0];
                    w = 1 - p[1];
                    break;
                case WEST:
                    u = p[2];
                    w = 1 - p[1];
                    break;
                case EAST:
                    u = 1 - p[2];
                    w = 1 - p[1];
                    break;
                default:
                    u = p[0];
                    w = p[2];
                    break;
            }
            buffer.pos(p[0], p[1], p[2]).tex(u, w)
                    .normal(side.getXOffset(), side.getYOffset(), side.getZOffset()).endVertex();
        }
        tessellator.draw();
    }
}
