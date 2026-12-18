package a;

import native.Loader;

public enum CEb {
   x,
   W,
   y,
   a,
   C,
   I;

   private static long b;
   private static long c;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(CEb.class);
      _dfbe09fa4a576646bfaf8326b5c1ea30();
   }

   private static native String a(byte[] var0);

   private static native void _dfbe09fa4a576646bfaf8326b5c1ea30();
}
