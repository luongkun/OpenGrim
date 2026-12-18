package a;

import java.util.Objects;

public record PJ(g0 _t, int CR) implements HH {
   public PJ(g0 _t, int CR) {
      Objects.requireNonNull(_t, null);
      if (CR < 0) {
         throw new IllegalArgumentException((String)null);
      }

      this._t = _t;
      this.CR = CR;
   }
}
