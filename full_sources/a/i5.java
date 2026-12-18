package a;

import native.Loader;

public enum i5 {
   Y,
   l,
   q;

   private static i5[] c;

   private static native i5[] G(Object[] var0);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(i5.class);
      _f085323ba86e2357a99085010079c79c();
   }

   private static native String a(byte[] var0);

   private static native void _f085323ba86e2357a99085010079c79c();
}
