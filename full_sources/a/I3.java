package a;

import native.Loader;

public record I3(
   int kA, String V9, CharSequence vJ, String Vi, boolean h_, CharSequence va, CharSequence vd, LM<CFI> L9, boolean hg, float XV, float XS, float X1, float X0
) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int kA();

   public native String V9();

   public native CharSequence vJ();

   public native String Vi();

   public native boolean h_();

   public native CharSequence va();

   public native CharSequence vd();

   public native LM<CFI> L9();

   public native boolean hg();

   public native float XV();

   public native float XS();

   public native float X1();

   public native float X0();

   static {
      Loader.initClass(I3.class);
   }
}
