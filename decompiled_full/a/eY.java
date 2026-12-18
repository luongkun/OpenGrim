package a;

import native.Loader;

record eY(String he, String hM) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native String he();

   public native String hM();

   static {
      Loader.initClass(eY.class);
   }
}
