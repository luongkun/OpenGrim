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

class ln {
   private double r;
   private double x;
   private double a;
   private double v;
   private double W;
   private double Z;
   private long w;
   private boolean P;
   private boolean q;
   private boolean t;
   private boolean U;
   private boolean I;
   private boolean S;
   private float M;
   private float u;
   private int j;
   private double m;
   private float F;
   private float i;
   private float J;
   private float p;
   private float g;
   private float b;
   private static final long c = odd.uZ(MethodHandles.lookup().lookupClass());
   private static final long[] d;
   private static final ConcurrentMap e;
   private static final Map f = new HashMap(13);
   private static final long h;
   private static final Object[] k = new Object[20];
   private static final String[] l = new String[20];

   private ln(long var1) {
      var1 = c ^ var1;
      super();
      this.w = h;
      this.I = (boolean)a<"p">(7108, 7651013708079700029L ^ var1);
      this.M = 1.0F;
      this.u = 1.0F;
      this.J = 1.0F;
      this.p = 1.0F;
   }

   void k(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 8
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast java/lang/Double
      // 012: invokevirtual java/lang/Double.doubleValue ()D
      // 015: dstore 4
      // 017: dup
      // 018: bipush 2
      // 019: aaload
      // 01a: checkcast java/lang/Double
      // 01d: invokevirtual java/lang/Double.doubleValue ()D
      // 020: dstore 6
      // 022: dup
      // 023: bipush 0
      // 024: aaload
      // 025: checkcast java/lang/Double
      // 028: invokevirtual java/lang/Double.doubleValue ()D
      // 02b: dstore 2
      // 02c: dup
      // 02d: bipush 4
      // 02e: aaload
      // 02f: checkcast java/lang/Long
      // 032: invokevirtual java/lang/Long.longValue ()J
      // 035: lstore 10
      // 037: pop
      // 038: getstatic a/ln.c J
      // 03b: lload 10
      // 03d: lxor
      // 03e: lstore 10
      // 040: ldc2_w -404717842346871399
      // 043: lload 10
      // 045: invokedynamic ß (JJ)I bsm=a/ln.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: istore 12
      // 04c: aload 0
      // 04d: iload 12
      // 04f: ifne 0b4
      // 052: getfield a/ln.P Z
      // 055: ifne 0a5
      // 058: goto 066
      // 05b: ldc2_w -403757345948009392
      // 05e: lload 10
      // 060: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/ln.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: aload 0
      // 067: lload 10
      // 069: ldc2_w -1880101009798611041
      // 06c: lcmp
      // 06d: ifle 102
      // 070: dload 2
      // 071: putfield a/ln.r D
      // 074: iload 12
      // 076: aload 0
      // 077: dload 4
      // 079: putfield a/ln.x D
      // 07c: aload 0
      // 07d: dload 6
      // 07f: putfield a/ln.a D
      // 082: aload 0
      // 083: sipush 7108
      // 086: ldc2_w 7650998661469951345
      // 089: lload 10
      // 08b: lxor
      // 08c: invokedynamic p (IJ)I bsm=a/ln.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: putfield a/ln.P Z
      // 094: ifeq 0f6
      // 097: goto 0a5
      // 09a: ldc2_w -403757345948009392
      // 09d: lload 10
      // 09f: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/ln.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: athrow
      // 0a5: aload 0
      // 0a6: goto 0b4
      // 0a9: ldc2_w -403757345948009392
      // 0ac: lload 10
      // 0ae: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/ln.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: iload 12
      // 0b6: ifne 108
      // 0b9: getfield a/ln.w J
      // 0bc: lload 8
      // 0be: lcmp
      // 0bf: ifeq 0f6
      // 0c2: goto 0d0
      // 0c5: ldc2_w -403757345948009392
      // 0c8: lload 10
      // 0ca: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/ln.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: aload 0
      // 0d1: aload 0
      // 0d2: getfield a/ln.v D
      // 0d5: putfield a/ln.r D
      // 0d8: aload 0
      // 0d9: aload 0
      // 0da: getfield a/ln.W D
      // 0dd: putfield a/ln.x D
      // 0e0: aload 0
      // 0e1: aload 0
      // 0e2: getfield a/ln.Z D
      // 0e5: putfield a/ln.a D
      // 0e8: goto 0f6
      // 0eb: ldc2_w -403757345948009392
      // 0ee: lload 10
      // 0f0: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/ln.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: athrow
      // 0f6: aload 0
      // 0f7: dload 2
      // 0f8: putfield a/ln.v D
      // 0fb: aload 0
      // 0fc: dload 4
      // 0fe: putfield a/ln.W D
      // 101: aload 0
      // 102: dload 6
      // 104: putfield a/ln.Z D
      // 107: aload 0
      // 108: lload 8
      // 10a: putfield a/ln.w J
      // 10d: return
      // try (40 -> 45): 46 a/Pl
      // try (43 -> 72): 73 a/Pl
      // try (50 -> 78): 79 a/Pl
      // try (83 -> 89): 90 a/Pl
      // try (85 -> 106): 107 a/Pl
   }

