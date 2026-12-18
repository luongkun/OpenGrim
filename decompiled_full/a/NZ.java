package a;

import native.Loader;
import org.jspecify.annotations.Nullable;

public record NZ(String Ku, int @Nullable [] nG, @Nullable String KS) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native String Ku();

   public native int @Nullable [] nG();

   public native @Nullable String KS();

   static {
      Loader.initClass(NZ.class);
   }
}
