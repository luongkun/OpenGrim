package a;

import java.util.Objects;

public record Kp(t ih) implements Qj {
   public Kp(t ih) {
      Objects.requireNonNull(ih, null);
      this.ih = ih;
   }
}
