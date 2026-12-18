package a;

public record vl(int H6, int He) {
   public vl(int H6, int He) {
      if (H6 > He) {
         throw new IllegalArgumentException((String)null);
      }

      this.H6 = H6;
      this.He = He;
   }

   public vl p(int var1) {
      return var1 >= this.H6 && var1 <= this.He ? this : new vl(Math.min(this.H6, var1), Math.max(this.He, var1));
   }
}
