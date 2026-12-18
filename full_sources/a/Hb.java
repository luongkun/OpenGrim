package a;

import native.Loader;

record Hb(le nM, int VD) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native le nM();

   public native int VD();

   static {
      Loader.initClass(Hb.class);
   }
}
