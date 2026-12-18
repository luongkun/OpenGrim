package a;

import native.Loader;

public record CED(int Me, String n4, String nc) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int Me();

   public native String n4();

   public native String nc();

   static {
      Loader.initClass(CED.class);
   }
}
