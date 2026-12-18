package a;

import native.Loader;

public record CJA(xC Jy, zr _d, TU nX, float WU, RM P7, HU Sv, RL HN, float Wu, int OF, boolean wY, boolean w3, boolean w6, boolean wM, boolean wA, boolean wg) {
   private static long a;

   public CJA(xC Jy, zr _d, TU nX, float WU, RM P7, HU Sv, RL HN, float Wu, int OF, boolean wY, boolean w3, boolean w6, boolean wM, boolean wA, boolean wg) {
      P7 = P7 == null ? RM.u : P7;
      Sv = Sv == null ? HU.T : Sv;
      HN = HN == null ? RL.c : HN;
      this.Jy = Jy;
      this._d = _d;
      this.nX = nX;
      this.WU = WU;
      this.P7 = P7;
      this.Sv = Sv;
      this.HN = HN;
      this.Wu = Wu;
      this.OF = OF;
      this.wY = wY;
      this.w3 = w3;
      this.w6 = w6;
      this.wM = wM;
      this.wA = wA;
      this.wg = wg;
   }

   public static native pB W(xC var0, zr var1, TU var2);

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native xC Jy();

   public native zr _d();

   public native TU nX();

   public native float WU();

   public native RM P7();

   public native HU Sv();

   public native RL HN();

   public native float Wu();

   public native int OF();

   public native boolean wY();

   public native boolean w3();

   public native boolean w6();

   public native boolean wM();

   public native boolean wA();

   public native boolean wg();

   static {
      Loader.initClass(CJA.class);
      _6aca0ee8ca1448eb28ae3aa2702b31d2();
   }

   private static native void _6aca0ee8ca1448eb28ae3aa2702b31d2();
}
