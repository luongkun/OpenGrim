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

public class Pe {
   private final U_ i;
   private final Uj P;
   private final vZ w;
   private boolean Q;
   private static AY[] G;
   private static final long a = odd.MX(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[23];
   private static final String[] d = new String[23];

   Pe(U_ var1, Uj var2, vZ var3) {
      this.i = var1;
      this.P = var2;
      this.w = var3;
   }

   public Uj e() {
      return this.P;
   }

   public vZ E() {
      return this.w;
   }

   public void v() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Pe.a J
      // 03: ldc2_w 45043084894032
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 113491424219016
      // 0d: lxor
      // 0e: dup2
      // 0f: bipush 32
      // 11: lushr
      // 12: l2i
      // 13: istore 3
      // 14: dup2
      // 15: bipush 32
      // 17: lshl
      // 18: bipush 48
      // 1a: lushr
      // 1b: l2i
      // 1c: istore 4
      // 1e: dup2
      // 1f: bipush 48
      // 21: lshl
      // 22: bipush 48
      // 24: lushr
      // 25: l2i
      // 26: istore 5
      // 28: pop2
      // 29: pop2
      // 2a: ldc2_w 7152907183212363610
      // 2d: lload 1
      // 2e: invokedynamic z (JJ)[La/AY; bsm=a/Pe.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: astore 6
      // 35: aload 0
      // 36: getfield a/Pe.i La/U_;
      // 39: aload 6
      // 3b: ifnonnull 8f
      // 3e: iload 3
      // 3f: iload 4
      // 41: i2s
      // 42: iload 5
      // 44: i2s
      // 45: bipush 3
      // 46: anewarray 4
      // 49: dup_x1
      // 4a: swap
      // 4b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4e: bipush 2
      // 4f: swap
      // 50: aastore
      // 51: dup_x1
      // 52: swap
      // 53: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 56: bipush 1
      // 57: swap
      // 58: aastore
      // 59: dup_x1
      // 5a: swap
      // 5b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5e: bipush 0
      // 5f: swap
      // 60: aastore
      // 61: ldc2_w 7152535496380147290
      // 64: lload 1
      // 65: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Pe.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: aload 0
      // 6b: getfield a/Pe.Q Z
      // 6e: ifne a1
      // 71: goto 7e
      // 74: ldc2_w 7153357112019352368
      // 77: lload 1
      // 78: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/Pe.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: athrow
      // 7e: aload 0
      // 7f: getfield a/Pe.i La/U_;
      // 82: goto 8f
      // 85: ldc2_w 7153357112019352368
      // 88: lload 1
      // 89: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/Pe.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: athrow
      // 8f: ldc2_w 7153165882845541997
      // 92: lload 1
      // 93: invokedynamic y (Ljava/lang/Object;JJ)La/yT; bsm=a/Pe.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: ldc2_w 7152486479692448544
      // 9b: lload 1
      // 9c: invokedynamic y (Ljava/lang/Object;JJ)V bsm=a/Pe.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: return
      // try (33 -> 68): 69 a/Pl
      // try (37 -> 75): 76 a/Pl
   }

   public A1 e() {
      long var1 = a ^ 70767436277492L;
      return a<"y">(this.i, -2674594344143634491L, var1);
   }

