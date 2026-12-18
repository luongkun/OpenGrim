package a;

import java.util.Objects;
import native.Loader;

public record cD(wX yo, int WL) {
   public cD(wX yo, int WL) {
      Objects.requireNonNull(yo, null);
      this.yo = yo;
      this.WL = WL;
   }

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native wX yo();

   public native int WL();

   static {
      Loader.initClass(cD.class);
   }
}
