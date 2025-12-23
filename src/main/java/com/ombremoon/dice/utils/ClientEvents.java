package com.ombremoon.dice.utils;


import com.ombremoon.dice.common.world.entity.D6Model;
import com.ombremoon.dice.common.world.entity.DiceEntityRenderer;
import com.ombremoon.dice.main.Constants;
import com.ombremoon.dice.main.Dice;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = Constants.MOD_ID, value = Dist.CLIENT)
public class ClientEvents {

	@SubscribeEvent
	public static void registerRenderers(EntityRenderersEvent.RegisterRenderers e) {
		e.registerEntityRenderer(Dice.DICE_ENTITY.get(), DiceEntityRenderer::new);
	}
	
	@SubscribeEvent
	public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions e) {
		e.registerLayerDefinition(D6Model.LAYER_LOCATION, D6Model::createBodyLayer);
	}
}
