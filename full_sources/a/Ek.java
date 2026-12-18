package a;

import native.Loader;

public record Ek(double lw, double lm, double lz, double lY, double ls) {
   public static Ek p;

   public native Ek U(double var1);

   public native Ek Q(double var1, double var3, double var5, double var7);

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native double lw();

   public native double lm();

   public native double lz();

   public native double lY();

   public native double ls();

   static {
      Loader.initClass(Ek.class);
      _86824f8d1884895dbbf8ba30f7040b2a();
   }

   private static native void _86824f8d1884895dbbf8ba30f7040b2a();
}
