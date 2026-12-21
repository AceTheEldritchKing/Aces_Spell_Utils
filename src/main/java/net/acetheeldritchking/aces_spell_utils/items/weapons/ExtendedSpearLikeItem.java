package net.acetheeldritchking.aces_spell_utils.items.weapons;

import io.redspace.ironslib.kinetic_weapon.AttackRange;
import io.redspace.ironslib.kinetic_weapon.KineticWeapon;
import io.redspace.ironslib.kinetic_weapon.UseEffects;
import io.redspace.ironslib.registry.IronsLibRegistries;
import io.redspace.ironsspellbooks.item.spell_containers.ImbuedContainer;
import io.redspace.ironsspellbooks.item.weapons.IronsWeaponTier;
import io.redspace.ironsspellbooks.registries.ComponentRegistry;
import io.redspace.skillcasting.data.skill.SkillData;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Tier;

import java.util.Optional;

public class ExtendedSpearLikeItem extends ASExtendedSwordItem {
    public ExtendedSpearLikeItem(Tier pTier,
                                 AttackRange spearRange,
                                 KineticWeapon kineticWeapon,
                                 Rarity rarity,
                                 IronsWeaponTier iTier,
                                 Optional<Holder<SoundEvent>> hitSound,
                                 Optional<Holder<SoundEvent>> attackSound) {
        super(pTier,
                new Item.Properties()
                        // Iron's Lib
                        .component(IronsLibRegistries.ComponentRegistry.ATTACK_RANGE.get(), spearRange)
                        .component(IronsLibRegistries.ComponentRegistry.KINETIC_WEAPON.get(), kineticWeapon)
                        .component(IronsLibRegistries.ComponentRegistry.USE_EFFECTS, new UseEffects(true, 1))
                        // MC
                        .rarity(rarity)
                        .fireResistant()
                        .stacksTo(1)
                        .attributes(ExtendedSpearLikeItem.createAttributes(iTier)));
    }

    // Preset Imbues
    public ExtendedSpearLikeItem(Tier pTier,
                                 AttackRange spearRange,
                                 KineticWeapon kineticWeapon,
                                 Rarity rarity,
                                 IronsWeaponTier iTier,
                                 Optional<Holder<SoundEvent>> hitSound,
                                 Optional<Holder<SoundEvent>> attackSound,
                                 SkillData... skills) {
        super(pTier,
                new Item.Properties()
                        // Iron's Lib
                        .component(IronsLibRegistries.ComponentRegistry.ATTACK_RANGE.get(), spearRange)
                        .component(IronsLibRegistries.ComponentRegistry.KINETIC_WEAPON.get(), kineticWeapon)
                        .component(IronsLibRegistries.ComponentRegistry.USE_EFFECTS, new UseEffects(true, 1))
                        // MC
                        .rarity(rarity)
                        .fireResistant()
                        .stacksTo(1)
                        .attributes(ExtendedSpearLikeItem.createAttributes(iTier))
                        .component(
                                ComponentRegistry.IMBUED_SPELL_CONTAINER,
                                ImbuedContainer.create(false, skills))
        );
    }

    // Imbueable w/o needing to have a skill attached to it
    public ExtendedSpearLikeItem(Tier pTier,
                                 AttackRange spearRange,
                                 KineticWeapon kineticWeapon,
                                 Rarity rarity,
                                 IronsWeaponTier iTier,
                                 Optional<Holder<SoundEvent>> hitSound,
                                 Optional<Holder<SoundEvent>> attackSound,
                                 int slots) {
        super(pTier,
                new Item.Properties()
                        // Iron's Lib
                        .component(IronsLibRegistries.ComponentRegistry.ATTACK_RANGE.get(), spearRange)
                        .component(IronsLibRegistries.ComponentRegistry.KINETIC_WEAPON.get(), kineticWeapon)
                        .component(IronsLibRegistries.ComponentRegistry.USE_EFFECTS, new UseEffects(true, 1))
                        // MC
                        .rarity(rarity)
                        .fireResistant()
                        .stacksTo(1)
                        .attributes(ExtendedSpearLikeItem.createAttributes(iTier))
                        .component(
                                ComponentRegistry.IMBUED_SPELL_CONTAINER,
                                ImbuedContainer.create(false, slots))
        );
    }

    // For Preset Imbues
    public static Properties imbued(Properties properties, SkillData... skills) {
        return properties.component(
                ComponentRegistry.IMBUED_SPELL_CONTAINER,
                ImbuedContainer.create(false, skills)
        );
    }

    // Imbueable w/o needing to have a skill attached to it
    public static Item.Properties imbuable(Item.Properties properties, int slots) {
        return properties.component(
                ComponentRegistry.IMBUED_SPELL_CONTAINER,
                ImbuedContainer.create(false, slots)
        );
    }
}
