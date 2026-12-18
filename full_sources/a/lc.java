package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

class lc extends Vb {
   final qi this$0;
   private static final long a = odd.WV(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[24];
   private static final String[] d = new String[24];

   private lc(qi var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
   }

   @Override
   protected boolean Z() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/lc.a J
      // 003: ldc2_w 114591485298844
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 51571933985774
      // 00d: lxor
      // 00e: lstore 3
      // 00f: pop2
      // 010: ldc2_w 4968633349918195553
      // 013: lload 1
      // 014: invokedynamic ø (JJ)[La/AY; bsm=a/lc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: aload 0
      // 01a: getfield a/lc.this$0 La/qi;
      // 01d: ldc2_w 4968251423395803752
      // 020: lload 1
      // 021: invokedynamic Ô (Ljava/lang/Object;JJ)La/f; bsm=a/lc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: astore 6
      // 028: astore 5
      // 02a: aload 0
      // 02b: aload 5
      // 02d: ifnonnull 05a
      // 030: getfield a/lc.this$0 La/qi;
      // 033: ldc2_w 4968816220104826793
      // 036: lload 1
      // 037: invokedynamic ç (Ljava/lang/Object;JJ)La/OB; bsm=a/lc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: ifnull 0ad
      // 03f: goto 04c
      // 042: ldc2_w 4968969223625850120
      // 045: lload 1
      // 046: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/lc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: athrow
      // 04c: aload 0
      // 04d: goto 05a
      // 050: ldc2_w 4968969223625850120
      // 053: lload 1
      // 054: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/lc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: getfield a/lc.this$0 La/qi;
      // 05d: ldc2_w 4968759197919039842
      // 060: lload 1
      // 061: invokedynamic Ô (Ljava/lang/Object;JJ)La/cJ; bsm=a/lc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: ifnull 0ad
      // 069: aload 6
      // 06b: aload 5
      // 06d: ifnonnull 08f
      // 070: goto 07d
      // 073: ldc2_w 4968969223625850120
      // 076: lload 1
      // 077: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/lc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: athrow
      // 07d: ifnull 0ad
      // 080: goto 08d
      // 083: ldc2_w 4968969223625850120
      // 086: lload 1
      // 087: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/lc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: aload 6
      // 08f: aload 5
      // 091: ifnonnull 0bb
      // 094: ldc2_w 4968730088346546955
      // 097: lload 1
      // 098: invokedynamic Ô (Ljava/lang/Object;JJ)Z bsm=a/lc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: ifeq 0b9
      // 0a0: goto 0ad
      // 0a3: ldc2_w 4968969223625850120
      // 0a6: lload 1
      // 0a7: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/lc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: bipush 0
      // 0ae: ireturn
      // 0af: ldc2_w 4968969223625850120
      // 0b2: lload 1
      // 0b3: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/lc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: aload 6
      // 0bb: ldc2_w 4969082928847113953
      // 0be: lload 1
      // 0bf: invokedynamic Ô (Ljava/lang/Object;JJ)La/A1; bsm=a/lc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: ldc2_w 4969105797894490246
      // 0c7: lload 1
      // 0c8: invokedynamic Ô (Ljava/lang/Object;JJ)J bsm=a/lc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: lstore 7
      // 0cf: lload 7
      // 0d1: aload 0
      // 0d2: getfield a/lc.this$0 La/qi;
      // 0d5: ldc2_w 4968175158550886625
      // 0d8: lload 1
      // 0d9: invokedynamic ç (Ljava/lang/Object;JJ)J bsm=a/lc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: lsub
      // 0df: getstatic a/lc.b J
      // 0e2: lcmp
      // 0e3: aload 5
      // 0e5: ifnonnull 130
      // 0e8: iflt 12f
      // 0eb: goto 0f8
      // 0ee: ldc2_w 4968969223625850120
      // 0f1: lload 1
      // 0f2: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/lc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: aload 0
      // 0f9: getfield a/lc.this$0 La/qi;
      // 0fc: lload 7
      // 0fe: ldc2_w 4968175158550886625
      // 101: lload 1
      // 102: invokedynamic Ï (Ljava/lang/Object;JJJ)V bsm=a/lc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: aload 0
      // 108: getfield a/lc.this$0 La/qi;
      // 10b: lload 3
      // 10c: bipush 1
      // 10d: anewarray 97
      // 110: dup_x2
      // 111: dup_x2
      // 112: pop
      // 113: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 116: bipush 0
      // 117: swap
      // 118: aastore
      // 119: ldc2_w 4968884607748038674
      // 11c: lload 1
      // 11d: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/lc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: goto 12f
      // 125: ldc2_w 4968969223625850120
      // 128: lload 1
      // 129: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/lc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: athrow
      // 12f: bipush 1
      // 130: ireturn
      // try (20 -> 28): 29 a/Pl
      // try (23 -> 34): 35 a/Pl
      // try (39 -> 47): 48 a/Pl
      // try (44 -> 53): 54 a/Pl
      // try (59 -> 65): 66 a/Pl
      // try (61 -> 72): 72 a/Pl
      // try (84 -> 96): 97 a/Pl
      // try (95 -> 122): 123 a/Pl
   }

