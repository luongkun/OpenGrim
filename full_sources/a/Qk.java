package a;

import java.util.List;
import native.Loader;

record Qk(wX iG, lz ue, List<mz> fY) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native wX iG();

   public native lz ue();

   public native List<mz> fY();

   static {
      Loader.initClass(Qk.class);
   }
}
