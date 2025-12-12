package com.example.modlistmodifier.config;

import com.example.modlistmodifier.Tags;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.common.config.ConfigElement;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.client.config.GuiConfig;

public class ConfigGui extends GuiConfig {
    public ConfigGui(GuiScreen parentScreen) {
        super(
                parentScreen,
                new ConfigElement(ConfigClass.getConfig().getCategory(Configuration.CATEGORY_GENERAL)).getChildElements(),
                Tags.MOD_ID,
                false,
                false,
                Tags.MOD_NAME
        );
    }
}
