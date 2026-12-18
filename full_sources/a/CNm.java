package a;

import native.Loader;

public record CNm(D7 E2, String LF) implements Sl {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native D7 E2();

   public native String LF();

   static {
      Loader.initClass(CNm.class);
   }
}
