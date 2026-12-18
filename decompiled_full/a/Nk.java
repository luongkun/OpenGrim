package a;

import native.Loader;

public record Nk(int GL, int Go, CharSequence Fe, String mG, Bt RF, boolean R1, int GX, boolean RY, boolean RM, int G3, boolean RZ) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int GL();

   public native int Go();

   public native CharSequence Fe();

   public native String mG();

   public native Bt RF();

   public native boolean R1();

   public native int GX();

   public native boolean RY();

   public native boolean RM();

   public native int G3();

   public native boolean RZ();

   static {
      Loader.initClass(Nk.class);
   }
}
