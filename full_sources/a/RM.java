package a;

import native.Loader;

public enum RM {
   u,
   B,
   Y;

   private static RM[] M;

   private static native RM[] n(Object[] var0);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(RM.class);
      _fb429b1bff62a89d1d537158d0ef1956();
   }

   private static native String a(byte[] var0);

   private static native void _fb429b1bff62a89d1d537158d0ef1956();
}
