package a;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;

public record RI(VoxelShape r0) implements Kr {
   @Override
   public boolean y() {
      return this.r0.isEmpty();
   }

   @Override
   public List<W5> c() {
      List var1 = this.r0.toAabbs();
      ArrayList var2 = new ArrayList(var1.size());

      for (AABB var4 : var1) {
         var2.add(pi.F(var4));
      }

      return var2;
   }

   @Override
   public W5 n() {
      return pi.F(this.r0.bounds());
   }

   @Override
   public double V(CU var1) {
      return this.r0.max(pi.F(var1));
   }

   @Override
   public double J(CU var1, double var2, double var4) {
      return this.r0.max(pi.F(var1), var2, var4);
   }

   @Override
   public Kr U(iq var1) {
      return new RI(this.r0.getFaceShape(pi.D(var1)));
   }

   @Override
   public boolean p(iq var1) {
      return Block.isFaceFull(this.r0, pi.D(var1));
   }

   @Override
   public Kr N(wq var1) {
      return new RI(this.r0.move(new Vec3i(var1.W(), var1.O(), var1.S())));
   }

   @Override
   public Optional<mz> a(mz var1) {
      return this.r0.closestPointTo(pi.m(var1)).map(pi::x);
   }

   @Override
   public @Nullable lz W(mz var1, mz var2, wX var3) {
      BlockHitResult var4 = this.r0.clip(pi.m(var1), pi.m(var2), pi.u(var3));
      return var4 == null ? null : PI.Q(var4);
   }
}
