package net.lordjayda.burgers.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.lordjayda.burgers.Burgers;
import net.lordjayda.burgers.block.ModBlocks;
import net.lordjayda.burgers.item.ModItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.advancements.triggers.ItemUsedOnLocationTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class ModAdvancementProvider extends FabricAdvancementProvider {
    public ModAdvancementProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    public void generateAdvancement(HolderLookup.Provider registries, @NonNull Consumer<AdvancementHolder> output) {
        var items = registries.lookupOrThrow(Registries.ITEM);
        var blocks = registries.lookupOrThrow(Registries.BLOCK);
           AdvancementHolder root = Advancement.Builder.advancement().rootDisplay(
                    ModBlocks.CUTTING_BOARD.asItem(),
                    Component.translatable( "advancement.burgers.root.title"),
                    Component.translatable( "advancement.burgers.root.description"),
                    Identifier.withDefaultNamespace("gui/advancements/backgrounds/adventure"),
                    AdvancementType.TASK, true, true, false
            )
                    .addCriterion("has_cutting_board", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of( items, ModBlocks.CUTTING_BOARD)))
                   .save(output, Burgers.res("burgers/root"));

            AdvancementHolder plantSeed = Advancement.Builder.advancement()
                    .parent(root)
                    .display(
                           ModItems.LETTUCE_SEED,
                            Component.translatable("advancements.burgers.plant_custom.title"),
                            Component.translatable("advancements.burgers.plant_custom.description"),
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    )
                    .requirements(AdvancementRequirements.Strategy.OR)
                    .addCriterion("lettuce", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, ModBlocks.lettuce_headcrop))
                    .addCriterion("tomato", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, ModBlocks.tomatocrop))
                    .save(output, Burgers.res("burgers/plant_custom"));

            AdvancementHolder harvestcutsomplant = Advancement.Builder.advancement()
                    .parent(plantSeed)
                    .display(
                            ModItems.LETTUCEHEAD,
                            Component.translatable("advancements.burgers.harvestcutsomplant.title"),
                            Component.translatable("advancements.burgers.harvestcutsomplant.description"),
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    )
                    .requirements(AdvancementRequirements.Strategy.OR)
                    .addCriterion("customplant", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.TOMATO))
                    .addCriterion("customplant2", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.LETTUCE))
                    .save(output, Burgers.res("burgers/harvestcutsomplant"));



            AdvancementHolder cutmeat = Advancement.Builder.advancement()
                    .parent(root)
                    .display(
                            ModItems.RAW_PATTY,
                            Component.translatable("advancements.burgers.cutmeat.title"),
                            Component.translatable("advancements.burgers.cutmeat.description"),
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    )
                    .requirements(AdvancementRequirements.Strategy.OR)
                    .addCriterion("raw_patty", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.RAW_PATTY))
                    .save(output, Burgers.res("burgers/cutmeat"));

            AdvancementHolder cookmeat = Advancement.Builder.advancement()
                    .parent(cutmeat)
                    .display(
                            ModItems.PATTY,
                            Component.translatable("advancements.burgers.cookmeat.title"),
                            Component.translatable("advancements.burgers.cookmeat.description"),
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    )
                    .requirements(AdvancementRequirements.Strategy.OR)
                    .addCriterion("pattycook", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.PATTY))
                    .save(output, Burgers.res("burgers/cookmeat"));
        AdvancementHolder craftBun = Advancement.Builder.advancement()
                .parent(root)
                .display(
                        ModItems.BUN,
                        Component.translatable("advancements.burgers.craftBun.title"),
                        Component.translatable("advancements.burgers.craftBun.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .requirements(AdvancementRequirements.Strategy.OR)
                .addCriterion("craftBun", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.BUN))
                .save(output, Burgers.res("burgers/craftbun"));

        AdvancementHolder cutBun = Advancement.Builder.advancement()
                .parent(craftBun)
                .display(
                        ModItems.BOTTOM_BUN,
                        Component.translatable("advancements.burgers.cutBun.title"),
                        Component.translatable("advancements.burgers.cutBun.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .requirements(AdvancementRequirements.Strategy.OR)
                .addCriterion("cutBun", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.BUN))
                .save(output, Burgers.res("burgers/cutbun"));

            AdvancementHolder Burgerassemble = Advancement.Builder.advancement()
                    .parent(harvestcutsomplant)
                    .parent(craftBun)
                    .parent(cookmeat)

                    .display(
                            ModItems.BURGER,
                            Component.translatable("advancements.burgers.assemble.title"),
                            Component.translatable("advancements.burgers.assemble.description"),
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    )
                    .requirements(AdvancementRequirements.Strategy.OR)
                    .addCriterion("burberassemble", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.BURGER))
                    .save(output, Burgers.res("burgers/burgerassemble"));

        }
}


