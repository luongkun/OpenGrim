package a;

import native.Loader;

public record dU(int IO, String mX) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int IO();

   public native String mX();

   static {
      Loader.initClass(dU.class);
   }
}
