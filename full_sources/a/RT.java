package a;

import native.Loader;

public enum RT {
   o,
   j,
   V;

   public boolean O() {
      try {
         if (this != o) {
            return true;
         }
      } catch (Pl var1) {
         throw a(var1);
      }

      return false;
   }

   public native boolean M();

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(RT.class);
      _399cb71d201eff1b356e1d5b2cf6530b();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native void _399cb71d201eff1b356e1d5b2cf6530b();
}
