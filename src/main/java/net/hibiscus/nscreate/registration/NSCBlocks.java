package net.hibiscus.nscreate.registration;

import com.simibubi.create.content.decoration.palettes.WindowBlock;
import net.hibiscus.naturespirit.NatureSpirit;
import net.hibiscus.naturespirit.registration.NSRegistryHelper;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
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

    //SUGI and CYPRESS are big
    public static final DeferredBlock<Block> REDWOOD_WINDOW = registerBlock("redwood_window",
            () -> new WindowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS),true));

    public static void register(IEventBus eventBus){
        BLOCKS.register(eventBus);
    }
}
