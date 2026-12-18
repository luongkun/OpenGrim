package a;

import com.mojang.blaze3d.shaders.ShaderType;
import java.util.List;
import java.util.Map;
import native.Loader;
import net.minecraft.resources.Identifier;

record s0(Identifier oG, ShaderType a9, String pT, List<LO> DO, Map<String, Integer> ff) {
   public static native s0 A(String var0, ShaderType var1, String var2, Map<String, Integer> var3, Dm var4);

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native Identifier oG();

   public native ShaderType a9();

   public native String pT();

   public native List<LO> DO();

   public native Map<String, Integer> ff();

   static {
      Loader.initClass(s0.class);
   }
}
