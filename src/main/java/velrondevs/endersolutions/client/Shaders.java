package velrondevs.endersolutions.client;

import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import velrondevs.endersolutions.lib.quack.util.CrashLock;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.blockentity.AbstractEndPortalRenderer;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.RegisterRenderPipelinesEvent;

import static velrondevs.endersolutions.EnderSolutions.MOD_ID;

public class Shaders {

    private static final CrashLock LOCK = new CrashLock("Already Initialized");

    public static final RenderPipeline STARFIELD_PIPELINE = RenderPipeline.builder()
            .withBindGroupLayout(BindGroupLayouts.PROJECTION)
            .withBindGroupLayout(BindGroupLayouts.DYNAMIC_TRANSFORMS)
            .withBindGroupLayout(BindGroupLayouts.SAMPLER0)
            .withLocation(Identifier.fromNamespaceAndPath(MOD_ID, "pipeline/starfield"))
            .withVertexShader(Identifier.fromNamespaceAndPath(MOD_ID, "core/starfield"))
            .withFragmentShader(Identifier.fromNamespaceAndPath(MOD_ID, "core/starfield"))
            .withVertexBinding(0, DefaultVertexFormat.POSITION_TEX)
            .withPrimitiveTopology(PrimitiveTopology.QUADS)
            .withColorTargetState(ColorTargetState.DEFAULT)
            .withDepthStencilState(DepthStencilState.DEFAULT)
            .build();

    public static final RenderType STARFIELD_TYPE = RenderType.create(
            "enderstorage_starfield",
            RenderSetup.builder(STARFIELD_PIPELINE)
                    .withTexture("Sampler0", AbstractEndPortalRenderer.END_PORTAL_LOCATION)
                    .createRenderSetup()
    );

    public static void init(IEventBus modBus) {
        LOCK.lock();
        modBus.addListener(Shaders::onRegisterPipelines);
    }

    private static void onRegisterPipelines(RegisterRenderPipelinesEvent event) {
        event.registerPipeline(STARFIELD_PIPELINE);
    }
}
