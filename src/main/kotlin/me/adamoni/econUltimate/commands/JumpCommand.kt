package me.adamoni.econUltimate.commands

import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.TextColor
import net.kyori.adventure.text.format.TextDecoration
import org.bukkit.Bukkit
import org.bukkit.command.Command
import org.bukkit.command.CommandExecutor
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player
import org.bukkit.util.Vector

class JumpCommand : CommandExecutor {

    override fun onCommand(sender: CommandSender, command: Command, label: String, args: Array<out String>): Boolean {
       if(sender !is Player) return false
        if(!sender.isOp) { sender.sendMessage(Component.text("You do not have permission to use this command").color(TextColor.color(255, 0, 0,)).decorate(TextDecoration.BOLD)); return false }
        if(args[0].isEmpty()) return false

        val targetPlayer = Bukkit.getPlayer(args[0])

        if(targetPlayer == null) {
            sender.sendMessage(Component.text("That player does not exist").color(TextColor.color(255,0,0)))
            return false
        }

        targetPlayer.sendMessage(Component.text("You have successfully jumped").color(TextColor.color(0, 255, 75,)).decorate(TextDecoration.BOLD))
        targetPlayer.velocity = targetPlayer.velocity.add(Vector(0.0, 10.0, 0.0))

        return false
    }
}