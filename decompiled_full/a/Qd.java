package a;

import java.lang.invoke.MethodHandles;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

public class Qd {
   private static final long a = odd.Kn(MethodHandles.lookup().lookupClass());

   public static CNv c(Holder<Attribute> var0) {
      return (CNv)Dv.Q.u(new Object[]{(Attribute)var0.value()});
   }

   public static Holder<Attribute> T(CNv var0) {
      long var1 = a ^ 53831873130743L;
      long var3 = var1 ^ 9795760440750L;
      return Dv.Q.F(new Object[]{var3, var0});
   }

   public static p7 U(Holder<Attribute> var0, AttributeModifier var1) {
      p7 var10000;
      p7 var10001;
      CNv var10002;
      D7 var10003;
      double var10004;
      PE var10005;
      label24: {
         label23: {
            label22: {
               try {
                  var10000 = new p7;
                  var10001 = var10000;
                  var10002 = c(var0);
                  var10003 = sU.F(var1.id());
                  var10004 = var1.amount();
                  switch (BO.q[var1.operation().ordinal()]) {
                     case 1:
                        break label23;
                     case 2:
                        break label22;
                     case 3:
                        break;
                     default:
                        throw new MatchException(null, null);
                  }
               } catch (MatchException var2) {
                  throw a(var2);
               }

               var10005 = PE.u;
               break label24;
            }

            var10005 = PE.R;
            break label24;
         }

         var10005 = PE.D;
      }

      var10001./* $VF: Unable to resugar constructor */<init>(var10002, var10003, var10004, var10005);
      return var10000;
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }
}
