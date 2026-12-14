package com.jeff.pets.cobblepets.client.rendering.gen1.geodude_tree.geodude;

import com.geckolib.renderer.base.GeoRenderState;
import com.jeff.pets.cobblepets.client.Utils;
import com.jeff.pets.cobblepets.client.rendering.GeoModel;
import com.jeff.pets.cobblepets.pets.gen1.geodude.Geodude;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

import com.jeff.pets.cobblepets.client.CobblepetsClient;
import static com.jeff.pets.cobblepets.client.CobblepetsClient.geodudeSkin;

public class GeodudeModel extends GeoModel<Geodude> {
    @Override
    public String resourceLocation() {
        return null;
    }

    @Override
    public @NotNull Identifier getModelResource(@NotNull GeoRenderState state) {
        if (geodudeSkin.equals("alolan")) {
            return Utils.cobble("geodude_alolan");
        }
        return Utils.cobble("geodude");
    }

    @Override
    public @NotNull Identifier getAnimationResource(@NotNull Geodude dude) {
        return Utils.cobble("geodude");
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        String base = "textures/entity/geodude-tree/geodude/";
        if (geodudeSkin.equals("alolan")) {
            return CobblepetsClient.isShiny ? Utils.cobble(base + "alolan_shiny.png") : Utils.cobble(base + "alolan.png");
        }
        return CobblepetsClient.isShiny ? Utils.cobble(base + "shiny.png") : Utils.cobble(base + "geodude.png");
    }
}
