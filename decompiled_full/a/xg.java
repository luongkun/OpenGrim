package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.resources.model.EquipmentAssetManager;

public class xg {
   private lL a;
   private EntityModelSet e;
   private static AY[] v;
   private static final long b = odd.cd(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[13];
   private static final String[] d = new String[13];

   public void W(dD param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/xg.b J
      // 003: ldc2_w 37934247180808
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 53299183344198
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w -199280495903446463
      // 014: lload 2
      // 015: invokedynamic O (JJ)[La/AY; bsm=a/xg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: aload 0
      // 01b: lload 4
      // 01d: bipush 1
      // 01e: anewarray 4
      // 021: dup_x2
      // 022: dup_x2
      // 023: pop
      // 024: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 027: bipush 0
      // 028: swap
      // 029: aastore
      // 02a: invokevirtual a/xg.U ([Ljava/lang/Object;)La/lL;
      // 02d: astore 7
      // 02f: aload 1
      // 030: invokevirtual a/dD.wO ()Lnet/minecraft/client/player/AbstractClientPlayer;
      // 033: invokestatic a/su.K (Lnet/minecraft/world/entity/player/Player;)La/CEs;
      // 036: invokestatic a/Cr.y (La/CEs;)La/v;
      // 039: astore 8
      // 03b: astore 6
      // 03d: aload 1
      // 03e: invokevirtual a/dD.wO ()Lnet/minecraft/client/player/AbstractClientPlayer;
      // 041: aload 8
      // 043: invokestatic a/GC.E (Lnet/minecraft/client/player/AbstractClientPlayer;La/v;)Lnet/minecraft/resources/Identifier;
      // 046: astore 9
      // 048: aload 9
      // 04a: ifnull 065
      // 04d: aload 7
      // 04f: aload 1
      // 050: aload 9
      // 052: invokestatic a/GC.r ()Z
      // 055: invokevirtual a/lL.P (La/dD;Lnet/minecraft/resources/Identifier;Z)V
      // 058: goto 065
      // 05b: ldc2_w -198799294402652815
      // 05e: lload 2
      // 05f: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/xg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: athrow
      // 065: aload 8
      // 067: aload 6
      // 069: ifnull 07f
      // 06c: ifnonnull 07d
      // 06f: goto 07c
      // 072: ldc2_w -198799294402652815
      // 075: lload 2
      // 076: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/xg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: athrow
      // 07c: return
      // 07d: aload 8
      // 07f: invokevirtual a/v.r ()Ljava/util/List;
      // 082: astore 10
      // 084: bipush 0
      // 085: istore 11
      // 087: iload 11
      // 089: aload 10
      // 08b: invokeinterface java/util/List.size ()I 1
      // 090: if_icmpge 107
      // 093: aload 10
      // 095: iload 11
      // 097: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 09c: checkcast a/Fx
      // 09f: astore 12
      // 0a1: aload 6
      // 0a3: aload 7
      // 0a5: aload 12
      // 0a7: invokevirtual a/Fx.m ()La/Fd;
      // 0aa: invokevirtual a/lL.i (La/Fd;)La/MP;
      // 0ad: astore 13
      // 0af: ifnull 0de
      // 0b2: aload 13
      // 0b4: ifnull 0db
      // 0b7: goto 0c4
      // 0ba: ldc2_w -198799294402652815
      // 0bd: lload 2
      // 0be: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/xg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: athrow
      // 0c4: aload 13
      // 0c6: aload 1
      // 0c7: aload 12
      // 0c9: invokeinterface a/MP.x (La/dD;La/Fx;)V 3
      // 0ce: goto 0db
      // 0d1: ldc2_w -198799294402652815
      // 0d4: lload 2
      // 0d5: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/xg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: athrow
      // 0db: iinc 11 1
      // 0de: aload 6
      // 0e0: ifnonnull 087
      // 0e3: ldc2_w -198994740704089039
      // 0e6: lload 2
      // 0e7: invokedynamic O (JJ)Z bsm=a/xg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: ifeq 0fd
      // 0ef: bipush 0
      // 0f0: goto 0fe
      // 0f3: ldc2_w -198799294402652815
      // 0f6: lload 2
      // 0f7: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/xg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: bipush 1
      // 0fe: ldc2_w -198884068285933674
      // 101: lload 2
      // 102: invokedynamic O (ZJJ)V bsm=a/xg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: return
      // try (37 -> 44): 45 a/Pl
      // try (49 -> 53): 54 a/Pl
      // try (79 -> 82): 83 a/Pl
      // try (80 -> 91): 92 a/Pl
      // try (99 -> 105): 105 a/Pl
   }

   private lL U(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      EntityModelSet var4 = V3.p.getEntityModels();

      try {
         if (this.a != null && var4 == this.e) {
            return this.a;
         }
      } catch (Pl var6) {
         throw a<"O">(var6, 2327435278198556672L, var2);
      }

      EquipmentAssetManager var5 = V3.p.getEntityRenderDispatcher().equipmentAssets;
      this.a = lL.K(var4, var5);
      this.e = var4;
      return this.a;
   }

   public static void w(AY[] var0) {
      v = var0;
   }

   public static AY[] H() {
      return v;
   }

   static {
      long var0 = b ^ 58130512199015L;
      a();
      if (a<"O">(-5020645867731374802L, var0) == null) {
         a<"O">(new AY[4], -5020700428392670286L, var0);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 52;
         case 1 -> 53;
         case 2 -> 24;
         case 3 -> 5;
         case 4 -> 1;
         case 5 -> 8;
         case 6 -> 17;
         case 7 -> 16;
         case 8 -> 11;
         case 9 -> 43;
         case 10 -> 54;
         case 11 -> 51;
         case 12 -> 56;
         case 13 -> 32;
         case 14 -> 37;
         case 15 -> 7;
         case 16 -> 20;
         case 17 -> 47;
         case 18 -> 6;
         case 19 -> 40;
         case 20 -> 60;
         case 21 -> 0;
         case 22 -> 62;
         case 23 -> 42;
         case 24 -> 27;
         case 25 -> 57;
         case 26 -> 61;
         case 27 -> 41;
         case 28 -> 4;
         case 29 -> 18;
         case 30 -> 15;
         case 31 -> 58;
         case 32 -> 45;
         case 33 -> 35;
         case 34 -> 49;
         case 35 -> 14;
         case 36 -> 19;
         case 37 -> 21;
         case 38 -> 3;
         case 39 -> 36;
         case 40 -> 50;
         case 41 -> 39;
         case 42 -> 33;
         case 43 -> 46;
         case 44 -> 59;
         case 45 -> 2;
         case 46 -> 25;
         case 47 -> 13;
         case 48 -> 28;
         case 49 -> 63;
         case 50 -> 23;
         case 51 -> 30;
         case 52 -> 22;
         case 53 -> 9;
         case 54 -> 26;
         case 55 -> 12;
         case 56 -> 38;
         case 57 -> 44;
         case 58 -> 29;
         case 59 -> 48;
         case 60 -> 55;
         case 61 -> 34;
         case 62 -> 10;
         default -> 31;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "Z~]?";
      c[1] = boolean.class;
      d[1] = "java/lang/Boolean";
      c[2] = void.class;
      d[2] = "java/lang/Void";
      c[3] = "(x\u0015k";
      c[4] = ",\t.Nw3L";
      c[5] = "P'\\d";
      c[6] = ",\u0002)\u001f0\u001eL";
      c[7] = "\u0001g\u0019+99\nh\bdX7\u0001c\f>";
      c[8] = "'p\u0001\u001df\u0019rh\u0003-Pu5\"\u0013Mh\u001ave\f-";
      c[9] = "Qo\u0011\r4s\u0004w\u0013=3\u001fC=\u0003]:p\u0000z\u001c=r\u007fR~GFu\u007fB<|";
      c[10] = "E.ua@\u0010Dhxh!F\u007f*.mMJOk2;N/Dv hD\u001f\u0005jvk!";
      c[11] = "X\u00029IOrYD4@.2b\u0001c\u001dR<^R>\u0011NM[]oT\u00156\\]\u007f\u0016.";
      c[12] = "q\u007fHewYp9El\u0016&K|\u00121j\u0017w/O=vf";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, xg.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(536845974362738L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(536845974362738L, 0L);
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
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(536845974362738L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 254 && var8 != 'a' && var8 != 253 && var8 != 'G') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'J') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'O') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 254) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'a') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 253) {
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
         throw new RuntimeException("a/xg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
