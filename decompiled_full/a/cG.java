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

public class cG extends cm {
   public final LA C;
   public final LA y;
   public final LA m;
   public final LA q;
   public final HO N;
   public final HO b;
   public final HO G;
   public final HO v;
   public final HO D;
   public final HO E;
   public final HO X;
   public final Lu z;
   public final Lu U;
   private static final long a = odd.MG(MethodHandles.lookup().lookupClass());
   private static final long c;
   private static final Object[] e = new Object[12];
   private static final String[] f = new String[12];

   public cG(Uj param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/cG.a J
      // 03: ldc2_w 120222565040390
      // 06: lxor
      // 07: lstore 3
      // 08: aload 0
      // 09: aload 1
      // 0a: iload 2
      // 0b: invokespecial a/cm.<init> (La/Uj;I)V
      // 0e: aload 0
      // 0f: aload 1
      // 10: getstatic a/cG.c J
      // 13: l2i
      // 14: invokevirtual a/Uj.O (I)La/LA;
      // 17: putfield a/cG.C La/LA;
      // 1a: aload 0
      // 1b: getfield a/cG.C La/LA;
      // 1e: ldc "W"
      // 20: invokevirtual a/LA.M (Ljava/lang/CharSequence;)V
      // 23: aload 0
      // 24: aload 1
      // 25: getstatic a/cG.c J
      // 28: l2i
      // 29: invokevirtual a/Uj.O (I)La/LA;
      // 2c: putfield a/cG.y La/LA;
      // 2f: ldc2_w 6284554326056952537
      // 32: lload 3
      // 33: invokedynamic õ (JJ)[La/AY; bsm=a/cG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: aload 0
      // 39: getfield a/cG.y La/LA;
      // 3c: ldc "A"
      // 3e: invokevirtual a/LA.M (Ljava/lang/CharSequence;)V
      // 41: aload 0
      // 42: aload 1
      // 43: getstatic a/cG.c J
      // 46: l2i
      // 47: invokevirtual a/Uj.O (I)La/LA;
      // 4a: putfield a/cG.m La/LA;
      // 4d: astore 5
      // 4f: aload 0
      // 50: getfield a/cG.m La/LA;
      // 53: ldc "S"
      // 55: invokevirtual a/LA.M (Ljava/lang/CharSequence;)V
      // 58: aload 0
      // 59: aload 1
      // 5a: getstatic a/cG.c J
      // 5d: l2i
      // 5e: invokevirtual a/Uj.O (I)La/LA;
      // 61: putfield a/cG.q La/LA;
      // 64: aload 0
      // 65: getfield a/cG.q La/LA;
      // 68: ldc "D"
      // 6a: invokevirtual a/LA.M (Ljava/lang/CharSequence;)V
      // 6d: aload 0
      // 6e: aload 1
      // 6f: bipush 0
      // 70: invokevirtual a/Uj.u (Z)La/HO;
      // 73: putfield a/cG.N La/HO;
      // 76: aload 0
      // 77: aload 1
      // 78: bipush 0
      // 79: invokevirtual a/Uj.u (Z)La/HO;
      // 7c: putfield a/cG.b La/HO;
      // 7f: aload 0
      // 80: aload 1
      // 81: bipush 0
      // 82: invokevirtual a/Uj.u (Z)La/HO;
      // 85: putfield a/cG.G La/HO;
      // 88: aload 0
      // 89: aload 1
      // 8a: bipush 0
      // 8b: invokevirtual a/Uj.u (Z)La/HO;
      // 8e: putfield a/cG.v La/HO;
      // 91: aload 0
      // 92: aload 1
      // 93: bipush 0
      // 94: invokevirtual a/Uj.u (Z)La/HO;
      // 97: putfield a/cG.D La/HO;
      // 9a: aload 0
      // 9b: aload 1
      // 9c: bipush 0
      // 9d: invokevirtual a/Uj.u (Z)La/HO;
      // a0: putfield a/cG.E La/HO;
      // a3: aload 0
      // a4: aload 1
      // a5: bipush 0
      // a6: invokevirtual a/Uj.u (Z)La/HO;
      // a9: putfield a/cG.X La/HO;
      // ac: aload 0
      // ad: aload 1
      // ae: bipush 0
      // af: invokevirtual a/Uj.d (I)La/Lu;
      // b2: putfield a/cG.z La/Lu;
      // b5: aload 0
      // b6: aload 1
      // b7: bipush 0
      // b8: invokevirtual a/Uj.d (I)La/Lu;
      // bb: putfield a/cG.U La/Lu;
      // be: aload 5
      // c0: ifnonnull f4
      // c3: ldc2_w 6284751553994359022
      // c6: lload 3
      // c7: invokedynamic õ (JJ)Z bsm=a/cG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cc: ifeq ea
      // cf: goto dc
      // d2: ldc2_w 6284668023848782314
      // d5: lload 3
      // d6: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/cG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // db: athrow
      // dc: bipush 0
      // dd: goto eb
      // e0: ldc2_w 6284668023848782314
      // e3: lload 3
      // e4: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/cG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e9: athrow
      // ea: bipush 1
      // eb: ldc2_w 6284581631508811597
      // ee: lload 3
      // ef: invokedynamic õ (ZJJ)V bsm=a/cG.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f4: return
      // try (38 -> 103): 104 a/Pl
      // try (99 -> 110): 110 a/Pl
   }

