package qouteall.imm_ptl.core.mc_utils;

import com.mojang.blaze3d.opengl.GlProgram;
import com.mojang.blaze3d.opengl.GlProgram$1; // placeholder for nested uses if needed
import net.minecraft.server.packs.resources.ResourceProvider;

import java.lang.reflect.Method;
import java.util.Optional;

/**
 * A small compatibility adapter to provide a type named ShaderInstance to the mod's code.
 * It wraps the underlying GlProgram (or other shader representation) using reflection where needed.
 */
public class ShaderInstanceCompat {
    private final Object underlying; // usually a GlProgram or similar

    public ShaderInstanceCompat(Object underlying) {
        this.underlying = underlying;
    }

    public void apply() {
        try {
            Method m = underlying.getClass().getMethod("apply");
            m.invoke(underlying);
        }
        catch (Exception e) {
            // no-op fallback
        }
    }

    public void updateLocations() {
        try {
            Method m = underlying.getClass().getMethod("updateLocations");
            m.invoke(underlying);
        }
        catch (Exception e) {
            // no-op fallback
        }
    }

    public static Optional<ShaderInstanceCompat> getOrCreate(ResourceProvider provider, Object programType, String name) {
        // Best-effort: try to locate GlProgram or engine shader factory via reflection.
        try {
            Class<?> glProgramClass = Class.forName("com.mojang.blaze3d.opengl.GlProgram");
            // No public factory known; return an empty optional as placeholder
            return Optional.empty();
        }
        catch (ClassNotFoundException e) {
            return Optional.empty();
        }
    }
}
