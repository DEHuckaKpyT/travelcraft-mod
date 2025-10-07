package io.github.dehuckakpyt.minecraft.travelcraft.enchantment;


import io.github.dehuckakpyt.minecraft.travelcraft.enchantment.impl.TravelerBlessingEnchantment;
import net.minecraft.enchantment.Enchantment;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

import static io.github.dehuckakpyt.minecraft.travelcraft.Travelcraft.MOD_ID;

/**
 * @author Denis Matytsin
 */
public class ModEnchantments {
    public static final DeferredRegister<Enchantment> ENCHANTMENTS = DeferredRegister.create(ForgeRegistries.ENCHANTMENTS, MOD_ID);

    public static final RegistryObject<Enchantment> TRAVELER_BLESSING = ENCHANTMENTS.register("traveler_blessing", TravelerBlessingEnchantment::new);

    public static void register(IEventBus bus) {
        ENCHANTMENTS.register(bus);
    }
}
