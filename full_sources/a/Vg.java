package a;

import native.Loader;

public class Vg {
   private final int C;
   private final int c;
   private final CharSequence M;
   private final boolean t;

   Vg(int var1, int var2, CharSequence var3, boolean var4) {
      this.C = var1;
      this.c = var2;
      this.M = var3;
      this.t = var4;
   }

   native int m(Object[] var1);

   native int U(Object[] var1);

   public native CharSequence X();

   native boolean w(Object[] var1);

   static {
      Loader.initClass(Vg.class);
   }
}
