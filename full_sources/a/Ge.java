package a;

import com.mojang.authlib.GameProfile;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.world.flag.FeatureFlagSet;
import org.jspecify.annotations.NonNull;
import sun.misc.Unsafe;

public class Ge extends ClientPacketListener {
   private static Unsafe b;
   private static long a;
   private static String[] c;
   private static ConcurrentMap d;
   private static Map e;
   private static Object[] f;
   private static String[] g;

   private Ge() {
      super(null, null, null);
   }

   public static native Ge D();

   @Override
   public native void send(@NonNull Packet<?> var1);

   @Override
   public native boolean hasClientLoaded();

   @Override
   public native GameProfile getLocalGameProfile();

   @Override
   public native FeatureFlagSet enabledFeatures();

   static {
      Loader.initClass(Ge.class);
      _6ae6d94b7fa80ac30d626704163e5ee2();
   }

   private static native RuntimeException a(RuntimeException var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _6ae6d94b7fa80ac30d626704163e5ee2();
}
