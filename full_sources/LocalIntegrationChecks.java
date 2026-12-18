import a.Jt;
import a.L6;
import a.MO;
import a.OJ;
import a.OK;
import a.Q7;
import a.R3;
import a._P;
import a.bl;
import a.pQ;
import a.pd;
import a.th;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.Minecraft;

public final class LocalIntegrationChecks {
   private static final Gson JSON = new GsonBuilder().setPrettyPrinting().create();

   public static void schedule() {
      if (Boolean.getBoolean("recovery.selfTest")) {
         Thread var0 = new Thread(() -> {
            try {
               Thread.sleep(2000L);
               Minecraft var0x = Minecraft.getInstance();
               CompletableFuture var1 = new CompletableFuture();
               var0x.execute(() -> {
                  try {
                     run();
                     var1.complete(null);
                  } catch (Throwable var2) {
                     var2.printStackTrace();
                     var1.completeExceptionally(var2);
                  }
               });
               var1.get(30L, TimeUnit.SECONDS);
               if (Boolean.getBoolean("recovery.verifySounds")) {
                  for (String var3 : List.of("enable", "disable", "enable_bubble", "disable_bubble", "hit0", "hit1", "hit2", "hit3", "hit4", "hit5")) {
                     var0x.execute(() -> {
                        if (var3.startsWith("hit")) {
                           _P.V().c(var3, 60.0F);
                        } else {
                           _P.V().R(var3, 60.0F);
                        }
                     });
                     Thread.sleep(750L);
                  }
               }

               ArrayList var6 = new ArrayList();
               int var7 = Integer.getInteger("recovery.testQuitSeconds", 180);

               for (int var4 = 0; var4 < var7; var4++) {
                  Thread.sleep(1000L);
                  if (var4 > 10) {
                     var6.add(var0x.getFps());
                  }
               }

               Files.writeString(var0x.gameDirectory.toPath().resolve(".recovered-client/local/test-fps.json"), JSON.toJson(var6));
               System.out.println("[Recovery self test] Stability interval completed; closing Minecraft normally");
               var0x.execute(var0x::stop);
            } catch (Throwable var5) {
               System.err.println("[Recovery self test] Failed: " + var5);
            }
         }, "Recovered integration checks");
         var0.setDaemon(true);
         var0.start();
      }
   }

   static Object root() throws Exception {
      Field var0 = Class.forName("a._P").getDeclaredField("i");
      var0.setAccessible(true);
      return var0.get(null);
   }

   static Object field(Object var0, String var1) throws Exception {
      Field var2 = var0.getClass().getDeclaredField(var1);
      var2.setAccessible(true);
      return var2.get(var0);
   }

   static void require(boolean var0, String var1) {
      if (!var0) {
         throw new AssertionError(var1);
      }
   }

   private static void run() throws Exception {
      LinkedHashMap var0 = new LinkedHashMap();
      Object var1 = root();
      MO var2 = (MO)field(var1, "y");
      Q7 var3 = (Q7)field(var1, "E");

      try {
         OK var4 = var2.B().R();
         JsonObject var5 = JSON.toJsonTree(var4).getAsJsonObject();
         boolean var6 = var5.getAsJsonObject("s").get("O").getAsBoolean();
         var5.getAsJsonObject("s").addProperty("O", !var6);
         OK var7 = (OK)JSON.fromJson(var5, OK.class);

         try {
            bl var8 = var2.o(var7).get(5L, TimeUnit.SECONDS);
            require(var8 != null && var8.P9() == OJ.b, "Preferences must be applied");
            String var9 = JSON.toJson(var7);
            String var10 = JSON.toJson(var2.B().R());
            if (!var10.equals(var9)) {
               var0.put("preferenceDifference", Map.of("expected", var9, "actual", var10));
            }

            require(var10.equals(var9), "Preferences must reach active profile");
         } finally {
            var2.o(var4).get(5L, TimeUnit.SECONDS);
         }

         var0.put("preferences", true);
      } catch (Throwable var61) {
         var0.put("preferences", var61.toString());
      }

      try {
         ArrayList var62 = new ArrayList();
         Object var66 = field(var1, "o");
         pd var69 = (pd)field(var66, "w");
         Path var71 = Minecraft.getInstance().gameDirectory.toPath().resolve(".recovered-client/local/themes/active.json");
         String var73 = Files.isRegularFile(var71) ? Files.readString(var71) : null;

         try {
            for (Field var12 : pd.class.getDeclaredFields()) {
               if (Modifier.isStatic(var12.getModifiers()) && var12.getType() == pd.class) {
                  var12.setAccessible(true);
                  pd var13 = (pd)var12.get(null);
                  require(Boolean.TRUE.equals(var3.T(var13).get(5L, TimeUnit.SECONDS)), "Theme " + var12.getName());
                  require(field(var66, "w") == var13, "Theme must reach active renderer: " + var12.getName());
                  var62.add(var12.getName());
               }
            }

            require(var62.size() == 7, "All seven presets must be tested");
            var0.put("themes", var62);
            th var76 = var3.q();
            L6 var79 = (L6)var76.p(pd.H.Z()).get(5L, TimeUnit.SECONDS);
            require(var79.aZ() && var79.TV() != null, "Custom theme creation");
            pQ var80 = (pQ)var79.TV();

            try {
               require(Boolean.TRUE.equals(var3.T(var80).get(5L, TimeUnit.SECONDS)), "Custom theme selection");
               require(field(var66, "w") == var80, "Custom theme must reach renderer");
               require(((L6)var76.T(var80.K()).get()).TV() == var80, "Custom theme lookup");
               var0.put("customTheme", true);
            } finally {
               var76.t(var80.K()).get();
            }
         } finally {
            var3.T(var69).get(5L, TimeUnit.SECONDS);
            if (var73 == null) {
               Files.deleteIfExists(var71);
            } else {
               Files.writeString(var71, var73);
            }
         }
      } catch (Throwable var59) {
         var0.put("themes", var59.toString());
      }

      try {
         Object var63 = field(var1, "e");
         Map var67 = (Map)field(var63, "F");
         require(var67.size() == 165, "All original modules must be present");
         Object var70 = var67.get(Class.forName("a.xB"));
         Method var72 = Class.forName("a.xC").getDeclaredMethod("L");
         Method var74 = Class.forName("a.xC").getDeclaredMethod("m", boolean.class);
         boolean var77 = (Boolean)var72.invoke(var70);

         try {
            var74.invoke(var70, !var77);
            require((Boolean)var72.invoke(var70) != var77, "Module state must change");
         } finally {
            var74.invoke(var70, var77);
         }

         var0.put("moduleToggle", true);
      } catch (Throwable var55) {
         var0.put("moduleToggle", var55.toString());
      }

      try {
         require(Jt.d("icons/check") instanceof R3 var68 && var68.Z() == 12 && var68.t() == 12, "The settings widget must resolve icons/check");
         var0.put("selectionCheckTexture", true);
      } catch (Throwable var57) {
         var0.put("selectionCheckTexture", var57.toString());
      }

      try {
         LocalAnimations.verify();
         var0.put("originalAnimations", true);
      } catch (Throwable var53) {
         var53.printStackTrace();
         var0.put("originalAnimations", var53.toString());
      }

      Path var65 = Minecraft.getInstance().gameDirectory.toPath().resolve(".recovered-client/local/integration-results.json");
      Files.createDirectories(var65.getParent());
      Files.writeString(var65, JSON.toJson(var0));
      System.out.println("[Recovery self test] " + JSON.toJson(var0));
   }
}
