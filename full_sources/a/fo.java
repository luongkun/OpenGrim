package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.AbstractMap.SimpleImmutableEntry;

public class fo {
   private static final float[] I = new float[]{1.0F, 1.0F, 1.0F, 1.0F};
   private static final Deque<float[]> J = new ArrayDeque<>();
   private static AF z = new AF(1.0F, 1.0F, 1.0F, 1.0F);
   private static final long a = odd.Dt(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   public static float[] d() {
      return I;
   }

   public static AF I() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/fo.a J
      // 03: ldc2_w 89628956928603
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w 6994375813712713605
      // 0b: lload 0
      // 0c: invokedynamic ô (JJ)Ljava/lang/String; bsm=a/fo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 2
      // 12: aload 2
      // 13: getstatic a/fo.z La/AF;
      // 16: astore 3
      // 17: ifnonnull e1
      // 1a: aload 3
      // 1b: invokevirtual a/AF.Xg ()F
      // 1e: getstatic a/fo.I [F
      // 21: bipush 0
      // 22: faload
      // 23: fcmpl
      // 24: ifne c1
      // 27: goto 34
      // 2a: ldc2_w 6994586955843120172
      // 2d: lload 0
      // 2e: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/fo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aload 3
      // 35: aload 2
      // 36: ifnonnull e2
      // 39: goto 46
      // 3c: ldc2_w 6994586955843120172
      // 3f: lload 0
      // 40: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/fo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: invokevirtual a/AF.XL ()F
      // 49: getstatic a/fo.I [F
      // 4c: bipush 1
      // 4d: faload
      // 4e: fcmpl
      // 4f: ifne c1
      // 52: goto 5f
      // 55: ldc2_w 6994586955843120172
      // 58: lload 0
      // 59: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/fo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: aload 3
      // 60: aload 2
      // 61: ifnonnull e2
      // 64: goto 71
      // 67: ldc2_w 6994586955843120172
      // 6a: lload 0
      // 6b: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/fo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: athrow
      // 71: invokevirtual a/AF.XJ ()F
      // 74: getstatic a/fo.I [F
      // 77: bipush 2
      // 78: faload
      // 79: fcmpl
      // 7a: ifne c1
      // 7d: goto 8a
      // 80: ldc2_w 6994586955843120172
      // 83: lload 0
      // 84: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/fo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: aload 3
      // 8b: aload 2
      // 8c: ifnonnull e2
      // 8f: goto 9c
      // 92: ldc2_w 6994586955843120172
      // 95: lload 0
      // 96: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/fo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: athrow
      // 9c: invokevirtual a/AF.Xe ()F
      // 9f: getstatic a/fo.I [F
      // a2: bipush 3
      // a3: faload
      // a4: fcmpl
      // a5: ifne c1
      // a8: goto b5
      // ab: ldc2_w 6994586955843120172
      // ae: lload 0
      // af: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/fo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: athrow
      // b5: aload 3
      // b6: areturn
      // b7: ldc2_w 6994586955843120172
      // ba: lload 0
      // bb: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/fo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0: athrow
      // c1: new a/AF
      // c4: dup
      // c5: getstatic a/fo.I [F
      // c8: bipush 0
      // c9: faload
      // ca: getstatic a/fo.I [F
      // cd: bipush 1
      // ce: faload
      // cf: getstatic a/fo.I [F
      // d2: bipush 2
      // d3: faload
      // d4: getstatic a/fo.I [F
      // d7: bipush 3
      // d8: faload
      // d9: invokespecial a/AF.<init> (FFFF)V
      // dc: astore 3
      // dd: aload 3
      // de: putstatic a/fo.z La/AF;
      // e1: aload 3
      // e2: areturn
      // try (11 -> 19): 20 a/Pl
      // try (12 -> 27): 28 a/Pl
      // try (24 -> 38): 39 a/Pl
      // try (32 -> 46): 47 a/Pl
      // try (43 -> 57): 58 a/Pl
      // try (51 -> 65): 66 a/Pl
      // try (62 -> 76): 77 a/Pl
      // try (70 -> 83): 83 a/Pl
   }

   public static float E() {
      return I[3];
   }

   public static void L(float var0, float var1, float var2, float var3) {
      I[0] = var0;
      I[1] = var1;
      I[2] = var2;
      I[3] = var3;
   }

   public static void y(float var0) {
      I[3] = var0;
   }

   public static void t(AF var0) {
      L(var0.Xg(), var0.XL(), var0.XJ(), var0.Xe());
   }

   public static void q(float var0, float var1, float var2, float var3) {
      J.push(new float[]{I[0], I[1], I[2], I[3]});
      L(var0, var1, var2, var3);
   }

   public static void o(float var0) {
      q(1.0F, 1.0F, 1.0F, var0);
   }

