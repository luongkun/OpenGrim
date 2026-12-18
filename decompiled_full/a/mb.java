package a;

import native.Loader;

public record mb(int DZ, int DF, int D2, int Dx, int Dw, int Db) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int DZ();

   public native int DF();

   public native int D2();

   public native int Dx();

   public native int Dw();

   public native int Db();

   static {
      Loader.initClass(mb.class);
   }
}
