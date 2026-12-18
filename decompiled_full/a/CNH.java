package a;

public class CNH extends CNP {
   private static final iR<CNH> r = new iR<>(CNH::new);

   private CNH(D7 var1, int var2) {
      super(var1, var2);
   }

   public static CNH k(D7 var0) {
      return r.K(var0);
   }

   public static CNH v(String var0) {
      return r.K(D7.d(var0));
   }
}
