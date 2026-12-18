package a;

import native.Loader;

public record lY(aS aK, CharSequence Aw, LM<BQ> Cv, boolean Uc) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native aS aK();

   public native CharSequence Aw();

   public native LM<BQ> Cv();

   public native boolean Uc();

   static {
      Loader.initClass(lY.class);
   }
}
