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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class IP extends IF {
   public final Mo kG = new Mo(this, 0, Kw.H);
   private final Vx kv = new Vx(this);
   private @Nullable V0 kc;
   private @Nullable f kd;
   private boolean kk;
   private static final long ab = odd.PG(MethodHandles.lookup().lookupClass());
   private static final long[] db;
   private static final ConcurrentMap eb;
   private static final Map gb = new HashMap(13);
   private static final Object[] ib = new Object[7];
   private static final String[] kb = new String[7];

   @Override
   protected void I(float param1, float param2, float param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/IP.ab J
      // 03: ldc2_w 135634510174269
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w -9073301096794254439
      // 0c: lload 5
      // 0e: invokedynamic B (JJ)[I bsm=a/IP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 7
      // 15: aload 7
      // 17: aload 0
      // 18: invokevirtual a/IP.q ()La/f;
      // 1b: astore 8
      // 1d: ifnonnull c3
      // 20: aload 8
      // 22: ifnull ba
      // 25: goto 33
      // 28: ldc2_w -9073074614217105655
      // 2b: lload 5
      // 2d: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/IP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: aload 8
      // 35: aload 7
      // 37: ifnonnull 81
      // 3a: goto 48
      // 3d: ldc2_w -9073074614217105655
      // 40: lload 5
      // 42: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/IP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: invokevirtual a/f.E ()Z
      // 4b: ifne ba
      // 4e: goto 5c
      // 51: ldc2_w -9073074614217105655
      // 54: lload 5
      // 56: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/IP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 0
      // 5d: aload 7
      // 5f: ifnonnull bb
      // 62: goto 70
      // 65: ldc2_w -9073074614217105655
      // 68: lload 5
      // 6a: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/IP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: getfield a/IP.kd La/f;
      // 73: goto 81
      // 76: ldc2_w -9073074614217105655
      // 79: lload 5
      // 7b: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/IP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: aload 8
      // 83: if_acmpeq ba
      // 86: aload 0
      // 87: new a/V0
      // 8a: dup
      // 8b: new a/ZE
      // 8e: dup
      // 8f: aload 8
      // 91: invokevirtual a/f.p ()La/A1;
      // 94: invokespecial a/ZE.<init> (La/A1;)V
      // 97: invokespecial a/V0.<init> (La/ZE;)V
      // 9a: putfield a/IP.kc La/V0;
      // 9d: aload 0
      // 9e: aload 8
      // a0: putfield a/IP.kd La/f;
      // a3: aload 8
      // a5: aload 0
      // a6: getfield a/IP.kv La/Vx;
      // a9: invokevirtual a/f.F (La/Vb;)V
      // ac: goto ba
      // af: ldc2_w -9073074614217105655
      // b2: lload 5
      // b4: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/IP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: athrow
      // ba: aload 0
      // bb: fload 1
      // bc: fload 2
      // bd: fload 3
      // be: fload 4
      // c0: invokespecial a/IF.I (FFFF)V
      // c3: return
      // try (12 -> 15): 16 a/Pl
      // try (13 -> 23): 24 a/Pl
      // try (20 -> 30): 31 a/Pl
      // try (28 -> 38): 39 a/Pl
      // try (35 -> 44): 45 a/Pl
      // try (49 -> 68): 69 a/Pl
   }

   @Override
   protected void M(CFK param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/IP.ab J
      // 003: ldc2_w 37456016411200
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 5794006207612797412
      // 00b: lload 2
      // 00c: invokedynamic B (JJ)[I bsm=a/IP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 1
      // 014: invokevirtual a/CFK.N ()La/tI;
      // 017: getstatic a/tI.E La/tI;
      // 01a: if_acmpne 028
      // 01d: return
      // 01e: ldc2_w 5794074428496694644
      // 021: lload 2
      // 022: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/IP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: athrow
      // 028: getstatic a/zR.m [I
      // 02b: aload 1
      // 02c: invokevirtual a/CFK.U ()La/n8;
      // 02f: invokevirtual a/n8.ordinal ()I
      // 032: iaload
      // 033: tableswitch 244 1 3 25 214 214
      // 04c: aload 0
      // 04d: getfield a/IP.kc La/V0;
      // 050: astore 5
      // 052: aload 1
      // 053: aload 4
      // 055: ifnonnull 07c
      // 058: invokevirtual a/CFK.S ()La/fS;
      // 05b: getstatic a/fS.MOUSE_LEFT La/fS;
      // 05e: if_acmpne 0a6
      // 061: goto 06e
      // 064: ldc2_w 5794074428496694644
      // 067: lload 2
      // 068: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/IP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: aload 1
      // 06f: goto 07c
      // 072: ldc2_w 5794074428496694644
      // 075: lload 2
      // 076: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/IP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: athrow
      // 07c: invokevirtual a/CFK.A ()Z
      // 07f: ifne 0a6
      // 082: aload 5
      // 084: aload 4
      // 086: ifnonnull 0cc
      // 089: goto 096
      // 08c: ldc2_w 5794074428496694644
      // 08f: lload 2
      // 090: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/IP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: ifnonnull 0a7
      // 099: goto 0a6
      // 09c: ldc2_w 5794074428496694644
      // 09f: lload 2
      // 0a0: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/IP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: return
      // 0a7: aload 0
      // 0a8: aload 4
      // 0aa: ifnonnull 0fe
      // 0ad: sipush 10737
      // 0b0: ldc2_w 293860584208717990
      // 0b3: lload 2
      // 0b4: lxor
      // 0b5: invokedynamic t (IJ)I bsm=a/IP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: putfield a/IP.kk Z
      // 0bd: aload 5
      // 0bf: goto 0cc
      // 0c2: ldc2_w 5794074428496694644
      // 0c5: lload 2
      // 0c6: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/IP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: athrow
      // 0cc: invokevirtual a/V0.c ()V
      // 0cf: aload 0
      // 0d0: getfield a/IP.kG La/Mo;
      // 0d3: invokevirtual a/Mo.G ()I
      // 0d6: ifeq 0f5
      // 0d9: aload 5
      // 0db: aload 0
      // 0dc: getfield a/IP.kG La/Mo;
      // 0df: invokevirtual a/Mo.G ()I
      // 0e2: invokestatic java/lang/Integer.signum (I)I
      // 0e5: invokevirtual a/V0.Y (I)V
      // 0e8: goto 0f5
      // 0eb: ldc2_w 5794074428496694644
      // 0ee: lload 2
      // 0ef: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/IP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: aload 1
      // 0f6: invokevirtual a/CFK.c ()V
      // 0f9: aload 1
      // 0fa: invokevirtual a/CFK.t ()V
      // 0fd: aload 0
      // 0fe: getfield a/IP.Hw La/fL;
      // 101: invokevirtual a/fL.j ()V
      // 104: aload 4
      // 106: ifnull 127
      // 109: aload 0
      // 10a: sipush 21145
      // 10d: ldc2_w 28979321168864207
      // 110: lload 2
      // 111: lxor
      // 112: invokedynamic t (IJ)I bsm=a/IP.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: putfield a/IP.kk Z
      // 11a: goto 127
      // 11d: ldc2_w 5794074428496694644
      // 120: lload 2
      // 121: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/IP.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: athrow
      // 127: return
      // try (8 -> 13): 13 a/Pl
      // try (26 -> 32): 33 a/Pl
      // try (29 -> 38): 39 a/Pl
      // try (43 -> 48): 49 a/Pl
      // try (45 -> 54): 55 a/Pl
      // try (60 -> 70): 71 a/Pl
      // try (75 -> 86): 87 a/Pl
      // try (96 -> 108): 108 a/Pl
   }

   static {
      f();
      long var0 = ab ^ 44090389335367L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[2];
      int var5 = 0;
      String var6 = "\u0016&Õ\u008a3õ¢\f3öÕ:¤æ\u0098É";
      int var7 = "\u0016&Õ\u008a3õ¢\f3öÕ:¤æ\u0098É".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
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
         long var10004 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var14 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      db = var8;
      eb = new ConcurrentHashMap();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 8510;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = eb.get(var14);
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
      long var5 = db[var3];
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
      Object[] var9 = (Object[])gb.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            gb.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/IP", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = eb.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int b(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/IP" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (kb[var4] != null) {
         return var4;
      }

      Object var5 = ib[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 40;
         case 1 -> 34;
         case 2 -> 57;
         case 3 -> 16;
         case 4 -> 2;
         case 5 -> 62;
         case 6 -> 17;
         case 7 -> 59;
         case 8 -> 43;
         case 9 -> 35;
         case 10 -> 1;
         case 11 -> 3;
         case 12 -> 37;
         case 13 -> 15;
         case 14 -> 45;
         case 15 -> 54;
         case 16 -> 21;
         case 17 -> 50;
         case 18 -> 33;
         case 19 -> 7;
         case 20 -> 24;
         case 21 -> 10;
         case 22 -> 58;
         case 23 -> 13;
         case 24 -> 9;
         case 25 -> 4;
         case 26 -> 41;
         case 27 -> 8;
         case 28 -> 46;
         case 29 -> 12;
         case 30 -> 42;
         case 31 -> 61;
         case 32 -> 36;
         case 33 -> 47;
         case 34 -> 32;
         case 35 -> 27;
         case 36 -> 28;
         case 37 -> 14;
         case 38 -> 22;
         case 39 -> 49;
         case 40 -> 20;
         case 41 -> 60;
         case 42 -> 52;
         case 43 -> 23;
         case 44 -> 55;
         case 45 -> 5;
         case 46 -> 44;
         case 47 -> 0;
         case 48 -> 25;
         case 49 -> 11;
         case 50 -> 18;
         case 51 -> 26;
         case 52 -> 56;
         case 53 -> 51;
         case 54 -> 63;
         case 55 -> 30;
         case 56 -> 6;
         case 57 -> 39;
         case 58 -> 29;
         case 59 -> 31;
         case 60 -> 38;
         case 61 -> 19;
         case 62 -> 53;
         default -> 48;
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

      kb[var4] = new String(var13);
      return var4;
   }

   private static void f() {
      ib[0] = "y\u0012x*";
      ib[1] = "\rR$\u0006";
      ib[2] = "\u0007|\u001eK";
      ib[3] = "|6";
      ib[4] = "C3%1K}H<4~*sC70$";
      ib[5] = "2Ig\u000e\u0004?g_4\u001dn$\u000b\u001e=FTddJ9\u0010\u0000X";
      ib[6] = "Uce/\\k\f`eTG\u0001\\w{kT9\u0003cp(.8\fy#.\u0016g\u0018r`T";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = ib[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(kb[var4], false, IP.class.getClassLoader());
            ib[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = ib[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = kb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            ib[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  ib[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(293641302200138L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = ib[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = kb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            ib[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(293641302200138L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  ib[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(293641302200138L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'P' && var8 != 'Y' && var8 != 'F' && var8 != 250) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)ib[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'N') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'B') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)ib[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'P') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Y') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'F') {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/IP" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
