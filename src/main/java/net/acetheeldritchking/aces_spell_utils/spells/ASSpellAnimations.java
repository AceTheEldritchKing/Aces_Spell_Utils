package net.acetheeldritchking.aces_spell_utils.spells;

import io.redspace.skillcasting.animation.AnimationHolder;
import net.acetheeldritchking.aces_spell_utils.AcesSpellUtils;
import net.minecraft.resources.ResourceLocation;

public class ASSpellAnimations {
    public static ResourceLocation ANIMATION_RESOURCE = ResourceLocation.fromNamespaceAndPath(AcesSpellUtils.MOD_ID, "animations/casting_animations.json");

    private static AnimationHolder defaultFile(ResourceLocation resourceLocation) {
        return new AnimationHolder(ANIMATION_RESOURCE, resourceLocation);
    }

    private static AnimationHolder defaultFile(ResourceLocation resourceLocation, boolean animatesLegs) {
        return new AnimationHolder(ANIMATION_RESOURCE, resourceLocation, animatesLegs);
    }

    public static final AnimationHolder ANIMATION_CLAP = defaultFile(AcesSpellUtils.id("clap"), true);

    public static final AnimationHolder ANIMATION_GAOLER_SUMMON = defaultFile(AcesSpellUtils.id("gaoler_summon"), true);

    public static final AnimationHolder ANIMATION_MALEVOLENT_HAND_SIGN = defaultFile(AcesSpellUtils.id("malevolent_hand_sign"), true);

    public static final AnimationHolder ANIMATION_MALEVOLENT_HAND_SIGN_RELEASE = defaultFile(AcesSpellUtils.id("malevolent_hand_sign_release"), true);

    public static final AnimationHolder ANIMATION_CHARGE_GUN = defaultFile(AcesSpellUtils.id("charge_gun"), true);

    public static final AnimationHolder ANIMATION_CHARGE_GUN_RELEASE = defaultFile(AcesSpellUtils.id("charged_gun_release"), true);

    public static final AnimationHolder ANIMATION_CHARGE_GUN_FULL = defaultFile(AcesSpellUtils.id("full_gun_shoot"), true);

    public static final AnimationHolder ANIMATION_SIMPLE_SHOOT = defaultFile(AcesSpellUtils.id("simple_shoot"), true);

    public static final AnimationHolder ANIMATION_CHARGED_GROUND_SLAM = defaultFile(AcesSpellUtils.id("charged_ground_slam"), true);

    public static final AnimationHolder ANIMATION_CONSTRUCT_SUMMON = defaultFile(AcesSpellUtils.id("construct_summon"), true);

    public static final AnimationHolder ANIMATION_WRATH_ROAR = defaultFile(AcesSpellUtils.id("wrathful_roar"), true);

    public static final AnimationHolder ANIMATION_DEFENSIVE_SWORD_STANCE_START = defaultFile(AcesSpellUtils.id("sword_stance_start"), true);

    public static final AnimationHolder ANIMATION_DEFENSIVE_SWORD_STANCE_FINISH = defaultFile(AcesSpellUtils.id("sword_stance_finish"), true);

    public static final AnimationHolder ANIMATION_POWERFUL_SWORD_SLASH = defaultFile(AcesSpellUtils.id("powerful_sword_slash"), true);

    public static final AnimationHolder ANIMATION_RIGHT_HORIZONTAL_SWORD_SLASH = defaultFile(AcesSpellUtils.id("right_horizontal_slash_one_handed"), true);

    public static final AnimationHolder ANIMATION_LEFT_HORIZONTAL_SWORD_SLASH = defaultFile(AcesSpellUtils.id("left_horizontal_slash_one_handed"), true);

    public static final AnimationHolder ANIMATION_RUDE_BUSTER_SLASH = defaultFile(AcesSpellUtils.id("rude_buster_slash"), true);

    public static final AnimationHolder ANIMATION_GROUND_FIST_SLAM = defaultFile(AcesSpellUtils.id("ground_fist_slam"), true);

    public static final AnimationHolder ANIMATION_SNOWGRAVE_START = defaultFile(AcesSpellUtils.id("snowgrave_spell_cast_start"), true);

    public static final AnimationHolder ANIMATION_SNOWGRAVE_STOP = defaultFile(AcesSpellUtils.id("snowgrave_spell_cast_stop"), true);

    public static final AnimationHolder ANIMATION_SPELL_PUNCH = defaultFile(AcesSpellUtils.id("impact_punch"), true);

    public static final AnimationHolder ANIMATION_OVERHEAD_SWING_START = defaultFile(AcesSpellUtils.id("overhead_swing_start"), true);

    public static final AnimationHolder ANIMATION_OVERHEAD_SWING_FINISH = defaultFile(AcesSpellUtils.id("overhead_swing_finish"), true);

    public static final AnimationHolder ANIMATION_RIGHT_HANDED_PUNCH = defaultFile(AcesSpellUtils.id("right_handed_punch"), true);

    public static final AnimationHolder ANIMATION_LEFT_HANDED_PUNCH = defaultFile(AcesSpellUtils.id("left_handed_punch"), true);

    public static final AnimationHolder ANIMATION_RAPID_PUNCH_LOOP = defaultFile(AcesSpellUtils.id("punch_flurry"), false);

    public static final AnimationHolder ANIMATION_SPIN_SLASH_LOOP = defaultFile(AcesSpellUtils.id("spin_slash_loop"), false);
}
