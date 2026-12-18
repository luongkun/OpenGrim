import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLongArray;

public final class OfflineModuleState {
   private static volatile JsonObject textTokens;
   private static volatile JsonObject hudTextTokens;
   private static volatile boolean eventsReady;
   private static volatile AtomicLongArray featureFlags;

   public static void traceHudTarget(Object var0) throws Exception {
      if (var0 == null) {
         System.out.println("[Recovery HUD target] none");
      } else {
         Class var1 = Class.forName("a.Zt");
         int[] var2 = (int[])var1.getMethod("I").invoke(var0);
         System.out
            .println(
               "[Recovery HUD target] "
                  + var0.getClass().getName()
                  + " id="
                  + var1.getMethod("J").invoke(var0)
                  + " title="
                  + new String(var2, 0, var2.length)
                  + " settings="
                  + ((List)var1.getMethod("c").invoke(var0)).size()
            );
      }
   }

   public static int[] hudText(int var0) throws Exception {
      JsonObject var1 = hudTextTokens;
      if (var1 == null) {
         hudTextTokens = var1 = JsonParser.parseString(
               Files.readString(Path.of(System.getProperty("recovery.assets", "recovery-assets"), "hud-text-tokens.json"))
            )
            .getAsJsonObject();
      }

      JsonElement var2 = var1.get(Integer.toString(var0));
      if (var2 == null) {
         return new int[0];
      }

      JsonArray var3 = var2.getAsJsonArray();
      int[] var4 = new int[var3.size()];

      for (int var5 = 0; var5 < var4.length; var5++) {
         var4[var5] = var3.get(var5).getAsInt();
      }

      return var4;
   }

   public static int[] text(int var0, boolean var1) throws Exception {
      JsonObject var2 = textTokens;
      if (var2 == null) {
         textTokens = var2 = JsonParser.parseString(
               Files.readString(Path.of(System.getProperty("recovery.assets", "recovery-assets"), "module-text-tokens.json"))
            )
            .getAsJsonObject();
      }

      JsonElement var3 = var2.getAsJsonObject(var1 ? "U" : "b").get(Integer.toString(var0));
      if (var3 == null) {
         return new int[0];
      }

      JsonArray var4 = var3.getAsJsonArray();
      int[] var5 = new int[var4.size()];

      for (int var6 = 0; var6 < var5.length; var6++) {
         var5[var6] = var4.get(var6).getAsInt();
      }

      return var5;
   }

   public static boolean eventsReady() {
      return eventsReady;
   }

   private static AtomicLongArray flags() throws Exception {
      if (featureFlags != null) {
         return featureFlags;
      }

      Field var0 = Class.forName("a.fR").getDeclaredField("T");
      var0.setAccessible(true);
      Object var1 = var0.get(null);
      Field var2 = var1.getClass().getDeclaredField("R");
      var2.setAccessible(true);
      Field var3 = var1.getClass().getDeclaredField("I");
      var3.setAccessible(true);
      var3.setBoolean(var1, false);
      return featureFlags = (AtomicLongArray)var2.get(var1);
   }

   public static boolean isEnabled(int var0) throws Exception {
      AtomicLongArray var1 = flags();
      return var0 >= 0 && var0 < var1.length() * 64 && (var1.get(var0 >>> 6) & 1L << (var0 & 63)) != 0L;
   }

   public static boolean enable(int var0) throws Exception {
      AtomicLongArray var1 = flags();
      if (var0 >= 0 && var0 < var1.length() * 64) {
         var1.getAndUpdate(var0 >>> 6, var1x -> var1x | 1L << (var0 & 63));
         return true;
      } else {
         return false;
      }
   }

   public static void disable(int var0) throws Exception {
      AtomicLongArray var1 = flags();
      if (var0 >= 0 && var0 < var1.length() * 64) {
         var1.getAndUpdate(var0 >>> 6, var1x -> var1x & ~(1L << (var0 & 63)));
      }
   }

   public static boolean activationCommand(Object var0, int var1, int[] var2) throws Exception {
      if (var1 == 1 && var2 != null && var2.length == 1 && Class.forName("a.xC").isInstance(var0)) {
         Field var3 = Class.forName("a.xC").getDeclaredField("K");
         var3.setAccessible(true);
         return var2[0] > 0 && var2[0] == var3.getInt(var0);
      } else {
         return false;
      }
   }

   public static void initializeHud(Object var0) throws Throwable {
      Field var1 = var0.getClass().getDeclaredField("J");
      var1.setAccessible(true);
      Object var2 = var1.get(var0);
      Field var3 = var2.getClass().getDeclaredField("Y");
      Field var4 = var2.getClass().getDeclaredField("T");
      Field var5 = var2.getClass().getDeclaredField("w");
      var3.setAccessible(true);
      var4.setAccessible(true);
      var5.setAccessible(true);
      System.out
         .println("[Recovery HUD] initialized=" + var3.getBoolean(var2) + " editor=" + (var5.get(var2) != null) + " widgets=" + ((List)var4.get(var2)).size());
      if (!var3.getBoolean(var2)) {
         var2.getClass().getMethod("a").invoke(var2);
      }

      Class var6 = Class.forName("a.UI");
      Method var7 = var6.getMethod("p");
      Method var8 = var6.getMethod("O");
      JsonArray var9 = JsonParser.parseString(Files.readString(Path.of(System.getProperty("recovery.assets", "recovery-assets"), "hud-widgets.json")))
         .getAsJsonArray();
      HashMap var10 = new HashMap();

      for (JsonElement var11 : var9) {
         JsonObject var13 = var11.getAsJsonObject();
         var10.put(var13.get("klass").getAsString().replace('/', '.'), var13.get("enabled").getAsBoolean());
      }

      for (Object var14 : (List)var4.get(var2)) {
         Boolean var16 = (Boolean)var10.get(var14.getClass().getName());
         if (var16 != null) {
            var6.getMethod("N", boolean.class).invoke(var14, var16);
         }

         System.out.println("[Recovery HUD widget] " + var14.getClass().getName() + " component=" + var8.invoke(var14) + " enabled=" + var7.invoke(var14));
      }

      System.out.println("[Recovery HUD] Original HUD initialization returned; editor=" + (var5.get(var2) != null));
   }

