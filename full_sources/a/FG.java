package a;

public record FG(String ny, String nW, String nF, int Ik, boolean Jz) {
   public static FG S(String var0, String var1, int var2) {
      return new FG(var0, "", var1, var2, false);
   }

   public static FG M(String var0, String var1, int var2, boolean var3) {
      return new FG("", var0, var1, var2, var3);
   }
}
