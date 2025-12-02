package me.adamoni.econUltimate

import me.adamoni.econUltimate.commands.JumpCommand
import me.adamoni.econUltimate.listeners.PlayerJumpListener
import org.bukkit.plugin.java.JavaPlugin

class EconUltimate : JavaPlugin() {

    override fun onEnable() {
        // Plugin startup logic
        logger.info("Econ Ultimate has loaded")

        registerListeners()
        registerCommands()
    }

    private fun registerListeners() {
        server.pluginManager.registerEvents(PlayerJumpListener(), this)

        logger.info("Registered listeners")
    }

    private fun registerCommands() {
        getCommand("jump")?.setExecutor(JumpCommand())

        logger.info("Registered commands")
    }

    override fun onDisable() {
        // Plugin shutdown logic
        logger.info("Econ Ultimate has unloaded")
    }
}
