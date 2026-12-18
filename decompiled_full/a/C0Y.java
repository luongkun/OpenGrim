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
import java.util.function.BooleanSupplier;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class C0Y {
   public static final int D;
   private final Object J;
   private final Ct W;
   private final Ct G;
   private final ON L = new ON();
   private wn x;
   private sR B = sR.V;
   private int w;
   private int s;
   private EG P;
   private int X;
   private int b;
   private boolean e;
   private static final long a = odd.kz(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map f = new HashMap(13);
   private static final Object[] g = new Object[7];
   private static final String[] h = new String[7];

   public C0Y(Object var1, BooleanSupplier var2) {
      this.J = var1;
      this.W = new T0(var1, var2, () -> this.P.nZ());
      this.G = new dX(var1, var2);
   }

   public boolean x(wn param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C0Y.a J
      // 03: ldc2_w 124237522984403
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 81618755322493
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: ldc2_w -372543770654340809
      // 14: lload 3
      // 15: invokedynamic o (JJ)[Ljava/lang/String; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 7
      // 1c: aload 1
      // 1d: invokevirtual a/wn.Pi ()La/wX;
      // 20: invokestatic a/eF.l (La/wX;)Z
      // 23: aload 7
      // 25: ifnonnull 7d
      // 28: ifne 6e
      // 2b: goto 38
      // 2e: ldc2_w -372528834728532958
      // 31: lload 3
      // 32: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/Tk.a (La/Pg;)Z, (La/Pg;)Z ]
      // 3d: invokestatic a/Tk.N (Ljava/util/function/Predicate;)Z
      // 40: aload 7
      // 42: ifnonnull 7d
      // 45: goto 52
      // 48: ldc2_w -372528834728532958
      // 4b: lload 3
      // 4c: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: ifne 6e
      // 55: goto 62
      // 58: ldc2_w -372528834728532958
      // 5b: lload 3
      // 5c: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: bipush 0
      // 63: ireturn
      // 64: ldc2_w -372528834728532958
      // 67: lload 3
      // 68: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: invokestatic a/zP.o ()La/Nt;
      // 71: invokestatic a/zP.V ()La/Nt;
      // 74: invokevirtual a/Nt.M (La/Nt;)La/Nt;
      // 77: getstatic a/LC.y La/CNH;
      // 7a: invokevirtual a/Nt.L (La/CNH;)I
      // 7d: aload 7
      // 7f: ifnonnull be
      // 82: iload 2
      // 83: if_icmpge 9f
      // 86: goto 93
      // 89: ldc2_w -372528834728532958
      // 8c: lload 3
      // 8d: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: athrow
      // 93: bipush 0
      // 94: ireturn
      // 95: ldc2_w -372528834728532958
      // 98: lload 3
      // 99: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: athrow
      // 9f: aload 0
      // a0: lload 5
      // a2: aload 1
      // a3: bipush 2
      // a4: anewarray 4
      // a7: dup_x1
      // a8: swap
      // a9: bipush 1
      // aa: swap
      // ab: aastore
      // ac: dup_x2
      // ad: dup_x2
      // ae: pop
      // af: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b2: bipush 0
      // b3: swap
      // b4: aastore
      // b5: invokevirtual a/C0Y.m ([Ljava/lang/Object;)La/Ct;
      // b8: aload 1
      // b9: invokeinterface a/Ct.y (La/wn;)Z 2
      // be: ireturn
      // try (14 -> 20): 21 a/Pl
      // try (19 -> 29): 30 a/Pl
      // try (25 -> 35): 36 a/Pl
      // try (34 -> 42): 42 a/Pl
      // try (51 -> 55): 56 a/Pl
      // try (53 -> 62): 62 a/Pl
   }

   public void c(wn var1, int var2, EG var3, int var4) {
      long var5 = a ^ 100385859105576L;

      C0Y var10000;
      sR var10001;
      label17: {
         try {
            this.x = var1;
            this.w = var2;
            this.P = var3;
            this.X = var4;
            var10000 = this;
            if (eF.l(var1.Pi())) {
               var10001 = sR.c;
               break label17;
            }
         } catch (Pl var7) {
            throw b<"o">(var7, -3157118665393026343L, var5);
         }

         var10001 = sR.e;
      }

      var10000.B = var10001;
      this.s = a<"o">(5147, 7318420740423237417L ^ var5);
      this.b = a<"o">(5147, 7318420740423237417L ^ var5);
      this.e = (boolean)a<"o">(5147, 7318420740423237417L ^ var5);
   }

   public boolean I() {
      try {
         if (this.B != sR.V) {
            return true;
         }
      } catch (Pl var1) {
         throw a(var1);
      }

      return false;
   }

   public void i() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/C0Y.a J
      // 003: ldc2_w 41640590119823
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 33252415942215
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 35947663536335
      // 013: lxor
      // 014: lstore 5
      // 016: dup2
      // 017: ldc2_w 95556840586561
      // 01a: lxor
      // 01b: lstore 7
      // 01d: dup2
      // 01e: ldc2_w 131136344483380
      // 021: lxor
      // 022: lstore 9
      // 024: dup2
      // 025: ldc2_w 25122979977556
      // 028: lxor
      // 029: lstore 11
      // 02b: dup2
      // 02c: ldc2_w 77689655928191
      // 02f: lxor
      // 030: lstore 13
      // 032: dup2
      // 033: ldc2_w 131209305023881
      // 036: lxor
      // 037: lstore 15
      // 039: dup2
      // 03a: ldc2_w 79448757189332
      // 03d: lxor
      // 03e: lstore 17
      // 040: pop2
      // 041: ldc2_w 3785310995164219243
      // 044: lload 1
      // 045: invokedynamic o (JJ)[Ljava/lang/String; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: astore 19
      // 04c: aload 0
      // 04d: bipush 0
      // 04e: aload 19
      // 050: ifnonnull 091
      // 053: putfield a/C0Y.e Z
      // 056: aload 0
      // 057: getfield a/C0Y.B La/sR;
      // 05a: getstatic a/sR.V La/sR;
      // 05d: if_acmpne 078
      // 060: goto 06d
      // 063: ldc2_w 3785512838921169534
      // 066: lload 1
      // 067: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: athrow
      // 06d: return
      // 06e: ldc2_w 3785512838921169534
      // 071: lload 1
      // 072: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: aload 0
      // 079: aload 19
      // 07b: ifnonnull 0ad
      // 07e: dup
      // 07f: getfield a/C0Y.b I
      // 082: bipush 1
      // 083: iadd
      // 084: goto 091
      // 087: ldc2_w 3785512838921169534
      // 08a: lload 1
      // 08b: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: athrow
      // 091: putfield a/C0Y.b I
      // 094: aload 0
      // 095: getfield a/C0Y.b I
      // 098: aload 0
      // 099: getfield a/C0Y.X I
      // 09c: if_icmple 0b1
      // 09f: aload 0
      // 0a0: goto 0ad
      // 0a3: ldc2_w 3785512838921169534
      // 0a6: lload 1
      // 0a7: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: invokevirtual a/C0Y.b ()V
      // 0b0: return
      // 0b1: invokestatic a/ia.N ()La/ia;
      // 0b4: invokeinterface a/ia.g ()La/eq; 1
      // 0b9: invokeinterface a/eq.P ()La/CT; 1
      // 0be: getstatic a/CT.W La/CT;
      // 0c1: if_acmpne 128
      // 0c4: getstatic a/an.L La/mx;
      // 0c7: invokeinterface a/mx.K ()La/sP; 1
      // 0cc: invokeinterface a/sP.s ()Z 1
      // 0d1: aload 19
      // 0d3: ifnonnull 125
      // 0d6: goto 0e3
      // 0d9: ldc2_w 3785512838921169534
      // 0dc: lload 1
      // 0dd: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: ifne 128
      // 0e6: goto 0f3
      // 0e9: ldc2_w 3785512838921169534
      // 0ec: lload 1
      // 0ed: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: aload 0
      // 0f4: aload 19
      // 0f6: ifnonnull 12a
      // 0f9: goto 106
      // 0fc: ldc2_w 3785512838921169534
      // 0ff: lload 1
      // 100: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: lload 15
      // 108: bipush 1
      // 109: anewarray 4
      // 10c: dup_x2
      // 10d: dup_x2
      // 10e: pop
      // 10f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 112: bipush 0
      // 113: swap
      // 114: aastore
      // 115: invokevirtual a/C0Y.g ([Ljava/lang/Object;)Z
      // 118: goto 125
      // 11b: ldc2_w 3785512838921169534
      // 11e: lload 1
      // 11f: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: athrow
      // 125: ifeq 129
      // 128: return
      // 129: aload 0
      // 12a: invokevirtual a/C0Y.g ()La/mz;
      // 12d: astore 20
      // 12f: aload 20
      // 131: aload 19
      // 133: ifnonnull 148
      // 136: ifnull 161
      // 139: goto 146
      // 13c: ldc2_w 3785512838921169534
      // 13f: lload 1
      // 140: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: athrow
      // 146: aload 20
      // 148: invokestatic a/lW.k (La/mz;)Z
      // 14b: aload 19
      // 14d: ifnonnull 17a
      // 150: ifne 161
      // 153: goto 160
      // 156: ldc2_w 3785512838921169534
      // 159: lload 1
      // 15a: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: athrow
      // 160: return
      // 161: aload 0
      // 162: aload 19
      // 164: ifnonnull 1a5
      // 167: getfield a/C0Y.B La/sR;
      // 16a: invokevirtual a/sR.ordinal ()I
      // 16d: goto 17a
      // 170: ldc2_w 3785512838921169534
      // 173: lload 1
      // 174: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: athrow
      // 17a: tableswitch 282 1 7 42 66 102 139 176 213 250
      // 1a4: aload 0
      // 1a5: lload 11
      // 1a7: bipush 1
      // 1a8: anewarray 4
      // 1ab: dup_x2
      // 1ac: dup_x2
      // 1ad: pop
      // 1ae: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b1: bipush 0
      // 1b2: swap
      // 1b3: aastore
      // 1b4: invokevirtual a/C0Y.B ([Ljava/lang/Object;)V
      // 1b7: aload 19
      // 1b9: ifnull 294
      // 1bc: aload 0
      // 1bd: lload 3
      // 1be: bipush 1
      // 1bf: anewarray 4
      // 1c2: dup_x2
      // 1c3: dup_x2
      // 1c4: pop
      // 1c5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c8: bipush 0
      // 1c9: swap
      // 1ca: aastore
      // 1cb: invokevirtual a/C0Y.L ([Ljava/lang/Object;)V
      // 1ce: aload 19
      // 1d0: ifnull 294
      // 1d3: goto 1e0
      // 1d6: ldc2_w 3785512838921169534
      // 1d9: lload 1
      // 1da: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: athrow
      // 1e0: aload 0
      // 1e1: lload 7
      // 1e3: bipush 1
      // 1e4: anewarray 4
      // 1e7: dup_x2
      // 1e8: dup_x2
      // 1e9: pop
      // 1ea: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ed: bipush 0
      // 1ee: swap
      // 1ef: aastore
      // 1f0: invokevirtual a/C0Y.k ([Ljava/lang/Object;)V
      // 1f3: aload 19
      // 1f5: ifnull 294
      // 1f8: goto 205
      // 1fb: ldc2_w 3785512838921169534
      // 1fe: lload 1
      // 1ff: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: athrow
      // 205: aload 0
      // 206: lload 13
      // 208: bipush 1
      // 209: anewarray 4
      // 20c: dup_x2
      // 20d: dup_x2
      // 20e: pop
      // 20f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 212: bipush 0
      // 213: swap
      // 214: aastore
      // 215: invokevirtual a/C0Y.E ([Ljava/lang/Object;)V
      // 218: aload 19
      // 21a: ifnull 294
      // 21d: goto 22a
      // 220: ldc2_w 3785512838921169534
      // 223: lload 1
      // 224: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 229: athrow
      // 22a: aload 0
      // 22b: lload 9
      // 22d: bipush 1
      // 22e: anewarray 4
      // 231: dup_x2
      // 232: dup_x2
      // 233: pop
      // 234: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 237: bipush 0
      // 238: swap
      // 239: aastore
      // 23a: invokevirtual a/C0Y.q ([Ljava/lang/Object;)V
      // 23d: aload 19
      // 23f: ifnull 294
      // 242: goto 24f
      // 245: ldc2_w 3785512838921169534
      // 248: lload 1
      // 249: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24e: athrow
      // 24f: aload 0
      // 250: lload 5
      // 252: bipush 1
      // 253: anewarray 4
      // 256: dup_x2
      // 257: dup_x2
      // 258: pop
      // 259: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 25c: bipush 0
      // 25d: swap
      // 25e: aastore
      // 25f: invokevirtual a/C0Y.C ([Ljava/lang/Object;)V
      // 262: aload 19
      // 264: ifnull 294
      // 267: goto 274
      // 26a: ldc2_w 3785512838921169534
      // 26d: lload 1
      // 26e: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 273: athrow
      // 274: aload 0
      // 275: lload 17
      // 277: bipush 1
      // 278: anewarray 4
      // 27b: dup_x2
      // 27c: dup_x2
      // 27d: pop
      // 27e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 281: bipush 0
      // 282: swap
      // 283: aastore
      // 284: invokevirtual a/C0Y.x ([Ljava/lang/Object;)V
      // 287: goto 294
      // 28a: ldc2_w 3785512838921169534
      // 28d: lload 1
      // 28e: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 293: athrow
      // 294: return
      // try (42 -> 51): 52 a/Pl
      // try (46 -> 57): 57 a/Pl
      // try (61 -> 68): 69 a/Pl
      // try (73 -> 80): 81 a/Pl
      // try (87 -> 97): 98 a/Pl
      // try (92 -> 103): 104 a/Pl
      // try (102 -> 111): 112 a/Pl
      // try (108 -> 127): 128 a/Pl
      // try (137 -> 141): 142 a/Pl
      // try (147 -> 151): 152 a/Pl
      // try (157 -> 162): 163 a/Pl
      // try (169 -> 196): 197 a/Pl
      // try (182 -> 215): 216 a/Pl
      // try (201 -> 234): 235 a/Pl
      // try (220 -> 253): 254 a/Pl
      // try (239 -> 272): 273 a/Pl
      // try (258 -> 289): 290 a/Pl
   }

   public mz g() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/C0Y.a J
      // 003: ldc2_w 52609392202184
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 23210030894694
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 96447189672437
      // 013: lxor
      // 014: lstore 5
      // 016: pop2
      // 017: ldc2_w 8561107928190518572
      // 01a: lload 1
      // 01b: invokedynamic o (JJ)[Ljava/lang/String; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: astore 7
      // 022: aload 0
      // 023: aload 7
      // 025: ifnonnull 04b
      // 028: getfield a/C0Y.B La/sR;
      // 02b: getstatic a/sR.V La/sR;
      // 02e: if_acmpne 04a
      // 031: goto 03e
      // 034: ldc2_w 8561305340600444985
      // 037: lload 1
      // 038: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: athrow
      // 03e: aconst_null
      // 03f: areturn
      // 040: ldc2_w 8561305340600444985
      // 043: lload 1
      // 044: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: athrow
      // 04a: aload 0
      // 04b: aload 7
      // 04d: ifnonnull 0ca
      // 050: getfield a/C0Y.B La/sR;
      // 053: getstatic a/sR.e La/sR;
      // 056: if_acmpne 0c9
      // 059: goto 066
      // 05c: ldc2_w 8561305340600444985
      // 05f: lload 1
      // 060: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: aload 0
      // 067: aload 7
      // 069: ifnonnull 0ca
      // 06c: goto 079
      // 06f: ldc2_w 8561305340600444985
      // 072: lload 1
      // 073: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: getfield a/C0Y.x La/wn;
      // 07c: invokevirtual a/wn.Pi ()La/wX;
      // 07f: invokestatic a/eF.l (La/wX;)Z
      // 082: ifne 0c9
      // 085: goto 092
      // 088: ldc2_w 8561305340600444985
      // 08b: lload 1
      // 08c: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: aload 0
      // 093: getfield a/C0Y.x La/wn;
      // 096: invokevirtual a/wn.Pi ()La/wX;
      // 099: invokestatic a/eF.J (La/wX;)La/mK;
      // 09c: astore 8
      // 09e: aload 8
      // 0a0: aload 7
      // 0a2: ifnonnull 0c5
      // 0a5: ifnonnull 0c3
      // 0a8: goto 0b5
      // 0ab: ldc2_w 8561305340600444985
      // 0ae: lload 1
      // 0af: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: aconst_null
      // 0b6: goto 0c8
      // 0b9: ldc2_w 8561305340600444985
      // 0bc: lload 1
      // 0bd: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: aload 8
      // 0c5: invokevirtual a/mK.i ()La/mz;
      // 0c8: areturn
      // 0c9: aload 0
      // 0ca: aload 7
      // 0cc: ifnonnull 13e
      // 0cf: getfield a/C0Y.B La/sR;
      // 0d2: getstatic a/sR.q La/sR;
      // 0d5: if_acmpne 13d
      // 0d8: goto 0e5
      // 0db: ldc2_w 8561305340600444985
      // 0de: lload 1
      // 0df: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: athrow
      // 0e5: aload 0
      // 0e6: aload 7
      // 0e8: ifnonnull 136
      // 0eb: goto 0f8
      // 0ee: ldc2_w 8561305340600444985
      // 0f1: lload 1
      // 0f2: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: lload 5
      // 0fa: bipush 1
      // 0fb: anewarray 4
      // 0fe: dup_x2
      // 0ff: dup_x2
      // 100: pop
      // 101: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 104: bipush 0
      // 105: swap
      // 106: aastore
      // 107: invokevirtual a/C0Y.h ([Ljava/lang/Object;)V
      // 10a: aload 0
      // 10b: getfield a/C0Y.L La/ON;
      // 10e: invokevirtual a/ON.D ()Z
      // 111: ifeq 135
      // 114: goto 121
      // 117: ldc2_w 8561305340600444985
      // 11a: lload 1
      // 11b: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: athrow
      // 121: aload 0
      // 122: getfield a/C0Y.L La/ON;
      // 125: invokevirtual a/ON.x ()La/mz;
      // 128: goto 13c
      // 12b: ldc2_w 8561305340600444985
      // 12e: lload 1
      // 12f: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: athrow
      // 135: aload 0
      // 136: getfield a/C0Y.x La/wn;
      // 139: invokevirtual a/wn.BY ()La/mz;
      // 13c: areturn
      // 13d: aload 0
      // 13e: aload 7
      // 140: ifnonnull 190
      // 143: getfield a/C0Y.B La/sR;
      // 146: getstatic a/sR.c La/sR;
      // 149: if_acmpeq 182
      // 14c: goto 159
      // 14f: ldc2_w 8561305340600444985
      // 152: lload 1
      // 153: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: athrow
      // 159: aload 0
      // 15a: aload 7
      // 15c: ifnonnull 1b7
      // 15f: goto 16c
      // 162: ldc2_w 8561305340600444985
      // 165: lload 1
      // 166: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: athrow
      // 16c: getfield a/C0Y.B La/sR;
      // 16f: getstatic a/sR.L La/sR;
      // 172: if_acmpne 1b6
      // 175: goto 182
      // 178: ldc2_w 8561305340600444985
      // 17b: lload 1
      // 17c: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: athrow
      // 182: aload 0
      // 183: goto 190
      // 186: ldc2_w 8561305340600444985
      // 189: lload 1
      // 18a: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: athrow
      // 190: aload 0
      // 191: getfield a/C0Y.x La/wn;
      // 194: lload 3
      // 195: dup2_x1
      // 196: pop2
      // 197: bipush 2
      // 198: anewarray 4
      // 19b: dup_x1
      // 19c: swap
      // 19d: bipush 1
      // 19e: swap
      // 19f: aastore
      // 1a0: dup_x2
      // 1a1: dup_x2
      // 1a2: pop
      // 1a3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a6: bipush 0
      // 1a7: swap
      // 1a8: aastore
      // 1a9: invokevirtual a/C0Y.m ([Ljava/lang/Object;)La/Ct;
      // 1ac: aload 0
      // 1ad: getfield a/C0Y.x La/wn;
      // 1b0: invokeinterface a/Ct.l (La/wn;)La/mz; 2
      // 1b5: areturn
      // 1b6: aload 0
      // 1b7: getfield a/C0Y.x La/wn;
      // 1ba: invokevirtual a/wn.O2 ()La/lz;
      // 1bd: invokevirtual a/lz.D ()La/mz;
      // 1c0: areturn
      // try (18 -> 24): 25 a/Pl
      // try (21 -> 31): 31 a/Pl
      // try (36 -> 41): 42 a/Pl
      // try (38 -> 49): 50 a/Pl
      // try (46 -> 58): 59 a/Pl
      // try (68 -> 72): 73 a/Pl
      // try (71 -> 79): 79 a/Pl
      // try (87 -> 92): 93 a/Pl
      // try (89 -> 100): 101 a/Pl
      // try (97 -> 120): 121 a/Pl
      // try (105 -> 129): 129 a/Pl
      // try (138 -> 143): 144 a/Pl
      // try (140 -> 151): 152 a/Pl
      // try (148 -> 159): 160 a/Pl
      // try (156 -> 165): 166 a/Pl
   }

   public void b() {
      long var1 = a ^ 75739819777840L;
      this.x = null;
      this.B = sR.V;
      this.b = a<"o">(5147, 7318454182815617841L ^ var1);
      this.L.B();
      this.e = (boolean)a<"o">(5147, 7318454182815617841L ^ var1);
      _P.P().q(this.J);
      this.W.S();
      this.G.S();
   }

   private void B(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/C0Y.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 782035717478807865
      // 15: lload 2
      // 16: invokedynamic o (JJ)[Ljava/lang/String; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: getfield a/C0Y.x La/wn;
      // 1f: invokevirtual a/wn.Pi ()La/wX;
      // 22: astore 5
      // 24: astore 4
      // 26: aload 5
      // 28: aload 4
      // 2a: ifnonnull 54
      // 2d: invokestatic a/eF.l (La/wX;)Z
      // 30: ifeq 52
      // 33: goto 40
      // 36: ldc2_w 782129636808758316
      // 39: lload 2
      // 3a: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: aload 0
      // 41: getstatic a/sR.c La/sR;
      // 44: putfield a/C0Y.B La/sR;
      // 47: return
      // 48: ldc2_w 782129636808758316
      // 4b: lload 2
      // 4c: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: aload 5
      // 54: invokestatic a/eF.J (La/wX;)La/mK;
      // 57: astore 6
      // 59: lconst_1
      // 5a: lload 2
      // 5b: lcmp
      // 5c: ifge 64
      // 5f: aload 4
      // 61: ifnonnull 87
      // 64: aload 6
      // 66: ifnonnull 88
      // 69: goto 76
      // 6c: ldc2_w 782129636808758316
      // 6f: lload 2
      // 70: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: aload 0
      // 77: invokevirtual a/C0Y.b ()V
      // 7a: goto 87
      // 7d: ldc2_w 782129636808758316
      // 80: lload 2
      // 81: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: return
      // 88: aload 0
      // 89: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/Tk.a (La/Pg;)Z, (La/Pg;)Z ]
      // 8e: bipush 1
      // 8f: anewarray 4
      // 92: dup_x1
      // 93: swap
      // 94: bipush 0
      // 95: swap
      // 96: aastore
      // 97: invokevirtual a/C0Y.O ([Ljava/lang/Object;)La/M3;
      // 9a: astore 7
      // 9c: aload 7
      // 9e: aload 4
      // a0: ifnonnull c4
      // a3: ifnonnull c2
      // a6: goto b3
      // a9: ldc2_w 782129636808758316
      // ac: lload 2
      // ad: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: athrow
      // b3: aload 0
      // b4: invokevirtual a/C0Y.b ()V
      // b7: return
      // b8: ldc2_w 782129636808758316
      // bb: lload 2
      // bc: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1: athrow
      // c2: aload 7
      // c4: invokestatic a/Lf.s (La/M3;)La/RK;
      // c7: aload 6
      // c9: invokevirtual a/RK.w (La/mK;)La/RK;
      // cc: invokevirtual a/RK.f ()La/Lf;
      // cf: astore 8
      // d1: lconst_1
      // d2: lload 2
      // d3: lcmp
      // d4: ifge e9
      // d7: invokestatic a/_P.j ()La/L1;
      // da: aload 8
      // dc: invokevirtual a/L1.W (La/Lf;)Z
      // df: ifeq f6
      // e2: aload 0
      // e3: getstatic a/sR.n La/sR;
      // e6: putfield a/C0Y.B La/sR;
      // e9: goto f6
      // ec: ldc2_w 782129636808758316
      // ef: lload 2
      // f0: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f5: athrow
      // f6: return
      // try (20 -> 25): 26 a/Pl
      // try (23 -> 34): 34 a/Pl
      // try (45 -> 49): 50 a/Pl
      // try (47 -> 56): 57 a/Pl
      // try (73 -> 77): 78 a/Pl
      // try (76 -> 85): 85 a/Pl
      // try (99 -> 106): 107 a/Pl
   }

   private void L(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/C0Y.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -4771192512830157270
      // 15: lload 2
      // 16: invokedynamic o (JJ)[Ljava/lang/String; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: aload 4
      // 20: ifnonnull 4a
      // 23: getfield a/C0Y.x La/wn;
      // 26: invokevirtual a/wn.Pi ()La/wX;
      // 29: invokestatic a/eF.l (La/wX;)Z
      // 2c: ifeq 50
      // 2f: goto 3c
      // 32: ldc2_w -4771099650055331009
      // 35: lload 2
      // 36: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: aload 0
      // 3d: goto 4a
      // 40: ldc2_w -4771099650055331009
      // 43: lload 2
      // 44: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: getstatic a/sR.c La/sR;
      // 4d: putfield a/C0Y.B La/sR;
      // 50: return
      // try (16 -> 23): 24 a/Pl
      // try (19 -> 29): 30 a/Pl
   }

   private void k(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/C0Y.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 42021189195366
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: ldc2_w -1238743444005315284
      // 1e: lload 2
      // 1f: invokedynamic o (JJ)[Ljava/lang/String; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 0
      // 25: aload 0
      // 26: getfield a/C0Y.x La/wn;
      // 29: lload 4
      // 2b: dup2_x1
      // 2c: pop2
      // 2d: bipush 2
      // 2e: anewarray 4
      // 31: dup_x1
      // 32: swap
      // 33: bipush 1
      // 34: swap
      // 35: aastore
      // 36: dup_x2
      // 37: dup_x2
      // 38: pop
      // 39: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3c: bipush 0
      // 3d: swap
      // 3e: aastore
      // 3f: invokevirtual a/C0Y.m ([Ljava/lang/Object;)La/Ct;
      // 42: astore 7
      // 44: astore 6
      // 46: aload 7
      // 48: aload 6
      // 4a: ifnonnull 76
      // 4d: invokeinterface a/Ct.B ()Z 1
      // 52: ifeq 74
      // 55: goto 62
      // 58: ldc2_w -1238508644328312775
      // 5b: lload 2
      // 5c: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: aload 0
      // 63: getstatic a/sR.m La/sR;
      // 66: putfield a/C0Y.B La/sR;
      // 69: return
      // 6a: ldc2_w -1238508644328312775
      // 6d: lload 2
      // 6e: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: aload 7
      // 76: aload 0
      // 77: getfield a/C0Y.x La/wn;
      // 7a: invokeinterface a/Ct.t (La/wn;)Z 2
      // 7f: ifne 93
      // 82: aload 0
      // 83: invokevirtual a/C0Y.b ()V
      // 86: goto 93
      // 89: ldc2_w -1238508644328312775
      // 8c: lload 2
      // 8d: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: athrow
      // 93: return
      // try (44 -> 49): 50 a/Pl
      // try (47 -> 58): 58 a/Pl
      // try (63 -> 69): 70 a/Pl
   }

   private void E(Object[] param1) {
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
      // 00b: pop
      // 00c: getstatic a/C0Y.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: ldc2_w 3958955608864572690
      // 015: lload 2
      // 016: invokedynamic o (JJ)[Ljava/lang/String; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: astore 4
      // 01d: aload 0
      // 01e: aload 4
      // 020: ifnonnull 07c
      // 023: getfield a/C0Y.x La/wn;
      // 026: invokevirtual a/wn.Pi ()La/wX;
      // 029: invokestatic a/eF.l (La/wX;)Z
      // 02c: ifeq 06e
      // 02f: goto 03c
      // 032: ldc2_w 3959225592932378631
      // 035: lload 2
      // 036: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: athrow
      // 03c: aload 0
      // 03d: lconst_0
      // 03e: lload 2
      // 03f: lcmp
      // 040: ifgt 081
      // 043: aload 4
      // 045: ifnonnull 081
      // 048: goto 055
      // 04b: ldc2_w 3959225592932378631
      // 04e: lload 2
      // 04f: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: athrow
      // 055: getfield a/C0Y.x La/wn;
      // 058: invokevirtual a/wn.Pi ()La/wX;
      // 05b: invokestatic a/lW.F (La/wX;)Z
      // 05e: ifeq 080
      // 061: goto 06e
      // 064: ldc2_w 3959225592932378631
      // 067: lload 2
      // 068: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: aload 0
      // 06f: goto 07c
      // 072: ldc2_w 3959225592932378631
      // 075: lload 2
      // 076: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: athrow
      // 07c: invokevirtual a/C0Y.b ()V
      // 07f: return
      // 080: aload 0
      // 081: aload 4
      // 083: lload 2
      // 084: lconst_1
      // 085: lcmp
      // 086: iflt 0c6
      // 089: ifnonnull 0b8
      // 08c: getfield a/C0Y.x La/wn;
      // 08f: invokevirtual a/wn.O2 ()La/lz;
      // 092: invokevirtual a/lz.D ()La/mz;
      // 095: invokestatic a/lW.s (La/mz;)Z
      // 098: ifne 0b7
      // 09b: goto 0a8
      // 09e: ldc2_w 3959225592932378631
      // 0a1: lload 2
      // 0a2: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: aload 0
      // 0a9: invokevirtual a/C0Y.b ()V
      // 0ac: return
      // 0ad: ldc2_w 3959225592932378631
      // 0b0: lload 2
      // 0b1: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: aload 0
      // 0b8: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/C0Y.lambda$placeMinecart$0 (La/Pg;)Z, (La/Pg;)Z ]
      // 0bd: bipush 1
      // 0be: anewarray 4
      // 0c1: dup_x1
      // 0c2: swap
      // 0c3: bipush 0
      // 0c4: swap
      // 0c5: aastore
      // 0c6: invokevirtual a/C0Y.O ([Ljava/lang/Object;)La/M3;
      // 0c9: astore 5
      // 0cb: aload 5
      // 0cd: aload 4
      // 0cf: ifnonnull 0f3
      // 0d2: ifnonnull 0f1
      // 0d5: goto 0e2
      // 0d8: ldc2_w 3959225592932378631
      // 0db: lload 2
      // 0dc: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: athrow
      // 0e2: aload 0
      // 0e3: invokevirtual a/C0Y.b ()V
      // 0e6: return
      // 0e7: ldc2_w 3959225592932378631
      // 0ea: lload 2
      // 0eb: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: aload 5
      // 0f3: invokestatic a/Lf.s (La/M3;)La/RK;
      // 0f6: aload 0
      // 0f7: getfield a/C0Y.x La/wn;
      // 0fa: invokevirtual a/wn.O2 ()La/lz;
      // 0fd: invokevirtual a/RK.O (La/lz;)La/RK;
      // 100: invokevirtual a/RK.f ()La/Lf;
      // 103: astore 6
      // 105: ldc2_w 6136645143337820880
      // 108: lload 2
      // 109: lcmp
      // 10a: ifle 153
      // 10d: aload 4
      // 10f: ifnonnull 153
      // 112: invokestatic a/_P.j ()La/L1;
      // 115: aload 6
      // 117: invokevirtual a/L1.W (La/Lf;)Z
      // 11a: ifeq 17a
      // 11d: goto 12a
      // 120: ldc2_w 3959225592932378631
      // 123: lload 2
      // 124: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: athrow
      // 12a: aload 0
      // 12b: aload 4
      // 12d: ifnonnull 174
      // 130: goto 13d
      // 133: ldc2_w 3959225592932378631
      // 136: lload 2
      // 137: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: athrow
      // 13d: dup
      // 13e: getfield a/C0Y.s I
      // 141: bipush 1
      // 142: iadd
      // 143: putfield a/C0Y.s I
      // 146: goto 153
      // 149: ldc2_w 3959225592932378631
      // 14c: lload 2
      // 14d: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: athrow
      // 153: aload 0
      // 154: lload 2
      // 155: ldc2_w -3557634654728672107
      // 158: lcmp
      // 159: iflt 167
      // 15c: getfield a/C0Y.s I
      // 15f: aload 0
      // 160: getfield a/C0Y.w I
      // 163: if_icmplt 17a
      // 166: aload 0
      // 167: goto 174
      // 16a: ldc2_w 3959225592932378631
      // 16d: lload 2
      // 16e: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: athrow
      // 174: getstatic a/sR.s La/sR;
      // 177: putfield a/C0Y.B La/sR;
      // 17a: return
      // try (16 -> 23): 24 a/Pl
      // try (19 -> 35): 36 a/Pl
      // try (28 -> 44): 45 a/Pl
      // try (40 -> 50): 51 a/Pl
      // try (58 -> 69): 70 a/Pl
      // try (64 -> 77): 77 a/Pl
      // try (92 -> 96): 97 a/Pl
      // try (95 -> 104): 104 a/Pl
      // try (120 -> 126): 127 a/Pl
      // try (122 -> 134): 135 a/Pl
      // try (131 -> 144): 145 a/Pl
      // try (149 -> 159): 160 a/Pl
   }

   private void q(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/C0Y.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -740216745888119207
      // 15: lload 2
      // 16: invokedynamic o (JJ)[Ljava/lang/String; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: aload 4
      // 20: ifnonnull 51
      // 23: getfield a/C0Y.x La/wn;
      // 26: invokevirtual a/wn.Pi ()La/wX;
      // 29: invokestatic a/eF.g (La/wX;)Ljava/util/List;
      // 2c: invokeinterface java/util/List.size ()I 1
      // 31: aload 0
      // 32: getfield a/C0Y.w I
      // 35: if_icmpge 50
      // 38: goto 45
      // 3b: ldc2_w -740051181094802612
      // 3e: lload 2
      // 3f: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: return
      // 46: ldc2_w -740051181094802612
      // 49: lload 2
      // 4a: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 0
      // 51: aload 0
      // 52: getfield a/C0Y.P La/EG;
      // 55: invokevirtual a/EG.nH ()Z
      // 58: ifeq 6b
      // 5b: getstatic a/sR.q La/sR;
      // 5e: goto 6e
      // 61: ldc2_w -740051181094802612
      // 64: lload 2
      // 65: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: getstatic a/sR.L La/sR;
      // 6e: putfield a/C0Y.B La/sR;
      // 71: return
      // try (16 -> 26): 27 a/Pl
      // try (19 -> 32): 32 a/Pl
      // try (37 -> 43): 43 a/Pl
   }

   private void C(Object[] param1) {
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
      // 00b: pop
      // 00c: getstatic a/C0Y.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 20638256313467
      // 017: lxor
      // 018: lstore 4
      // 01a: dup2
      // 01b: ldc2_w 43786205988915
      // 01e: lxor
      // 01f: lstore 6
      // 021: dup2
      // 022: ldc2_w 56216608070545
      // 025: lxor
      // 026: lstore 8
      // 028: pop2
      // 029: ldc2_w 2540433983939203234
      // 02c: lload 2
      // 02d: invokedynamic o (JJ)[Ljava/lang/String; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: aload 0
      // 033: lload 4
      // 035: bipush 1
      // 036: anewarray 4
      // 039: dup_x2
      // 03a: dup_x2
      // 03b: pop
      // 03c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 03f: bipush 0
      // 040: swap
      // 041: aastore
      // 042: invokevirtual a/C0Y.h ([Ljava/lang/Object;)V
      // 045: astore 10
      // 047: aload 0
      // 048: getfield a/C0Y.L La/ON;
      // 04b: invokevirtual a/ON.w ()La/t9;
      // 04e: astore 11
      // 050: aload 10
      // 052: ifnonnull 07b
      // 055: aload 11
      // 057: ifnonnull 07c
      // 05a: goto 067
      // 05d: ldc2_w 2540479521055948215
      // 060: lload 2
      // 061: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: aload 0
      // 068: getstatic a/sR.L La/sR;
      // 06b: putfield a/C0Y.B La/sR;
      // 06e: goto 07b
      // 071: ldc2_w 2540479521055948215
      // 074: lload 2
      // 075: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: athrow
      // 07b: return
      // 07c: aload 0
      // 07d: aload 11
      // 07f: invokedynamic test (La/t9;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/C0Y.lambda$placeProtect$0 (La/t9;La/Pg;)Z, (La/Pg;)Z ]
      // 084: bipush 1
      // 085: anewarray 4
      // 088: dup_x1
      // 089: swap
      // 08a: bipush 0
      // 08b: swap
      // 08c: aastore
      // 08d: invokevirtual a/C0Y.O ([Ljava/lang/Object;)La/M3;
      // 090: astore 12
      // 092: lconst_1
      // 093: lload 2
      // 094: lcmp
      // 095: ifge 09d
      // 098: aload 10
      // 09a: ifnonnull 0c0
      // 09d: aload 12
      // 09f: ifnonnull 0c1
      // 0a2: goto 0af
      // 0a5: ldc2_w 2540479521055948215
      // 0a8: lload 2
      // 0a9: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: athrow
      // 0af: aload 0
      // 0b0: invokevirtual a/C0Y.b ()V
      // 0b3: goto 0c0
      // 0b6: ldc2_w 2540479521055948215
      // 0b9: lload 2
      // 0ba: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: athrow
      // 0c0: return
      // 0c1: getstatic a/an.L La/mx;
      // 0c4: invokeinterface a/mx.B ()La/z1; 1
      // 0c9: aload 12
      // 0cb: invokeinterface a/z1.p (La/M3;)La/Pg; 2
      // 0d0: aload 12
      // 0d2: aload 11
      // 0d4: invokevirtual a/t9.en ()La/mK;
      // 0d7: invokevirtual a/mK.mc ()La/lz;
      // 0da: invokestatic a/so.v (La/Pg;La/M3;La/lz;)La/BI;
      // 0dd: astore 13
      // 0df: lload 2
      // 0e0: lconst_0
      // 0e1: lcmp
      // 0e2: iflt 0ea
      // 0e5: aload 10
      // 0e7: ifnonnull 110
      // 0ea: aload 13
      // 0ec: ifnonnull 111
      // 0ef: goto 0fc
      // 0f2: ldc2_w 2540479521055948215
      // 0f5: lload 2
      // 0f6: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: athrow
      // 0fc: aload 0
      // 0fd: getstatic a/sR.L La/sR;
      // 100: putfield a/C0Y.B La/sR;
      // 103: goto 110
      // 106: ldc2_w 2540479521055948215
      // 109: lload 2
      // 10a: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: return
      // 111: invokestatic a/ia.N ()La/ia;
      // 114: invokeinterface a/ia.T ()La/WV; 1
      // 119: getstatic a/an.L La/mx;
      // 11c: invokeinterface a/mx.B ()La/z1; 1
      // 121: aload 12
      // 123: invokeinterface a/z1.p (La/M3;)La/Pg; 2
      // 128: invokestatic a/ia.N ()La/ia;
      // 12b: invokeinterface a/ia.T ()La/WV; 1
      // 130: aload 11
      // 132: invokevirtual a/t9.SC ()La/CNH;
      // 135: aload 13
      // 137: invokeinterface a/WV.o (La/CNH;La/BI;)La/i9; 3
      // 13c: invokeinterface a/WV.u (La/Pg;La/i9;)La/i9; 3
      // 141: astore 14
      // 143: lload 2
      // 144: lconst_1
      // 145: lcmp
      // 146: iflt 14e
      // 149: aload 10
      // 14b: ifnonnull 1ce
      // 14e: aload 0
      // 14f: aload 11
      // 151: invokevirtual a/t9.wL ()La/wX;
      // 154: lload 6
      // 156: dup2_x1
      // 157: pop2
      // 158: aload 14
      // 15a: getstatic a/an.L La/mx;
      // 15d: invokeinterface a/mx.j ()La/CE2; 1
      // 162: aload 11
      // 164: invokevirtual a/t9.wL ()La/wX;
      // 167: invokeinterface a/i9.c (La/bf;La/wX;)La/Kr; 3
      // 16c: aload 0
      // 16d: getfield a/C0Y.x La/wn;
      // 170: invokevirtual a/wn.BY ()La/mz;
      // 173: aload 0
      // 174: lload 8
      // 176: bipush 1
      // 177: anewarray 4
      // 17a: dup_x2
      // 17b: dup_x2
      // 17c: pop
      // 17d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 180: bipush 0
      // 181: swap
      // 182: aastore
      // 183: invokevirtual a/C0Y.O ([Ljava/lang/Object;)La/mK;
      // 186: bipush 5
      // 187: anewarray 4
      // 18a: dup_x1
      // 18b: swap
      // 18c: bipush 4
      // 18d: swap
      // 18e: aastore
      // 18f: dup_x1
      // 190: swap
      // 191: bipush 3
      // 192: swap
      // 193: aastore
      // 194: dup_x1
      // 195: swap
      // 196: bipush 2
      // 197: swap
      // 198: aastore
      // 199: dup_x1
      // 19a: swap
      // 19b: bipush 1
      // 19c: swap
      // 19d: aastore
      // 19e: dup_x2
      // 19f: dup_x2
      // 1a0: pop
      // 1a1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a4: bipush 0
      // 1a5: swap
      // 1a6: aastore
      // 1a7: invokevirtual a/C0Y.h ([Ljava/lang/Object;)Z
      // 1aa: ifeq 1cf
      // 1ad: goto 1ba
      // 1b0: ldc2_w 2540479521055948215
      // 1b3: lload 2
      // 1b4: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: athrow
      // 1ba: aload 0
      // 1bb: getstatic a/sR.L La/sR;
      // 1be: putfield a/C0Y.B La/sR;
      // 1c1: goto 1ce
      // 1c4: ldc2_w 2540479521055948215
      // 1c7: lload 2
      // 1c8: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: athrow
      // 1ce: return
      // 1cf: aload 12
      // 1d1: invokestatic a/Lf.s (La/M3;)La/RK;
      // 1d4: aload 11
      // 1d6: invokevirtual a/t9.en ()La/mK;
      // 1d9: invokevirtual a/RK.w (La/mK;)La/RK;
      // 1dc: invokevirtual a/RK.f ()La/Lf;
      // 1df: astore 15
      // 1e1: lload 2
      // 1e2: ldc2_w -118374624469355087
      // 1e5: lcmp
      // 1e6: ifle 1fb
      // 1e9: invokestatic a/_P.j ()La/L1;
      // 1ec: aload 15
      // 1ee: invokevirtual a/L1.W (La/Lf;)Z
      // 1f1: ifeq 208
      // 1f4: aload 0
      // 1f5: getstatic a/sR.L La/sR;
      // 1f8: putfield a/C0Y.B La/sR;
      // 1fb: goto 208
      // 1fe: ldc2_w 2540479521055948215
      // 201: lload 2
      // 202: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 207: athrow
      // 208: return
      // try (46 -> 50): 51 a/Pl
      // try (48 -> 58): 59 a/Pl
      // try (80 -> 84): 85 a/Pl
      // try (82 -> 91): 92 a/Pl
      // try (111 -> 115): 116 a/Pl
      // try (113 -> 123): 124 a/Pl
      // try (147 -> 207): 208 a/Pl
      // try (149 -> 215): 216 a/Pl
      // try (232 -> 239): 240 a/Pl
   }

   private void x(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/C0Y.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 62248159859187
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: ldc2_w 2979702676369103545
      // 1e: lload 2
      // 1f: invokedynamic o (JJ)[Ljava/lang/String; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: astore 6
      // 26: aload 0
      // 27: aload 6
      // 29: ifnonnull 70
      // 2c: aload 0
      // 2d: getfield a/C0Y.x La/wn;
      // 30: lload 4
      // 32: dup2_x1
      // 33: pop2
      // 34: bipush 2
      // 35: anewarray 4
      // 38: dup_x1
      // 39: swap
      // 3a: bipush 1
      // 3b: swap
      // 3c: aastore
      // 3d: dup_x2
      // 3e: dup_x2
      // 3f: pop
      // 40: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 43: bipush 0
      // 44: swap
      // 45: aastore
      // 46: invokevirtual a/C0Y.m ([Ljava/lang/Object;)La/Ct;
      // 49: aload 0
      // 4a: getfield a/C0Y.x La/wn;
      // 4d: invokeinterface a/Ct.t (La/wn;)Z 2
      // 52: ifne 73
      // 55: goto 62
      // 58: ldc2_w 2979958371705534380
      // 5b: lload 2
      // 5c: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: aload 0
      // 63: goto 70
      // 66: ldc2_w 2979958371705534380
      // 69: lload 2
      // 6a: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: invokevirtual a/C0Y.b ()V
      // 73: return
      // try (22 -> 49): 50 a/Pl
      // try (25 -> 55): 56 a/Pl
   }

   private Ct m(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;

      try {
         if (((wn)var1[1]).A0() == Sh.P) {
            return this.W;
         }
      } catch (Pl var4) {
         throw b<"o">(var4, -2328458857357754023L, var2);
      }

      return this.G;
   }

   private boolean g(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/C0Y.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 8504828937240937956
      // 15: lload 2
      // 16: invokedynamic o (JJ)[Ljava/lang/String; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: getstatic a/an.L La/mx;
      // 20: invokeinterface a/mx.B ()La/z1; 1
      // 25: invokeinterface a/z1.w ()Z 1
      // 2a: aload 4
      // 2c: ifnonnull 56
      // 2f: ifeq 6f
      // 32: goto 3f
      // 35: ldc2_w 8504994355898149105
      // 38: lload 2
      // 39: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: invokestatic a/_P.I ()La/t6;
      // 42: aload 0
      // 43: getfield a/C0Y.J Ljava/lang/Object;
      // 46: invokevirtual a/t6.v (Ljava/lang/Object;)Z
      // 49: goto 56
      // 4c: ldc2_w 8504994355898149105
      // 4f: lload 2
      // 50: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: aload 4
      // 58: ifnonnull 6c
      // 5b: ifne 6f
      // 5e: goto 6b
      // 61: ldc2_w 8504994355898149105
      // 64: lload 2
      // 65: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: bipush 1
      // 6c: goto 70
      // 6f: bipush 0
      // 70: ireturn
      // try (16 -> 22): 23 a/Pl
      // try (21 -> 31): 32 a/Pl
      // try (36 -> 39): 40 a/Pl
   }

   private void h(Object[] param1) {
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
      // 00b: pop
      // 00c: getstatic a/C0Y.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 88424983505027
      // 017: lxor
      // 018: lstore 4
      // 01a: dup2
      // 01b: ldc2_w 85902459062508
      // 01e: lxor
      // 01f: lstore 6
      // 021: pop2
      // 022: ldc2_w -5747698958621457441
      // 025: lload 2
      // 026: invokedynamic o (JJ)[Ljava/lang/String; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: astore 8
      // 02d: aload 0
      // 02e: aload 8
      // 030: ifnonnull 063
      // 033: getfield a/C0Y.e Z
      // 036: ifeq 051
      // 039: goto 046
      // 03c: ldc2_w -5747466504634683702
      // 03f: lload 2
      // 040: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: athrow
      // 046: return
      // 047: ldc2_w -5747466504634683702
      // 04a: lload 2
      // 04b: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: athrow
      // 051: aload 0
      // 052: sipush 31089
      // 055: ldc2_w 7342044923573646931
      // 058: lload 2
      // 059: lxor
      // 05a: invokedynamic o (IJ)I bsm=a/C0Y.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: putfield a/C0Y.e Z
      // 062: aload 0
      // 063: getfield a/C0Y.x La/wn;
      // 066: invokevirtual a/wn.Pi ()La/wX;
      // 069: invokestatic a/eF.g (La/wX;)Ljava/util/List;
      // 06c: astore 9
      // 06e: aload 9
      // 070: aload 8
      // 072: ifnonnull 0a3
      // 075: invokeinterface java/util/List.isEmpty ()Z 1
      // 07a: ifeq 09c
      // 07d: goto 08a
      // 080: ldc2_w -5747466504634683702
      // 083: lload 2
      // 084: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: aload 0
      // 08b: getfield a/C0Y.L La/ON;
      // 08e: invokevirtual a/ON.B ()V
      // 091: return
      // 092: ldc2_w -5747466504634683702
      // 095: lload 2
      // 096: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: aload 9
      // 09e: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // 0a3: checkcast a/SI
      // 0a6: astore 10
      // 0a8: aload 10
      // 0aa: invokeinterface a/SI.r ()La/W5; 1
      // 0af: invokevirtual a/W5.G ()La/mz;
      // 0b2: astore 11
      // 0b4: aload 0
      // 0b5: getfield a/C0Y.L La/ON;
      // 0b8: invokevirtual a/ON.z ()V
      // 0bb: aload 0
      // 0bc: getfield a/C0Y.L La/ON;
      // 0bf: bipush 1
      // 0c0: invokevirtual a/ON.V (Z)La/ON;
      // 0c3: pop
      // 0c4: aload 0
      // 0c5: getfield a/C0Y.L La/ON;
      // 0c8: aload 0
      // 0c9: getfield a/C0Y.x La/wn;
      // 0cc: invokevirtual a/wn.Pi ()La/wX;
      // 0cf: invokevirtual a/ON.u (La/wX;)La/ON;
      // 0d2: pop
      // 0d3: aload 0
      // 0d4: getfield a/C0Y.L La/ON;
      // 0d7: aload 0
      // 0d8: getfield a/C0Y.x La/wn;
      // 0db: invokevirtual a/wn.Px ()La/wX;
      // 0de: invokevirtual a/ON.u (La/wX;)La/ON;
      // 0e1: pop
      // 0e2: aload 0
      // 0e3: lload 6
      // 0e5: bipush 1
      // 0e6: anewarray 4
      // 0e9: dup_x2
      // 0ea: dup_x2
      // 0eb: pop
      // 0ec: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ef: bipush 0
      // 0f0: swap
      // 0f1: aastore
      // 0f2: invokevirtual a/C0Y.O ([Ljava/lang/Object;)La/mK;
      // 0f5: astore 12
      // 0f7: aload 0
      // 0f8: getfield a/C0Y.L La/ON;
      // 0fb: aload 10
      // 0fd: invokeinterface a/SI.f ()La/mz; 1
      // 102: getstatic a/an.L La/mx;
      // 105: invokeinterface a/mx.B ()La/z1; 1
      // 10a: aload 0
      // 10b: lload 4
      // 10d: aload 11
      // 10f: aload 12
      // 111: invokedynamic test (La/C0Y;JLa/mz;La/mK;)Ljava/util/function/BiPredicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Z, a/C0Y.lambda$updateProtectSelector$0 (JLa/mz;La/mK;La/wX;La/CNH;)Z, (La/wX;La/CNH;)Z ]
      // 116: invokevirtual a/ON.V (La/mz;La/CEs;Ljava/util/function/BiPredicate;)V
      // 119: return
      // try (26 -> 31): 32 a/Pl
      // try (29 -> 37): 37 a/Pl
      // try (53 -> 58): 59 a/Pl
      // try (56 -> 67): 67 a/Pl
   }

   private boolean h(Object[] param1) {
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
      // 00a: lstore 5
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast a/wX
      // 012: astore 7
      // 014: dup
      // 015: bipush 4
      // 016: aaload
      // 017: checkcast a/mK
      // 01a: astore 3
      // 01b: dup
      // 01c: bipush 2
      // 01d: aaload
      // 01e: checkcast a/Kr
      // 021: astore 2
      // 022: pop
      // 023: getstatic a/C0Y.a J
      // 026: lload 5
      // 028: lxor
      // 029: lstore 5
      // 02b: lload 5
      // 02d: dup2
      // 02e: ldc2_w 44026039433207
      // 031: lxor
      // 032: dup2
      // 033: bipush 48
      // 035: lushr
      // 036: l2i
      // 037: istore 8
      // 039: dup2
      // 03a: bipush 16
      // 03c: lshl
      // 03d: bipush 32
      // 03f: lushr
      // 040: l2i
      // 041: istore 9
      // 043: dup2
      // 044: bipush 48
      // 046: lshl
      // 047: bipush 48
      // 049: lushr
      // 04a: l2i
      // 04b: istore 10
      // 04d: pop2
      // 04e: pop2
      // 04f: ldc2_w 897385279006113687
      // 052: lload 5
      // 054: invokedynamic o (JJ)[Ljava/lang/String; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: astore 11
      // 05b: aload 0
      // 05c: getfield a/C0Y.x La/wn;
      // 05f: invokevirtual a/wn.A0 ()La/Sh;
      // 062: getstatic a/Sh.P La/Sh;
      // 065: if_acmpne 0dc
      // 068: aload 3
      // 069: ifnull 0a4
      // 06c: goto 07a
      // 06f: ldc2_w 897571738779751042
      // 072: lload 5
      // 074: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: aload 2
      // 07b: getstatic a/an.L La/mx;
      // 07e: invokeinterface a/mx.B ()La/z1; 1
      // 083: invokeinterface a/z1.M ()La/mz; 1
      // 088: aload 3
      // 089: invokevirtual a/mK.i ()La/mz;
      // 08c: aload 7
      // 08e: invokeinterface a/Kr.W (La/mz;La/mz;La/wX;)La/lz; 4
      // 093: ifnonnull 0cb
      // 096: goto 0a4
      // 099: ldc2_w 897571738779751042
      // 09c: lload 5
      // 09e: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: aload 0
      // 0a5: getfield a/C0Y.x La/wn;
      // 0a8: iload 8
      // 0aa: i2c
      // 0ab: aload 7
      // 0ad: iload 9
      // 0af: iload 10
      // 0b1: aload 2
      // 0b2: invokedynamic test (CLa/wX;IILa/Kr;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/C0Y.lambda$blocksShotPath$0 (CLa/wX;IILa/Kr;La/PM;)Z, (La/PM;)Z ]
      // 0b7: invokestatic a/lW.U (La/wn;Ljava/util/function/Predicate;)La/PM;
      // 0ba: ifnonnull 0da
      // 0bd: goto 0cb
      // 0c0: ldc2_w 897571738779751042
      // 0c3: lload 5
      // 0c5: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: bipush 1
      // 0cc: goto 0db
      // 0cf: ldc2_w 897571738779751042
      // 0d2: lload 5
      // 0d4: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: bipush 0
      // 0db: ireturn
      // 0dc: aload 2
      // 0dd: lload 5
      // 0df: ldc2_w 432837175319954442
      // 0e2: lcmp
      // 0e3: ifge 110
      // 0e6: aload 11
      // 0e8: ifnonnull 110
      // 0eb: invokeinterface a/Kr.y ()Z 1
      // 0f0: ifne 13c
      // 0f3: goto 101
      // 0f6: ldc2_w 897571738779751042
      // 0f9: lload 5
      // 0fb: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: aload 2
      // 102: goto 110
      // 105: ldc2_w 897571738779751042
      // 108: lload 5
      // 10a: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: getstatic a/an.L La/mx;
      // 113: invokeinterface a/mx.B ()La/z1; 1
      // 118: invokeinterface a/z1.M ()La/mz; 1
      // 11d: aload 1
      // 11e: bipush 3
      // 11f: aaload
      // 120: checkcast a/mz
      // 123: aload 7
      // 125: invokeinterface a/Kr.W (La/mz;La/mz;La/wX;)La/lz; 4
      // 12a: ifnull 13c
      // 12d: bipush 1
      // 12e: goto 13d
      // 131: ldc2_w 897571738779751042
      // 134: lload 5
      // 136: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: athrow
      // 13c: bipush 0
      // 13d: ireturn
      // try (56 -> 63): 64 a/Pl
      // try (61 -> 77): 78 a/Pl
      // try (68 -> 93): 94 a/Pl
      // try (82 -> 100): 100 a/Pl
      // try (106 -> 115): 116 a/Pl
      // try (113 -> 121): 122 a/Pl
      // try (126 -> 138): 138 a/Pl
   }

   private mK O(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/C0Y.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 6905764090726558773
      // 15: lload 2
      // 16: invokedynamic o (JJ)[Ljava/lang/String; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: aload 4
      // 20: ifnonnull 4a
      // 23: getfield a/C0Y.x La/wn;
      // 26: invokevirtual a/wn.A0 ()La/Sh;
      // 29: getstatic a/Sh.P La/Sh;
      // 2c: if_acmpne 82
      // 2f: goto 3c
      // 32: ldc2_w 6905922924848398624
      // 35: lload 2
      // 36: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: aload 0
      // 3d: goto 4a
      // 40: ldc2_w 6905922924848398624
      // 43: lload 2
      // 44: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: aload 4
      // 4c: ifnonnull 76
      // 4f: getfield a/C0Y.x La/wn;
      // 52: invokevirtual a/wn.Px ()La/wX;
      // 55: invokestatic a/eF.y (La/wX;)Z
      // 58: ifne 82
      // 5b: goto 68
      // 5e: ldc2_w 6905922924848398624
      // 61: lload 2
      // 62: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: aload 0
      // 69: goto 76
      // 6c: ldc2_w 6905922924848398624
      // 6f: lload 2
      // 70: invokedynamic o (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0Y.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: getfield a/C0Y.x La/wn;
      // 79: invokevirtual a/wn.Px ()La/wX;
      // 7c: invokestatic a/eF.q (La/wX;)La/mK;
      // 7f: goto 83
      // 82: aconst_null
      // 83: areturn
      // try (16 -> 23): 24 a/Pl
      // try (19 -> 29): 30 a/Pl
      // try (34 -> 40): 41 a/Pl
      // try (36 -> 46): 47 a/Pl
   }

   private M3 O(Object[] var1) {
      return Tk.a((Predicate<Pg>)var1[0], Tk.u(this.J));
   }

   static {
      a();
      long var0 = a ^ 36243126883471L;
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
      String var6 = "Âj\u0003 ÔL!\u0086§\u0088x\u0093o\u0006kr\u0002\u0097\u008b\u0099i\u0000\u0086·";
      int var7 = "Âj\u0003 ÔL!\u0086§\u0088x\u0093o\u0006kr\u0002\u0097\u008b\u0099i\u0000\u0086·".length();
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

      c = var8;
      d = new ConcurrentHashMap();
      D = a<"o">(28558, var0 ^ 5369019411199992602L);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 32541;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = d.get(var14);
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
         throw new RuntimeException("a/C0Y", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = d.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/C0Y" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 11;
         case 1 -> 44;
         case 2 -> 37;
         case 3 -> 2;
         case 4 -> 24;
         case 5 -> 34;
         case 6 -> 56;
         case 7 -> 35;
         case 8 -> 31;
         case 9 -> 46;
         case 10 -> 58;
         case 11 -> 55;
         case 12 -> 43;
         case 13 -> 38;
         case 14 -> 53;
         case 15 -> 28;
         case 16 -> 45;
         case 17 -> 49;
         case 18 -> 15;
         case 19 -> 52;
         case 20 -> 29;
         case 21 -> 60;
         case 22 -> 27;
         case 23 -> 47;
         case 24 -> 20;
         case 25 -> 4;
         case 26 -> 42;
         case 27 -> 39;
         case 28 -> 17;
         case 29 -> 26;
         case 30 -> 13;
         case 31 -> 19;
         case 32 -> 8;
         case 33 -> 0;
         case 34 -> 30;
         case 35 -> 1;
         case 36 -> 32;
         case 37 -> 14;
         case 38 -> 59;
         case 39 -> 40;
         case 40 -> 48;
         case 41 -> 23;
         case 42 -> 10;
         case 43 -> 18;
         case 44 -> 12;
         case 45 -> 21;
         case 46 -> 22;
         case 47 -> 3;
         case 48 -> 62;
         case 49 -> 41;
         case 50 -> 9;
         case 51 -> 7;
         case 52 -> 5;
         case 53 -> 54;
         case 54 -> 33;
         case 55 -> 51;
         case 56 -> 57;
         case 57 -> 61;
         case 58 -> 16;
         case 59 -> 6;
         case 60 -> 63;
         case 61 -> 36;
         case 62 -> 25;
         default -> 50;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      g[0] = "|g\u000fp";
      g[1] = "&\u000fuLr\u0006S/~CcI.7mDj\u0000F";
      g[2] = "+\";\u001d\f";
      g[3] = "\rP\u0005*";
      g[4] = "g\u000f\u0014\u000f3Xl\u0000\u0005@RVg\u000b\u0001\u001a";
      g[5] = "\u0013\u0010dQ\u0004\tB\u0018baz0\u0011Zu\u001b[NQ\tz\u00035";
      g[6] = "!S)K\u007f9xWoN\u001d.\u0018\u00130B, tBeR\u007fG\"M8\u001fz+s\u0018(L\u001d";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, C0Y.class.getClassLoader());
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            g[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  g[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(295214788644790L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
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
            g[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(295214788644790L, 0L);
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
                  g[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(295214788644790L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'f' && var8 != 226 && var8 != 193 && var8 != 227) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'v') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'o') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'f') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 226) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 193) {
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
         throw new RuntimeException("a/C0Y" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
