package com.example.wwopt;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

@Mod(WaterWheelOptimizer.ID)
public class WaterWheelOptimizer {
    public static final String ID = "wwopt";

    public WaterWheelOptimizer(IEventBus modEventBus) {
        NeoForge.EVENT_BUS.addListener(RegisterCommandsEvent.class,
            event -> WWOptCommand.register(event.getDispatcher()));
    }
}
