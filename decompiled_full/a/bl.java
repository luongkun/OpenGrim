package a;

import native.Loader;

public record bl(OJ P9, int Rb) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native OJ P9();

   public native int Rb();

   static {
      Loader.initClass(bl.class);
   }
}
