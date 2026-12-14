package com.jeff.pets.cobblepets.client.rendering.gen1.bellsprout_tree.victreebel;

import com.geckolib.renderer.base.GeoRenderState;
import com.jeff.pets.cobblepets.client.Utils;
import com.jeff.pets.cobblepets.client.rendering.GeoModel;
import com.jeff.pets.cobblepets.pets.gen1.bellsprout.Victreebel;
import net.minecraft.resources.Identifier;

import com.jeff.pets.cobblepets.client.CobblepetsClient;

public class VictreebelModel extends GeoModel<Victreebel> {
    @Override
    public String resourceLocation() {
        return "victreebel";
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        String base = "textures/entity/bellsprout-tree/victreebel/";
        return CobblepetsClient.isShiny ? Utils.cobble(base + "shiny.png") : Utils.cobble(base + "victreebel.png");
    }
}
