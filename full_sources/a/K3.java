package a;

import native.Loader;

public enum K3 {
   T,
   F;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(K3.class);
      _fbd9d954031acc8a014b28c859f60b88();
   }

   private static native String a(byte[] var0);

   private static native void _fbd9d954031acc8a014b28c859f60b88();
}
