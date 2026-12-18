package a;

import native.Loader;

public record UQ(long KG, int qa, String ro) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native long KG();

   public native int qa();

   public native String ro();

   static {
      Loader.initClass(UQ.class);
   }
}
