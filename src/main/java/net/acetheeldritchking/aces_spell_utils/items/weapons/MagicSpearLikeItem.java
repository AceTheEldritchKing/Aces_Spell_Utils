package net.acetheeldritchking.aces_spell_utils.items.weapons;

import io.redspace.ironslib.kinetic_weapon.AttackRange;
import io.redspace.ironslib.kinetic_weapon.KineticWeapon;
import io.redspace.ironsspellbooks.item.spell_containers.ImbuedContainer;
import io.redspace.ironsspellbooks.item.weapons.IronsWeaponTier;
import io.redspace.ironsspellbooks.registries.ComponentRegistry;
import io.redspace.skillcasting.data.skill.SkillData;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Tier;

import java.util.Optional;

public class MagicSpearLikeItem extends ExtendedSpearLikeItem {
    public MagicSpearLikeItem(Tier pTier,
                              AttackRange spearRange,
                              KineticWeapon kineticWeapon,
                              Rarity rarity,
                              IronsWeaponTier iTier,
                              Optional<Holder<SoundEvent>> hitSound,
                              Optional<Holder<SoundEvent>> attackSound
    ) {
        super(
                pTier,
                spearRange,
                kineticWeapon,
                rarity,
                iTier,
                hitSound,
                attackSound
        );
    }

    public static Properties imbued(Properties properties, SkillData... skills)
    {
        return properties.component(
                ComponentRegistry.IMBUED_SPELL_CONTAINER,
                ImbuedContainer.create(false, skills));
    }
}
