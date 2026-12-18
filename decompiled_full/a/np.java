package a;

import java.util.Objects;

public record np(MH Jp, float P6, float Pe) implements te {
   public np(MH Jp, float P6, float Pe) {
      Objects.requireNonNull(Jp, null);
      if (!Float.isNaN(P6) && !Float.isNaN(Pe) && !(Pe < P6)) {
         this.Jp = Jp;
         this.P6 = P6;
         this.Pe = Pe;
      } else {
         throw new IllegalArgumentException((String)null);
      }
   }

   public float R(float var1) {
      return Math.clamp(var1, this.P6, this.Pe);
   }
}
