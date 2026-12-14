package com.jeff.pets.cobblepets.client.rendering.gen1.slowpoke_tree.slowbro;

import com.geckolib.renderer.base.GeoRenderState;
import com.jeff.pets.cobblepets.client.Utils;
import com.jeff.pets.cobblepets.client.rendering.GeoModel;
import com.jeff.pets.cobblepets.pets.gen1.slowpoke.Slowbro;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

import com.jeff.pets.cobblepets.client.CobblepetsClient;
import static com.jeff.pets.cobblepets.client.CobblepetsClient.slowbroSkin;

public class SlowbroModel extends GeoModel<Slowbro> {
    @Override
    public String resourceLocation() {
        return null;
    }

    @Override
    public @NotNull Identifier getModelResource(@NotNull GeoRenderState state) {
        return slowbroSkin.equals("galarian") ? Utils.cobble("slowbro_galarian") : Utils.cobble("slowbro");
    }

    @Override
    public @NotNull Identifier getAnimationResource(@NotNull Slowbro animateable) {
        return this.getModelResource(null);
    }

    @Override
    public Identifier getTextureResource(GeoRenderState geoRenderState) {
        String base = "textures/entity/slowpoke-tree/slowbro/";
        return Utils.getSkin(slowbroSkin, base, "slowbro");
    }
}
