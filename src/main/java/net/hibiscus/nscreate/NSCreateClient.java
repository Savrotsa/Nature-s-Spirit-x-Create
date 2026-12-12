package net.hibiscus.nscreate;

import com.simibubi.create.CreateClient;
import com.simibubi.create.foundation.block.connected.*;
import net.hibiscus.nscreate.registration.NSCBlocks;
import net.hibiscus.nscreate.registration.NSCWindowGen;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

import java.util.function.Supplier;

@EventBusSubscriber(modid = NSCreate.MOD_ID, value = Dist.CLIENT)
public class NSCreateClient {

  @SubscribeEvent
  public static void onClientSetup(FMLClientSetupEvent event) {
    event.enqueueWork(() -> {
//      for (WoodSet set : NSBlocks.getWoodSets()) {
//      }
    });
  }

}
