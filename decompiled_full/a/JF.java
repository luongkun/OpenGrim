package a;

import com.mojang.blaze3d.vertex.PoseStack;
import java.lang.invoke.MethodHandles;
import net.minecraft.world.entity.Entity;

record JF(Entity N4, float yR, PoseStack mR) implements CP7 {
   private static final CJy o = CJy.y("posteffect/entity", null, DV.q);
   private static final long a = odd.ft(MethodHandles.lookup().lookupClass());

   public CJy m() {
      return o;
   }

   @Override
   public CEE C() {
      long var1 = a ^ 67315454400964L;
      long var3 = var1 ^ 86973893247389L;
      return new CJN(var3);
   }
}
