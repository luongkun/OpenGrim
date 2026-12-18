package a;

import java.util.Objects;

public record VF(CFO pQ, boolean io) {
   static final VF g = new VF(null, false);
   static final VF H = new VF(null, true);

   public VF(CFO pQ, boolean io) {
      assert !io || pQ == null : "a restart hands the lane to no spring";
      this.pQ = pQ;
      this.io = io;
   }

   static VF v(CFO var0) {
      return new VF(Objects.requireNonNull(var0, null), false);
   }
}
