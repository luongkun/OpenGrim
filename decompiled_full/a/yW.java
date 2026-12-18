package a;

import java.util.function.IntFunction;
import java.util.function.IntPredicate;
import native.Loader;

public record yW(C0c DV, IntPredicate nu, IntFunction<CPu> BT) {
   public static native yW x(C0c var0, int var1, IntPredicate var2);

   public static native yW Y(C0c var0, IntPredicate var1);

   public static native yW P(C0c var0, int var1, IntPredicate var2);

   public static native yW c(C0c var0, int var1, IntPredicate var2);

   public native boolean S(int var1);

   public native CPu I();

   public native CPu c(int var1);

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native C0c DV();

   public native IntPredicate nu();

   public native IntFunction<CPu> BT();

   static {
      Loader.initClass(yW.class);
   }
}
