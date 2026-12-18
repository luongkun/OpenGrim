package a;

import native.Loader;

public record C0O(String MQ, String Mc) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native String MQ();

   public native String Mc();

   static {
      Loader.initClass(C0O.class);
   }
}
