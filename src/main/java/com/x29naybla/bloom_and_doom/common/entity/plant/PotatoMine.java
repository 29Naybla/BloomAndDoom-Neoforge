package com.x29naybla.bloom_and_doom.common.entity.plant;

import com.x29naybla.bloom_and_doom.common.entity.ExplosivePlant;
import com.x29naybla.bloom_and_doom.common.registry.BnDItems;
import com.x29naybla.bloom_and_doom.common.tag.BnDTags;
import com.x29naybla.bloom_and_doom.common.registry.BnDSounds;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

public class PotatoMine extends ExplosivePlant {
    public AnimationState armingAnimationState = new AnimationState();
    public AnimationState idleAnimationState = new AnimationState();
    protected static final EntityDataAccessor<Boolean> ARMED = SynchedEntityData.defineId(PotatoMine.class, EntityDataSerializers.BOOLEAN);
    public int armingTime = 0;
    public int maxArmingTime = 40;

    //Properties
    public PotatoMine(EntityType<? extends PotatoMine> entityType, Level level) {
        super(entityType, level, BnDTags.Items.SUSTAINS_POTATO_MINES, BnDItems.POTATO_MINE_SEED_PACKET.toStack(), BnDItems.POTTED_POTATO_MINE.toStack(), 1, 180, BnDSounds.POTATO_MINE_EXPLODE);
    }

    //Goals and AI
    public void tick() {
        if(this.isAlive()){
            if (!getArmed()){
                this.armingTime += 1;
            }

            if (this.armingTime < 0) this.armingTime = 0;

            if (getArmed() || this.armingTime >= maxArmingTime){
                this.armingTime = maxArmingTime;
                setArmed(true);
            }
            if (this.armingTime >= (maxArmingTime-2) && !getArmed()) this.clientDiggingParticles(this.armingAnimationState);
        }
        super.tick();
    }

    private void clientDiggingParticles(AnimationState animationState) {
        if ((float)animationState.getAccumulatedTime() < 4500.0F) {
            RandomSource randomsource = this.getRandom();
            BlockState blockstate = this.getBlockStateOn();
            if (blockstate.getRenderShape() != RenderShape.INVISIBLE) {
                for (int i = 0; i < 30; i++) {
                    double d0 = this.getX() + (double) Mth.randomBetween(randomsource, -0.7F, 0.7F);
                    double d1 = this.getY();
                    double d2 = this.getZ() + (double)Mth.randomBetween(randomsource, -0.7F, 0.7F);
                    this.level().addParticle(new BlockParticleOption(ParticleTypes.BLOCK, blockstate), d0, d1, d2, 0.0, 0.0, 0.0);
                }
            }
        }
    }

    @Override
    public void aiStep() {
        super.aiStep();
        this.armingAnimationState.animateWhen(!getArmed(), tickCount);
        this.idleAnimationState.animateWhen(isAlive() && getArmed(), tickCount);
    }

    //Data
    public boolean getArmed(){
        return this.entityData.get(ARMED);
    }

    public void setArmed(boolean bool) {
        this.entityData.set(ARMED, bool);
    }

    protected void defineSynchedData(SynchedEntityData.@NotNull Builder builder) {
        super.defineSynchedData(builder);
        builder.define(ARMED, false);
    }

    public void readAdditionalSaveData(@NotNull CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        setArmed(compound.getBoolean("Armed"));
    }

    public void addAdditionalSaveData(@NotNull CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putBoolean("Armed", getArmed());
    }
}