   public void G() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Pe.a J
      // 03: ldc2_w 128920824215512
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 64388387825408
      // 0d: lxor
      // 0e: dup2
      // 0f: bipush 32
      // 11: lushr
      // 12: l2i
      // 13: istore 3
      // 14: dup2
      // 15: bipush 32
      // 17: lshl
      // 18: bipush 48
      // 1a: lushr
      // 1b: l2i
      // 1c: istore 4
      // 1e: dup2
      // 1f: bipush 48
      // 21: lshl
      // 22: bipush 48
      // 24: lushr
      // 25: l2i
      // 26: istore 5
      // 28: pop2
      // 29: pop2
      // 2a: ldc2_w 850167235510736850
      // 2d: lload 1
      // 2e: invokedynamic z (JJ)[La/AY; bsm=a/Pe.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: astore 6
      // 35: aload 6
      // 37: aload 0
      // 38: getfield a/Pe.i La/U_;
      // 3b: iload 3
      // 3c: iload 4
      // 3e: i2s
      // 3f: iload 5
      // 41: i2s
      // 42: bipush 3
      // 43: anewarray 4
      // 46: dup_x1
      // 47: swap
      // 48: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4b: bipush 2
      // 4c: swap
      // 4d: aastore
      // 4e: dup_x1
      // 4f: swap
      // 50: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 53: bipush 1
      // 54: swap
      // 55: aastore
      // 56: dup_x1
      // 57: swap
      // 58: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5b: bipush 0
      // 5c: swap
      // 5d: aastore
      // 5e: ldc2_w 849690030680116946
      // 61: lload 1
      // 62: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Pe.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: ifnonnull c2
      // 6a: aload 0
      // 6b: getfield a/Pe.Q Z
      // 6e: ifeq 89
      // 71: goto 7e
      // 74: ldc2_w 850487445912818616
      // 77: lload 1
      // 78: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/Pe.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: athrow
      // 7e: return
      // 7f: ldc2_w 850487445912818616
      // 82: lload 1
      // 83: invokedynamic z (Ljava/lang/Object;JJ)La/Pl; bsm=a/Pe.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: athrow
      // 89: aload 0
      // 8a: getfield a/Pe.P La/Uj;
      // 8d: ldc2_w 850403417110351463
      // 90: lload 1
      // 91: invokedynamic y (Ljava/lang/Object;JJ)V bsm=a/Pe.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: aload 0
      // 97: getstatic a/Pe.b J
      // 9a: l2i
      // 9b: putfield a/Pe.Q Z
      // 9e: aload 0
      // 9f: getfield a/Pe.w La/vZ;
      // a2: ldc2_w 850324288298644492
      // a5: lload 1
      // a6: invokedynamic y (Ljava/lang/Object;JJ)V bsm=a/Pe.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: aload 0
      // ac: getfield a/Pe.i La/U_;
      // af: aload 0
      // b0: bipush 1
      // b1: anewarray 4
      // b4: dup_x1
      // b5: swap
      // b6: bipush 0
      // b7: swap
      // b8: aastore
      // b9: ldc2_w 849529400863941275
      // bc: lload 1
      // bd: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Pe.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2: goto e1
      // c5: astore 7
      // c7: aload 0
      // c8: getfield a/Pe.i La/U_;
      // cb: aload 0
      // cc: bipush 1
      // cd: anewarray 4
      // d0: dup_x1
      // d1: swap
      // d2: bipush 0
      // d3: swap
      // d4: aastore
      // d5: ldc2_w 849529400863941275
      // d8: lload 1
      // d9: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Pe.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // de: aload 7
      // e0: athrow
      // e1: return
      // try (65 -> 74): 74 a/Pl
      // try (33 -> 68): 69 a/Pl
      // try (87 -> 92): 106 null
   }

   public boolean r() {
      return this.Q;
   }

   public static void f(AY[] var0) {
      G = var0;
   }

   public static AY[] d() {
      return G;
   }

   static {
      long var5 = a ^ 48454608179838L;
      a();
      if (a<"z">(3344555808616624756L, var5) != null) {
         a<"z">(new AY[2], 3344618828267475233L, var5);
      }

      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -8342742692425050662L;
      byte[] var4 = var0.doFinal(
         new byte[]{
            (byte)(var2 >>> 56),
            (byte)(var2 >>> 48),
            (byte)(var2 >>> 40),
            (byte)(var2 >>> 32),
            (byte)(var2 >>> 24),
            (byte)(var2 >>> 16),
            (byte)(var2 >>> 8),
            (byte)var2
         }
      );
      long var7 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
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
         case 0 -> 2;
         case 1 -> 11;
         case 2 -> 17;
         case 3 -> 25;
         case 4 -> 54;
         case 5 -> 55;
         case 6 -> 3;
         case 7 -> 21;
         case 8 -> 22;
         case 9 -> 38;
         case 10 -> 49;
         case 11 -> 31;
         case 12 -> 47;
         case 13 -> 61;
         case 14 -> 62;
         case 15 -> 18;
         case 16 -> 23;
         case 17 -> 29;
         case 18 -> 39;
         case 19 -> 12;
         case 20 -> 51;
         case 21 -> 14;
         case 22 -> 40;
         case 23 -> 42;
         case 24 -> 52;
         case 25 -> 50;
         case 26 -> 9;
         case 27 -> 33;
         case 28 -> 6;
         case 29 -> 15;
         case 30 -> 53;
         case 31 -> 37;
         case 32 -> 0;
         case 33 -> 48;
         case 34 -> 13;
         case 35 -> 45;
         case 36 -> 4;
         case 37 -> 8;
         case 38 -> 63;
         case 39 -> 46;
         case 40 -> 10;
         case 41 -> 1;
         case 42 -> 30;
         case 43 -> 41;
         case 44 -> 36;
         case 45 -> 5;
         case 46 -> 57;
         case 47 -> 27;
         case 48 -> 20;
         case 49 -> 35;
         case 50 -> 34;
         case 51 -> 24;
         case 52 -> 58;
         case 53 -> 26;
         case 54 -> 28;
         case 55 -> 32;
         case 56 -> 19;
         case 57 -> 7;
         case 58 -> 56;
         case 59 -> 60;
         case 60 -> 59;
         case 61 -> 16;
         case 62 -> 44;
         default -> 43;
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
      c[0] = "\"-];";
      c[1] = "b!B(\u0006O\u0002";
      c[2] = "xc\u00123V\u001c\u0018";
      c[3] = void.class;
      d[3] = "java/lang/Void";
      c[4] = "\u007f\u001c`y";
      c[5] = "\u001dthB";
      c[6] = "~JhU6r\u000bjcZ'=jdhQ#g\u001e";
      c[7] = "~qc ";
      c[8] = "n\u001b0~";
      c[9] = "H9 gRU=\u0019+hC\u001a\\\u0017 cG@(";
      c[10] = "9FD<";
      c[11] = "Whp0";
      c[12] = "\u0011\u0018$u\u0010H\u001a\u00175:qF\u0011\u001c1`";
      c[13] = "O\n\\\u0011x|\u001b\tZK\u0015NuF\u0006Oz{\u0010\u0003\u001c\u0010t\u0015O\u0012\u0006\u0011z{H\u001c\n\u001d\u0015";
      c[14] = "\u0019\u001a\u0015>6X\u0015T\u001c9\u000f})\u001c\u000fdlOG\u001b\u0001h` ";
      c[15] = "\u0001{\r\u007f+>Ux\u000b%F=;7W!)9^rM~'W\u0001cW\u007f)9\u0006m[sF";
      c[16] = "\\\u0011<2qw\b\u0012:h\u001cffS9!%'\u001e_w(\"\u001e";
      c[17] = "(\u0002wb`\u0013rWw\u007fQ\u0005\u0017Ury2\u001byR|u>t";
      c[18] = "?\u001f../Ak\u001c(tBh\u0005Vi'|Cd\u0000&='(";
      c[19] = "8t\u0012 \u0015_8p\u0010R\u0017?8>R\"GG=q\u000b;~\u000244\u0019k\u0006\u0007{m\u0000R";
      c[20] = ")\u0019@\u001cEa)\u001dBnB\u0001-\rT\u0015\u0011~%\u001cY\u0016.";
      c[21] = "\nj6J*q\nn48/\u0011\u000e~\"C~n\u0006o/@A+]r.W/,S~\"8";
      c[22] = "\u0012#\u0017^1sF>LB^P/hMS={AoC_1\u0014";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, Pe.class.getClassLoader());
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
            var12 = b(875176000872615L, 0L);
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
            var23 = b(875176000872615L, 0L);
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
            var23 = b(875176000872615L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 162 && var8 != 'C' && var8 != 223 && var8 != 200) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'y') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'z') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 162) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'C') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 223) {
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
         throw new RuntimeException("a/Pe" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
