package io.github.dehuckakpyt.minecraft.travelcraft;


import io.github.dehuckakpyt.minecraft.travelcraft.enchantment.ModEnchantments;
import io.github.dehuckakpyt.minecraft.travelcraft.item.ModItems;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.Attributes;
import net.minecraft.entity.ai.attributes.ModifiableAttributeInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import java.util.UUID;

import static io.github.dehuckakpyt.minecraft.travelcraft.enchantment.ModEnchantments.TRAVELER_BLESSING;

/**
 * @author Denis Matytsin
 */
@Mod(Travelcraft.MOD_ID)
public class Travelcraft {
    public static final String MOD_ID = "travelcraft";

    private static final UUID TRAVELER_SPEED_UUID = UUID.fromString("7a6b1e9b-34f0-4de0-9c2e-87f1b60f6f15");

    public Travelcraft() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();

        ModItems.register(bus);
        ModEnchantments.register(bus);

        MinecraftForge.EVENT_BUS.register(this);
    }

    @net.minecraftforge.eventbus.api.SubscribeEvent
    public void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        PlayerEntity player = event.player;
        if (player.level.isClientSide) return; // только на сервере

        ItemStack boots = player.inventory.armor.get(0);
        // Уровень зачарования из ботинок
        int level = EnchantmentHelper.getItemEnchantmentLevel(TRAVELER_BLESSING.get(), boots);

        ModifiableAttributeInstance movementAttr = player.getAttribute(Attributes.MOVEMENT_SPEED);
        if (movementAttr == null) return;

        // В воде или лаве
        boolean inWater = player.isInWater() || player.isInLava();
        boolean travelerBootsEquipped = !boots.isEmpty() && boots.getItem() == ModItems.TRAVELER_BOOTS.get();
        boolean travelerBlessingEquipped = level > 0;

        AttributeModifier movementAttrModifier = movementAttr.getModifier(TRAVELER_SPEED_UUID);

        // Если (нет зачара и не обуты ботинки) или находится в воде
        if ((!travelerBlessingEquipped && !travelerBootsEquipped) || inWater) {
            if (movementAttrModifier != null) movementAttr.removeModifier(movementAttrModifier);

            return;
        }

        if (movementAttrModifier != null) return;

        // Бонус к скорости
        AttributeModifier modifier = new AttributeModifier(
                TRAVELER_SPEED_UUID,
                "Traveler’s Blessing Speed",
                0.3, // +30% скорости
                AttributeModifier.Operation.MULTIPLY_TOTAL
        );
        movementAttr.addTransientModifier(modifier);
    }

    @SubscribeEvent
    public void onJump(LivingEvent.LivingJumpEvent event) {
        if (!(event.getEntityLiving() instanceof PlayerEntity)) return;
        PlayerEntity player = (PlayerEntity) event.getEntityLiving();
        ItemStack boots = player.inventory.armor.get(0);
        int level = EnchantmentHelper.getItemEnchantmentLevel(TRAVELER_BLESSING.get(), boots);

        // В воде или лаве
        boolean inWater = player.isInWater() || player.isInLava();
        boolean travelerBootsEquipped = !boots.isEmpty() && boots.getItem() == ModItems.TRAVELER_BOOTS.get();
        boolean travelerBlessingEquipped = level > 0;

        if ((!travelerBlessingEquipped && !travelerBootsEquipped) || inWater) {
            return;
        }

        // Прыжок на 3 блока
        player.setDeltaMovement(player.getDeltaMovement().x, player.getDeltaMovement().y + 0.32, player.getDeltaMovement().z);
    }
}
