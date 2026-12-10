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
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class InitModel {
    public static void init() {
        registerBlockEntityRenderer(InitBlocks.MUSIC_PLAYER_TE, MusicPlayerRenderer::new);
        registerSpecialModelRenderer(Identifier.fromNamespaceAndPath(NetMusic.MOD_ID, "music_player"), MusicPlayerItemRenderer.Unbaked.MAP_CODEC);
        ModelLayerRegistry.registerModelLayer(ModelMusicPlayer.LAYER, ModelMusicPlayer::createBodyLayer);

        registerBlockEntityRenderer(InitBlocks.BIG_MEGAPHONE_TE, BigMegaphoneRenderer::new);
        registerSpecialModelRenderer(Identifier.fromNamespaceAndPath(NetMusic.MOD_ID, "big_megaphone"), BigMegaphoneItemRenderer.Unbaked.MAP_CODEC);
        ModelLayerRegistry.registerModelLayer(ModelBigMegaphone.LAYER, ModelBigMegaphone::createBodyLayer);
    }

    private static <T extends BlockEntity, S extends BlockEntityRenderState> void registerBlockEntityRenderer(
            final BlockEntityType<? extends T> type, final BlockEntityRendererProvider<T, S> renderer) {
        BlockEntityRenderers.register((WritableRegistry<BlockEntityRendererProvider<?, ?>>) BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, type, renderer);
    }

    private static void registerSpecialModelRenderer(final Identifier id, MapCodec<? extends SpecialModelRenderer.Unbaked<?>> codec) {
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, id, codec);
    }
}
