package a;

import native.Loader;

public enum Se {
   U,
   A;

   public native boolean C();

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(Se.class);
      _8cdb970be0bbdd0559c820a860bee5ef();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native void _8cdb970be0bbdd0559c820a860bee5ef();
}
