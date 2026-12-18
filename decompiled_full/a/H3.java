package a;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.AbstractMap.SimpleImmutableEntry;

public class H3 {
   private static final Map<RenderPipeline, Kk> f = Collections.synchronizedMap(new IdentityHashMap<>());
   private static final Map<RenderPipeline, RenderPipeline> z = Collections.synchronizedMap(new IdentityHashMap<>());
   private static final long a = odd.bs(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   public static void g(RenderPipeline param0, Kk param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/H3.a J
      // 03: ldc2_w 41657234710826
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 3538501857854744472
      // 0b: lload 2
      // 0c: invokedynamic Ý (JJ)I bsm=a/H3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: iload 4
      // 16: ifeq 40
      // 19: ifnull 41
      // 1c: goto 29
      // 1f: ldc2_w 3538607506107698655
      // 22: lload 2
      // 23: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/H3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: getstatic a/H3.f Ljava/util/Map;
      // 2c: aload 0
      // 2d: aload 1
      // 2e: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 33: goto 40
      // 36: ldc2_w 3538607506107698655
      // 39: lload 2
      // 3a: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/H3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: pop
      // 41: return
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 21): 22 a/Pl
   }

   public static void g(RenderPipeline param0, RenderPipeline param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/H3.a J
      // 03: ldc2_w 13553513023765
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 1811679609625038759
      // 0b: lload 2
      // 0c: invokedynamic Ý (JJ)I bsm=a/H3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: iload 4
      // 16: ifeq 2a
      // 19: ifnull 57
      // 1c: goto 29
      // 1f: ldc2_w 1811715302269756896
      // 22: lload 2
      // 23: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/H3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: aload 1
      // 2a: iload 4
      // 2c: ifeq 56
      // 2f: ifnull 57
      // 32: goto 3f
      // 35: ldc2_w 1811715302269756896
      // 38: lload 2
      // 39: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/H3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: getstatic a/H3.z Ljava/util/Map;
      // 42: aload 0
      // 43: aload 1
      // 44: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 49: goto 56
      // 4c: ldc2_w 1811715302269756896
      // 4f: lload 2
      // 50: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/H3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: pop
      // 57: return
      // try (8 -> 12): 13 a/Pl
      // try (18 -> 21): 22 a/Pl
      // try (20 -> 30): 31 a/Pl
   }

