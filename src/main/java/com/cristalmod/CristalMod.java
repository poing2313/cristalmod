package com.cristalmod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.Heightmap;

public class CristalMod implements ModInitializer {
	public static final String MOD_ID = "cristalmod";

	public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}

	@Override
	public void onInitialize() {
		ModContent.register();

		// Onde o porco pode nascer naturalmente: planicies, florestas e prados.
		SpawnPlacements.register(ModContent.CRYSTAL_PIG, SpawnPlacementTypes.ON_GROUND,
			Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Mob::checkMobSpawnRules);
		BiomeModifications.addSpawn(
			BiomeSelectors.includeByKey(Biomes.PLAINS, Biomes.FOREST, Biomes.MEADOW),
			MobCategory.CREATURE, ModContent.CRYSTAL_PIG, 10, 2, 4); // peso, grupo min, grupo max

		// Coloca tudo nas abas do modo criativo.
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.BUILDING_BLOCKS)
			.register(e -> e.accept(ModContent.CRYSTAL_BLOCK_ITEM));
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
			.register(e -> e.accept(ModContent.CRYSTAL_PICKAXE));
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.SPAWN_EGGS)
			.register(e -> e.accept(ModContent.CRYSTAL_PIG_SPAWN_EGG));
	}
}
