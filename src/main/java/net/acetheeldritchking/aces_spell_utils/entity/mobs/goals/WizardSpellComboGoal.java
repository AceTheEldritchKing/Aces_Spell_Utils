package net.acetheeldritchking.aces_spell_utils.entity.mobs.goals;

import io.redspace.ironsspellbooks.entity.mobs.abstract_spell_casting_mob.IDrinkPotions;
import io.redspace.ironsspellbooks.spells.AbstractSpell;
import io.redspace.skillcasting.cast.SkillcastingManager;
import io.redspace.skillcasting.registry.SkillRegistry;
import io.redspace.skillcasting.util.SkillcastingUtils;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;

import java.util.EnumSet;
import java.util.List;

public class WizardSpellComboGoal<T extends PathfinderMob & IDrinkPotions> extends Goal {
    protected final int interval;
    protected final PathfinderMob mob;
    protected LivingEntity target;
    protected final int spellAttackIntervalMin;
    protected final int spellAttackIntervalMax;
    protected final float spellcastingRange;
    protected final float spellcastingRangeSqr;
    protected final int spellListLength;
    protected final List<AbstractSpell> spells;
    protected int attackTime;
    protected int firstSpell = 0;

    protected final float minSpellQuality;
    protected final float maxSpellQuality;

    public WizardSpellComboGoal(T abstractSpellCastingMob, List<AbstractSpell> spells, float minQuality, float maxQuality, int spellAttackIntervalMin, int spellAttackIntervalMax, int castTimeInterval)
    {
        this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK, Flag.TARGET));

        this.mob = abstractSpellCastingMob;
        this.spellAttackIntervalMin = spellAttackIntervalMin;
        this.spellAttackIntervalMax = spellAttackIntervalMax;
        this.spellcastingRange = 20;
        this.spellcastingRangeSqr = spellcastingRange * spellcastingRange;
        this.minSpellQuality = minQuality;
        this.maxSpellQuality = maxQuality;
        this.spellListLength = spells.toArray().length;
        this.interval = castTimeInterval;

        this.spells = spells;

        resetAttackTimer();
    }

    @Override
    public boolean canUse() {
        LivingEntity livingentity = this.mob.getTarget();
        if (livingentity != null && livingentity.isAlive())
        {
            this.target = livingentity;

            if (attackTime <= -interval * (spellListLength - 1))
            {
                resetAttackTimer();
            }
            attackTime--;

            return mob.canAttack(target) && attackTime <= 0 && attackTime % interval == 0;
        } else
        {
            return false;
        }
    }

    @Override
    public boolean canContinueToUse() {
        return false;
    }

    @Override
    public void stop() {
        this.target = null;

        if (attackTime > 0)
        {
            this.attackTime = -spellListLength * interval - 1;
        }

        this.mob.setAggressive(false);
        this.mob.getMoveControl().strafe(0, 0);
        this.mob.getNavigation().stop();
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void tick() {
        if (target == null)
        {
            return;
        }

        double distanceSquared = this.mob.distanceToSqr(target.getX(), target.getY(), target.getZ());
        if (distanceSquared < spellcastingRangeSqr)
        {
            this.mob.getLookControl().setLookAt(target, 45, 45);

            if (firstSpell < spellListLength)
            {
                AbstractSpell currentSpell = spells.get(firstSpell);
                int spellLevel = (int) (currentSpell.getMaxLevel() * Mth.lerp(mob.getRandom().nextFloat(), minSpellQuality, maxSpellQuality));
                spellLevel = Math.max(spellLevel, 1);
                SkillcastingManager.initiateMobCast(mob, SkillRegistry.holder(currentSpell), spellLevel, null);

                firstSpell++;
                stop();
            }
        }
    }

    protected void resetAttackTimer()
    {
        this.attackTime = mob.getRandom().nextIntBetweenInclusive(spellAttackIntervalMin, spellAttackIntervalMax);
        // Bring this back to the first entry in the list
        this.firstSpell = 0;
    }
}
