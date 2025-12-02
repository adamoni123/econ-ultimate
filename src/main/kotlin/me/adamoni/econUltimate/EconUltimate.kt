package me.adamoni.econUltimate

import me.adamoni.econUltimate.listeners.PlayerJumpListener
import org.bukkit.plugin.java.JavaPlugin

class EconUltimate : JavaPlugin() {

    override fun onEnable() {
        // Plugin startup logic
        logger.info("Hello world")

        registerListeners()
    }

    private fun registerListeners() {
        server.pluginManager.registerEvents(PlayerJumpListener(), this)

        logger.info("Registered listeners")
    }

    override fun onDisable() {
        // Plugin shutdown logic
    }
}
