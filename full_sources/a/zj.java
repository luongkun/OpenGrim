package a;

import native.Loader;
import org.jspecify.annotations.Nullable;

public record zj(mz E4, @Nullable lz cM) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native mz E4();

   public native @Nullable lz cM();

   static {
      Loader.initClass(zj.class);
   }
}
