package a;

import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandler;
import java.time.Duration;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutorService;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class CPj {
   public static ExecutorService j;
   public static HttpClient Q;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long e;
   private static long[] f;
   private static ConcurrentMap g;
   private static Map h;
   private static Object[] i;
   private static String[] k;

   public static native HttpRequest F(String var0, Duration var1);

   public static native <T> CompletableFuture<HttpResponse<T>> S(HttpRequest var0, BodyHandler<T> var1);

   public static native CompletableFuture<byte[]> G(String var0, Duration var1);

   public static native CompletableFuture<@Nullable D7> Z(String var0);

   public static native CompletableFuture<@Nullable yR> S(String var0);

   private static native byte[] g(Object[] var0) throws IOException;

   static {
      Loader.initClass(CPj.class);
      _aa679b5e938d07c96520eeaa0c69b8b6();
   }

   private static native Exception a(Exception var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native long b(int var0, long var1);

   private static native long a(int var0, long var1, long var3, int var5, long var6);

   private static native long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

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

   private static native void _aa679b5e938d07c96520eeaa0c69b8b6();
}
