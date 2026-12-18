package a;

import native.Loader;
import org.jspecify.annotations.Nullable;

public record z2(int N8, CharSequence kc, CharSequence kt, CharSequence ku, @Nullable Bt wU, boolean L6) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int N8();

   public native CharSequence kc();

   public native CharSequence kt();

   public native CharSequence ku();

   public native @Nullable Bt wU();

   public native boolean L6();

   static {
      Loader.initClass(z2.class);
   }
}
