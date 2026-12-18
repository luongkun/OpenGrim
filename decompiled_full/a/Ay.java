package a;

import native.Loader;

record Ay(String d6, mt XE, String dF) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native String d6();

   public native mt XE();

   public native String dF();

   static {
      Loader.initClass(Ay.class);
   }
}
