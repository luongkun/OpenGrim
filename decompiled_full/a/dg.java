package a;

import java.util.List;
import java.util.Set;
import native.Loader;
import org.jspecify.annotations.Nullable;

public record dg(@Nullable p cf, List<p> VN, Set<String> r3) {
   public static dg O;

   public dg(@Nullable p cf, List<p> VN, Set<String> r3) {
      VN = List.copyOf(VN);
      r3 = Set.copyOf(r3);
      this.cf = cf;
      this.VN = VN;
      this.r3 = r3;
   }

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native @Nullable p cf();

   public native List<p> VN();

   public native Set<String> r3();

   static {
      Loader.initClass(dg.class);
      _86e9e082931c49a8a3fd1f3019d000e7();
   }

   private static native void _86e9e082931c49a8a3fd1f3019d000e7();
}
