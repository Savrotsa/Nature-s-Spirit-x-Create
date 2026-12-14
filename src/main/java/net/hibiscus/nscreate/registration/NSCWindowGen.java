package net.hibiscus.nscreate.registration;

import com.simibubi.create.AllSpriteShifts;
import com.simibubi.create.Create;
import com.simibubi.create.CreateClient;
import com.simibubi.create.content.decoration.palettes.ConnectedGlassBlock;
import com.simibubi.create.content.decoration.palettes.ConnectedGlassPaneBlock;
import com.simibubi.create.content.decoration.palettes.GlassPaneBlock;
import com.simibubi.create.content.decoration.palettes.WindowBlock;
import com.simibubi.create.foundation.block.connected.*;
import com.simibubi.create.foundation.data.BlockStateGen;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.simibubi.create.foundation.data.WindowGen;
import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.builders.BlockBuilder;
import com.tterrag.registrate.builders.ItemBuilder;
import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateBlockstateProvider;
import com.tterrag.registrate.providers.RegistrateRecipeProvider;
import com.tterrag.registrate.providers.loot.RegistrateBlockLootTables;
import com.tterrag.registrate.util.DataIngredient;
import com.tterrag.registrate.util.entry.BlockEntry;
import com.tterrag.registrate.util.nullness.NonNullBiConsumer;
import com.tterrag.registrate.util.nullness.NonNullConsumer;
import com.tterrag.registrate.util.nullness.NonNullFunction;
import net.hibiscus.naturespirit.NatureSpirit;
import net.hibiscus.naturespirit.registration.NSBlocks;
import net.hibiscus.naturespirit.registration.sets.WoodSet;
import net.hibiscus.nscreate.NSCreate;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.IronBarsBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.client.model.generators.BlockModelBuilder;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.Tags;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;

@SuppressWarnings("unchecked")
public class NSCWindowGen {
    private static final CreateRegistrate REGISTRATE = NSCreate.registrate();

    private static final Map<WoodType, CTSpriteShiftEntry> WOODEN_WINDOWS = new IdentityHashMap();

  public static void populateWoodenWindows() {
    NSBlocks.getWoodSets().forEach((woodSet) -> {
        if(!Objects.equals(woodSet.getName(), "sugi") && !Objects.equals(woodSet.getName(), "cypress")) WOODEN_WINDOWS.put(woodSet.getWoodType().get(), vertical("palettes/" + woodSet.getName() + "_window"));
    else WOODEN_WINDOWS.put(woodSet.getWoodType().get(), getCT( AllCTTypes.RECTANGLE ,"palettes/" + woodSet.getName() + "_window"));
    });
  }

  static {populateWoodenWindows();}


  private static BlockBehaviour.Properties glassProperties(BlockBehaviour.Properties p) {
    return p.isValidSpawn(NSCWindowGen::never).isRedstoneConductor(NSCWindowGen::never).isSuffocating(NSCWindowGen::never).isViewBlocking(NSCWindowGen::never);
  }

  private static boolean never(BlockState p_235436_0_, BlockGetter p_235436_1_, BlockPos p_235436_2_) {
    return false;
  }

  private static Boolean never(BlockState p_235427_0_, BlockGetter p_235427_1_, BlockPos p_235427_2_, EntityType<?> p_235427_3_) {
    return false;
  }

  public static BlockEntry<WindowBlock> woodenWindowBlock(WoodSet woodSet) {
    return woodenWindowBlock(woodSet, () -> RenderType::cutoutMipped, false);
  }


  public static BlockEntry<WindowBlock> customWoodenWindowBlock(WoodSet woodSet) {
      String name = woodSet.getName() + "_window";
      NonNullFunction<String, ResourceLocation> end_texture = ($) -> ResourceLocation.fromNamespaceAndPath(NatureSpirit.MOD_ID, "block/" + woodSet.getName() + "_planks");
    NonNullFunction<String, ResourceLocation> side_texture = (n) -> NSCreate.id( palettesDir() + n);
    return windowBlock(name, woodSet.getPlanks(), () -> WOODEN_WINDOWS.get(woodSet.getWoodType().get()), () -> RenderType::cutoutMipped, false, end_texture, side_texture, woodSet::getTopColor).register();
  }

  public static BlockEntry<WindowBlock> woodenWindowBlock(WoodSet woodSet, Supplier<Supplier<RenderType>> renderType, boolean translucent) {
    String name = woodSet.getName() + "_window";
    NonNullFunction<String, ResourceLocation> end_texture = ($) -> ResourceLocation.fromNamespaceAndPath(NatureSpirit.MOD_ID, "block/" + woodSet.getName() + "_planks");
    NonNullFunction<String, ResourceLocation> side_texture = (n) -> NSCreate.id(palettesDir() + n);
    return windowBlock(name, woodSet.getPlanks(), () -> WOODEN_WINDOWS.get(woodSet.getWoodType().get()), renderType, translucent, end_texture, side_texture, woodSet::getTopColor).register();
  }

