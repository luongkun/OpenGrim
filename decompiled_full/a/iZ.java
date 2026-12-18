package a;

import native.Loader;

public enum iZ {
   A,
   a,
   V;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(iZ.class);
      _895212911582d2fdd833fec732364ace();
   }

   private static native String a(byte[] var0);

   private static native void _895212911582d2fdd833fec732364ace();
}