   void u(Object[] var1) {
      double var2 = (Double)var1[0];
      double var8 = (Double)var1[3];
      long var6 = (Long)var1[2];
      double var4 = (Double)var1[1];
      var6 = c ^ var6;
      this.r = var2;
      this.x = var4;
      this.a = var8;
      this.v = var2;
      this.W = var4;
      this.Z = var8;
      this.P = (boolean)a<"p">(7108, 7650931306760225190L ^ var6);
      this.w = (Long)var1[4];
   }

   void X(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast a/TK
      // 011: astore 5
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast java/lang/Long
      // 019: invokevirtual java/lang/Long.longValue ()J
      // 01c: lstore 6
      // 01e: dup
      // 01f: bipush 2
      // 020: aaload
      // 021: checkcast a/Et
      // 024: astore 2
      // 025: pop
      // 026: getstatic a/ln.c J
      // 029: lload 6
      // 02b: lxor
      // 02c: lstore 6
      // 02e: ldc2_w -6920209902694488886
      // 031: lload 6
      // 033: invokedynamic ß (JJ)I bsm=a/ln.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: istore 9
      // 03a: aload 0
      // 03b: iload 9
      // 03d: ifeq 073
      // 040: getfield a/ln.P Z
      // 043: ifne 072
      // 046: goto 054
      // 049: ldc2_w -6920172671731885629
      // 04c: lload 6
      // 04e: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/ln.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: athrow
      // 054: aload 0
      // 055: sipush 9398
      // 058: ldc2_w 3151036332673666961
      // 05b: lload 6
      // 05d: lxor
      // 05e: invokedynamic p (IJ)I bsm=a/ln.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: putfield a/ln.q Z
      // 066: return
      // 067: ldc2_w -6920172671731885629
      // 06a: lload 6
      // 06c: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/ln.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: aload 0
      // 073: aload 0
      // 074: getfield a/ln.w J
      // 077: lload 3
      // 078: lcmp
      // 079: iload 9
      // 07b: ifeq 0c2
      // 07e: ifne 0c5
      // 081: goto 08f
      // 084: ldc2_w -6920172671731885629
      // 087: lload 6
      // 089: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/ln.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: aload 5
      // 091: aload 0
      // 092: getfield a/ln.r D
      // 095: aload 0
      // 096: getfield a/ln.x D
      // 099: aload 0
      // 09a: getfield a/ln.a D
      // 09d: aload 0
      // 09e: getfield a/ln.v D
      // 0a1: aload 0
      // 0a2: getfield a/ln.W D
      // 0a5: aload 0
      // 0a6: getfield a/ln.Z D
      // 0a9: aload 2
      // 0aa: ldc2_w -6920341118066132196
      // 0ad: lload 6
      // 0af: invokedynamic b (Ljava/lang/Object;DDDDDDLjava/lang/Object;JJ)Z bsm=a/ln.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: goto 0c2
      // 0b7: ldc2_w -6920172671731885629
      // 0ba: lload 6
      // 0bc: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/ln.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: athrow
      // 0c2: goto 0de
      // 0c5: aload 5
      // 0c7: aload 0
      // 0c8: getfield a/ln.v D
      // 0cb: aload 0
      // 0cc: getfield a/ln.W D
      // 0cf: aload 0
      // 0d0: getfield a/ln.Z D
      // 0d3: aload 2
      // 0d4: ldc2_w -6921571390866218671
      // 0d7: lload 6
      // 0d9: invokedynamic b (Ljava/lang/Object;DDDLjava/lang/Object;JJ)Z bsm=a/ln.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: putfield a/ln.q Z
      // 0e1: lload 6
      // 0e3: lconst_1
      // 0e4: lcmp
      // 0e5: ifle 150
      // 0e8: iload 9
      // 0ea: ifeq 150
      // 0ed: aload 0
      // 0ee: getfield a/ln.q Z
      // 0f1: ifeq 1db
      // 0f4: goto 102
      // 0f7: ldc2_w -6920172671731885629
      // 0fa: lload 6
      // 0fc: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/ln.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: aload 0
      // 103: aload 2
      // 104: ldc2_w -6921850143806774780
      // 107: lload 6
      // 109: invokedynamic b (Ljava/lang/Object;JJ)F bsm=a/ln.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: iload 9
      // 110: ifeq 181
      // 113: goto 121
      // 116: ldc2_w -6920172671731885629
      // 119: lload 6
      // 11b: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/ln.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: athrow
      // 121: putfield a/ln.F F
      // 124: aload 0
      // 125: aload 2
      // 126: ldc2_w -6921765042182805556
      // 129: lload 6
      // 12b: invokedynamic b (Ljava/lang/Object;JJ)F bsm=a/ln.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: putfield a/ln.i F
      // 133: aload 0
      // 134: aload 2
      // 135: ldc2_w -6921635169344857367
      // 138: lload 6
      // 13a: invokedynamic b (Ljava/lang/Object;JJ)D bsm=a/ln.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: putfield a/ln.m D
      // 142: goto 150
      // 145: ldc2_w -6920172671731885629
      // 148: lload 6
      // 14a: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/ln.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: athrow
      // 150: aload 0
      // 151: aload 0
      // 152: lload 6
      // 154: lconst_0
      // 155: lcmp
      // 156: ifle 162
      // 159: getfield a/ln.I Z
      // 15c: ifeq 184
      // 15f: aload 1
      // 160: bipush 4
      // 161: aaload
      // 162: checkcast a/KM
      // 165: aload 0
      // 166: getfield a/ln.m D
      // 169: ldc2_w -6921530993391544969
      // 16c: lload 6
      // 16e: invokedynamic b (Ljava/lang/Object;DJJ)F bsm=a/ln.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: goto 181
      // 176: ldc2_w -6920172671731885629
      // 179: lload 6
      // 17b: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/ln.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: athrow
      // 181: goto 185
      // 184: fconst_1
      // 185: aload 0
      // 186: getfield a/ln.p F
      // 189: iload 9
      // 18b: ifeq 1d1
      // 18e: fmul
      // 18f: putfield a/ln.J F
      // 192: aload 0
      // 193: aload 0
      // 194: getfield a/ln.S Z
      // 197: ifeq 1d7
      // 19a: goto 1a8
      // 19d: ldc2_w -6920172671731885629
      // 1a0: lload 6
      // 1a2: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/ln.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: athrow
      // 1a8: ldc 0.3
      // 1aa: aload 5
      // 1ac: aload 0
      // 1ad: getfield a/ln.v D
      // 1b0: aload 0
      // 1b1: getfield a/ln.W D
      // 1b4: aload 0
      // 1b5: getfield a/ln.Z D
      // 1b8: ldc2_w -6920088855600248720
      // 1bb: lload 6
      // 1bd: invokedynamic b (Ljava/lang/Object;DDDJJ)D bsm=a/ln.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: d2f
      // 1c3: goto 1d1
      // 1c6: ldc2_w -6920172671731885629
      // 1c9: lload 6
      // 1cb: invokedynamic ß (Ljava/lang/Object;JJ)La/Pl; bsm=a/ln.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: athrow
      // 1d1: invokestatic java/lang/Math.max (FF)F
      // 1d4: goto 1d8
      // 1d7: fconst_1
      // 1d8: putfield a/ln.M F
      // 1db: return
      // try (32 -> 37): 38 a/Pl
      // try (35 -> 50): 50 a/Pl
      // try (55 -> 62): 63 a/Pl
      // try (61 -> 84): 85 a/Pl
      // try (101 -> 111): 112 a/Pl
      // try (108 -> 123): 124 a/Pl
      // try (116 -> 141): 142 a/Pl
      // try (146 -> 163): 164 a/Pl
      // try (170 -> 180): 181 a/Pl
      // try (174 -> 197): 198 a/Pl
   }

