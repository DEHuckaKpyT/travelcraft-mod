package io.github.dehuckakpyt.minecraft.travelcraft.enchantment.impl;


import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.enchantment.Enchantment;
import org.jetbrains.annotations.NotNull;

/**
 * @author Denis Matytsin
 */
public class TravelerBlessingEnchantment extends Enchantment {

    public TravelerBlessingEnchantment() {
        super(new EnchantmentDefinition(
                ItemTags.FOOT_ARMOR_ENCHANTABLE,   // поддерживаемые предметы (ботинки)
                java.util.Optional.of(ItemTags.FOOT_ARMOR_ENCHANTABLE), // основные предметы
                10,  //5                               // "вес" в таблице зачарований
                1,                                 // максимальный уровень
                new Cost(10, 8),  // minCost
                new Cost(30, 10), // maxCost
                1,                                 // стоимость починки на наковальне
                FeatureFlags.VANILLA_SET,          // фичи (оставляем ванильный набор)
                new EquipmentSlot[]{EquipmentSlot.FEET} // на какие слоты действует
        ));
    }
    @Override
    protected boolean checkCompatibility(@NotNull Enchantment other) {
        return true; // позволяет совместимость со стандартными зачарованиями
    }
}
