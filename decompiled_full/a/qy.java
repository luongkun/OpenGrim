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

public class qy extends OB {
   private static final float IO = 60.0F;
   public final MY Ik;
   public final Mk In;
   public final Mk IQ;
   private final TG IF;
   private boolean IS;
   private float IE;
   private float IR;
   private static final long ab = odd.nM(MethodHandles.lookup().lookupClass());
   private static final long[] bb;
   private static final ConcurrentMap db;
   private static final Map eb = new HashMap(13);
   private static final Object[] gb = new Object[44];
   private static final String[] ib = new String[44];

   public qy() {
      long var1 = ab ^ 118951485212117L;
      super();
      this.Ik = new MY(this, b<"u">(9205, 5980657577918140932L ^ var1), d<"ï">(-5451380842323612684L, var1));
      this.In = new Mk(this, -5.0F, d<"ï">(-5451380842323612684L, var1));
      this.IQ = new Mk(this, 30.0F, d<"ï">(-5451380842323612684L, var1));
      this.IF = new TG(this);
   }

   public boolean p() {
      return this.IS;
   }

   @Override
   protected void I(float var1, float var2, float var3, float var4) {
      long var5 = ab ^ 121956851495827L;
      d<"g">(this, Math.clamp(60.0F, var1, var2), Math.clamp(128.0F, var3, var4), -9074149615716863033L, var5);
   }

   @Override
   protected int W() {
      return 0;
   }

