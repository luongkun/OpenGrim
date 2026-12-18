package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.time.LocalDate;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class xM {
   private static Pattern z;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long[] e;
   private static ConcurrentMap f;
   private static Map g;
   private static Object[] h;
   private static String[] i;

   public static native List<String> d(Pg var0);

   public static native List<String> B(Pg var0);

   public static @Nullable LocalDate n(List<String> var0) {
      long var1 = a ^ 72995586940582L;
      long var3 = var1 ^ 40548291360927L;
      AY[] var10000 = c<"ç">(8409208829265805635L, var1);
      Iterator var6 = var0.iterator();
      AY[] var5 = var10000;

      while (var6.hasNext()) {
         String var7 = (String)var6.next();
         Matcher var11 = z.matcher(var7);

         label45:
         while (true) {
            Matcher var8 = var11;

            while (var8.find()) {
               var11 = var8;
               if (var5 != null) {
                  continue label45;
               }

               LocalDate var9 = j(new Object[]{var3, var8.group()});

               try {
                  if (var5 != null) {
                     return var9;
                  }

                  if (var9 != null) {
                     return var9;
                  }
               } catch (NumberFormatException var10) {
                  throw c<"ç">(var10, 8408863957006097930L, var1);
               }

               if (var5 != null) {
                  break;
               }
            }

            if (var5 == null) {
               return null;
            }

            return null;
         }
      }

      return null;
   }

   private static native LocalDate j(Object[] var0);

   private static native int S(Object[] var0);

   private static native LocalDate h(Object[] var0);

   static {
      Loader.initClass(xM.class);
      _beb039a2af356d781b8cbbc2a5c27c80();
   }

   private static native RuntimeException a(RuntimeException var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int b(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native int a(long var0, long var2);

   private static native void a();

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

   private static native Field c(long var0, long var2);

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _beb039a2af356d781b8cbbc2a5c27c80();
}
