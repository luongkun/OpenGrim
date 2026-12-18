package a;

import org.jspecify.annotations.Nullable;

public record CJY(int AR, mt RH, boolean it, int Ao, float Wt, float Wi) {
   public static CJY W(int var0, Pg var1, float var2) {
      return Y(var0, var1, var2, null);
   }

   public CJY H(Pg var1, float var2) {
      return Y(this.AR, var1, var2, this);
   }

   private static CJY Y(int var0, Pg var1, float var2, @Nullable CJY var3) {
      float var4 = 1.0F;
      if (var1.x() && var1.l() > 0 && var1.r() > 0) {
         var4 = Math.max(0.0F, (float)(var1.r() - var1.l()) / var1.r());
      }

      boolean var5 = !var1.W();
      int var6 = var5 ? var1.s() : 0;
      var4 = var5 ? var4 : 1.0F;
      var2 = var5 ? Math.clamp(var2, 0.0F, 1.0F) : 0.0F;
      mt var7 = var3 != null && var3.RH().pj().equals(var1) ? var3.RH() : new mt(var1);
      return var3 != null
            && var3.RH() == var7
            && var3.it() == var5
            && var3.Ao() == var6
            && Float.compare(var3.Wt(), var4) == 0
            && Float.compare(var3.Wi(), var2) == 0
         ? var3
         : new CJY(var0, var7, var5, var6, var4, var2);
   }

   public int Ax() {
      return (int)(this.Wt * 100.0F);
   }
}
