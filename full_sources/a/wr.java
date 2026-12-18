package a;

import native.Loader;

public record wr(LX iJ, CharSequence uv) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native LX iJ();

   public native CharSequence uv();

   static {
      Loader.initClass(wr.class);
   }
}
