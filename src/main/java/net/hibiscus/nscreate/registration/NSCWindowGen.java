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
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;

import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;

public class NSCWindowGen {


    public static ResourceLocation id (String id) {
        return ResourceLocation.fromNamespaceAndPath(NatureSpirit.MOD_ID, id);
    }

    public static WindowBlock windowBlock() {return new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).strength(1f).sound(SoundType.ANCIENT_DEBRIS), true);}
}
