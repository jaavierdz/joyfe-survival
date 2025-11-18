/*
 * File: PlayerPortalEvent
 * Project: joyfe
 *
 * Description:
 *
 *
 * Created by Javier Rodriguez on 19/11/25 - 00:00
 *
 */
package me.javierdz.joyfe.events;

import me.javierdz.joyfe.handlers.chatHandler;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerPortalEvent;
import org.bukkit.event.player.PlayerTeleportEvent;

public class NetherEvents implements Listener {
    @EventHandler
    public void onPlayerPortal(PlayerPortalEvent event) {
        if (event.getCause() == PlayerTeleportEvent.TeleportCause.NETHER_PORTAL) {
            event.setCancelled(true);
            event.getPlayer().sendMessage(chatHandler.color("&cEl nether se habilitará el dia 2"));
        }
    }

    @EventHandler
    public void onPortalCreate(PlayerPortalEvent event) {
        if (event.getCause() == PlayerTeleportEvent.TeleportCause.NETHER_PORTAL) {
            event.setCancelled(true);
            event.getPlayer().sendMessage(chatHandler.color("&cLa creación de portales al nether se habilitará el dia 2"));
        }
    }
}
