package a;

import native.Loader;

public record Qq(long o9, boolean iZ) {
   public static native Qq M(long var0, boolean var2);

   public static native Qq x();

   public native boolean ib();

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native long o9();

   public native boolean iZ();

   static {
      Loader.initClass(Qq.class);
   }
}
