package a;

import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;

class GN {
   private static final long a = odd.lr(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   public static boolean T(RenderPass param0, GpuTextureView param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/GN.a J
      // 003: ldc2_w 79712030749449
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 54980046941669
      // 00d: lxor
      // 00e: dup2
      // 00f: bipush 48
      // 011: lushr
      // 012: l2i
      // 013: istore 4
      // 015: dup2
      // 016: bipush 16
      // 018: lshl
      // 019: bipush 16
      // 01b: lushr
      // 01c: lstore 5
      // 01e: pop2
      // 01f: pop2
      // 020: ldc2_w -4433410447867560689
      // 023: lload 2
      // 024: invokedynamic U (JJ)I bsm=a/GN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: invokestatic a/CJB.o ()La/VX;
      // 02c: astore 11
      // 02e: istore 10
      // 030: aload 11
      // 032: iload 10
      // 034: ifeq 05c
      // 037: invokevirtual a/VX.Qv ()Z
      // 03a: ifne 05a
      // 03d: goto 04a
      // 040: ldc2_w -4433355454231495999
      // 043: lload 2
      // 044: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/GN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: athrow
      // 04a: aload 0
      // 04b: invokevirtual com/mojang/blaze3d/systems/RenderPass.disableScissor ()V
      // 04e: bipush 1
      // 04f: ireturn
      // 050: ldc2_w -4433355454231495999
      // 053: lload 2
      // 054: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/GN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: aload 11
      // 05c: aload 1
      // 05d: bipush 0
      // 05e: invokevirtual com/mojang/blaze3d/textures/GpuTextureView.getWidth (I)I
      // 061: aload 1
      // 062: bipush 0
      // 063: invokevirtual com/mojang/blaze3d/textures/GpuTextureView.getHeight (I)I
      // 066: istore 7
      // 068: istore 8
      // 06a: astore 9
      // 06c: iload 4
      // 06e: i2s
      // 06f: aload 9
      // 071: lload 5
      // 073: iload 8
      // 075: iload 7
      // 077: bipush 5
      // 078: anewarray 4
      // 07b: dup_x1
      // 07c: swap
      // 07d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 080: bipush 4
      // 081: swap
      // 082: aastore
      // 083: dup_x1
      // 084: swap
      // 085: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 088: bipush 3
      // 089: swap
      // 08a: aastore
      // 08b: dup_x2
      // 08c: dup_x2
      // 08d: pop
      // 08e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 091: bipush 2
      // 092: swap
      // 093: aastore
      // 094: dup_x1
      // 095: swap
      // 096: bipush 1
      // 097: swap
      // 098: aastore
      // 099: dup_x1
      // 09a: swap
      // 09b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 09e: bipush 0
      // 09f: swap
      // 0a0: aastore
      // 0a1: invokestatic a/GN.c ([Ljava/lang/Object;)La/CPB;
      // 0a4: astore 12
      // 0a6: aload 12
      // 0a8: invokevirtual a/CPB.LV ()I
      // 0ab: iload 10
      // 0ad: ifeq 0e8
      // 0b0: ifle 0e7
      // 0b3: goto 0c0
      // 0b6: ldc2_w -4433355454231495999
      // 0b9: lload 2
      // 0ba: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/GN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: athrow
      // 0c0: aload 12
      // 0c2: invokevirtual a/CPB.Lt ()I
      // 0c5: iload 10
      // 0c7: ifeq 102
      // 0ca: goto 0d7
      // 0cd: ldc2_w -4433355454231495999
      // 0d0: lload 2
      // 0d1: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/GN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: athrow
      // 0d7: ifgt 0e9
      // 0da: goto 0e7
      // 0dd: ldc2_w -4433355454231495999
      // 0e0: lload 2
      // 0e1: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/GN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: athrow
      // 0e7: bipush 0
      // 0e8: ireturn
      // 0e9: aload 0
      // 0ea: aload 12
      // 0ec: invokevirtual a/CPB.LK ()I
      // 0ef: aload 12
      // 0f1: invokevirtual a/CPB.LS ()I
      // 0f4: aload 12
      // 0f6: invokevirtual a/CPB.LV ()I
      // 0f9: aload 12
      // 0fb: invokevirtual a/CPB.Lt ()I
      // 0fe: invokevirtual com/mojang/blaze3d/systems/RenderPass.enableScissor (IIII)V
      // 101: bipush 1
      // 102: ireturn
      // try (27 -> 32): 33 a/Pl
      // try (30 -> 41): 41 a/Pl
      // try (95 -> 100): 101 a/Pl
      // try (99 -> 109): 110 a/Pl
      // try (105 -> 115): 116 a/Pl
   }

   private static CPB c(Object[] var0) {
      long var4 = (Long)var0[2];
      VX var1 = (VX)var0[1];
      int var6 = (Integer)var0[3];
      int var2 = (Integer)var0[4];
      int var3 = (Integer)var0[0];
      long var7 = ((long)var3 << 48 | var4 << 16 >>> 16) ^ a;
      int var10000 = a<"U">(2228448546006557083L, var7);
      int var10 = V3.p.getWindow().getWidth();
      int var9 = var10000;
      int var11 = V3.p.getWindow().getHeight();

      label45: {
         label44: {
            label43: {
               try {
                  var10000 = var10;
                  if (var9 == 0) {
                     break label44;
                  }

                  if (var10 <= 0) {
                     break label43;
                  }
               } catch (Pl var19) {
                  throw a<"U">(var19, 2228675153780303445L, var7);
               }

               var10000 = var6;
               break label44;
            }

            var21 = 1.0F;
            break label45;
         }

         var21 = (float)var10000 / var10;
      }

      float var12 = var21;

      label33: {
         label32: {
            label31: {
               try {
                  var10000 = var11;
                  if (var9 == 0) {
                     break label32;
                  }

                  if (var11 <= 0) {
                     break label31;
                  }
               } catch (Pl var18) {
                  throw a<"U">(var18, 2228675153780303445L, var7);
               }

               var10000 = var2;
               break label32;
            }

            var23 = 1.0F;
            break label33;
         }

         var23 = (float)var10000 / var11;
      }

      float var13 = var23;
      int var14 = Math.clamp((int)Math.floor(var1.lL() * var12), 0, var6);
      int var15 = Math.clamp((int)Math.floor(var1.lE() * var13), 0, var2);
      int var16 = Math.clamp((int)Math.ceil((var1.lL() + var1.lp()) * var12), 0, var6);
      int var17 = Math.clamp((int)Math.ceil((var1.lE() + var1.lR()) * var13), 0, var2);
      return new CPB(var14, var15, Math.max(var16 - var14, 0), Math.max(var17 - var15, 0));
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
         case 0 -> 41;
         case 1 -> 39;
         case 2 -> 42;
         case 3 -> 28;
         case 4 -> 37;
         case 5 -> 21;
         case 6 -> 20;
         case 7 -> 31;
         case 8 -> 36;
         case 9 -> 3;
         case 10 -> 47;
         case 11 -> 12;
         case 12 -> 54;
         case 13 -> 22;
         case 14 -> 46;
         case 15 -> 30;
         case 16 -> 50;
         case 17 -> 53;
         case 18 -> 16;
         case 19 -> 45;
         case 20 -> 43;
         case 21 -> 38;
         case 22 -> 7;
         case 23 -> 51;
         case 24 -> 34;
         case 25 -> 0;
         case 26 -> 56;
         case 27 -> 55;
         case 28 -> 32;
         case 29 -> 8;
         case 30 -> 15;
         case 31 -> 52;
         case 32 -> 61;
         case 33 -> 4;
         case 34 -> 57;
         case 35 -> 11;
         case 36 -> 26;
         case 37 -> 23;
         case 38 -> 62;
         case 39 -> 18;
         case 40 -> 58;
         case 41 -> 6;
         case 42 -> 44;
         case 43 -> 29;
         case 44 -> 59;
         case 45 -> 14;
         case 46 -> 49;
         case 47 -> 13;
         case 48 -> 5;
         case 49 -> 60;
         case 50 -> 40;
         case 51 -> 48;
         case 52 -> 33;
         case 53 -> 25;
         case 54 -> 24;
         case 55 -> 10;
         case 56 -> 19;
         case 57 -> 35;
         case 58 -> 1;
         case 59 -> 27;
         case 60 -> 9;
         case 61 -> 2;
         case 62 -> 63;
         default -> 17;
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
      b[0] = "\nBf\"";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = "DS\\:";
      b[3] = "\r_\u0012r";
      b[4] = "\u001a\nb8t\u000e\u0011\u0005sw\u0015\u0000\u001a\u000ew-";
      b[5] = "\b}!z=9\bf9K\f_\u0012b5,3e\u0003pzK";
      b[6] = "<d!]\u0000\u0006>:!]?\u001e\u0006fe\u0000\u0007\u0012?<gAZw<bd\u0007ZNf`%Z?";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, GN.class.getClassLoader());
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
            var12 = b(338856098134136L, 0L);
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
            var23 = b(338856098134136L, 0L);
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
            var23 = b(338856098134136L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'C' && var8 != 239 && var8 != 'N' && var8 != 233) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 246) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'U') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'C') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 239) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'N') {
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
         throw new RuntimeException("a/GN" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
