package a;

import native.Loader;

public enum HU {
   T,
   E;

   private static HU[] z;

   private static native HU[] z(Object[] var0);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(HU.class);
      _52548c6eb511c2306e8cb3ad39fab828();
   }

   private static native String a(byte[] var0);

   private static native void _52548c6eb511c2306e8cb3ad39fab828();
}
