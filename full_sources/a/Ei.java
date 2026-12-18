package a;

import org.jspecify.annotations.Nullable;

public record Ei(int t1, int tU, @Nullable pL Mw, @Nullable pL MR) {
   public Ei(int t1, int tU, @Nullable pL Mw, @Nullable pL MR) {
      if (t1 >= 0 && tU >= 0 && t1 != tU) {
         this.t1 = t1;
         this.tU = tU;
         this.Mw = Mw;
         this.MR = MR;
      } else {
         throw new IllegalArgumentException((String)null);
      }
   }

   public Ei(int var1, int var2) {
      this(var1, var2, null, null);
   }

   public boolean A() {
      return this.Mw != null || this.MR != null;
   }
}
