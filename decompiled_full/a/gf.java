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

public class gf {
   private static final int N;
   private final double[] w;
   private final double[] H;
   private final int[] f;
   private final int[] Q;
   private int v;
   private int l;
   private static final long a = odd.vq(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[7];
   private static final String[] g = new String[7];

   public gf() {
      long var1 = a ^ 35318596106731L;
      super();
      this.w = new double[a<"y">(2344, 6467828617050368426L ^ var1)];
      this.H = new double[a<"y">(20518, 3258582213118193829L ^ var1)];
      this.f = new int[a<"y">(20518, 3258582213118193829L ^ var1)];
      this.Q = new int[a<"y">(20518, 3258582213118193829L ^ var1)];
   }

   int V(Object[] param1) {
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
      // 00e: checkcast a/CNw
      // 011: astore 4
      // 013: pop
      // 014: getstatic a/gf.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w 95075376281039
      // 01f: lxor
      // 020: lstore 5
      // 022: pop2
      // 023: ldc2_w 493327613096343284
      // 026: lload 2
      // 027: invokedynamic î (JJ)[Ljava/lang/String; bsm=a/gf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: aload 4
      // 02e: invokevirtual a/CNw.y ()I
      // 031: istore 8
      // 033: astore 7
      // 035: bipush 0
      // 036: istore 9
      // 038: iload 9
      // 03a: aload 0
      // 03b: getfield a/gf.v I
      // 03e: if_icmpge 0ed
      // 041: aload 0
      // 042: ldc2_w 6353420983494823927
      // 045: lload 2
      // 046: lcmp
      // 047: ifle 08d
      // 04a: aload 7
      // 04c: ifnonnull 08d
      // 04f: getfield a/gf.Q [I
      // 052: iload 9
      // 054: iaload
      // 055: lload 2
      // 056: lconst_1
      // 057: lcmp
      // 058: ifle 114
      // 05b: aload 7
      // 05d: ifnonnull 114
      // 060: goto 06d
      // 063: ldc2_w 493283981032809097
      // 066: lload 2
      // 067: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/gf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: athrow
      // 06d: iload 8
      // 06f: if_icmpne 0e5
      // 072: goto 07f
      // 075: ldc2_w 493283981032809097
      // 078: lload 2
      // 079: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/gf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: aload 0
      // 080: goto 08d
      // 083: ldc2_w 493283981032809097
      // 086: lload 2
      // 087: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/gf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: aload 7
      // 08f: lload 2
      // 090: lconst_0
      // 091: lcmp
      // 092: ifle 0bd
      // 095: ifnonnull 0de
      // 098: aload 0
      // 099: getfield a/gf.f [I
      // 09c: iload 9
      // 09e: iaload
      // 09f: aload 4
      // 0a1: lload 5
      // 0a3: bipush 3
      // 0a4: anewarray 4
      // 0a7: dup_x2
      // 0a8: dup_x2
      // 0a9: pop
      // 0aa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ad: bipush 2
      // 0ae: swap
      // 0af: aastore
      // 0b0: dup_x1
      // 0b1: swap
      // 0b2: bipush 1
      // 0b3: swap
      // 0b4: aastore
      // 0b5: dup_x1
      // 0b6: swap
      // 0b7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ba: bipush 0
      // 0bb: swap
      // 0bc: aastore
      // 0bd: invokevirtual a/gf.H ([Ljava/lang/Object;)Z
      // 0c0: ifeq 0e5
      // 0c3: goto 0d0
      // 0c6: ldc2_w 493283981032809097
      // 0c9: lload 2
      // 0ca: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/gf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: aload 0
      // 0d1: goto 0de
      // 0d4: ldc2_w 493283981032809097
      // 0d7: lload 2
      // 0d8: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/gf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: getfield a/gf.f [I
      // 0e1: iload 9
      // 0e3: iaload
      // 0e4: ireturn
      // 0e5: iinc 9 1
      // 0e8: aload 7
      // 0ea: ifnull 038
      // 0ed: lload 2
      // 0ee: lconst_1
      // 0ef: lcmp
      // 0f0: iflt 041
      // 0f3: aload 0
      // 0f4: getfield a/gf.l I
      // 0f7: lload 2
      // 0f8: ldc2_w 3603557198117961121
      // 0fb: lcmp
      // 0fc: ifgt 107
      // 0ff: aload 7
      // 101: ifnonnull 12f
      // 104: iload 8
      // 106: iadd
      // 107: goto 114
      // 10a: ldc2_w 493283981032809097
      // 10d: lload 2
      // 10e: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/gf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: athrow
      // 114: aload 0
      // 115: getfield a/gf.H [D
      // 118: arraylength
      // 119: if_icmple 128
      // 11c: bipush -1
      // 11d: ireturn
      // 11e: ldc2_w 493283981032809097
      // 121: lload 2
      // 122: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/gf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: aload 0
      // 129: getfield a/gf.l I
      // 12c: istore 9
      // 12e: bipush 0
      // 12f: istore 10
      // 131: iload 10
      // 133: iload 8
      // 135: if_icmpge 1b6
      // 138: iload 9
      // 13a: iload 10
      // 13c: iadd
      // 13d: lload 2
      // 13e: lconst_1
      // 13f: lcmp
      // 140: iflt 1e3
      // 143: bipush 4
      // 144: imul
      // 145: istore 11
      // 147: aload 7
      // 149: aload 0
      // 14a: getfield a/gf.w [D
      // 14d: iload 11
      // 14f: aload 4
      // 151: iload 10
      // 153: invokevirtual a/CNw.T (I)D
      // 156: dastore
      // 157: aload 0
      // 158: getfield a/gf.w [D
      // 15b: iload 11
      // 15d: bipush 1
      // 15e: iadd
      // 15f: aload 4
      // 161: iload 10
      // 163: invokevirtual a/CNw.K (I)D
      // 166: dastore
      // 167: ifnonnull 1e1
      // 16a: aload 0
      // 16b: getfield a/gf.w [D
      // 16e: iload 11
      // 170: bipush 2
      // 171: iadd
      // 172: aload 4
      // 174: iload 10
      // 176: invokevirtual a/CNw.m (I)D
      // 179: dastore
      // 17a: aload 7
      // 17c: aload 0
      // 17d: getfield a/gf.w [D
      // 180: iload 11
      // 182: bipush 3
      // 183: iadd
      // 184: aload 4
      // 186: iload 10
      // 188: invokevirtual a/CNw.F (I)D
      // 18b: dastore
      // 18c: aload 0
      // 18d: getfield a/gf.H [D
      // 190: iload 9
      // 192: iload 10
      // 194: iadd
      // 195: aload 4
      // 197: iload 10
      // 199: invokevirtual a/CNw.P (I)D
      // 19c: dastore
      // 19d: iinc 10 1
      // 1a0: ifnull 131
      // 1a3: lload 2
      // 1a4: lconst_0
      // 1a5: lcmp
      // 1a6: ifle 147
      // 1a9: goto 1b6
      // 1ac: ldc2_w 493283981032809097
      // 1af: lload 2
      // 1b0: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/gf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: athrow
      // 1b6: aload 0
      // 1b7: getfield a/gf.f [I
      // 1ba: aload 0
      // 1bb: getfield a/gf.v I
      // 1be: iload 9
      // 1c0: iastore
      // 1c1: aload 0
      // 1c2: getfield a/gf.Q [I
      // 1c5: aload 0
      // 1c6: getfield a/gf.v I
      // 1c9: iload 8
      // 1cb: iastore
      // 1cc: aload 0
      // 1cd: dup
      // 1ce: getfield a/gf.v I
      // 1d1: bipush 1
      // 1d2: iadd
      // 1d3: putfield a/gf.v I
      // 1d6: aload 0
      // 1d7: dup
      // 1d8: getfield a/gf.l I
      // 1db: iload 8
      // 1dd: iadd
      // 1de: putfield a/gf.l I
      // 1e1: iload 9
      // 1e3: ireturn
      // try (36 -> 52): 53 a/Pl
      // try (43 -> 59): 60 a/Pl
      // try (57 -> 65): 66 a/Pl
      // try (70 -> 104): 105 a/Pl
      // try (76 -> 110): 111 a/Pl
      // try (122 -> 136): 137 a/Pl
      // try (141 -> 147): 147 a/Pl
      // try (169 -> 217): 222 a/Pl
   }

   int P(Object[] var1) {
      return this.l;
   }

   void A(Object[] var1) {
      RE var4 = (RE)var1[0];
      long var2 = (Long)var1[1];
      var2 = a ^ var2;
      long var5 = var2 ^ 76328915112406L;
      Object[] var10006 = new Object[]{null, var4, this.w, this.H, this.l};
      var10006[0] = var5;
      Ee.c(var10006);
   }

   void w(Object[] var1) {
      Ee var2 = (Ee)var1[0];
      var2.i(new Object[]{this.w, this.H, this.l});
   }

   void Z(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      this.v = a<"y">(2246, 8208902890503479337L ^ var2);
      this.l = a<"y">(2246, 8208902890503479337L ^ var2);
   }

   private boolean H(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast a/CNw
      // 007: astore 3
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Integer
      // 00e: invokevirtual java/lang/Integer.intValue ()I
      // 011: istore 2
      // 012: dup
      // 013: bipush 2
      // 014: aaload
      // 015: checkcast java/lang/Long
      // 018: invokevirtual java/lang/Long.longValue ()J
      // 01b: lstore 4
      // 01d: pop
      // 01e: getstatic a/gf.a J
      // 021: lload 4
      // 023: lxor
      // 024: lstore 4
      // 026: ldc2_w -4960765544156886261
      // 029: lload 4
      // 02b: invokedynamic î (JJ)[Ljava/lang/String; bsm=a/gf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: bipush 0
      // 031: istore 7
      // 033: astore 6
      // 035: iload 7
      // 037: aload 3
      // 038: invokevirtual a/CNw.y ()I
      // 03b: if_icmpge 149
      // 03e: iload 2
      // 03f: iload 7
      // 041: iadd
      // 042: bipush 4
      // 043: imul
      // 044: aload 6
      // 046: ifnonnull 14a
      // 049: istore 8
      // 04b: aload 0
      // 04c: getfield a/gf.H [D
      // 04f: iload 2
      // 050: iload 7
      // 052: iadd
      // 053: daload
      // 054: aload 3
      // 055: iload 7
      // 057: invokevirtual a/CNw.P (I)D
      // 05a: dcmpl
      // 05b: aload 6
      // 05d: ifnonnull 140
      // 060: ifne 13f
      // 063: goto 071
      // 066: ldc2_w -4960983312661323914
      // 069: lload 4
      // 06b: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/gf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: aload 0
      // 072: getfield a/gf.w [D
      // 075: iload 8
      // 077: daload
      // 078: aload 3
      // 079: iload 7
      // 07b: invokevirtual a/CNw.T (I)D
      // 07e: dcmpl
      // 07f: aload 6
      // 081: ifnonnull 140
      // 084: goto 092
      // 087: ldc2_w -4960983312661323914
      // 08a: lload 4
      // 08c: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/gf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: ifne 13f
      // 095: goto 0a3
      // 098: ldc2_w -4960983312661323914
      // 09b: lload 4
      // 09d: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/gf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: aload 0
      // 0a4: getfield a/gf.w [D
      // 0a7: iload 8
      // 0a9: bipush 1
      // 0aa: iadd
      // 0ab: daload
      // 0ac: aload 3
      // 0ad: iload 7
      // 0af: invokevirtual a/CNw.K (I)D
      // 0b2: dcmpl
      // 0b3: aload 6
      // 0b5: ifnonnull 140
      // 0b8: goto 0c6
      // 0bb: ldc2_w -4960983312661323914
      // 0be: lload 4
      // 0c0: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/gf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: ifne 13f
      // 0c9: goto 0d7
      // 0cc: ldc2_w -4960983312661323914
      // 0cf: lload 4
      // 0d1: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/gf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: athrow
      // 0d7: aload 0
      // 0d8: getfield a/gf.w [D
      // 0db: iload 8
      // 0dd: bipush 2
      // 0de: iadd
      // 0df: daload
      // 0e0: aload 3
      // 0e1: iload 7
      // 0e3: invokevirtual a/CNw.m (I)D
      // 0e6: dcmpl
      // 0e7: aload 6
      // 0e9: ifnonnull 140
      // 0ec: goto 0fa
      // 0ef: ldc2_w -4960983312661323914
      // 0f2: lload 4
      // 0f4: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/gf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: athrow
      // 0fa: ifne 13f
      // 0fd: goto 10b
      // 100: ldc2_w -4960983312661323914
      // 103: lload 4
      // 105: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/gf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: aload 0
      // 10c: getfield a/gf.w [D
      // 10f: iload 8
      // 111: bipush 3
      // 112: iadd
      // 113: daload
      // 114: aload 3
      // 115: iload 7
      // 117: invokevirtual a/CNw.F (I)D
      // 11a: dcmpl
      // 11b: aload 6
      // 11d: ifnonnull 140
      // 120: goto 12e
      // 123: ldc2_w -4960983312661323914
      // 126: lload 4
      // 128: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/gf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: ifeq 141
      // 131: goto 13f
      // 134: ldc2_w -4960983312661323914
      // 137: lload 4
      // 139: invokedynamic î (Ljava/lang/Object;JJ)La/Pl; bsm=a/gf.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: athrow
      // 13f: bipush 0
      // 140: ireturn
      // 141: iinc 7 1
      // 144: aload 6
      // 146: ifnull 035
      // 149: bipush 1
      // 14a: ireturn
      // try (41 -> 54): 55 a/Pl
      // try (53 -> 69): 70 a/Pl
      // try (59 -> 75): 76 a/Pl
      // try (74 -> 92): 93 a/Pl
      // try (80 -> 98): 99 a/Pl
      // try (97 -> 115): 116 a/Pl
      // try (103 -> 121): 122 a/Pl
      // try (120 -> 138): 139 a/Pl
      // try (126 -> 144): 145 a/Pl
   }

   static {
      a();
      long var0 = a ^ 27341694189152L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[4];
      int var5 = 0;
      String var6 = "}G\u0090²\u0091\\°\u008a\u009c£\u008e|ØÙ\u009a\u001c";
      int var7 = "}G\u0090²\u0091\\°\u008a\u009c£\u008e|ØÙ\u009a\u001c".length();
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
                     N = a<"y">(13858, var0 ^ 2335790598613848360L);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "\fZ\u001a¿±X\u0097\u0084ì]?P+\u0092\u008a\u0001";
                  var7 = "\fZ\u001a¿±X\u0097\u0084ì]?P+\u0092\u008a\u0001".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20827;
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
         throw new RuntimeException("a/gf", var15);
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
         throw new RuntimeException("a/gf" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 35;
         case 1 -> 29;
         case 2 -> 49;
         case 3 -> 63;
         case 4 -> 17;
         case 5 -> 10;
         case 6 -> 19;
         case 7 -> 39;
         case 8 -> 23;
         case 9 -> 59;
         case 10 -> 16;
         case 11 -> 33;
         case 12 -> 24;
         case 13 -> 26;
         case 14 -> 37;
         case 15 -> 30;
         case 16 -> 6;
         case 17 -> 13;
         case 18 -> 32;
         case 19 -> 12;
         case 20 -> 20;
         case 21 -> 50;
         case 22 -> 14;
         case 23 -> 40;
         case 24 -> 34;
         case 25 -> 1;
         case 26 -> 42;
         case 27 -> 47;
         case 28 -> 62;
         case 29 -> 36;
         case 30 -> 43;
         case 31 -> 4;
         case 32 -> 44;
         case 33 -> 55;
         case 34 -> 28;
         case 35 -> 18;
         case 36 -> 45;
         case 37 -> 31;
         case 38 -> 25;
         case 39 -> 11;
         case 40 -> 22;
         case 41 -> 48;
         case 42 -> 58;
         case 43 -> 60;
         case 44 -> 38;
         case 45 -> 51;
         case 46 -> 9;
         case 47 -> 46;
         case 48 -> 5;
         case 49 -> 27;
         case 50 -> 21;
         case 51 -> 54;
         case 52 -> 57;
         case 53 -> 41;
         case 54 -> 3;
         case 55 -> 56;
         case 56 -> 8;
         case 57 -> 53;
         case 58 -> 0;
         case 59 -> 15;
         case 60 -> 52;
         case 61 -> 7;
         case 62 -> 2;
         default -> 61;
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
      e[0] = "\"96T";
      e[1] = "\"z.\u0013";
      e[2] = "oKC\u0011";
      e[3] = "A&\u0006O\u001d/4\u0006\r@\f`I\u001e\u001eG\u0005)!";
      e[4] = "0\tb<2X;\u0006ssSV0\rw)";
      e[5] = "W\u0011\u0019@*I\u000eC\u0018,x)\u0007EC\u0012x\u0017X\u001c\u001d\u0013\u0011\u0010\u0007BCE/O^\u001cB,";
      e[6] = "\u0019\u0017fbZ\u0002G\u0004hs%\u0010 S\u007f%UHP\u0000+/Cr";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, gf.class.getClassLoader());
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
            var12 = b(338168639216204L, 0L);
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(338168639216204L, 0L);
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
            var23 = b(338168639216204L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 200 && var8 != 220 && var8 != 170 && var8 != 181) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'g') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 238) {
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
            } else if (var8 == 220) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 170) {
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
         throw new RuntimeException("a/gf" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
