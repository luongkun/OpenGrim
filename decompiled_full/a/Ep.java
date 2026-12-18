package a;

public record Ep(String fn, String fO, boolean r9) {
   static Ep C(C0x var0) {
      String var1 = var0.ds();
      String var2 = var1.isEmpty() ? var1 : Character.toUpperCase(var1.charAt(0)) + var1.substring(1);
      boolean var3 = var0.AY() == 0;
      return new Ep(var2, var3 ? "Now" : String.valueOf(var0.AY()), var3);
   }
}
