package me.javierdz.joyfe;

import me.javierdz.joyfe.handlers.chatHandler;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;


public final class Joyfe extends JavaPlugin {

    @Override
    public void onEnable() {
        registerCommands();
        registerEvents();
        Bukkit.getServer().getConsoleSender().sendMessage(chatHandler.color("&a[Joyfe survival] Por Javier\n[joyfe survival] Activado correctamente."));

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
    @Override
    public void onLoad() {
    }
    @NotNull
    public static void registerCommands() {
        Bukkit.getServer().getPluginCommand("tpa").setExecutor(new me.javierdz.joyfe.commands.tpa());
    }
    public void registerEvents() {
        getServer().getPluginManager().registerEvents(new me.javierdz.joyfe.events.NetherEvents(), this);
    }
}
