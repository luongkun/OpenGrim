package a;

import java.util.function.Predicate;
import org.jspecify.annotations.Nullable;

public record iK(mz dg, double Ki, mz dQ, int pi, boolean O8, il gM, SI Oh, Predicate<SI> sb) {
   public @Nullable mz J(TU var1, int var2, int var3) {
      try (GH var4 = this.C()) {
         var4.w(var1).r(var2).r(var3);
         this.s(var4);
         return var4.I(vI.f(var4.u(), var4.K())) == 1 ? var4.R(0) : null;
      }
   }

   public iK n(int var1) {
      return new iK(this.dg, this.Ki, this.dQ, this.pi + var1, this.O8, this.gM, this.Oh, this.sb);
   }

   GH C() {
      return GH.s(this.gM, this.Oh, this.sb);
   }

   void s(GH var1) {
      var1.f(this.dg).r(this.Ki).f(this.dQ).r(this.pi).N(this.O8).m(pN.V);
   }
}
