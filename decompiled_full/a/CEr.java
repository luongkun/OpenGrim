package a;

import native.Loader;

public record CEr(Y ox, fr im) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native Y ox();

   public native fr im();

   static {
      Loader.initClass(CEr.class);
   }
}
