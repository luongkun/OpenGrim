package a;

import native.Loader;

public record NK(jw p2, ZJ W1) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native jw p2();

   public native ZJ W1();

   static {
      Loader.initClass(NK.class);
   }
}
