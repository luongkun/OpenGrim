package a;

import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.model.player.PlayerModel;

public class C0F implements CN4 {
   private static final Map<PlayerModel, C0F> w = new WeakHashMap<>();
   private final vm b;
   private final vm v;
   private final vm h;
   private final vm N;
   private final vm e;
   private final vm Y;

   private C0F(PlayerModel var1) {
      this.b = new vm(var1.head);
      this.v = new vm(var1.body);
      this.h = new vm(var1.rightArm);
      this.N = new vm(var1.leftArm);
      this.e = new vm(var1.rightLeg);
      this.Y = new vm(var1.leftLeg);
   }

   public static C0F n(PlayerModel var0) {
      return w.computeIfAbsent(var0, C0F::new);
   }

   @Override
   public VE C() {
      return this.b;
   }

   @Override
   public VE k() {
      return this.v;
   }

   @Override
   public VE c() {
      return this.h;
   }

   @Override
   public VE U() {
      return this.N;
   }

   @Override
   public VE N() {
      return this.e;
   }

   @Override
   public VE S() {
      return this.Y;
   }
}
