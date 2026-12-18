package a;

import native.Loader;
import org.jspecify.annotations.Nullable;

record pA(@Nullable xC rw, @Nullable AY fr, @Nullable HS HQ, int nn, CharSequence oZ, CharSequence oL, CharSequence oO) {
   native boolean R();

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native @Nullable xC rw();

   public native @Nullable AY fr();

   public native @Nullable HS HQ();

   public native int nn();

   public native CharSequence oZ();

   public native CharSequence oL();

   public native CharSequence oO();

   static {
      Loader.initClass(pA.class);
   }
}
