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
import java.util.Objects;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class _u implements L_ {
   private final il A;
   private final wg w;
   private int C;
   private int Z;
   private int m;
   private @Nullable rN G;
   private static final long a = odd.eh(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[40];
   private static final String[] f = new String[40];

   public _u(il var1) {
      long var2 = a ^ 84180066611419L;
      super();
      this.w = new wg();
      this.C = a<"t">(22302, 4459346694573056191L ^ var2);
      this.A = Objects.requireNonNull(var1, null);
   }

   @Override
   public boolean H(int var1, int var2) {
      long var3 = a ^ 45858363848225L;
      return b<"Î">(this.A, var1, var2, 5625874983003238137L, var3);
   }

   @Override
   public boolean x(int param1, int param2, int param3, Predicate<i9> param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_u.a J
      // 03: ldc2_w 28923701293596
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w 729747460884440805
      // 0c: lload 5
      // 0e: invokedynamic l (JJ)[La/AY; bsm=a/_u.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: aload 0
      // 14: iload 1
      // 15: iload 2
      // 16: iload 3
      // 17: ldc2_w 729990387663847537
      // 1a: lload 5
      // 1c: invokedynamic Î (Ljava/lang/Object;IIIJJ)La/rN; bsm=a/_u.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: astore 8
      // 23: astore 7
      // 25: aload 8
      // 27: aload 7
      // 29: ifnull 3f
      // 2c: ifnull 95
      // 2f: goto 3d
      // 32: ldc2_w 733665698636121919
      // 35: lload 5
      // 37: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/_u.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 8
      // 3f: aload 7
      // 41: ifnull 6f
      // 44: ldc2_w 733211684409635089
      // 47: lload 5
      // 49: invokedynamic Î (Ljava/lang/Object;JJ)Z bsm=a/_u.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: ifne 95
      // 51: goto 5f
      // 54: ldc2_w 733665698636121919
      // 57: lload 5
      // 59: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/_u.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: aload 8
      // 61: goto 6f
      // 64: ldc2_w 733665698636121919
      // 67: lload 5
      // 69: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/_u.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: aload 4
      // 71: ldc2_w 734036896795164852
      // 74: lload 5
      // 76: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/_u.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: aload 7
      // 7d: ifnull 92
      // 80: ifeq 95
      // 83: goto 91
      // 86: ldc2_w 733665698636121919
      // 89: lload 5
      // 8b: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/_u.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: athrow
      // 91: bipush 1
      // 92: goto 96
      // 95: bipush 0
      // 96: ireturn
      // try (16 -> 20): 21 a/Pl
      // try (26 -> 32): 33 a/Pl
      // try (28 -> 38): 39 a/Pl
      // try (43 -> 50): 51 a/Pl
   }

   @Override
   public i9 B(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_u.a J
      // 03: ldc2_w 131968308537764
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 1268035128200052061
      // 0c: lload 4
      // 0e: invokedynamic l (JJ)[La/AY; bsm=a/_u.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: aload 0
      // 14: iload 1
      // 15: bipush 4
      // 16: ishr
      // 17: iload 2
      // 18: bipush 4
      // 19: ishr
      // 1a: iload 3
      // 1b: bipush 4
      // 1c: ishr
      // 1d: ldc2_w 1268062550255295433
      // 20: lload 4
      // 22: invokedynamic Î (Ljava/lang/Object;IIIJJ)La/rN; bsm=a/_u.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: astore 7
      // 29: astore 6
      // 2b: aload 7
      // 2d: aload 6
      // 2f: ifnull 7b
      // 32: ifnonnull 79
      // 35: goto 43
      // 38: ldc2_w 1267450315499527303
      // 3b: lload 4
      // 3d: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/_u.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: ldc2_w 1266871409205233188
      // 46: lload 4
      // 48: invokedynamic l (JJ)La/ia; bsm=a/_u.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: ldc2_w 1268296346511135252
      // 50: lload 4
      // 52: invokedynamic Î (Ljava/lang/Object;JJ)La/CE3; bsm=a/_u.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: ldc2_w 1267348341075584051
      // 5a: lload 4
      // 5c: invokedynamic Z (JJ)La/CNM; bsm=a/_u.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: ldc2_w 1268248493144194815
      // 64: lload 4
      // 66: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i9; bsm=a/_u.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: goto b5
      // 6e: ldc2_w 1267450315499527303
      // 71: lload 4
      // 73: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/_u.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: aload 7
      // 7b: iload 1
      // 7c: sipush 13313
      // 7f: ldc2_w 6721598698271267550
      // 82: lload 4
      // 84: lxor
      // 85: invokedynamic t (IJ)I bsm=a/_u.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: iand
      // 8b: iload 2
      // 8c: sipush 13313
      // 8f: ldc2_w 6721598698271267550
      // 92: lload 4
      // 94: lxor
      // 95: invokedynamic t (IJ)I bsm=a/_u.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: iand
      // 9b: iload 3
      // 9c: sipush 13313
      // 9f: ldc2_w 6721598698271267550
      // a2: lload 4
      // a4: lxor
      // a5: invokedynamic t (IJ)I bsm=a/_u.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: iand
      // ab: ldc2_w 1267216674882311317
      // ae: lload 4
      // b0: invokedynamic Î (Ljava/lang/Object;IIIJJ)La/i9; bsm=a/_u.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: areturn
      // try (22 -> 26): 27 a/Pl
      // try (25 -> 44): 44 a/Pl
   }

   @Override
   public @Nullable rM u(int var1, int var2, int var3) {
      long var4 = a ^ 36103307576671L;
      return b<"Î">(this.A, var1, var2, var3, 4425972690064537023L, var4);
   }

   @Override
   public int y(int var1, int var2, int var3) {
      long var4 = a ^ 8245259657177L;
      return b<"Î">(this.A, b<"Z">(2875965014844181733L, var4), b<"Î">(this.w, var1, var2, var3, 2874461248153930761L, var4), 2874838177389156377L, var4);
   }

   private @Nullable rN h(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/_u.a J
      // 003: ldc2_w 104394619731430
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w 5033566220847933727
      // 00c: lload 4
      // 00e: invokedynamic l (JJ)[La/AY; bsm=a/_u.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 6
      // 015: iload 1
      // 016: aload 0
      // 017: aload 6
      // 019: ifnull 0a1
      // 01c: getfield a/_u.C I
      // 01f: if_icmpne 082
      // 022: goto 030
      // 025: ldc2_w 5031864029456435397
      // 028: lload 4
      // 02a: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/_u.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: athrow
      // 030: iload 2
      // 031: aload 0
      // 032: aload 6
      // 034: ifnull 0a1
      // 037: goto 045
      // 03a: ldc2_w 5031864029456435397
      // 03d: lload 4
      // 03f: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/_u.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: athrow
      // 045: getfield a/_u.Z I
      // 048: if_icmpne 082
      // 04b: goto 059
      // 04e: ldc2_w 5031864029456435397
      // 051: lload 4
      // 053: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/_u.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: athrow
      // 059: iload 3
      // 05a: aload 0
      // 05b: aload 6
      // 05d: ifnull 0a1
      // 060: goto 06e
      // 063: ldc2_w 5031864029456435397
      // 066: lload 4
      // 068: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/_u.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: getfield a/_u.m I
      // 071: if_icmpeq 113
      // 074: goto 082
      // 077: ldc2_w 5031864029456435397
      // 07a: lload 4
      // 07c: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/_u.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: aload 0
      // 083: iload 1
      // 084: putfield a/_u.C I
      // 087: aload 0
      // 088: iload 2
      // 089: putfield a/_u.Z I
      // 08c: aload 0
      // 08d: iload 3
      // 08e: putfield a/_u.m I
      // 091: iload 2
      // 092: aload 0
      // 093: goto 0a1
      // 096: ldc2_w 5031864029456435397
      // 099: lload 4
      // 09b: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/_u.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: getfield a/_u.A La/il;
      // 0a4: ldc2_w 5031968894997058885
      // 0a7: lload 4
      // 0a9: invokedynamic Î (Ljava/lang/Object;JJ)I bsm=a/_u.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: isub
      // 0af: istore 7
      // 0b1: aload 0
      // 0b2: iload 7
      // 0b4: aload 6
      // 0b6: ifnull 0cc
      // 0b9: iflt 0dd
      // 0bc: goto 0ca
      // 0bf: ldc2_w 5031864029456435397
      // 0c2: lload 4
      // 0c4: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/_u.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: athrow
      // 0ca: iload 7
      // 0cc: aload 0
      // 0cd: getfield a/_u.A La/il;
      // 0d0: ldc2_w 5033470038396812434
      // 0d3: lload 4
      // 0d5: invokedynamic Î (Ljava/lang/Object;JJ)I bsm=a/_u.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: if_icmplt 0ec
      // 0dd: aconst_null
      // 0de: goto 110
      // 0e1: ldc2_w 5031864029456435397
      // 0e4: lload 4
      // 0e6: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/_u.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: athrow
      // 0ec: aload 0
      // 0ed: getfield a/_u.A La/il;
      // 0f0: iload 1
      // 0f1: iload 3
      // 0f2: ldc2_w 5033502384264436693
      // 0f5: lload 4
      // 0f7: invokedynamic Î (Ljava/lang/Object;IIJJ)La/oH; bsm=a/_u.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: ldc2_w 5032144121018815355
      // 0ff: lload 4
      // 101: invokedynamic Î (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/_u.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: iload 7
      // 108: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 10d: checkcast a/rN
      // 110: putfield a/_u.G La/rN;
      // 113: aload 0
      // 114: getfield a/_u.G La/rN;
      // 117: areturn
      // try (8 -> 14): 15 a/Pl
      // try (12 -> 23): 24 a/Pl
      // try (19 -> 30): 31 a/Pl
      // try (28 -> 39): 40 a/Pl
      // try (35 -> 46): 47 a/Pl
      // try (44 -> 62): 63 a/Pl
      // try (73 -> 78): 79 a/Pl
      // try (84 -> 92): 92 a/Pl
   }

   static {
      a();
      long var0 = a ^ 86793391645358L;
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
      String var6 = "j\u0083]|úÐûz3\u00ad¡\u001c\u0094=Ó\u0001";
      int var7 = "j\u0083]|úÐûz3\u00ad¡\u001c\u0094=Ó\u0001".length();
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

      b = var8;
      c = new ConcurrentHashMap();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 32591;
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
         throw new RuntimeException("a/_u", var15);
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
         throw new RuntimeException("a/_u" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 59;
         case 1 -> 1;
         case 2 -> 47;
         case 3 -> 31;
         case 4 -> 23;
         case 5 -> 45;
         case 6 -> 4;
         case 7 -> 29;
         case 8 -> 48;
         case 9 -> 54;
         case 10 -> 16;
         case 11 -> 43;
         case 12 -> 34;
         case 13 -> 20;
         case 14 -> 0;
         case 15 -> 39;
         case 16 -> 50;
         case 17 -> 24;
         case 18 -> 6;
         case 19 -> 2;
         case 20 -> 21;
         case 21 -> 18;
         case 22 -> 11;
         case 23 -> 37;
         case 24 -> 61;
         case 25 -> 13;
         case 26 -> 25;
         case 27 -> 41;
         case 28 -> 17;
         case 29 -> 58;
         case 30 -> 40;
         case 31 -> 30;
         case 32 -> 60;
         case 33 -> 57;
         case 34 -> 63;
         case 35 -> 51;
         case 36 -> 55;
         case 37 -> 36;
         case 38 -> 42;
         case 39 -> 49;
         case 40 -> 27;
         case 41 -> 10;
         case 42 -> 44;
         case 43 -> 52;
         case 44 -> 15;
         case 45 -> 7;
         case 46 -> 22;
         case 47 -> 62;
         case 48 -> 28;
         case 49 -> 14;
         case 50 -> 38;
         case 51 -> 56;
         case 52 -> 3;
         case 53 -> 53;
         case 54 -> 32;
         case 55 -> 33;
         case 56 -> 12;
         case 57 -> 26;
         case 58 -> 8;
         case 59 -> 9;
         case 60 -> 35;
         case 61 -> 5;
         case 62 -> 46;
         default -> 19;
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
      e[0] = "J\u00102g";
      e[1] = "\u0016Ll@";
      e[2] = int.class;
      f[2] = "java/lang/Integer";
      e[3] = "I7\u000f4";
      e[4] = "?_\u00167";
      e[5] = "\f\u0013q\u001d";
      e[6] = "T\u001f\u001b?+1J\u0017\u0001pI-M\n";
      e[7] = "^J2(";
      e[8] = "l\u0019\u0005#";
      e[9] = "5\u0006bZ";
      e[10] = "\u0016<)>4dv";
      e[11] = "\u0014tnW";
      e[12] = boolean.class;
      f[12] = "java/lang/Boolean";
      e[13] = "\b>\u000e@d{\u00166\u0014\u000f,{\f<\fH%`L\u000f\nD.g\u0001>\fD";
      e[14] = "\u001c\\`f";
      e[15] = "nQ\u0001-";
      e[16] = "KF(:";
      e[17] = "\u001f:>\n+";
      e[18] = "\u001ef\u0019\u0018\u001b";
      e[19] = "B$\u0017\u0015";
      e[20] = "$,\u001bDFr/#\n\u000b'|$(\u000eQ";
      e[21] = "\u001f\u0012\u0006g&\u0019\u001e\u0005\u0007\r?v\u001f\u0012\u0006g&\u0019\u001e\u0005\u0007";
      e[22] = "pBV[\u0014\u001a)M\u001b\u0006x8\u0019A\r\r\u001f\u0012}\u0018\u0002@B~";
      e[23] = "PPI~0(\fM\u0012n^Zo\u001aIg9a\u0017\u0014Ao&\u0010";
      e[24] = "VQ\u000eu^GSA_`gkl\t\u000e!\u0019R\u000fWPuV;V\u000b\ba\u000eX\bU\\.g\u0001T\rHv\u0004_\nY\u0007\u001f\u000bC\fIK.[PTS6";
      e[25] = "\"\u0000cYM\u0005'\u00102Lt\u0019\u0018Xc\r\n\u0010{\u0006=YEy";
      e[26] = "hYR1\u0019X\"\u0001\u0006.g=S\u0005\u0006$\u000e\u001dlE\r|\u001eb";
      e[27] = "z_]Xj$&B\u0006H\u0004QE\u0014WC~e?BA^~\u001cuA]Bud{IU]\u0004";
      e[28] = "N'8p\u001b\"K7ie\"'t\u007f8$\\7\u0017!fp\u0013^N}>dK=\u0010#j+\"n\u0010!gkZ`\u0018)x\u001a";
      e[29] = "Kb%7\u0013_\u0017\u007f~'}\u0003t\"yt\u0003\u000e\u0017|' LgN \u007f4\u0014\u0004\u0010~+{}]L&?#\u001e\u0003\u0012rpJ\u0014\u0002\u000f&(+\u0007Z\u0004hA";
      e[30] = "V-\u0000x-!\u001b:\u0018}T9k~\u0005i?k\u00108H#)PV>\npo+\u0010s@fT";
      e[31] = "\u001b\u0010F\u0013{a\u000e\fJ\u0015CM\nrA\t;{\u001d\u001eG\r=d";
      e[32] = "#\u000b\u000fImNzVJ\u001f\u0014D\u001a\n\u000eHjKyTP\u001c%\" \b\b\b}A~V\\G\u0014\u0018\"\u000eH\u001fwF|Z\u0007v-\u0019#\u000fO\u001atDfY6";
      e[33] = "xQu@c/5FmE\u001a>E\u00055\u001dd7&[kI+^\u007f\u00073]s=!Yg\u0012\u001ad}\u0001sJy:#U<#%$!Bc\u001by9zR\r";
      e[34] = "\\:\u001e\u001a\u0015\u0003\u00055SGy\u00185;^\u0007\u001c\u000e[?\u0014\u0000\u0014g";
      e[35] = "*\t>]%2.C9UL\u0002A\u0012;@=0-\u0014?F\"\\(\u001d?\u0006%=;E4HL";
      e[36] = "\u0011'\u0006v\u0006r\u00147Wc?`+\u007f\u0006\"AgH!Xv\u000e\u000e";
      e[37] = "n44?E\u001ek$e*|.T1ah\u0016\u0007;0vi|Yh809L\u0001863UFZj(e6\u0018\u0004>g\f";
      e[38] = "7o<fLX7c:8%k\t?:bUYfnmy\u001c(";
      e[39] = "h[8K\u0002\tmKi^;\u0010R\u00038\u001fE\u001c1]fK\nuh\u0001>_R\u00166_j\u0010;N2\u0002|_\u0001\u0004jVc!";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, _u.class.getClassLoader());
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
            var12 = b(1407686354145753L, 0L);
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
            var23 = b(1407686354145753L, 0L);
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
            var23 = b(1407686354145753L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 208 && var8 != 205 && var8 != 'Z' && var8 != 225) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 206) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'l') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 208) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 205) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Z') {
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
         throw new RuntimeException("a/_u" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
