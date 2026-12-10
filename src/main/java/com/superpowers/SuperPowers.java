package com.superpowers;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.CreativeModeTabs;

@Mod(SuperPowers.MODID)
public class SuperPowers {
    public static final String MODID = "superpowers";
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);

    public static final RegistryObject<Item> PORTAL_WAND = ITEMS.register("portal_wand",
            () -> new PortalWand(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> ELEMENTAL_CORE = ITEMS.register("elemental_core",
            () -> new ElementalCore(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> DARK_ORB = ITEMS.register("dark_orb",
            () -> new DarkOrb(new Item.Properties().stacksTo(1)));

    public SuperPowers() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ITEMS.register(bus);
        bus.addListener(this::addCreative);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(PORTAL_WAND);
            event.accept(ELEMENTAL_CORE);
            event.accept(DARK_ORB);
        }
    }
}