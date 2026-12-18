package a;

import native.Loader;

public record sd(String By, String Bm, String B9, boolean CN) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native String By();

   public native String Bm();

   public native String B9();

   public native boolean CN();

   static {
      Loader.initClass(sd.class);
   }
}
