package com.jeff.pets.cobblepets.client.rendering.gen1.grimer_tree.muk;

import com.geckolib.animatable.GeoAnimatable;
import com.geckolib.renderer.base.GeoRenderState;
import com.jeff.pets.cobblepets.client.Utils;
import com.jeff.pets.cobblepets.client.rendering.GeoModel;
import com.jeff.pets.cobblepets.pets.gen1.grimer.Muk;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

import com.jeff.pets.cobblepets.client.CobblepetsClient;
import static com.jeff.pets.cobblepets.client.CobblepetsClient.mukSkin;

public class MukModel extends GeoModel<Muk> {
    @Override
    public @NotNull Identifier getAnimationResource(@NotNull Muk animateable) {
        return Utils.cobble("muk");
    }

    @Override
    public String resourceLocation() {
        return null;
    }

    @Override
    public @NotNull Identifier getModelResource(@NotNull GeoRenderState state) {
        return mukSkin.equals("alolan") ? Utils.cobble("muk_alolan") : Utils.cobble("muk");
    }

    @Override
    public Identifier getTextureResource(GeoRenderState geoRenderState) {
        return Utils.getSkin(mukSkin, "textures/entity/grimer-tree/muk/", "muk");
    }
}
