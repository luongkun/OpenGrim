package a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import org.jspecify.annotations.Nullable;

public record nH(xC jh, @Nullable AY DK, v4 uk, int[] BA) {
   private static final int[] G = N9.N(new int[]{58, 32}).k();

   boolean z() {
      return this.uk instanceof vB var1 && this.DK != null ? var1.Q(this.DK) : this.jh.L();
   }

   boolean U(boolean var1) {
      if (!this.uk.K() && (!var1 || this.z())) {
         if (!(this.uk instanceof vS var2)) {
            return this.uk instanceof vB var4 ? var4.e() : false;
         } else {
            return var2.t() && !var2.Z();
         }
      } else {
         return false;
      }
   }

   static List<nH> P(Collection<xC> var0) {
      ArrayList var1 = new ArrayList();

      for (xC var3 : var0) {
         int[] var4 = var3.U();
         if (var4 != null) {
            for (vS var6 : var3.A()) {
               var1.add(new nH(var3, null, var6, var4));
            }
         }

         Set var7 = Collections.newSetFromMap(new IdentityHashMap());
         U(var1, var7, var3, var3.c(), null);
      }

      return List.copyOf(var1);
   }

   private static void U(List<nH> var0, Set<AY> var1, xC var2, List<AY> var3, int @Nullable [] var4) {
      for (AY var6 : var3) {
         if (var1.add(var6)) {
            int[] var7 = var4 == null ? var6.q() : cb.S(var4, G, var6.q());

            for (vB var9 : var6.U()) {
               var0.add(new nH(var2, var6, var9, var7));
            }

            for (Er var11 : var6.R()) {
               U(var0, var1, var2, var11.Ga(), var11.Bd() == null ? var4 : var11.Bd());
            }
         }
      }
   }
}
