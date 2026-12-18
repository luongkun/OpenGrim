package a;

import native.Loader;
import org.jspecify.annotations.Nullable;

public record sf(int[] R9, int[] R6, @Nullable C0E wG, boolean EG) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int[] R9();

   public native int[] R6();

   public native @Nullable C0E wG();

   public native boolean EG();

   static {
      Loader.initClass(sf.class);
   }
}
