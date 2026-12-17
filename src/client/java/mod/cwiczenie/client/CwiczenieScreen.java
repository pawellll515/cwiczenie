package mod.cwiczenie.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class CwiczenieScreen extends Screen {

    public CwiczenieScreen() {
        super(Component.literal("Ćwiczenie"));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {

        int size = 200;

        int x = (this.width - size) / 2;
        int y = (this.height - size) / 2;

        graphics.fill(
            x,
            y,
            x + size,
            y + size,
            0x80000000
        );

        super.render(graphics, mouseX, mouseY, delta);
    }
}
