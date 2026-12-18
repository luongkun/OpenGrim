package a;

import java.util.ArrayList;
import java.util.List;

public record Xp(CND pe, CNS FS) {
   public static Xp X(CND var0) {
      return new Xp(var0, CNS.g(var0).getFirst());
   }

   public static List<Xp> m(CND var0) {
      List var1 = CNS.g(var0);
      ArrayList var2 = new ArrayList(var1.size());

      for (CNS var4 : var1) {
         var2.add(new Xp(var0, var4));
      }

      return var2;
   }

   public String d() {
      return this.C();
   }

   public String C() {
      return this.FS.V(ia.N().l().h(this.pe).U());
   }

   public boolean B(SI var1) {
      return var1.c() == this.pe && this.FS.r(var1);
   }
}
