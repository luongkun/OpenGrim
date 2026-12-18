package a;

import native.Loader;

public record vw(int jU, int jl, ss Bk) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int jU();

   public native int jl();

   public native ss Bk();

   static {
      Loader.initClass(vw.class);
   }
}
