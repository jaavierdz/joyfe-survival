/*
 * File: tpa
 * Project: joyfe
 *
 * Description:
 *
 *
 * Created by Javier Rodriguez on 18/11/25 - 23:55
 *
 */
package me.javierdz.joyfe.commands;

import me.javierdz.joyfe.handlers.chatHandler;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class tpa implements CommandExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(chatHandler.color("&cEste comando solo puede ser ejecutado por un jugador."));
            return true;
        }
        Player player = (Player) sender;
        // Aqui se hace la logica para el comando /tpa tipico de survival
        // Habilitado desde el inicio del servidor
        if (command.getName().equalsIgnoreCase("tpa")) {
            if (strings.length != 1) {
                player.sendMessage(chatHandler.color("&cUso correcto: /tpa <jugador>"));
                return true;
            }
            String targetName = strings[0];
            Player targetPlayer = player.getServer().getPlayerExact(targetName);
            if (targetPlayer == null) {
                player.sendMessage(chatHandler.color("&cEl jugador " + targetName + " no está en línea."));
                return true;
            }
            // Aquí se enviaría la solicitud de teletransporte
            player.sendMessage(chatHandler.color("&aSolicitud de teletransporte enviada a " + targetName + "."));
            targetPlayer.sendMessage(chatHandler.color("&a" + player.getName() + " ha solicitado teletransportarse a ti. Usa /tpaccept para aceptar."));
            return true;
        }
        return false;
    }
}