   static {
      b();
      long var0 = a ^ 93554890746678L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -5710388806952837800L;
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

   private static int e(long var0, long var2) {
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
         case 0 -> 16;
         case 1 -> 57;
         case 2 -> 20;
         case 3 -> 55;
         case 4 -> 4;
         case 5 -> 0;
         case 6 -> 45;
         case 7 -> 49;
         case 8 -> 21;
         case 9 -> 31;
         case 10 -> 5;
         case 11 -> 26;
         case 12 -> 27;
         case 13 -> 37;
         case 14 -> 29;
         case 15 -> 63;
         case 16 -> 38;
         case 17 -> 51;
         case 18 -> 62;
         case 19 -> 13;
         case 20 -> 56;
         case 21 -> 1;
         case 22 -> 24;
         case 23 -> 42;
         case 24 -> 44;
         case 25 -> 43;
         case 26 -> 3;
         case 27 -> 58;
         case 28 -> 6;
         case 29 -> 35;
         case 30 -> 60;
         case 31 -> 39;
         case 32 -> 48;
         case 33 -> 46;
         case 34 -> 36;
         case 35 -> 22;
         case 36 -> 40;
         case 37 -> 41;
         case 38 -> 14;
         case 39 -> 12;
         case 40 -> 32;
         case 41 -> 47;
         case 42 -> 50;
         case 43 -> 8;
         case 44 -> 19;
         case 45 -> 54;
         case 46 -> 28;
         case 47 -> 59;
         case 48 -> 17;
         case 49 -> 23;
         case 50 -> 15;
         case 51 -> 2;
         case 52 -> 61;
         case 53 -> 9;
         case 54 -> 33;
         case 55 -> 34;
         case 56 -> 11;
         case 57 -> 25;
         case 58 -> 52;
         case 59 -> 18;
         case 60 -> 30;
         case 61 -> 7;
         case 62 -> 10;
         default -> 53;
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

   private static void b() {
      c[0] = "\u007f~)K";
      c[1] = long.class;
      d[1] = "java/lang/Long";
      c[2] = "\u0002\u0000K?";
      c[3] = "L\b\u001d";
      c[4] = "%M)V";
      c[5] = "\f\u0010t{";
      c[6] = "Uhp\u0015";
      c[7] = "B_/\u0006\\\u00127\u007f$\tM]Vq/\u0002I\u0007\"";
      c[8] = void.class;
      d[8] = "java/lang/Void";
      c[9] = boolean.class;
      d[9] = "java/lang/Boolean";
      c[10] = "Y\u0011`U";
      c[11] = "\u007f\u0005\u000fI.U\u001f";
      c[12] = "\u000f:z}";
      c[13] = "r\u0016\u001b\u0019e\u0019y\u0019\nV\u0004\u0017r\u0012\u000e\f";
      c[14] = "\f\u00050_Cf_P&#CV\f\u001a7\u001aX/WP8X:";
      c[15] = "\u0011`;2\u001f>B5-N#s+<i<\u001adYj,vV";
      c[16] = "aKX\u0005\u0004@f\u0004\\Cf\u0015Z\t_\u0007\\\u0000>Q\u001e\u0011\u0005|f\u000b\u001eB\u001a\u0018>J\b\u001bf";
      c[17] = "|uEES\u0004/ S9V4{)S\bPLxpI\t*\nyw\u0014RFO7(\u00169";
      c[18] = "\u0019-kZ\u001a-B  \u0007j\u0004 waJ\u0016#R!$\u0000ZI";
      c[19] = "b`\u0002\u001ci\u000e9*\r^\u000b\u000fX#\u000f\u0014i\u0007<x\u0002_4w";
      c[20] = "FcmS5\u001b\u001d)b\u0011W/|'}\n=\u001c\u0010%3\u0016+b";
      c[21] = "[,/\u001b(\u001a\u001d'-NW,dwmI'\u001b\u000b)m\u0001gp";
      c[22] = "-]~\u001aR}~\bhfn\u0004\u0017\bz\tT2z\u0007lZ\u0016";
      c[23] = "\u0017\u0014Z~h9DAL\u0002V\t\u0016\u001dY``8B\nQ?\u0011";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, lc.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(982937131022620L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(982937131022620L, 0L);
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
            var23 = f(982937131022620L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 231 && var8 != 207 && var8 != 'p' && var8 != 196) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 212) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 248) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 231) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 207) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'p') {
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
         throw new RuntimeException("a/lc" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
