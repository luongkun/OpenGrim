package a;

import native.Loader;

enum Sk {
   f,
   A,
   X,
   Q,
   x;

   private static Sk[] I;

   private static native Sk[] i(Object[] var0);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(Sk.class);
      _3256ad29713820366fde6b983b41f7e8();
   }

   private static native String a(byte[] var0);

   private static native void _3256ad29713820366fde6b983b41f7e8();
}
