package io.github.dehuckakpyt.minecraft.travelcraft.item;


import net.minecraft.item.ArmorItem;
import net.minecraft.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

import static io.github.dehuckakpyt.minecraft.travelcraft.Travelcraft.MOD_ID;
import static net.minecraft.inventory.EquipmentSlotType.FEET;
import static net.minecraft.item.ArmorMaterial.LEATHER;
import static net.minecraft.item.ItemGroup.TAB_COMBAT;

/**
 * @author Denis Matytsin
 */
public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MOD_ID);

    public static final RegistryObject<Item> TRAVELER_BOOTS = ITEMS.register("traveler_boots", () -> new ArmorItem(LEATHER, FEET, new Item.Properties().tab(TAB_COMBAT)));

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
