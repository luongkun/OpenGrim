import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.lang.foreign.MemorySegment;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.regex.Pattern;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11C;
import org.lwjgl.opengl.GL20C;
import org.lwjgl.opengl.GL31C;
import org.lwjgl.system.MemoryStack;

public final class OfflineShaderState {
   private static final Set<Integer> checkedPrograms = new HashSet<>();

   public static void bindProgram(Object var0) throws Exception {
      Field var1 = Class.forName("a.QV").getDeclaredField("M");
      var1.setAccessible(true);
      Object var2 = ((Map)var1.get(null)).get(var0);
      if (var2 != null) {
         int var3 = (Integer)var0.getClass().getMethod("getProgramId").invoke(var0);
         int var4 = 0;
         Field var5 = var2.getClass().getDeclaredField("xq");
         Field var6 = var2.getClass().getDeclaredField("x8");
         var5.setAccessible(true);
         var6.setAccessible(true);

         for (Entry var7 : ((Map)var5.get(var2)).entrySet()) {
            int var9 = GL31C.glGetUniformBlockIndex(var3, (String)var7.getKey());
            if (var9 != -1) {
               GL31C.glUniformBlockBinding(var3, var9, ((Number)var7.getValue()).intValue());
               var4++;
            }
         }

         int var14 = GL11C.glGetInteger(35725);

         try {
            GL20C.glUseProgram(var3);

            for (Entry var15 : ((Map)var6.get(var2)).entrySet()) {
               int var10 = GL20C.glGetUniformLocation(var3, (String)var15.getKey());
               if (var10 >= 0) {
                  GL20C.glUniform1i(var10, ((Number)var15.getValue()).intValue());
               }
            }
         } finally {
            GL20C.glUseProgram(var14);
         }

         System.out.println("[Recovery] Restored original GPU bindings: program=" + var3 + " blocks=" + var4);
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void inspectPrograms() throws Exception {
      Field var0 = Class.forName("a.QV").getDeclaredField("M");
      var0.setAccessible(true);

      for (Entry var1 : ((Map)var0.get(null)).entrySet()) {
         Object var3 = var1.getKey();
         int var4 = (Integer)var3.getClass().getMethod("getProgramId").invoke(var3);
         if (checkedPrograms.add(var4)) {
            System.out.println("[Recovery GL program] " + var4 + " " + var3.getClass().getMethod("getDebugLabel").invoke(var3));
            Field[] var8;
            int var7 = (var8 = var1.getValue().getClass().getDeclaredFields()).length;

            for (int var6 = 0; var6 < var7; var6++) {
               Field var5 = var8[var6];
               if (Map.class.isAssignableFrom(var5.getType())) {
                  var5.setAccessible(true);
                  System.out.println("[Recovery GL metadata] " + var5.getName() + "=" + var5.get(var1.getValue()));
               }
            }

            int var21 = GL20C.glGetProgrami(var4, 35718);

            for (int var23 = 0; var23 < var21; var23++) {
               Throwable var29 = null;
               Object var9 = null;

               try {
                  MemoryStack var10 = MemoryStack.stackPush();

                  try {
                     var26 = GL20C.glGetActiveUniform(var4, var23, 1024, var10.mallocInt(1), var10.mallocInt(1));
                  } finally {
                     if (var10 != null) {
                        var10.close();
                     }
                  }
               } catch (Throwable var16) {
                  if (var29 == null) {
                     var29 = var16;
                  } else if (var29 != var16) {
                     var29.addSuppressed(var16);
                  }

                  throw var29;
               }

               int var30 = GL20C.glGetUniformLocation(var4, var26);
               if (var30 >= 0) {
                  System.out.println("[Recovery GL uniform] " + var4 + " " + var26 + " location=" + var30 + " value=" + GL20C.glGetUniformi(var4, var30));
               }
            }

            int var24 = GL20C.glGetProgrami(var4, 35382);

            for (int var27 = 0; var27 < var24; var27++) {
               System.out
                  .println(
                     "[Recovery GL block] "
                        + var4
                        + " "
                        + GL31C.glGetActiveUniformBlockName(var4, var27)
                        + " binding="
                        + GL31C.glGetActiveUniformBlocki(var4, var27, 35391)
                  );
            }
         }
      }

      Class var17 = Class.forName("a.C0l");
      Field var18 = var17.getDeclaredField("l");
      var18.setAccessible(true);
      Object var19 = var18.get(null);
      if (checkedPrograms.add(-1)) {
         Field[] var28;
         int var25 = (var28 = var17.getDeclaredFields()).length;

         for (int var22 = 0; var22 < var25; var22++) {
            Field var20 = var28[var22];
            if (!Modifier.isStatic(var20.getModifiers()) && (var20.getType().isPrimitive() || var20.getName().equals("P"))) {
               var20.setAccessible(true);
               System.out.println("[Recovery composite state] " + var20.getName() + "=" + var20.get(var19));
            }
         }
      }
   }

   public static Object compilePresent(Object[] var0) throws Throwable {
      Enum var1 = (Enum)var0[1];
      String var2 = (String)var0[2];
      Field var3 = Class.forName("a.SY").getDeclaredField("d");
      var3.setAccessible(true);
      String var4 = (String)var3.get(null);
      String var5 = var1.name().toLowerCase(Locale.ROOT);
      String var6 = "compiled/opengl/" + var4.replaceFirst("^runtime/", "") + "-" + var5 + ".spv";
      int var7 = GL20C.glCreateShader(var1.name().equals("VERTEX") ? 35633 : 35632);

      try {
         GL20C.glShaderSource(var7, source(var6, 330, false, ""));
         GL20C.glCompileShader(var7);
         if (GL20C.glGetShaderi(var7, 35713) == 0) {
            throw new IllegalStateException(var6 + ": " + GL20C.glGetShaderInfoLog(var7));
         }

         Class var8 = Class.forName("a.tP");
         Constructor var9 = var8.getDeclaredConstructor(int.class, String.class);
         var9.setAccessible(true);
         System.out.println("[Recovery] Original presentation shader compiled: " + var6);
         return var9.newInstance(var7, var2);
      } catch (Throwable var10) {
         GL20C.glDeleteShader(var7);
         throw var10;
      }
   }

   private static Object field(Object var0, String var1) throws Exception {
      Field var2 = var0.getClass().getDeclaredField(var1);
      var2.setAccessible(true);
      return var2.get(var0);
   }

   private static Map<String, Integer> integerMap(JsonObject var0) {
      LinkedHashMap var1 = new LinkedHashMap();

      for (Entry var2 : var0.entrySet()) {
         var1.put((String)var2.getKey(), ((JsonElement)var2.getValue()).getAsInt());
      }

      return Map.copyOf(var1);
   }

   public static Object compile(Object[] var0) throws Throwable {
      Object var1 = var0[0];
      String var2 = (String)var0[1];
      Object var3 = field(var1, "M7");
      Object var4 = field(var1, "Qa");
      int var5 = GL20C.glCreateShader(((Enum)var4).name().equals("VERTEX") ? 35633 : 35632);

      try {
         String var6 = source(var2, 330, false, "");
         GL20C.glShaderSource(var5, var6);
         GL20C.glCompileShader(var5);
         if (GL20C.glGetShaderi(var5, 35713) == 0) {
            throw new IllegalStateException(var2 + ": " + GL20C.glGetShaderInfoLog(var5));
         }

         ClassLoader var7 = OfflineShaderState.class.getClassLoader();
         Class var8 = Class.forName("com.mojang.blaze3d.opengl.GlShaderModule", true, var7);
         Object var9 = var8.getConstructor(int.class, var3.getClass(), var4.getClass()).newInstance(var5, var3, var4);
         JsonObject var10 = JsonParser.parseString(bindings(var2)).getAsJsonObject();
         Class var11 = Class.forName("a.jQ", true, var7);
         Constructor var12 = var11.getDeclaredConstructor(Map.class, Map.class, Map.class);
         var12.setAccessible(true);
         Object var13 = var12.newInstance(
            integerMap(var10.getAsJsonObject("uniformBuffers")),
            integerMap(var10.getAsJsonObject("samplerLocations")),
            integerMap(var10.getAsJsonObject("samplerBindings"))
         );
         Class var14 = Class.forName("a.CFT", true, var7);
         Constructor var15 = var14.getDeclaredConstructor(var1.getClass(), String.class, Map.class, var11);
         var15.setAccessible(true);
         Object var16 = var15.newInstance(var1, var2, var0[3], var13);
         Field var17 = Class.forName("a.QV", true, var7).getDeclaredField("w");
         var17.setAccessible(true);
         Map var18 = (Map)var17.get(null);
         var18.put(var9, var16);
         return var9;
      } catch (Throwable var19) {
         System.err.println("[Recovery] Shader compilation failed: " + var2);
         var19.printStackTrace();
         GL20C.glDeleteShader(var5);
         throw var19;
      }
   }

   public static String bindings(String var0) throws Exception {
      JsonObject var1 = JsonParser.parseString(Files.readString(Path.of(System.getProperty("recovery.assets", "recovery-assets"), "shader-bindings.json")))
         .getAsJsonObject();

      for (Entry var2 : var1.entrySet()) {
         JsonObject var4 = ((JsonElement)var2.getValue()).getAsJsonObject();
         if (var0.equals(var2.getKey()) || var0.equals(var4.get("file").getAsString())) {
            JsonObject var5 = var4.getAsJsonObject("bindings");
            JsonObject var6 = new JsonObject();
            var6.add("uniformBuffers", var5.get("Hq"));
            var6.add("samplerLocations", var5.get("Hc"));
            var6.add("samplerBindings", var5.get("HB"));
            return var6.toString();
         }
      }

      throw new IllegalArgumentException("Missing original shader bindings: " + var0);
   }

   public static String source(String var0, int var1, boolean var2, String var3) throws Exception {
      System.out.println("[Recovery] Local original shader: " + var0 + " (" + var1 + ", " + var2 + ")");
      Path var4 = Path.of(System.getProperty("recovery.assets", "recovery-assets")).toAbsolutePath().normalize();
      Path var5 = var4.resolve(var0.replaceFirst("\\.spv$", ".glsl")).normalize();
      if (!var5.startsWith(var4)) {
         throw new IllegalArgumentException("Shader path escapes resource directory");
      }

      String var6 = Files.readString(var5);
      if (!var0.contains("/streamproof/")) {
         JsonObject var7 = JsonParser.parseString(bindings(var0)).getAsJsonObject().getAsJsonObject("samplerLocations");
         if (!var7.isEmpty()) {
            if (!GL.getCapabilities().GL_ARB_explicit_uniform_location) {
               throw new IllegalStateException("Original sampler locations require GL_ARB_explicit_uniform_location");
            }

            var6 = var6.replaceFirst("#version 330", "#version 330\n#extension GL_ARB_explicit_uniform_location : require");

            for (Entry var8 : var7.entrySet()) {
               String var10 = "(?m)^uniform\\s+(\\w*sampler\\w*)\\s+" + Pattern.quote((String)var8.getKey()) + "\\s*;";
               var6 = var6.replaceAll(var10, "layout(location = " + ((JsonElement)var8.getValue()).getAsInt() + ") uniform $1 " + (String)var8.getKey() + ";");
            }
         }
      }

      return var6;
   }

   public static long prepare(MemorySegment var0) {
      System.out.println("[Recovery] Shader layouts will be restored from original heap objects");
      return 0L;
   }

   public static Object createRegistry() throws Throwable {
      ClassLoader var0 = OfflineShaderState.class.getClassLoader();
      Class var1 = Class.forName("a.Dh", true, var0);
      Class var2 = Class.forName("a.Dm", true, var0);
      Class var3 = Class.forName("a.LO", true, var0);
      Class var4 = Class.forName("a.SU", true, var0);
      Class var5 = Class.forName("a.a4", true, var0);
      Object var6 = var1.getConstructor().newInstance();
      Constructor var7 = var4.getConstructor(String.class, var5, int.class, int.class, int.class);
      Constructor var8 = var3.getConstructor(String.class, var4, int.class, int.class, int.class);
      Constructor var9 = var2.getConstructor(String.class, List.class, Map.class);
      Field var10 = var1.getDeclaredField("r");
      var10.setAccessible(true);
      Map var11 = (Map)var10.get(var6);
      JsonObject var12 = JsonParser.parseString(Files.readString(Path.of(System.getProperty("recovery.assets", "recovery-assets"), "shader-layouts.json")))
         .getAsJsonObject();

      for (Entry var13 : var12.entrySet()) {
         JsonObject var15 = ((JsonElement)var13.getValue()).getAsJsonObject();
         ArrayList var16 = new ArrayList();

         for (JsonElement var17 : var15.getAsJsonArray("uniforms")) {
            JsonObject var19 = var17.getAsJsonObject();
            Object var20 = null;
            Object[] var24;
            int var23 = (var24 = var5.getEnumConstants()).length;

            for (int var22 = 0; var22 < var23; var22++) {
               Object var21 = var24[var22];
               if (((Enum)var21).name().equalsIgnoreCase(var19.get("scalar").getAsString())) {
                  var20 = var21;
               }
            }

            if (var20 == null) {
               throw new IllegalStateException("Unknown scalar type");
            }

            Object var29 = var7.newInstance(
               var19.get("type").getAsString(), var20, var19.get("components").getAsInt(), var19.get("matrixRows").getAsInt(), var19.get("size").getAsInt()
            );
            var16.add(
               var8.newInstance(
                  var19.get("name").getAsString(), var29, var19.get("offset").getAsInt(), var19.get("length").getAsInt(), var19.get("stride").getAsInt()
               )
            );
         }

         String var25 = var15.get("block").isJsonNull() ? null : var15.get("block").getAsString();
         Object var26 = var9.newInstance(var25, List.copyOf(var16), Map.of());
         String var27 = (String)var13.getKey();
         String var28 = var27.replaceFirst("^runtime/", "");
         String var30 = var15.get("stage").getAsString();

         for (String var31 : List.of(var27, var28, "grim:" + var27, "compiled/opengl/" + var28 + "-" + var30 + ".spv")) {
            var11.put(var31, var26);
         }
      }

      System.out.println("[Recovery] Restored layouts for " + var12.size() + " original shaders");
      return var6;
   }
}
