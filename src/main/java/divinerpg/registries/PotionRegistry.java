package divinerpg.registries;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.neoforged.neoforge.registries.*;

import static divinerpg.registries.DivineRegistries.POTIONS;
import static net.minecraft.world.effect.MobEffects.NAUSEA;

public class PotionRegistry {
    public static final DeferredHolder<Potion, Potion>
        TEA = POTIONS.register("tea", () -> new Potion("tea", new MobEffectInstance(MobEffectRegistry.FREEZE_REDUCTION, 1))),
        WARMTH = POTIONS.register("warmth", () -> new Potion("warmth", new MobEffectInstance(MobEffectRegistry.WARMTH, 1800))),
        LONG_WARMTH = POTIONS.register("long_warmth", () -> new Potion("warmth", new MobEffectInstance(MobEffectRegistry.WARMTH, 2500))),
        GROG = POTIONS.register("grog", () -> new Potion("grog", new MobEffectInstance(NAUSEA, 250)));
    public static void load() {}
}