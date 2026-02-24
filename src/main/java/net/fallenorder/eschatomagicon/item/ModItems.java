package net.fallenorder.eschatomagicon.item;

import net.fallenorder.eschatomagicon.Eschatomagicon;
import net.fallenorder.eschatomagicon.item.tutorial.OreDetectorItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems
{
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Eschatomagicon.MODID);

    public static final RegistryObject<Item> SOLID_AETHER = ITEMS.register("solid_aether",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> AETHER = ITEMS.register("aether",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> AETHER_INGOT = ITEMS.register("aether_ingot",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> AETHER_WASTE_INGOT = ITEMS.register("aether_waste_ingot",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> AKANITE_INGOT = ITEMS.register("akanite_ingot",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> RAW_AKANITE = ITEMS.register("raw_akanite",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> AKANITE_NUGGET = ITEMS.register("akanite_nugget",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> AKANID_INGOT = ITEMS.register("akanid_ingot",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> AONITE_INGOT = ITEMS.register("aonite_ingot",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> ORE_DETECTOR = ITEMS.register("ore_detector",
            () -> new OreDetectorItem(new Item.Properties().durability(100)));

    public static final RegistryObject<Item> AOMARU = ITEMS.register("aomaru",
            () -> new Item(new Item.Properties().food(ModFoods.AOMARU)));

    public static void register(IEventBus eventBus)
    {
        ITEMS.register(eventBus);
    }
}
