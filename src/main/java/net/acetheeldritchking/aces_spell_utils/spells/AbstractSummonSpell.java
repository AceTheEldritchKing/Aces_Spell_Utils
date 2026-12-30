package net.acetheeldritchking.aces_spell_utils.spells;

import io.redspace.ironsspellbooks.capabilities.magic.*;
import io.redspace.ironsspellbooks.spells.SpellcastingComponentTypes;
import io.redspace.skillcasting.cast.CastContext;
import io.redspace.skillcasting.recast.RecastConfig;
import io.redspace.skillcasting.registry.SkillcastingComponentTypes;
import io.redspace.skillcasting.summon.SummonManager;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.NeoForge;

import javax.annotation.Nullable;
import java.util.Optional;
import java.util.function.Supplier;

public abstract class AbstractSummonSpell extends ExtendedAbstractSpell {
    // Override this for how long you want the summon to be
    protected abstract int summonDurationTicks();

    @Override
    public Optional<RecastConfig> provideRecastConfig(CastContext castContext) {
        return Optional.of(new RecastConfig(2, summonDurationTicks()));
    }

    // Override this for summon count
    protected abstract int summonCount(CastContext castContext);

    @Override
    public void buildContextComponents(CastContext castContext) {
        super.buildContextComponents(castContext);
        castContext.set(SkillcastingComponentTypes.SUMMON_COUNT, summonCount(castContext));
    }

    @Override
    public void onCast(ServerLevel level, CastContext castContext) {
        if (castContext.getSkillcastingData().recasts().hasRecast(this))
        {
            return;
        }

        onSummoningCast(level, castContext);
    }

    protected abstract void onSummoningCast(Level level, CastContext castContext);

    protected <K extends Mob> void spawnHelper(double x, double y, double z, CastContext castContext, Level level, int summonTimer, Supplier<K> entitySupplier) {
        K entity = entitySupplier.get();

        entity.moveTo(x, y, z);

        //var event = NeoForge.EVENT_BUS.post(new SpellSummonEvent<>(caster, entity, spellId, spellLevel)).getCreature();

        level.addFreshEntity(entity);
        SummonManager.summon(castContext, entity, summonTimer);
    }
}
