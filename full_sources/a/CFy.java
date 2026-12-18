package a;

public record CFy(long jg, long jM) {
   static final CFy H = new CFy(0L, -1L);

   public boolean b() {
      return this.jM >= 0L;
   }

   long jG() {
      return Math.max(this.jg, this.jM);
   }
}
