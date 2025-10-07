package io.github.dehuckakpyt.minecraft.travelcraft.enchantment.impl;


import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentType;
import net.minecraft.inventory.EquipmentSlotType;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ItemStack;

import javax.annotation.ParametersAreNonnullByDefault;

/**
 * @author Denis Matytsin
 */
public class TravelerBlessingEnchantment extends Enchantment {
    public static final EnchantmentType ANY_BOOTS =
            EnchantmentType.create("any_boots", item -> item instanceof ArmorItem &&
                                                        ((ArmorItem) item).getSlot() == EquipmentSlotType.FEET);

    public TravelerBlessingEnchantment() {
        super(Rarity.COMMON, ANY_BOOTS, new EquipmentSlotType[]{EquipmentSlotType.FEET});
    }

    @Override
    public boolean isTreasureOnly() {
        return false; // Должно показываться в столе зачарований
    }

    @Override
    public boolean isTradeable() {
        return true; // Можно получить от жителей
    }

    @Override
    public boolean isCurse() {
        return false;
    }

    @Override
    public boolean isAllowedOnBooks() {
        return true;
    }

    @Override
    public boolean isDiscoverable() {
        return true; // Можно найти в сундуках
    }

    @Override
    public int getMinCost(int p_77321_1_) {
        return 5; // минимальный уровень для стола зачарований
    }

    @Override
    public int getMaxCost(int p_223551_1_) {
        return 50; // максимальный уровень для стола зачарований
    }

    @Override
    public int getMinLevel() {
        return 1; // минимальный уровень зачара
    }

    @Override
    public int getMaxLevel() {
        return 1; // максимальный уровень зачара
    }


    @Override
    @ParametersAreNonnullByDefault
    protected boolean checkCompatibility(Enchantment other) {
        // запретить дубли своего зачара
        return !(other instanceof TravelerBlessingEnchantment);
    }

//    // Разрешаем применять на столе только для предметов типа "ботинки"
//    @Override
//    public boolean canApplyAtEnchantingTable(ItemStack stack) {
//        if (stack.getItem() instanceof ArmorItem) {
//            return stack.getItem().getEquipmentSlot(stack) == EquipmentSlotType.FEET;
//        }
//        return false;
//    }

//    // Также разрешаем применение через наковальню/код — делегируем на ту же проверку
//    @Override
//    @ParametersAreNonnullByDefault
//    public boolean canEnchant(ItemStack stack) {
//        return canApplyAtEnchantingTable(stack);
//    }
}
