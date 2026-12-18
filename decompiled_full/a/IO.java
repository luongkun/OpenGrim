package a;

import java.util.Objects;

public record IO(c1 FG, float x9) implements Qj {
   public IO(c1 FG, float x9) {
      Objects.requireNonNull(FG, null);
      if (x9 >= 0.0F && x9 <= 1.0F) {
         this.FG = FG;
         this.x9 = x9;
      } else {
         throw new IllegalArgumentException((String)null);
      }
   }
}
