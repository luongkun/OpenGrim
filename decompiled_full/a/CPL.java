package a;

import native.Loader;

public enum CPL {
   a,
   O,
   o;

   private static CPL[] L;

   private static native CPL[] W(Object[] var0);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(CPL.class);
      _aac94b080bc1017e44d1f81acc094ab9();
   }

   private static native String a(byte[] var0);

   private static native void _aac94b080bc1017e44d1f81acc094ab9();
}