   public static Kk b(RenderPipeline param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/H3.a J
      // 03: ldc2_w 11930622160878
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4620860842090534564
      // 0b: lload 1
      // 0c: invokedynamic Ý (JJ)I bsm=a/H3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 3e
      // 17: ifnonnull 35
      // 1a: goto 27
      // 1d: ldc2_w -4620825169583733989
      // 20: lload 1
      // 21: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/H3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: athrow
      // 27: aconst_null
      // 28: goto 41
      // 2b: ldc2_w -4620825169583733989
      // 2e: lload 1
      // 2f: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/H3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: getstatic a/H3.f Ljava/util/Map;
      // 38: aload 0
      // 39: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 3e: checkcast a/Kk
      // 41: areturn
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 19): 19 a/Pl
   }

   public static boolean F(RenderPipeline param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/H3.a J
      // 03: ldc2_w 51570177429189
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2230482160807823479
      // 0b: lload 1
      // 0c: invokedynamic Ý (JJ)I bsm=a/H3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokestatic a/H3.b (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)La/Kk;
      // 15: astore 4
      // 17: istore 3
      // 18: aload 4
      // 1a: iload 3
      // 1b: ifeq 40
      // 1e: getstatic a/Kk.T La/Kk;
      // 21: if_acmpeq 6c
      // 24: goto 31
      // 27: ldc2_w 2230587774503920176
      // 2a: lload 1
      // 2b: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/H3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: aload 4
      // 33: goto 40
      // 36: ldc2_w 2230587774503920176
      // 39: lload 1
      // 3a: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/H3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: iload 3
      // 41: ifeq 66
      // 44: getstatic a/Kk.h La/Kk;
      // 47: if_acmpeq 6c
      // 4a: goto 57
      // 4d: ldc2_w 2230587774503920176
      // 50: lload 1
      // 51: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/H3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: aload 4
      // 59: goto 66
      // 5c: ldc2_w 2230587774503920176
      // 5f: lload 1
      // 60: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/H3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: getstatic a/Kk.o La/Kk;
      // 69: if_acmpne 7a
      // 6c: bipush 1
      // 6d: goto 7b
      // 70: ldc2_w 2230587774503920176
      // 73: lload 1
      // 74: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/H3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: bipush 0
      // 7b: ireturn
      // try (11 -> 16): 17 a/Pl
      // try (14 -> 22): 23 a/Pl
      // try (27 -> 31): 32 a/Pl
      // try (29 -> 37): 38 a/Pl
      // try (42 -> 46): 46 a/Pl
   }

   public static RenderPipeline n(RenderPipeline var0) {
      return z.getOrDefault(var0, var0);
   }

   static {
      a();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 42;
         case 1 -> 0;
         case 2 -> 55;
         case 3 -> 53;
         case 4 -> 13;
         case 5 -> 25;
         case 6 -> 48;
         case 7 -> 8;
         case 8 -> 60;
         case 9 -> 56;
         case 10 -> 7;
         case 11 -> 14;
         case 12 -> 33;
         case 13 -> 5;
         case 14 -> 45;
         case 15 -> 21;
         case 16 -> 9;
         case 17 -> 38;
         case 18 -> 2;
         case 19 -> 27;
         case 20 -> 30;
         case 21 -> 4;
         case 22 -> 54;
         case 23 -> 61;
         case 24 -> 10;
         case 25 -> 39;
         case 26 -> 44;
         case 27 -> 37;
         case 28 -> 1;
         case 29 -> 26;
         case 30 -> 17;
         case 31 -> 49;
         case 32 -> 3;
         case 33 -> 47;
         case 34 -> 19;
         case 35 -> 36;
         case 36 -> 16;
         case 37 -> 12;
         case 38 -> 22;
         case 39 -> 52;
         case 40 -> 63;
         case 41 -> 31;
         case 42 -> 34;
         case 43 -> 41;
         case 44 -> 24;
         case 45 -> 57;
         case 46 -> 62;
         case 47 -> 20;
         case 48 -> 40;
         case 49 -> 50;
         case 50 -> 35;
         case 51 -> 23;
         case 52 -> 15;
         case 53 -> 43;
         case 54 -> 11;
         case 55 -> 46;
         case 56 -> 59;
         case 57 -> 29;
         case 58 -> 51;
         case 59 -> 18;
         case 60 -> 32;
         case 61 -> 6;
         case 62 -> 58;
         default -> 28;
      };
      int[] var7 = new int[6];

      for (int var8 = 0; var8 < 6; var8++) {
         int var9 = 7 * (5 - var8);
         int var10 = (int)(var0 >>> var9 & 127L);
         var10 -= var6;
         if (var10 < 0) {
            var10 += 128;
         }

         var7[var8] = var10;
      }

      char[] var13 = ((String)var5).toCharArray();

      for (int var14 = 0; var14 < var13.length; var14++) {
         int var16 = var7[var14 % var7.length];
         if (var16 == 0) {
            break;
         }

         var13[var14] = (char)(var13[var14] ^ var16);
      }

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "&7jp\u001b";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = "V[yt";
      b[3] = "6v9\u000f";
      b[4] = "Rd\\8:\u0006YkMw[\bR`I-";
      b[5] = "l\u0007\u0010<?(3\b\u0010Z_U;_\u0014k8<9SW#\u0000";
      b[6] = "L%OF&XIf\u0019\u0018]@u`@[\"\u0017O8\fE2)Oj\rYc\u0013\u0017&\u0013I]";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, H3.class.getClassLoader());
            b[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = b(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var13, var8);
                  return var13;
               }
            }
         }

         if (var12.getName().equals("java.lang.Object")) {
            StringBuffer var19 = new StringBuffer();
            var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
            throw new RuntimeException(var19.toString());
         }

         var12 = var12.getSuperclass();
         if (var12 == null) {
            var12 = b(306256543520387L, 0L);
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = b(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      int var11 = -1;
      int var12 = var9;

      do {
         var11++;
         var12++;
      } while ((var12 = var6.indexOf(8, var12)) > -1);

      int var13;
      Class[] var14 = new Class[var13 = var11 - 1];
      Class var15 = null;
      var12 = var9 + 1;

      for (int var16 = 0; var16 < var11; var16++) {
         int var17 = var6.indexOf(8, var12);
         var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = a(var23, var10, var15, var13, var14);
         if (var26 != null) {
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(306256543520387L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = b(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var19, var8);
                  return var19;
               }
            }
         }

         if (var23.getName().equals("java.lang.Object")) {
            StringBuffer var28 = new StringBuffer();
            var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
            int var29 = 0;

            while (var29 < var13) {
               var28.append(var14[var29].getName());
               if (++var29 < var13) {
                  var28.append(", ");
               }
            }

            var28.append(')');
            throw new RuntimeException(var28.toString());
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(306256543520387L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'X' && var8 != 'V' && var8 != 214 && var8 != 212) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 242) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 221) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'X') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'V') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 214) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments(var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/H3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
