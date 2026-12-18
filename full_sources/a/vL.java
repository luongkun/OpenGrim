package a;

import native.Loader;

public enum vL {
   N,
   n;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(vL.class);
      _d160ad1aa545d7ac40b2db6a9fb03179();
   }

   private static native String a(byte[] var0);

   private static native void _d160ad1aa545d7ac40b2db6a9fb03179();
}
