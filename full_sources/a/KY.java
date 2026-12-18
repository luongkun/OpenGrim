package a;

public record KY<L, M, R>(L VB, M Vj, R Vg) {
   public static <L, M, R> KY<L, M, R> L(L var0, M var1, R var2) {
      return new KY<>((L)var0, (M)var1, (R)var2);
   }
}
