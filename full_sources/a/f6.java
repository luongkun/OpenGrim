package a;

import native.Loader;

public record f6(int i4, CharSequence Na, CharSequence NV, CharSequence NO, LM<Ll> iY) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int i4();

   public native CharSequence Na();

   public native CharSequence NV();

   public native CharSequence NO();

   public native LM<Ll> iY();

   static {
      Loader.initClass(f6.class);
   }
}
