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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class qF extends OB {
   private static final float YL = 16.0F;
   private static final IO YG;
   public final Mk YU = new Mk(this, 0.0F, Kw.H);
   private final me YO = new me();
   private @Nullable Po YP;
   private static final long ab = odd.iH(MethodHandles.lookup().lookupClass());
   private static final String bb;
   private static final Object[] db = new Object[7];
   private static final String[] eb = new String[7];

   @Override
   protected void l(MQ var1, long var2, Po var4) {
      this.YP = var4;
   }

   @Override
   protected void I(float param1, float param2, float param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/qF.ab J
      // 03: ldc2_w 107845707766752
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w -9073303856883016748
      // 0c: lload 5
      // 0e: invokedynamic E (JJ)[La/AY; bsm=a/qF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 7
      // 15: aload 0
      // 16: fload 2
      // 17: aload 7
      // 19: ifnonnull 41
      // 1c: invokestatic java/lang/Float.isFinite (F)Z
      // 1f: ifeq 3f
      // 22: goto 30
      // 25: ldc2_w -9073067764340888760
      // 28: lload 5
      // 2a: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/qF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: fload 2
      // 31: goto 45
      // 34: ldc2_w -9073067764340888760
      // 37: lload 5
      // 39: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/qF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: ldc 16.0
      // 41: fload 1
      // 42: invokestatic java/lang/Math.max (FF)F
      // 45: fload 4
      // 47: aload 7
      // 49: ifnonnull 72
      // 4c: invokestatic java/lang/Float.isFinite (F)Z
      // 4f: ifeq 70
      // 52: goto 60
      // 55: ldc2_w -9073067764340888760
      // 58: lload 5
      // 5a: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/qF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: fload 4
      // 62: goto 76
      // 65: ldc2_w -9073067764340888760
      // 68: lload 5
      // 6a: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/qF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: ldc 16.0
      // 72: fload 3
      // 73: invokestatic java/lang/Math.max (FF)F
      // 76: invokevirtual a/qF.I (FF)V
      // 79: return
      // try (8 -> 14): 15 a/Pl
      // try (12 -> 21): 21 a/Pl
      // try (28 -> 33): 34 a/Pl
      // try (31 -> 40): 40 a/Pl
   }

   @Override
   protected int W() {
      return 0;
   }

   @Override
   public void A(KN param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/qF.ab J
      // 03: ldc2_w 77982457149441
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -6776788448738248651
      // 0b: lload 2
      // 0c: invokedynamic E (JJ)[La/AY; bsm=a/qF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/qF.YP La/Po;
      // 15: astore 5
      // 17: astore 4
      // 19: aload 5
      // 1b: ifnull 89
      // 1e: aload 0
      // 1f: aload 4
      // 21: ifnonnull 5c
      // 24: goto 31
      // 27: ldc2_w -6776554001843631959
      // 2a: lload 2
      // 2b: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/qF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: getfield a/qF.YO La/me;
      // 34: aload 5
      // 36: getstatic a/qF.bb Ljava/lang/String;
      // 39: ldc 16.0
      // 3b: invokevirtual a/me.R (La/Po;Ljava/lang/String;F)Z
      // 3e: ifeq 89
      // 41: goto 4e
      // 44: ldc2_w -6776554001843631959
      // 47: lload 2
      // 48: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/qF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 0
      // 4f: goto 5c
      // 52: ldc2_w -6776554001843631959
      // 55: lload 2
      // 56: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/qF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: getfield a/qF.YO La/me;
      // 5f: aload 1
      // 60: aload 0
      // 61: invokevirtual a/qF.P ()F
      // 64: ldc 16.0
      // 66: fsub
      // 67: fconst_2
      // 68: fdiv
      // 69: aload 0
      // 6a: invokevirtual a/qF.s ()F
      // 6d: ldc 16.0
      // 6f: fsub
      // 70: fconst_2
      // 71: fdiv
      // 72: ldc 16.0
      // 74: ldc 16.0
      // 76: aload 0
      // 77: getfield a/qF.YU La/Mk;
      // 7a: invokevirtual a/Mk.V ()F
      // 7d: fconst_1
      // 7e: aload 5
      // 80: getstatic a/qF.YG La/IO;
      // 83: invokevirtual a/Po.h (La/IO;)La/Is;
      // 86: invokevirtual a/me.u (La/KN;FFFFFFLa/Is;)V
      // 89: return
      // try (11 -> 16): 17 a/Pl
      // try (13 -> 27): 28 a/Pl
      // try (21 -> 33): 34 a/Pl
   }

   static {
      c();
      long var0 = ab ^ 69482326081913L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("ÞÎ;\u0081\u0080?\u0082M".getBytes("ISO-8859-1"));
      String var5 = b(var4).intern();
      byte var10001 = -1;
      bb = var5;
      YG = new IO(c1.p, 1.0F);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (eb[var4] != null) {
         return var4;
      }

      Object var5 = db[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 40;
         case 1 -> 37;
         case 2 -> 20;
         case 3 -> 49;
         case 4 -> 62;
         case 5 -> 53;
         case 6 -> 16;
         case 7 -> 34;
         case 8 -> 0;
         case 9 -> 55;
         case 10 -> 5;
         case 11 -> 24;
         case 12 -> 30;
         case 13 -> 8;
         case 14 -> 18;
         case 15 -> 47;
         case 16 -> 28;
         case 17 -> 46;
         case 18 -> 52;
         case 19 -> 39;
         case 20 -> 19;
         case 21 -> 51;
         case 22 -> 61;
         case 23 -> 6;
         case 24 -> 31;
         case 25 -> 33;
         case 26 -> 50;
         case 27 -> 10;
         case 28 -> 63;
         case 29 -> 60;
         case 30 -> 38;
         case 31 -> 42;
         case 32 -> 57;
         case 33 -> 32;
         case 34 -> 35;
         case 35 -> 2;
         case 36 -> 29;
         case 37 -> 13;
         case 38 -> 41;
         case 39 -> 9;
         case 40 -> 59;
         case 41 -> 15;
         case 42 -> 25;
         case 43 -> 27;
         case 44 -> 23;
         case 45 -> 56;
         case 46 -> 17;
         case 47 -> 44;
         case 48 -> 4;
         case 49 -> 7;
         case 50 -> 43;
         case 51 -> 26;
         case 52 -> 21;
         case 53 -> 45;
         case 54 -> 48;
         case 55 -> 1;
         case 56 -> 14;
         case 57 -> 11;
         case 58 -> 12;
         case 59 -> 36;
         case 60 -> 54;
         case 61 -> 3;
         case 62 -> 22;
         default -> 58;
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

      eb[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      db[0] = "v\"Me";
      db[1] = "c=;e$\u001b\u0003";
      db[2] = "[\u001cir";
      db[3] = "%q\u001cQ";
      db[4] = "Qr\u0013\u0016\u0018nZ}\u0002Yy`Qv\u0006\u0003";
      db[5] = "k+^\u0000\u001a`32@x&\t%lBEFo:lVx";
      db[6] = "\u0002o\u0006k\f{H6Z/1\"8m^z\u00007\u0001mX \bK\u0002j\t!Mr\u0002lS)1";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = db[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(eb[var4], false, qF.class.getClassLoader());
            db[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = db[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = eb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            db[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  db[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(337322711542304L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = db[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = eb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            db[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(337322711542304L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  db[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(337322711542304L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Q' && var8 != 'u' && var8 != 204 && var8 != 206) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)db[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 236) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'E') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)db[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Q') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'u') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 204) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/qF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
