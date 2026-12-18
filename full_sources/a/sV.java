package a;

import native.Loader;

public enum sV {
   a,
   B,
   j;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(sV.class);
      _10fc8fce1d6816794acc270e5572c17d();
   }

   private static native String a(byte[] var0);

   private static native void _10fc8fce1d6816794acc270e5572c17d();
}
