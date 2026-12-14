package com.jeff.pets.cobblepets.client.rendering.gen1.caterpie_tree.metapod;

import com.geckolib.model.GeoModel;
import com.geckolib.renderer.base.GeoRenderState;
import com.jeff.pets.cobblepets.client.Utils;
import com.jeff.pets.cobblepets.pets.gen1.bulbasaur.caterpie.Metapod;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

import com.jeff.pets.cobblepets.client.CobblepetsClient;

public class MetapodModel extends GeoModel<@NotNull Metapod> {
    @Override
    public @NotNull Identifier getModelResource(@NotNull GeoRenderState renderState) {
        return Utils.cobble("metapod");
    }

    @Override
    public @NotNull Identifier getTextureResource(@NotNull GeoRenderState renderState) {
        String id = "textures/entity/caterpie-tree/metapod/";
        return CobblepetsClient.isShiny ? Utils.cobble(id + "shiny.png") : Utils.cobble(id + "metapod.png");
    }

    @Override
    public @NotNull Identifier getAnimationResource(Metapod animatable) {
        return Utils.cobble("metapod");
    }
}
