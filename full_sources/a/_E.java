package a;

import java.util.Objects;

public record _E<T>(String _I, Class<T> yA) {
   public _E(String _I, Class<T> yA) {
      Objects.requireNonNull(_I, null);
      Objects.requireNonNull(yA, null);
      this._I = _I;
      this.yA = yA;
   }
}
