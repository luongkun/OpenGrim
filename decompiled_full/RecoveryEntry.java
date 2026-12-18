import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStarted;
import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;
import net.minecraft.client.Minecraft;

public class RecoveryEntry implements PreLaunchEntrypoint, ClientModInitializer {
   private static int inputTraceCount;
   private static final Map<String, Integer> renderTraceCounts = new ConcurrentHashMap<>();
   private static final boolean recoveryDiagnosticsEnabled = Boolean.getBoolean("recovery.debugTrace");

   public static void traceDispatch(Object var0, Object var1) {
      if (recoveryDiagnosticsEnabled) {
         String var2 = "dispatch:"
            + var0.getClass().getName()
            + ":"
            + OfflineModuleState.eventsReady()
            + ":"
            + (var1 == null ? "entry" : System.identityHashCode(var1));
         if (renderTraceCounts.merge(var2, 1, Integer::sum) <= 1) {
            try {
               if (var1 == null) {
                  System.out
                     .println(
                        "[Recovery dispatch] "
                           + var0.getClass().getName()
                           + " ready="
                           + OfflineModuleState.eventsReady()
                           + " eventFlag="
                           + Class.forName("a.Jn").getMethod("s").invoke(null)
                     );
               } else if (var0.getClass().getName().equals("a.Y5") || var0.getClass().getName().equals("a.Yh")) {
                  System.out
                     .println(
                        "[Recovery handler dispatch] " + var0.getClass().getName() + " -> " + var1.getClass().getMethod("GD").invoke(var1).getClass().getName()
                     );
               }
            } catch (Throwable var4) {
               traceRenderFailure(var4);
            }
         }
      }
   }

   public static void traceRenderFailure(Throwable var0) {
      if (renderTraceCounts.size() < 128) {
         String var1 = var0.toString() + Arrays.toString(var0.getStackTrace());
         if (renderTraceCounts.merge(var1, 1, Integer::sum) <= 2) {
            System.err.println("[Recovery rendering failure]");
            var0.printStackTrace();
         }
      }
   }

   public static void traceRender(String var0) {
      if (recoveryDiagnosticsEnabled) {
         int var1 = renderTraceCounts.merge(var0, 1, Integer::sum);
         if (var1 <= 2) {
            System.out.println("[Recovery render trace] " + var0);
         }
      }
   }

   public static void traceScene(Object var0) {
      if (recoveryDiagnosticsEnabled) {
         try {
            Object var1 = var0.getClass().getMethod("Q").invoke(var0);
            int var2 = (Integer)var1.getClass().getMethod("g").invoke(var1);
            String var3 = "scene:" + System.identityHashCode(var0) + ":" + var2;
            if (renderTraceCounts.merge(var3, 1, Integer::sum) > 1) {
               return;
            }

            System.out.println("[Recovery GUI scene] " + System.identityHashCode(var0) + " nodes=" + var2);
            if (var2 > 30) {
               OfflineShaderState.inspectPrograms();
            }

            Field[] var7;
            int var6 = (var7 = var1.getClass().getDeclaredFields()).length;

            for (int var5 = 0; var5 < var6; var5++) {
               Field var4 = var7[var5];
               if (!Modifier.isStatic(var4.getModifiers()) && var4.getType().isPrimitive()) {
                  var4.setAccessible(true);
                  System.out.println("[Recovery GUI state] " + var4.getName() + "=" + var4.get(var1));
               }
            }

            var6 = (var7 = var1.getClass().getDeclaredFields()).length;

            for (int var19 = 0; var19 < var6; var19++) {
               Field var18 = var7[var19];
               if (var18.getType().isArray() && var18.getType().getComponentType().getName().equals("a.OB")) {
                  var18.setAccessible(true);
                  Object[] var8 = (Object[])var18.get(var1);

                  for (int var9 = 0; var9 < Math.min(var8.length, Math.min(var2, 12)); var9++) {
                     if (var8[var9] != null) {
                        Object var10 = var8[var9];
                        StringBuilder var11 = new StringBuilder("[Recovery GUI node] " + var9 + " " + var10.getClass().getName());

                        for (Class var12 = var10.getClass(); var12 != null && var12.getName().startsWith("a."); var12 = var12.getSuperclass()) {
                           Field[] var16;
                           int var15 = (var16 = var12.getDeclaredFields()).length;

                           for (int var14 = 0; var14 < var15; var14++) {
                              Field var13 = var16[var14];
                              if (!Modifier.isStatic(var13.getModifiers()) && var13.getType().isPrimitive()) {
                                 var13.setAccessible(true);
                                 var11.append(" " + var13.getName() + "=" + var13.get(var10));
                              }
                           }
                        }

                        System.out.println(var11);
                     }
                  }
               }
            }
         } catch (Throwable var17) {
            traceRenderFailure(var17);
         }
      }
   }

