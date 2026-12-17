package net.acetheeldritchking.aces_spell_utils.registries;

import net.acetheeldritchking.aces_spell_utils.AcesSpellUtils;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ASCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, AcesSpellUtils.MOD_ID);

    public static final Supplier<CreativeModeTab> ASU_ITEMS_TAB = CREATIVE_MODE_TAB.register("asu_item_tabs",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ExampleItemRegistry.EXAMPLE_SHEATH.get()))
                    .title(Component.translatable("creative_tab.aces_spell_utils.items"))
                    .displayItems((itemDisplayParameters, output) -> {
                        // Items
                        output.accept(ExampleItemRegistry.EXAMPLE_SHEATH.get());
                        output.accept(ExampleItemRegistry.EXAMPLE_STAFF.get());
                        output.accept(ExampleItemRegistry.EXAMPLE_IMBUE_STAFF.get());
                        output.accept(ExampleItemRegistry.EXAMPLE_CURIO.get());
                        output.accept(ExampleItemRegistry.EXAMPLE_IMBUE_CURIO.get());
                        output.accept(ExampleItemRegistry.EXAMPLE_PASSIVE_ABILITY_SPELLBOOK.get());
                        //output.accept(ExampleItemRegistry.EXAMPLE_PASSIVE_UNIQUE_ABILITY_SPELLBOOK.get());
                        //output.accept(ExampleItemRegistry.EXAMPLE_GUN.get());
                        //output.accept(ExampleItemRegistry.EXAMPLE_AP_SWORD.get());
                        //output.accept(ExampleItemRegistry.EXAMPLE_AP_MAGIC_SWORD.get());
                        output.accept(ExampleItemRegistry.EXAMPLE_LOOT_BAG.get());
                        output.accept(ExampleItemRegistry.EXAMPLE_IMPACT_FRAME_WHITE.get());
                        output.accept(ExampleItemRegistry.EXAMPLE_IMPACT_FRAME_RED.get());
                        output.accept(ExampleItemRegistry.EXAMPLE_IMPACT_FRAME_BLUE.get());
                        output.accept(ExampleItemRegistry.EXAMPLE_IMPACT_FRAME_GREEN.get());
                        output.accept(ExampleItemRegistry.EXAMPLE_IMPACT_FRAME_PURPLE.get());
                        output.accept(ExampleItemRegistry.EXAMPLE_IMPACT_FRAME_WHITE_ABERRATION.get());
                        output.accept(ExampleItemRegistry.EXAMPLE_CHROMATIC_ABERRATION.get());
                        output.accept(ExampleItemRegistry.EXAMPLE_TRAIL.get());
                        output.accept(ExampleItemRegistry.EXAMPLE_RIBBON.get());
                        output.accept(ExampleItemRegistry.EXAMPLE_ROAR.get());
                        output.accept(ExampleItemRegistry.EXAMPLE_ROAR_RING.get());
                        output.accept(ExampleItemRegistry.EXAMPLE_DOME.get());
                        // Armor
                        output.accept(ExampleItemRegistry.EXAMPLE_ARMOR_HELMET.get());
                        output.accept(ExampleItemRegistry.EXAMPLE_ARMOR_CHESTPLATE.get());
                        output.accept(ExampleItemRegistry.EXAMPLE_ARMOR_LEGGINGS.get());
                        output.accept(ExampleItemRegistry.EXAMPLE_ARMOR_BOOTS.get());
                    }).build());

    public static void register(IEventBus eventBus)
    {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
