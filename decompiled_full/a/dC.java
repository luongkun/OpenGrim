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

public class dC {
   private ls j;
   private CJy w;
   private CJy C;
   private static final long a = odd.Sp(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final Object[] c = new Object[7];
   private static final String[] d = new String[7];

   public dC() {
      long var1 = a ^ 94832021645347L;
      long var3 = var1 ^ 49111159936326L;
      super();
      this.j = ls.G(1.0, 1.0);
      ls var10001 = this.j;
      Object[] var10005 = new Object[]{null, null, true};
      var10005[1] = var3;
      var10005[0] = var10001;
      this.w = y(var10005);
      var10001 = this.j;
      var10005 = new Object[]{null, null, false};
      var10005[1] = var3;
      var10005[0] = var10001;
      this.C = y(var10005);
   }

   public ls A(double param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/dC.a J
      // 03: ldc2_w 104784931035846
      // 06: lxor
      // 07: lstore 5
      // 09: lload 5
      // 0b: dup2
      // 0c: ldc2_w 41611746551715
      // 0f: lxor
      // 10: lstore 7
      // 12: pop2
      // 13: ldc2_w -4456783653966289727
      // 16: lload 5
      // 18: invokedynamic Î (JJ)I bsm=a/dC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: aload 0
      // 1e: getfield a/dC.j La/ls;
      // 21: astore 10
      // 23: istore 9
      // 25: aload 10
      // 27: invokevirtual a/ls.Y ()D
      // 2a: iload 9
      // 2c: ifeq 7c
      // 2f: dload 1
      // 30: dcmpl
      // 31: ifne 7b
      // 34: goto 42
      // 37: ldc2_w -4456667791526069260
      // 3a: lload 5
      // 3c: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/dC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 10
      // 44: invokevirtual a/ls.U ()D
      // 47: iload 9
      // 49: ifeq 7c
      // 4c: goto 5a
      // 4f: ldc2_w -4456667791526069260
      // 52: lload 5
      // 54: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/dC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: dload 3
      // 5b: dcmpl
      // 5c: ifne 7b
      // 5f: goto 6d
      // 62: ldc2_w -4456667791526069260
      // 65: lload 5
      // 67: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/dC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: aload 10
      // 6f: areturn
      // 70: ldc2_w -4456667791526069260
      // 73: lload 5
      // 75: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/dC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: dload 1
      // 7c: dload 3
      // 7d: invokestatic a/ls.G (DD)La/ls;
      // 80: astore 10
      // 82: aload 0
      // 83: aload 10
      // 85: putfield a/dC.j La/ls;
      // 88: aload 0
      // 89: aload 10
      // 8b: lload 7
      // 8d: bipush 1
      // 8e: bipush 3
      // 8f: anewarray 4
      // 92: dup_x1
      // 93: swap
      // 94: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 97: bipush 2
      // 98: swap
      // 99: aastore
      // 9a: dup_x2
      // 9b: dup_x2
      // 9c: pop
      // 9d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a0: bipush 1
      // a1: swap
      // a2: aastore
      // a3: dup_x1
      // a4: swap
      // a5: bipush 0
      // a6: swap
      // a7: aastore
      // a8: invokestatic a/dC.y ([Ljava/lang/Object;)La/CJy;
      // ab: putfield a/dC.w La/CJy;
      // ae: aload 0
      // af: aload 10
      // b1: lload 7
      // b3: bipush 0
      // b4: bipush 3
      // b5: anewarray 4
      // b8: dup_x1
      // b9: swap
      // ba: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // bd: bipush 2
      // be: swap
      // bf: aastore
      // c0: dup_x2
      // c1: dup_x2
      // c2: pop
      // c3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c6: bipush 1
      // c7: swap
      // c8: aastore
      // c9: dup_x1
      // ca: swap
      // cb: bipush 0
      // cc: swap
      // cd: aastore
      // ce: invokestatic a/dC.y ([Ljava/lang/Object;)La/CJy;
      // d1: putfield a/dC.C La/CJy;
      // d4: aload 10
      // d6: areturn
      // try (17 -> 24): 25 a/Pl
      // try (21 -> 33): 34 a/Pl
      // try (29 -> 41): 42 a/Pl
      // try (38 -> 48): 48 a/Pl
   }

   public CJy z(boolean var1) {
      try {
         if (var1) {
            return this.w;
         }
      } catch (Pl var2) {
         throw a(var2);
      }

      return this.C;
   }

   private static CJy y(Object[] var0) {
      long var1 = (Long)var0[1];
      var1 = a ^ var1;
      return CJy.r(b, null, DV.g, new oL((ls)var0[0], (Boolean)var0[2]));
   }

   static {
      a();
      long var0 = a ^ 134077315449167L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("\u0006\u0007Ä\"\u0080¨é¸;½ÙW\u0007FùZ".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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
         case 0 -> 44;
         case 1 -> 46;
         case 2 -> 54;
         case 3 -> 20;
         case 4 -> 60;
         case 5 -> 56;
         case 6 -> 32;
         case 7 -> 63;
         case 8 -> 18;
         case 9 -> 39;
         case 10 -> 43;
         case 11 -> 21;
         case 12 -> 35;
         case 13 -> 6;
         case 14 -> 61;
         case 15 -> 26;
         case 16 -> 24;
         case 17 -> 2;
         case 18 -> 15;
         case 19 -> 17;
         case 20 -> 19;
         case 21 -> 28;
         case 22 -> 51;
         case 23 -> 22;
         case 24 -> 0;
         case 25 -> 31;
         case 26 -> 57;
         case 27 -> 7;
         case 28 -> 41;
         case 29 -> 5;
         case 30 -> 16;
         case 31 -> 34;
         case 32 -> 13;
         case 33 -> 40;
         case 34 -> 25;
         case 35 -> 52;
         case 36 -> 58;
         case 37 -> 59;
         case 38 -> 3;
         case 39 -> 47;
         case 40 -> 4;
         case 41 -> 53;
         case 42 -> 14;
         case 43 -> 45;
         case 44 -> 30;
         case 45 -> 55;
         case 46 -> 48;
         case 47 -> 42;
         case 48 -> 37;
         case 49 -> 10;
         case 50 -> 49;
         case 51 -> 38;
         case 52 -> 23;
         case 53 -> 50;
         case 54 -> 12;
         case 55 -> 11;
         case 56 -> 33;
         case 57 -> 27;
         case 58 -> 29;
         case 59 -> 1;
         case 60 -> 9;
         case 61 -> 62;
         case 62 -> 8;
         default -> 36;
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
      c[0] = "\\H<F";
      c[1] = int.class;
      d[1] = "java/lang/Integer";
      c[2] = "b7\u001bd";
      c[3] = "7/*)";
      c[4] = "JXe;9&AWttX(J\\p.";
      c[5] = "p\u0018gvB>tW!\u0007o[8\u001d9:Mkz\u0014#\u0007";
      c[6] = "f\u0014wP/\u0018nQ!\u001bAH_RhQ?]?\u0002~N!!e\u0010kT=A5\u0006tJA";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, dC.class.getClassLoader());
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
            var12 = b(331695578142303L, 0L);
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
            var23 = b(331695578142303L, 0L);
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
            var23 = b(331695578142303L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 231 && var8 != 255 && var8 != 'D' && var8 != 246) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 220) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 206) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 231) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 255) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'D') {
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
         throw new RuntimeException("a/dC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
