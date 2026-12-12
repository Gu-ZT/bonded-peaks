package dev.dubhe.bonded.data;

import dev.dubhe.bonded.BondedPeaks;
import dev.dubhe.bonded.data.lang.BondedPeaksLangProvider;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = BondedPeaks.MOD_ID)
public class BondedPeaksData {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        event.addProvider(BondedPeaksLangProvider::new);
    }
}
