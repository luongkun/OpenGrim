package a;

import native.Loader;
import org.jspecify.annotations.Nullable;

record Em(@Nullable MK yZ, int XB) {
   static Em j;

   native boolean S(@Nullable MK var1, int var2);

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native @Nullable MK yZ();

   public native int XB();

   static {
      Loader.initClass(Em.class);
      _530d3dcc8dabdce040f898f3c3a61df0();
   }

   private static native void _530d3dcc8dabdce040f898f3c3a61df0();
}
