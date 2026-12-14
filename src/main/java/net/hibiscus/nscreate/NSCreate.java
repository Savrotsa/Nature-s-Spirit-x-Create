package net.hibiscus.nscreate;

import com.mojang.logging.LogUtils;
import com.simibubi.create.foundation.data.CreateRegistrate;
import net.hibiscus.natures_spirit.util.NSNeoItemGroups;
import net.hibiscus.nscreate.registration.NSCBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import org.slf4j.Logger;


@Mod(NSCreate.MOD_ID)
public class NSCreate {
    public static final String MOD_ID = "nscreate";
    public static final Logger LOGGER = LogUtils.getLogger();
    private static final CreateRegistrate REGISTRATE;

    public NSCreate(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
        NSCBlocks.register();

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
        REGISTRATE = CreateRegistrate.create(NSCreate.MOD_ID).defaultCreativeTab(NSNeoItemGroups.NS_ITEM_GROUP.getKey());
    }
}