  public static BlockBuilder<WindowBlock, CreateRegistrate> windowBlock(String name, Supplier<? extends ItemLike> ingredient, Supplier<CTSpriteShiftEntry> ct, Supplier<Supplier<RenderType>> renderType, boolean translucent, NonNullFunction<String, ResourceLocation> endTexture, NonNullFunction<String, ResourceLocation> sideTexture, Supplier<MapColor> color) {
    BlockBuilder<WindowBlock, CreateRegistrate> blockBuilder = REGISTRATE.block(name, (p) -> new WindowBlock(p, translucent))
        .onRegister(ct == null ? ($) -> {} : CreateRegistrate.connectedTextures(() -> new HorizontalCTBehaviour(ct.get())))
        .addLayer(renderType)
        .recipe((c, p) -> ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, (ItemLike)c.get(), 2).pattern(" # ").pattern("#X#").define('#', ingredient.get()).define('X', DataIngredient.tag(Tags.Items.GLASS_BLOCKS_COLORLESS).toVanilla()).unlockedBy("has_ingredient", RegistrateRecipeProvider.has(ingredient.get())).save(p))
        .initialProperties(() -> Blocks.GLASS).properties(NSCWindowGen::glassProperties).properties((p) -> p.mapColor(color.get()))
        .loot(RegistrateBlockLootTables::dropWhenSilkTouch)
        .blockstate((c, p) -> p.simpleBlock(c.get(), p.models().cubeColumn(c.getName(), (ResourceLocation)sideTexture.apply(c.getName()), (ResourceLocation)endTexture.apply(c.getName()))))
        .tag(new TagKey[]{BlockTags.IMPERMEABLE})
        .simpleItem()
    ;
    return blockBuilder;
  }


  public static BlockEntry<ConnectedGlassPaneBlock> customWoodenWindowPane(WoodSet woodSet, Supplier<? extends Block> parent) {
    String name = woodSet.getName() + "_window";
    ResourceLocation topTexture = ResourceLocation.fromNamespaceAndPath(NatureSpirit.MOD_ID, "block/" + woodSet.getName() + "_planks");
    ResourceLocation sideTexture = NSCreate.id(palettesDir() + name);
    return connectedGlassPane(name, parent, () -> WOODEN_WINDOWS.get(woodSet.getWoodType().get()), sideTexture, sideTexture, topTexture, () -> RenderType::cutoutMipped, false).register();
  }

  public static BlockEntry<ConnectedGlassPaneBlock> woodenWindowPane(WoodSet woodSet, Supplier<? extends Block> parent) {
    return woodenWindowPane(woodSet, parent, () -> RenderType::cutoutMipped);
  }

  public static BlockEntry<ConnectedGlassPaneBlock> woodenWindowPane(WoodSet woodSet, Supplier<? extends Block> parent, Supplier<Supplier<RenderType>> renderType) {
    String woodName = woodSet.getName();
    String name = woodName + "_window";
    ResourceLocation topTexture = ResourceLocation.fromNamespaceAndPath(NatureSpirit.MOD_ID, "block/" + woodSet.getName() + "_planks");
    ResourceLocation sideTexture = NSCreate.id(palettesDir() + name);
    return connectedGlassPane(name, parent, () -> WOODEN_WINDOWS.get(woodSet.getWoodType().get()), sideTexture, sideTexture, topTexture, renderType, false).register();
  }

  private static BlockBuilder<ConnectedGlassPaneBlock, CreateRegistrate> connectedGlassPane(String name, Supplier<? extends Block> parent, Supplier<CTSpriteShiftEntry> ctshift, ResourceLocation sideTexture, ResourceLocation itemSideTexture, ResourceLocation topTexture, Supplier<Supplier<RenderType>> renderType, boolean colorless) {
    NonNullConsumer<? super ConnectedGlassPaneBlock> connectedTextures = ctshift == null ? ($) -> {
    } : CreateRegistrate.connectedTextures(() -> new GlassPaneCTBehaviour((CTSpriteShiftEntry)ctshift.get()));
    String CGPparents = "block/connected_glass_pane/";
    String prefix = name + "_pane_";
    Function<RegistrateBlockstateProvider, ModelFile> post = getPaneModelProvider(CGPparents, prefix, "post", sideTexture, topTexture);
    Function<RegistrateBlockstateProvider, ModelFile> side = getPaneModelProvider(CGPparents, prefix, "side", sideTexture, topTexture);
    Function<RegistrateBlockstateProvider, ModelFile> sideAlt = getPaneModelProvider(CGPparents, prefix, "side_alt", sideTexture, topTexture);
    Function<RegistrateBlockstateProvider, ModelFile> noSide = getPaneModelProvider(CGPparents, prefix, "noside", sideTexture, topTexture);
    Function<RegistrateBlockstateProvider, ModelFile> noSideAlt = getPaneModelProvider(CGPparents, prefix, "noside_alt", sideTexture, topTexture);
    NonNullBiConsumer<DataGenContext<Block, ConnectedGlassPaneBlock>, RegistrateBlockstateProvider> stateProvider = (c, p) -> p.paneBlock((IronBarsBlock)c.get(), (ModelFile)post.apply(p), (ModelFile)side.apply(p), (ModelFile)sideAlt.apply(p), (ModelFile)noSide.apply(p), (ModelFile)noSideAlt.apply(p));
    return glassPane(name, parent, itemSideTexture, topTexture, ConnectedGlassPaneBlock::new, renderType, connectedTextures, stateProvider, colorless);
  }

  private static Function<RegistrateBlockstateProvider, ModelFile> getPaneModelProvider(String CGPparents, String prefix, String partial, ResourceLocation sideTexture, ResourceLocation topTexture) {
    return (p) -> ((BlockModelBuilder)((BlockModelBuilder)p.models().withExistingParent(prefix + partial, NSCreate.id(CGPparents + partial))).texture("pane", sideTexture)).texture("edge", topTexture);
  }

  private static <G extends GlassPaneBlock> BlockBuilder<G, CreateRegistrate> glassPane(String name, Supplier<? extends Block> parent, ResourceLocation sideTexture, ResourceLocation topTexture, NonNullFunction<BlockBehaviour.Properties, G> factory, Supplier<Supplier<RenderType>> renderType, NonNullConsumer<? super G> connectedTextures, NonNullBiConsumer<DataGenContext<Block, G>, RegistrateBlockstateProvider> stateProvider, boolean colorless) {
    name = name + "_pane";
    ItemBuilder<BlockItem, BlockBuilder<G, CreateRegistrate>> itemBuilder = (REGISTRATE.block(name, factory)
            .onRegister(connectedTextures)).addLayer(renderType)
            .initialProperties(() -> Blocks.GLASS_PANE)
            .properties(NSCWindowGen::glassProperties)
            .properties((p) -> p.mapColor(((Block)parent.get()).defaultMapColor()))
            .blockstate(stateProvider).recipe((c, p) -> {
      ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, (ItemLike)c.get(), 16).pattern("###").pattern("###").define('#', (ItemLike)parent.get()).unlockedBy("has_ingredient", RegistrateRecipeProvider.has((ItemLike)parent.get())).save(p);
      if (colorless) {
        DataIngredient var10001 = DataIngredient.tag(Tags.Items.GLASS_PANES_COLORLESS);
        RecipeCategory var10002 = RecipeCategory.BUILDING_BLOCKS;
        Objects.requireNonNull(c);
        p.stonecutting(var10001, var10002, c::get);
      }

    })
            .loot((t, g) -> t.dropWhenSilkTouch(g)).item();
    if (colorless) {
      itemBuilder.tag(Tags.Items.GLASS_PANES, Tags.Items.GLASS_PANES_COLORLESS);
    } else {
      itemBuilder.tag(Tags.Items.GLASS_PANES);
    }

    BlockBuilder<G, CreateRegistrate> blockBuilder = (BlockBuilder)itemBuilder.model((c, p) -> p.generated(c, new ResourceLocation[]{sideTexture})).build();
    if (colorless) {
      blockBuilder.tag(new TagKey[]{net.neoforged.neoforge.common.Tags.Blocks.GLASS_PANES, net.neoforged.neoforge.common.Tags.Blocks.GLASS_PANES_COLORLESS});
    } else {
      blockBuilder.tag(new TagKey[]{net.neoforged.neoforge.common.Tags.Blocks.GLASS_PANES});
    }

    return blockBuilder;
  }


    public static CTSpriteShiftEntry vertical(String name) {
    return getCT(AllCTTypes.VERTICAL, name);
  }

  private static CTSpriteShiftEntry getCT(CTType type, String blockTextureName) {
    return getCT(type, blockTextureName, blockTextureName);
  }

  private static CTSpriteShiftEntry getCT(CTType type, String blockTextureName, String connectedTextureName) {
    return CTSpriteShifter.getCT(type, NSCreate.id("block/" + blockTextureName), NSCreate.id("block/" + connectedTextureName + "_connected"));
  }

  private static String palettesDir() {
    return "block/palettes/";
  }
}
