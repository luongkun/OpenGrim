package a;

import native.Loader;

public record CPu(int QC, int QN, TF LG) {
   private static long a;

   public CPu(int QC, int QN, TF LG) {
      LG = LG == null ? TF.D : LG;
      this.QC = QC;
      this.QN = QN;
      this.LG = LG;
   }

   public static native CPu c(int var0, int var1);

   public static native CPu r(C0c var0, C0c var1);

   public static native CPu Z(C0c var0, int var1);

   public static native CPu I(int var0, C0c var1);

   public static native CPu H(int var0, int var1);

   public static native CPu W(C0c var0, C0c var1);

   public static native CPu S(C0c var0, int var1);

   public static native CPu r(int var0, C0c var1);

   public static native CPu w(int var0, int var1);

   public static native CPu g(int var0, int var1);

   public static native CPu q(int var0);

   public static native CPu r(C0c var0);

   public static native CPu V(int var0, int var1);

   public static native CPu d(C0c var0, int var1);

   public static native CPu W(int var0, int var1);

   public static native CPu X(C0c var0, int var1);

   public static native CPu J(int var0);

   public static native CPu T(int var0, int var1);

   public static native CPu B(C0c var0);

   public native o9 n();

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int QC();

   public native int QN();

   public native TF LG();

   static {
      Loader.initClass(CPu.class);
      _063eebe18a2913355442bfb6c942e677();
   }

   private static native void _063eebe18a2913355442bfb6c942e677();
}
