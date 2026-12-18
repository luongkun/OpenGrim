package a;

import native.Loader;

public record pC(nI aY, mZ Mj, long xY) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native nI aY();

   public native mZ Mj();

   public native long xY();

   static {
      Loader.initClass(pC.class);
   }
}
