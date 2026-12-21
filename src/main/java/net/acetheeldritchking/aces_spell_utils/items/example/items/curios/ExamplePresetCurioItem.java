package net.acetheeldritchking.aces_spell_utils.items.example.items.curios;

import io.redspace.ironsspellbooks.compat.Curios;
import io.redspace.ironsspellbooks.registries.SpellRegistry;
import io.redspace.skillcasting.data.skill.SkillData;
import net.acetheeldritchking.aces_spell_utils.items.curios.ImbueableCurioItem;

public class ExamplePresetCurioItem extends ImbueableCurioItem {
    public ExamplePresetCurioItem() {
        super(
                new Properties().stacksTo(1).fireResistant(),
                Curios.NECKLACE_SLOT,
                new SkillData(SpellRegistry.RAISE_DEAD_SPELL, 10)
        );
    }
    /*public ExamplePresetCurioItem() {
        super(new Properties().stacksTo(1).fireResistant(), Curios.NECKLACE_SLOT,
                SpellDataRegistryHolder.of(new SpellDataRegistryHolder(SpellRegistry.RAISE_DEAD_SPELL, 10)));
    }*/
}
