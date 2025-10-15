package net.minecraft.client.renderer;

import net.minecraft.server.packs.resources.ResourceProvider;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.opengl.Uniform;

import java.io.IOException;

/**
 * Compatibility shim for ShaderInstance to allow compilation against 1.21.8 remapped runtime.
 * This is a minimal no-op implementation that satisfies the API used by the mod.
 */
public class ShaderInstance {
    public Object MODEL_VIEW_MATRIX = null;
    public Object PROJECTION_MATRIX = null;

    public ShaderInstance(ResourceProvider provider, String name, VertexFormat format) throws IOException {
        // no-op shim
    }

    public Uniform getUniform(String name) {
        return null;
    }

    public void setSampler(String name, int id) {
    }

    public void apply() {
    }

    public void clear() {
    }
}
