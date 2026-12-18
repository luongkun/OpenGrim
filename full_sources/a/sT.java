package a;

import native.Loader;

public record sT(int sO, CharSequence Y4, String AZ) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int sO();

   public native CharSequence Y4();

   public native String AZ();

   static {
      Loader.initClass(sT.class);
   }
}
