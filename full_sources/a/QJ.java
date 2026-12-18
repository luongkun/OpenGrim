package a;

import java.lang.invoke.MethodHandles;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.Font.PreparedText;
import net.minecraft.util.ARGB;
import net.minecraft.util.FormattedCharSequence;
import org.joml.Matrix3x2fc;

record QJ(Matrix3x2fc Wc, Font xK, Object fw, W7 On, float mk, float mq, int Eq, boolean NG) implements CP7, Rn {
   private static final CJy Y = CJy.y("vanilla/font-gui", null, DV.g);
   private static final long a = odd.Kt(MethodHandles.lookup().lookupClass());

   @Override
   public vn a() {
      return Y;
   }

   @Override
   public CEE C() {
      long var1 = a ^ 91246775700839L;
      long var3 = var1 ^ 117010386943622L;
      return new vD(var3);
   }

   void L(KZ var1) {
      if (this.fw != null && ARGB.alpha(this.Eq) != 0) {
         var1.Q(new Object[]{C02.S(this.Wc)});
         this.y().visit(var1);
      }
   }

   private PreparedText y() {
      return switch (this.On) {
         case s -> this.xK.prepareText((String)this.fw, this.mk, this.mq, this.Eq, this.NG, 0);
         case Q -> this.xK.prepareText((FormattedCharSequence)this.fw, this.mk, this.mq, this.Eq, this.NG, false, 0);
      };
   }
}
