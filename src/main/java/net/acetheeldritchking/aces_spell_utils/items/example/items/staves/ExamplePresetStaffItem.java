package net.acetheeldritchking.aces_spell_utils.items.example.items.staves;

import io.redspace.ironsspellbooks.item.ExtendedSwordItem;
import io.redspace.ironsspellbooks.registries.SpellRegistry;
import io.redspace.skillcasting.data.skill.SkillData;
import net.acetheeldritchking.aces_spell_utils.items.staves.ImbueableStaffItem;
import net.acetheeldritchking.aces_spell_utils.utils.ASRarities;

public class ExamplePresetStaffItem extends ImbueableStaffItem {
    public ExamplePresetStaffItem() {
        super(
                new Properties().stacksTo(1).fireResistant().rarity(ASRarities.COSMIC_RARITY_PROXY.getValue()).attributes(ExtendedSwordItem.createAttributes(ASStaffTier.EXAMPLE_STAFF)),
                new SkillData(SpellRegistry.BLACK_HOLE_SPELL, 6),
                new SkillData(SpellRegistry.STARFALL_SPELL, 10)
        );
    }

    /*public ExamplePresetStaffItem() {
        super(
                ItemPropertiesHelper.equipment(1).fireResistant().rarity(ASRarities.COSMIC_RARITY_PROXY.getValue()).attributes(ExtendedSwordItem.createAttributes(ASStaffTier.EXAMPLE_STAFF)),
                SpellDataRegistryHolder.of(
                        new SpellDataRegistryHolder(SpellRegistry.BLACK_HOLE_SPELL, 6),
                        new SpellDataRegistryHolder(SpellRegistry.STARFALL_SPELL, 10))
        );
    }*/
}
