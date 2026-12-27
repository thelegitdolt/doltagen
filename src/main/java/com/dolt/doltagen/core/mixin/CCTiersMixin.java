package com.dolt.doltagen.core.mixin;

import com.simibubi.create.AllItems;
import com.teamabnormals.caverns_and_chasms.core.other.CCTiers;
import com.teamabnormals.caverns_and_chasms.core.other.tags.CCBlockTags;
import net.minecraft.world.item.crafting.Ingredient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

import java.util.function.Supplier;

@Mixin(CCTiers.CCItemTiers.class)
public class CCTiersMixin {
    @ModifyArgs(method = "<clinit>", at = @At(value = "INVOKE", target = "Lcom/teamabnormals/blueprint/core/api/BlueprintItemTier;<init>(Lnet/minecraft/tags/TagKey;IFFILjava/util/function/Supplier;)V"))
    private static void sex(Args args) {
        if (args.get(0) == CCBlockTags.INCORRECT_FOR_COPPER_TOOL) {
            args.set(5, (Supplier<Ingredient>) () -> Ingredient.of(AllItems.COPPER_SHEET));
            args.set(2, 6.0f);
            args.set(4, 14);
        }
    }
}
