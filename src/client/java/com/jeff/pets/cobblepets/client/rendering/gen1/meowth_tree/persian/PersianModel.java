package com.jeff.pets.cobblepets.client.rendering.gen1.meowth_tree.persian;

import com.geckolib.renderer.base.GeoRenderState;
import com.jeff.pets.cobblepets.client.Utils;
import com.jeff.pets.cobblepets.client.rendering.GeoModel;
import com.jeff.pets.cobblepets.pets.gen1.meowth.Persian;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

import com.jeff.pets.cobblepets.client.CobblepetsClient;
import static com.jeff.pets.cobblepets.client.CobblepetsClient.persianSkin;

public class PersianModel extends GeoModel<Persian> {
    @Override
    public String resourceLocation() {
        if (persianSkin.equals("alolan")) {
            return "persian_alolan";
        } else if (persianSkin.equals("galarian")) {
            return "persian_galarian";
        }
        return "persian";
    }

    @Override
    public @NotNull Identifier getTextureResource(@NotNull GeoRenderState renderState) {
        String base = "textures/entity/meowth-tree/persian/";
        if (persianSkin.equals("alolan")) {
            if (CobblepetsClient.isShiny) {
                return Utils.cobble(base + "alolan_shiny.png");
            }
            return Utils.cobble(base + "alolan.png");
        }
        return CobblepetsClient.isShiny ? Utils.cobble(base + "shiny.png") : Utils.cobble(base + "persian.png");
    }
}
