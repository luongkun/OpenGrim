package a;

import java.util.Objects;
import org.jspecify.annotations.Nullable;

public record VX(boolean Qv, int lL, int lE, int lp, int lR, float rU, float rM, float rN, float rT, @Nullable lO FZ) {
   private static final VX c = new VX(false, 0, 0, 0, 0, 0.0F, 0.0F, 0.0F, 0.0F, null);

   public VX(boolean Qv, int lL, int lE, int lp, int lR, float rU, float rM, float rN, float rT, @Nullable lO FZ) {
      if (!Qv && FZ != null) {
         String.valueOf(FZ);
         throw new IllegalArgumentException((String)null);
      }

      this.Qv = Qv;
      this.lL = lL;
      this.lE = lE;
      this.lp = lp;
      this.lR = lR;
      this.rU = rU;
      this.rM = rM;
      this.rN = rN;
      this.rT = rT;
      this.FZ = FZ;
   }

   public static VX b() {
      return c;
   }

   public VX I(lO var1) {
      if (!this.Qv) {
         String.valueOf(var1);
         throw new IllegalStateException((String)null);
      } else {
         return new VX(true, this.lL, this.lE, this.lp, this.lR, this.rU, this.rM, this.rN, this.rT, Objects.requireNonNull(var1, null));
      }
   }
}
