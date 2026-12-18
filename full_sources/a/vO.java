package a;

import native.Loader;

public record vO() implements Sl {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   static {
      Loader.initClass(vO.class);
   }
}
