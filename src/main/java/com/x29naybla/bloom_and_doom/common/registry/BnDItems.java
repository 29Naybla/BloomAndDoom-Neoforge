package com.x29naybla.bloom_and_doom.common.registry;

import com.x29naybla.bloom_and_doom.BloomAndDoom;
import com.x29naybla.bloom_and_doom.common.FoodValues;
import com.x29naybla.bloom_and_doom.common.item.*;
import net.minecraft.world.item.BannerPatternItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SpawnEggItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import static com.x29naybla.bloom_and_doom.common.tag.BnDTags.BannerPatterns.BRAINZ;

public class BnDItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(BloomAndDoom.MOD_ID);

    public static final DeferredItem<Item> SUN = ITEMS.register("sun",
            () -> new SunItem(new Item.Properties()));
    public static final DeferredItem<Item> BRAIN = ITEMS.register("brain",
            () -> new Item(new Item.Properties().food(FoodValues.BRAIN)));

    public static final DeferredItem<Item> PLASTIC_CHUNKS = ITEMS.register("plastic_chunks",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> WHITE_PLASTIC = ITEMS.register("white_plastic",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> LIGHT_GRAY_PLASTIC = ITEMS.register("light_gray_plastic",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> GRAY_PLASTIC = ITEMS.register("gray_plastic",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> BLACK_PLASTIC = ITEMS.register("black_plastic",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> BROWN_PLASTIC = ITEMS.register("brown_plastic",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RED_PLASTIC = ITEMS.register("red_plastic",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ORANGE_PLASTIC = ITEMS.register("orange_plastic",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> YELLOW_PLASTIC = ITEMS.register("yellow_plastic",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> LIME_PLASTIC = ITEMS.register("lime_plastic",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> GREEN_PLASTIC = ITEMS.register("green_plastic",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CYAN_PLASTIC = ITEMS.register("cyan_plastic",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> LIGHT_BLUE_PLASTIC = ITEMS.register("light_blue_plastic",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> BLUE_PLASTIC = ITEMS.register("blue_plastic",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> PURPLE_PLASTIC = ITEMS.register("purple_plastic",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> MAGENTA_PLASTIC = ITEMS.register("magenta_plastic",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> PINK_PLASTIC = ITEMS.register("pink_plastic",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> SUNFLOWER_SEED_PACKET = ITEMS.register("sunflower_seed_packet",
            () -> new SeedPacketItem(BnDEntities.SUNFLOWER.get(), 2, 5, new Item.Properties()));
    public static final DeferredItem<Item> MARIGOLD_SEED_PACKET = ITEMS.register("marigold_seed_packet",
            () -> new SeedPacketItem(BnDEntities.MARIGOLD.get(), 2, 10, new Item.Properties()));

    public static final DeferredItem<Item> PEASHOOTER_SEED_PACKET = ITEMS.register("peashooter_seed_packet",
            () -> new SeedPacketItem(BnDEntities.PEASHOOTER.get(), 4, 5, new Item.Properties()));
    public static final DeferredItem<Item> SNOW_PEA_SEED_PACKET = ITEMS.register("snow_pea_seed_packet",
            () -> new SeedPacketItem(BnDEntities.SNOW_PEA.get(), 6, 5, new Item.Properties()));
    public static final DeferredItem<Item> REPEATER_SEED_PACKET = ITEMS.register("repeater_seed_packet",
            () -> new SeedPacketItem(BnDEntities.REPEATER.get(), 8, 5, new Item.Properties()));

    public static final DeferredItem<Item> WALL_NUT_SEED_PACKET = ITEMS.register("wall_nut_seed_packet",
            () -> new SeedPacketItem(BnDEntities.WALL_NUT.get(), 4, 20, new Item.Properties()));

    public static final DeferredItem<Item> POTATO_MINE_SEED_PACKET = ITEMS.register("potato_mine_seed_packet",
            () -> new SeedPacketItem(BnDEntities.POTATO_MINE.get(), 1, 20, new Item.Properties()));
    public static final DeferredItem<Item> JALAPENO_SEED_PACKET = ITEMS.register("jalapeno_seed_packet",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> COFFEE_BEAN_SEED_PACKET = ITEMS.register("coffee_bean_seed_packet",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CHOMPER_SEED_PACKET = ITEMS.register("chomper_seed_packet",
            () -> new SeedPacketItem(BnDEntities.CHOMPER.get(), 6, 5, new Item.Properties()));
    public static final DeferredItem<Item> BONK_CHOY_SEED_PACKET = ITEMS.register("bonk_choy_seed_packet",
            () -> new SeedPacketItem(BnDEntities.BONK_CHOY.get(), 6,5, new Item.Properties()));

    public static final DeferredItem<Item> SUN_SHROOM_SEED_PACKET = ITEMS.register("sun_shroom_seed_packet",
            () -> new SeedPacketItem(BnDEntities.SUN_SHROOM.get(), 1, 5, new Item.Properties()));
    public static final DeferredItem<Item> PUFF_SHROOM_SEED_PACKET = ITEMS.register("puff_shroom_seed_packet",
            () -> new SeedPacketItem(BnDEntities.PUFF_SHROOM.get(), 0, 5, new Item.Properties()));
    public static final DeferredItem<Item> FUME_SHROOM_SEED_PACKET = ITEMS.register("fume_shroom_seed_packet",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> HYPNO_SHROOM_SEED_PACKET = ITEMS.register("hypno_shroom_seed_packet",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> DOOM_SHROOM_SEED_PACKET = ITEMS.register("doom_shroom_seed_packet",
            () -> new SeedPacketItem(BnDEntities.DOOM_SHROOM.get(), 7, 35, new Item.Properties()));

    public static final DeferredItem<Item> POTTED_SPROUT = ITEMS.register("potted_sprout",
            () -> new PottedPlantItem(BnDEntities.SPROUT.get(), new Item.Properties()));
    public static final DeferredItem<Item> POTTED_SUNFLOWER = ITEMS.register("potted_sunflower",
            () -> new PottedPlantItem(BnDEntities.SUNFLOWER.get(), new Item.Properties()));
    public static final DeferredItem<Item> POTTED_MARIGOLD = ITEMS.register("potted_marigold",
            () -> new PottedPlantItem(BnDEntities.MARIGOLD.get(), new Item.Properties()));
    public static final DeferredItem<Item> POTTED_PEASHOOTER = ITEMS.register("potted_peashooter",
            () -> new PottedPlantItem(BnDEntities.PEASHOOTER.get(), new Item.Properties()));
    public static final DeferredItem<Item> POTTED_SNOW_PEA = ITEMS.register("potted_snow_pea",
            () -> new PottedPlantItem(BnDEntities.SNOW_PEA.get(), new Item.Properties()));
    public static final DeferredItem<Item> POTTED_REPEATER = ITEMS.register("potted_repeater",
            () -> new PottedPlantItem(BnDEntities.REPEATER.get(), new Item.Properties()));
    public static final DeferredItem<Item> POTTED_POTATO_MINE = ITEMS.register("potted_potato_mine",
            () -> new PottedPlantItem(BnDEntities.POTATO_MINE.get(), new Item.Properties()));
    public static final DeferredItem<Item> POTTED_BONK_CHOY = ITEMS.register("potted_bonk_choy",
            () -> new PottedPlantItem(BnDEntities.BONK_CHOY.get(), new Item.Properties()));
    public static final DeferredItem<Item> POTTED_SUN_SHROOM = ITEMS.register("potted_sun_shroom",
            () -> new PottedPlantItem(BnDEntities.SUN_SHROOM.get(), new Item.Properties()));
    public static final DeferredItem<Item> POTTED_PUFF_SHROOM = ITEMS.register("potted_puff_shroom",
            () -> new PottedPlantItem(BnDEntities.PUFF_SHROOM.get(), new Item.Properties()));

    public static final DeferredItem<Item> WHITE_WATERING_CAN = ITEMS.register("white_watering_can",
            () -> new WateringCanItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> LIGHT_GRAY_WATERING_CAN = ITEMS.register("light_gray_watering_can",
            () -> new WateringCanItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> GRAY_WATERING_CAN = ITEMS.register("gray_watering_can",
            () -> new WateringCanItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> BLACK_WATERING_CAN = ITEMS.register("black_watering_can",
            () -> new WateringCanItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> BROWN_WATERING_CAN = ITEMS.register("brown_watering_can",
            () -> new WateringCanItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> RED_WATERING_CAN = ITEMS.register("red_watering_can",
            () -> new WateringCanItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> ORANGE_WATERING_CAN = ITEMS.register("orange_watering_can",
            () -> new WateringCanItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> YELLOW_WATERING_CAN = ITEMS.register("yellow_watering_can",
            () -> new WateringCanItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> LIME_WATERING_CAN = ITEMS.register("lime_watering_can",
            () -> new WateringCanItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> GREEN_WATERING_CAN = ITEMS.register("green_watering_can",
            () -> new WateringCanItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> CYAN_WATERING_CAN = ITEMS.register("cyan_watering_can",
            () -> new WateringCanItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> LIGHT_BLUE_WATERING_CAN = ITEMS.register("light_blue_watering_can",
            () -> new WateringCanItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> BLUE_WATERING_CAN = ITEMS.register("blue_watering_can",
            () -> new WateringCanItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> PURPLE_WATERING_CAN = ITEMS.register("purple_watering_can",
            () -> new WateringCanItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> MAGENTA_WATERING_CAN = ITEMS.register("magenta_watering_can",
            () -> new WateringCanItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> PINK_WATERING_CAN = ITEMS.register("pink_watering_can",
            () -> new WateringCanItem(new Item.Properties().stacksTo(1)));

    public static final DeferredItem<Item> PEA = ITEMS.register("pea",
            () -> new PeaItem(new Item.Properties().stacksTo(16)));
    public static final DeferredItem<Item> FROZEN_PEA = ITEMS.register("frozen_pea",
            () -> new FrozenPeaItem(new Item.Properties().stacksTo(16)));
    public static final DeferredItem<Item> SPORE = ITEMS.register("spore",
            () -> new SporeItem(new Item.Properties().stacksTo(16)));

    public static final DeferredItem<Item> MUSIC_DISC_WABBY_WABBO = ITEMS.register("music_disc_wabby_wabbo",
            () -> new Item(new Item.Properties().rarity(Rarity.RARE).jukeboxPlayable(BnDSounds.MUSIC_DISC_WABBY_WABBO).stacksTo(1)));
    public static final DeferredItem<Item> ALMANAC = ITEMS.register("almanac",
            () -> new AlmanacItem(new Item.Properties()));
    public static final DeferredItem<Item> BRAINZ_BANNER_PATTERN = ITEMS.register("brainz_banner_pattern",
            () -> new BannerPatternItem(BRAINZ, new Item.Properties().stacksTo(1)));

    public static final DeferredItem<SpawnEggItem> ZOMBIE_WOLF_SPAWN_EGG = ITEMS.register("zombie_wolf_spawn_egg",
            () -> new DeferredSpawnEggItem(BnDEntities.ZOMBIE_WOLF, 14144467, 7969893, new Item.Properties()));

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
