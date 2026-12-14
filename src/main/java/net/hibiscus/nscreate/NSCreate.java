package net.hibiscus.nscreate;

import com.mojang.logging.LogUtils;
import com.simibubi.create.AllCreativeModeTabs;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.simibubi.create.foundation.item.ItemDescription;
import com.simibubi.create.foundation.item.KineticStats;
import com.simibubi.create.foundation.item.TooltipModifier;
import com.tterrag.registrate.util.nullness.NonNullSupplier;
import net.hibiscus.naturespirit.NatureSpirit;
import net.hibiscus.naturespirit.registration.NSBlocks;
import net.hibiscus.nscreate.registration.NSCBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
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
    private static final CreateRegistrate REGISTRATE;
  //public static final NonNullSupplier<CreateRegistrate> REGISTRATE = NonNullSupplier.lazy(() -> CreateRegistrate.create(MOD_ID));

    public NSCreate(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);
        //modEventBus.addListener(this::addCreative);
        NSCBlocks.register();
        //NSCCreativeTabs.register(modEventBus);

        REGISTRATE.setModEventBus(modEventBus);
        REGISTRATE.registerEventListeners(modEventBus);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event){
    }


    public static ResourceLocation id(String name) {
      return ResourceLocation.fromNamespaceAndPath(MOD_ID, name);
    }

    public static CreateRegistrate registrate() {
        return REGISTRATE;
    }

    static{
        REGISTRATE = ((CreateRegistrate) CreateRegistrate.create(NSCreate.MOD_ID).defaultCreativeTab( ResourceKey.create(Registries.CREATIVE_MODE_TAB, ResourceLocation.fromNamespaceAndPath(NatureSpirit.MOD_ID, "ns_item_group")) ));    }
}
