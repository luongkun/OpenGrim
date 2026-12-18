package a;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public record fv(od Fs, List<Q2> Wx, dK iF, float o0, float o8, boolean xR, boolean xN, boolean x2, m ph, m pC, Gz Bw) {
   public static fv N(od var0) {
      return new fv(var0, List.of(new Q2(0.0F, var0), new Q2(1.0F, var0)), dK.o, 0.0F, 1.0F, false, false, true, m.Q, m.Q, null);
   }

   public static fv x(od var0, boolean var1) {
      return new fv(var0, M(var0), dK.o, 0.0F, 1.0F, false, false, var1, m.Q, m.Q, null);
   }

   public static List<Q2> M(od var0) {
      return List.of(new Q2(0.0F, var0), new Q2(1.0F, od.T));
   }

   public static List<Q2> A(List<Q2> var0, od var1) {
      ArrayList var2 = new ArrayList();
      if (var0 != null) {
         for (Q2 var4 : var0) {
            if (var4 != null) {
               var2.add(var4);
            }
         }
      }

      if (var2.isEmpty()) {
         var2.add(new Q2(0.0F, var1));
      }

      if (var2.size() == 1) {
         var2.add(new Q2(1.0F, ((Q2)var2.getFirst()).Kj()));
      }

      var2.sort(Comparator.comparingDouble(Q2::T2));
      return List.copyOf(var2.subList(0, Math.min(var2.size(), 64)));
   }

   public static float e(float var0) {
      return Float.isFinite(var0) ? Math.floorMod(Math.round(var0), 360) : 0.0F;
   }

   public static float G(float var0) {
      return Float.isFinite(var0) ? Math.clamp(var0, 0.0F, 1.0F) : 1.0F;
   }

   public fv K(od var1) {
      List var2;
      if (this.Wx.isEmpty()) {
         var2 = List.of(new Q2(0.0F, var1), new Q2(1.0F, var1));
      } else {
         ArrayList var3 = new ArrayList<>(this.Wx);
         var3.set(0, new Q2(((Q2)var3.getFirst()).T2(), var1));
         var2 = List.copyOf(var3);
      }

      return new fv(var1, var2, this.iF, this.o0, this.o8, this.xR, this.xN, this.x2, this.ph, this.pC, this.Bw);
   }

   public fv K(List<Q2> var1) {
      return new fv(((Q2)var1.getFirst()).Kj(), var1, this.iF, this.o0, this.o8, this.xR, this.xN, this.x2, this.ph, this.pC, this.Bw);
   }

   public fv o(dK var1) {
      return new fv(this.Fs, this.Wx, var1, this.o0, this.o8, this.xR, this.xN, this.x2, this.ph, this.pC, null);
   }

   public fv d(float var1) {
      return new fv(this.Fs, this.Wx, this.iF, var1, this.o8, this.xR, this.xN, this.x2, this.ph, this.pC, null);
   }

   public fv H(float var1) {
      return new fv(this.Fs, this.Wx, this.iF, this.o0, var1, this.xR, this.xN, this.x2, this.ph, this.pC, this.Bw);
   }

   public fv m(boolean var1) {
      return new fv(this.Fs, this.Wx, this.iF, this.o0, this.o8, var1, this.xN, this.x2, this.ph, this.pC, this.Bw);
   }

   public fv Z(boolean var1) {
      return new fv(this.Fs, this.Wx, this.iF, this.o0, this.o8, this.xR, var1, this.x2, this.ph, this.pC, this.Bw);
   }

   public fv z(boolean var1) {
      return new fv(this.Fs, this.Wx, this.iF, this.o0, this.o8, this.xR, this.xN, var1, this.ph, this.pC, this.Bw);
   }

   public fv V(od var1, m var2) {
      return new fv(var1, M(var1), this.iF, this.o0, this.o8, false, false, this.x2, var2, this.pC, this.Bw);
   }

   public fv N(List<Q2> var1, dK var2, float var3, m var4, Gz var5) {
      return new fv(((Q2)var1.getFirst()).Kj(), var1, var2, var3, (float)var4.Hs(), true, false, this.x2, this.ph, var4, var5);
   }
}
