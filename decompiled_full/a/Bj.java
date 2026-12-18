package a;

import java.util.Map;
import native.Loader;

record Bj(Map<String, Integer> xq, Map<String, Integer> x8) {
   Bj(Map<String, Integer> xq, Map<String, Integer> x8) {
      xq = Map.copyOf(xq);
      x8 = Map.copyOf(x8);
      this.xq = xq;
      this.x8 = x8;
   }

   static native Bj g(jQ var0, jQ var1);

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native Map<String, Integer> xq();

   public native Map<String, Integer> x8();

   static {
      Loader.initClass(Bj.class);
   }
}
