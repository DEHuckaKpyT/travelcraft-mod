package io.github.dehuckakpyt.minecraft.travelcraft.item;


import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import static io.github.dehuckakpyt.minecraft.travelcraft.Travelcraft.MOD_ID;
import static net.minecraft.world.item.ArmorItem.Type.BOOTS;
import static net.minecraft.world.item.ArmorMaterials.LEATHER;

/**
 * @author Denis Matytsin
 */
public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MOD_ID);

    public static final RegistryObject<Item> TRAVELER_BOOTS = ITEMS.register("traveler_boots", () -> new ArmorItem(LEATHER, BOOTS, new Item.Properties()));

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