   public static void traceInput(Object var0, String var1, long var2) {
      if (recoveryDiagnosticsEnabled) {
         if (var1.startsWith("onMove")) {
            try {
               if ((Boolean)Class.forName("a.Cq").getMethod("W").invoke(null) || inputTraceCount++ > 30) {
                  return;
               }
            } catch (Throwable var17) {
               return;
            }
         }

         try {
            Class var4 = Class.forName("net.minecraft.client.Minecraft");
            Object var5 = var4.getMethod("getInstance").invoke(null);
            Object var6 = var4.getMethod("getWindow").invoke(var5);
            Object var7 = var4.getField("gui").get(var5);
            Object var8 = var7.getClass().getMethod("overlay").invoke(var7);
            Object var9 = var7.getClass().getMethod("screen").invoke(var7);
            StringBuilder var10 = new StringBuilder(
               "[Recovery input trace] "
                  + var1
                  + " callbackWindow="
                  + var2
                  + " actualWindow="
                  + var6.getClass().getMethod("handle").invoke(var6)
                  + " overlay="
                  + (var8 == null ? null : var8.getClass().getName())
            );
            var10.append(" screen=" + (var9 == null ? null : var9.getClass().getName()));
            if (var9 != null && var9.getClass().getName().equals("a.Q8")) {
               Field var11 = var9.getClass().getDeclaredField("v");
               var11.setAccessible(true);
               var10.append(" originalScreen=" + var11.get(var9).getClass().getName());
            }

            var10.append(" blocked=" + Class.forName("a.Cq").getMethod("W").invoke(null));
            Object var18 = Arrays.stream(Class.forName("a._P").getDeclaredMethods())
               .filter(var0x -> var0x.getName().equals("A") && var0x.getParameterCount() == 0 && var0x.getReturnType().getName().equals("a.wN"))
               .findFirst()
               .orElseThrow()
               .invoke(null);
            var10.append(" capture=" + (var18 == null ? null : var18.getClass().getMethod("d").invoke(var18)));
            Field[] var15;
            int var14 = (var15 = var0.getClass().getDeclaredFields()).length;

            for (int var13 = 0; var13 < var14; var13++) {
               Field var12 = var15[var13];
               if (var12.getName().equals("xpos") || var12.getName().equals("ypos")) {
                  var12.setAccessible(true);
                  var10.append(" " + var12.getName() + "=" + var12.get(var0));
               }
            }

            System.out.println(var10);
         } catch (Throwable var16) {
            var16.printStackTrace();
         }
      }
   }

   public static void traceCancelled(Object var0, boolean var1) {
      if (recoveryDiagnosticsEnabled) {
         if (var1 && (var0.getClass().getName().equals("a.YY") || var0.getClass().getName().equals("a.YL") || var0.getClass().getName().equals("a.Yh"))) {
            System.out.println("[Recovery cancelled event] " + var0.getClass().getName());
            StackWalker.getInstance().walk(var0x -> var0x.limit(10L).toList()).forEach(var0x -> System.out.println("[Recovery event handler] " + var0x));
         }
      }
   }

   public void onPreLaunch() {
      try {
         if (Boolean.getBoolean("recovery.embeddedHooks")) {
            System.load(System.getProperty("recovery.hooksLibrary"));
            if (!NativeBootstrap.installHooks(System.getProperty("recovery.hooksDirectory"))) {
               throw new IllegalStateException("Cannot install embedded native hooks");
            }
         }

         NativeBootstrap.initialize(System.getProperty("recovery.native", "native/native-core.dll"));
      } catch (Throwable var2) {
         throw new RuntimeException("Recovered native bootstrap failed", var2);
      }
   }

   public void onInitializeClient() {
      ClientLifecycleEvents.CLIENT_STARTED.register((ClientStarted)var0 -> {
         Thread var10000 = new Thread(RecoveryEntry::startOriginal, "Recovered client startup");
         var10000.setDaemon(true);
         var10000.start();
      });
   }

