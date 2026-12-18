package a;

public record PT<L, R>(L TG, R Tr) {
   public static <L, R> PT<L, R> X(L var0, R var1) {
      return new PT<>((L)var0, (R)var1);
   }
}
