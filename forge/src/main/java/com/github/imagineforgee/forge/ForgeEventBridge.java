package com.github.imagineforgee.forge;

import com.github.imagineforgee.common.mechalua.Constants;
import com.github.imagineforgee.common.mechalua.events.EventBus;
import com.github.imagineforgee.common.mechalua.events.types.BlockBreakEvent;
import com.github.imagineforgee.common.mechalua.events.types.PlayerJoinEvent;
import com.github.imagineforgee.common.mechalua.events.types.PlayerLeaveEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class ForgeEventBridge {
    private final EventBus commonBus;
    private final Map<Class<? extends Event>, Function<Event, Object>> mappings = new HashMap<>();

    public ForgeEventBridge(EventBus commonBus) {
        this.commonBus = commonBus;
        MinecraftForge.EVENT_BUS.register(this);

        registerMappings();
    }

    private void registerMappings() {
        mappings.put(PlayerEvent.PlayerLoggedInEvent.class, e -> new PlayerJoinEvent(((PlayerEvent.PlayerLoggedInEvent) e).getEntity()));
        mappings.put(PlayerEvent.PlayerLoggedOutEvent.class, e -> new PlayerLeaveEvent(((PlayerEvent.PlayerLoggedOutEvent) e).getEntity()));
        mappings.put(BlockEvent.BreakEvent.class, e -> new BlockBreakEvent(((BlockEvent.BreakEvent) e).getPlayer(), ((BlockEvent.BreakEvent) e).getPos()));
    }

    @SubscribeEvent
    public void onForgeEvent(Event forgeEvent) {
        for (Map.Entry<Class<? extends Event>, Function<Event, Object>> entry : mappings.entrySet()) {
            if (entry.getKey().isAssignableFrom(forgeEvent.getClass())) {
                Object commonEvent = entry.getValue().apply(forgeEvent);
                Constants.LUA_LOGGER.info("Publishing to EventBus: " + commonEvent.getClass().getSimpleName());
                commonBus.publish(commonEvent);
                break;
            }
        }
    }
}
