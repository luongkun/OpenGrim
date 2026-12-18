package a;

public class CNM extends CNP {
   private static final iR<CNM> x = new iR<>(CNM::new);

   private CNM(D7 var1, int var2) {
      super(var1, var2);
   }

   public static CNM o(D7 var0) {
      return x.K(var0);
   }

   public static CNM f(String var0) {
      return x.K(D7.d(var0));
   }
}
