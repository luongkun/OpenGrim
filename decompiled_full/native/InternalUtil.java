package native;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import jdk.internal.vm.annotation.Hidden;

public class InternalUtil {
   @Hidden
   public static Object invokeMethodHandle(MethodHandle var0, Object[] var1) {
      return (Object)MethodHandles.spreadInvoker(MethodType.genericMethodType(var1.length), 0).invoke((MethodHandle)var0, (Object[])var1);
   }

   public static MethodHandle spreadOf(CallSite var0) {
      return var0.dynamicInvoker().asType(var0.type().generic()).asSpreader(Object[].class, var0.type().parameterCount());
   }

   @Hidden
   public static Object invokeSpread(MethodHandle var0, Object[] var1) {
      return (Object)var0.invokeExact(var1);
   }
}
