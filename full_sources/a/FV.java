package a;

import native.Loader;

public record FV(int ak, mt r2, String vK, boolean ai) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int ak();

   public native mt r2();

   public native String vK();

   public native boolean ai();

   static {
      Loader.initClass(FV.class);
   }
}
