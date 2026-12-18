package a;

public record NT(float CM, float CJ) implements Qj {
   public NT(float CM, float CJ) {
      if (CM >= 0.0F && CM < CJ && CJ <= 1.0F) {
         this.CM = CM;
         this.CJ = CJ;
      } else {
         throw new IllegalArgumentException((String)null);
      }
   }
}
