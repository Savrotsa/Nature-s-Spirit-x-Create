package net.hibiscus.nscreate.registration;

import com.simibubi.create.content.decoration.palettes.WindowBlock;
import com.tterrag.registrate.util.entry.BlockEntry;
import net.hibiscus.naturespirit.registration.NSBlocks;
import net.minecraft.world.level.block.Block;

import static net.hibiscus.nscreate.NSCreate.REGISTRATE;

public class NSCBlocks {

    //SUGI and CYPRESS are big
    public static final BlockEntry<WindowBlock> REDWOOD_WINDOW = NSCWindowGen.woodenWindowBlock(NSBlocks.REDWOOD);

//    public static final BlockEntry<Block> BROWN_EGG_CRATE = REGISTRATE.get().block("brown_egg_crate", Block::new).register();

    public static void register(){
      System.out.println(REDWOOD_WINDOW);
    }
}
