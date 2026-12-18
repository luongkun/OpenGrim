package a;

import java.util.Objects;

public record xH(pD CH, int je, int j6) implements HH {
   public static final int r = -1;

   public xH(pD CH, int je, int j6) {
      Objects.requireNonNull(CH, null);
      if (je < 0) {
         throw new IllegalArgumentException((String)null);
      }

      if (j6 < -1) {
         throw new IllegalArgumentException((String)null);
      }

      this.CH = CH;
      this.je = je;
      this.j6 = j6;
   }

   public xH(pD var1, int var2) {
      this(var1, var2, -1);
   }
}
