package a;

import java.util.Objects;
import java.util.UUID;
import native.Loader;

public record ad(UUID GG, v PJ, long tM) {
   public ad(UUID GG, v PJ, long tM) {
      Objects.requireNonNull(GG, null);
      Objects.requireNonNull(PJ, null);
      this.GG = GG;
      this.PJ = PJ;
      this.tM = tM;
   }

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native UUID GG();

   public native v PJ();

   public native long tM();

   static {
      Loader.initClass(ad.class);
   }
}
