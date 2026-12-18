package a;

import native.Loader;

public record CEu(CuF _H, CuF _M) {
   public static native CEu x();

   public static native CEu Z(CuF var0, CuF var1);

   public native boolean D();

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native CuF _H();

   public native CuF _M();

   static {
      Loader.initClass(CEu.class);
   }
}
