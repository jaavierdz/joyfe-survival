/*
 * File: tpaccept
 * Project: joyfe
 *
 * Description:
 *
 *
 * Created by Javier Rodriguez on 19/11/25 - 00:12
 *
 */
package me.javierdz.joyfe.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public class tpaccept implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {
        if (!(sender instanceof org.bukkit.entity.Player)) {
            sender.sendMessage("§cEste comando solo puede ser ejecutado por un jugador.");
            return true;
        }
        org.bukkit.entity.Player player = (org.bukkit.entity.Player) sender;
        // Aqui se hace la logica para el comando /tpaccept tipico de survival
        // Habilitado desde el inicio del servidor
        if (command.getName().equalsIgnoreCase("tpaccept")) {
            if (strings.length != 0) {
                player.sendMessage("§cUso correcto: /tpaccept");
                return true;
            }
            // Aquí se aceptaría la solicitud de teletransporte
            player.sendMessage("§aHas aceptado la solicitud de teletransporte.");
            return true;
        }
        return false;
    }
}
