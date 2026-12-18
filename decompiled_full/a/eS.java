package a;

import java.util.Objects;

public record eS(int tO, aO MY) {
   public eS(int tO, aO MY) {
      Objects.requireNonNull(MY, null);
      if (tO < 0) {
         throw new IllegalArgumentException((String)null);
      }

      this.tO = tO;
      this.MY = MY;
   }
}
