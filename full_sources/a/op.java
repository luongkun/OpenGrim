package a;

import java.util.List;

public record op(CF6 _r, CFy uf, CFy ul, long bA, List<cW> eE) {
   private static final double V = 0.9;
   static final op M = new op(CF6.O, CFy.H, CFy.H, 0L, List.of());

   long b() {
      return this.uf.b() ? this.uf.jM() + this.ul.jM() : -1L;
   }

   public LQ V() {
      double var1 = 0.0;
      double var3 = 0.0;

      for (cW var6 : this.eE) {
         var1 += var6._k().bK();
         var3 += var6._k().bo();
      }

      return new LQ(var1, var3);
   }

   public CEL Q() {
      if (!this.uf.b()) {
         return CEL.G;
      } else {
         return this.b() >= this._r.Aa() * 0.9 ? CEL.Y : CEL.k;
      }
   }

   double u(CFy var1) {
      long var2 = this._r.Aa();
      if (var2 <= 0L) {
         return 0.0;
      }

      double var4;
      if (this.Q() == CEL.Y) {
         var4 = var2 - Math.max(0L, var1.jM());
      } else {
         var4 = var2 - var1.jg();
         if (this.uf.b()) {
            var4 = Math.max(var4, this.b() - Math.max(0L, var1.jM()));
         }
      }

      return 1.0E9 / Math.max(var4, var2 * 0.05) - this._r.o();
   }

   public static String z(String var0) {
      String var1 = var0.substring(Math.max(var0.lastIndexOf(46), var0.lastIndexOf(36)) + 1);
      StringBuilder var2 = new StringBuilder(var1.length() + 4);

      for (int var3 = 0; var3 < var1.length(); var3++) {
         char var4 = var1.charAt(var3);
         if (var3 > 0 && Character.isUpperCase(var4) && Character.isLowerCase(var1.charAt(var3 - 1))) {
            var2.append(' ');
         }

         var2.append(var4);
      }

      return var2.toString();
   }
}
