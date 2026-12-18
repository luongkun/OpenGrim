package a;

import native.Loader;

public record M4(long Mr, int aQ, int aA, boolean Ly, int aR) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native long Mr();

   public native int aQ();

   public native int aA();

   public native boolean Ly();

   public native int aR();

   static {
      Loader.initClass(M4.class);
   }
}
