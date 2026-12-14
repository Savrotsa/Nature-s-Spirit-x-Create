package net.hibiscus.nscreate.registration;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllCreativeModeTabs;
import com.simibubi.create.AllItems;
import com.simibubi.create.AllSpriteShifts;
import com.simibubi.create.content.decoration.palettes.AllPaletteStoneTypes;
import com.simibubi.create.content.decoration.palettes.ConnectedGlassPaneBlock;
import com.simibubi.create.content.decoration.palettes.WindowBlock;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.simibubi.create.foundation.data.WindowGen;
import com.simibubi.create.foundation.data.recipe.CommonMetal;
import com.tterrag.registrate.util.entry.BlockEntry;
import net.hibiscus.naturespirit.registration.NSBlocks;
import net.hibiscus.naturespirit.registration.sets.WoodSet;
import net.hibiscus.nscreate.NSCreate;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.TransparentBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.*;

import static com.simibubi.create.foundation.data.TagGen.pickaxeOnly;
import static com.simibubi.create.foundation.data.TagGen.tagBlockAndItem;
import static net.hibiscus.nscreate.NSCreate.LOGGER;

public class NSCBlocks {
    private static final CreateRegistrate REGISTRATE = NSCreate.registrate();

    public static final Map<WoodSet, BlockEntry<WindowBlock>> NSC_WOODEN_WINDOWS = new IdentityHashMap<>();
    public static final Map<WoodSet, BlockEntry<ConnectedGlassPaneBlock>> NSC_WOODEN_WINDOW_PANES = new IdentityHashMap<>();
    public static final BlockEntry<Block> CHERT_ZINC_ORE;

    static {
        makeWoodenWindows();
        NSCStoneTypes.register(REGISTRATE);
        CHERT_ZINC_ORE = REGISTRATE.block("chert_zinc_ore", Block::new)
                .initialProperties(() -> Blocks.GOLD_ORE)
                .properties(p -> p.mapColor(MapColor.WOOD)
                        .requiresCorrectToolForDrops()
                        .sound(SoundType.STONE)
                        .strength(0.9f))
                .transform(pickaxeOnly())
                .loot((lt, b) ->  {
                    HolderLookup.RegistryLookup<Enchantment> enchantmentRegistryLookup = lt.getRegistries().lookupOrThrow(Registries.ENCHANTMENT);
                    lt.add(b, lt.createSilkTouchDispatchTable(b,
                            lt.applyExplosionDecay(b, LootItem.lootTableItem(AllItems.RAW_ZINC.get())
                                    .apply(ApplyBonusCount.addOreBonusCount(enchantmentRegistryLookup.getOrThrow(Enchantments.FORTUNE))))));
                })
                .blockstate((c, p) -> p.simpleBlock(c.get(), p.models().cubeAll(c.getName(), NSCreate.id("block/"+c.getName()) )))
                .tag(BlockTags.NEEDS_STONE_TOOL)
                .tag(Tags.Blocks.ORES)
                .transform(tagBlockAndItem(Map.of(
                        CommonMetal.ZINC.ores.blocks(), CommonMetal.ZINC.ores.items()
                )))
                .tag(Tags.Items.ORES)
                .build()
                .register();


    }
    //SUGI and CYPRESS are big

    // Redwood, mahogany, ghaf, maple, aspen, palo verde, olive, larch, cedar, cocunt, wisteria, saxual, joshua, willow, fir
    private static void makeWoodenWindows(){
        for(WoodSet woodSet : NSBlocks.getWoodSets()){
            if (!Objects.equals(woodSet.getName(), "sugi") && !Objects.equals(woodSet.getName(), "cypress")){
                NSC_WOODEN_WINDOWS.put(woodSet ,NSCWindowGen.woodenWindowBlock(woodSet));
                NSC_WOODEN_WINDOW_PANES.put(woodSet, NSCWindowGen.woodenWindowPane(woodSet, NSC_WOODEN_WINDOWS.get(woodSet)));
            }
            else {
                NSC_WOODEN_WINDOWS.put(woodSet ,NSCWindowGen.customWoodenWindowBlock(woodSet));
                NSC_WOODEN_WINDOW_PANES.put(woodSet, NSCWindowGen.customWoodenWindowPane(woodSet, NSC_WOODEN_WINDOWS.get(woodSet)));
            }
        }
    }







    public static void register(){

    }
}
