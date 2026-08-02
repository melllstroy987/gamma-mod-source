package com.gammamod.mixin;

import com.gammamod.GammaMod;
import net.minecraft.client.OptionInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(OptionInstance.class)
public class SimpleOptionGammaMixin {
    
    @Inject(method = "get", at = @At("RETURN"), cancellable = true)
    private void modifyGetValue(CallbackInfoReturnable<Object> cir) {
        if (GammaMod.isGammaEnabled() && cir.getReturnValue() instanceof Double) {
            // Если мод включен и это значение гаммы, возвращаем 10.0
            OptionInstance<?> option = (OptionInstance<?>) (Object) this;
            if (option.toString().contains("gamma")) {
                cir.setReturnValue(10.0);
            }
        }
    }
}
