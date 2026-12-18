package a;

import native.Loader;

public enum bx {
   U,
   H,
   Z,
   Y,
   i,
   V;

   private static long a;
   private static long b;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(bx.class);
      _655e06737a80874fa74068392a803907();
   }

   private static native String a(byte[] var0);

   private static native void _655e06737a80874fa74068392a803907();
}
