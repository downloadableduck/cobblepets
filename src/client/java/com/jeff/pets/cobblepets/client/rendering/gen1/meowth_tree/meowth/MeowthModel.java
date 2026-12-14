package com.jeff.pets.cobblepets.client.rendering.gen1.meowth_tree.meowth;

import com.geckolib.renderer.base.GeoRenderState;
import com.jeff.pets.cobblepets.client.Utils;
import com.jeff.pets.cobblepets.client.rendering.GeoModel;
import com.jeff.pets.cobblepets.pets.gen1.meowth.Meowth;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

import com.jeff.pets.cobblepets.client.CobblepetsClient;
import static com.jeff.pets.cobblepets.client.CobblepetsClient.meowthSkin;

public class MeowthModel extends GeoModel<Meowth> {
    @Override
    public String resourceLocation() {
        return null;
    }

    @Override
    public @NotNull Identifier getModelResource(@NotNull GeoRenderState state) {
        if (meowthSkin.equals("alolan")) {
            return Utils.cobble("meowth_alolan");
        } else if (meowthSkin.equals("galarian")) {
            return Utils.cobble("meowth_galarian");
        }
        return Utils.cobble("meowth");
    }

    @Override
    public @NotNull Identifier getAnimationResource(@NotNull Meowth state) {
        return Utils.cobble("meowth");
    }

    @Override
    public @NotNull Identifier getTextureResource(@NotNull GeoRenderState renderState) {
        String base = "textures/entity/meowth-tree/meowth/";
        if (meowthSkin.equals("alolan")) {
            if (CobblepetsClient.isShiny) {
                return Utils.cobble(base + "alolan_shiny.png");
            }
            return Utils.cobble(base + "alolan.png");
        } else if (meowthSkin.equals("galarian")) {
            if (CobblepetsClient.isShiny) {
                return Utils.cobble(base + "galarian_shiny.png");
            }
            return Utils.cobble(base + "galarian.png");
        }
        return CobblepetsClient.isShiny ? Utils.cobble(base + "shiny.png") : Utils.cobble(base + "meowth.png");
    }
}
