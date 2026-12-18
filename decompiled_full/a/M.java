package a;

public record M(int X7, int XA) {
   public static M e(wX var0) {
      return new M(wc.b(var0.W()), wc.b(var0.S()));
   }

   public long g() {
      return z(this.X7, this.XA);
   }

   public static long z(int var0, int var1) {
      return var0 & 4294967295L | (var1 & 4294967295L) << 32;
   }

   public static int n(long var0) {
      return (int)(var0 & 4294967295L);
   }

   public static int m(long var0) {
      return (int)(var0 >>> 32 & 4294967295L);
   }

   public int X9() {
      return this.X7 << 4;
   }

   public int Xx() {
      return this.XA << 4;
   }

   public int XU() {
      return (this.X7 << 4) + 15;
   }

   public int XJ() {
      return (this.XA << 4) + 15;
   }

   @Override
   public int hashCode() {
      int var1 = 1664525 * this.X7 + 1013904223;
      int var2 = 1664525 * (this.XA ^ -559038737) + 1013904223;
      return var1 ^ var2;
   }

   @Override
   public String toString() {
      return "[" + this.X7 + ", " + this.XA + "]";
   }
}
