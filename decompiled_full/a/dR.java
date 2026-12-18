package a;

import native.Loader;

public record dR(String Wa) implements Oo {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native String Wa();

   static {
      Loader.initClass(dR.class);
   }
}
