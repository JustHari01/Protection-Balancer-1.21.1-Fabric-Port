package elocindev.protbalancer.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;

import elocindev.protbalancer.ProtBalancer;
import elocindev.protbalancer.math.FormulaParser;
import net.minecraft.entity.DamageUtil;

@Mixin(DamageUtil.class)
public class DamageUtilMixin {

    // Change the reduction before vanilla applies weapon enchantments such as Breach.
    @ModifyVariable(method = "getDamageLeft", at = @At("STORE"), index = 7)
    private static float armorReduction(float original, LivingEntity victim, float damage, DamageSource source, float armor, float armorToughness) {
        if (ProtBalancer.CONFIG == null) return original;
        String formula = ProtBalancer.CONFIG.armor_formula;

        if (ProtBalancer.CONFIG.enable_armor_formula && formula != null && !formula.isBlank() && formula.length() <= 512) {
            formula = formula.replace("DAMAGE", String.valueOf(damage));
            formula = formula.replace("ARMOR_TOUGHNESS", String.valueOf(armorToughness));
            formula = formula.replace("ARMOR", String.valueOf(armor));

            float reduction = (float) FormulaParser.evaluateFormula(formula);
            return Float.isFinite(reduction) ? reduction : original;
        }

        return original;
    }
  
    @ModifyReturnValue(method = "getInflictedDamage", at = @At("RETURN"))
    private static float getInflictedDamage(float original, float damage, float protection) {
        if (ProtBalancer.CONFIG == null) return original;
        String formula = ProtBalancer.CONFIG.protection_formula;

        if (ProtBalancer.CONFIG.enable_protection_formula && formula != null && !formula.isBlank() && formula.length() <= 512) {
            formula = formula.replace("DAMAGE", String.valueOf(damage));
            formula = formula.replace("PROTECTION", String.valueOf(protection));

            float result = (float) (damage * (1.0 - FormulaParser.evaluateFormula(formula)));
            return Float.isFinite(result) ? result : original;
        }
        
        return original;
    }
}
