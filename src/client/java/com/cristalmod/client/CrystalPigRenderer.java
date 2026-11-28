package com.cristalmod.client;

import com.cristalmod.CristalMod;
import com.cristalmod.CrystalPig;
import net.minecraft.client.model.PigModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

/** Usa o modelo 3D do porco vanilla, mas com a nossa textura de cristal. */
public class CrystalPigRenderer extends MobRenderer<CrystalPig, PigModel<CrystalPig>> {
	private static final ResourceLocation TEXTURE = CristalMod.id("textures/entity/crystal_pig.png");

	public CrystalPigRenderer(EntityRendererProvider.Context context) {
		super(context, new PigModel<>(context.bakeLayer(ModelLayers.PIG)), 0.7f);
	}

	@Override
	public ResourceLocation getTextureLocation(CrystalPig entity) {
		return TEXTURE;
	}
}
