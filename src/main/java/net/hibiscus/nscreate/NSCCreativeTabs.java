package net.hibiscus.nscreate;

import com.simibubi.create.content.decoration.palettes.WindowBlock;
import com.tterrag.registrate.util.entry.BlockEntry;
import net.hibiscus.naturespirit.config.NSConfig;
import net.hibiscus.naturespirit.registration.NSBlocks;
import net.hibiscus.naturespirit.registration.NSItemGroups;
import net.hibiscus.naturespirit.registration.compat.NSArtsAndCraftsCompat;
import net.hibiscus.nscreate.registration.NSCWindowGen;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

import static net.hibiscus.nscreate.registration.NSCBlocks.NSC_WOODEN_WINDOWS;

public class NSCCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, NSCreate.MOD_ID);

    static {
        CREATIVE_MODE_TAB.register("nsc_items",
                () -> CreativeModeTab.builder().icon(() -> new ItemStack(NSBlocks.SUGI.getSapling().get())).title(Component.translatable("creativetab.nscreate.items")).displayItems((itemDisplayParameters, output) -> {
                    output.accept(NSC_WOODEN_WINDOWS.get("redwood").asStack());
                }).build());
    }

    public static void register(){

    }
}
