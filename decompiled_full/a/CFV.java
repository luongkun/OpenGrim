package a;

import native.Loader;

public record CFV(int LN) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int LN();

   static {
      Loader.initClass(CFV.class);
   }
}
