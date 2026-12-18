package a;

import native.Loader;

public enum Ta {
   t,
   O,
   T;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(Ta.class);
      _f82f8e35aa20a88b97f53ba1db79fbb1();
   }

   private static native String a(byte[] var0);

   private static native void _f82f8e35aa20a88b97f53ba1db79fbb1();
}
