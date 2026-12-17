
package mod.cwiczenie.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public class CwiczenieClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {

            dispatcher.register(
                ClientCommandManager.literal("ćwiczenie")
                    .executes(context -> {

                        Minecraft.getInstance().player.displayClientMessage(
                            Component.literal("otworzGui();"),
                            false
                        );

                        return 1;
                    })
            );

        });
    }
    
    private void otworzGui() {
    System.out.println("Otwieranie GUI!");
    }
}
