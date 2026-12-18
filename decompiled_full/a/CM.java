package a;

public record CM(int ke, int kQ, int[] fb) {
   public CM(int ke, int kQ, int[] fb) {
      if (ke >= 0 && kQ >= 0 && fb.length == ke * kQ) {
         this.ke = ke;
         this.kQ = kQ;
         this.fb = fb;
      } else {
         int var10004 = fb.length;
         throw new IllegalArgumentException((String)null);
      }
   }

   public int c(int var1, int var2) {
      return this.fb[var1 + var2 * this.ke];
   }
}
