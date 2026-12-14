package net.hibiscus.nscreate.datagen;

import com.simibubi.create.AllTags;
import net.hibiscus.natures_spirit.blocks.CoconutBlock;
import net.hibiscus.natures_spirit.registration.NSBlocks;
import net.hibiscus.nscreate.NSCreate;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class NSCBlockTags extends BlockTagsProvider {

    public NSCBlockTags(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, NSCreate.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(AllTags.AllBlockTags.SAFE_NBT.tag).add(NSBlocks.PIZZA_BLOCK.get());
        tag(AllTags.AllBlockTags.TREE_ATTACHMENTS.tag)
                .add(NSBlocks.COCONUT_BLOCK.get())
                .add(NSBlocks.OLIVE_BRANCH.get())
                .add(NSBlocks.WILLOW_TREE_SET.getVines().get())
                .add(NSBlocks.WHITE_WISTERIA_TREE_SET.getVines().get())
                .add(NSBlocks.PINK_WISTERIA_TREE_SET.getVines().get())
                .add(NSBlocks.PURPLE_WISTERIA_TREE_SET.getVines().get())
                .add(NSBlocks.BLUE_WISTERIA_TREE_SET.getVines().get())
                .add(NSBlocks.WHITE_WISTERIA_TREE_SET.getVinesPlant().get())
                .add(NSBlocks.PINK_WISTERIA_TREE_SET.getVinesPlant().get())
                .add(NSBlocks.PURPLE_WISTERIA_TREE_SET.getVinesPlant().get())
                .add(NSBlocks.BLUE_WISTERIA_TREE_SET.getVinesPlant().get());
    }
}
