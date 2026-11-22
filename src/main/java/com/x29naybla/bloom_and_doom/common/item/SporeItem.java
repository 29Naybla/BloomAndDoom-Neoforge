package com.x29naybla.bloom_and_doom.common.item;

import com.x29naybla.bloom_and_doom.common.entity.projectile.SporeProjectile;
import com.x29naybla.bloom_and_doom.common.registry.BnDSounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class SporeItem extends Item {
    public SporeItem(Properties properties) {
        super(properties);
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(Level level, Player player, @NotNull InteractionHand pUsedHand){
        ItemStack itemStack = player.getItemInHand(pUsedHand);
        level.playSound(null, player.getX(), player.getY(), player.getZ(), BnDSounds.PLANT_PROJECTILE_THROW.get(), SoundSource.PLAYERS, 1.0F, 1.0F / (level.getRandom().nextFloat() * 0.4F + 1.2F));
        if(!level.isClientSide){
            SporeProjectile pea = new SporeProjectile(level, player);
            pea.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, 1.5F, 0F);
            level.addFreshEntity(pea);
        }

        player.awardStat(Stats.ITEM_USED.get(this));
        if (!player.getAbilities().instabuild){
            itemStack.shrink(1);
        }

        return InteractionResultHolder.sidedSuccess(itemStack, level.isClientSide());
    }
}
