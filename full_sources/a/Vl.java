package a;

import java.util.Objects;
import native.Loader;

public record Vl(wX GT, i9 HR, i9 HX) {
   public Vl(wX GT, i9 HR, i9 HX) {
      Objects.requireNonNull(GT, null);
      Objects.requireNonNull(HR, null);
      Objects.requireNonNull(HX, null);
      this.GT = GT;
      this.HR = HR;
      this.HX = HX;
   }

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native wX GT();

   public native i9 HR();

   public native i9 HX();

   static {
      Loader.initClass(Vl.class);
   }
}