   private static void startOriginal() {
      try {
         Class var0 = Class.forName("a._P");
         Field var1 = var0.getDeclaredField("i");
         var1.setAccessible(true);
         Object var2 = var1.get(null);
         int var3 = 0;
         int var4 = 0;
         Field[] var8;
         int var7 = (var8 = var0.getDeclaredFields()).length;

         for (int var6 = 0; var6 < var7; var6++) {
            Field var5 = var8[var6];
            if (!Modifier.isStatic(var5.getModifiers())) {
               var5.setAccessible(true);
               var4++;
               if (var2 != null && var5.get(var2) != null) {
                  var3++;
               }
            }
         }

         System.out.println("[Recovery] Client managers at lifecycle event: " + var3 + "/" + var4);
         if (var3 >= 40) {
            System.out.println("[Recovery] Original game hook initialized the client");
            return;
         }

         Class var33 = Class.forName("a.ia");
         Method var36 = Arrays.stream(var33.getDeclaredMethods())
            .filter(
               var1x -> var1x.getName().equals("N")
                  && var1x.getParameterCount() == 0
                  && var1x.getReturnType() == var33
                  && Modifier.isStatic(var1x.getModifiers())
            )
            .findFirst()
            .orElseThrow();

         try {
            Object var35 = var36.invoke(null);
         } catch (InvocationTargetException var30) {
            Object var34 = Class.forName("a.j7").getDeclaredConstructor().newInstance();
            var33.getMethod("V", var33).invoke(null, var34);
         }

         System.out.println("[Recovery] Minecraft platform adapter ready");
         Class var37 = Class.forName("a._P");
         Method var9 = var37.getDeclaredMethod("T", Object[].class);
         var9.setAccessible(true);
         if (Boolean.getBoolean("recovery.offlineStages")) {
            String[] var38 = new String[]{"T", "F", "D", "k", "e", "I"};
            long[] var42 = new long[]{96235081190438L, 102109430190049L, 131552148298000L, 114954425749778L, 17153709761783L, 39823570585314L};

            for (int var46 = 0; var46 < var38.length; var46++) {
               System.out.println("[Recovery] Starting original stage " + var38[var46]);
               Method var50 = var37.getDeclaredMethod(var38[var46], Object[].class);
               var50.setAccessible(true);
               var50.invoke(null, (Object)new Object[]{var42[var46]});
               System.out.println("[Recovery] Original stage " + var38[var46] + " returned");
            }
         } else if (Boolean.getBoolean("recovery.offlineCallbacks")) {
            Class var10 = Class.forName("a.sX");
            Constructor var11 = var10.getDeclaredConstructor();
            var11.setAccessible(true);
            Object var12 = var11.newInstance();
            Method var13 = var10.getDeclaredMethod("a");
            var13.setAccessible(true);
            var13.invoke(var12);
         } else if (Boolean.getBoolean("recovery.originalStartup")) {
            Class.forName("a.mR").getDeclaredMethod("s").invoke(null);
         } else {
            var9.invoke(null, (Object)new Object[]{96235081190438L});
         }

         System.out.println("[Recovery] Client startup returned");
         var3 = 0;
         Field[] var51;
         int var47 = (var51 = var37.getDeclaredFields()).length;

         for (int var43 = 0; var43 < var47; var43++) {
            Field var39 = var51[var43];
            if (!Modifier.isStatic(var39.getModifiers())) {
               var39.setAccessible(true);
               if (var39.get(var2) != null) {
                  var3++;
               }
            }
         }

         System.out.println("[Recovery] Client managers after startup: " + var3 + "/" + var4);
         if (Boolean.getBoolean("recovery.offlineStages") && var3 == var4) {
            Field var40 = var37.getDeclaredField("e");
            var40.setAccessible(true);
            Object var44 = var40.get(var2);
            CompletableFuture var48 = new CompletableFuture();
            Minecraft.getInstance().execute(() -> {
               FrameProbe.schedule();
               LocalProfileBackend.install();
               LocalConfigBackend.install();

               try {
                  OfflineModuleState.connectEvents(var44);
                  LocalModuleMetadata.apply(var44);
                  OfflineModuleState.initializeHud(var2);
                  LocalConfigBackend.restoreCurrent();
                  LocalIntegrationChecks.schedule();
                  if (Boolean.getBoolean("recovery.verifyFonts")) {
                     OfflineImageState.verifyTextures();
                  }

                  var48.complete(null);
               } catch (Throwable var4x) {
                  var48.completeExceptionally(var4x);
               }
            });
            var48.join();
            Field var52 = Class.forName("a.QO").getDeclaredField("v");
            var52.setAccessible(true);
            TreeMap var14 = new TreeMap();

            for (Object var15 : ((Map)var52.get(null)).values()) {
               Object[] var20;
               int var19 = (var20 = (Object[])var15).length;

               for (int var18 = 0; var18 < var19; var18++) {
                  Object var17 = var20[var18];
                  Object var21 = var17.getClass().getMethod("GD").invoke(var17);
                  var14.merge(var21.getClass().getName(), 1, Integer::sum);
               }
            }

            System.out.println("[Recovery event owners] " + var14);
            Class var54 = Class.forName("a.KB");
            Method var55 = var54.getMethod("v");
            Method var56 = var54.getMethod("z");
            int var57 = (Integer)var55.invoke(null);
            int var58 = (Integer)var56.invoke(null);
            System.out.println("[Recovery] Original startup progress: " + var57 + "/" + var58);

            for (int var59 = var57; var59 < var58; var59++) {
               var54.getMethod("m").invoke(null);
            }

            System.out.println("[Recovery] Startup completion published; input blocked: " + Class.forName("a.Cq").getMethod("W").invoke(null));
            if (Boolean.getBoolean("recovery.testWorld")) {
               Minecraft.getInstance()
                  .execute(
                     () -> {
                        try {
                           Method var0x = Class.forName("net.minecraft.client.quickplay.QuickPlay")
                              .getDeclaredMethod("joinSingleplayerWorld", Minecraft.class, String.class);
                           var0x.setAccessible(true);
                           System.out.println("[Recovery test] Opening local New World after original startup");
                           var0x.invoke(null, Minecraft.getInstance(), "New World");
                        } catch (Throwable var1x) {
                           traceRenderFailure(var1x);
                        }
                     }
                  );
            }

            for (int var60 = 0; var60 < 10; var60++) {
               Thread.sleep(2000L);
               if (var60 == 4) {
                  Minecraft.getInstance()
                     .execute(
                        () -> {
                           try {
                              Minecraft var1x = Minecraft.getInstance();
                              Object var2x = Class.forName("a.an").getField("L").get(null);
                              Method var3x = Arrays.stream(Class.forName("a.mx").getDeclaredMethods())
                                 .filter(var0xx -> var0xx.getName().equals("B") && var0xx.getReturnType().getName().equals("a.z1"))
                                 .findFirst()
                                 .orElseThrow();
                              System.out
                                 .println(
                                    "[Recovery world state] minecraftPlayer="
                                       + (var1x.player != null)
                                       + " minecraftLevel="
                                       + (var1x.level != null)
                                       + " platform="
                                       + var2x.getClass().getName()
                                       + " platformPlayer="
                                       + var3x.invoke(var2x)
                                 );
                              OfflineModuleState.initializeHud(var2);
                              LocalConfigBackend.restoreCurrent();
                              if (Boolean.getBoolean("recovery.testGui")) {
                                 System.out.println("[Recovery test] Original ClientMenu opened=" + Class.forName("a.yJ").getMethod("Y").invoke(null));
                              }
                           } catch (Throwable var4x) {
                              traceRenderFailure(var4x);
                           }
                        }
                     );
               }

               StringBuilder var61 = new StringBuilder("[Recovery input] blocked=" + Class.forName("a.Cq").getMethod("W").invoke(null));
               String[] var25;
               int var24 = (var25 = new String[]{"a.Cq", "a.wN"}).length;

               for (int var23 = 0; var23 < var24; var23++) {
                  String var22 = var25[var23];
                  Field[] var29;
                  int var28 = (var29 = Class.forName(var22).getDeclaredFields()).length;

                  for (int var27 = 0; var27 < var28; var27++) {
                     Field var26 = var29[var27];
                     if (Modifier.isStatic(var26.getModifiers()) && (var26.getType() == boolean.class || var26.getType() == int.class)) {
                        var26.setAccessible(true);
                        var61.append(" " + var22 + "." + var26.getName() + "=" + var26.get(null));
                     }
                  }
               }

               Method var62 = Arrays.stream(var37.getDeclaredMethods())
                  .filter(var0x -> var0x.getName().equals("A") && var0x.getParameterCount() == 0 && var0x.getReturnType().getName().equals("a.wN"))
                  .findFirst()
                  .orElseThrow();
               Object var63 = var62.invoke(null);
               var61.append(" cursorCapture=" + var63.getClass().getMethod("d").invoke(var63));
               Field[] var67;
               int var66 = (var67 = var63.getClass().getDeclaredFields()).length;

               for (int var65 = 0; var65 < var66; var65++) {
                  Field var64 = var67[var65];
                  if (!Modifier.isStatic(var64.getModifiers()) && (var64.getType() == boolean.class || Map.class.isAssignableFrom(var64.getType()))) {
                     var64.setAccessible(true);
                     Object var68 = var64.get(var63);
                     var61.append(
                        " "
                           + var64.getName()
                           + "="
                           + (var68 instanceof Map var69 ? var69.keySet().stream().map(var0x -> var0x.getClass().getName()).toList() : var68)
                     );
                  }
               }

               System.out.println(var61);
            }
         }

         var47 = (var51 = var37.getDeclaredFields()).length;

         for (int var45 = 0; var45 < var47; var45++) {
            Field var41 = var51[var45];
            if (!Modifier.isStatic(var41.getModifiers())) {
               var41.setAccessible(true);
               if (var41.get(var2) == null) {
                  System.out.println("[Recovery] Uninitialized manager: " + var41.getName() + " " + var41.getType().getName());
               }
            }
         }
      } catch (Throwable var31) {
         System.err.println("[Recovery] Client startup failed");
         var31.printStackTrace();
      }
   }
}
