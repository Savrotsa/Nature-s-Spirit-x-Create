package net.hibiscus.nscreate;

import net.hibiscus.nscreate.registration.NSCBlocks;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(NSCreate.MODID)
public class NSCreate {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "nscreate";



    public NSCreate(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);



        NSCBlocks.register(modEventBus);

        modEventBus.addListener(this::addCreative);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {

    }

    /*
    @SubscribeEvent
    public static void onRegister(final RegisterEvent event) {
        for (WoodSet woodSet : NSBlocks.getWoodSets()){
            CreateRegistrate.connectedTextures(() -> new HorizontalCTBehaviour((CTSpriteShiftEntry) NSCWindowGen.vertical("palettes/" + woodSet.getName() + "_window")));
        }
    }
    */

    private void addCreative(BuildCreativeModeTabContentsEvent event) {

    }
}
