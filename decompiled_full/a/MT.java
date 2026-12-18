package a;

import native.Loader;

public record MT(int Wk, int WS, CharSequence JK, CharSequence JX, boolean ri, boolean rQ, boolean rF, boolean r_, int Wd) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int Wk();

   public native int WS();

   public native CharSequence JK();

   public native CharSequence JX();

   public native boolean ri();

   public native boolean rQ();

   public native boolean rF();

   public native boolean r_();

   public native int Wd();

   static {
      Loader.initClass(MT.class);
   }
}
