package a;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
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

public class dO {
   private final MemorySegment Y;
   private MemorySegment u;
   private int i;
   private @Nullable mz D;
   private static final long a = odd.tp(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e;
   private static final Object[] f = new Object[14];
   private static final String[] g = new String[14];

   public dO() {
      long var1 = a ^ 87182903700316L;
      super();
      this.Y = Arena.ofAuto().allocate(a<"c">(17473, 2245786509754589929L ^ var1), a<"c">(19476, 3075723426430806719L ^ var1));
      this.u = MemorySegment.NULL;
   }

   public static boolean f(TU var0) {
      long var1 = a ^ 18097425429293L;
      boolean var3 = b<"$">(5417585734037277068L, var1);

      try {
         float var5;
         int var10000 = (var5 = var0.i() - -80.0F) == 0.0F ? 0 : (var5 < 0.0F ? -1 : 1);
         if (!var3) {
            return (boolean)var10000;
         }

         if (var10000 <= 0) {
            return true;
         }
      } catch (Pl var4) {
         throw b<"$">(var4, 5417476713322811663L, var1);
      }

      return false;
   }

   public void a(List<mz> param1, int param2, mz param3, mz param4, iK param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/dO.a J
      // 003: ldc2_w 41781484463432
      // 006: lxor
      // 007: lstore 6
      // 009: lload 6
      // 00b: dup2
      // 00c: ldc2_w 21669269668158
      // 00f: lxor
      // 010: lstore 8
      // 012: pop2
      // 013: aload 0
      // 014: invokevirtual a/dO.t ()V
      // 017: ldc2_w 6722467039600100593
      // 01a: lload 6
      // 01c: invokedynamic $ (JJ)Z bsm=a/dO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: aload 0
      // 022: aload 1
      // 023: invokeinterface java/util/List.size ()I 1
      // 028: putfield a/dO.i I
      // 02b: aload 0
      // 02c: aload 1
      // 02d: invokestatic a/GH.y (Ljava/util/List;)Ljava/lang/foreign/MemorySegment;
      // 030: putfield a/dO.u Ljava/lang/foreign/MemorySegment;
      // 033: istore 10
      // 035: aload 5
      // 037: invokevirtual a/iK.C ()La/GH;
      // 03a: astore 11
      // 03c: aload 11
      // 03e: iload 2
      // 03f: i2d
      // 040: invokevirtual a/GH.r (D)La/GH;
      // 043: aload 3
      // 044: invokevirtual a/GH.f (La/mz;)La/GH;
      // 047: aload 4
      // 049: invokevirtual a/GH.f (La/mz;)La/GH;
      // 04c: pop
      // 04d: iload 10
      // 04f: aload 5
      // 051: aload 11
      // 053: invokevirtual a/iK.s (La/GH;)V
      // 056: ifne 0c6
      // 059: aload 11
      // 05b: aload 11
      // 05d: invokevirtual a/GH.u ()I
      // 060: aload 11
      // 062: invokevirtual a/GH.K ()Ljava/lang/foreign/MemorySegment;
      // 065: aload 0
      // 066: getfield a/dO.u Ljava/lang/foreign/MemorySegment;
      // 069: aload 0
      // 06a: getfield a/dO.i I
      // 06d: aload 0
      // 06e: getfield a/dO.Y Ljava/lang/foreign/MemorySegment;
      // 071: invokestatic a/vI.q (ILjava/lang/foreign/MemorySegment;Ljava/lang/foreign/MemorySegment;ILjava/lang/foreign/MemorySegment;)I
      // 074: invokevirtual a/GH.I (I)I
      // 077: pop
      // 078: aload 11
      // 07a: ifnull 0b3
      // 07d: aload 11
      // 07f: invokevirtual a/GH.close ()V
      // 082: goto 0b3
      // 085: astore 12
      // 087: iload 10
      // 089: ifne 0a4
      // 08c: aload 11
      // 08e: ifnull 0b0
      // 091: goto 09f
      // 094: ldc2_w 6722616589270222698
      // 097: lload 6
      // 099: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/dO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: athrow
      // 09f: aload 11
      // 0a1: invokevirtual a/GH.close ()V
      // 0a4: goto 0b0
      // 0a7: astore 13
      // 0a9: aload 12
      // 0ab: aload 13
      // 0ad: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 0b0: aload 12
      // 0b2: athrow
      // 0b3: aload 0
      // 0b4: lload 8
      // 0b6: bipush 1
      // 0b7: anewarray 4
      // 0ba: dup_x2
      // 0bb: dup_x2
      // 0bc: pop
      // 0bd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c0: bipush 0
      // 0c1: swap
      // 0c2: aastore
      // 0c3: invokevirtual a/dO.Z ([Ljava/lang/Object;)V
      // 0c6: ldc2_w 6721879933134971792
      // 0c9: lload 6
      // 0cb: invokedynamic $ (JJ)Z bsm=a/dO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: ifne 100
      // 0d3: iload 10
      // 0d5: ifeq 0f5
      // 0d8: goto 0e6
      // 0db: ldc2_w 6722616589270222698
      // 0de: lload 6
      // 0e0: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/dO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: athrow
      // 0e6: bipush 0
      // 0e7: goto 0f6
      // 0ea: ldc2_w 6722616589270222698
      // 0ed: lload 6
      // 0ef: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/dO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: bipush 1
      // 0f6: ldc2_w 6722690296561383417
      // 0f9: lload 6
      // 0fb: invokedynamic $ (ZJJ)V bsm=a/dO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: return
      // try (27 -> 55): 60 java/lang/Throwable
      // try (61 -> 65): 66 java/lang/Throwable
      // try (70 -> 72): 73 java/lang/Throwable
      // try (91 -> 97): 98 java/lang/Throwable
      // try (95 -> 104): 104 java/lang/Throwable
   }

   public @Nullable mz A() {
      return this.D;
   }

   public boolean E(int param1, mz param2, mz param3, mz param4, TU param5, iK param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/dO.a J
      // 003: ldc2_w 131569270435721
      // 006: lxor
      // 007: lstore 7
      // 009: lload 7
      // 00b: dup2
      // 00c: ldc2_w 72688499788799
      // 00f: lxor
      // 010: lstore 9
      // 012: pop2
      // 013: ldc2_w -2915428135815590352
      // 016: lload 7
      // 018: invokedynamic $ (JJ)Z bsm=a/dO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: aload 6
      // 01f: invokevirtual a/iK.C ()La/GH;
      // 022: astore 12
      // 024: istore 11
      // 026: aload 12
      // 028: iload 1
      // 029: i2d
      // 02a: invokevirtual a/GH.r (D)La/GH;
      // 02d: aload 2
      // 02e: invokevirtual a/GH.f (La/mz;)La/GH;
      // 031: aload 3
      // 032: invokevirtual a/GH.f (La/mz;)La/GH;
      // 035: aload 4
      // 037: invokevirtual a/GH.f (La/mz;)La/GH;
      // 03a: aload 5
      // 03c: invokevirtual a/GH.w (La/TU;)La/GH;
      // 03f: pop
      // 040: aload 6
      // 042: aload 12
      // 044: invokevirtual a/iK.s (La/GH;)V
      // 047: aload 12
      // 049: aload 12
      // 04b: invokevirtual a/GH.u ()I
      // 04e: aload 12
      // 050: invokevirtual a/GH.K ()Ljava/lang/foreign/MemorySegment;
      // 053: aload 0
      // 054: getfield a/dO.u Ljava/lang/foreign/MemorySegment;
      // 057: aload 0
      // 058: getfield a/dO.i I
      // 05b: aload 0
      // 05c: getfield a/dO.Y Ljava/lang/foreign/MemorySegment;
      // 05f: invokestatic a/vI.L (ILjava/lang/foreign/MemorySegment;Ljava/lang/foreign/MemorySegment;ILjava/lang/foreign/MemorySegment;)I
      // 062: invokevirtual a/GH.I (I)I
      // 065: iload 11
      // 067: ifne 08b
      // 06a: bipush 1
      // 06b: if_icmpne 08e
      // 06e: goto 07c
      // 071: ldc2_w -2915278652680499797
      // 074: lload 7
      // 076: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/dO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: athrow
      // 07c: bipush 1
      // 07d: goto 08b
      // 080: ldc2_w -2915278652680499797
      // 083: lload 7
      // 085: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/dO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: goto 08f
      // 08e: bipush 0
      // 08f: istore 13
      // 091: aload 0
      // 092: lload 9
      // 094: bipush 1
      // 095: anewarray 4
      // 098: dup_x2
      // 099: dup_x2
      // 09a: pop
      // 09b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09e: bipush 0
      // 09f: swap
      // 0a0: aastore
      // 0a1: invokevirtual a/dO.Z ([Ljava/lang/Object;)V
      // 0a4: iload 13
      // 0a6: istore 14
      // 0a8: aload 12
      // 0aa: iload 11
      // 0ac: ifne 0c2
      // 0af: ifnull 0c5
      // 0b2: goto 0c0
      // 0b5: ldc2_w -2915278652680499797
      // 0b8: lload 7
      // 0ba: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/dO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: athrow
      // 0c0: aload 12
      // 0c2: invokevirtual a/GH.close ()V
      // 0c5: iload 14
      // 0c7: iload 11
      // 0c9: ifeq 101
      // 0cc: ldc2_w -2915203254992878868
      // 0cf: lload 7
      // 0d1: invokedynamic $ (JJ)Z bsm=a/dO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: ifeq 0f6
      // 0d9: goto 0e7
      // 0dc: ldc2_w -2915278652680499797
      // 0df: lload 7
      // 0e1: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/dO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: athrow
      // 0e7: bipush 0
      // 0e8: goto 0f7
      // 0eb: ldc2_w -2915278652680499797
      // 0ee: lload 7
      // 0f0: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/dO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: athrow
      // 0f6: bipush 1
      // 0f7: ldc2_w -2915491390320511786
      // 0fa: lload 7
      // 0fc: invokedynamic $ (ZJJ)V bsm=a/dO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: ireturn
      // 102: astore 13
      // 104: iload 11
      // 106: ifne 121
      // 109: aload 12
      // 10b: ifnull 12d
      // 10e: goto 11c
      // 111: ldc2_w -2915278652680499797
      // 114: lload 7
      // 116: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/dO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: aload 12
      // 11e: invokevirtual a/GH.close ()V
      // 121: goto 12d
      // 124: astore 14
      // 126: aload 13
      // 128: aload 14
      // 12a: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 12d: aload 13
      // 12f: athrow
      // try (48 -> 56): 57 java/lang/Throwable
      // try (17 -> 50): 51 java/lang/Throwable
      // try (17 -> 78): 112 java/lang/Throwable
      // try (113 -> 117): 118 java/lang/Throwable
      // try (92 -> 103): 103 java/lang/Throwable
      // try (89 -> 96): 97 java/lang/Throwable
      // try (78 -> 82): 83 java/lang/Throwable
      // try (122 -> 124): 125 java/lang/Throwable
   }

   public void t() {
      long var1 = a ^ 58704861084045L;
      this.Y.fill((byte)0);
      this.u = MemorySegment.NULL;
      this.i = (int)b;
      this.D = null;
   }

   private void Z(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;

      dO var10000;
      mz var10001;
      label17: {
         try {
            var10000 = this;
            if (this.Y.get(ValueLayout.JAVA_INT, a<"c">(20875, 5693753649106796553L ^ var2)) == 0) {
               var10001 = null;
               break label17;
            }
         } catch (Pl var4) {
            throw b<"$">(var4, 2626874615087562325L, var2);
         }

         var10001 = new mz(
            this.Y.getAtIndex(ValueLayout.JAVA_DOUBLE, 0L),
            this.Y.getAtIndex(ValueLayout.JAVA_DOUBLE, 1L),
            this.Y.getAtIndex(ValueLayout.JAVA_DOUBLE, a<"c">(4315, 6952644467441959258L ^ var2))
         );
      }

      var10000.D = var10001;
   }

   static {
      a();
      long var11 = a ^ 120568018437383L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var15 = 1553241332972130655L;
      byte[] var17 = var13.doFinal(
         new byte[]{
            (byte)(var15 >>> 56),
            (byte)(var15 >>> 48),
            (byte)(var15 >>> 40),
            (byte)(var15 >>> 32),
            (byte)(var15 >>> 24),
            (byte)(var15 >>> 16),
            (byte)(var15 >>> 8),
            (byte)var15
         }
      );
      long var24 = (var17[0] & 255L) << 56
         | (var17[1] & 255L) << 48
         | (var17[2] & 255L) << 40
         | (var17[3] & 255L) << 32
         | (var17[4] & 255L) << 24
         | (var17[5] & 255L) << 16
         | (var17[6] & 255L) << 8
         | var17[7] & 255L;
      int var10001 = -1;
      b = var24;
      e = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "Ëº\u0015§ûþ1\u00add\bû\n0ÀK2";
      int var5 = "Ëº\u0015§ûþ1\u00add\bû\n0ÀK2".length();
      byte var2 = 0;

      label29:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var20 = var6;
         var10001 = var3++;
         long var26 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var29 = -1;

         while (true) {
            long var8 = var26;
            byte[] var10 = var0.doFinal(
               new byte[]{
                  (byte)(var8 >>> 56),
                  (byte)(var8 >>> 48),
                  (byte)(var8 >>> 40),
                  (byte)(var8 >>> 32),
                  (byte)(var8 >>> 24),
                  (byte)(var8 >>> 16),
                  (byte)(var8 >>> 8),
                  (byte)var8
               }
            );
            long var31 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var29) {
               case 0:
                  var20[var10001] = var31;
                  if (var2 >= var5) {
                     c = var6;
                     d = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var20[var10001] = var31;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "é\u0091Ùõ+4%\fh\u0001\bÂ\u0095\u0092\u0082¶";
                  var5 = "é\u0091Ùõ+4%\fh\u0001\bÂ\u0095\u0092\u0082¶".length();
                  var2 = 0;
            }

            byte var23 = var2;
            var2 += 8;
            var7 = var4.substring(var23, var2).getBytes("ISO-8859-1");
            var20 = var6;
            var10001 = var3++;
            var26 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var29 = 0;
         }
      }
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static long a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13813;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = d.get(var14);
      if (var10000 != null) {
         return (Long)var10000;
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
      long var5 = c[var3];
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
      Object[] var9 = (Object[])e.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/dO", var15);
      }

      long var16 = (var10[0] & 255L) << 56
         | (var10[1] & 255L) << 48
         | (var10[2] & 255L) << 40
         | (var10[3] & 255L) << 32
         | (var10[4] & 255L) << 24
         | (var10[5] & 255L) << 16
         | (var10[6] & 255L) << 8
         | var10[7] & 255L;
      Long var17 = var16;
      var10000 = d.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Long)var10000;
   }

   private static long a(int var0, long var1, long var3, int var5, long var6) {
      if (var0 == var5 && var1 == var6) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static long a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = a(var4, var5);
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
         throw new RuntimeException("a/dO" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 41;
         case 1 -> 4;
         case 2 -> 19;
         case 3 -> 29;
         case 4 -> 59;
         case 5 -> 43;
         case 6 -> 31;
         case 7 -> 54;
         case 8 -> 51;
         case 9 -> 23;
         case 10 -> 17;
         case 11 -> 7;
         case 12 -> 6;
         case 13 -> 33;
         case 14 -> 16;
         case 15 -> 14;
         case 16 -> 37;
         case 17 -> 11;
         case 18 -> 56;
         case 19 -> 5;
         case 20 -> 27;
         case 21 -> 39;
         case 22 -> 48;
         case 23 -> 20;
         case 24 -> 34;
         case 25 -> 15;
         case 26 -> 26;
         case 27 -> 28;
         case 28 -> 10;
         case 29 -> 18;
         case 30 -> 9;
         case 31 -> 24;
         case 32 -> 53;
         case 33 -> 38;
         case 34 -> 21;
         case 35 -> 60;
         case 36 -> 57;
         case 37 -> 55;
         case 38 -> 42;
         case 39 -> 47;
         case 40 -> 35;
         case 41 -> 8;
         case 42 -> 46;
         case 43 -> 50;
         case 44 -> 25;
         case 45 -> 40;
         case 46 -> 45;
         case 47 -> 44;
         case 48 -> 52;
         case 49 -> 63;
         case 50 -> 12;
         case 51 -> 1;
         case 52 -> 32;
         case 53 -> 58;
         case 54 -> 49;
         case 55 -> 22;
         case 56 -> 30;
         case 57 -> 2;
         case 58 -> 3;
         case 59 -> 36;
         case 60 -> 62;
         case 61 -> 61;
         case 62 -> 0;
         default -> 13;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "\u001f\u0014ND\u0000";
      f[1] = boolean.class;
      g[1] = "java/lang/Boolean";
      f[2] = "$L\u0006v";
      f[3] = "@B+\u001c\u00172KM:Sm6XL*\u001c[2O";
      f[4] = "i;\tl";
      f[5] = void.class;
      g[5] = "java/lang/Void";
      f[6] = ":\\S\u0014\u0001\u001e1SB[`\u0010:XF\u0001";
      f[7] = "c`~\u0000\u0010t\"'6Xo\u0002YduA\u0000,g\"1Io";
      f[8] = "m2H\b\u007fxmc@qu\u001fw6H\u001e}!1r@q";
      f[9] = "MQN\u0001Yq\f\u0016\u0006Y&6wUE@I)I\u0013\u0001H&u\u0011K\f\u0002O5\u0007S\u0011:";
      f[10] = "JQT{i\u0018IPT$\u0000\u0016s\u0004A}g\u000e\u0003O\u001f}c\u007fIQ\u0010$q\u000f\u0002\u000f\u0010 \u0000";
      f[11] = "_=?{%L_l7\u0002\u000f+E9?m'\u0015\u0003}7\u0002{M[p}k;[CmE";
      f[12] = "A\u00125[?\u0002AC=\"%e[\u00165M=[\u001dR=\"";
      f[13] = "~|\u001ejVl?;V2)3Dx\u0015+F4z>Q#)";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, dO.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(492472126434718L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(492472126434718L, 0L);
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
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(492472126434718L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 181 && var8 != 186 && var8 != 'a' && var8 != 'y') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 163) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == '$') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 181) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 186) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'a') {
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
         throw new RuntimeException("a/dO" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
