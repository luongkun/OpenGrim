package a;

import native.Loader;

public enum dt {
   i,
   F,
   s;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(dt.class);
      _8f48bc08269ad6fe475986c98095b8ac();
   }

   private static native String a(byte[] var0);

   private static native void _8f48bc08269ad6fe475986c98095b8ac();
}
