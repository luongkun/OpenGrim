package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

class bw implements Iterator<wX> {
   private final wg P;
   private int N;
   final int val$end;
   final int val$width;
   final int val$height;
   final int val$minX;
   final int val$minY;
   final int val$minZ;
   private static final long a = odd.tb(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[13];
   private static final String[] f = new String[13];

   bw(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.val$end = var1;
      this.val$width = var2;
      this.val$height = var3;
      this.val$minX = var4;
      this.val$minY = var5;
      this.val$minZ = var6;
      this.P = new wg();
   }

   @Override
   public boolean hasNext() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bw.a J
      // 03: ldc2_w 26613714418066
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -355396342830226955
      // 0b: lload 1
      // 0c: invokedynamic ö (JJ)[La/AY; bsm=a/bw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: getfield a/bw.N I
      // 16: aload 3
      // 17: ifnonnull 3c
      // 1a: aload 0
      // 1b: getfield a/bw.val$end I
      // 1e: if_icmpeq 3f
      // 21: goto 2e
      // 24: ldc2_w -355274711834006254
      // 27: lload 1
      // 28: invokedynamic ö (Ljava/lang/Object;JJ)Ljava/util/NoSuchElementException; bsm=a/bw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: bipush 1
      // 2f: goto 3c
      // 32: ldc2_w -355274711834006254
      // 35: lload 1
      // 36: invokedynamic ö (Ljava/lang/Object;JJ)Ljava/util/NoSuchElementException; bsm=a/bw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: goto 40
      // 3f: bipush 0
      // 40: ireturn
      // try (8 -> 15): 16 java/util/NoSuchElementException
      // try (12 -> 21): 22 java/util/NoSuchElementException
   }

