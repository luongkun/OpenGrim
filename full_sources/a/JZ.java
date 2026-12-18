package a;

import native.Loader;

public enum JZ {
   L,
   m,
   f,
   W,
   o;

   private static JZ[] x;

   private static native JZ[] k(Object[] var0);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(JZ.class);
      _192a9fc2827fee207e84d5ce73c3751d();
   }

   private static native String a(byte[] var0);

   private static native void _192a9fc2827fee207e84d5ce73c3751d();
}
