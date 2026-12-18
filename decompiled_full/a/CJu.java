package a;

import native.Loader;

record CJu(mz f5, long zs) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native mz f5();

   public native long zs();

   static {
      Loader.initClass(CJu.class);
   }
}
