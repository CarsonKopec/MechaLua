package com.github.imagineforgee.common.mechalua.events.types;

import net.minecraft.world.entity.player.Player;

public class PlayerLeaveEvent extends Event {
    private final Player player;

    public PlayerLeaveEvent(Player player) {
        this.player = player;
    }

    public Player getPlayer() {
        return player;
    }
}
