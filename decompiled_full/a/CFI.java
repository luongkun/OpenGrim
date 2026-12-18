package a;

import native.Loader;

public record CFI(int pG, CharSequence tu, boolean Zq) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int pG();

   public native CharSequence tu();

   public native boolean Zq();

   static {
      Loader.initClass(CFI.class);
   }
}
