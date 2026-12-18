package a;

import native.Loader;

public record CPw(float W7, float Wf, float W4, float WG) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native float W7();

   public native float Wf();

   public native float W4();

   public native float WG();

   static {
      Loader.initClass(CPw.class);
   }
}
