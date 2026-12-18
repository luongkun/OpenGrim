package a;

import com.mojang.blaze3d.shaders.ShaderType;
import native.Loader;
import net.minecraft.resources.Identifier;

record DI(Identifier M7, ShaderType Qa) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native Identifier M7();

   public native ShaderType Qa();

   static {
      Loader.initClass(DI.class);
   }
}
