package com.pluginforge.homeglitch;

import org.bukkit.plugin.java.JavaPlugin;

public final class HomeGlitchPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("HomeGlitch v1.0 enabled.");
        getCommand("home1").setExecutor(new Home1Command());

    }

    @Override
    public void onDisable() {
        getLogger().info("HomeGlitch disabled.");
    }
}
