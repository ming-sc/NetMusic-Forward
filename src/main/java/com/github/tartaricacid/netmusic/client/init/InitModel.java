package com.github.tartaricacid.netmusic.client.init;


import com.github.tartaricacid.netmusic.NetMusic;
import com.github.tartaricacid.netmusic.client.model.ModelBigMegaphone;
import com.github.tartaricacid.netmusic.client.model.ModelMusicPlayer;
import com.github.tartaricacid.netmusic.client.renderer.BigMegaphoneItemRenderer;
import com.github.tartaricacid.netmusic.client.renderer.BigMegaphoneRenderer;
import com.github.tartaricacid.netmusic.client.renderer.MusicPlayerItemRenderer;
import com.github.tartaricacid.netmusic.client.renderer.MusicPlayerRenderer;
import com.github.tartaricacid.netmusic.init.InitBlocks;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredRegister;

@EventBusSubscriber(value = Dist.CLIENT)
public class InitModel {

    public final static DependentDeferredRegister.BlockEntityRenderers BLOCK_ENTITY_RENDERER =
            DependentDeferredRegister.createBlockEntityRenderers(NetMusic.MOD_ID);

    public final static DeferredRegister<MapCodec<? extends SpecialModelRenderer.Unbaked<?>>> SPECIAL_MODEL_RENDERER =
            DependentDeferredRegister.create(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE.key(), NetMusic.MOD_ID);

    static {
        BLOCK_ENTITY_RENDERER.registerRenderer(InitBlocks.MUSIC_PLAYER_TE, MusicPlayerRenderer::new);
        BLOCK_ENTITY_RENDERER.registerRenderer(InitBlocks.BIG_MEGAPHONE_TE, BigMegaphoneRenderer::new);

        SPECIAL_MODEL_RENDERER.register("music_player", () -> MusicPlayerItemRenderer.Unbaked.MAP_CODEC);
        SPECIAL_MODEL_RENDERER.register("big_megaphone", () -> BigMegaphoneItemRenderer.Unbaked.MAP_CODEC);
    }

    @SubscribeEvent
    public static void onRegisterLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ModelMusicPlayer.LAYER, ModelMusicPlayer::createBodyLayer);
        event.registerLayerDefinition(ModelBigMegaphone.LAYER, ModelBigMegaphone::createBodyLayer);
    }
}
