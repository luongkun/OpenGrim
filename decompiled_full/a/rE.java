package a;

import java.util.Objects;

public record rE(CN2 f, int C, int G, boolean i, boolean Y, boolean X) {
   public static final int c = -1;

   public rE(CN2 f, int C, int G, boolean i, boolean Y, boolean X) {
      Objects.requireNonNull(f, null);
      this.f = f;
      this.C = C;
      this.G = G;
      this.i = i;
      this.Y = Y;
      this.X = X;
   }

   public rE(CN2 var1, int var2, int var3) {
      this(var1, var2, var3, false, true, true);
   }

   public boolean o() {
      return this.C == -1;
   }
}
