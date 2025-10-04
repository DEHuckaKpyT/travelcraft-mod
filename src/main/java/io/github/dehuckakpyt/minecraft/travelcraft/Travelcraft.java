package io.github.dehuckakpyt.minecraft.travelcraft;


import io.github.dehuckakpyt.minecraft.travelcraft.enchantment.ModEnchantments;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import java.util.UUID;

/**
 * @author Denis Matytsin
 */
@Mod(Travelcraft.MOD_ID)
public class Travelcraft {
    public static final String MOD_ID = "travelcraft";

    private static final UUID TRAVELER_SPEED_UUID = UUID.fromString("7a6b1e9b-34f0-4de0-9c2e-87f1b60f6f15");
    private static final UUID TRAVELER_JUMP_UUID = UUID.fromString("3c92d72f-8ad5-4984-8a91-db03117b0797");
    private static final UUID TRAVELER_STEP_HEIGHT_UUID = UUID.fromString("f731da4a-7f15-4d74-902a-4c62715d7340");

    public Travelcraft(FMLJavaModLoadingContext context) {
        IEventBus bus = context.getModEventBus();

        ModEnchantments.register(bus);

        MinecraftForge.EVENT_BUS.addListener(this::onPlayerTick);
    }

    private void onPlayerTick(TickEvent.PlayerTickEvent event) {
        Player player = event.player;

        // Уровень зачарования из ботинок
        int level = EnchantmentHelper.getItemEnchantmentLevel(ModEnchantments.TRAVELER_BLESSING.get(), player.getInventory().getArmor(0));

        var movementAttr = player.getAttribute(Attributes.MOVEMENT_SPEED);
        if (movementAttr == null) return;
        var jumpAttr = player.getAttribute(Attributes.JUMP_STRENGTH);
        if (jumpAttr == null) return;
        var stepHeightAttr = player.getAttribute(Attributes.STEP_HEIGHT);
        if (stepHeightAttr == null) return;

        // В воде или лаве
        boolean inWater = player.isInWater() || player.isInLava();

        var movementAttrModifier = movementAttr.getModifier(TRAVELER_SPEED_UUID);
        var jumpAttrModifier = jumpAttr.getModifier(TRAVELER_JUMP_UUID);
        var stepHeightAttrModifier = stepHeightAttr.getModifier(TRAVELER_STEP_HEIGHT_UUID);

        if (level < 1 || inWater) {
            if (movementAttrModifier != null) movementAttr.removeModifier(movementAttrModifier);
            if (jumpAttrModifier != null) jumpAttr.removeModifier(jumpAttrModifier);
            if (stepHeightAttrModifier != null) stepHeightAttr.removeModifier(stepHeightAttrModifier);

            return;
        }

        // Бонус к выносливости: уменьшение истощения
        player.getFoodData().addExhaustion(-0.1f); // на 10%

        if (movementAttrModifier != null) return;

        // Бонус к скорости
        AttributeModifier modifier = new AttributeModifier(
                TRAVELER_SPEED_UUID,
                "Traveler’s Blessing Speed",
                0.3, // +30% скорости
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
        );
        movementAttr.addTransientModifier(modifier);

        // Прыжок на 3 блока
        jumpAttr.addTransientModifier(new AttributeModifier(
                TRAVELER_JUMP_UUID,
                "Traveler’s Blessing Jump",
                0.32, // x3 к высоте прыжка (обычное значение 0.42)
                AttributeModifier.Operation.ADD_VALUE
        ));

        //  
        stepHeightAttr.addTransientModifier(new AttributeModifier(
                TRAVELER_STEP_HEIGHT_UUID,
                "Traveler’s Blessing Step Height",
                0.5, // 
                AttributeModifier.Operation.ADD_VALUE
        ));
    }
}
