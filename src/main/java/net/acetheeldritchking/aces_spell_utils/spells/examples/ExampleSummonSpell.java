package net.acetheeldritchking.aces_spell_utils.spells.examples;

import io.redspace.ironsspellbooks.config.spell_config.DefaultConfig;
import io.redspace.ironsspellbooks.entity.mobs.SummonedSkeleton;
import io.redspace.ironsspellbooks.registries.SchoolRegistry;
import io.redspace.ironsspellbooks.spells.SpellRarity;
import io.redspace.ironsspellbooks.spells.SpellcastingComponentTypes;
import io.redspace.skillcasting.cast.CastContext;
import io.redspace.skillcasting.cast.CastType;
import io.redspace.skillcasting.cast.PositionAnchor;
import io.redspace.skillcasting.registry.SkillcastingComponentTypes;
import net.acetheeldritchking.aces_spell_utils.AcesSpellUtils;
import net.acetheeldritchking.aces_spell_utils.spells.AbstractSummonSpell;
import net.acetheeldritchking.aces_spell_utils.utils.AcesSpellUtilsConfig;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * This is not used anywhere, simply serves the purpose of being an example
 */
public class ExampleSummonSpell extends AbstractSummonSpell {
    private final ResourceLocation spellId = ResourceLocation.fromNamespaceAndPath(AcesSpellUtils.MOD_ID, "example_summon_spells");

    private final DefaultConfig defaultConfig = new DefaultConfig()
            .setMinRarity(SpellRarity.LEGENDARY)
            .setSchoolResource(SchoolRegistry.NATURE_RESOURCE)
            .setMaxLevel(1)
            .setCooldownSeconds(200)
            .build();

    public ExampleSummonSpell()
    {
        this.manaCostPerLevel = 20;
        this.baseSpellPower = 10;
        this.spellPowerPerLevel = 5;
        this.castTime = 80;
        this.baseManaCost = 200;
    }

    @Override
    public DefaultConfig getDefaultConfig() {
        return defaultConfig;
    }

    @Override
    public CastType getCastType() {
        return CastType.LONG;
    }

    @Override
    public boolean isEnabled() {
        return AcesSpellUtilsConfig.devMode;
    }

    @Override
    protected int summonDurationTicks() {
        return 20*6;
    }

    @Override
    protected int summonCount(CastContext castContext) {
        return castContext.getSkillLevel() + 2;
    }

    @Override
    protected void onSummoningCast(Level level, CastContext castContext) {
        if (castContext.entityOwner() == null)
        {
            return;
        }

        int count = castContext.getOrDefault(SkillcastingComponentTypes.SUMMON_COUNT, summonCount(castContext));

        for (int i = 0; i < count; i++)
        {
            Vec3 castOrigin = castContext.position(PositionAnchor.CENTER);

            double randomNearbyX = castOrigin.x + castContext.entityOwner().getRandom().nextGaussian() * 3;
            double randomNearbyZ = castOrigin.z + castContext.entityOwner().getRandom().nextGaussian() * 3;

            spawnHelper(randomNearbyX, castOrigin.y, randomNearbyZ, castContext, level, summonDurationTicks(), () -> new SummonedSkeleton(level, true));
        }
    }

    /*@Override
    public ResourceLocation getSpellResource() {
        return spellId;
    }

    @Override
    public DefaultConfig getDefaultConfig() {
        return defaultConfig;
    }

    @Override
    public CastType getCastType() {
        return CastType.LONG;
    }

    @Override
    protected int onSummoningCast(Level level, int spellLevel, LivingEntity caster, CastSource castSource, MagicData playerMagicData, SummonedEntitiesCastData castData) {
        int summonTimer = 20 * 60 * 10;

        for (int i = 0; i < spellLevel; i++) {
            Vec3 vec = caster.getEyePosition();

            double randomNearbyX = vec.x + caster.getRandom().nextGaussian() * 3;
            double randomNearbyZ = vec.z + caster.getRandom().nextGaussian() * 3;

            spawnHelper(randomNearbyX, vec.y, randomNearbyZ, caster, level, summonTimer, castData, () -> new SummonedSkeleton(level, caster, true), spellId, spellLevel);
        }

        return summonTimer;
    }*/
}
