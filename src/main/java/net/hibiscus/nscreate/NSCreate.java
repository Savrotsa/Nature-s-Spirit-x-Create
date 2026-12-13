package net.hibiscus.nscreate;

import com.mojang.logging.LogUtils;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.tterrag.registrate.util.nullness.NonNullSupplier;
import net.hibiscus.naturespirit.NatureSpirit;
import net.hibiscus.nscreate.registration.NSCBlocks;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import org.slf4j.Logger;


// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(NSCreate.MOD_ID)
public class NSCreate {
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "nscreate";
    public static final Logger LOGGER = LogUtils.getLogger();

  public static final NonNullSupplier<CreateRegistrate> REGISTRATE = NonNullSupplier.lazy(() -> CreateRegistrate.create(MOD_ID));

    public NSCreate(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);
        NSCBlocks.register();
        NSCCreativeTabs.register();

        REGISTRATE.get().setModEventBus(modEventBus);
        REGISTRATE.get().registerEventListeners(modEventBus);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {

    }

    public static ResourceLocation id(String name) {
      return ResourceLocation.fromNamespaceAndPath(MOD_ID, name);
    }
}
