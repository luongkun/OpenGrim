package a;

public class CNX extends CNP {
   private static final iR<CNX> V = new iR<>(CNX::new);

   private CNX(D7 var1, int var2) {
      super(var1, var2);
   }

   public static CNX G(D7 var0) {
      return V.K(var0);
   }

   public static CNX S(String var0) {
      return V.K(D7.d(var0));
   }
}
