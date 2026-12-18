package a;

import native.Loader;

public enum dB {
   H,
   a,
   u,
   j,
   i,
   F;

   private static long b;
   private static long c;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(dB.class);
      _350f1c3f3add3a7e293023ab28e9bbd8();
   }

   private static native String a(byte[] var0);

   private static native void _350f1c3f3add3a7e293023ab28e9bbd8();
}
