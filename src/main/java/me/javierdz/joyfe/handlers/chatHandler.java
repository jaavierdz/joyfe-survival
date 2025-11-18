/*
 * File: chatHandler
 * Project: joyfe
 *
 * Description:
 *
 *
 * Created by Javier Rodriguez on 18/11/25 - 23:53
 *
 */
package me.javierdz.joyfe.handlers;

import org.bukkit.ChatColor;

public class chatHandler {
    public static String color(String message) {
        return ChatColor.translateAlternateColorCodes('&', message);
    }
}
