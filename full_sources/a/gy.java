package a;

import com.mojang.blaze3d.shaders.ShaderType;
import native.Loader;

record gy(String V5, ShaderType U6) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native String V5();

   public native ShaderType U6();

   static {
      Loader.initClass(gy.class);
   }
}
