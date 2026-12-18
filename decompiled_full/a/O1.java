package a;

import java.util.Objects;

public record O1(int vR, pL mb) {
   public O1(int vR, pL mb) {
      if (vR < 0) {
         throw new IllegalArgumentException((String)null);
      }

      Objects.requireNonNull(mb, null);
      this.vR = vR;
      this.mb = mb;
   }
}
