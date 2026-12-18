package a;

import com.mojang.blaze3d.opengl.GlShaderModule;
import native.Loader;

public record mg(GlShaderModule H0, GlShaderModule Hi) implements AutoCloseable {
   @Override
   public native void close();

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native GlShaderModule H0();

   public native GlShaderModule Hi();

   static {
      Loader.initClass(mg.class);
   }
}
