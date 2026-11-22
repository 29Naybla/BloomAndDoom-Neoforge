package com.x29naybla.bloom_and_doom.common.entity.plant;

import com.x29naybla.bloom_and_doom.common.entity.ShootingPlant;
import com.x29naybla.bloom_and_doom.common.registry.BnDItems;
import com.x29naybla.bloom_and_doom.common.tag.BnDTags;
import com.x29naybla.bloom_and_doom.common.entity.projectile.FrozenPeaProjectile;
import com.x29naybla.bloom_and_doom.common.registry.BnDSounds;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class SnowPea extends ShootingPlant {
    //Properties
    public SnowPea(EntityType<? extends SnowPea> entityType, Level level) {
        super(entityType, level, BnDTags.Items.SUSTAINS_SNOW_PEAS, BnDItems.SNOW_PEA_SEED_PACKET.toStack(), BnDItems.POTTED_SNOW_PEA.toStack());
    }

    //Goals and AI
    @Override
    public void performRangedAttack(@NotNull LivingEntity target, float distanceFactor) {
        FrozenPeaProjectile pea = new FrozenPeaProjectile(this.level(), this);
        double d0 = target.getEyeY() - (double)1.1F;
        double d1 = target.getX() - this.getX();
        double d2 = d0 - pea.getY();
        double d3 = target.getZ() - this.getZ();
        double d4 = Math.sqrt(d1 * d1 + d3 * d3) * (double)0.2F;
        pea.shoot(d1, d2 + d4, d3, 1.6F, 0F);
        this.playSound(BnDSounds.SNOW_PEA_SHOOT.get(), 0.75F, 0.4F / (this.getRandom().nextFloat() * 0.4F + 0.8F));
        this.level().addFreshEntity(pea);
    }
}
