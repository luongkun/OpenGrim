package a;

import java.util.Objects;

public record lO(float YB, float YV, float Yu, float Ym, G4 uI) {
   public lO(float YB, float YV, float Yu, float Ym, G4 uI) {
      if (Yu >= 0.0F && Yu < Float.POSITIVE_INFINITY && Ym >= 0.0F && Ym < Float.POSITIVE_INFINITY) {
         Objects.requireNonNull(uI, null);
         this.YB = YB;
         this.YV = YV;
         this.Yu = Yu;
         this.Ym = Ym;
         this.uI = uI;
      } else {
         throw new IllegalArgumentException((String)null);
      }
   }
}
