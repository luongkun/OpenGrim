package a;

import native.Loader;

enum QB {
   p,
   K,
   c;

   private static QB[] E;

   private static native QB[] n(Object[] var0);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(QB.class);
      _7b7798c6398c4883e2a4a5b7f8ea124d();
   }

   private static native String a(byte[] var0);

   private static native void _7b7798c6398c4883e2a4a5b7f8ea124d();
}
