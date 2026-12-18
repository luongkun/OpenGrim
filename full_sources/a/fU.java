package a;

import native.Loader;

enum fU {
   T,
   I,
   c;

   private static fU[] R;

   private static native fU[] H(Object[] var0);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(fU.class);
      _da50254475d4ca9ac5b9fa362cc9745a();
   }

   private static native String a(byte[] var0);

   private static native void _da50254475d4ca9ac5b9fa362cc9745a();
}
