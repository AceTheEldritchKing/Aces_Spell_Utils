package net.acetheeldritchking.aces_spell_utils.items.example.items.weapons;

import io.redspace.ironsspellbooks.item.ExtendedSwordItem;
import io.redspace.ironsspellbooks.registries.SpellRegistry;
import io.redspace.skillcasting.data.skill.SkillData;
import net.acetheeldritchking.aces_spell_utils.items.weapons.ActiveAndPassiveAbilitySwordItem;
import net.acetheeldritchking.aces_spell_utils.utils.ASRarities;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;

public class ExampleAPMagicSwordItem extends ActiveAndPassiveAbilitySwordItem {
    public ExampleAPMagicSwordItem() {
        super(
                ASWeaponTiers.EXAMPLE_AP_MAGIC_SWORD,
                new Item.Properties().stacksTo(1).fireResistant().rarity(ASRarities.SCULK_RARITY_PROXY.getValue()).attributes(ExtendedSwordItem.createAttributes(ASWeaponTiers.EXAMPLE_AP_MAGIC_SWORD)),
                new SkillData(SpellRegistry.TELEKINESIS_SPELL, 10),
                new SkillData(SpellRegistry.ABYSSAL_SHROUD_SPELL, 10)
        );
    }
    /*public ExampleAPMagicSwordItem() {
        super(
                ASWeaponTiers.EXAMPLE_AP_MAGIC_SWORD,
                new Item.Properties().stacksTo(1).fireResistant().rarity(ASRarities.SCULK_RARITY_PROXY.getValue()).attributes(ExtendedSwordItem.createAttributes(ASWeaponTiers.EXAMPLE_AP_MAGIC_SWORD)),
                SpellDataRegistryHolder.of(
                        new SpellDataRegistryHolder(SpellRegistry.TELEKINESIS_SPELL, 10),
                        new SpellDataRegistryHolder(SpellRegistry.ABYSSAL_SHROUD_SPELL, 10))
        );
    }*/

    @Override
    public int getPassiveCooldownTicks() {
        return 10 * 20;
    }

    @Override
    public int getActiveCooldownTicks() {
        return 10 * 20;
    }
}
