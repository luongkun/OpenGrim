package a;

import java.util.List;

public record sa(List<Bh<OX>> fa) {
   public static final sa D = new sa(List.of());

   public sa(List<Bh<OX>> fa) {
      fa = List.copyOf(fa);
      this.fa = fa;
   }

   public static sa w(String var0) {
      return var0.isEmpty() ? D : new sa(List.of(new Bh<>(var0, OX.S)));
   }

   public String k() {
      if (this.fa.size() == 1) {
         return this.fa.getFirst().Ag();
      }

      StringBuilder var1 = new StringBuilder();

      for (Bh var3 : this.fa) {
         var1.append(var3.Ag());
      }

      return var1.toString();
   }
}