   public static void Q() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/fo.a J
      // 03: ldc2_w 121799339650492
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w 7419184490940076130
      // 0b: lload 0
      // 0c: invokedynamic ô (JJ)Ljava/lang/String; bsm=a/fo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 2
      // 12: getstatic a/fo.J Ljava/util/Deque;
      // 15: aload 2
      // 16: ifnonnull 43
      // 19: invokeinterface java/util/Deque.isEmpty ()Z 1
      // 1e: ifne 6b
      // 21: goto 2e
      // 24: ldc2_w 7419395087620123595
      // 27: lload 0
      // 28: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/fo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: getstatic a/fo.J Ljava/util/Deque;
      // 31: invokeinterface java/util/Deque.pop ()Ljava/lang/Object; 1
      // 36: goto 43
      // 39: ldc2_w 7419395087620123595
      // 3c: lload 0
      // 3d: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/fo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: checkcast [F
      // 46: astore 3
      // 47: aload 2
      // 48: getstatic a/fo.I [F
      // 4b: bipush 0
      // 4c: aload 3
      // 4d: bipush 0
      // 4e: faload
      // 4f: fastore
      // 50: getstatic a/fo.I [F
      // 53: bipush 1
      // 54: aload 3
      // 55: bipush 1
      // 56: faload
      // 57: fastore
      // 58: getstatic a/fo.I [F
      // 5b: bipush 2
      // 5c: aload 3
      // 5d: bipush 2
      // 5e: faload
      // 5f: fastore
      // 60: getstatic a/fo.I [F
      // 63: bipush 3
      // 64: aload 3
      // 65: bipush 3
      // 66: faload
      // 67: fastore
      // 68: ifnull 90
      // 6b: getstatic a/fo.I [F
      // 6e: bipush 0
      // 6f: fconst_1
      // 70: fastore
      // 71: getstatic a/fo.I [F
      // 74: bipush 1
      // 75: fconst_1
      // 76: fastore
      // 77: getstatic a/fo.I [F
      // 7a: bipush 2
      // 7b: fconst_1
      // 7c: fastore
      // 7d: getstatic a/fo.I [F
      // 80: bipush 3
      // 81: fconst_1
      // 82: fastore
      // 83: goto 90
      // 86: ldc2_w 7419395087620123595
      // 89: lload 0
      // 8a: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/fo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: return
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 20): 21 a/Pl
      // try (27 -> 69): 70 a/Pl
   }

   public static void g() {
      J.clear();
      I[0] = 1.0F;
      I[1] = 1.0F;
      I[2] = 1.0F;
      I[3] = 1.0F;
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
         case 0 -> 52;
         case 1 -> 31;
         case 2 -> 39;
         case 3 -> 15;
         case 4 -> 29;
         case 5 -> 48;
         case 6 -> 1;
         case 7 -> 14;
         case 8 -> 42;
         case 9 -> 17;
         case 10 -> 58;
         case 11 -> 49;
         case 12 -> 26;
         case 13 -> 6;
         case 14 -> 62;
         case 15 -> 21;
         case 16 -> 24;
         case 17 -> 57;
         case 18 -> 61;
         case 19 -> 55;
         case 20 -> 16;
         case 21 -> 40;
         case 22 -> 34;
         case 23 -> 44;
         case 24 -> 8;
         case 25 -> 45;
         case 26 -> 12;
         case 27 -> 25;
         case 28 -> 36;
         case 29 -> 33;
         case 30 -> 56;
         case 31 -> 63;
         case 32 -> 38;
         case 33 -> 54;
         case 34 -> 20;
         case 35 -> 46;
         case 36 -> 47;
         case 37 -> 43;
         case 38 -> 10;
         case 39 -> 2;
         case 40 -> 32;
         case 41 -> 51;
         case 42 -> 4;
         case 43 -> 19;
         case 44 -> 5;
         case 45 -> 23;
         case 46 -> 60;
         case 47 -> 37;
         case 48 -> 30;
         case 49 -> 59;
         case 50 -> 18;
         case 51 -> 11;
         case 52 -> 50;
         case 53 -> 53;
         case 54 -> 13;
         case 55 -> 7;
         case 56 -> 9;
         case 57 -> 41;
         case 58 -> 22;
         case 59 -> 28;
         case 60 -> 3;
         case 61 -> 0;
         case 62 -> 35;
         default -> 27;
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
      b[0] = "^\u007fEZ";
      b[1] = ">d\u001e\u001d";
      b[2] = "otI\u0004";
      b[3] = "=91D=\u001466 \u000b@\f%1)B";
      b[4] = "=\u0019T\u001byG6\u0016ET\u0018I=\u001dA\u000e";
      b[5] = "9G~_=F=\u001fa\u001aD\u001c\u0000\u001e<Q!\u0016n\u00191]%|";
      b[6] = "nu\u0001P3Ay7@\"b->#C\u001a7]c8\\]\u000b\u0014l0\u0003\u001e{Iw/D\"";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, fo.class.getClassLoader());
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
            var12 = b(315733347283641L, 0L);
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
            var23 = b(315733347283641L, 0L);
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
            var23 = b(315733347283641L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'C' && var8 != 239 && var8 != 'R' && var8 != 251) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 250) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 244) {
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
            } else if (var8 == 'R') {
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
         throw new RuntimeException("a/fo" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
