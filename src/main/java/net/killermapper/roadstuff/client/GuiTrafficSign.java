package net.killermapper.roadstuff.client;

import net.killermapper.roadstuff.RoadStuff;
import net.killermapper.roadstuff.sign.PacketSignType;
import net.killermapper.roadstuff.sign.SignTypes;
import net.killermapper.roadstuff.sign.TileEntityTrafficSign;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.ResourceLocation;

public class GuiTrafficSign extends GuiScreen {
    private static final ResourceLocation ICONS = new ResourceLocation(RoadStuff.MODID, "textures/gui/signconfig.png");
    private final TileEntityTrafficSign sign;
    private int shape;
    private int type;

    public GuiTrafficSign(TileEntityTrafficSign sign) {
        this.sign = sign;
        boolean valid = SignTypes.valid(sign.getShape(), sign.getType());
        this.shape = valid ? sign.getShape() : 0;
        this.type = valid ? sign.getType() : 0;
    }

    @Override
    public void initGui() {
        buttonList.clear();
        buttonList.add(new GuiButton(0, width / 2 - 20, height / 2 + 80, 40, 20, I18n.format("gui.trafficsign.done")));
        buttonList.add(new GuiButton(1, width / 2 - 84, height / 2 - 82, 20, 20, "<"));
        buttonList.add(new GuiButton(2, width / 2 + 64, height / 2 - 82, 20, 20, ">"));
        buttonList.add(new GuiButton(3, width / 2 - 100, height / 2, 20, 20, "<<"));
        buttonList.add(new GuiButton(4, width / 2 + 85, height / 2, 20, 20, ">>"));
        buttonList.add(new GuiButton(5, width / 2 - 75, height / 2, 20, 20, "<"));
        buttonList.add(new GuiButton(6, width / 2 + 60, height / 2, 20, 20, ">"));
        buttonList.add(new GuiButton(7, width / 2 + 100, height / 2 + 84, 40, 20, "Reset"));
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        mc.getTextureManager().bindTexture(ICONS);
        drawTexturedModalRect(width / 2 - 100, height / 2 + 84, 16, 0, 39, 21);
        drawTexturedModalRect(width / 2 - 16, height / 2 - 88, shape * 32 + 64, 0, 32, 32);

        String folder = SignTypes.SHAPES[shape];
        mc.getTextureManager().bindTexture(new ResourceLocation(RoadStuff.MODID,
                "textures/blocks/sign/" + folder + "/" + folder + type + ".png"));
        drawScaledCustomSizeModalRect(width / 2 - 48, height / 2 - 32, 0, 0, 1, 1, 100, 100, 1, 1);

        drawCenteredString(fontRenderer, I18n.format("gui.trafficsign.title"), width / 2, height / 2 - 114, 0xFFFFFF);
        drawCenteredString(fontRenderer, I18n.format("gui.trafficsign.shape") + " : " + shape, width / 2, height / 2 - 100, 0xFFFFFF);
        drawCenteredString(fontRenderer, I18n.format("gui.trafficsign.type") + " : " + type, width / 2, height / 2 - 50, 0xFFFFFF);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    protected void actionPerformed(GuiButton button) {
        switch (button.id) {
            case 0:
                RoadStuff.network.sendToServer(new PacketSignType(shape, type, sign.getPos()));
                mc.displayGuiScreen(null);
                return;
            case 1:
                shape = (shape + SignTypes.SHAPES.length - 1) % SignTypes.SHAPES.length;
                type = 0;
                break;
            case 2:
                shape = (shape + 1) % SignTypes.SHAPES.length;
                type = 0;
                break;
            case 3:
                type -= 10;
                break;
            case 4:
                type += 10;
                break;
            case 5:
                type--;
                break;
            case 6:
                type++;
                break;
            default:
                type = 0;
                break;
        }
        if (type < 0) {
            type = SignTypes.count(shape) - 1;
        } else if (type >= SignTypes.count(shape)) {
            type = 0;
        }
    }
}
