package net.hibiscus.nscreate.registration;

import com.simibubi.create.content.decoration.palettes.WindowBlock;
import net.hibiscus.naturespirit.NatureSpirit;
import net.hibiscus.naturespirit.registration.NSRegistryHelper;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class NSCBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(NatureSpirit.MOD_ID);

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block){
        return NSRegistryHelper.registerBlock(name, block);
    }

    public static final DeferredBlock<Block> BROWN_EGG_CRATE = registerBlock("brown_egg_crate",
            () -> new WindowBlock(BlockBehaviour.Properties.of()
                    .strength(1f)
                    .sound(SoundType.ANCIENT_DEBRIS),true));

    public static void register(IEventBus eventBus){
        BLOCKS.register(eventBus);
    }
}
