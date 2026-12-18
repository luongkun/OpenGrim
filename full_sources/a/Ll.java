package a;

import native.Loader;

public record Ll(int bC, CharSequence Ow, boolean Ey) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int bC();

   public native CharSequence Ow();

   public native boolean Ey();

   static {
      Loader.initClass(Ll.class);
   }
}
