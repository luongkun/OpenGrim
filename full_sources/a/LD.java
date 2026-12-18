package a;

import native.Loader;

public enum LD {
   U,
   z,
   c;

   public static LD k(int var0) {
      try {
         switch (var0) {
            case 0:
               return U;
            case 2:
               return c;
         }
      } catch (Pl var1) {
         throw a(var1);
      }

      return z;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(LD.class);
      _aaf8445664ffd0403b47b55e330b5b29();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native void _aaf8445664ffd0403b47b55e330b5b29();
}
