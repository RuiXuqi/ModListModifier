package com.example.modlistmodifier;

import com.example.modlistmodifier.config.ConfigClass;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

import javax.annotation.Nonnull;

@Mod(
        modid = Tags.MOD_ID,
        name = Tags.MOD_NAME,
        version = Tags.VERSION,
        acceptableRemoteVersions = "*",
        dependencies = "required-after:mixinbooter@[8.0,)",
        guiFactory = "com.example.modlistmodifier.config.ConfigGuiFactory"
)
public class ModListModifier {
    //public static final Logger LOGGER = LogManager.getLogger(Tags.MOD_NAME);

    @Mod.EventHandler
    public void preInit(@Nonnull FMLPreInitializationEvent event) {
        ConfigClass.init(event.getSuggestedConfigurationFile());
    }
}
