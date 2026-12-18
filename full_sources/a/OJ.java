package a;

import native.Loader;

public enum OJ {
   b,
   N,
   C,
   Z;

   private static OJ[] M;

   private static native OJ[] c(Object[] var0);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(OJ.class);
      _51e69789ee2d35991eaf1489986fe5e9();
   }

   private static native String a(byte[] var0);

   private static native void _51e69789ee2d35991eaf1489986fe5e9();
}
