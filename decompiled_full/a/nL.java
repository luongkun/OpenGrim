package a;

public record nL(N0 R4, int QI) {
   float T(long var1) {
      long var3 = this.QI > 0 ? Math.floorMod(var1, this.QI) : Math.max(0L, var1);
      return (float)this.R4.M(var3 * 1000000L, 0);
   }
}
