package a;

import native.Loader;

public enum Y {
   s,
   C,
   B;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(Y.class);
      _3104df5ce2d89e1117fb68412748bcf8();
   }

   private static native String a(byte[] var0);

   private static native void _3104df5ce2d89e1117fb68412748bcf8();
}
