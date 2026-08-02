package com.gammamod.mixin;

import com.gammamod.GammaMod;
import net.minecraft.client.OptionInstance;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(OptionInstance.class)
public class OptionInstanceMixin<T> {
    
    @Shadow @Final
    private Component caption;
    
    @Unique
    private boolean isGammaOption() {
        String captionString = this.caption.getString();
        String captionContent = this.caption.toString();
        
        // Проверяем по ключу перевода
        if (captionContent.contains("options.gamma") || captionContent.contains("Brightness")) {
            return true;
        }
        
        // Проверяем по переведенному тексту
        return captionString.equals("Brightness") ||
               captionString.equals("Яркость") ||
               captionString.equals("Яскравість") ||
               captionString.equals("Яркасць") ||
               captionString.equals("Жарықтық");
    }
    
    @Inject(method = "get", at = @At("RETURN"), cancellable = true)
    private void modifyGammaValue(CallbackInfoReturnable<T> cir) {
        if (isGammaOption() && GammaMod.isGammaEnabled()) {
            Object value = cir.getReturnValue();
            if (value instanceof Double) {
                double gamma = (Double) value;
                // Увеличиваем гамму в 100 раз (1.0 станет 100.0 = 10000%)
                cir.setReturnValue((T) (Object) (gamma * 100.0));
            }
        }
    }
}
