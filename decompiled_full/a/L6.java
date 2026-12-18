package a;

import native.Loader;
import org.jspecify.annotations.Nullable;

public record L6<T>(boolean aZ, @Nullable T TV, int Uq, int U0) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native boolean aZ();

   public native @Nullable T TV();

   public native int Uq();

   public native int U0();

   static {
      Loader.initClass(L6.class);
   }
}
