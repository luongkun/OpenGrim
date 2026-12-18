package a;

import native.Loader;

record QQ(ff EM, TU Fa) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native ff EM();

   public native TU Fa();

   static {
      Loader.initClass(QQ.class);
   }
}
