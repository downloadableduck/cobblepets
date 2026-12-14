package com.jeff.pets.cobblepets.client.rendering.gen1.bellsprout_tree.bellsprout;

import com.geckolib.renderer.base.GeoRenderState;
import com.jeff.pets.cobblepets.client.Utils;
import com.jeff.pets.cobblepets.client.rendering.GeoModel;
import com.jeff.pets.cobblepets.pets.gen1.bellsprout.Bellsprout;
import net.minecraft.resources.Identifier;

import com.jeff.pets.cobblepets.client.CobblepetsClient;

public class BellsproutModel extends GeoModel<Bellsprout> {
    @Override
    public String resourceLocation() {
        return "bellsprout";
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        String base = "textures/entity/bellsprout-tree/bellsprout/";
        return CobblepetsClient.isShiny ? Utils.cobble(base + "shiny.png") : Utils.cobble(base + "bellsprout.png");
    }
}
