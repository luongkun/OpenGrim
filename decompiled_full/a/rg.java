package a;

import native.Loader;

public record rg(LM<Nk> DQ) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native LM<Nk> DQ();

   static {
      Loader.initClass(rg.class);
   }
}