   static {
      b();
      long var0 = a ^ 96220143242634L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -4939738730830722754L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var7 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      c = var7;
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 24;
         case 1 -> 50;
         case 2 -> 31;
         case 3 -> 53;
         case 4 -> 17;
         case 5 -> 20;
         case 6 -> 42;
         case 7 -> 58;
         case 8 -> 14;
         case 9 -> 34;
         case 10 -> 52;
         case 11 -> 18;
         case 12 -> 5;
         case 13 -> 3;
         case 14 -> 46;
         case 15 -> 37;
         case 16 -> 6;
         case 17 -> 43;
         case 18 -> 7;
         case 19 -> 60;
         case 20 -> 4;
         case 21 -> 44;
         case 22 -> 49;
         case 23 -> 19;
         case 24 -> 28;
         case 25 -> 55;
         case 26 -> 23;
         case 27 -> 57;
         case 28 -> 27;
         case 29 -> 54;
         case 30 -> 38;
         case 31 -> 47;
         case 32 -> 12;
         case 33 -> 36;
         case 34 -> 62;
         case 35 -> 56;
         case 36 -> 25;
         case 37 -> 59;
         case 38 -> 9;
         case 39 -> 2;
         case 40 -> 33;
         case 41 -> 26;
         case 42 -> 45;
         case 43 -> 11;
         case 44 -> 51;
         case 45 -> 48;
         case 46 -> 40;
         case 47 -> 1;
         case 48 -> 32;
         case 49 -> 0;
         case 50 -> 10;
         case 51 -> 21;
         case 52 -> 15;
         case 53 -> 63;
         case 54 -> 8;
         case 55 -> 22;
         case 56 -> 30;
         case 57 -> 16;
         case 58 -> 29;
         case 59 -> 39;
         case 60 -> 13;
         case 61 -> 41;
         case 62 -> 35;
         default -> 61;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      e[0] = "6&\r}";
      e[1] = boolean.class;
      f[1] = "java/lang/Boolean";
      e[2] = void.class;
      f[2] = "java/lang/Void";
      e[3] = "'\u001a)i";
      e[4] = "1]\u001c\u000f";
      e[5] = "g\u0010!\u0003";
      e[6] = "39\f\u001575S";
      e[7] = ":K+\u001dxM1D:R\u0019C:O>\b";
      e[8] = "\u001fg\u0012\u001e(\u007fZfH\u001fA&$#\u0011^&0Gz\u0012\u001d.B";
      e[9] = "\u0013a\u001b}\u0006DUv[M\u00044\u0016!\u001b*\u0012\u000f\u001em\u0002!|\rQr\b6\u0006\rC{\u0006M";
      e[10] = "n\u0013\u0013h\u0004:e\u001d\u001ax4?T\u0016^j\u000fg5A\u0007fPVo\u0010\u000e<\u000578I\u0002c4";
      e[11] = "qk!\u001cP67|a,JFt+!KD}|g8@*";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, cG.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(513453097939632L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(513453097939632L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(513453097939632L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'J' && var8 != 232 && var8 != 195 && var8 != 'D') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 203) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 245) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'J') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 232) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 195) {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/cG" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
