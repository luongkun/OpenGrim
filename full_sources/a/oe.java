package a;

import native.Loader;

enum oe {
   p,
   b,
   O,
   t,
   u,
   I;

   private static oe[] m;
   private static long a;
   private static long c;

   private static native oe[] d(Object[] var0);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(oe.class);
      _1d8d95ea86458ebf6f2cb7a64be67084();
   }

   private static native String a(byte[] var0);

   private static native void _1d8d95ea86458ebf6f2cb7a64be67084();
}
