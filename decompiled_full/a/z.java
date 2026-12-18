package a;

import native.Loader;

public record z(long AM, int mW, String lS, String lf) {
   public static z l;

   public native String lS();

   public native String lf();

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native long AM();

   public native int mW();

   static {
      Loader.initClass(z.class);
      _b716d1e40fd488ae5076270890aec564();
   }

   private static native void _b716d1e40fd488ae5076270890aec564();
}
