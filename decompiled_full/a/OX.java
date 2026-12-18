package a;

import org.jspecify.annotations.Nullable;

public record OX(int tG, int tj, @Nullable D7 bd) {
   public static final int e = -1;
   public static final int E = 1;
   public static final int d = 2;
   public static final int A = 4;
   public static final int F = 8;
   public static final int b = 16;
   public static final OX S = new OX(-1, 0, null);
   private static final int s = 31;

   public OX(int tG, int tj, @Nullable D7 bd) {
      if (tG != -1 && (tG & 0xFF000000) != 0) {
         Integer.toHexString(tG);
         throw new IllegalArgumentException((String)null);
      }

      if ((tj & -32) != 0) {
         Integer.toBinaryString(tj);
         Integer.toBinaryString(31);
         throw new IllegalArgumentException((String)null);
      }

      this.tG = tG;
      this.tj = tj;
      this.bd = bd;
   }

   public boolean P() {
      return this.tG != -1;
   }

   public boolean h() {
      return (this.tj & 1) != 0;
   }

   public boolean Q() {
      return (this.tj & 2) != 0;
   }

   public boolean m() {
      return (this.tj & 4) != 0;
   }

   public boolean j() {
      return (this.tj & 8) != 0;
   }

   public boolean E() {
      return (this.tj & 16) != 0;
   }
}
