package com.jeff.pets.cobblepets.client.rendering.gen1.poliwag_tree.poliwhirl;

import com.geckolib.renderer.base.GeoRenderState;
import com.jeff.pets.cobblepets.client.Utils;
import com.jeff.pets.cobblepets.client.rendering.GeoModel;
import com.jeff.pets.cobblepets.pets.gen1.poliwag.Poliwhirl;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

import com.jeff.pets.cobblepets.client.CobblepetsClient;

public class PoliwhirlModel extends GeoModel<Poliwhirl> {
    @Override
    public String resourceLocation() {
        return "poliwhirl";
    }

    @Override
    public @NotNull Identifier getTextureResource(@NotNull GeoRenderState renderState) {
        String base = "textures/entity/poliwag-tree/poliwhirl/";
        return CobblepetsClient.isShiny ? Utils.cobble(base + "shiny.png") : Utils.cobble(base + "poliwhirl.png");
    }
}
