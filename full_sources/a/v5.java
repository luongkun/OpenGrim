package a;

import native.Loader;

public class v5 {
   private final int E;
   private final String I;
   private String O = "";
   private boolean U;

   v5(int var1, String var2) {
      this.E = var1;
      this.I = var2;
   }

   native int P(Object[] var1);

   public native String u();

   public native String N();

   public native boolean B();

   native void B(Object[] var1);

   static {
      Loader.initClass(v5.class);
   }
}
