package net.acetheeldritchking.aces_spell_utils.entity.mobs;

import io.redspace.ironsspellbooks.IronsSpellbooks;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import io.redspace.ironsspellbooks.entity.mobs.abstract_spell_casting_mob.AbstractSpellCastingMob;
import io.redspace.ironsspellbooks.spells.fire.BurningDashSpell;
import io.redspace.skillcasting.animation.AnimationHolder;
import io.redspace.skillcasting.data.AbstractSkill;
import io.redspace.skillcasting.data.SkillcastingData;
import io.redspace.skillcasting.data.cast.CastType;
import net.acetheeldritchking.aces_spell_utils.AcesSpellUtils;
import net.acetheeldritchking.aces_spell_utils.utils.ASTags;
import net.acetheeldritchking.aces_spell_utils.utils.ASUtils;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.*;
import software.bernie.geckolib.util.GeckoLibUtil;

// Used for making custom mob models and allow them to have custom spell casting animations
// TO DO: Make tags for stomp spells and slash spells to have their own casting animation
public abstract class UniqueAbstractSpellCastingMob extends AbstractSpellCastingMob implements GeoEntity {
    private static final EntityDataAccessor<Boolean> DATA_CANCEL_CAST = SynchedEntityData.defineId(UniqueAbstractSpellCastingMob.class, EntityDataSerializers.BOOLEAN);

    protected boolean cancelCastAnimation = false;
    protected boolean animatingLegs = false;
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public UniqueAbstractSpellCastingMob(EntityType<? extends PathfinderMob> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
        this.noCulling = true;
        this.lookControl = this.createLookControl();
    }

    protected LookControl createLookControl()
    {
        return new LookControl(this)
        {
            @Override
            protected float rotateTowards(float from, float to, float maxDelta) {
                return super.rotateTowards(from, to, maxDelta * 2.5F);
            }

            @Override
            protected boolean resetXRotOnTick() {
                return getTarget() == null;
            }
        };
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
    }

    @Override
    public boolean isCasting() {
        return SkillcastingData.get(this).isCasting();
    }

    @Override
    public void playCastingAnimation(AnimationHolder animation, float speed) {
        return; // Disable existing anims, we provide our own
    }

    private void forceLookAtTarget(LivingEntity target) {
        if (target != null) {
            double d0 = target.getX() - this.getX();
            double d2 = target.getZ() - this.getZ();
            double d1 = target.getEyeY() - this.getEyeY();

            double d3 = Math.sqrt(d0 * d0 + d2 * d2);
            float f = (float) (Mth.atan2(d2, d0) * (double) (180F / (float) Math.PI)) - 90.0F;
            float f1 = (float) (-(Mth.atan2(d1, d3) * (double) (180F / (float) Math.PI)));
            this.setXRot(f1 % 360);
            this.setYRot(f % 360);
        }
    }

    // Geckolib & Animations
    protected final RawAnimation idle = RawAnimation.begin().thenLoop("idle");
    protected final RawAnimation walking = RawAnimation.begin().thenLoop("walking");
    public final RawAnimation instantCast = RawAnimation.begin().thenPlay("instant_cast");
    public final RawAnimation longCast = RawAnimation.begin().thenPlay("long_cast");
    public final RawAnimation continuousCast = RawAnimation.begin().thenLoop("continuous_cast");
    public final RawAnimation slashCast = RawAnimation.begin().thenPlay("slash_cast");
    public final RawAnimation stompCast = RawAnimation.begin().thenPlay("stomp_cast");

    //protected final AnimationController instantCastAnimationController = new AnimationController<>(this, "instant_cast_controller", 0, this::instantCastPredicate);
    //protected final AnimationController longCastAnimationController = new AnimationController<>(this, "long_cast_controller", 0, this::longCastPredicate);
    //protected final AnimationController contCastAnimationController = new AnimationController<>(this, "continuous_cast_controller", 0, this::continuousCastPredicate);
    protected final AnimationController castAnimController = new AnimationController<>(this, "cast_controller", 0, this::castingPredicate);

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        //controllers.add(instantCastAnimationController);
        //controllers.add(longCastAnimationController);
        controllers.add(castAnimController);
        controllers.add(new AnimationController(this, "idle", 0, this::predicate));
    }

    protected PlayState predicate(AnimationState event)
    {
        if (isAnimating())
        {
            return PlayState.STOP;
        }

        if (event.isMoving())
        {
            event.getController().setAnimation(walking);
            return PlayState.CONTINUE;
        } else if (!event.isMoving())
        {
            event.getController().setAnimation(idle);
            return PlayState.CONTINUE;
        }

        return PlayState.STOP;
    }

    protected PlayState castingPredicate(AnimationState event)
    {
        if (isAnimating())
        {
            return PlayState.STOP;
        }

        var data = SkillcastingData.get(this);
        var controller = event.getController();
        if (data.isCasting() && data.getActiveSkill() != null)
        {
            setStartAnimationFromSpell(controller, data.getActiveSkill());
        }

        return PlayState.CONTINUE;
    }

    protected void setStartAnimationFromSpell(AnimationController controller, AbstractSkill spell) {
        controller.forceAnimationReset();

        if (spell.getCastType() == CastType.CONTINUOUS)
        {
            controller.setAnimation(continuousCast);
        } else if (ASUtils.getSpellsFromTag(ASTags.STOMP_LIKE_SPELL).contains(spell))
        {
            controller.setAnimation(stompCast);
        } else if (ASUtils.getSpellsFromTag(ASTags.SLASH_LIKE_SPELL).contains(spell))
        {
            controller.setAnimation(slashCast);
        } else if (spell.getCastType() == CastType.LONG)
        {
            controller.setAnimation(longCast);
        } else
        {
            controller.setAnimation(instantCast);
        }

        cancelCastAnimation = false;
        animatingLegs = false;
    }

    @Override
    public boolean isAnimating() {
        return isCasting()
                //|| (longCastAnimationController.getAnimationState() != AnimationController.State.STOPPED)
                //|| (instantCastAnimationController.getAnimationState() != AnimationController.State.STOPPED)
                || (castAnimController.getAnimationState() != AnimationController.State.STOPPED)
                ;
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    // NBT
    @Override
    public void readAdditionalSaveData(CompoundTag pCompound) {
        super.readAdditionalSaveData(pCompound);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag pCompound) {
        super.addAdditionalSaveData(pCompound);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_CANCEL_CAST, false);
    }
}