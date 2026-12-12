package net.hibiscus.nscreate;

import com.simibubi.create.CreateClient;
import com.simibubi.create.foundation.block.connected.*;
import net.hibiscus.naturespirit.registration.NSBlocks;
import net.hibiscus.naturespirit.registration.sets.WoodSet;
import net.hibiscus.nscreate.registration.NSCWindowGen;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

import java.util.function.Supplier;

@EventBusSubscriber(modid = NSCreate.MODID, value = Dist.CLIENT)
public class NSCreateClient {

  @SubscribeEvent
  public static void onClientSetup(FMLClientSetupEvent event) {
    event.enqueueWork(() -> {
      for (WoodSet set : NSBlocks.getWoodSets()) {
        registerCTBehaviour(NSCWindowGen.id(set.getName()), () -> new HorizontalCTBehaviour(vertical("palettes/" + set.getName() + "_window")));
      }
    });
  }


  private static void registerCTBehaviour(ResourceLocation key, Supplier<ConnectedTextureBehaviour> behaviorSupplier) {
      CreateClient.MODEL_SWAPPER.getCustomBlockModels().register(key, (model) -> new CTModel(model, behaviorSupplier.get()));
  }

  public static CTSpriteShiftEntry vertical(String name) {
    return getCT(AllCTTypes.VERTICAL, name);
  }

  private static CTSpriteShiftEntry getCT(CTType type, String blockTextureName) {
    return getCT(type, blockTextureName, blockTextureName);
  }

  private static CTSpriteShiftEntry getCT(CTType type, String blockTextureName, String connectedTextureName) {
    return CTSpriteShifter.getCT(type, NSCWindowGen.id("block/" + blockTextureName), NSCWindowGen.id("block/" + connectedTextureName + "_connected"));
  }

}
