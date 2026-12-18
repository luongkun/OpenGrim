package a;

import native.Loader;

public record lw(int HP, int H1, boolean DS, LM<P0> xF) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int HP();

   public native int H1();

   public native boolean DS();

   public native LM<P0> xF();

   static {
      Loader.initClass(lw.class);
   }
}
