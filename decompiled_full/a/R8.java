package a;

import native.Loader;

public record R8<T>(T NF) implements Oo {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native T NF();

   static {
      Loader.initClass(R8.class);
   }
}
