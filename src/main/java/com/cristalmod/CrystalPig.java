package com.cristalmod;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

/** O Porco de Cristal: um bichinho pacifico que brilha e solta fragmentos de ametista. */
public class CrystalPig extends PathfinderMob {

	public CrystalPig(EntityType<? extends PathfinderMob> type, Level level) {
		super(type, level);
	}

	@Override
	protected void registerGoals() {
		// Quanto menor o numero, maior a prioridade.
		this.goalSelector.addGoal(0, new FloatGoal(this));                     // nao se afoga
		this.goalSelector.addGoal(1, new PanicGoal(this, 1.5));                // corre quando leva dano
		this.goalSelector.addGoal(2, new TemptGoal(this, 1.2, Ingredient.of(Items.AMETHYST_SHARD), false)); // segue ametista
		this.goalSelector.addGoal(3, new WaterAvoidingRandomStrollGoal(this, 1.0)); // passeia
		this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 6.0f));
		this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));
	}

	public static AttributeSupplier.Builder createAttributes() {
		return Mob.createMobAttributes()
			.add(Attributes.MAX_HEALTH, 10.0)
			.add(Attributes.MOVEMENT_SPEED, 0.25);
	}

	@Override
	public void aiStep() {
		super.aiStep();
		// Solta faiscas de vez em quando (so no lado do cliente, e so visual).
		if (this.level().isClientSide && this.random.nextInt(15) == 0) {
			this.level().addParticle(ParticleTypes.END_ROD,
				this.getRandomX(0.6), this.getRandomY(), this.getRandomZ(0.6), 0.0, 0.02, 0.0);
		}
	}

	@Override protected SoundEvent getAmbientSound() { return SoundEvents.AMETHYST_BLOCK_CHIME; }
	@Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.AMETHYST_BLOCK_HIT; }
	@Override protected SoundEvent getDeathSound() { return SoundEvents.AMETHYST_BLOCK_BREAK; }
	@Override protected void playStepSound(BlockPos pos, BlockState state) { this.playSound(SoundEvents.AMETHYST_BLOCK_STEP, 0.15f, 1.0f); }
}