   public wX R() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/bw.a J
      // 03: ldc2_w 113934947690220
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2625351481742229131
      // 0b: lload 1
      // 0c: invokedynamic ö (JJ)[La/AY; bsm=a/bw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: getfield a/bw.N I
      // 16: aload 0
      // 17: aload 3
      // 18: ifnonnull 69
      // 1b: getfield a/bw.val$end I
      // 1e: if_icmpne 64
      // 21: goto 2e
      // 24: ldc2_w 2625510775835308652
      // 27: lload 1
      // 28: invokedynamic ö (Ljava/lang/Object;JJ)Ljava/util/NoSuchElementException; bsm=a/bw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: new java/util/NoSuchElementException
      // 31: dup
      // 32: aload 0
      // 33: getfield a/bw.val$end I
      // 36: sipush 4909
      // 39: ldc2_w 7671025251488348746
      // 3c: lload 1
      // 3d: lxor
      // 3e: invokedynamic s (IJ)Ljava/lang/String; bsm=a/bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: swap
      // 44: sipush 19699
      // 47: ldc2_w 7689801134939170197
      // 4a: lload 1
      // 4b: lxor
      // 4c: invokedynamic s (IJ)Ljava/lang/String; bsm=a/bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 56: invokespecial java/util/NoSuchElementException.<init> (Ljava/lang/String;)V
      // 59: athrow
      // 5a: ldc2_w 2625510775835308652
      // 5d: lload 1
      // 5e: invokedynamic ö (Ljava/lang/Object;JJ)Ljava/util/NoSuchElementException; bsm=a/bw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: aload 0
      // 65: getfield a/bw.N I
      // 68: aload 0
      // 69: getfield a/bw.val$width I
      // 6c: irem
      // 6d: istore 4
      // 6f: aload 0
      // 70: getfield a/bw.N I
      // 73: aload 0
      // 74: getfield a/bw.val$width I
      // 77: idiv
      // 78: istore 5
      // 7a: iload 5
      // 7c: aload 0
      // 7d: getfield a/bw.val$height I
      // 80: irem
      // 81: istore 6
      // 83: iload 5
      // 85: aload 0
      // 86: getfield a/bw.val$height I
      // 89: idiv
      // 8a: istore 7
      // 8c: aload 0
      // 8d: dup
      // 8e: getfield a/bw.N I
      // 91: bipush 1
      // 92: iadd
      // 93: putfield a/bw.N I
      // 96: aload 0
      // 97: getfield a/bw.P La/wg;
      // 9a: aload 0
      // 9b: getfield a/bw.val$minX I
      // 9e: iload 4
      // a0: iadd
      // a1: aload 0
      // a2: getfield a/bw.val$minY I
      // a5: iload 6
      // a7: iadd
      // a8: aload 0
      // a9: getfield a/bw.val$minZ I
      // ac: iload 7
      // ae: iadd
      // af: invokevirtual a/wg.n (III)La/wg;
      // b2: ldc2_w 2625128988464782300
      // b5: lload 1
      // b6: invokedynamic ö (JJ)Z bsm=a/bw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: ifeq d8
      // be: bipush 2
      // bf: anewarray 129
      // c2: ldc2_w 2625584554140727623
      // c5: lload 1
      // c6: invokedynamic ö (Ljava/lang/Object;JJ)V bsm=a/bw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb: goto d8
      // ce: ldc2_w 2625510775835308652
      // d1: lload 1
      // d2: invokedynamic ö (Ljava/lang/Object;JJ)Ljava/util/NoSuchElementException; bsm=a/bw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d7: athrow
      // d8: areturn
      // try (8 -> 15): 16 java/util/NoSuchElementException
      // try (13 -> 38): 38 java/util/NoSuchElementException
      // try (64 -> 94): 95 java/util/NoSuchElementException
   }

   static {
      a();
      long var0 = a ^ 11625696621596L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "æC&ÖK\nûv\u008f\u0085\u008f\u009aw;DN(~ô\u0099#Õ\u0012£F\u008e\u008aTu\u000b_ê&/\u009dªô\u000e\u00068Ø[ÀÅìÊ}q½CpîN¼9Ø\u0085";
      int var8 = "æC&ÖK\nûv\u008f\u0085\u008f\u009aw;DN(~ô\u0099#Õ\u0012£F\u008e\u008aTu\u000b_ê&/\u009dªô\u000e\u00068Ø[ÀÅìÊ}q½CpîN¼9Ø\u0085".length();
      char var5 = 16;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new ConcurrentHashMap();
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static NoSuchElementException a(NoSuchElementException var0) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 3338;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/bw", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = c.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String a(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/bw" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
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
         case 0 -> 43;
         case 1 -> 19;
         case 2 -> 14;
         case 3 -> 13;
         case 4 -> 29;
         case 5 -> 11;
         case 6 -> 18;
         case 7 -> 3;
         case 8 -> 6;
         case 9 -> 4;
         case 10 -> 55;
         case 11 -> 36;
         case 12 -> 5;
         case 13 -> 45;
         case 14 -> 56;
         case 15 -> 52;
         case 16 -> 61;
         case 17 -> 63;
         case 18 -> 49;
         case 19 -> 47;
         case 20 -> 10;
         case 21 -> 16;
         case 22 -> 39;
         case 23 -> 24;
         case 24 -> 51;
         case 25 -> 17;
         case 26 -> 0;
         case 27 -> 44;
         case 28 -> 12;
         case 29 -> 27;
         case 30 -> 35;
         case 31 -> 15;
         case 32 -> 37;
         case 33 -> 22;
         case 34 -> 26;
         case 35 -> 59;
         case 36 -> 53;
         case 37 -> 9;
         case 38 -> 21;
         case 39 -> 60;
         case 40 -> 7;
         case 41 -> 42;
         case 42 -> 58;
         case 43 -> 25;
         case 44 -> 40;
         case 45 -> 46;
         case 46 -> 30;
         case 47 -> 28;
         case 48 -> 8;
         case 49 -> 20;
         case 50 -> 33;
         case 51 -> 48;
         case 52 -> 31;
         case 53 -> 50;
         case 54 -> 23;
         case 55 -> 54;
         case 56 -> 57;
         case 57 -> 2;
         case 58 -> 41;
         case 59 -> 32;
         case 60 -> 1;
         case 61 -> 62;
         case 62 -> 34;
         default -> 38;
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

   private static void a() {
      e[0] = "I\u0002Pt";
      e[1] = boolean.class;
      f[1] = "java/lang/Boolean";
      e[2] = "\f|\u00077";
      e[3] = "PKb\u0015\u0016\u00120";
      e[4] = "\u0001U?fWia";
      e[5] = void.class;
      f[5] = "java/lang/Void";
      e[6] = "*y,}";
      e[7] = "\u001f\u001f&\u0001B1\u0001\u0017<N\"+&\u000b3\b)(\u0010\u00135\u000e\u0018\u0001\r\u001d5\u0010\u0018-\u001a\u0010";
      e[8] = "\u0015K+!k2\u001eD:n\n<\u0015O>4";
      e[9] = "\u00021RCw/Cn_F\u0012=;e@Uk;YeR\u0003jC";
      e[10] = "\u001dn\u00045Hq\\1\t0-m$:\u0016#TeF:\u0004uU\u001d\u001ff\u001b+Ky\u001ao\u0016%-";
      e[11] = "?\u0014\u00136l\u000e8\fVm\u001d\u000b\u0003P\u00177x\u00063\u0000Ur~b?\u0013TnyRoQ\u0011h\u001d";
      e[12] = "?t)x{Ec%p@#uw'p&,\u0004ad}@";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, bw.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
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
            var12 = b(585298229782633L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(585298229782633L, 0L);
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
            var23 = b(585298229782633L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 200 && var8 != 203 && var8 != 'Y' && var8 != 'Q') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'G') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 246) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 200) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 203) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Y') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/bw" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
