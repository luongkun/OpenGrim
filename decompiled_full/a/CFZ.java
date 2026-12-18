package a;

import native.Loader;

record CFZ(int zB, M3 Wq) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int zB();

   public native M3 Wq();

   static {
      Loader.initClass(CFZ.class);
   }
}
