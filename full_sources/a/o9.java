package a;

import java.util.List;

public record o9(List<CP3> R2) {
   public o9(List<CP3> R2) {
      R2 = R2 == null ? List.of() : List.copyOf(R2);
      this.R2 = R2;
   }

   public static o9 S() {
      return new o9(List.of());
   }

   public static o9 m(CP3... var0) {
      return new o9(var0 == null ? List.of() : List.of(var0));
   }

   public boolean d() {
      return this.R2.isEmpty();
   }
}
