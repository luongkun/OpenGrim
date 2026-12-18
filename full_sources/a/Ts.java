package a;

import java.util.Objects;

public record Ts(rq km, rq kG, boolean g7) {
   static final int e = 0;
   static final int t = 1;
   static final int P = 2;

   public Ts(rq km, rq kG, boolean g7) {
      Objects.requireNonNull(km, null);
      this.km = km;
      this.kG = kG;
      this.g7 = g7;
   }

   public static Ts q(rq var0) {
      return new Ts(var0, null, false);
   }

   public static Ts l(rq var0, rq var1, boolean var2) {
      return new Ts(var0, var1, var2);
   }

   boolean gB() {
      return this.kG != null && this.kG.T() != null;
   }

   int u() {
      if (!this.gB()) {
         return 0;
      } else {
         return this.g7 ? 2 : 1;
      }
   }

   rq k3() {
      return this.gB() ? this.kG : this.km;
   }
}
