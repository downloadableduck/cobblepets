package com.jeff.pets.cobblepets.client.rendering.gen1.cubone_tree.marowak;

import com.geckolib.renderer.base.GeoRenderState;
import com.jeff.pets.cobblepets.client.Utils;
import com.jeff.pets.cobblepets.client.rendering.GeoModel;
import com.jeff.pets.cobblepets.pets.gen1.cubone.Marowak;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

import com.jeff.pets.cobblepets.client.CobblepetsClient;
import static com.jeff.pets.cobblepets.client.CobblepetsClient.marowakSkin;

public class MarowakModel extends GeoModel<Marowak> {
    @Override
    public String resourceLocation() {
        return null;
    }

    @Override
    public @NotNull Identifier getModelResource(@NotNull GeoRenderState state) {
        return marowakSkin.equals("normal") ? Utils.cobble("marowak") : Utils.cobble("marowak_alolan");
    }

    @Override
    public @NotNull Identifier getAnimationResource(@NotNull Marowak an) {
        return Utils.cobble("marowak");
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        return Utils.getSkin(marowakSkin, "textures/entity/cubone-tree/marowak/", "marowak");
    }
}
