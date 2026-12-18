package a;

import native.Loader;

enum CF1 {
   R,
   W,
   N,
   l,
   i,
   n;

   private static CF1[] y;
   private static long a;
   private static long b;

   private static native CF1[] X(Object[] var0);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(CF1.class);
      _e73c1af451f90fe4ad219936edb88267();
   }

   private static native String a(byte[] var0);

   private static native void _e73c1af451f90fe4ad219936edb88267();
}
