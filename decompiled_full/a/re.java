package a;

import java.util.Objects;

public record re(Lr properties, CEP l6) implements TD {
   public re(Lr properties, CEP l6) {
      Objects.requireNonNull(properties, null);
      Objects.requireNonNull(l6, null);
      this.properties = properties;
      this.l6 = l6;
   }
}
