package a;

import native.Loader;
import org.jspecify.annotations.Nullable;

public enum Kd {
   W,
   u,
   v,
   r;

   public static @Nullable Kd Q(CNZ var0) {
      return Mv.T.get(var0);
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Loader.initClass(Kd.class);
      _06b2727a2db7f617e9b329f3aaa9d80f();
   }

   private static native String a(byte[] var0);

   private static native void _06b2727a2db7f617e9b329f3aaa9d80f();
}
