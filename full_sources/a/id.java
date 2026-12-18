package a;

import native.Loader;

record id(RC HW, int N2) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native RC HW();

   public native int N2();

   static {
      Loader.initClass(id.class);
   }
}
