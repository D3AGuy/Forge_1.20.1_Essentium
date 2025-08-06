package net.mason.essentium.item;

import net.mason.essentium.Essentium;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class moditems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Essentium.MOD_ID);

    public static final RegistryObject<Item> Essentium_Dust = ITEMS.register("essentium_dust" ,
            () ->new Item(new Item.Properties()));
    public static final RegistryObject<Item> Raw_Essentium = ITEMS.register("raw_essentium" ,
            () ->new Item(new Item.Properties()));




    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }



}
