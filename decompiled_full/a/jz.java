package a;

import java.util.List;
import native.Loader;

record jz(Class<?> bM, List<StackTraceElement> TY) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native Class<?> bM();

   public native List<StackTraceElement> TY();

   static {
      Loader.initClass(jz.class);
   }
}
