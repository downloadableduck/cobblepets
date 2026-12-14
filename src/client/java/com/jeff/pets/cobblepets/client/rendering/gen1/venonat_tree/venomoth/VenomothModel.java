package com.jeff.pets.cobblepets.client.rendering.gen1.venonat_tree.venomoth;

import com.geckolib.renderer.base.GeoRenderState;
import com.jeff.pets.cobblepets.client.Utils;
import com.jeff.pets.cobblepets.client.rendering.GeoModel;
import com.jeff.pets.cobblepets.pets.gen1.venonat.Venomoth;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

import com.jeff.pets.cobblepets.client.CobblepetsClient;

public class VenomothModel extends GeoModel<Venomoth> {
    @Override
    public String resourceLocation() {
        return "venomoth";
    }

    @Override
    public @NotNull Identifier getTextureResource(@NotNull GeoRenderState renderState) {
        String id = "textures/entity/venonat-tree/venomoth/";
        return CobblepetsClient.isShiny ? Utils.cobble(id + "shiny.png") : Utils.cobble(id + "venomoth.png");
    }
}
