package a;

import java.util.Objects;

public record vh(CEH Td, int hk, int hQ, int hp, int hm, int h6, int hw, int hx, boolean Dm) {
   public vh(CEH Td, int hk, int hQ, int hp, int hm, int h6, int hw, int hx, boolean Dm) {
      Objects.requireNonNull(Td, null);
      if (hk <= hm && hQ <= h6 && hp <= hw) {
         this.Td = Td;
         this.hk = hk;
         this.hQ = hQ;
         this.hp = hp;
         this.hm = hm;
         this.h6 = h6;
         this.hw = hw;
         this.hx = hx;
         this.Dm = Dm;
      } else {
         throw new IllegalArgumentException((String)null);
      }
   }

   public W5 I() {
      return new W5(this.hk, this.hQ, this.hp, this.hm + 1.0, this.h6 + 1.0, this.hw + 1.0);
   }

   public boolean b(double var1, double var3) {
      return this.h6 >= var1 && this.hQ <= var3;
   }

   public boolean Q(int var1) {
      return this.hx >= (this.Dm ? (var1 + 1) / 2 : var1);
   }
}
