package a;

import native.Loader;

record Dn(Hj Rj, boolean vr) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native Hj Rj();

   public native boolean vr();

   static {
      Loader.initClass(Dn.class);
   }
}
