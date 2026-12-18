package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

class H0 {
   private final BK G = new BK();
   private final List<SI> C = new ArrayList<>();
   private boolean o;
   private boolean Y;
   private static final long a = odd.ep(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[8];
   private static final String[] d = new String[8];

   private H0() {
   }

   private boolean P(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast java/lang/Boolean
      // 11: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 14: istore 5
      // 16: pop
      // 17: getstatic a/H0.a J
      // 1a: lload 2
      // 1b: lxor
      // 1c: lstore 2
      // 1d: ldc2_w -998993998961077535
      // 20: lload 2
      // 21: invokedynamic î (JJ)I bsm=a/H0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: istore 6
      // 28: aload 0
      // 29: iload 6
      // 2b: ifne 4f
      // 2e: getfield a/H0.Y Z
      // 31: ifeq 9b
      // 34: goto 41
      // 37: ldc2_w -999057897035790446
      // 3a: lload 2
      // 3b: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/H0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: aload 0
      // 42: goto 4f
      // 45: ldc2_w -999057897035790446
      // 48: lload 2
      // 49: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/H0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: iload 6
      // 51: ifne 77
      // 54: getfield a/H0.o Z
      // 57: iload 5
      // 59: if_icmpne 9b
      // 5c: goto 69
      // 5f: ldc2_w -999057897035790446
      // 62: lload 2
      // 63: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/H0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: aload 0
      // 6a: goto 77
      // 6d: ldc2_w -999057897035790446
      // 70: lload 2
      // 71: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/H0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: getfield a/H0.C Ljava/util/List;
      // 7a: aload 1
      // 7b: bipush 0
      // 7c: aaload
      // 7d: invokeinterface java/util/List.equals (Ljava/lang/Object;)Z 2
      // 82: iload 6
      // 84: ifne 98
      // 87: ifeq 9b
      // 8a: goto 97
      // 8d: ldc2_w -999057897035790446
      // 90: lload 2
      // 91: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/H0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: athrow
      // 97: bipush 1
      // 98: goto 9c
      // 9b: bipush 0
      // 9c: ireturn
      // try (22 -> 27): 28 a/Pl
      // try (25 -> 33): 34 a/Pl
      // try (38 -> 43): 44 a/Pl
      // try (40 -> 49): 50 a/Pl
      // try (54 -> 62): 63 a/Pl
   }

   private void g(Object[] var1) {
      boolean var3 = (Boolean)var1[1];
      float var2 = (Float)var1[3];
      long var4 = (Long)var1[2];
      List var6 = (List)var1[0];
      var4 = a ^ var4;
      long var10001 = var4 ^ 58781574823216L;
      int var7 = (int)((var4 ^ 58781574823216L) >>> 48);
      int var8 = (int)((var4 ^ 58781574823216L) << 16 >>> 32);
      int var9 = (int)(var10001 << 48 >>> 48);
      this.C.clear();
      this.C.addAll(var6);
      this.o = var3;
      this.Y = (boolean)((int)b);
      this.G.y(H0::lambda$take$0, var3);
   }

   private static void lambda$take$0(char var0, int var1, List var2, float var3, int var4) {
      long var5 = ((long)var0 << 48 | (long)var1 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ a;
      long var7 = var5 ^ 80090776811954L;
      NW.X(H0::lambda$take$1);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static void lambda$take$1(long var0, List var2, float var3) {
      var0 = a ^ var0;
      int var10000 = a<"î">(1292063083611444498L, var0);
      nl var5 = new nl(Hm.s());
      Iterator var6 = var2.iterator();
      int var4 = var10000;

      label40:
      while (var6.hasNext()) {
         SI var7 = (SI)var6.next();
         if (0L > var0) {
            try {
               if (var4 != 0) {
                  continue;
               }
            } catch (Pl var10) {
               throw a<"î">(var10, 1292246500622853214L, var0);
            }

            if (var0 > 1L) {
               break;
            }
         }

         do {
            try {
               if (var4 == 0) {
                  return;
               }

               var5.u(NW.A(su.b(var7), var3));
            } catch (Pl var9) {
               throw a<"î">(var9, 1292246500622853214L, var0);
            }

            try {
               if (var4 != 0) {
                  continue label40;
               }
            } catch (Pl var8) {
               throw a<"î">(var8, 1292246500622853214L, var0);
            }
         } while (var0 <= 1L);
         break;
      }

      var5.g();
   }

   static {
      a();
      long var0 = a ^ 34703447174354L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 4547052709784059651L;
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
      b = var7;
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
         case 0 -> 35;
         case 1 -> 61;
         case 2 -> 51;
         case 3 -> 13;
         case 4 -> 39;
         case 5 -> 54;
         case 6 -> 49;
         case 7 -> 29;
         case 8 -> 43;
         case 9 -> 55;
         case 10 -> 14;
         case 11 -> 56;
         case 12 -> 22;
         case 13 -> 17;
         case 14 -> 16;
         case 15 -> 2;
         case 16 -> 12;
         case 17 -> 3;
         case 18 -> 19;
         case 19 -> 59;
         case 20 -> 7;
         case 21 -> 41;
         case 22 -> 5;
         case 23 -> 36;
         case 24 -> 4;
         case 25 -> 1;
         case 26 -> 6;
         case 27 -> 27;
         case 28 -> 15;
         case 29 -> 0;
         case 30 -> 48;
         case 31 -> 45;
         case 32 -> 30;
         case 33 -> 62;
         case 34 -> 42;
         case 35 -> 60;
         case 36 -> 52;
         case 37 -> 26;
         case 38 -> 57;
         case 39 -> 46;
         case 40 -> 63;
         case 41 -> 50;
         case 42 -> 34;
         case 43 -> 23;
         case 44 -> 32;
         case 45 -> 28;
         case 46 -> 53;
         case 47 -> 25;
         case 48 -> 11;
         case 49 -> 58;
         case 50 -> 8;
         case 51 -> 37;
         case 52 -> 33;
         case 53 -> 10;
         case 54 -> 20;
         case 55 -> 44;
         case 56 -> 21;
         case 57 -> 47;
         case 58 -> 31;
         case 59 -> 38;
         case 60 -> 18;
         case 61 -> 40;
         case 62 -> 9;
         default -> 24;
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
      c[0] = "\u000b#\u00196";
      c[1] = int.class;
      d[1] = "java/lang/Integer";
      c[2] = "tRm\u0013";
      c[3] = "H\u0015zq";
      c[4] = "N\u001d%\fV\u000bE\u00124C7\u0005N\u00190\u0019";
      c[5] = "]01\u0019<\u000f\u000bg`xUp\u00026%\u0019g\u0012B:<\u0007\f";
      c[6] = "\u000b=^2/o]j\u000fSo\u0010T;J2tr\u00147S,\u001f";
      c[7] = "*\u0019\t}3\u007f)O\u0016\"Kh\u0013L\u0004qs\u007frN[t5\u0001)\u0014\f#5`+K\teK";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, H0.class.getClassLoader());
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
            var12 = b(293272996550042L, 0L);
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
            var23 = b(293272996550042L, 0L);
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
            var23 = b(293272996550042L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'z' && var8 != 'R' && var8 != 210 && var8 != 237) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Q') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 238) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'R') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 210) {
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
         throw new RuntimeException("a/H0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
