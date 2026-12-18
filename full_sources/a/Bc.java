package a;

import java.util.Objects;

public record Bc(m properties, od GV, od Gt, od Gz, od Gn) implements N {
   public Bc(m properties, od GV, od Gt, od Gz, od Gn) {
      Objects.requireNonNull(properties, null);
      Objects.requireNonNull(GV, null);
      Objects.requireNonNull(Gt, null);
      Objects.requireNonNull(Gz, null);
      Objects.requireNonNull(Gn, null);
      this.properties = properties;
      this.GV = GV;
      this.Gt = Gt;
      this.Gz = Gz;
      this.Gn = Gn;
   }
}
