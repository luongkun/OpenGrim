package a;

import java.util.Objects;

record SR(Gg Hu, int II, int K) implements Oy {
   @Override
   public Oy R(int var1, int var2) {
      Objects.checkFromIndexSize(var1, var2, this.K);
      return new SR(
         new Gg(this.Hu.eS(), this.Hu.ts() + Math.multiplyExact(var1, this.II), Math.multiplyExact(var2, this.II), this.Hu.KN() + var1), this.II, var2
      );
   }
}
