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

public class Wq {
   private final iC K;
   private final by T;
   private final MD W;
   private final Ra g;
   private final aV Q;
   private final CER b;
   private final CJ9 R;
   private boolean O;
   private static final long a = odd.Op(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[12];
   private static final String[] h = new String[12];

   Wq(long param1, Kl param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Wq.a J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: ldc2_w -2145606521922179087
      // 09: lload 1
      // 0a: invokedynamic T (JJ)[Ljava/lang/String; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f: aload 0
      // 10: invokespecial java/lang/Object.<init> ()V
      // 13: aload 0
      // 14: new a/iC
      // 17: dup
      // 18: invokespecial a/iC.<init> ()V
      // 1b: putfield a/Wq.K La/iC;
      // 1e: aload 0
      // 1f: new a/by
      // 22: dup
      // 23: invokespecial a/by.<init> ()V
      // 26: putfield a/Wq.T La/by;
      // 29: aload 0
      // 2a: new a/MD
      // 2d: dup
      // 2e: invokespecial a/MD.<init> ()V
      // 31: putfield a/Wq.W La/MD;
      // 34: astore 4
      // 36: aload 0
      // 37: new a/Ra
      // 3a: dup
      // 3b: fconst_0
      // 3c: fconst_0
      // 3d: fconst_0
      // 3e: fconst_0
      // 3f: invokespecial a/Ra.<init> (FFFF)V
      // 42: putfield a/Wq.g La/Ra;
      // 45: aload 0
      // 46: new a/CJ9
      // 49: dup
      // 4a: invokespecial a/CJ9.<init> ()V
      // 4d: putfield a/Wq.R La/CJ9;
      // 50: aload 0
      // 51: new a/aV
      // 54: dup
      // 55: aload 0
      // 56: getfield a/Wq.K La/iC;
      // 59: aload 3
      // 5a: invokespecial a/aV.<init> (La/iC;La/Kl;)V
      // 5d: putfield a/Wq.Q La/aV;
      // 60: aload 0
      // 61: new a/CER
      // 64: dup
      // 65: aload 0
      // 66: getfield a/Wq.K La/iC;
      // 69: new a/Hx
      // 6c: dup
      // 6d: invokespecial a/Hx.<init> ()V
      // 70: aload 3
      // 71: invokespecial a/CER.<init> (La/iC;La/Hx;La/Kl;)V
      // 74: putfield a/Wq.b La/CER;
      // 77: aload 4
      // 79: ifnull ad
      // 7c: ldc2_w -2145529022386972266
      // 7f: lload 1
      // 80: invokedynamic T (JJ)Z bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: ifeq a3
      // 88: goto 95
      // 8b: ldc2_w -2145444532190203180
      // 8e: lload 1
      // 8f: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: bipush 0
      // 96: goto a4
      // 99: ldc2_w -2145444532190203180
      // 9c: lload 1
      // 9d: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: athrow
      // a3: bipush 1
      // a4: ldc2_w -2145620167538142474
      // a7: lload 1
      // a8: invokedynamic T (ZJJ)V bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: return
      // try (25 -> 64): 65 a/Pl
      // try (60 -> 71): 71 a/Pl
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void B(Object[] var1) {
      List var4 = (List)var1[0];
      long var2 = (Long)var1[1];
      var2 = a ^ var2;
      long var5 = var2 ^ 59203705276176L;
      String[] var7 = b<"T">(-2733927052471560249L, var2);

      try {
         if (ia.N().K().t(n_.gM) == null) {
            return;
         }
      } catch (Pl var16) {
         throw b<"T">(var16, -2733759223195989278L, var2);
      }

      this.O = (boolean)a<"f">(17414, 4816243706701140467L ^ var2);
      boolean var13 = false /* VF: Semaphore variable */;

      Wq var10000;
      label72: {
         try {
            var13 = true;
            int var8 = 0;

            label69:
            while (true) {
               if (var8 < var4.size()) {
                  do {
                     try {
                        var10000 = this;
                        Object[] var10001 = var7;
                        if (1L < var2) {
                           if (var7 != null) {
                              var13 = false;
                              break label72;
                           }

                           zU var22 = (zU)var4.get(var8);
                           Object[] var10004 = new Object[]{null, var5};
                           var10001 = var10004;
                           var10004[0] = var22;
                        }

                        this.Q(var10001);
                        var8++;
                        if (var7 == null) {
                           continue label69;
                        }
                     } catch (Pl var14) {
                        throw b<"T">(var14, -2733759223195989278L, var2);
                     }
                  } while (0L >= var2);

                  var13 = false;
                  break;
               }

               var13 = false;
               break;
            }
         } finally {
            if (var13) {
               this.R.Y();
            }
         }

         var10000 = this;
      }

      var10000.R.Y();
   }

   private void Q(Object[] param1) {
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
      // 004: checkcast a/zU
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic a/Wq.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w 49356741628077
      // 01f: lxor
      // 020: lstore 5
      // 022: dup2
      // 023: ldc2_w 60086278620298
      // 026: lxor
      // 027: lstore 7
      // 029: dup2
      // 02a: ldc2_w 91872070799157
      // 02d: lxor
      // 02e: lstore 9
      // 030: pop2
      // 031: aload 4
      // 033: invokevirtual a/zU.A ()La/TD;
      // 036: astore 12
      // 038: ldc2_w 6551385540389148451
      // 03b: lload 2
      // 03c: invokedynamic T (JJ)[Ljava/lang/String; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: aload 12
      // 043: invokeinterface a/TD.properties ()La/Lr; 1
      // 048: invokevirtual a/Lr.UU ()La/oI;
      // 04b: astore 13
      // 04d: astore 11
      // 04f: aload 13
      // 051: invokevirtual a/oI.oM ()Z
      // 054: aload 11
      // 056: ifnonnull 093
      // 059: ifeq 096
      // 05c: goto 069
      // 05f: ldc2_w 6551521247336335878
      // 062: lload 2
      // 063: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: athrow
      // 069: aload 4
      // 06b: aload 11
      // 06d: ifnonnull 099
      // 070: goto 07d
      // 073: ldc2_w 6551521247336335878
      // 076: lload 2
      // 077: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: athrow
      // 07d: invokevirtual a/zU.c ()La/tQ;
      // 080: invokevirtual a/tQ.Fx ()La/VX;
      // 083: invokestatic a/CJB.R (La/VX;)Z
      // 086: goto 093
      // 089: ldc2_w 6551521247336335878
      // 08c: lload 2
      // 08d: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: ifeq 097
      // 096: return
      // 097: aload 4
      // 099: invokevirtual a/zU.K ()La/iC;
      // 09c: aload 12
      // 09e: invokeinterface a/TD.properties ()La/Lr; 1
      // 0a3: invokevirtual a/Lr.yM ()La/Gz;
      // 0a6: aload 0
      // 0a7: getfield a/Wq.T La/by;
      // 0aa: bipush 3
      // 0ab: anewarray 4
      // 0ae: dup_x1
      // 0af: swap
      // 0b0: bipush 2
      // 0b1: swap
      // 0b2: aastore
      // 0b3: dup_x1
      // 0b4: swap
      // 0b5: bipush 1
      // 0b6: swap
      // 0b7: aastore
      // 0b8: dup_x1
      // 0b9: swap
      // 0ba: bipush 0
      // 0bb: swap
      // 0bc: aastore
      // 0bd: invokestatic a/gW.X ([Ljava/lang/Object;)La/by;
      // 0c0: astore 14
      // 0c2: aload 13
      // 0c4: invokevirtual a/oI.oi ()Ljava/util/List;
      // 0c7: lload 7
      // 0c9: dup2_x1
      // 0ca: pop2
      // 0cb: bipush 2
      // 0cc: anewarray 4
      // 0cf: dup_x1
      // 0d0: swap
      // 0d1: bipush 1
      // 0d2: swap
      // 0d3: aastore
      // 0d4: dup_x2
      // 0d5: dup_x2
      // 0d6: pop
      // 0d7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0da: bipush 0
      // 0db: swap
      // 0dc: aastore
      // 0dd: invokestatic a/Wq.u ([Ljava/lang/Object;)La/g0;
      // 0e0: astore 15
      // 0e2: aload 15
      // 0e4: instanceof a/Hf
      // 0e7: dup
      // 0e8: istore 20
      // 0ea: aload 11
      // 0ec: ifnonnull 139
      // 0ef: ifeq 11c
      // 0f2: goto 0ff
      // 0f5: ldc2_w 6551521247336335878
      // 0f8: lload 2
      // 0f9: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: iload 20
      // 101: sipush 4688
      // 104: ldc2_w 5008621639697434434
      // 107: lconst_0
      // 108: lload 2
      // 109: lcmp
      // 10a: ifgt 126
      // 10d: lload 2
      // 10e: lxor
      // 10f: invokedynamic f (IJ)I bsm=a/Wq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: ixor
      // 115: istore 21
      // 117: aload 11
      // 119: ifnull 3c5
      // 11c: iload 20
      // 11e: sipush 25808
      // 121: ldc2_w 5590223060800893376
      // 124: lload 2
      // 125: lxor
      // 126: invokedynamic f (IJ)I bsm=a/Wq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: ixor
      // 12c: goto 139
      // 12f: ldc2_w 6551521247336335878
      // 132: lload 2
      // 133: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: athrow
      // 139: istore 21
      // 13b: aload 11
      // 13d: ifnull 3c5
      // 140: aload 12
      // 142: instanceof a/e_
      // 145: dup
      // 146: aload 11
      // 148: ifnonnull 1a4
      // 14b: lconst_1
      // 14c: lload 2
      // 14d: lcmp
      // 14e: ifge 3d7
      // 151: goto 15e
      // 154: ldc2_w 6551521247336335878
      // 157: lload 2
      // 158: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: athrow
      // 15e: istore 20
      // 160: lconst_0
      // 161: lload 2
      // 162: lcmp
      // 163: ifge 18a
      // 166: ifeq 188
      // 169: iload 20
      // 16b: sipush 12256
      // 16e: ldc2_w 8460527007650036469
      // 171: lload 2
      // 172: ldc2_w 411012383250924302
      // 175: lload 2
      // 176: lcmp
      // 177: iflt 3d1
      // 17a: lxor
      // 17b: invokedynamic f (IJ)I bsm=a/Wq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: ixor
      // 181: istore 21
      // 183: aload 11
      // 185: ifnull 3c5
      // 188: iload 20
      // 18a: sipush 30433
      // 18d: ldc2_w 5608629982297056242
      // 190: lload 2
      // 191: lxor
      // 192: invokedynamic f (IJ)I bsm=a/Wq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: goto 1a4
      // 19a: ldc2_w 6551521247336335878
      // 19d: lload 2
      // 19e: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: athrow
      // 1a4: ixor
      // 1a5: lload 2
      // 1a6: lconst_0
      // 1a7: lcmp
      // 1a8: iflt 3d8
      // 1ab: istore 21
      // 1ad: aload 11
      // 1af: ifnull 3c5
      // 1b2: aload 12
      // 1b4: checkcast a/e_
      // 1b7: astore 16
      // 1b9: invokestatic a/jX.o ()La/jI;
      // 1bc: astore 17
      // 1be: aload 0
      // 1bf: getfield a/Wq.Q La/aV;
      // 1c2: aload 0
      // 1c3: getfield a/Wq.R La/CJ9;
      // 1c6: aload 16
      // 1c8: aload 17
      // 1ca: aload 14
      // 1cc: aload 13
      // 1ce: invokevirtual a/oI.vF ()D
      // 1d1: aload 4
      // 1d3: invokevirtual a/zU.c ()La/tQ;
      // 1d6: invokevirtual a/aV.w (La/CJ9;La/e_;La/rq;La/CNk;DLa/tQ;)Z
      // 1d9: pop
      // 1da: invokestatic a/oR.B ()V
      // 1dd: return
      // 1de: aload 15
      // 1e0: instanceof a/gD
      // 1e3: lconst_0
      // 1e4: lload 2
      // 1e5: lcmp
      // 1e6: ifge 236
      // 1e9: dup
      // 1ea: aload 11
      // 1ec: ifnonnull 235
      // 1ef: istore 20
      // 1f1: lload 2
      // 1f2: lconst_1
      // 1f3: lcmp
      // 1f4: ifle 21b
      // 1f7: ifeq 219
      // 1fa: iload 20
      // 1fc: lload 2
      // 1fd: ldc2_w -90781650499192966
      // 200: lcmp
      // 201: ifle 3d8
      // 204: sipush 16338
      // 207: ldc2_w 1506237336384613064
      // 20a: lload 2
      // 20b: lxor
      // 20c: invokedynamic f (IJ)I bsm=a/Wq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: ixor
      // 212: istore 21
      // 214: aload 11
      // 216: ifnull 3c5
      // 219: iload 20
      // 21b: sipush 15325
      // 21e: ldc2_w 6828702542317760196
      // 221: lload 2
      // 222: lxor
      // 223: invokedynamic f (IJ)I bsm=a/Wq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: goto 235
      // 22b: ldc2_w 6551521247336335878
      // 22e: lload 2
      // 22f: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 234: athrow
      // 235: ixor
      // 236: istore 21
      // 238: aload 11
      // 23a: ifnull 3c5
      // 23d: aload 15
      // 23f: lload 2
      // 240: lconst_1
      // 241: lcmp
      // 242: ifle 29b
      // 245: checkcast a/gD
      // 248: aload 11
      // 24a: ifnonnull 29b
      // 24d: astore 16
      // 24f: aload 12
      // 251: lload 2
      // 252: ldc2_w 4465024868356302258
      // 255: lcmp
      // 256: ifgt 261
      // 259: instanceof a/e_
      // 25c: ifeq 299
      // 25f: aload 12
      // 261: checkcast a/e_
      // 264: astore 17
      // 266: aload 0
      // 267: aload 17
      // 269: aload 16
      // 26b: lload 9
      // 26d: aload 14
      // 26f: aload 4
      // 271: invokevirtual a/zU.c ()La/tQ;
      // 274: bipush 5
      // 275: anewarray 4
      // 278: dup_x1
      // 279: swap
      // 27a: bipush 4
      // 27b: swap
      // 27c: aastore
      // 27d: dup_x1
      // 27e: swap
      // 27f: bipush 3
      // 280: swap
      // 281: aastore
      // 282: dup_x2
      // 283: dup_x2
      // 284: pop
      // 285: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 288: bipush 2
      // 289: swap
      // 28a: aastore
      // 28b: dup_x1
      // 28c: swap
      // 28d: bipush 1
      // 28e: swap
      // 28f: aastore
      // 290: dup_x1
      // 291: swap
      // 292: bipush 0
      // 293: swap
      // 294: aastore
      // 295: invokevirtual a/Wq.k ([Ljava/lang/Object;)V
      // 298: return
      // 299: aload 15
      // 29b: instanceof a/Vz
      // 29e: aload 11
      // 2a0: ifnonnull 340
      // 2a3: ifeq 2fe
      // 2a6: goto 2b3
      // 2a9: ldc2_w 6551521247336335878
      // 2ac: lload 2
      // 2ad: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b2: athrow
      // 2b3: aload 15
      // 2b5: checkcast a/Vz
      // 2b8: astore 16
      // 2ba: lconst_0
      // 2bb: lload 2
      // 2bc: lcmp
      // 2bd: ifgt 329
      // 2c0: aload 11
      // 2c2: ifnonnull 329
      // 2c5: aload 12
      // 2c7: instanceof a/e_
      // 2ca: ifeq 2fe
      // 2cd: goto 2da
      // 2d0: ldc2_w 6551521247336335878
      // 2d3: lload 2
      // 2d4: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d9: athrow
      // 2da: aload 12
      // 2dc: checkcast a/e_
      // 2df: astore 17
      // 2e1: aload 0
      // 2e2: getfield a/Wq.Q La/aV;
      // 2e5: aload 0
      // 2e6: getfield a/Wq.R La/CJ9;
      // 2e9: aload 17
      // 2eb: aload 16
      // 2ed: aload 14
      // 2ef: aload 13
      // 2f1: invokevirtual a/oI.vF ()D
      // 2f4: aload 4
      // 2f6: invokevirtual a/zU.c ()La/tQ;
      // 2f9: invokevirtual a/aV.u (La/CJ9;La/e_;La/Vz;La/CNk;DLa/tQ;)Z
      // 2fc: pop
      // 2fd: return
      // 2fe: aload 0
      // 2ff: aload 12
      // 301: lload 5
      // 303: aload 14
      // 305: aload 4
      // 307: invokevirtual a/zU.c ()La/tQ;
      // 30a: bipush 4
      // 30b: anewarray 4
      // 30e: dup_x1
      // 30f: swap
      // 310: bipush 3
      // 311: swap
      // 312: aastore
      // 313: dup_x1
      // 314: swap
      // 315: bipush 2
      // 316: swap
      // 317: aastore
      // 318: dup_x2
      // 319: dup_x2
      // 31a: pop
      // 31b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 31e: bipush 1
      // 31f: swap
      // 320: aastore
      // 321: dup_x1
      // 322: swap
      // 323: bipush 0
      // 324: swap
      // 325: aastore
      // 326: invokevirtual a/Wq.i ([Ljava/lang/Object;)V
      // 329: aload 12
      // 32b: aload 11
      // 32d: ifnonnull 345
      // 330: instanceof a/e_
      // 333: goto 340
      // 336: ldc2_w 6551521247336335878
      // 339: lload 2
      // 33a: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33f: athrow
      // 340: ifeq 3c4
      // 343: aload 12
      // 345: checkcast a/e_
      // 348: astore 16
      // 34a: aload 13
      // 34c: invokevirtual a/oI.o6 ()Ljava/util/List;
      // 34f: astore 17
      // 351: bipush 0
      // 352: istore 18
      // 354: iload 18
      // 356: aload 17
      // 358: invokeinterface java/util/List.size ()I 1
      // 35d: if_icmpge 3c4
      // 360: aload 17
      // 362: iload 18
      // 364: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 369: checkcast a/Ag
      // 36c: astore 19
      // 36e: aload 11
      // 370: lload 2
      // 371: ldc2_w -3561561154554192695
      // 374: lcmp
      // 375: ifle 3c1
      // 378: ifnonnull 3bf
      // 37b: aload 19
      // 37d: invokevirtual a/Ag.jP ()La/pD;
      // 380: invokeinterface a/pD.properties ()La/m; 1
      // 385: invokevirtual a/m.fJ ()Z
      // 388: ifeq 3bc
      // 38b: goto 398
      // 38e: ldc2_w 6551521247336335878
      // 391: lload 2
      // 392: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 397: athrow
      // 398: aload 0
      // 399: getfield a/Wq.Q La/aV;
      // 39c: aload 0
      // 39d: getfield a/Wq.R La/CJ9;
      // 3a0: aload 16
      // 3a2: aload 19
      // 3a4: aload 14
      // 3a6: aload 4
      // 3a8: invokevirtual a/zU.c ()La/tQ;
      // 3ab: invokevirtual a/aV.m (La/CJ9;La/e_;La/Ag;La/CNk;La/tQ;)Z
      // 3ae: pop
      // 3af: goto 3bc
      // 3b2: ldc2_w 6551521247336335878
      // 3b5: lload 2
      // 3b6: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bb: athrow
      // 3bc: iinc 18 1
      // 3bf: aload 11
      // 3c1: ifnull 354
      // 3c4: return
      // 3c5: iload 21
      // 3c7: iload 20
      // 3c9: ixor
      // 3ca: sipush 4688
      // 3cd: ldc2_w 5008621639697434434
      // 3d0: lload 2
      // 3d1: lxor
      // 3d2: invokedynamic f (IJ)I bsm=a/Wq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d7: ixor
      // 3d8: tableswitch 40 0 5 -664 -319 -411 -550 -506 -506
      // 400: aconst_null
      // 401: athrow
      // try (42 -> 47): 48 a/Pl
      // try (46 -> 55): 56 a/Pl
      // try (52 -> 63): 64 a/Pl
      // try (121 -> 124): 125 a/Pl
      // try (141 -> 150): 151 a/Pl
      // try (156 -> 163): 168 a/Pl
      // try (190 -> 198): 199 a/Pl
      // try (258 -> 266): 267 a/Pl
      // try (333 -> 337): 338 a/Pl
      // try (349 -> 354): 355 a/Pl
      // try (407 -> 411): 412 a/Pl
      // try (434 -> 445): 446 a/Pl
      // try (440 -> 461): 462 a/Pl
   }

   private void i(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast a/TD
      // 011: astore 5
      // 013: dup
      // 014: bipush 3
      // 015: aaload
      // 016: checkcast a/tQ
      // 019: astore 4
      // 01b: dup
      // 01c: bipush 2
      // 01d: aaload
      // 01e: checkcast a/CNk
      // 021: astore 6
      // 023: pop
      // 024: getstatic a/Wq.a J
      // 027: lload 2
      // 028: lxor
      // 029: lstore 2
      // 02a: lload 2
      // 02b: dup2
      // 02c: ldc2_w 44573679679540
      // 02f: lxor
      // 030: lstore 7
      // 032: pop2
      // 033: ldc2_w 986916066641166458
      // 036: lload 2
      // 037: invokedynamic T (JJ)[Ljava/lang/String; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: astore 9
      // 03e: aload 5
      // 040: instanceof a/re
      // 043: dup
      // 044: istore 14
      // 046: aload 9
      // 048: ifnonnull 095
      // 04b: ifeq 078
      // 04e: goto 05b
      // 051: ldc2_w 987032979206004063
      // 054: lload 2
      // 055: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: athrow
      // 05b: iload 14
      // 05d: sipush 2000
      // 060: ldc2_w 3204704514176796063
      // 063: lload 2
      // 064: lxor
      // 065: lload 2
      // 066: lconst_0
      // 067: lcmp
      // 068: ifle 082
      // 06b: invokedynamic f (IJ)I bsm=a/Wq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: ixor
      // 071: istore 15
      // 073: aload 9
      // 075: ifnull 1bb
      // 078: iload 14
      // 07a: sipush 9589
      // 07d: ldc2_w 4409771030813370164
      // 080: lload 2
      // 081: lxor
      // 082: invokedynamic f (IJ)I bsm=a/Wq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: ixor
      // 088: goto 095
      // 08b: ldc2_w 987032979206004063
      // 08e: lload 2
      // 08f: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: istore 15
      // 097: aload 9
      // 099: ifnull 1bb
      // 09c: aload 5
      // 09e: checkcast a/re
      // 0a1: astore 10
      // 0a3: aload 0
      // 0a4: aload 10
      // 0a6: aload 6
      // 0a8: lload 7
      // 0aa: aload 4
      // 0ac: bipush 4
      // 0ad: anewarray 4
      // 0b0: dup_x1
      // 0b1: swap
      // 0b2: bipush 3
      // 0b3: swap
      // 0b4: aastore
      // 0b5: dup_x2
      // 0b6: dup_x2
      // 0b7: pop
      // 0b8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bb: bipush 2
      // 0bc: swap
      // 0bd: aastore
      // 0be: dup_x1
      // 0bf: swap
      // 0c0: bipush 1
      // 0c1: swap
      // 0c2: aastore
      // 0c3: dup_x1
      // 0c4: swap
      // 0c5: bipush 0
      // 0c6: swap
      // 0c7: aastore
      // 0c8: invokevirtual a/Wq.v ([Ljava/lang/Object;)V
      // 0cb: return
      // 0cc: aload 5
      // 0ce: instanceof a/e_
      // 0d1: lload 2
      // 0d2: lconst_0
      // 0d3: lcmp
      // 0d4: iflt 0e5
      // 0d7: aload 9
      // 0d9: ifnonnull 122
      // 0dc: dup
      // 0dd: lconst_1
      // 0de: lload 2
      // 0df: lcmp
      // 0e0: ifgt 114
      // 0e3: istore 14
      // 0e5: ifeq 105
      // 0e8: iload 14
      // 0ea: sipush 30815
      // 0ed: lconst_0
      // 0ee: lload 2
      // 0ef: lcmp
      // 0f0: ifgt 1cd
      // 0f3: ldc2_w 329711124102035997
      // 0f6: lload 2
      // 0f7: lxor
      // 0f8: invokedynamic f (IJ)I bsm=a/Wq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: ixor
      // 0fe: istore 15
      // 100: aload 9
      // 102: ifnull 1bb
      // 105: iload 14
      // 107: sipush 12613
      // 10a: ldc2_w 4916102425288602379
      // 10d: lload 2
      // 10e: lxor
      // 10f: invokedynamic f (IJ)I bsm=a/Wq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: ixor
      // 115: goto 122
      // 118: ldc2_w 987032979206004063
      // 11b: lload 2
      // 11c: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: athrow
      // 122: istore 15
      // 124: aload 9
      // 126: ifnull 1bb
      // 129: aload 5
      // 12b: checkcast a/e_
      // 12e: astore 10
      // 130: aload 9
      // 132: ifnull 140
      // 135: return
      // 136: ldc2_w 987032979206004063
      // 139: lload 2
      // 13a: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: athrow
      // 140: aload 5
      // 142: invokeinterface a/TD.properties ()La/Lr; 1
      // 147: invokevirtual a/Lr.UU ()La/oI;
      // 14a: invokevirtual a/oI.oW ()Ljava/util/List;
      // 14d: astore 11
      // 14f: bipush 0
      // 150: istore 12
      // 152: iload 12
      // 154: aload 11
      // 156: invokeinterface java/util/List.size ()I 1
      // 15b: if_icmpge 1ba
      // 15e: aload 11
      // 160: iload 12
      // 162: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 167: checkcast a/pD
      // 16a: astore 13
      // 16c: aload 9
      // 16e: lload 2
      // 16f: lconst_0
      // 170: lcmp
      // 171: ifle 1b7
      // 174: ifnonnull 1b5
      // 177: aload 13
      // 179: invokeinterface a/pD.properties ()La/m; 1
      // 17e: invokevirtual a/m.fJ ()Z
      // 181: ifeq 1b2
      // 184: goto 191
      // 187: ldc2_w 987032979206004063
      // 18a: lload 2
      // 18b: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: athrow
      // 191: aload 0
      // 192: getfield a/Wq.Q La/aV;
      // 195: aload 0
      // 196: getfield a/Wq.R La/CJ9;
      // 199: aload 10
      // 19b: aload 13
      // 19d: aload 6
      // 19f: aload 4
      // 1a1: invokevirtual a/aV.O (La/CJ9;La/e_;La/pD;La/CNk;La/tQ;)Z
      // 1a4: pop
      // 1a5: goto 1b2
      // 1a8: ldc2_w 987032979206004063
      // 1ab: lload 2
      // 1ac: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: athrow
      // 1b2: iinc 12 1
      // 1b5: aload 9
      // 1b7: ifnull 152
      // 1ba: return
      // 1bb: iload 15
      // 1bd: iload 14
      // 1bf: ixor
      // 1c0: sipush 2000
      // 1c3: ldc2_w 3204704514176796063
      // 1c6: lload 2
      // 1c7: lxor
      // 1c8: invokedynamic f (IJ)I bsm=a/Wq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: ixor
      // 1ce: tableswitch 30 0 3 -306 -258 -153 -165
      // 1ec: aconst_null
      // 1ed: athrow
      // try (41 -> 44): 45 a/Pl
      // try (61 -> 70): 71 a/Pl
      // try (139 -> 148): 149 a/Pl
      // try (159 -> 162): 162 a/Pl
      // try (182 -> 192): 193 a/Pl
      // try (188 -> 207): 208 a/Pl
   }

   private void v(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast a/re
      // 011: astore 2
      // 012: dup
      // 013: bipush 1
      // 014: aaload
      // 015: checkcast a/CNk
      // 018: astore 5
      // 01a: dup
      // 01b: bipush 3
      // 01c: aaload
      // 01d: checkcast a/tQ
      // 020: astore 6
      // 022: pop
      // 023: getstatic a/Wq.a J
      // 026: lload 3
      // 027: lxor
      // 028: lstore 3
      // 029: ldc2_w -976658684210036806
      // 02c: lload 3
      // 02d: invokedynamic T (JJ)[Ljava/lang/String; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: aconst_null
      // 033: astore 8
      // 035: astore 7
      // 037: aload 2
      // 038: invokevirtual a/re.properties ()La/Lr;
      // 03b: invokevirtual a/Lr.UU ()La/oI;
      // 03e: invokevirtual a/oI.oW ()Ljava/util/List;
      // 041: astore 9
      // 043: bipush 0
      // 044: istore 10
      // 046: iload 10
      // 048: aload 9
      // 04a: invokeinterface java/util/List.size ()I 1
      // 04f: if_icmpge 0ea
      // 052: aload 9
      // 054: lload 3
      // 055: ldc2_w 2843399169727208800
      // 058: lcmp
      // 059: ifgt 068
      // 05c: aload 7
      // 05e: ifnonnull 0f9
      // 061: iload 10
      // 063: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 068: checkcast a/pD
      // 06b: astore 11
      // 06d: aload 7
      // 06f: lload 3
      // 070: lconst_1
      // 071: lcmp
      // 072: iflt 0e7
      // 075: ifnonnull 0e5
      // 078: aload 11
      // 07a: invokeinterface a/pD.properties ()La/m; 1
      // 07f: invokevirtual a/m.fJ ()Z
      // 082: ifeq 0e2
      // 085: goto 092
      // 088: ldc2_w -976531573514788193
      // 08b: lload 3
      // 08c: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: aload 8
      // 094: aload 7
      // 096: ifnonnull 0cb
      // 099: goto 0a6
      // 09c: ldc2_w -976531573514788193
      // 09f: lload 3
      // 0a0: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: ifnonnull 0cd
      // 0a9: goto 0b6
      // 0ac: ldc2_w -976531573514788193
      // 0af: lload 3
      // 0b0: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: athrow
      // 0b6: aload 0
      // 0b7: getfield a/Wq.b La/CER;
      // 0ba: aload 2
      // 0bb: invokevirtual a/CER.A (La/re;)La/rD;
      // 0be: goto 0cb
      // 0c1: ldc2_w -976531573514788193
      // 0c4: lload 3
      // 0c5: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: astore 8
      // 0cd: aload 0
      // 0ce: getfield a/Wq.b La/CER;
      // 0d1: aload 0
      // 0d2: getfield a/Wq.R La/CJ9;
      // 0d5: aload 8
      // 0d7: aload 11
      // 0d9: bipush -1
      // 0da: aload 5
      // 0dc: aload 6
      // 0de: invokevirtual a/CER.Y (La/CJ9;La/rD;La/pD;ILa/CNk;La/tQ;)Z
      // 0e1: pop
      // 0e2: iinc 10 1
      // 0e5: aload 7
      // 0e7: ifnull 046
      // 0ea: aload 2
      // 0eb: lload 3
      // 0ec: ldc2_w 747512045135724289
      // 0ef: lcmp
      // 0f0: ifge 068
      // 0f3: invokevirtual a/re.l6 ()La/CEP;
      // 0f6: invokevirtual a/CEP.mg ()Ljava/util/List;
      // 0f9: astore 10
      // 0fb: bipush 0
      // 0fc: istore 11
      // 0fe: iload 11
      // 100: aload 10
      // 102: invokeinterface java/util/List.size ()I 1
      // 107: if_icmpge 1dc
      // 10a: aload 10
      // 10c: iload 11
      // 10e: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 113: checkcast a/Cj
      // 116: invokevirtual a/Cj.yv ()Ljava/util/List;
      // 119: astore 12
      // 11b: bipush 0
      // 11c: istore 13
      // 11e: iload 13
      // 120: aload 12
      // 122: invokeinterface java/util/List.size ()I 1
      // 127: if_icmpge 1ce
      // 12a: aload 12
      // 12c: iload 13
      // 12e: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 133: checkcast a/pD
      // 136: astore 14
      // 138: aload 7
      // 13a: lconst_0
      // 13b: lload 3
      // 13c: lcmp
      // 13d: ifgt 1cb
      // 140: ifnonnull 1c9
      // 143: aload 7
      // 145: lconst_0
      // 146: lload 3
      // 147: lcmp
      // 148: ifge 1d9
      // 14b: ifnonnull 1d7
      // 14e: goto 15b
      // 151: ldc2_w -976531573514788193
      // 154: lload 3
      // 155: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: athrow
      // 15b: aload 14
      // 15d: invokeinterface a/pD.properties ()La/m; 1
      // 162: invokevirtual a/m.fJ ()Z
      // 165: ifeq 1c6
      // 168: goto 175
      // 16b: ldc2_w -976531573514788193
      // 16e: lload 3
      // 16f: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: athrow
      // 175: aload 8
      // 177: aload 7
      // 179: ifnonnull 1ae
      // 17c: goto 189
      // 17f: ldc2_w -976531573514788193
      // 182: lload 3
      // 183: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: athrow
      // 189: ifnonnull 1b0
      // 18c: goto 199
      // 18f: ldc2_w -976531573514788193
      // 192: lload 3
      // 193: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: athrow
      // 199: aload 0
      // 19a: getfield a/Wq.b La/CER;
      // 19d: aload 2
      // 19e: invokevirtual a/CER.A (La/re;)La/rD;
      // 1a1: goto 1ae
      // 1a4: ldc2_w -976531573514788193
      // 1a7: lload 3
      // 1a8: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: athrow
      // 1ae: astore 8
      // 1b0: aload 0
      // 1b1: getfield a/Wq.b La/CER;
      // 1b4: aload 0
      // 1b5: getfield a/Wq.R La/CJ9;
      // 1b8: aload 8
      // 1ba: aload 14
      // 1bc: iload 11
      // 1be: aload 5
      // 1c0: aload 6
      // 1c2: invokevirtual a/CER.Y (La/CJ9;La/rD;La/pD;ILa/CNk;La/tQ;)Z
      // 1c5: pop
      // 1c6: iinc 13 1
      // 1c9: aload 7
      // 1cb: ifnull 11e
      // 1ce: lconst_1
      // 1cf: lload 3
      // 1d0: lcmp
      // 1d1: ifgt 1d7
      // 1d4: iinc 11 1
      // 1d7: aload 7
      // 1d9: ifnull 0fe
      // 1dc: return
      // try (55 -> 65): 66 a/Pl
      // try (61 -> 73): 74 a/Pl
      // try (70 -> 79): 80 a/Pl
      // try (78 -> 88): 89 a/Pl
      // try (139 -> 151): 152 a/Pl
      // try (145 -> 160): 161 a/Pl
      // try (156 -> 168): 169 a/Pl
      // try (165 -> 174): 175 a/Pl
      // try (173 -> 183): 184 a/Pl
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
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 4
      // 0c: dup
      // 0d: bipush 4
      // 0e: aaload
      // 0f: checkcast a/tQ
      // 12: astore 6
      // 14: dup
      // 15: bipush 3
      // 16: aaload
      // 17: checkcast a/CNk
      // 1a: astore 2
      // 1b: dup
      // 1c: bipush 0
      // 1d: aaload
      // 1e: checkcast a/e_
      // 21: astore 7
      // 23: pop
      // 24: getstatic a/Wq.a J
      // 27: lload 4
      // 29: lxor
      // 2a: lstore 4
      // 2c: ldc2_w 5920621086498463714
      // 2f: lload 4
      // 31: invokedynamic T (JJ)[Ljava/lang/String; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: astore 8
      // 38: aload 0
      // 39: aload 8
      // 3b: ifnonnull 7a
      // 3e: getfield a/Wq.O Z
      // 41: ifne 79
      // 44: goto 52
      // 47: ldc2_w 5920784554356048583
      // 4a: lload 4
      // 4c: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: aload 0
      // 53: getfield a/Wq.W La/MD;
      // 56: invokevirtual a/MD.j ()V
      // 59: aload 0
      // 5a: sipush 13103
      // 5d: ldc2_w 4836748858438102778
      // 60: lload 4
      // 62: lxor
      // 63: invokedynamic f (IJ)I bsm=a/Wq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: putfield a/Wq.O Z
      // 6b: goto 79
      // 6e: ldc2_w 5920784554356048583
      // 71: lload 4
      // 73: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: aload 0
      // 7a: getfield a/Wq.W La/MD;
      // 7d: aload 7
      // 7f: invokevirtual a/MD.h (La/TD;)La/ls;
      // 82: aload 2
      // 83: invokevirtual a/ls.h (La/CNk;)La/ls;
      // 86: astore 9
      // 88: aload 0
      // 89: getfield a/Wq.K La/iC;
      // 8c: aload 9
      // 8e: invokevirtual a/ls.UO ()D
      // 91: d2f
      // 92: aload 9
      // 94: invokevirtual a/ls.Ui ()D
      // 97: d2f
      // 98: aload 9
      // 9a: invokevirtual a/ls.Y ()D
      // 9d: d2f
      // 9e: aload 9
      // a0: invokevirtual a/ls.U ()D
      // a3: d2f
      // a4: aload 0
      // a5: getfield a/Wq.g La/Ra;
      // a8: invokevirtual a/iC.b (FFFFLa/Ra;)La/Ra;
      // ab: invokestatic a/CJB.Y (La/Ra;)La/VX;
      // ae: astore 10
      // b0: new a/tQ
      // b3: dup
      // b4: aload 6
      // b6: invokevirtual a/tQ.Fx ()La/VX;
      // b9: aload 10
      // bb: invokestatic a/CJB.F (La/VX;La/VX;)La/VX;
      // be: aload 6
      // c0: invokevirtual a/tQ.el ()La/AF;
      // c3: invokespecial a/tQ.<init> (La/VX;La/AF;)V
      // c6: astore 11
      // c8: invokestatic a/oR.B ()V
      // cb: bipush 1
      // cc: invokestatic a/oR.k (Z)V
      // cf: aload 0
      // d0: getfield a/Wq.Q La/aV;
      // d3: aload 0
      // d4: getfield a/Wq.R La/CJ9;
      // d7: aload 7
      // d9: aload 1
      // da: bipush 1
      // db: aaload
      // dc: checkcast a/gD
      // df: invokestatic a/jX.t ()La/jI;
      // e2: aload 2
      // e3: aload 11
      // e5: invokevirtual a/aV.s (La/CJ9;La/e_;La/gD;La/rq;La/CNk;La/tQ;)Z
      // e8: pop
      // e9: return
      // try (31 -> 36): 37 a/Pl
      // try (34 -> 51): 52 a/Pl
   }

   private static @Nullable g0 u(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/util/List
      // 11: astore 1
      // 12: pop
      // 13: getstatic a/Wq.a J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: ldc2_w 6455101551815136349
      // 1c: lload 2
      // 1d: invokedynamic T (JJ)[Ljava/lang/String; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: bipush 0
      // 23: istore 5
      // 25: astore 4
      // 27: iload 5
      // 29: aload 1
      // 2a: invokeinterface java/util/List.size ()I 1
      // 2f: if_icmpge 76
      // 32: aload 1
      // 33: iload 5
      // 35: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 3a: checkcast a/g0
      // 3d: astore 6
      // 3f: aload 4
      // 41: lconst_0
      // 42: lload 2
      // 43: lcmp
      // 44: ifge 73
      // 47: ifnonnull 71
      // 4a: aload 6
      // 4c: invokeinterface a/g0.visible ()Z 1
      // 51: ifeq 6e
      // 54: goto 61
      // 57: ldc2_w 6455275673218779512
      // 5a: lload 2
      // 5b: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: aload 6
      // 63: areturn
      // 64: ldc2_w 6455275673218779512
      // 67: lload 2
      // 68: invokedynamic T (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: iinc 5 1
      // 71: aload 4
      // 73: ifnull 27
      // 76: aconst_null
      // 77: areturn
      // try (32 -> 41): 42 a/Pl
      // try (38 -> 48): 48 a/Pl
   }

   static {
      a();
      long var0 = a ^ 89205414645964L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[12];
      int var5 = 0;
      String var6 = "j5¨XÚ*\u000fÞJë51Ò#9|\u00adî¡!t\u0092D·Ô\u0010kÕXGDë9ëA\u0013~\u0016|ãIÒo`{NÓ5$tÈ\u008f\u00ad\u009c\u0006\u0099Ã2\u0007\u001c3fS\u0099\u0094ìüZ\u009cr\u0088\u0091bë\u0011~\u0095[LÝ";
      int var7 = "j5¨XÚ*\u000fÞJë51Ò#9|\u00adî¡!t\u0092D·Ô\u0010kÕXGDë9ëA\u0013~\u0016|ãIÒo`{NÓ5$tÈ\u008f\u00ad\u009c\u0006\u0099Ã2\u0007\u001c3fS\u0099\u0094ìüZ\u009cr\u0088\u0091bë\u0011~\u0095[LÝ"
         .length();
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
                     c = var8;
                     d = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "díüýÈpnº%û.:|<óx";
                  var7 = "díüýÈpnº%û.:|<óx".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20475;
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
         throw new RuntimeException("a/Wq", var15);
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
         throw new RuntimeException("a/Wq" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 57;
         case 1 -> 21;
         case 2 -> 15;
         case 3 -> 28;
         case 4 -> 26;
         case 5 -> 30;
         case 6 -> 29;
         case 7 -> 5;
         case 8 -> 12;
         case 9 -> 17;
         case 10 -> 61;
         case 11 -> 13;
         case 12 -> 49;
         case 13 -> 27;
         case 14 -> 62;
         case 15 -> 34;
         case 16 -> 35;
         case 17 -> 20;
         case 18 -> 9;
         case 19 -> 25;
         case 20 -> 37;
         case 21 -> 23;
         case 22 -> 6;
         case 23 -> 60;
         case 24 -> 38;
         case 25 -> 22;
         case 26 -> 46;
         case 27 -> 0;
         case 28 -> 16;
         case 29 -> 1;
         case 30 -> 42;
         case 31 -> 39;
         case 32 -> 58;
         case 33 -> 55;
         case 34 -> 10;
         case 35 -> 4;
         case 36 -> 63;
         case 37 -> 24;
         case 38 -> 11;
         case 39 -> 41;
         case 40 -> 19;
         case 41 -> 31;
         case 42 -> 32;
         case 43 -> 14;
         case 44 -> 18;
         case 45 -> 48;
         case 46 -> 53;
         case 47 -> 33;
         case 48 -> 2;
         case 49 -> 52;
         case 50 -> 40;
         case 51 -> 7;
         case 52 -> 50;
         case 53 -> 54;
         case 54 -> 59;
         case 55 -> 51;
         case 56 -> 8;
         case 57 -> 3;
         case 58 -> 45;
         case 59 -> 56;
         case 60 -> 44;
         case 61 -> 43;
         case 62 -> 36;
         default -> 47;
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
      f[0] = ")P^u";
      f[1] = "-y'W\u0017}XY,X\u00062%A?_\u000f{M";
      f[2] = "U(\u001d3";
      f[3] = boolean.class;
      h[3] = "java/lang/Boolean";
      f[4] = void.class;
      h[4] = "java/lang/Void";
      f[5] = "p\u001d<\u000b";
      f[6] = ":IjU";
      f[7] = "qf_\u000e\fLziNAmBqbJ\u001b";
      f[8] = "|Y\u001d(?G~F\u0004NF5i\\\u0019$w[h\u0003\u0007N";
      f[9] = "\u0002W==M\u001bJC0|4X;\u00154{OMJN1=\u000b \u0000\u0011+:S^A_}>4";
      f[10] = "\r\u0012o\"v1\u000fP|4\u0007<6Ueg~(T\u0002s9bU\n\u00004&z7]\u0016j:\u0007";
      f[11] = "C\u001f,N\u0005\u0019\u000b\u000b!\u000f|Bz]%\b\u0007O\u000b\u0006 NC\"";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, Wq.class.getClassLoader());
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
            var12 = b(526063357176531L, 0L);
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(526063357176531L, 0L);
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
            var23 = b(526063357176531L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 221 && var8 != 'D' && var8 != 'j' && var8 != 233) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'A') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'T') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 221) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'D') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'j') {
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
         throw new RuntimeException("a/Wq" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
