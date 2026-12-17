package net.acetheeldritchking.aces_spell_utils.registries;

import io.redspace.ironsspellbooks.api.registry.AttributeRegistry;
import io.redspace.ironsspellbooks.api.spells.SchoolType;
import io.redspace.ironsspellbooks.api.spells.SpellcastingComponentTypes;
import io.redspace.ironsspellbooks.damage.ISSDamageTypes;
import io.redspace.ironsspellbooks.registries.SoundRegistry;
import io.redspace.ironsspellbooks.util.ModTags;
import net.acetheeldritchking.aces_spell_utils.AcesSpellUtils;
import net.acetheeldritchking.aces_spell_utils.utils.ASTags;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

import static io.redspace.ironsspellbooks.api.registry.SchoolRegistry.SCHOOL_REGISTRY_KEY;

public class ASSchoolRegistry {
    private static final DeferredRegister<SchoolType> ASU_SCHOOLS = DeferredRegister.create(SCHOOL_REGISTRY_KEY, AcesSpellUtils.MOD_ID);

    public static void register(IEventBus eventBus)
    {
        ASU_SCHOOLS.register(eventBus);
    }

    private static DeferredHolder<SchoolType, SchoolType> registerSchool(String name, Supplier<SchoolType> schoolType)
    {
        return ASU_SCHOOLS.register(name, schoolType);
    }

    // Occult (renamed from Ritual) //
    public static final ResourceLocation OCCULT_RESOURCE = AcesSpellUtils.id("occult");

    public static final DeferredHolder<SchoolType, SchoolType> OCCULT = registerSchool("occult", () -> SchoolType.builder()
            .focus(ASTags.OCCULT_FOCUS)
            .displayName(Component.translatable("school.aces_spell_utils.occult").withStyle(Style.EMPTY.withColor(0x870b32)))
            .powerComponent(ASSpellcastingComponentTypes.OCCULT_POWER_MULTIPLIER)
            .powerAttribute(ASAttributeRegistry.OCCULT_MAGIC_POWER)
            .resistanceAttribute(ASAttributeRegistry.OCCULT_MAGIC_RESIST)
            .castSound(SoundRegistry.EVOCATION_CAST)
            .damageType(ASDamageTypes.OCCULT_MAGIC)
            .build());

    // Aqua (renamed from Hydro) //
    public static final ResourceLocation AQUA_RESOURCE = AcesSpellUtils.id("aqua");

    public static final DeferredHolder<SchoolType, SchoolType> AQUA = registerSchool("aqua", () -> SchoolType.builder()
            .focus(ASTags.AQUA_FOCUS)
            .displayName(Component.translatable("school.aces_spell_utils.aqua").withStyle(Style.EMPTY.withColor(0x2961ff)))
            .powerComponent(ASSpellcastingComponentTypes.AQUA_POWER_MULTIPLIER)
            .powerAttribute(ASAttributeRegistry.AQUA_MAGIC_POWER)
            .resistanceAttribute(ASAttributeRegistry.AQUA_MAGIC_RESIST)
            .castSound(SoundRegistry.EVOCATION_CAST)
            .damageType(ASDamageTypes.AQUA_MAGIC)
            .build());

    // Technomancy //
    public static final ResourceLocation TECHNOMANCY_RESOURCE = AcesSpellUtils.id("technomancy");

    public static final DeferredHolder<SchoolType, SchoolType> TECHNOMANCY = registerSchool("technomancy", () -> SchoolType.builder()
            .focus(ASTags.TECHNOMANCY_FOCUS)
            .displayName(Component.translatable("school.aces_spell_utils.technomancy").withStyle(Style.EMPTY.withColor(0xb3bec5)))
            .powerComponent(ASSpellcastingComponentTypes.TECHNOMANCY_POWER_MULTIPLIER)
            .powerAttribute(ASAttributeRegistry.TECHNOMANCY_MAGIC_POWER)
            .resistanceAttribute(ASAttributeRegistry.TECHNOMANCY_MAGIC_RESIST)
            .castSound(SoundRegistry.EVOCATION_CAST)
            .damageType(ASDamageTypes.TECHNOMANCY_MAGIC)
            .build());
}
