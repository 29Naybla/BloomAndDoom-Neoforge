package com.x29naybla.bloom_and_doom.common.registry;

import com.x29naybla.bloom_and_doom.BloomAndDoom;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.JukeboxSong;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class BnDSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, BloomAndDoom.MOD_ID);

    public static final Supplier<SoundEvent> WABBY_WABBO = registerSoundEvent("wabby_wabbo");
    public static final ResourceKey<JukeboxSong> MUSIC_DISC_WABBY_WABBO = createSong("music_disc.wabby_wabbo");

    public static final Supplier<SoundEvent> PLANT_PROJECTILE_HIT = registerSoundEvent("entity.plant_projectile.hit");
    public static final Supplier<SoundEvent> PLANT_PROJECTILE_THROW = registerSoundEvent("entity.plant_projectile.throw");
    public static final Supplier<SoundEvent> SEED_PACKET_HEAL = registerSoundEvent("item.seed_packet.heal");
    public static final Supplier<SoundEvent> SEED_PACKET_PLANT = registerSoundEvent("item.seed_packet.plant");
    public static final Supplier<SoundEvent> POTTED_PLANT_PLANT = registerSoundEvent("item.potted_plant.plant");
    public static final Supplier<SoundEvent> VILLAGER_WORK_GARDENER = registerSoundEvent("entity.villager.work_gardener");
    public static final Supplier<SoundEvent> SUNFLOWER_GENERATE = registerSoundEvent("entity.sunflower.generate");
    public static final Supplier<SoundEvent> SUN_SHROOM_GENERATE = registerSoundEvent("entity.sun_shroom.generate");
    public static final Supplier<SoundEvent> MARIGOLD_GENERATE = registerSoundEvent("entity.marigold.generate");
    public static final Supplier<SoundEvent> PEASHOOTER_SHOOT = registerSoundEvent("entity.peashooter.shoot");
    public static final Supplier<SoundEvent> SNOW_PEA_SHOOT = registerSoundEvent("entity.snow_pea.shoot");
    public static final Supplier<SoundEvent> REPEATER_SHOOT = registerSoundEvent("entity.repeater.shoot");
    public static final Supplier<SoundEvent> PUFF_SHROOM_SHOOT = registerSoundEvent("entity.puff_shroom.shoot");

    public static final DeferredHolder<SoundEvent, SoundEvent> POTATO_MINE_EXPLODE = registerSoundEvent("entity.potato_mine.explode");
    public static final DeferredHolder<SoundEvent, SoundEvent> DOOM_SHROOM_EXPLODE = registerSoundEvent("entity.doom_shroom.explode");

    public static final DeferredHolder<SoundEvent, SoundEvent> PLANT_GROW = registerSoundEvent("entity.plant.grow");
    public static final DeferredHolder<SoundEvent, SoundEvent> WATERING_CAN_USE = registerSoundEvent("item.watering_can.use");

    private static ResourceKey<JukeboxSong> createSong(String name){
        return ResourceKey.create(Registries.JUKEBOX_SONG, BloomAndDoom.locationWithBnDNamespace(name));
    }

    private static DeferredHolder<SoundEvent, SoundEvent> registerSoundEvent(String name){
        ResourceLocation id = BloomAndDoom.locationWithBnDNamespace(name);
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(id));
    }

    public static void register(IEventBus eventBus){
        SOUND_EVENTS.register(eventBus);
    }
}
