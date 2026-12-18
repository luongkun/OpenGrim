package a;

import java.util.Objects;

public record Fq(Ag j5, int VW, int V3) implements HH {
   public Fq(Ag j5, int VW, int V3) {
      Objects.requireNonNull(j5, null);
      if (VW < 0) {
         throw new IllegalArgumentException((String)null);
      }

      if (V3 < -1) {
         throw new IllegalArgumentException((String)null);
      }

      this.j5 = j5;
      this.VW = VW;
      this.V3 = V3;
   }

   public Fq(Ag var1, int var2) {
      this(var1, var2, -1);
   }
}
