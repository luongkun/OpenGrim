package a;

public class CNq extends CNP {
   private static final iR<CNq> w = new iR<>(CNq::new);

   private CNq(D7 var1, int var2) {
      super(var1, var2);
   }

   public static CNq A(D7 var0) {
      return w.K(var0);
   }

   public static CNq v(String var0) {
      return w.K(D7.d(var0));
   }
}
