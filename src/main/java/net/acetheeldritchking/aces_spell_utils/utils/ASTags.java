package net.acetheeldritchking.aces_spell_utils.utils;

import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import io.redspace.skillcasting.data.AbstractSkill;
import io.redspace.skillcasting.registry.SkillcastingRegistries;
import net.acetheeldritchking.aces_spell_utils.AcesSpellUtils;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;

public class ASTags {
    /***
     * Item Tags
     */
    // Ritual School Focus
    public static final TagKey<Item> OCCULT_FOCUS = ItemTags.create(ResourceLocation.parse(ResourceLocation.fromNamespaceAndPath(AcesSpellUtils.MOD_ID, "occult_focus").toString()));
    public static final TagKey<Item> AQUA_FOCUS = ItemTags.create(ResourceLocation.parse(ResourceLocation.fromNamespaceAndPath(AcesSpellUtils.MOD_ID, "aqua_focus").toString()));
    public static final TagKey<Item> TECHNOMANCY_FOCUS = ItemTags.create(ResourceLocation.parse(ResourceLocation.fromNamespaceAndPath(AcesSpellUtils.MOD_ID, "technomancy_focus").toString()));

    // For item unification if addons choose to make their own runes & upgrade orbs
    public static final TagKey<Item> RITUAL_RUNE = ItemTags.create(ResourceLocation.parse(ResourceLocation.fromNamespaceAndPath(AcesSpellUtils.MOD_ID, "occult_runes").toString()));
    public static final TagKey<Item> HYDRO_RUNE = ItemTags.create(ResourceLocation.parse(ResourceLocation.fromNamespaceAndPath(AcesSpellUtils.MOD_ID, "aqua_runes").toString()));
    public static final TagKey<Item> TECHNOMANCY_RUNE = ItemTags.create(ResourceLocation.parse(ResourceLocation.fromNamespaceAndPath(AcesSpellUtils.MOD_ID, "technomancy_runes").toString()));

    public static final TagKey<Item> RITUAL_UPGRADE_ORB = ItemTags.create(ResourceLocation.parse(ResourceLocation.fromNamespaceAndPath(AcesSpellUtils.MOD_ID, "occult_upgrade_orbs").toString()));
    public static final TagKey<Item> HYDRO_UPGRADE_ORB = ItemTags.create(ResourceLocation.parse(ResourceLocation.fromNamespaceAndPath(AcesSpellUtils.MOD_ID, "aqua_upgrade_orbs").toString()));
    public static final TagKey<Item> TECHNOMANCY_UPGRADE_ORB = ItemTags.create(ResourceLocation.parse(ResourceLocation.fromNamespaceAndPath(AcesSpellUtils.MOD_ID, "technomancy_upgrade_orbs").toString()));

    /***
     * Entity Tags
     */
    // Boss-like entities
    public static final TagKey<EntityType<?>> BOSS_LIKE_ENTITES = TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(AcesSpellUtils.MOD_ID, "boss_like_entities"));

    // Mana Steal entity whitelist
    public static final TagKey<EntityType<?>> MANA_STEAL_WHITELIST = TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(AcesSpellUtils.MOD_ID, "mana_steal_whitelist"));

    // Mana Rend entity whitelist
    public static final TagKey<EntityType<?>> MANA_REND_WHITELIST = TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(AcesSpellUtils.MOD_ID, "mana_rend_whitelist"));

    /***
     * Skill Tags - changed from Spell Tags
     */
    public static TagKey<AbstractSkill> STOMP_LIKE_SPELL = createSpellTag(AcesSpellUtils.id("stomp_like_spell"));
    public static TagKey<AbstractSkill> SLASH_LIKE_SPELL = createSpellTag(AcesSpellUtils.id("slash_like_spell"));

    public static TagKey<AbstractSkill> createSpellTag(ResourceLocation tag)
    {
        return new TagKey<AbstractSkill>(SkillcastingRegistries.SKILL_REGISTRY_KEY, tag);
    }
}
