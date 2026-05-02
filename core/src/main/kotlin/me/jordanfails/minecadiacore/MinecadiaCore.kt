package me.jordanfails.minecadiacore

import org.bukkit.plugin.java.JavaPlugin

class MinecadiaCore : JavaPlugin() {

    override fun onEnable() {
        logger.info("MinecadiaCore has been enabled!")
    }

    override fun onDisable() {
        logger.info("MinecadiaCore has been disabled!")
    }
}