   public static void connectEvents(Object var0) throws Throwable {
      Class var1 = Class.forName("a.QO");
      Class var2 = Class.forName("a.Yh");
      Field var3 = var1.getDeclaredField("v");
      var3.setAccessible(true);
      Map var4 = (Map)var3.get(null);
      Object[] var5 = (Object[])var4.get(var2);
      boolean var6 = false;
      if (var5 != null) {
         Object[] var10 = var5;
         int var9 = var5.length;

         for (int var8 = 0; var8 < var9; var8++) {
            Object var7 = var10[var8];
            if (var7.getClass().getMethod("GD").invoke(var7) == var0) {
               var6 = true;
            }
         }
      }

      if (!var6) {
         var1.getMethod("f", Object.class).invoke(null, var0);
         System.out.println("[Recovery] Connected original module manager to keyboard events");
      }

      boolean var20 = false;

      for (Object var21 : var4.values()) {
         Object[] var13;
         int var12 = (var13 = (Object[])var21).length;

         for (int var11 = 0; var11 < var12; var11++) {
            Object var27 = var13[var11];
            if (var27.getClass().getMethod("GD").invoke(var27).getClass().getName().equals("a.cB")) {
               var20 = true;
            }
         }
      }

      if (!var20) {
         Class.forName("a.cB").getMethod("J").invoke(null);
         System.out.println("[Recovery] Connected original rendering dispatcher");
      }

      var5 = (Object[])var4.get(var2);
      if (var5 != null) {
         Object[] var30 = var5;
         int var28 = var5.length;

         for (int var25 = 0; var25 < var28; var25++) {
            Object var22 = var30[var25];
            System.out
               .println(
                  "[Recovery key handler] "
                     + var22.getClass().getMethod("GD").invoke(var22).getClass().getName()
                     + "."
                     + ((Method)var22.getClass().getMethod("ze").invoke(var22)).getName()
               );
         }
      }

      Field var23 = var0.getClass().getDeclaredField("F");
      var23.setAccessible(true);
      int var26 = 0;
      Field var29 = Class.forName("a.xC").getDeclaredField("P");
      Field var31 = Class.forName("a.xC").getDeclaredField("K");
      var29.setAccessible(true);
      var31.setAccessible(true);
      HashSet var32 = new HashSet();

      for (Object var33 : ((Map)var23.get(var0)).values()) {
         if (var31.getInt(var33) <= 0 || var31.getInt(var33) != var29.getInt(var33) || !var32.add(var31.getInt(var33))) {
            throw new IllegalStateException("Invalid offline feature handle: " + var33.getClass().getName());
         }
      }

      Method var34 = Class.forName("a.xC").getMethod("L");
      JsonArray var35 = JsonParser.parseString(Files.readString(Path.of(System.getProperty("recovery.assets", "recovery-assets"), "enabled-modules.json")))
         .getAsJsonArray();
      Method var15 = Class.forName("a.xC").getMethod("m", boolean.class);

      for (JsonElement var16 : var35) {
         Object var18 = ((Map)var23.get(var0)).get(Class.forName(var16.getAsString()));
         if (var18 != null && !(Boolean)var34.invoke(var18)) {
            System.out.println("[Recovery] Restoring original enabled state: " + var18.getClass().getName());
            var15.invoke(var18, true);
         }
      }

      for (Object var36 : ((Map)var23.get(var0)).values()) {
         if ((Boolean)var34.invoke(var36)) {
            var26++;
            System.out.println("[Recovery enabled module] " + var36.getClass().getName());
         }
      }

      System.out.println("[Recovery] Enabled original modules: " + var26);
      eventsReady = true;
   }

   public static void initialize(Object var0) throws Throwable {
      ClassLoader var1 = OfflineModuleState.class.getClassLoader();
      Class var2 = Class.forName("a.xC", true, var1);
      Method var3 = var0.getClass().getMethod("N", var2);
      JsonArray var4 = JsonParser.parseString(Files.readString(Path.of(System.getProperty("recovery.assets", "recovery-assets"), "modules.json")))
         .getAsJsonArray();
      int var5 = 0;

      for (JsonElement var6 : var4) {
         String var8 = var6.getAsString();

         try {
            Class var9 = Class.forName(var8, true, var1);
            Constructor var10 = var9.getDeclaredConstructor();
            var10.setAccessible(true);
            Object var11 = var10.newInstance();
            var3.invoke(var0, var11);
            var5++;
         } catch (InvocationTargetException var12) {
            System.err.println("[Recovery] Original module initialization failed: " + var8);
            var12.getCause().printStackTrace();
            throw var12.getCause();
         }
      }

      System.out.println("[Recovery] Registered " + var5 + " original modules");
   }
}
