package a;

public record tQ(VX Fx, AF el) implements f7 {
   private static tQ L;

   public static tQ k() {
      VX var0 = CJB.o();
      AF var1 = fo.I();
      tQ var2 = L;
      if (var2 != null && var2.Fx() == var0 && var2.el() == var1) {
         return var2;
      }

      var2 = new tQ(var0, var1);
      L = var2;
      return var2;
   }

   @Override
   public void Q(Runnable var1) {
      this.o(var1, false);
   }

   @Override
   public void d(Runnable var1) {
      this.o(var1, true);
   }

   private void o(Runnable var1, boolean var2) {
      AF var3 = fo.I();
      fo.t(this.el);

      try {
         if (var2) {
            CJB.B(this.Fx, var1);
         } else {
            CJB.M(this.Fx, var1);
         }
      } finally {
         fo.t(var3);
      }
   }
}
