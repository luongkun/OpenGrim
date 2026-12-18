package a;

public record Hs(Gz qM, pL E8, boolean vq, boolean vS, int gb) {
   public static Hs R(pD var0, int var1, int var2, ls var3) {
      if (var0 instanceof C3 var22) {
         double var24 = var22.ho().v5() * var22.J5();
         double var26 = var22.ho().vD() * var22.J5();
         double var28 = Math.max(var24 + var22.hO().v5(), 1.0E-9);
         double var29 = Math.max(var26 + var22.hO().vD(), 1.0E-9);
         double var30 = var3.Y() / var28;

         double var31 = switch (sZ.F[var22.BN().ordinal()]) {
            case 1 -> 0.0;
            case 2 -> (Math.ceil(var30) - var30) * 0.5;
            case 3 -> Math.ceil(var30) - var30;
            default -> throw new MatchException(null, null);
         };
         double var17 = var3.U() / var29;

         double var19 = switch (sZ.F[var22.B7().ordinal()]) {
            case 1 -> 0.0;
            case 2 -> (Math.ceil(var17) - var17) * 0.5;
            case 3 -> Math.ceil(var17) - var17;
            default -> throw new MatchException(null, null);
         };
         Gz var21 = Gz.Z(var31, var19).H(Gz.J(var30, var17));
         return new Hs(var21, new pL(var24 / var28, var26 / var29), false, true, var22.ow().ordinal());
      } else {
         C0s var4 = switch (var0) {
            case CPb var7 -> var7.Dk();
            case DT var8 -> var8.bf();
            case RO var9 -> var9.uA();
            default -> C0s.e();
         };
         double var23 = Math.max(var1, 1);
         double var25 = Math.max(var2, 1);
         double var27 = var23 / var25;
         double var11 = Math.max(var3.Y(), 1.0E-9) / Math.max(var3.U(), 1.0E-9);
         boolean var14 = false;
         boolean var15 = false;
         Gz var13;
         if (var4.KB() == pM.C) {
            var13 = var4.T8().m();
            var14 = true;
         } else if (var4.KB() == pM.h) {
            var13 = Gz.G;
            var15 = true;
         } else if (var4.KB() == pM.X) {
            var13 = var27 > var11 ? C(Gz.J(1.0, var27 / var11)) : C(Gz.J(var11 / var27, 1.0));
            var14 = true;
         } else {
            var13 = var27 > var11 ? C(Gz.J(var11 / var27, 1.0)) : C(Gz.J(1.0, var27 / var11));
         }

         Gz var16 = C(Gz.m(-var4.d1()).H(Gz.J(1.0 / Math.max(var4.dK(), 1.0E-9), 1.0 / Math.max(var4.dK(), 1.0E-9))));
         return new Hs(var13.H(var16), pL.c, var14, var15, 0);
      }
   }

   private static Gz C(Gz var0) {
      return Gz.Z(0.5, 0.5).H(var0).H(Gz.Z(-0.5, -0.5));
   }
}
