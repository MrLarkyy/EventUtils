package gg.aquatic.eventutils

import org.bukkit.plugin.java.JavaPlugin

object EventUtils {

    var plugin: JavaPlugin? = null
    private set

    fun initialize(plugin: JavaPlugin) {
        this.plugin = plugin
    }
}