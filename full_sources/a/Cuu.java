package a;

import native.Loader;
import org.jspecify.annotations.Nullable;

public record Cuu(int m9, String U7, boolean ZS, boolean ZR, @Nullable Bt WW, String U2, boolean ZL, @Nullable Bt W_, String UI) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int m9();

   public native String U7();

   public native boolean ZS();

   public native boolean ZR();

   public native @Nullable Bt WW();

   public native String U2();

   public native boolean ZL();

   public native @Nullable Bt W_();

   public native String UI();

   static {
      Loader.initClass(Cuu.class);
   }
}
