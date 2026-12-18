package a;

import java.util.Objects;

public record fJ(CNM gZ, int _c, double ek, boolean PV) {
   public fJ(CNM gZ, int _c, double ek, boolean PV) {
      Objects.requireNonNull(gZ, null);
      if (_c < 1) {
         throw new IllegalArgumentException((String)null);
      }

      if (!(ek > 0.0)) {
         throw new IllegalArgumentException((String)null);
      }

      this.gZ = gZ;
      this._c = _c;
      this.ek = ek;
      this.PV = PV;
   }

   public static fJ R(CNM var0, int var1) {
      return new fJ(var0, var1, 1.0, true);
   }

   public static fJ l(CNM var0, int var1, double var2) {
      return new fJ(var0, var1, var2, false);
   }
}
