package a;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public record PM(TU Gc, List<mz> rm) {
   public static PM P(il var0, zr var1, W5 var2, wX var3, Predicate<PM> var4) {
      mz var5 = var1.M().x(0.0, -pN.d.W6(), 0.0);

      for (double var9 : new double[]{0.5, 0.85, 0.15}) {
         for (double var14 : new double[]{0.5, 0.15, 0.85}) {
            for (double var19 : new double[]{0.5, 0.15, 0.85}) {
               mz var21 = new mz(wK.v(var14, var2.Z, var2.U), wK.v(var9, var2.p, var2.I), wK.v(var19, var2.c, var2.D));
               PM var22 = p(var0, var1, var2, var3, TU.V(var21.b(var5)));
               if (var22 != null && var4.test(var22)) {
                  return var22;
               }
            }
         }
      }

      return null;
   }

   public static PM p(il var0, zr var1, W5 var2, wX var3, TU var4) {
      DB var5 = it.q(var1, pN.d, var4);
      K4 var6 = tK.r(_0.x(var0, var1, var5).U(var1x -> var1x != var1 && var1x.m() && !var1x.Y()).r(10));
      ArrayList var7 = new ArrayList();
      var7.add(var5.il());
      boolean var8 = false;
      W5 var9 = new W5(var3).X(0.025);

      for (int var10 = 1; var10 < var6.Hj().size(); var10++) {
         mz var11 = var6.Hj().get(var10 - 1);
         mz var12 = var6.Hj().get(var10);
         mz var13 = var2.Y(1.0E-6).r(var11, var12).orElse(null);
         mz var14 = var13 == null ? var12 : var13;
         var8 |= var9.r(var11) || var9.r(var11, var14).isPresent();
         var7.add(var14);
         if (var13 != null) {
            return var8 ? new PM(var4, List.copyOf(var7)) : null;
         }
      }

      return null;
   }

   public mz H(mz var1) {
      return var1.u(this.Gc.s().W(var1.F(this.rm.getLast())));
   }

   public boolean U(W5 var1) {
      for (int var2 = 1; var2 < this.rm.size(); var2++) {
         if (var1.r(this.rm.get(var2 - 1), this.rm.get(var2)).isPresent()) {
            return true;
         }
      }

      return false;
   }

   public boolean f(wX var1, Kr var2) {
      for (int var3 = 1; var3 < this.rm.size(); var3++) {
         if (var2.W(this.rm.get(var3 - 1), this.rm.get(var3), var1) != null) {
            return true;
         }
      }

      return false;
   }
}
