package net.acetheeldritchking.aces_spell_utils.registries;

import com.mojang.serialization.Codec;
import io.redspace.skillcasting.data.component.ComponentType;
import io.redspace.skillcasting.registry.SkillcastingRegistries;
import net.acetheeldritchking.aces_spell_utils.AcesSpellUtils;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.Nullable;

public class ASSpellcastingComponentTypes {
    private static final DeferredRegister<ComponentType<?>> COMPONENT_TYPES =
            DeferredRegister.create(SkillcastingRegistries.COMPONENT_TYPE_REGISTRY_KEY, AcesSpellUtils.MOD_ID);

    public static void register(IEventBus eventBus) {
        COMPONENT_TYPES.register(eventBus);
    }

    // Occult (renamed from Ritual)
    public static final DeferredHolder<ComponentType<?>, ComponentType<Float>> OCCULT_POWER_MULTIPLIER =
            COMPONENT_TYPES.register("ritual_power", () -> ComponentType.<Float>builder()
                    .persisted(Codec.FLOAT)
                    .synced(ByteBufCodecs.FLOAT)
                    .build());

    // Aqua (renamed from Hydro)
    public static final DeferredHolder<ComponentType<?>, ComponentType<Float>> AQUA_POWER_MULTIPLIER =
            COMPONENT_TYPES.register("aqua_power", () -> ComponentType.<Float>builder()
                    .persisted(Codec.FLOAT)
                    .synced(ByteBufCodecs.FLOAT)
                    .build());

    // Technomancy
    public static final DeferredHolder<ComponentType<?>, ComponentType<Float>> TECHNOMANCY_POWER_MULTIPLIER =
            COMPONENT_TYPES.register("technomancy_power", () -> ComponentType.<Float>builder()
                    .persisted(Codec.FLOAT)
                    .synced(ByteBufCodecs.FLOAT)
                    .build());

    public static ResourceLocation id(ComponentType<?> type) {
        return COMPONENT_TYPES.getRegistry().get().getKey(type);
    }

    @Nullable
    public static ComponentType<?> get(ResourceLocation id) {
        return COMPONENT_TYPES.getRegistry().get().get(id);
    }
}
