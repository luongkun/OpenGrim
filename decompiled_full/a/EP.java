package a;

import native.Loader;

public class EP extends E0 {
   private final String P;
   private final mz q;
   private final String H;
   private boolean N;

   public EP(String var1, mz var2, String var3) {
      this.P = var1;
      this.q = var2;
      this.H = var3;
   }

   @Override
   public native String J();

   @Override
   public native mz O();

   @Override
   public native String i();

   public native boolean o();

   public native EP I(boolean var1);

   static {
      Loader.initClass(EP.class);
   }
}
