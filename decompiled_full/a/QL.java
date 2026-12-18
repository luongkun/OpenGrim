package a;

import java.util.function.Consumer;
import java.util.function.ObjIntConsumer;
import java.util.function.Predicate;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunkSection;

record QL(LevelChunkSection uF) implements rN {
   @Override
   public boolean B() {
      return this.uF.hasOnlyAir();
   }

   @Override
   public i9 l(int var1, int var2, int var3) {
      return FJ.I(this.uF.getBlockState(var1, var2, var3));
   }

   @Override
   public boolean E(Predicate<i9> var1) {
      return this.uF.maybeHas(QL::lambda$maybeHas$0);
   }

   @Override
   public rN f() {
      return new QL(this.uF.copy());
   }

   @Override
   public int q() {
      return this.uF.getStates().bitsPerEntry();
   }

   @Override
   public void V(Consumer<i9> var1) {
      this.uF.getStates().forEachInPalette(QL::lambda$forEachPaletteEntry$0);
   }

   @Override
   public void T(ObjIntConsumer<i9> var1) {
      this.uF.getStates().count(QL::lambda$count$0);
   }

   private static void lambda$count$0(ObjIntConsumer var0, BlockState var1, int var2) {
      var0.accept(FJ.I(var1), var2);
   }

   private static void lambda$forEachPaletteEntry$0(Consumer var0, BlockState var1) {
      var0.accept(FJ.I(var1));
   }

   private static boolean lambda$maybeHas$0(Predicate var0, BlockState var1) {
      return var0.test(FJ.I(var1));
   }
}
