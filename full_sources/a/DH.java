package a;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

public record DH(List<CEi> Iu, long wR) {
   public DH(List<CEi> Iu, long wR) {
      Iu = List.copyOf(Objects.requireNonNull(Iu, null));
      this.Iu = Iu;
      this.wR = wR;
   }

   public boolean M() {
      return this.Iu.isEmpty();
   }

   public DH Y(@Nullable DH var1) {
      if (var1 == null) {
         return this;
      }

      HashSet var2 = new HashSet<>(var1.Iu);
      ArrayList var3 = new ArrayList();

      for (CEi var5 : this.Iu) {
         if (!var2.contains(var5)) {
            var3.add(var5);
         }
      }

      return new DH(var3, this.wR);
   }
}
