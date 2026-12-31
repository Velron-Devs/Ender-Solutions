package velrondevs.endersolutions.lib.render;

import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterRenderPipelinesEvent;
import velrondevs.endersolutions.EnderSolutions;

@EventBusSubscriber (modid = EnderSolutions.MOD_ID, value = Dist.CLIENT)
public class ESRenderPipelines {

    public static final RenderPipeline SOLID_BLOCK_TRIANGLES = RenderPipeline.builder(RenderPipelines.BLOCK_SNIPPET)
            .withLocation(Identifier.fromNamespaceAndPath(EnderSolutions.MOD_ID, "pipeline/solid_block_triangles"))
            .withColorTargetState(ColorTargetState.DEFAULT)
            .withVertexBinding(0, DefaultVertexFormat.BLOCK)
            .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
            .build();

    public static final RenderPipeline TRANSLUCENT_BLOCK_TRIANGLES = RenderPipeline.builder(RenderPipelines.BLOCK_SNIPPET)
            .withLocation(Identifier.fromNamespaceAndPath(EnderSolutions.MOD_ID, "pipeline/translucent_block_triangles"))
            .withShaderDefine("ALPHA_CUTOUT", 0.01F)
            .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
            .withDepthStencilState(DepthStencilState.DEFAULT)
            .withVertexBinding(0, DefaultVertexFormat.BLOCK)
            .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
            .build();

    public static final RenderPipeline SOLID_BLOCK_NO_CULL = RenderPipeline.builder(RenderPipelines.BLOCK_SNIPPET)
            .withLocation(Identifier.fromNamespaceAndPath(EnderSolutions.MOD_ID, "pipeline/solid_block_no_cull"))
            .withColorTargetState(ColorTargetState.DEFAULT)
            .withCull(false)
            .build();

    @SubscribeEvent
    static void registerPipelines(RegisterRenderPipelinesEvent event) {
        event.registerPipeline(SOLID_BLOCK_TRIANGLES);
        event.registerPipeline(TRANSLUCENT_BLOCK_TRIANGLES);
        event.registerPipeline(SOLID_BLOCK_NO_CULL);
    }
}
