package a;

import java.util.function.Predicate;

public record eO(Priority cF, C01 nD, Predicate<C01> R0, Object Dl) {
   public boolean W() {
      return QO.w(this.Dl, this::lambda$make$0);
   }

   private Boolean lambda$make$0() {
      return this.R0.test(this.nD);
   }
}
