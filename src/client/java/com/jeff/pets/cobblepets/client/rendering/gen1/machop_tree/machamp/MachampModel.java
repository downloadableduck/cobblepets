package com.jeff.pets.cobblepets.client.rendering.gen1.machop_tree.machamp;

import com.geckolib.renderer.base.GeoRenderState;
import com.jeff.pets.cobblepets.client.Utils;
import com.jeff.pets.cobblepets.client.rendering.GeoModel;
import com.jeff.pets.cobblepets.pets.gen1.machop.Machamp;
import net.minecraft.resources.Identifier;

import com.jeff.pets.cobblepets.client.CobblepetsClient;

public class MachampModel extends GeoModel<Machamp> {
    @Override
    public String resourceLocation() {
        return "machamp";
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        String base = "textures/entity/machop-tree/machamp/";
        return CobblepetsClient.isShiny ? Utils.cobble(base + "shiny.png"): Utils.cobble(base + "machamp.png");
    }
}
