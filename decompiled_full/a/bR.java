package a;

import java.util.Objects;

public record bR(CNg _Q, int pm) {
   public bR(CNg _Q, int pm) {
      Objects.requireNonNull(_Q, null);
      this._Q = _Q;
      this.pm = pm;
   }
}