   @Override
   public void A(KN var1) {
      long var2 = ab ^ 81442100842610L;
      d<"g">(
         var1,
         this.IF,
         0.0F,
         0.0F,
         d<"g">(this, -6774009925970715816L, var2),
         d<"g">(this, -6774476630716233376L, var2),
         d<"g">(d<"g">(this, -6774398311513313728L, var2), -6776945021406908296L, var2),
         -6774160560663908492L,
         var2
      );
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
      // 000: getstatic a/qy.ab J
      // 003: ldc2_w 61162424001006
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 5791685167307889499
      // 00b: lload 2
      // 00c: invokedynamic Ó (JJ)[Ljava/lang/String; bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 1
      // 014: ldc2_w 5795118480224001820
      // 017: lload 2
      // 018: invokedynamic g (Ljava/lang/Object;JJ)La/OB; bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: aload 0
      // 01e: if_acmpeq 02c
      // 021: return
      // 022: ldc2_w 5795741917787234748
      // 025: lload 2
      // 026: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: athrow
      // 02c: ldc2_w 5795696453369121459
      // 02f: lload 2
      // 030: invokedynamic ï (JJ)[I bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: aload 1
      // 036: ldc2_w 5795252618988546724
      // 039: lload 2
      // 03a: invokedynamic g (Ljava/lang/Object;JJ)La/n8; bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: invokevirtual a/n8.ordinal ()I
      // 042: iaload
      // 043: tableswitch 458 1 4 29 238 428 428
      // 060: aload 1
      // 061: aload 4
      // 063: ifnull 0a3
      // 066: goto 073
      // 069: ldc2_w 5795741917787234748
      // 06c: lload 2
      // 06d: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: ldc2_w 5795596821136470212
      // 076: lload 2
      // 077: invokedynamic g (Ljava/lang/Object;JJ)La/tI; bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: ldc2_w 5792564932499440267
      // 07f: lload 2
      // 080: invokedynamic ï (JJ)La/tI; bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: if_acmpne 20d
      // 088: goto 095
      // 08b: ldc2_w 5795741917787234748
      // 08e: lload 2
      // 08f: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: aload 1
      // 096: goto 0a3
      // 099: ldc2_w 5795741917787234748
      // 09c: lload 2
      // 09d: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: ldc2_w 5796056044689597078
      // 0a6: lload 2
      // 0a7: invokedynamic g (Ljava/lang/Object;JJ)La/fS; bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: ldc2_w 5795787296709792802
      // 0af: lload 2
      // 0b0: invokedynamic ï (JJ)La/fS; bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: if_acmpne 20d
      // 0b8: aload 0
      // 0b9: aload 4
      // 0bb: ifnull 10b
      // 0be: goto 0cb
      // 0c1: ldc2_w 5795741917787234748
      // 0c4: lload 2
      // 0c5: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: getfield a/qy.IS Z
      // 0ce: ifne 20d
      // 0d1: goto 0de
      // 0d4: ldc2_w 5795741917787234748
      // 0d7: lload 2
      // 0d8: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: aload 0
      // 0df: sipush 18066
      // 0e2: ldc2_w 2201470531742667609
      // 0e5: lload 2
      // 0e6: lxor
      // 0e7: invokedynamic u (IJ)I bsm=a/qy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: putfield a/qy.IS Z
      // 0ef: aload 0
      // 0f0: aload 1
      // 0f1: ldc2_w 5792706895961899689
      // 0f4: lload 2
      // 0f5: invokedynamic g (Ljava/lang/Object;JJ)F bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: putfield a/qy.IE F
      // 0fd: aload 0
      // 0fe: goto 10b
      // 101: ldc2_w 5795741917787234748
      // 104: lload 2
      // 105: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: aload 1
      // 10c: ldc2_w 5791799242613524849
      // 10f: lload 2
      // 110: invokedynamic g (Ljava/lang/Object;JJ)F bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: putfield a/qy.IR F
      // 118: aload 4
      // 11a: aload 1
      // 11b: ldc2_w 5796083553657277043
      // 11e: lload 2
      // 11f: invokedynamic g (Ljava/lang/Object;JJ)V bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: aload 1
      // 125: ldc2_w 5792045956759862754
      // 128: lload 2
      // 129: invokedynamic g (Ljava/lang/Object;JJ)V bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: ifnonnull 20d
      // 131: aload 0
      // 132: aload 4
      // 134: ifnull 1dd
      // 137: goto 144
      // 13a: ldc2_w 5795741917787234748
      // 13d: lload 2
      // 13e: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: athrow
      // 144: getfield a/qy.IS Z
      // 147: ifeq 20d
      // 14a: goto 157
      // 14d: ldc2_w 5795741917787234748
      // 150: lload 2
      // 151: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: athrow
      // 157: aload 0
      // 158: getfield a/qy.IQ La/Mk;
      // 15b: aload 0
      // 15c: getfield a/qy.IQ La/Mk;
      // 15f: ldc2_w 5792481725722270904
      // 162: lload 2
      // 163: invokedynamic g (Ljava/lang/Object;JJ)F bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: aload 1
      // 169: ldc2_w 5792706895961899689
      // 16c: lload 2
      // 16d: invokedynamic g (Ljava/lang/Object;JJ)F bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: aload 0
      // 173: getfield a/qy.IE F
      // 176: fsub
      // 177: ldc 1.5
      // 179: fmul
      // 17a: fadd
      // 17b: ldc2_w 5795153832774394165
      // 17e: lload 2
      // 17f: invokedynamic Ó (FJJ)F bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: ldc2_w 5792126901478025466
      // 187: lload 2
      // 188: invokedynamic g (Ljava/lang/Object;FJJ)V bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: aload 0
      // 18e: getfield a/qy.In La/Mk;
      // 191: aload 0
      // 192: getfield a/qy.In La/Mk;
      // 195: ldc2_w 5792481725722270904
      // 198: lload 2
      // 199: invokedynamic g (Ljava/lang/Object;JJ)F bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: aload 1
      // 19f: ldc2_w 5791799242613524849
      // 1a2: lload 2
      // 1a3: invokedynamic g (Ljava/lang/Object;JJ)F bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: aload 0
      // 1a9: getfield a/qy.IR F
      // 1ac: fsub
      // 1ad: ldc 1.2
      // 1af: fmul
      // 1b0: fadd
      // 1b1: ldc -60.0
      // 1b3: ldc 60.0
      // 1b5: invokestatic java/lang/Math.clamp (FFF)F
      // 1b8: ldc2_w 5792126901478025466
      // 1bb: lload 2
      // 1bc: invokedynamic g (Ljava/lang/Object;FJJ)V bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: aload 0
      // 1c2: aload 1
      // 1c3: ldc2_w 5792706895961899689
      // 1c6: lload 2
      // 1c7: invokedynamic g (Ljava/lang/Object;JJ)F bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: putfield a/qy.IE F
      // 1cf: aload 0
      // 1d0: goto 1dd
      // 1d3: ldc2_w 5795741917787234748
      // 1d6: lload 2
      // 1d7: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dc: athrow
      // 1dd: aload 1
      // 1de: ldc2_w 5791799242613524849
      // 1e1: lload 2
      // 1e2: invokedynamic g (Ljava/lang/Object;JJ)F bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: putfield a/qy.IR F
      // 1ea: aload 4
      // 1ec: ifnonnull 20d
      // 1ef: aload 0
      // 1f0: sipush 31785
      // 1f3: ldc2_w 353270789811907040
      // 1f6: lload 2
      // 1f7: lxor
      // 1f8: invokedynamic u (IJ)I bsm=a/qy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: putfield a/qy.IS Z
      // 200: goto 20d
      // 203: ldc2_w 5795741917787234748
      // 206: lload 2
      // 207: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/qy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: athrow
      // 20d: return
      // try (8 -> 15): 15 a/Pl
      // try (19 -> 32): 33 a/Pl
      // try (29 -> 44): 45 a/Pl
      // try (37 -> 50): 51 a/Pl
      // try (55 -> 65): 66 a/Pl
      // try (62 -> 72): 73 a/Pl
      // try (70 -> 91): 92 a/Pl
      // try (96 -> 114): 115 a/Pl
      // try (111 -> 121): 122 a/Pl
      // try (119 -> 179): 180 a/Pl
      // try (184 -> 199): 199 a/Pl
   }

