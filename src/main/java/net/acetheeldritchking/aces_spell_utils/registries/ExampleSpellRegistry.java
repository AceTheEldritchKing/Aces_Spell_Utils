package net.acetheeldritchking.aces_spell_utils.registries;

import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import io.redspace.ironsspellbooks.spells.ice.IcicleSpell;
import io.redspace.skillcasting.data.AbstractSkill;
import net.acetheeldritchking.aces_spell_utils.AcesSpellUtils;
import net.acetheeldritchking.aces_spell_utils.spells.examples.ExampleAdvancedTPSpell;
import net.acetheeldritchking.aces_spell_utils.spells.examples.ExampleExtendedSpell;
import net.acetheeldritchking.aces_spell_utils.spells.examples.ExampleSummonSpell;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

import static io.redspace.skillcasting.registry.SkillcastingRegistries.SKILL_REGISTRY;

public class ExampleSpellRegistry {
    public static final DeferredRegister<AbstractSkill> SPELLS = DeferredRegister.create(SKILL_REGISTRY, AcesSpellUtils.MOD_ID);

    private static <T extends AbstractSpell> DeferredHolder<AbstractSkill, T> registerSpell(String name, Supplier<T> skill) {
        return SPELLS.register(name, skill);
    }

    public static final DeferredHolder<AbstractSkill, ExampleExtendedSpell> EXAMPLE_ADVANCED_SPELL =
            registerSpell("example_advanced_spells", ExampleExtendedSpell::new);

    public static final DeferredHolder<AbstractSkill, ExampleSummonSpell> EXAMPLE_SUMMON_SPELL =
            registerSpell("example_summon_spells", ExampleSummonSpell::new);

    public static final DeferredHolder<AbstractSkill, ExampleAdvancedTPSpell> EXAMPLE_ADVANCED_TP_SPELL =
            registerSpell("example_advanced_tp", ExampleAdvancedTPSpell::new);

    //public static final Supplier<AbstractSpell> EXAMPLE_ADVANCED_SPELL = registerSpell(new ExampleExtendedSpell());

    //public static final Supplier<AbstractSpell> EXAMPLE_ADVANCED_TP_SPELL = registerSpell(new ExampleAdvancedTPSpell());

    public static void register(IEventBus eventBus)
    {
        SPELLS.register(eventBus);
    }
}
