package com.cristalmod;

import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;

/** Define o "material" da picareta: durabilidade, velocidade, dano etc. */
public enum CrystalTier implements Tier {
	INSTANCE;

	@Override public int getUses() { return 1200; }          // durabilidade (diamante = 1561)
	@Override public float getSpeed() { return 8.0f; }       // velocidade de mineracao (diamante = 8)
	@Override public float getAttackDamageBonus() { return 2.5f; }
	@Override public TagKey<Block> getIncorrectBlocksForDrops() { return BlockTags.INCORRECT_FOR_DIAMOND_TOOL; }
	@Override public int getEnchantmentValue() { return 18; } // quanto maior, melhores encantamentos
	@Override public Ingredient getRepairIngredient() { return Ingredient.of(Items.AMETHYST_SHARD); }
}
