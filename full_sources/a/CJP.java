package a;

public record CJP(float Ti) implements Qj {
   public CJP(float Ti) {
      if (!Float.isFinite(Ti)) {
         throw new IllegalArgumentException((String)null);
      }

      this.Ti = Ti;
   }
}
