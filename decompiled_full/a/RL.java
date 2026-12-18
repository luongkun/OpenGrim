package a;

import native.Loader;

public enum RL {
   c,
   U,
   J;

   private static RL[] H;

   private static native RL[] k(Object[] var0);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(RL.class);
      _42978e924f9b25c1adc887eea72a592a();
   }

   private static native String a(byte[] var0);

   private static native void _42978e924f9b25c1adc887eea72a592a();
}
