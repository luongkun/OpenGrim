package a;

import native.Loader;

public record CPa(boolean iB, String fl, CEm bj, long Hw) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native boolean iB();

   public native String fl();

   public native CEm bj();

   public native long Hw();

   static {
      Loader.initClass(CPa.class);
   }
}
