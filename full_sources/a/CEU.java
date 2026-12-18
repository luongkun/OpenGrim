package a;

import native.Loader;

public record CEU(long kO, boolean ex) {
   public static native CEU p(long var0, boolean var2);

   public static native CEU f();

   public native boolean ep();

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native long kO();

   public native boolean ex();

   static {
      Loader.initClass(CEU.class);
   }
}
