package a;

import native.Loader;

public enum du {
   V,
   F,
   z;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(du.class);
      _623b0ea2095903e1b4fda6451c5bc38d();
   }

   private static native String a(byte[] var0);

   private static native void _623b0ea2095903e1b4fda6451c5bc38d();
}
