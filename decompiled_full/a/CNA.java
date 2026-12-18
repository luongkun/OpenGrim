package a;

public class CNA extends CNP {
   private static final iR<CNA> c = new iR<>(CNA::new);

   private CNA(D7 var1, int var2) {
      super(var1, var2);
   }

   public static CNA c(D7 var0) {
      return c.K(var0);
   }

   public static CNA T(String var0) {
      return c.K(D7.d(var0));
   }
}
