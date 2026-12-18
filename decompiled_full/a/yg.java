package a;

import java.util.function.Function;

public record yg<M>(gF EU, Pe sL, IF kP, M ae, O VX) {
   public static <M> yg<M> y(gF var0, Fv var1, String var2, Function<Pe, M> var3) {
      Pe var4 = var0.h().e(ka.k);
      IF var5 = new IF();
      var5.V(i2.U("w-grow h-grow"));
      Object var6 = var3.apply(var4);
      return new yg<>(var0, var4, var5, (M)var6, var1.t(var4, var2, var5, var6));
   }

   public cJ v() {
      return new cJ(this.kP);
   }
}
