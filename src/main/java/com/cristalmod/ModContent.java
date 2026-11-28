package com.cristalmod;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

/** Aqui ficam registrados (cadastrados no jogo) o bloco, a ferramenta e o mob. */
public class ModContent {

	// ---------- BLOCO ----------
	public static final Block CRYSTAL_BLOCK = Registry.register(
		BuiltInRegistries.BLOCK, CristalMod.id("crystal_block"),
		new Block(BlockBehaviour.Properties.of()
			.strength(3.0f, 6.0f)          // dureza, resistencia a explosao
			.sound(SoundType.AMETHYST)
			.lightLevel(state -> 12)       // emite luz nivel 12
			.requiresCorrectToolForDrops()));

	public static final Item CRYSTAL_BLOCK_ITEM = Registry.register(
		BuiltInRegistries.ITEM, CristalMod.id("crystal_block"),
		new BlockItem(CRYSTAL_BLOCK, new Item.Properties()));

	// ---------- FERRAMENTA ----------
	public static final Item CRYSTAL_PICKAXE = Registry.register(
		BuiltInRegistries.ITEM, CristalMod.id("crystal_pickaxe"),
		new PickaxeItem(CrystalTier.INSTANCE, new Item.Properties()
			.attributes(PickaxeItem.createAttributes(CrystalTier.INSTANCE, 1.0f, -2.8f))));

	// ---------- MOB ----------
	public static final EntityType<CrystalPig> CRYSTAL_PIG = Registry.register(
		BuiltInRegistries.ENTITY_TYPE, CristalMod.id("crystal_pig"),
		EntityType.Builder.of(CrystalPig::new, MobCategory.CREATURE)
			.sized(0.9f, 0.9f)             // largura e altura da hitbox
			.build("crystal_pig"));

	public static final Item CRYSTAL_PIG_SPAWN_EGG = Registry.register(
		BuiltInRegistries.ITEM, CristalMod.id("crystal_pig_spawn_egg"),
		new SpawnEggItem(CRYSTAL_PIG, 0x6FE3F0, 0xB07CFF, new Item.Properties()));

	public static void register() {
		// So de chamar este metodo, o Java carrega a classe e registra tudo acima.
		FabricDefaultAttributeRegistry.register(CRYSTAL_PIG, CrystalPig.createAttributes());
	}
}
