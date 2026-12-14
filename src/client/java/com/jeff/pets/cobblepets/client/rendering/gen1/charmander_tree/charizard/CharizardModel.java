package com.jeff.pets.cobblepets.client.rendering.gen1.charmander_tree.charizard;

import com.geckolib.model.GeoModel;
import com.geckolib.renderer.base.GeoRenderState;
import com.jeff.pets.cobblepets.client.Utils;
import com.jeff.pets.cobblepets.pets.gen1.charmander.Charizard;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

import com.jeff.pets.cobblepets.client.CobblepetsClient;

public class CharizardModel extends GeoModel<@NotNull Charizard> {

    @Override
    public @NotNull Identifier getModelResource(@NotNull GeoRenderState renderState) {
        return Utils.cobble("charizard");
    }

    @Override
    public @NotNull Identifier getTextureResource(@NotNull GeoRenderState renderState) {
        String id = "textures/entity/charmander-tree/charizard/";
        return CobblepetsClient.isShiny ? Utils.cobble(id + "shiny.png") : Utils.cobble(id + "charizard.png");
    }

    @Override
    public @NotNull Identifier getAnimationResource(Charizard animatable) {
        return Utils.cobble("charizard");
    }
}
