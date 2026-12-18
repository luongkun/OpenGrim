package a;

import native.Loader;

public enum wV {
   M,
   V,
   S;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(wV.class);
      _1fba9199aa32c81a477ff42960ddae34();
   }

   private static native String a(byte[] var0);

   private static native void _1fba9199aa32c81a477ff42960ddae34();
}
