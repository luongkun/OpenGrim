package a;

import java.util.List;
import native.Loader;

record Ht(List<String> F, String Z, List<C0Q<?>> R, List<le> J, boolean S, CNi e) implements le {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   @Override
   public native List<String> F();

   @Override
   public native String Z();

   @Override
   public native List<C0Q<?>> R();

   @Override
   public native List<le> J();

   @Override
   public native boolean S();

   @Override
   public native CNi e();

   static {
      Loader.initClass(Ht.class);
   }
}
