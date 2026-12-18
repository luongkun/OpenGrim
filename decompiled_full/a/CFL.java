package a;

import java.util.List;
import org.jspecify.annotations.Nullable;

public class CFL implements F5 {
   private final BT n = new BT(true);

   @Override
   public @Nullable oD f(cC var1) {
      try {
         if (var1 == cC.A) {
            return oD.R;
         }
      } catch (Pl var2) {
         throw a(var2);
      }

      return null;
   }

   @Override
   public void x(cC var1, J var2, Dw var3) {
      List var4 = _P.O().W(var2.q());

      try {
         if (var4.size() < 2) {
            return;
         }
      } catch (Pl var7) {
         throw a(var7);
      }

      pD var5 = _P.y().e().z();
      C0D var6 = var3.m(var5, this.n.j().O(), this.n.R().O(), this.n.F().c());
      BW.y(var3.U(), var4, var5, true, 0.2F, od.T);
      BW.y(var6, var4, var5, true, 0.2F, od.T);
   }

   private static Pl a(Pl var0) {
      return var0;
   }
}
