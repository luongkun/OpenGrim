package a;

public class CND extends CNP {
   private static final iR<CND> L = new iR<>(CND::new);

   private CND(D7 var1, int var2) {
      super(var1, var2);
   }

   public static CND d(D7 var0) {
      return L.K(var0);
   }

   public static CND n(String var0) {
      return L.K(D7.d(var0));
   }
}
