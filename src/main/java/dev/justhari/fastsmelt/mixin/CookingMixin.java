package dev.justhari.fastsmelt.mixin;

import dev.justhari.fastsmelt.Times;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.*;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractCookingRecipe.class)
abstract class CookingMixin {
    @Shadow @Final protected RecipeType<?> type;
    @Shadow @Final protected ResourceLocation id;

    @Inject(method="getCookingTime", at=@At("HEAD"), cancellable=true)
    private void fastsmelt$time(CallbackInfoReturnable<Integer> result) {
        if (!id.getNamespace().equals("minecraft") && !Times.modded) return;
        int ticks = Times.get(type);
        if (ticks > 0) result.setReturnValue(ticks);
    }
}
