package a;

import native.Loader;

public enum ZJ {
   f,
   U;

   private static ZJ[] o;

   private static native ZJ[] n();

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(ZJ.class);
      _8ee6345cc49099b7c7077af2a7c3af2a();
   }

   private static native String a(byte[] var0);

   private static native void _8ee6345cc49099b7c7077af2a7c3af2a();
}
