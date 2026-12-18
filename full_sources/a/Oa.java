package a;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.FurnaceResultSlot;
import net.minecraft.world.inventory.MerchantResultSlot;
import net.minecraft.world.inventory.ResultSlot;
import net.minecraft.world.inventory.Slot;

public record Oa(Slot p1) implements CuF {
   @Override
   public int F() {
      return this.p1.index;
   }

   @Override
   public int z() {
      return this.p1.getContainerSlot();
   }

   @Override
   public Pg L() {
      return new zd(this.p1.getItem());
   }

   @Override
   public boolean J() {
      return this.p1.hasItem();
   }

   @Override
   public int d() {
      return this.p1.x;
   }

   @Override
   public int N() {
      return this.p1.y;
   }

   @Override
   public boolean D() {
      return this.p1.container instanceof Inventory;
   }

   @Override
   public boolean D(CuF var1) {
      return var1 instanceof Oa var2 && var2.p1.container == this.p1.container;
   }

   @Override
   public Q6 n() {
      return switch (this.p1) {
         case FurnaceResultSlot var3 -> Q6.W;
         case MerchantResultSlot var4 -> Q6.S;
         case ResultSlot var5 -> Q6.y;
         default -> Q6.e;
      };
   }

   @Override
   public int e(Pg var1) {
      return this.p1.getMaxStackSize(zd.U(var1));
   }

   @Override
   public boolean T(Pg var1) {
      return this.p1.mayPlace(zd.U(var1));
   }

   @Override
   public void C(Pg var1) {
      this.p1.set(zd.U(var1));
   }
}
