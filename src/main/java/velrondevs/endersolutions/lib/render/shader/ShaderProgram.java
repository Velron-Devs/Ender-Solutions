package velrondevs.endersolutions.lib.render.shader;

import com.google.common.collect.ImmutableList;
import velrondevs.endersolutions.lib.quack.collection.FastStream;
import velrondevs.endersolutions.lib.quack.collection.StreamableIterable;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.server.packs.resources.ReloadableResourceManager;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

import java.util.Collection;
import java.util.List;
import java.util.Map;

public class ShaderProgram implements ResourceManagerReloadListener {

    private final List<ShaderObject> shaders;
    private final Map<String, ESUniform> uniforms;
    @Nullable
    private final Runnable applyCallback;
    private int programId = -1;
    private boolean bound;

    ShaderProgram(Collection<ShaderObject> shaders, Collection<UniformPair> uniforms, @Nullable Runnable applyCallback) {
        this.shaders = ImmutableList.copyOf(shaders);
        this.uniforms = FastStream.of(uniforms)
                .toImmutableMap(UniformPair::name, e -> ESUniform.makeUniform(e.name(), e.type(), e.type().getSize(), null));
        this.applyCallback = applyCallback;
    }

    public List<ShaderObject> getShaders() {
        return shaders;
    }

    public Map<String, ESUniform> getUniforms() {
        return uniforms;
    }

    @Nullable
    public ESUniform getUniform(String name) {
        return uniforms.get(name);
    }

    public int getProgramId() {
        return programId;
    }

    public void use() {
        if (bound) {
            throw new IllegalStateException("Already bound.");
        }
        compile();
        GL20.glUseProgram(programId);
        if (applyCallback != null) {
            applyCallback.run();
        }
        bound = true;
    }

    public void compile() {
        if (programId != -1 && shaders.stream().noneMatch(ShaderObject::isDirty)) return;

        for (ShaderObject shaderObject : shaders) {
            shaderObject.alloc();
        }

        if (programId == -1) {
            programId = GL20.glCreateProgram();
            if (programId == 0) {
                throw new IllegalStateException("Allocation of ShaderProgram has failed.");
            }
            shaders.forEach(shader -> GL20.glAttachShader(programId, shader.getShaderID()));
        }
        GL20.glLinkProgram(programId);
        if (GL20.glGetProgrami(programId, GL20.GL_LINK_STATUS) == GL11.GL_FALSE) {
            throw new RuntimeException("ShaderProgram linkage failure. \n" + GL20.glGetProgramInfoLog(programId));
        }
        for (ShaderObject shader : shaders) {
            shader.onLink(programId);
        }
        for (ESUniform value : uniforms.values()) {
            value.setLocation(GL20.glGetUniformLocation(programId, value.getName()));
        }
    }

    public void release() {
        if (!bound) {
            throw new IllegalStateException("Not bound");
        }
        bound = false;
        GL20.glUseProgram(0);
    }

    @Override
    public void onResourceManagerReload(ResourceManager resourceManager) {
        for (ShaderObject shader : shaders) {
            if (shader instanceof ResourceManagerReloadListener) {
                ((ResourceManagerReloadListener) shader).onResourceManagerReload(resourceManager);
            }
        }
        compile();
    }
}
