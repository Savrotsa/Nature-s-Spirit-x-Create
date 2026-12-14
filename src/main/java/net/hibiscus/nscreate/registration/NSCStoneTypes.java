package net.hibiscus.nscreate.registration;

import com.simibubi.create.AllTags;
import com.simibubi.create.Create;
import com.simibubi.create.content.decoration.palettes.PaletteBlockPattern;
import com.tterrag.registrate.util.nullness.NonNullSupplier;
import net.createmod.catnip.lang.Lang;
import net.hibiscus.naturespirit.registration.NSBlocks;
import net.hibiscus.nscreate.NSCreate;
import net.hibiscus.nscreate.registration.NSCPaletteStones;
import com.simibubi.create.foundation.data.CreateRegistrate;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.MapColor;

import java.util.function.Function;
import java.util.function.Supplier;

public enum NSCStoneTypes {
    //TRAVERTINE(NSCPaletteBlockPattern.VANILLA_RANGE, (r) -> r.paletteStoneBlock("travertine", () -> Blocks.DEEPSLATE, true, false).properties((p) -> p.destroyTime(1.5F).mapColor(MapColor.COLOR_LIGHT_GRAY)).register()),
    //CHERT(NSCPaletteBlockPattern.VANILLA_RANGE, (r) -> r.paletteStoneBlock("chert", () -> Blocks.DEEPSLATE, true, false).properties((p) -> p.destroyTime(0.9F).mapColor(MapColor.WOOD)).register());
    TRAVERTINE(NSCPaletteBlockPattern.STANDARD_RANGE, (r) -> () -> NSBlocks.TRAVERTINE.getBase()::get)/*,
    CHERT(NSCPaletteBlockPattern.STANDARD_RANGE, (r) -> () -> NSBlocks.CHERT.getBase()::get)*/;

    private Function<CreateRegistrate, Supplier<NonNullSupplier<Block>>> factory;
    private NSCPaletteStones variants;
    public NonNullSupplier<Block> baseBlock;
    public NSCPaletteBlockPattern[] variantTypes;
    public TagKey<Item> materialTag;

    private NSCStoneTypes(NSCPaletteBlockPattern[] variantTypes, Function<CreateRegistrate, Supplier<NonNullSupplier<Block>>> factory) {
        this.factory = factory;
        this.variantTypes = variantTypes;
    }

    public NonNullSupplier<Block> getBaseBlock() {
        return this.baseBlock;
    }

    public NSCPaletteStones getVariants() {
        return this.variants;
    }

    public static void register(CreateRegistrate registrate) {
        for(NSCStoneTypes paletteStoneVariants : values()) {
            paletteStoneVariants.baseBlock = paletteStoneVariants.factory.apply(registrate).get();
            String id = Lang.asId(paletteStoneVariants.name());
            paletteStoneVariants.materialTag = AllTags.optionalTag(BuiltInRegistries.ITEM, Create.asResource("stone_types/" + id));
            paletteStoneVariants.variants = new NSCPaletteStones(id, paletteStoneVariants);
        }

    }
}
