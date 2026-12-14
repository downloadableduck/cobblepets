package com.jeff.pets.cobblepets.client.rendering.gen1.mankey_tree.primeape;

import com.geckolib.renderer.base.GeoRenderState;
import com.jeff.pets.cobblepets.client.Utils;
import com.jeff.pets.cobblepets.client.rendering.GeoModel;
import com.jeff.pets.cobblepets.pets.gen1.mankey.Primeape;
import net.minecraft.resources.Identifier;

import com.jeff.pets.cobblepets.client.CobblepetsClient;

public class PrimeapeModel extends GeoModel<Primeape> {
    @Override
    public String resourceLocation() {
        return "primeape";
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        String base = "textures/entity/mankey-tree/primeape/";
        return CobblepetsClient.isShiny ? Utils.cobble(base + "shiny.png") : Utils.cobble(base + "primeape.png");
    }
}
