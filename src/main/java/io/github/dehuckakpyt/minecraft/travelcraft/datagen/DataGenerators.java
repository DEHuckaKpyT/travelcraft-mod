package io.github.dehuckakpyt.minecraft.travelcraft.datagen;


import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import static io.github.dehuckakpyt.minecraft.travelcraft.Travelcraft_old.MOD_ID;

/**
 * @author Denis Matytsin
 */
@Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class DataGenerators {

    @SubscribeEvent
    public void gatherData(GatherDataEvent event) {
        var generator = event.getGenerator();
        var packOutput = generator.getPackOutput();
        var lookupProvider = event.getLookupProvider();

        generator.addProvider(event.includeServer(), new ModDatapackEntries(packOutput, lookupProvider));
    }
}
