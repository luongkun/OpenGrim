package a;

import native.Loader;

public record fl(int Ex, CharSequence uT, String oz) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int Ex();

   public native CharSequence uT();

   public native String oz();

   static {
      Loader.initClass(fl.class);
   }
}
