package a;

import java.lang.invoke.MethodHandle;
import native.Loader;

public class am {
   private static MethodHandle l;
   private static MethodHandle b;

   static native MethodHandle U(Object[] var0);

   static native MethodHandle q(Object[] var0);

   static {
      Loader.initClass(am.class);
      _37cb4529d322ead52e95ac367816a03b();
   }

   private static native String a(byte[] var0);

   private static native void _37cb4529d322ead52e95ac367816a03b();
}
