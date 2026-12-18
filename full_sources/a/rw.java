package a;

import java.util.Objects;
import org.jspecify.annotations.Nullable;

public record rw(Hf Nx, int Yk, String LQ, @Nullable String LL) implements HH {
   public rw(Hf Nx, int Yk, String LQ, @Nullable String LL) {
      Objects.requireNonNull(Nx, null);
      if (Yk < 0) {
         throw new IllegalArgumentException((String)null);
      }

      if (LQ == null || LQ.isBlank()) {
         throw new IllegalArgumentException((String)null);
      }

      if (LL != null && LL.isBlank()) {
         throw new IllegalArgumentException((String)null);
      }

      this.Nx = Nx;
      this.Yk = Yk;
      this.LQ = LQ;
      this.LL = LL;
   }
}
