package a;

import native.Loader;

public enum tM {
   L,
   D,
   m,
   p,
   w,
   F;

   private static tM[] S;
   private static long a;
   private static long b;

   private static native tM[] e(Object[] var0);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(tM.class);
      _c7ed62dfbb94d19edd288b289f3e47a1();
   }

   private static native String a(byte[] var0);

   private static native void _c7ed62dfbb94d19edd288b289f3e47a1();
}
