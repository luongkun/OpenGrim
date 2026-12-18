package a;

public record dy(int gs, int gp) {
   public dy(int gs, int gp) {
      gs = Math.max(0, gs);
      gp = Math.max(gs, gp);
      this.gs = gs;
      this.gp = gp;
   }

   public static dy M(int var0) {
      return new dy(var0, var0 + 1);
   }

   public boolean d(int var1) {
      return var1 >= this.gs && var1 < this.gp;
   }

   public int gq() {
      return this.gp - this.gs;
   }
}
