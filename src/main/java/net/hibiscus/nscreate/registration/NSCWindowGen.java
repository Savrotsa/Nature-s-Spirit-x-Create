package net.hibiscus.nscreate.registration;

import com.simibubi.create.Create;
import com.simibubi.create.content.decoration.palettes.WindowBlock;
import com.simibubi.create.foundation.block.connected.*;
import net.hibiscus.naturespirit.NatureSpirit;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;

import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;

public class NSCWindowGen {
    public static CTSpriteShiftEntry vertical(String name) {
        return getCT(AllCTTypes.VERTICAL, name);
    }

    private static CTSpriteShiftEntry getCT(CTType type, String blockTextureName) {
        return getCT(type, blockTextureName, blockTextureName);
    }

    public static ResourceLocation id (String id) {
        return ResourceLocation.fromNamespaceAndPath(NatureSpirit.MOD_ID, id);
    }

    private static CTSpriteShiftEntry getCT(CTType type, String blockTextureName, String connectedTextureName) {
        return CTSpriteShifter.getCT(type, id("block/" + blockTextureName), id("block/" + connectedTextureName + "_connected"));
    }




    private static BlockBehaviour.Properties glassProperties(BlockBehaviour.Properties p) {
        return p.isValidSpawn(NSCWindowGen::never).isRedstoneConductor(NSCWindowGen::never).isSuffocating(NSCWindowGen::never).isViewBlocking(NSCWindowGen::never);
    }

    private static boolean never(BlockState p_235436_0_, BlockGetter p_235436_1_, BlockPos p_235436_2_) {
        return false;
    }

    private static Boolean never(BlockState p_235427_0_, BlockGetter p_235427_1_, BlockPos p_235427_2_, EntityType<?> p_235427_3_) {
        return false;
    }

    public static WindowBlock woodenWindowBlock(WoodType woodType, Block planksBlock) {
        return woodenWindowBlock(woodType, planksBlock, () -> RenderType::cutoutMipped, false);
    }

    public static WindowBlock woodenWindowBlock(WoodType woodType, Block planksBlock, Supplier<Supplier<RenderType>> renderType, boolean translucent) {
        String woodName = woodType.name();
        String name = woodName + "_window";
        Function<String, ResourceLocation> end_texture = ($) -> ResourceLocation.withDefaultNamespace("block/" + woodName + "_planks");
        Function<String, ResourceLocation> side_texture = (n) -> {
            String var10000 = palettesDir();
            return Create.asResource(var10000 + n);
        };
        Objects.requireNonNull(planksBlock);
        return windowBlock(name, () -> planksBlock, () -> vertical("palettes/" + woodType.name() + "_window"), renderType, translucent, end_texture, side_texture, planksBlock::defaultMapColor);
    }

    public static WindowBlock windowBlock(String name, Supplier<? extends ItemLike> ingredient, Supplier<CTSpriteShiftEntry> ct, Supplier<Supplier<RenderType>> renderType, boolean translucent, Function<String, ResourceLocation> endTexture, Function<String, ResourceLocation> sideTexture, Supplier<MapColor> color) {
        //CreateRegistrate.connectedTextures(() -> new HorizontalCTBehaviour((CTSpriteShiftEntry)ct.get()));

        return (new WindowBlock(BlockBehaviour.Properties.of()
                .strength(1f).sound(SoundType.ANCIENT_DEBRIS), translucent));
    }



    private static String palettesDir() {
        return "block/palettes/";
    }
}
