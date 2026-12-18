package a;

import java.util.List;
import native.Loader;

record d5(long qE, List<jz> YI) {
   static native d5 q(long var0, Throwable var2);

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native long qE();

   public native List<jz> YI();

   static {
      Loader.initClass(d5.class);
   }
}
