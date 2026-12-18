package a;

import native.Loader;

enum cE {
   u,
   l,
   T,
   P,
   s;

   private static cE[] v;

   private static native cE[] n(Object[] var0);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(cE.class);
      _691f6a23acf98d4b23487b9432213d9d();
   }

   private static native String a(byte[] var0);

   private static native void _691f6a23acf98d4b23487b9432213d9d();
}