   static {
      a();
      long var5 = c ^ 106097825304666L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var13 = new long[2];
      int var10 = 0;
      String var11 = "%âz\u0098\u0085¢Ñÿ8;þ°D§\f{";
      int var12 = "%âz\u0098\u0085¢Ñÿ8;þ°D§\f{".length();
      byte var9 = 0;

      do {
         int var10001 = var9;
         var9 += 8;
         byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
         var10001 = var10++;
         long var15 = (var14[0] & 255L) << 56
            | (var14[1] & 255L) << 48
            | (var14[2] & 255L) << 40
            | (var14[3] & 255L) << 32
            | (var14[4] & 255L) << 24
            | (var14[5] & 255L) << 16
            | (var14[6] & 255L) << 8
            | var14[7] & 255L;
         byte[] var17 = var7.doFinal(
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
         long var10004 = (var17[0] & 255L) << 56
            | (var17[1] & 255L) << 48
            | (var17[2] & 255L) << 40
            | (var17[3] & 255L) << 32
            | (var17[4] & 255L) << 24
            | (var17[5] & 255L) << 16
            | (var17[6] & 255L) << 8
            | var17[7] & 255L;
         byte var23 = -1;
         var13[var10001] = var10004;
      } while (var9 < var12);

      d = var13;
      e = new ConcurrentHashMap();
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 3331818496526476612L;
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
      long var22 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      byte var20 = -1;
      h = var22;
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13524;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = e.get(var14);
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
      long var5 = d[var3];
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
      Object[] var9 = (Object[])f.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/ln", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = e.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/ln" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      }

      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 56;
         case 1 -> 62;
         case 2 -> 51;
         case 3 -> 41;
         case 4 -> 21;
         case 5 -> 22;
         case 6 -> 44;
         case 7 -> 7;
         case 8 -> 57;
         case 9 -> 29;
         case 10 -> 52;
         case 11 -> 28;
         case 12 -> 0;
         case 13 -> 34;
         case 14 -> 50;
         case 15 -> 46;
         case 16 -> 19;
         case 17 -> 4;
         case 18 -> 63;
         case 19 -> 61;
         case 20 -> 1;
         case 21 -> 37;
         case 22 -> 5;
         case 23 -> 23;
         case 24 -> 26;
         case 25 -> 17;
         case 26 -> 18;
         case 27 -> 32;
         case 28 -> 60;
         case 29 -> 48;
         case 30 -> 25;
         case 31 -> 58;
         case 32 -> 42;
         case 33 -> 30;
         case 34 -> 2;
         case 35 -> 33;
         case 36 -> 39;
         case 37 -> 27;
         case 38 -> 38;
         case 39 -> 49;
         case 40 -> 3;
         case 41 -> 47;
         case 42 -> 24;
         case 43 -> 36;
         case 44 -> 20;
         case 45 -> 12;
         case 46 -> 9;
         case 47 -> 15;
         case 48 -> 40;
         case 49 -> 55;
         case 50 -> 16;
         case 51 -> 53;
         case 52 -> 10;
         case 53 -> 54;
         case 54 -> 11;
         case 55 -> 35;
         case 56 -> 45;
         case 57 -> 13;
         case 58 -> 59;
         case 59 -> 43;
         case 60 -> 6;
         case 61 -> 31;
         case 62 -> 8;
         default -> 14;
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

      l[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      k[0] = "o9_)";
      k[1] = float.class;
      l[1] = "java/lang/Float";
      k[2] = double.class;
      l[2] = "java/lang/Double";
      k[3] = "9*Oa";
      k[4] = boolean.class;
      l[4] = "java/lang/Boolean";
      k[5] = int.class;
      l[5] = "java/lang/Integer";
      k[6] = "v=\u0014\u0011";
      k[7] = "j\n\u0003:";
      k[8] = "\u0019u'n";
      k[9] = "\u0006\u001e\r\u00163\u001a\r\u0011\u001cYR\u0014\u0006\u001a\u0018\u0003";
      k[10] = "e&u]U\u0010ei7g-ot`3\\\u0014\u0002{77g";
      k[11] = "z\u007fIE\ftz0\u000b\u007fW\u000bk9\u000fDMfdn\u000b\u007f";
      k[12] = "kJ:$D!k\u0005x\u001e\u001c^6\f{ \u001600\t>ru";
      k[13] = "'P]1w('\u001f\u001f\u000b\u0000W\u007fTBm&={UGlF";
      k[14] = "s\u0016^GE\u007f3@K\u001a|nICI\u001c\u001ar#GH\u0019\u001b\u0012p\u0000T\u001d\u001cxt\u0001Q\u001c|+3\u001dU\u001b\u0016/2\u0018T{\u001dl1@\u0002\u0004\u001d#sz\b\u0016E)w\u0019N\u0002\u0005-I";
      k[15] = ",\"\u007f\n|\f(xz\u0018\u0003\u0014\u0010${\u0006e\u0013z z\u0003ds`%?Zs\u001eor;a";
      k[16] = "\u000e\u000e\u0003\u001f,'NX\u0016B\u0015\u000f4[\u0014Ds*^_\u0015ArJ\r\u0018\tEu \t\u0019\fD\u0015sN\u0005\bC\u007fwO\u0000\t#,0S\u0004\u000eI(1V\u0005n\u001ao-R\u0002\u0004\u001en(SbWYr,T\bSXw-4\u0003\u0010[/{K\u0003_\u0019\u0015qY[U\u001dv7M\u001bQ#";
      k[17] = "j\u001a#veijUaL4\u00167\\br7x1Y' T";
      k[18] = "\u0019CF\bUqNMB\u000fjf$\u0011^\b\fmORKN\f\u000f\u0019S\u0019V\bdZF_Vj";
      k[19] = "bKrg\u0010\u0011\"\u001dg:);X\u001ee<O\u001c2\u001ad9N|a]x=I\u0016e\\}<)E\"@y;CA#Ex[\u0010\u0006?A\u007f1\u0014\u0007:@\u001f";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4], false, ln.class.getClassLoader());
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            k[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  k[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(677200403764999L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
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
            k[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(677200403764999L, 0L);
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
                  k[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(677200403764999L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 209 && var8 != 'p' && var8 != 250 && var8 != 'n') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'b') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 223) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 209) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'p') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 250) {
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
         throw new RuntimeException("a/ln" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
