package a;

import native.Loader;

public record vj(int mm, CharSequence hG, String LW, boolean gX) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int mm();

   public native CharSequence hG();

   public native String LW();

   public native boolean gX();

   static {
      Loader.initClass(vj.class);
   }
}