   static {
      c();
      long var0 = ab ^ 106078705704837L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[3];
      int var5 = 0;
      String var6 = "®Ýp#\u008bá#AÎ·é\u008d«Öçw>7t\u001a(P¹\u000e";
      int var7 = "®Ýp#\u008bá#AÎ·é\u008d«Öçw>7t\u001a(P¹\u000e".length();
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

      bb = var8;
      db = new ConcurrentHashMap();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1442;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = db.get(var14);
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
      long var5 = bb[var3];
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
      Object[] var9 = (Object[])eb.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            eb.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/qy", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = db.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/qy" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (ib[var4] != null) {
         return var4;
      }

      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 39;
         case 1 -> 14;
         case 2 -> 9;
         case 3 -> 28;
         case 4 -> 60;
         case 5 -> 0;
         case 6 -> 59;
         case 7 -> 41;
         case 8 -> 53;
         case 9 -> 31;
         case 10 -> 4;
         case 11 -> 6;
         case 12 -> 15;
         case 13 -> 43;
         case 14 -> 17;
         case 15 -> 20;
         case 16 -> 24;
         case 17 -> 47;
         case 18 -> 51;
         case 19 -> 40;
         case 20 -> 5;
         case 21 -> 25;
         case 22 -> 57;
         case 23 -> 58;
         case 24 -> 63;
         case 25 -> 2;
         case 26 -> 36;
         case 27 -> 11;
         case 28 -> 34;
         case 29 -> 8;
         case 30 -> 1;
         case 31 -> 56;
         case 32 -> 30;
         case 33 -> 7;
         case 34 -> 48;
         case 35 -> 3;
         case 36 -> 61;
         case 37 -> 62;
         case 38 -> 29;
         case 39 -> 16;
         case 40 -> 42;
         case 41 -> 22;
         case 42 -> 21;
         case 43 -> 52;
         case 44 -> 38;
         case 45 -> 45;
         case 46 -> 27;
         case 47 -> 49;
         case 48 -> 54;
         case 49 -> 35;
         case 50 -> 10;
         case 51 -> 46;
         case 52 -> 19;
         case 53 -> 23;
         case 54 -> 55;
         case 55 -> 18;
         case 56 -> 44;
         case 57 -> 13;
         case 58 -> 33;
         case 59 -> 32;
         case 60 -> 12;
         case 61 -> 50;
         case 62 -> 26;
         default -> 37;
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

      ib[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      gb[0] = ")+r\u0015";
      gb[1] = "F \u001aX";
      gb[2] = "X\u0014|z";
      gb[3] = "ee\u001b\u0001";
      gb[4] = "f]T*";
      gb[5] = float.class;
      ib[5] = "java/lang/Float";
      gb[6] = void.class;
      ib[6] = "java/lang/Void";
      gb[7] = "7vc\r";
      gb[8] = "N~T\u0014=";
      gb[9] = "o]\u001dx";
      gb[10] = "K\u000e\u0016\u001a";
      gb[11] = "o81n";
      gb[12] = "MoE'";
      gb[13] = "\u0015)T\u001b";
      gb[14] = "n\u0015U\u00131";
      gb[15] = "\b\u0007";
      gb[16] = "\n=\u00078";
      gb[17] = "@_O\u0010";
      gb[18] = "=T\u0001\u0000";
      gb[19] = "w\u001f\u0010[ku\u0002?\u001bTz:\u007f'\bSss\u0017";
      gb[20] = "rCX(,iyLIgMgrGM=";
      gb[21] = "\u001e\u0015Bu\u001d5\u0012\u0019Jdr\"#MTj\u001c$\u001b\u001a\u0015t\u000bY";
      gb[22] = ".%5\u0002F\u001bq?`S:u\u0010o$\u001fAD|8:\u0003C$+/\"\u0019ZH|1>\u001b:";
      gb[23] = "Il\bA\u0005^E`\u0000Pjot:[F\u0010\n\u000ee\n\u0001\u00112";
      gb[24] = "Cj^y!\u0012\u000f'P\u0019ew\u0006-B~}\tM6Fi\u001d";
      gb[25] = "`6#C6C/&-_Ix]`)N2Y177R09f /H)U1>3JI\u00056$<Y\"B a/3";
      gb[26] = "< V8_60,^)0\u0001\u0001vV-]:0!\\{IZ";
      gb[27] = "0\\9\u0012El<P1\u0003*|\r\u00069\u0013DjfA/VW\u0000";
      gb[28] = "X\u000e\u0007\u0004&IT\u0002\u000f\u0015IceYT\u0017;]\b\fP\u00053%";
      gb[29] = "Yt\u0019@\u001aS\u00133\u0015\u0013ueh`CKM\u0014\u0014u\u0015G\u000b";
      gb[30] = "\u001aqM\u001eQjUaC\u0002.y'vQ_B}ZsU\u000fS\u0010Mq\r\u0002CmHu]\u0013.";
      gb[31] = "\u0002Fp\u0011\u0016xUL&\u0005v\fup@1!\r\u007fcG|F\"Y@{M\u0011(\u000fT";
      gb[32] = "}tm\u0003+O=}+\u0003\u0011\u0007G.)Cr\u0016,-0Guu|o*\u0003q\u0019+q6\u0001\u0011N<i,\u0018}\u0019\"u.x*\u000e:o7\u0014}\u0010&mWCj\b<t;\u0014t\u0014>\u0014n\u0002r\u0012'j%\u0019v\u0005G(<\u0007\u007f\u001f,o*Blu";
      gb[33] = " \u0017-]4g,\u001b%L[`\u001dM-\\5av\n;\u0019&\u000b";
      gb[34] = "\u0003\b8KO\u0002L\u00186W0 >^2FK\u0018R\t,ZIx";
      gb[35] = "<\u0005>RU8*S3]oMWS,M\u0014a;\u00042Q\u0016\u0001k\u0003(^\u0005j,\u0015mMo";
      gb[36] = "n+3\u0010x/t54V\nw\u0005&l\u0015e(t/?Ww\u0016";
      gb[37] = "\u0004okpi\u0010K\u007fel\u0016\u001199a}m\nUn\u007faoj";
      gb[38] = "^rbI\u0013>R~jX|\u0018c/rJ\u00072\u000fxlV\u0005R";
      gb[39] = "e:&bd[**(~\u001bzX+jm{\u001d=g'c\u001b";
      gb[40] = "d'Y\n\"yrqT\u0005\u0018\u001e\u000fqK\u0015c c&U\ta@";
      gb[41] = "Zo6\u001f\u001bM\u000fk$\u0017cNkfc\u0000\u0011X\u00063g\u0012\u0019";
      gb[42] = "\nf\u0006\t\u001azF~\u0004bj\u0001\nf\u0006\t\u001azF~\u0004";
      gb[43] = "wU/\u0011\tm{Y'\u0000fkJ\b?\u0012\u001da&_!\u000e\u001f\u0001";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = gb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(ib[var4], false, qy.class.getClassLoader());
            gb[var4] = var5;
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
      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = ib[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            gb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  gb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(1452327728005897L, 0L);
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
      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = ib[var4];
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
            gb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(1452327728005897L, 0L);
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
                  gb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(1452327728005897L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 164 && var8 != 231 && var8 != 239 && var8 != 205) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)gb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'g') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 211) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)gb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 164) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 231) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 239) {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/qy" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
