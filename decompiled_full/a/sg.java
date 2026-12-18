package a;

public record sg(int yz, int g9, int yr, int yL, int yP, int yV) {
   public static final sg J = new sg(16777216, 16384, 4096, 64, 1048576, 128);

   public sg(int yz, int g9, int yr, int yL, int yP, int yV) {
      int[] var7 = new int[]{yz, g9, yr, yL, yP, yV};

      for (int var11 : var7) {
         if (var11 <= 0) {
            throw new IllegalArgumentException((String)null);
         }
      }

      this.yz = yz;
      this.g9 = g9;
      this.yr = yr;
      this.yL = yL;
      this.yP = yP;
      this.yV = yV;
   }
}
