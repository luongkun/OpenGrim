package a;

import native.Loader;

enum w9 {
   V,
   A;

   private static w9[] t;

   private static native w9[] o(Object[] var0);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(w9.class);
      _0417e06a0e65748138cd2ab97967759d();
   }

   private static native String a(byte[] var0);

   private static native void _0417e06a0e65748138cd2ab97967759d();
}
