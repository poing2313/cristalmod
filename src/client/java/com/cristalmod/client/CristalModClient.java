package com.cristalmod.client;

import com.cristalmod.ModContent;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class CristalModClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// Diz ao jogo como desenhar o porco de cristal.
		EntityRendererRegistry.register(ModContent.CRYSTAL_PIG, CrystalPigRenderer::new);
	}
}
