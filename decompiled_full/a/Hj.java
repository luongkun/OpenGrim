package a;

import native.Loader;

public record Hj(JZ sI, kj O6, int rj, long lV) {
   public native boolean P();

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native JZ sI();

   public native kj O6();

   public native int rj();

   public native long lV();

   static {
      Loader.initClass(Hj.class);
   }
}
