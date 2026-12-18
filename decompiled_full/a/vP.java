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
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLongArray;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class vP {
   private static final int n;
   private final AtomicLongArray R;
   private volatile boolean I;
   private static final long a = odd.su(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[14];
   private static final String[] f = new String[14];

   public vP() {
      long var1 = a ^ 89963584988791L;
      super();
      this.R = new AtomicLongArray(a<"p">(2968, 2265323006323669102L ^ var1));
      this.I = (boolean)a<"p">(20927, 8008847628781118028L ^ var1);
   }

   void u(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      this.I = (boolean)a<"p">(20927, 8008880933525140167L ^ var2);
   }

   boolean b(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 4
      // 016: pop
      // 017: getstatic a/vP.a J
      // 01a: lload 2
      // 01b: lxor
      // 01c: lstore 2
      // 01d: lload 2
      // 01e: dup2
      // 01f: ldc2_w 5722930885246
      // 022: lxor
      // 023: lstore 5
      // 025: pop2
      // 026: ldc2_w 7888619169494737066
      // 029: lload 2
      // 02a: invokedynamic ð (JJ)I bsm=a/vP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: istore 7
      // 031: iload 4
      // 033: iload 7
      // 035: ifeq 095
      // 038: iflt 087
      // 03b: goto 048
      // 03e: ldc2_w 7889062897517229511
      // 041: lload 2
      // 042: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/vP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: athrow
      // 048: iload 4
      // 04a: lconst_1
      // 04b: lload 2
      // 04c: lcmp
      // 04d: ifge 0b2
      // 050: iload 7
      // 052: ifeq 0b2
      // 055: goto 062
      // 058: ldc2_w 7889062897517229511
      // 05b: lload 2
      // 05c: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/vP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: aload 0
      // 063: getfield a/vP.R Ljava/util/concurrent/atomic/AtomicLongArray;
      // 066: invokevirtual java/util/concurrent/atomic/AtomicLongArray.length ()I
      // 069: sipush 3718
      // 06c: ldc2_w 4408111028929843927
      // 06f: lload 2
      // 070: lxor
      // 071: invokedynamic p (IJ)I bsm=a/vP.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: imul
      // 077: if_icmplt 096
      // 07a: goto 087
      // 07d: ldc2_w 7889062897517229511
      // 080: lload 2
      // 081: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/vP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: athrow
      // 087: bipush 0
      // 088: goto 095
      // 08b: ldc2_w 7889062897517229511
      // 08e: lload 2
      // 08f: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/vP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: ireturn
      // 096: aload 0
      // 097: lconst_1
      // 098: lload 2
      // 099: lcmp
      // 09a: ifgt 0dc
      // 09d: iload 7
      // 09f: ifeq 0dc
      // 0a2: getfield a/vP.I Z
      // 0a5: goto 0b2
      // 0a8: ldc2_w 7889062897517229511
      // 0ab: lload 2
      // 0ac: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/vP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: ifeq 0db
      // 0b5: aload 0
      // 0b6: lload 5
      // 0b8: bipush 1
      // 0b9: anewarray 4
      // 0bc: dup_x2
      // 0bd: dup_x2
      // 0be: pop
      // 0bf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c2: bipush 0
      // 0c3: swap
      // 0c4: aastore
      // 0c5: ldc2_w 7888715944230342739
      // 0c8: lload 2
      // 0c9: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/vP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: goto 0db
      // 0d1: ldc2_w 7889062897517229511
      // 0d4: lload 2
      // 0d5: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/vP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: athrow
      // 0db: aload 0
      // 0dc: getfield a/vP.R Ljava/util/concurrent/atomic/AtomicLongArray;
      // 0df: iload 4
      // 0e1: sipush 3718
      // 0e4: ldc2_w 4408111028929843927
      // 0e7: lload 2
      // 0e8: lxor
      // 0e9: invokedynamic p (IJ)I bsm=a/vP.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: idiv
      // 0ef: invokevirtual java/util/concurrent/atomic/AtomicLongArray.get (I)J
      // 0f2: lconst_1
      // 0f3: iload 4
      // 0f5: sipush 3718
      // 0f8: ldc2_w 4408111028929843927
      // 0fb: lload 2
      // 0fc: lxor
      // 0fd: invokedynamic p (IJ)I bsm=a/vP.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: irem
      // 103: lshl
      // 104: land
      // 105: lconst_0
      // 106: lcmp
      // 107: iload 7
      // 109: ifeq 11d
      // 10c: ifeq 120
      // 10f: goto 11c
      // 112: ldc2_w 7889062897517229511
      // 115: lload 2
      // 116: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/vP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: bipush 1
      // 11d: goto 121
      // 120: bipush 0
      // 121: ireturn
      // try (28 -> 32): 33 a/Pl
      // try (31 -> 44): 45 a/Pl
      // try (37 -> 59): 60 a/Pl
      // try (49 -> 65): 66 a/Pl
      // try (71 -> 79): 80 a/Pl
      // try (84 -> 99): 100 a/Pl
      // try (105 -> 129): 130 a/Pl
   }

   private void s(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 99804140436315L;
      int var10000 = b<"ð">(8912122100449556094L, var2);
      this.I = (boolean)a<"p">(21430, 7125108820551506226L ^ var2);
      int var6 = var10000;

      label28: {
         try {
            AtomicLongArray var10001 = this.R;
            var10 = b<"ð">(new Object[]{var4, var10001}, 8912612298514777445L, var2);
            if (var6 == 0) {
               break label28;
            }

            if (var10 != 0) {
               return;
            }
         } catch (Pl var8) {
            throw b<"ð">(var8, 8912520765872300819L, var2);
         }

         var10 = 0;
      }

      int var7 = var10;

      while (var7 < this.R.length()) {
         this.R.set(var7, 0L);
         var7++;
         if (var6 == 0) {
            break;
         }
      }
   }

   static {
      a();
      long var0 = a ^ 80908470357563L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[5];
      int var5 = 0;
      String var6 = "\u009e\u0013u\u0086ü\u009axªÏ.§\u007f§\u009eh1òö\u0092\u0099\u0086ÌÎË";
      int var7 = "\u009e\u0013u\u0086ü\u009axªÏ.§\u007f§\u009eh1òö\u0092\u0099\u0086ÌÎË".length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
               new byte[]{
                  (byte)(var10 >>> 56),
                  (byte)(var10 >>> 48),
                  (byte)(var10 >>> 40),
                  (byte)(var10 >>> 32),
                  (byte)(var10 >>> 24),
                  (byte)(var10 >>> 16),
                  (byte)(var10 >>> 8),
                  (byte)var10
               }
            );
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     b = var8;
                     c = new ConcurrentHashMap();
                     n = a<"p">(11767, var0 ^ 1524374300890510924L);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "\\²ql\u0096Ú9ÊSI7£1\\ñÖ";
                  var7 = "\\²ql\u0096Ú9ÊSI7£1\\ñÖ".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12586;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
      if (var10000 != null) {
         return (Integer)var10000;
      }

      byte[] var4 = new byte[]{
         (byte)(var1 >>> 56),
         (byte)(var1 >>> 48),
         (byte)(var1 >>> 40),
         (byte)(var1 >>> 32),
         (byte)(var1 >>> 24),
         (byte)(var1 >>> 16),
         (byte)(var1 >>> 8),
         (byte)var1
      };
      long var5 = b[var3];
      byte[] var7 = new byte[]{
         (byte)(var5 >>> 56),
         (byte)(var5 >>> 48),
         (byte)(var5 >>> 40),
         (byte)(var5 >>> 32),
         (byte)(var5 >>> 24),
         (byte)(var5 >>> 16),
         (byte)(var5 >>> 8),
         (byte)var5
      };
      Long var8 = Thread.currentThread().threadId();
      Object[] var9 = (Object[])d.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/vP", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = c.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int a(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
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
         throw new RuntimeException("a/vP" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 25;
         case 1 -> 28;
         case 2 -> 39;
         case 3 -> 60;
         case 4 -> 54;
         case 5 -> 35;
         case 6 -> 33;
         case 7 -> 9;
         case 8 -> 0;
         case 9 -> 32;
         case 10 -> 3;
         case 11 -> 45;
         case 12 -> 8;
         case 13 -> 52;
         case 14 -> 1;
         case 15 -> 23;
         case 16 -> 18;
         case 17 -> 27;
         case 18 -> 30;
         case 19 -> 21;
         case 20 -> 4;
         case 21 -> 43;
         case 22 -> 63;
         case 23 -> 53;
         case 24 -> 41;
         case 25 -> 12;
         case 26 -> 11;
         case 27 -> 62;
         case 28 -> 5;
         case 29 -> 24;
         case 30 -> 42;
         case 31 -> 34;
         case 32 -> 15;
         case 33 -> 48;
         case 34 -> 58;
         case 35 -> 46;
         case 36 -> 16;
         case 37 -> 44;
         case 38 -> 29;
         case 39 -> 36;
         case 40 -> 38;
         case 41 -> 20;
         case 42 -> 26;
         case 43 -> 51;
         case 44 -> 59;
         case 45 -> 13;
         case 46 -> 19;
         case 47 -> 40;
         case 48 -> 50;
         case 49 -> 57;
         case 50 -> 56;
         case 51 -> 61;
         case 52 -> 7;
         case 53 -> 47;
         case 54 -> 2;
         case 55 -> 17;
         case 56 -> 14;
         case 57 -> 31;
         case 58 -> 37;
         case 59 -> 49;
         case 60 -> 55;
         case 61 -> 22;
         case 62 -> 6;
         default -> 10;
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
      e[0] = "\u001e\u0011x=";
      e[1] = "\rf9*l8xF2%}w\u0019H9.y-m";
      e[2] = boolean.class;
      f[2] = "java/lang/Boolean";
      e[3] = "6\"|9";
      e[4] = "\"\u0012;\u0016";
      e[5] = "UPxp";
      e[6] = int.class;
      f[6] = "java/lang/Integer";
      e[7] = "DQqo 31qz`1|P\u007fqk5&$";
      e[8] = void.class;
      f[8] = "java/lang/Void";
      e[9] = "Is0<6\u0005B|!sW\u000bIw%)";
      e[10] = "7\u0003_5TTe\u0004\u0000H;07_T!\u001d\rtPR8e\tk\u0013H#XSm\n\u0005H";
      e[11] = "\u0003\u0001\n\u001e\u0001dFY\b_pd9\u0004\f\u0004\u000baT\u000eK\u0011\u0016\r\u0002\u0005]\u0014\u001c`\bBH\tp";
      e[12] = "\u0007\u0005\u001d4*bB]\u001fu[p=\u0006\u0010(2s\u0000E\u001f.+\u000b\u0000FJ!$uFRDz[";
      e[13] = "m%=\bd\"#a>O\u001f\u0015Q \"\u000fu(l x\u001asG";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, vP.class.getClassLoader());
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
            var12 = b(635149613782395L, 0L);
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
            var23 = b(635149613782395L, 0L);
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
            var23 = b(635149613782395L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 162 && var8 != 236 && var8 != 164 && var8 != 'n') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'F') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 240) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 162) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 236) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 164) {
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
         throw new RuntimeException("a/vP" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
