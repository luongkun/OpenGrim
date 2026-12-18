package a;

import native.Loader;

public enum nu {
   q,
   F,
   Q;

   private static nu[] k;

   private static native nu[] n(Object[] var0);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(nu.class);
      _75fed31ba96a70d84888639b040652ef();
   }

   private static native String a(byte[] var0);

   private static native void _75fed31ba96a70d84888639b040652ef();
}
