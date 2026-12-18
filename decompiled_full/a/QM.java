package a;

import org.jspecify.annotations.Nullable;

public record QM(double ET, double EF, @Nullable aW dU, double Ej, double En, double Es) {
   public static QM w(double var0, double var2, aW var4) {
      return new QM(var0, var2, var4, 0.0, 0.0, 0.0);
   }

   public static QM I(double var0, double var2, aW var4) {
      return new QM(var0, var2, var4, 0.0, 0.0, 0.0);
   }

   public static QM i(double var0, double var2, aW var4, double var5, double var7) {
      return new QM(var0, var2, var4, var5, var7, 0.0);
   }

   public static QM J(double var0, double var2, double var4) {
      return new QM(var0, var2, null, 0.0, 0.0, var4);
   }

   public static QM H(double var0, double var2) {
      return new QM(var0, var2, null, 0.0, 0.0, 0.0);
   }
}
