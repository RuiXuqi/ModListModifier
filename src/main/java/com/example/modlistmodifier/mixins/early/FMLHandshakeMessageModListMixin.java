package com.example.modlistmodifier.mixins.early;

import com.example.modlistmodifier.config.ConfigClass;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.network.handshake.FMLHandshakeMessage;
import org.apache.commons.lang3.tuple.Pair;
import org.spongepowered.asm.mixin.Mixin;

import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@Mixin(value = FMLHandshakeMessage.ModList.class, remap = false)
public class FMLHandshakeMessageModListMixin {
    @Shadow
    private Map<String, String> modTags;

    @Inject(method = "<init>(Ljava/util/List;)V", at = @At("TAIL"))
    private void modifyModList(List<ModContainer> modList, CallbackInfo ci) {
        for (Pair<String, String> pair : ConfigClass.addedMods) {
            String version = pair.getValue();
            if (version == null) continue;
            modTags.put(pair.getKey(), version);
        }
        for (Pair<String, String> pair : ConfigClass.removedMods) {
            String version = pair.getValue();
            if (version == null || Objects.equals(modTags.get(pair.getKey()), version)) {
                modTags.remove(pair.getKey());
            }
        }
    }
}
