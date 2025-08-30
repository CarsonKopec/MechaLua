package com.github.imagineforgee.common.mechalua.events.types;

public enum EventType {
    PLAYER_JOIN(PlayerJoinEvent.class),
    PLAYER_LEAVE(PlayerLeaveEvent.class),
    BLOCK_BREAK(BlockBreakEvent.class);

    private final Class<? extends Event> eventClass;

    EventType(Class<? extends Event> eventClass) {
        this.eventClass = eventClass;
    }

    public Class<? extends Event> getEventClass() {
        return eventClass;
    }
}

