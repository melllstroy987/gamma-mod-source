package com.gammamod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public class GammaMod implements ClientModInitializer {
    private static KeyMapping gammaToggleKey;
    private static GammaConfig config;
    
    public static boolean isGammaEnabled() {
        return config != null && config.isGammaEnabled();
    }

    @Override
    public void onInitializeClient() {
        // Инициализируем конфиг
        config = new GammaConfig();
        
        // Создаем категорию для клавиши
        KeyMapping.Category gammaCategory = new KeyMapping.Category(
            Identifier.fromNamespaceAndPath("gammamod", "gamma")
        );
        
        // Регистрация клавиши G
        gammaToggleKey = new KeyMapping(
            "key.gammamod.toggle",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_G,
            gammaCategory
        );
        
        // Регистрируем клавишу через Fabric API
        KeyMappingHelper.registerKeyMapping(gammaToggleKey);

        // Обработчик нажатия клавиши
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (gammaToggleKey.consumeClick()) {
                if (client.player != null) {
                    toggleGamma(client);
                }
            }
        });
    }

    private void toggleGamma(Minecraft client) {
        if (!isGammaEnabled()) {
            // Сохраняем оригинальную гамму
            double originalGamma = client.options.gamma().get();
            config.setSavedGamma(originalGamma);
            
            // Устанавливаем очень высокое значение гаммы (10.0 - максимум в 26.2)
            client.options.gamma().set(10.0);
            config.setGammaEnabled(true);
            
            // Сообщение в чат (для 26.2 пока нет способа вывести над хотбаром)
            if (client.player != null) {
                client.player.sendSystemMessage(
                    net.minecraft.network.chat.Component.literal("§aGamma Enabled")
                );
            }
        } else {
            // Возвращаем оригинальную гамму
            double savedGamma = config.getSavedGamma();
            client.options.gamma().set(savedGamma);
            config.setGammaEnabled(false);
            
            // Сообщение в чат
            if (client.player != null) {
                client.player.sendSystemMessage(
                    net.minecraft.network.chat.Component.literal("§cGamma Disabled")
                );
            }
        }
        
        // Принудительно сохраняем настройки
        client.options.save();
    }
}
