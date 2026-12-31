package velrondevs.endersolutions.client;

import velrondevs.endersolutions.lib.render.shader.ESShaderInstance;
import velrondevs.endersolutions.lib.render.shader.ESUniform;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import velrondevs.endersolutions.lib.quack.util.CrashLock;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.RegisterShadersEvent;
import org.jetbrains.annotations.Nullable;

import static velrondevs.endersolutions.EnderSolutions.MOD_ID;
import static java.util.Objects.requireNonNull;

public class Shaders {

    private static final CrashLock LOCK = new CrashLock("Already Initialized");

    private static @Nullable ESShaderInstance starfieldShader;
    private static @Nullable ESUniform starfieldTime;
    private static @Nullable ESUniform starfieldYaw;
    private static @Nullable ESUniform starfieldPitch;
    private static @Nullable ESUniform starfieldAlpha;

    public static void init(IEventBus modBus) {
        LOCK.lock();
        modBus.addListener(Shaders::onRegisterShaders);
    }

    private static void onRegisterShaders(RegisterShadersEvent event) {
        event.registerShader(ESShaderInstance.create(event.getResourceProvider(), ResourceLocation.fromNamespaceAndPath(MOD_ID, "starfield"), DefaultVertexFormat.POSITION), e -> {
            starfieldShader = (ESShaderInstance) e;
            starfieldTime = starfieldShader.getUniform("Time");
            starfieldYaw = starfieldShader.getUniform("Yaw");
            starfieldPitch = starfieldShader.getUniform("Pitch");
            starfieldAlpha = starfieldShader.getUniform("Alpha");
        });
    }

    public static ESShaderInstance starfieldShader() { return requireNonNull(starfieldShader); }
    public static ESUniform starfieldTime() { return requireNonNull(starfieldTime); }
    public static ESUniform starfieldYaw() { return requireNonNull(starfieldYaw); }
    public static ESUniform starfieldPitch() { return requireNonNull(starfieldPitch); }
    public static ESUniform starfieldAlpha() { return requireNonNull(starfieldAlpha); }
}
