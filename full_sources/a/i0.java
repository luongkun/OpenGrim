package a;

import native.Loader;

record i0(String Sf, N9 To) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native String Sf();

   public native N9 To();

   static {
      Loader.initClass(i0.class);
   }
}
