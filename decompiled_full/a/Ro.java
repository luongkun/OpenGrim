package a;

import java.lang.invoke.MethodHandles;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;

public class Ro {
   private static final long a = odd.io(MethodHandles.lookup().lookupClass());

   public static n4 G(FluidState var0) {
      return bI.X[Fluid.FLUID_STATE_REGISTRY.getId(var0)];
   }

   public static FluidState T(n4 var0) {
      return ((WY)var0).am();
   }

   public static CNX H(Fluid var0) {
      return (CNX)bI.d.u(new Object[]{var0});
   }

   public static Fluid L(CNX var0) {
      long var1 = a ^ 114902553656764L;
      long var3 = var1 ^ 59731035024875L;
      return (Fluid)bI.d.F(new Object[]{var3, var0}).value();
   }
}
