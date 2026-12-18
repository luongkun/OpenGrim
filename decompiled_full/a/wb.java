package a;

import native.Loader;

public record wb(double Ih, double I5) {
   public native double o(wb var1);

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native double Ih();

   public native double I5();

   static {
      Loader.initClass(wb.class);
   }
}
