package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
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

public class oj implements KN {
   private final cg W;
   private final iC q;
   private final Ra x;
   private final Ra E;
   private WC[] y;
   private final ME U;
   private @Nullable _F r;
   private @Nullable nR Y;
   private int X;
   private Ss[] V;
   private int H;
   private static final long a = odd.ZM(MethodHandles.lookup().lookupClass());
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map h = new HashMap(13);
   private static final Object[] k = new Object[7];
   private static final String[] l = new String[7];

   oj(long var1, short var3, cg var4) {
      long var5 = (var1 << 16 | (long)var3 << 48 >>> 48) ^ a;
      long var7 = var5 ^ 131509801680697L;
      super();
      this.q = new iC();
      this.x = new Ra(0.0F, 0.0F, 0.0F, 0.0F);
      this.E = new Ra(0.0F, 0.0F, 0.0F, 0.0F);
      WC[] var10001 = new WC[0];
      Object[] var10005 = new Object[]{null, null, b<"h">(24462, 7444374955955932901L ^ var5)};
      var10005[1] = var7;
      var10005[0] = var10001;
      this.y = E(var10005);
      this.U = new ME();
      this.V = new Ss[4];
      this.W = var4;
   }

   void s(Object[] var1) {
      _F var3 = (_F)var1[0];
      LB var2 = (LB)var1[2];
      nR var4 = (nR)var1[1];
      long var5 = (Long)var1[3];
      var5 = a ^ var5;
      long var7 = var5 ^ 104459356743320L;
      long var9 = var5 ^ 134805479286715L;

      try {
         if (this.Y != null) {
            throw new IllegalStateException((String)null);
         }
      } catch (IllegalStateException var12) {
         throw d<"ú">(var12, 8224790034551855548L, var5);
      }

      tQ var11 = tQ.k();
      this.y[0].M(new Object[]{var9, var3.S().k(), var11.Fx()});
      var4.G(new Object[]{var11, var7, var2});
      this.Y = var4;
      this.r = var3;
      this.X = b<"h">(15831, 3494208567559333834L ^ var5);
   }

   void V(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 106809630295007L;
      int var6 = this.X;

      try {
         this.t(new Object[]{var4});
         if (var6 > 0) {
            throw new IllegalStateException((String)null);
         }
      } catch (IllegalStateException var7) {
         throw d<"ú">(var7, -6014241856479557871L, var2);
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   void t(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 59838782335151L;
      long var6 = var2 ^ 14441727317211L;
      nR var9 = this.h(new Object[]{var4});
      AY[] var10000 = d<"ú">(1485875997959576502L, var2);
      _F var10 = Objects.requireNonNull(this.r, null);
      AY[] var8 = var10000;
      int var11 = this.X;

      label46:
      while (true) {
         if (var11 >= 0) {
            try {
               WC var10002 = this.y[var11];
               X(new Object[]{var6, var9, var10002});
            } catch (IllegalStateException var14) {
               throw d<"ú">(var14, 1485628795351711494L, var2);
            }

            do {
               try {
                  if (var2 >= 1L) {
                     if (var8 != null) {
                        break label46;
                     }

                     var11--;
                  }

                  if (var8 == null) {
                     continue label46;
                  }
               } catch (IllegalStateException var15) {
                  throw d<"ú">(var15, 1485628795351711494L, var2);
               }
            } while (1L >= var2);
         }

         this.X = b<"h">(15831, 3494157092336779632L ^ var2);
         this.Y = null;
         this.r = null;
         var11 = this.H;
         this.H = b<"h">(15831, 3494157092336779632L ^ var2);
         break;
      }

      int var12 = 0;

      while (var12 < var11) {
         Ss var13 = this.V[var12];
         this.V[var12] = null;
         var13.q(var10);
         var12++;
         if (var8 != null) {
            break;
         }
      }
   }

   @Override
   public void R() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/oj.a J
      // 03: ldc2_w 104276909951488
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 87375341374968
      // 0d: lxor
      // 0e: lstore 3
      // 0f: dup2
      // 10: ldc2_w 126947065389301
      // 13: lxor
      // 14: lstore 5
      // 16: dup2
      // 17: ldc2_w 46971993962415
      // 1a: lxor
      // 1b: lstore 7
      // 1d: pop2
      // 1e: ldc2_w 3587571489733017313
      // 21: lload 1
      // 22: invokedynamic ú (JJ)[La/AY; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: astore 9
      // 29: aload 9
      // 2b: aload 0
      // 2c: lload 3
      // 2d: bipush 1
      // 2e: anewarray 4
      // 31: dup_x2
      // 32: dup_x2
      // 33: pop
      // 34: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 37: bipush 0
      // 38: swap
      // 39: aastore
      // 3a: invokevirtual a/oj.h ([Ljava/lang/Object;)La/nR;
      // 3d: pop
      // 3e: ifnonnull ce
      // 41: aload 0
      // 42: getfield a/oj.X I
      // 45: bipush 1
      // 46: iadd
      // 47: aload 0
      // 48: getfield a/oj.y [La/WC;
      // 4b: arraylength
      // 4c: if_icmpne 99
      // 4f: goto 5c
      // 52: ldc2_w 3587533402610702929
      // 55: lload 1
      // 56: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 0
      // 5d: aload 0
      // 5e: getfield a/oj.y [La/WC;
      // 61: bipush 2
      // 62: aload 0
      // 63: getfield a/oj.y [La/WC;
      // 66: arraylength
      // 67: imul
      // 68: lload 7
      // 6a: dup2_x1
      // 6b: pop2
      // 6c: bipush 3
      // 6d: anewarray 4
      // 70: dup_x1
      // 71: swap
      // 72: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 75: bipush 2
      // 76: swap
      // 77: aastore
      // 78: dup_x2
      // 79: dup_x2
      // 7a: pop
      // 7b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7e: bipush 1
      // 7f: swap
      // 80: aastore
      // 81: dup_x1
      // 82: swap
      // 83: bipush 0
      // 84: swap
      // 85: aastore
      // 86: invokestatic a/oj.E ([Ljava/lang/Object;)[La/WC;
      // 89: putfield a/oj.y [La/WC;
      // 8c: goto 99
      // 8f: ldc2_w 3587533402610702929
      // 92: lload 1
      // 93: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: athrow
      // 99: aload 0
      // 9a: getfield a/oj.y [La/WC;
      // 9d: aload 0
      // 9e: getfield a/oj.X I
      // a1: bipush 1
      // a2: iadd
      // a3: aaload
      // a4: aload 0
      // a5: getfield a/oj.y [La/WC;
      // a8: aload 0
      // a9: getfield a/oj.X I
      // ac: aaload
      // ad: lload 5
      // af: bipush 2
      // b0: anewarray 4
      // b3: dup_x2
      // b4: dup_x2
      // b5: pop
      // b6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b9: bipush 1
      // ba: swap
      // bb: aastore
      // bc: dup_x1
      // bd: swap
      // be: bipush 0
      // bf: swap
      // c0: aastore
      // c1: invokevirtual a/WC.G ([Ljava/lang/Object;)V
      // c4: aload 0
      // c5: dup
      // c6: getfield a/oj.X I
      // c9: bipush 1
      // ca: iadd
      // cb: putfield a/oj.X I
      // ce: return
      // try (22 -> 45): 46 java/lang/IllegalStateException
      // try (37 -> 83): 84 java/lang/IllegalStateException
   }

   @Override
   public void l(float param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/oj.a J
      // 003: ldc2_w 28342057750923
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 7002033759733
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 9240929015411
      // 014: lxor
      // 015: lstore 7
      // 017: pop2
      // 018: ldc2_w -1566449669788195478
      // 01b: lload 3
      // 01c: invokedynamic ú (JJ)[La/AY; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: aload 0
      // 022: lload 7
      // 024: bipush 1
      // 025: anewarray 4
      // 028: dup_x2
      // 029: dup_x2
      // 02a: pop
      // 02b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 02e: bipush 0
      // 02f: swap
      // 030: aastore
      // 031: invokevirtual a/oj.h ([Ljava/lang/Object;)La/nR;
      // 034: astore 10
      // 036: astore 9
      // 038: fload 1
      // 039: aload 9
      // 03b: ifnonnull 05e
      // 03e: fconst_0
      // 03f: fcmpl
      // 040: iflt 075
      // 043: goto 050
      // 046: ldc2_w -1566622033967562278
      // 049: lload 3
      // 04a: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: athrow
      // 050: fload 1
      // 051: goto 05e
      // 054: ldc2_w -1566622033967562278
      // 057: lload 3
      // 058: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: athrow
      // 05e: fconst_1
      // 05f: aload 9
      // 061: ifnonnull 09e
      // 064: fcmpg
      // 065: ifle 08a
      // 068: goto 075
      // 06b: ldc2_w -1566622033967562278
      // 06e: lload 3
      // 06f: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: new java/lang/IllegalArgumentException
      // 078: dup
      // 079: fload 1
      // 07a: pop
      // 07b: aconst_null
      // 07c: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 07f: athrow
      // 080: ldc2_w -1566622033967562278
      // 083: lload 3
      // 084: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: fload 2
      // 08b: aload 9
      // 08d: ifnonnull 0b0
      // 090: fconst_0
      // 091: goto 09e
      // 094: ldc2_w -1566622033967562278
      // 097: lload 3
      // 098: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: fcmpl
      // 09f: iflt 0b6
      // 0a2: fload 2
      // 0a3: goto 0b0
      // 0a6: ldc2_w -1566622033967562278
      // 0a9: lload 3
      // 0aa: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: ldc Infinity
      // 0b2: fcmpg
      // 0b3: iflt 0cb
      // 0b6: new java/lang/IllegalArgumentException
      // 0b9: dup
      // 0ba: fload 2
      // 0bb: pop
      // 0bc: aconst_null
      // 0bd: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0c0: athrow
      // 0c1: ldc2_w -1566622033967562278
      // 0c4: lload 3
      // 0c5: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: aload 0
      // 0cc: invokevirtual a/oj.R ()V
      // 0cf: aload 0
      // 0d0: getfield a/oj.y [La/WC;
      // 0d3: aload 0
      // 0d4: getfield a/oj.X I
      // 0d7: aaload
      // 0d8: astore 11
      // 0da: aload 11
      // 0dc: dup
      // 0dd: getfield a/WC.v I
      // 0e0: bipush 1
      // 0e1: iadd
      // 0e2: putfield a/WC.v I
      // 0e5: aload 10
      // 0e7: aload 11
      // 0e9: fload 1
      // 0ea: fload 2
      // 0eb: lload 5
      // 0ed: bipush 4
      // 0ee: anewarray 4
      // 0f1: dup_x2
      // 0f2: dup_x2
      // 0f3: pop
      // 0f4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f7: bipush 3
      // 0f8: swap
      // 0f9: aastore
      // 0fa: dup_x1
      // 0fb: swap
      // 0fc: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0ff: bipush 2
      // 100: swap
      // 101: aastore
      // 102: dup_x1
      // 103: swap
      // 104: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 107: bipush 1
      // 108: swap
      // 109: aastore
      // 10a: dup_x1
      // 10b: swap
      // 10c: bipush 0
      // 10d: swap
      // 10e: aastore
      // 10f: invokevirtual a/nR.K ([Ljava/lang/Object;)V
      // 112: return
      // try (31 -> 37): 38 java/lang/IllegalStateException
      // try (34 -> 43): 44 java/lang/IllegalStateException
      // try (48 -> 53): 54 java/lang/IllegalStateException
      // try (51 -> 65): 65 java/lang/IllegalStateException
      // try (69 -> 73): 74 java/lang/IllegalStateException
      // try (78 -> 81): 82 java/lang/IllegalStateException
      // try (86 -> 96): 96 java/lang/IllegalStateException
   }

   @Override
   public void p() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/oj.a J
      // 03: ldc2_w 66540571404811
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 49640613178867
      // 0d: lxor
      // 0e: lstore 3
      // 0f: dup2
      // 10: ldc2_w 24652781375879
      // 13: lxor
      // 14: lstore 5
      // 16: pop2
      // 17: ldc2_w 1279865694366260970
      // 1a: lload 1
      // 1b: invokedynamic ú (JJ)[La/AY; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: astore 7
      // 22: aload 7
      // 24: aload 0
      // 25: lload 3
      // 26: bipush 1
      // 27: anewarray 4
      // 2a: dup_x2
      // 2b: dup_x2
      // 2c: pop
      // 2d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 30: bipush 0
      // 31: swap
      // 32: aastore
      // 33: invokevirtual a/oj.h ([Ljava/lang/Object;)La/nR;
      // 36: astore 8
      // 38: ifnonnull 93
      // 3b: aload 0
      // 3c: getfield a/oj.X I
      // 3f: ifne 62
      // 42: goto 4f
      // 45: ldc2_w 1279612513700788826
      // 48: lload 1
      // 49: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: new java/lang/IllegalStateException
      // 52: dup
      // 53: aconst_null
      // 54: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 57: athrow
      // 58: ldc2_w 1279612513700788826
      // 5b: lload 1
      // 5c: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: lload 5
      // 64: aload 8
      // 66: aload 0
      // 67: getfield a/oj.y [La/WC;
      // 6a: aload 0
      // 6b: getfield a/oj.X I
      // 6e: aaload
      // 6f: bipush 3
      // 70: anewarray 4
      // 73: dup_x1
      // 74: swap
      // 75: bipush 2
      // 76: swap
      // 77: aastore
      // 78: dup_x1
      // 79: swap
      // 7a: bipush 1
      // 7b: swap
      // 7c: aastore
      // 7d: dup_x2
      // 7e: dup_x2
      // 7f: pop
      // 80: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 83: bipush 0
      // 84: swap
      // 85: aastore
      // 86: invokestatic a/oj.X ([Ljava/lang/Object;)V
      // 89: aload 0
      // 8a: dup
      // 8b: getfield a/oj.X I
      // 8e: bipush 1
      // 8f: isub
      // 90: putfield a/oj.X I
      // 93: return
      // try (32 -> 36): 37 java/lang/IllegalStateException
      // try (33 -> 46): 46 java/lang/IllegalStateException
   }

   @Override
   public void j(float var1, float var2) {
      long var3 = a ^ 100357950721611L;
      long var5 = var3 ^ 44641185225682L;
      Object[] var10009 = new Object[]{null, null, null, null, null, null, var2};
      var10009[5] = var5;
      var10009[4] = var1;
      var10009[3] = 1.0F;
      var10009[2] = 0.0F;
      var10009[1] = 0.0F;
      var10009[0] = 1.0F;
      this.j(var10009);
   }

   @Override
   public void V(float var1, float var2) {
      long var3 = a ^ 72615227262326L;
      long var5 = var3 ^ 54789575512303L;
      Object[] var10009 = new Object[]{null, null, null, null, null, null, 0.0F};
      var10009[5] = var5;
      var10009[4] = 0.0F;
      var10009[3] = var2;
      var10009[2] = 0.0F;
      var10009[1] = 0.0F;
      var10009[0] = var1;
      this.j(var10009);
   }

   @Override
   public void Y(float var1) {
      long var2 = a ^ 127524600041126L;
      long var4 = var2 ^ 155147328319L;
      float var6 = (float)Math.cos(var1);
      float var7 = (float)Math.sin(var1);
      float var10003 = -var7;
      Object[] var10009 = new Object[]{null, null, null, null, null, null, 0.0F};
      var10009[5] = var4;
      var10009[4] = 0.0F;
      var10009[3] = var6;
      var10009[2] = var10003;
      var10009[1] = var7;
      var10009[0] = var6;
      this.j(var10009);
   }

   @Override
   public void v(float var1, float var2, float var3, float var4) {
      long var5 = a ^ 53055216846177L;
      long var7 = var5 ^ 37252756980377L;
      long var9 = var5 ^ 126024661035567L;
      this.h(new Object[]{var7});
      WC var11 = this.y[this.X];
      var11.a(new Object[]{var9, var11.w.b(var1, var2, var3, var4, this.E)});
   }

   @Override
   public void u(float var1, float var2, float var3, float var4, G4 var5) {
      long var6 = a ^ 66798822761694L;
      long var8 = var6 ^ 49897388139302L;
      long var10 = var6 ^ 138668763761552L;
      long var12 = var6 ^ 115523528554872L;
      long var14 = var6 ^ 77219590555723L;
      long var16 = var6 ^ 60610394996698L;
      nR var19 = this.h(new Object[]{var8});
      AY[] var10000 = d<"ú">(2240540080578875455L, var6);
      Objects.requireNonNull(var5, null);
      AY[] var18 = var10000;
      WC var20 = this.y[this.X];

      label47: {
         label40: {
            label39: {
               try {
                  if (var18 != null) {
                     break label39;
                  }

                  if (var20.L) {
                     break label47;
                  }
               } catch (IllegalStateException var25) {
                  throw d<"ú">(var25, 2240286317642691727L, var6);
               }

               try {
                  var20.w.b(var1, var2, var3, var4, this.E);
                  if (var18 != null) {
                     break label40;
                  }

                  Ra var10002 = this.E;
                  var20.a(new Object[]{var10, var10002});
               } catch (IllegalStateException var24) {
                  throw d<"ú">(var24, 2240286317642691727L, var6);
               }
            }

            try {
               if (var20.j(new Object[]{this.E, var14, var5})) {
                  return;
               }

               var20.v++;
               this.x.w(var1, var2, var3, var4);
            } catch (IllegalStateException var23) {
               throw d<"ú">(var23, 2240286317642691727L, var6);
            }
         }

         var19.m(new Object[]{var20, this.x, var5, var12});
         return;
      }

      float var21 = Math.min(var1, var20.E);
      float var22 = Math.min(var2, var20.h);
      var20.w.b(var21, var22, Math.max(var1 + var3, var20.E + var20.x) - var21, Math.max(var2 + var4, var20.h + var20.W) - var22, this.E);
      Ra var26 = this.E;
      var20.a(new Object[]{var10, var26});
      var20.v++;
      this.x.w(var1, var2, var3, var4);
      var19.a(new Object[]{var20, this.x, var5, var16});
   }

   @Override
   public void J(float var1, float var2, float var3, float var4, Is var5) {
      long var6 = a ^ 47201365397243L;
      long var8 = var6 ^ 1729415532371L;
      this.x.w(var1, var2, var3, var4);
      this.a(new Object[]{G4.H, var5, var8});
   }

   @Override
   public void R(float var1, float var2, float var3, float var4, G4 var5, Is var6) {
      long var7 = a ^ 6289801940040L;
      long var9 = var7 ^ 51433051639264L;
      this.x.w(var1, var2, var3, var4);
      this.a(new Object[]{Objects.requireNonNull(var5, null), var6, var9});
   }

   @Override
   public void S(float param1, float param2, float param3, float param4, G4 param5, float param6, Is param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/oj.a J
      // 003: ldc2_w 75083667713099
      // 006: lxor
      // 007: lstore 8
      // 009: lload 8
      // 00b: dup2
      // 00c: ldc2_w 94457929526195
      // 00f: lxor
      // 010: lstore 10
      // 012: dup2
      // 013: ldc2_w 96006008592289
      // 016: lxor
      // 017: dup2
      // 018: bipush 48
      // 01a: lushr
      // 01b: l2i
      // 01c: istore 12
      // 01e: dup2
      // 01f: bipush 16
      // 021: lshl
      // 022: bipush 32
      // 024: lushr
      // 025: l2i
      // 026: istore 13
      // 028: dup2
      // 029: bipush 48
      // 02b: lshl
      // 02c: bipush 48
      // 02e: lushr
      // 02f: l2i
      // 030: istore 14
      // 032: pop2
      // 033: dup2
      // 034: ldc2_w 95007999690105
      // 037: lxor
      // 038: lstore 15
      // 03a: dup2
      // 03b: ldc2_w 5621001909154
      // 03e: lxor
      // 03f: lstore 17
      // 041: pop2
      // 042: aload 0
      // 043: lload 10
      // 045: bipush 1
      // 046: anewarray 4
      // 049: dup_x2
      // 04a: dup_x2
      // 04b: pop
      // 04c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04f: bipush 0
      // 050: swap
      // 051: aastore
      // 052: invokevirtual a/oj.h ([Ljava/lang/Object;)La/nR;
      // 055: astore 20
      // 057: ldc2_w -7529306248036984662
      // 05a: lload 8
      // 05c: invokedynamic ú (JJ)[La/AY; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: aload 5
      // 063: aconst_null
      // 064: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 067: pop
      // 068: astore 19
      // 06a: aload 0
      // 06b: iload 12
      // 06d: i2s
      // 06e: aload 7
      // 070: iload 13
      // 072: iload 14
      // 074: bipush 4
      // 075: anewarray 4
      // 078: dup_x1
      // 079: swap
      // 07a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 07d: bipush 3
      // 07e: swap
      // 07f: aastore
      // 080: dup_x1
      // 081: swap
      // 082: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 085: bipush 2
      // 086: swap
      // 087: aastore
      // 088: dup_x1
      // 089: swap
      // 08a: bipush 1
      // 08b: swap
      // 08c: aastore
      // 08d: dup_x1
      // 08e: swap
      // 08f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 092: bipush 0
      // 093: swap
      // 094: aastore
      // 095: invokevirtual a/oj.T ([Ljava/lang/Object;)La/V;
      // 098: astore 21
      // 09a: aload 0
      // 09b: getfield a/oj.y [La/WC;
      // 09e: aload 0
      // 09f: getfield a/oj.X I
      // 0a2: aaload
      // 0a3: astore 22
      // 0a5: aload 0
      // 0a6: getfield a/oj.x La/Ra;
      // 0a9: fload 1
      // 0aa: fload 2
      // 0ab: fload 3
      // 0ac: fload 4
      // 0ae: invokevirtual a/Ra.w (FFFF)V
      // 0b1: fload 6
      // 0b3: aload 19
      // 0b5: ifnonnull 15d
      // 0b8: fconst_0
      // 0b9: fcmpl
      // 0ba: ifle 14d
      // 0bd: goto 0cb
      // 0c0: ldc2_w -7529350072399610854
      // 0c3: lload 8
      // 0c5: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: aload 22
      // 0cd: getfield a/WC.L Z
      // 0d0: aload 19
      // 0d2: ifnonnull 15f
      // 0d5: goto 0e3
      // 0d8: ldc2_w -7529350072399610854
      // 0db: lload 8
      // 0dd: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: ifeq 14d
      // 0e6: goto 0f4
      // 0e9: ldc2_w -7529350072399610854
      // 0ec: lload 8
      // 0ee: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: aload 20
      // 0f6: aload 22
      // 0f8: aload 0
      // 0f9: getfield a/oj.x La/Ra;
      // 0fc: aload 5
      // 0fe: fload 6
      // 100: aload 21
      // 102: aload 20
      // 104: invokeinterface a/V.T (La/nR;)La/CNw; 2
      // 109: lload 15
      // 10b: dup2_x1
      // 10c: pop2
      // 10d: bipush 6
      // 10f: anewarray 4
      // 112: dup_x1
      // 113: swap
      // 114: bipush 5
      // 115: swap
      // 116: aastore
      // 117: dup_x2
      // 118: dup_x2
      // 119: pop
      // 11a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11d: bipush 4
      // 11e: swap
      // 11f: aastore
      // 120: dup_x1
      // 121: swap
      // 122: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 125: bipush 3
      // 126: swap
      // 127: aastore
      // 128: dup_x1
      // 129: swap
      // 12a: bipush 2
      // 12b: swap
      // 12c: aastore
      // 12d: dup_x1
      // 12e: swap
      // 12f: bipush 1
      // 130: swap
      // 131: aastore
      // 132: dup_x1
      // 133: swap
      // 134: bipush 0
      // 135: swap
      // 136: aastore
      // 137: invokevirtual a/nR.W ([Ljava/lang/Object;)V
      // 13a: aload 19
      // 13c: ifnull 1b6
      // 13f: goto 14d
      // 142: ldc2_w -7529350072399610854
      // 145: lload 8
      // 147: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: athrow
      // 14d: fload 6
      // 14f: goto 15d
      // 152: ldc2_w -7529350072399610854
      // 155: lload 8
      // 157: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: athrow
      // 15d: fconst_0
      // 15e: fcmpl
      // 15f: ifle 1b6
      // 162: aload 20
      // 164: aload 22
      // 166: aload 0
      // 167: getfield a/oj.x La/Ra;
      // 16a: lload 17
      // 16c: dup2_x1
      // 16d: pop2
      // 16e: aload 5
      // 170: fload 6
      // 172: aload 21
      // 174: aload 20
      // 176: invokeinterface a/V.T (La/nR;)La/CNw; 2
      // 17b: bipush 6
      // 17d: anewarray 4
      // 180: dup_x1
      // 181: swap
      // 182: bipush 5
      // 183: swap
      // 184: aastore
      // 185: dup_x1
      // 186: swap
      // 187: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 18a: bipush 4
      // 18b: swap
      // 18c: aastore
      // 18d: dup_x1
      // 18e: swap
      // 18f: bipush 3
      // 190: swap
      // 191: aastore
      // 192: dup_x1
      // 193: swap
      // 194: bipush 2
      // 195: swap
      // 196: aastore
      // 197: dup_x2
      // 198: dup_x2
      // 199: pop
      // 19a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19d: bipush 1
      // 19e: swap
      // 19f: aastore
      // 1a0: dup_x1
      // 1a1: swap
      // 1a2: bipush 0
      // 1a3: swap
      // 1a4: aastore
      // 1a5: invokevirtual a/nR.l ([Ljava/lang/Object;)V
      // 1a8: goto 1b6
      // 1ab: ldc2_w -7529350072399610854
      // 1ae: lload 8
      // 1b0: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: athrow
      // 1b6: return
      // try (101 -> 114): 115 java/lang/IllegalStateException
      // try (111 -> 123): 124 java/lang/IllegalStateException
      // try (119 -> 129): 130 java/lang/IllegalStateException
      // try (128 -> 184): 185 java/lang/IllegalStateException
      // try (134 -> 190): 191 java/lang/IllegalStateException
      // try (197 -> 246): 247 java/lang/IllegalStateException
   }

   @Override
   public void P(float[] param1, float param2, Is param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/oj.a J
      // 03: ldc2_w 114326558458187
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 15731629649071
      // 0f: lxor
      // 10: lstore 6
      // 12: dup2
      // 13: ldc2_w 130136668473011
      // 16: lxor
      // 17: lstore 8
      // 19: dup2
      // 1a: ldc2_w 128515533552289
      // 1d: lxor
      // 1e: dup2
      // 1f: bipush 48
      // 21: lushr
      // 22: l2i
      // 23: istore 10
      // 25: dup2
      // 26: bipush 16
      // 28: lshl
      // 29: bipush 32
      // 2b: lushr
      // 2c: l2i
      // 2d: istore 11
      // 2f: dup2
      // 30: bipush 48
      // 32: lshl
      // 33: bipush 48
      // 35: lushr
      // 36: l2i
      // 37: istore 12
      // 39: pop2
      // 3a: pop2
      // 3b: ldc2_w -395573018491865686
      // 3e: lload 4
      // 40: invokedynamic ú (JJ)[La/AY; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: aload 0
      // 46: lload 8
      // 48: bipush 1
      // 49: anewarray 4
      // 4c: dup_x2
      // 4d: dup_x2
      // 4e: pop
      // 4f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 52: bipush 0
      // 53: swap
      // 54: aastore
      // 55: invokevirtual a/oj.h ([Ljava/lang/Object;)La/nR;
      // 58: astore 14
      // 5a: astore 13
      // 5c: aload 0
      // 5d: iload 10
      // 5f: i2s
      // 60: aload 3
      // 61: iload 11
      // 63: iload 12
      // 65: bipush 4
      // 66: anewarray 4
      // 69: dup_x1
      // 6a: swap
      // 6b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6e: bipush 3
      // 6f: swap
      // 70: aastore
      // 71: dup_x1
      // 72: swap
      // 73: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 76: bipush 2
      // 77: swap
      // 78: aastore
      // 79: dup_x1
      // 7a: swap
      // 7b: bipush 1
      // 7c: swap
      // 7d: aastore
      // 7e: dup_x1
      // 7f: swap
      // 80: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 83: bipush 0
      // 84: swap
      // 85: aastore
      // 86: invokevirtual a/oj.T ([Ljava/lang/Object;)La/V;
      // 89: astore 15
      // 8b: aload 13
      // 8d: ifnonnull f6
      // 90: aload 1
      // 91: fload 2
      // 92: invokestatic a/KN.p ([FF)V
      // 95: fload 2
      // 96: fconst_0
      // 97: fcmpg
      // 98: ifgt b5
      // 9b: goto a9
      // 9e: ldc2_w -395679380510125798
      // a1: lload 4
      // a3: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: athrow
      // a9: return
      // aa: ldc2_w -395679380510125798
      // ad: lload 4
      // af: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: athrow
      // b5: aload 14
      // b7: aload 0
      // b8: getfield a/oj.y [La/WC;
      // bb: aload 0
      // bc: getfield a/oj.X I
      // bf: aaload
      // c0: lload 6
      // c2: dup2_x1
      // c3: pop2
      // c4: aload 1
      // c5: fload 2
      // c6: aload 15
      // c8: aload 14
      // ca: invokeinterface a/V.T (La/nR;)La/CNw; 2
      // cf: bipush 5
      // d0: anewarray 4
      // d3: dup_x1
      // d4: swap
      // d5: bipush 4
      // d6: swap
      // d7: aastore
      // d8: dup_x1
      // d9: swap
      // da: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // dd: bipush 3
      // de: swap
      // df: aastore
      // e0: dup_x1
      // e1: swap
      // e2: bipush 2
      // e3: swap
      // e4: aastore
      // e5: dup_x1
      // e6: swap
      // e7: bipush 1
      // e8: swap
      // e9: aastore
      // ea: dup_x2
      // eb: dup_x2
      // ec: pop
      // ed: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // f0: bipush 0
      // f1: swap
      // f2: aastore
      // f3: invokevirtual a/nR.Y ([Ljava/lang/Object;)V
      // f6: return
      // try (87 -> 96): 97 java/lang/IllegalStateException
      // try (89 -> 102): 102 java/lang/IllegalStateException
   }

   @Override
   public void L(float param1, float param2, float param3, float param4, float param5, float param6, Is param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/oj.a J
      // 003: ldc2_w 110099264060606
      // 006: lxor
      // 007: lstore 8
      // 009: lload 8
      // 00b: dup2
      // 00c: ldc2_w 129205761506118
      // 00f: lxor
      // 010: lstore 10
      // 012: dup2
      // 013: ldc2_w 131093556119380
      // 016: lxor
      // 017: dup2
      // 018: bipush 48
      // 01a: lushr
      // 01b: l2i
      // 01c: istore 12
      // 01e: dup2
      // 01f: bipush 16
      // 021: lshl
      // 022: bipush 32
      // 024: lushr
      // 025: l2i
      // 026: istore 13
      // 028: dup2
      // 029: bipush 48
      // 02b: lshl
      // 02c: bipush 48
      // 02e: lushr
      // 02f: l2i
      // 030: istore 14
      // 032: pop2
      // 033: dup2
      // 034: ldc2_w 124658112288332
      // 037: lxor
      // 038: lstore 15
      // 03a: pop2
      // 03b: ldc2_w 538083088076490847
      // 03e: lload 8
      // 040: invokedynamic ú (JJ)[La/AY; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: aload 0
      // 046: lload 10
      // 048: bipush 1
      // 049: anewarray 4
      // 04c: dup_x2
      // 04d: dup_x2
      // 04e: pop
      // 04f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 052: bipush 0
      // 053: swap
      // 054: aastore
      // 055: invokevirtual a/oj.h ([Ljava/lang/Object;)La/nR;
      // 058: astore 18
      // 05a: aload 0
      // 05b: iload 12
      // 05d: i2s
      // 05e: aload 7
      // 060: iload 13
      // 062: iload 14
      // 064: bipush 4
      // 065: anewarray 4
      // 068: dup_x1
      // 069: swap
      // 06a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 06d: bipush 3
      // 06e: swap
      // 06f: aastore
      // 070: dup_x1
      // 071: swap
      // 072: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 075: bipush 2
      // 076: swap
      // 077: aastore
      // 078: dup_x1
      // 079: swap
      // 07a: bipush 1
      // 07b: swap
      // 07c: aastore
      // 07d: dup_x1
      // 07e: swap
      // 07f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 082: bipush 0
      // 083: swap
      // 084: aastore
      // 085: invokevirtual a/oj.T ([Ljava/lang/Object;)La/V;
      // 088: astore 19
      // 08a: astore 17
      // 08c: fload 3
      // 08d: aload 17
      // 08f: ifnonnull 0b5
      // 092: fconst_0
      // 093: fcmpl
      // 094: iflt 154
      // 097: goto 0a5
      // 09a: ldc2_w 537969512656317679
      // 09d: lload 8
      // 09f: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: athrow
      // 0a5: fload 4
      // 0a7: goto 0b5
      // 0aa: ldc2_w 537969512656317679
      // 0ad: lload 8
      // 0af: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: fconst_0
      // 0b6: aload 17
      // 0b8: ifnonnull 0f1
      // 0bb: fcmpl
      // 0bc: iflt 154
      // 0bf: goto 0cd
      // 0c2: ldc2_w 537969512656317679
      // 0c5: lload 8
      // 0c7: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: athrow
      // 0cd: fload 3
      // 0ce: aload 17
      // 0d0: ifnonnull 105
      // 0d3: goto 0e1
      // 0d6: ldc2_w 537969512656317679
      // 0d9: lload 8
      // 0db: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: athrow
      // 0e1: ldc Infinity
      // 0e3: goto 0f1
      // 0e6: ldc2_w 537969512656317679
      // 0e9: lload 8
      // 0eb: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: fcmpg
      // 0f2: ifge 154
      // 0f5: fload 4
      // 0f7: goto 105
      // 0fa: ldc2_w 537969512656317679
      // 0fd: lload 8
      // 0ff: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: aload 17
      // 107: ifnonnull 133
      // 10a: ldc Infinity
      // 10c: fcmpg
      // 10d: ifge 154
      // 110: goto 11e
      // 113: ldc2_w 537969512656317679
      // 116: lload 8
      // 118: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: athrow
      // 11e: fload 5
      // 120: aload 17
      // 122: ifnonnull 14e
      // 125: goto 133
      // 128: ldc2_w 537969512656317679
      // 12b: lload 8
      // 12d: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: athrow
      // 133: invokestatic java/lang/Float.isFinite (F)Z
      // 136: ifeq 154
      // 139: fload 6
      // 13b: aload 17
      // 13d: ifnonnull 174
      // 140: goto 14e
      // 143: ldc2_w 537969512656317679
      // 146: lload 8
      // 148: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: athrow
      // 14e: invokestatic java/lang/Float.isFinite (F)Z
      // 151: ifne 173
      // 154: new java/lang/IllegalArgumentException
      // 157: dup
      // 158: fload 3
      // 159: fload 4
      // 15b: fload 5
      // 15d: fload 6
      // 15f: pop
      // 160: pop
      // 161: pop
      // 162: pop
      // 163: aconst_null
      // 164: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 167: athrow
      // 168: ldc2_w 537969512656317679
      // 16b: lload 8
      // 16d: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: athrow
      // 173: fload 3
      // 174: fconst_0
      // 175: aload 17
      // 177: ifnonnull 1b0
      // 17a: fcmpg
      // 17b: ifle 1b4
      // 17e: goto 18c
      // 181: ldc2_w 537969512656317679
      // 184: lload 8
      // 186: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: athrow
      // 18c: fload 4
      // 18e: aload 17
      // 190: ifnonnull 1c6
      // 193: goto 1a1
      // 196: ldc2_w 537969512656317679
      // 199: lload 8
      // 19b: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: athrow
      // 1a1: fconst_0
      // 1a2: goto 1b0
      // 1a5: ldc2_w 537969512656317679
      // 1a8: lload 8
      // 1aa: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: athrow
      // 1b0: fcmpg
      // 1b1: ifgt 1c0
      // 1b4: return
      // 1b5: ldc2_w 537969512656317679
      // 1b8: lload 8
      // 1ba: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: athrow
      // 1c0: fload 3
      // 1c1: fload 4
      // 1c3: fsub
      // 1c4: fload 3
      // 1c5: fdiv
      // 1c6: f2d
      // 1c7: dconst_0
      // 1c8: dconst_1
      // 1c9: invokestatic java/lang/Math.clamp (DDD)D
      // 1cc: dstore 20
      // 1ce: aload 18
      // 1d0: aload 0
      // 1d1: getfield a/oj.y [La/WC;
      // 1d4: aload 0
      // 1d5: getfield a/oj.X I
      // 1d8: aaload
      // 1d9: fload 1
      // 1da: fload 3
      // 1db: fsub
      // 1dc: lload 15
      // 1de: dup2_x1
      // 1df: pop2
      // 1e0: fload 2
      // 1e1: fload 3
      // 1e2: fsub
      // 1e3: fload 3
      // 1e4: fload 5
      // 1e6: f2d
      // 1e7: invokestatic java/lang/Math.toRadians (D)D
      // 1ea: fload 6
      // 1ec: fload 5
      // 1ee: fsub
      // 1ef: f2d
      // 1f0: invokestatic java/lang/Math.toRadians (D)D
      // 1f3: dload 20
      // 1f5: aload 19
      // 1f7: aload 18
      // 1f9: invokeinterface a/V.T (La/nR;)La/CNw; 2
      // 1fe: bipush 9
      // 200: anewarray 4
      // 203: dup_x1
      // 204: swap
      // 205: bipush 8
      // 207: swap
      // 208: aastore
      // 209: dup_x2
      // 20a: dup_x2
      // 20b: pop
      // 20c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 20f: bipush 7
      // 211: swap
      // 212: aastore
      // 213: dup_x2
      // 214: dup_x2
      // 215: pop
      // 216: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 219: bipush 6
      // 21b: swap
      // 21c: aastore
      // 21d: dup_x2
      // 21e: dup_x2
      // 21f: pop
      // 220: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 223: bipush 5
      // 224: swap
      // 225: aastore
      // 226: dup_x1
      // 227: swap
      // 228: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 22b: bipush 4
      // 22c: swap
      // 22d: aastore
      // 22e: dup_x1
      // 22f: swap
      // 230: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 233: bipush 3
      // 234: swap
      // 235: aastore
      // 236: dup_x1
      // 237: swap
      // 238: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 23b: bipush 2
      // 23c: swap
      // 23d: aastore
      // 23e: dup_x2
      // 23f: dup_x2
      // 240: pop
      // 241: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 244: bipush 1
      // 245: swap
      // 246: aastore
      // 247: dup_x1
      // 248: swap
      // 249: bipush 0
      // 24a: swap
      // 24b: aastore
      // 24c: invokevirtual a/nR.y ([Ljava/lang/Object;)V
      // 24f: return
      // try (87 -> 93): 94 java/lang/IllegalStateException
      // try (90 -> 99): 100 java/lang/IllegalStateException
      // try (104 -> 109): 110 java/lang/IllegalStateException
      // try (107 -> 117): 118 java/lang/IllegalStateException
      // try (114 -> 123): 124 java/lang/IllegalStateException
      // try (128 -> 131): 132 java/lang/IllegalStateException
      // try (136 -> 141): 142 java/lang/IllegalStateException
      // try (138 -> 149): 150 java/lang/IllegalStateException
      // try (154 -> 159): 160 java/lang/IllegalStateException
      // try (164 -> 179): 179 java/lang/IllegalStateException
      // try (184 -> 189): 190 java/lang/IllegalStateException
      // try (187 -> 197): 198 java/lang/IllegalStateException
      // try (194 -> 203): 204 java/lang/IllegalStateException
      // try (208 -> 211): 211 java/lang/IllegalStateException
   }

   @Override
   public void U(float var1, float var2, float var3, int var4, float var5, Is var6) {
      long var7 = a ^ 34646450729351L;
      long var9 = var7 ^ 15546529691263L;
      long var10001 = var7 ^ 13856138922605L;
      int var11 = (int)((var7 ^ 13856138922605L) >>> 48);
      int var12 = (int)((var7 ^ 13856138922605L) << 16 >>> 32);
      int var13 = (int)(var10001 << 48 >>> 48);
      long var14 = var7 ^ 140698879679543L;
      nR var16 = this.h(new Object[]{var9});
      short var19 = (short)var11;
      Object[] var10006 = new Object[]{null, null, null, var13};
      var10006[2] = var12;
      var10006[1] = var6;
      var10006[0] = Integer.valueOf(var19);
      V var17 = this.T(var10006);

      try {
         KN.T(var3, var4, var5);
         if (var3 > 0.0F) {
            WC var20 = this.y[this.X];
            float var10002 = var1 - var3;
            float var10003 = var2 - var3;
            Object[] var10010 = new Object[]{null, null, null, null, null, null, var5, var17.T(var16)};
            var10010[5] = var4;
            var10010[4] = var3;
            var10010[3] = var14;
            var10010[2] = var10003;
            var10010[1] = var10002;
            var10010[0] = var20;
            var16.X(var10010);
         }
      } catch (IllegalStateException var18) {
         throw d<"ú">(var18, 5354282751652258262L, var7);
      }
   }

   @Override
   public void K(float param1, float param2, float param3, float param4, float param5, float param6, Is param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/oj.a J
      // 003: ldc2_w 123414277708361
      // 006: lxor
      // 007: lstore 8
      // 009: lload 8
      // 00b: dup2
      // 00c: ldc2_w 107339087388081
      // 00f: lxor
      // 010: lstore 10
      // 012: dup2
      // 013: ldc2_w 109015991361955
      // 016: lxor
      // 017: dup2
      // 018: bipush 48
      // 01a: lushr
      // 01b: l2i
      // 01c: istore 12
      // 01e: dup2
      // 01f: bipush 16
      // 021: lshl
      // 022: bipush 32
      // 024: lushr
      // 025: l2i
      // 026: istore 13
      // 028: dup2
      // 029: bipush 48
      // 02b: lshl
      // 02c: bipush 48
      // 02e: lushr
      // 02f: l2i
      // 030: istore 14
      // 032: pop2
      // 033: dup2
      // 034: ldc2_w 42480070471010
      // 037: lxor
      // 038: lstore 15
      // 03a: pop2
      // 03b: ldc2_w -2197559069393736024
      // 03e: lload 8
      // 040: invokedynamic ú (JJ)[La/AY; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: aload 0
      // 046: lload 10
      // 048: bipush 1
      // 049: anewarray 4
      // 04c: dup_x2
      // 04d: dup_x2
      // 04e: pop
      // 04f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 052: bipush 0
      // 053: swap
      // 054: aastore
      // 055: invokevirtual a/oj.h ([Ljava/lang/Object;)La/nR;
      // 058: astore 18
      // 05a: astore 17
      // 05c: aload 0
      // 05d: iload 12
      // 05f: i2s
      // 060: aload 7
      // 062: iload 13
      // 064: iload 14
      // 066: bipush 4
      // 067: anewarray 4
      // 06a: dup_x1
      // 06b: swap
      // 06c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 06f: bipush 3
      // 070: swap
      // 071: aastore
      // 072: dup_x1
      // 073: swap
      // 074: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 077: bipush 2
      // 078: swap
      // 079: aastore
      // 07a: dup_x1
      // 07b: swap
      // 07c: bipush 1
      // 07d: swap
      // 07e: aastore
      // 07f: dup_x1
      // 080: swap
      // 081: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 084: bipush 0
      // 085: swap
      // 086: aastore
      // 087: invokevirtual a/oj.T ([Ljava/lang/Object;)La/V;
      // 08a: astore 19
      // 08c: fload 3
      // 08d: aload 17
      // 08f: ifnonnull 0b5
      // 092: fconst_0
      // 093: fcmpl
      // 094: ifle 126
      // 097: goto 0a5
      // 09a: ldc2_w -2197663747031021032
      // 09d: lload 8
      // 09f: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: athrow
      // 0a5: fload 4
      // 0a7: goto 0b5
      // 0aa: ldc2_w -2197663747031021032
      // 0ad: lload 8
      // 0af: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: fconst_0
      // 0b6: fcmpl
      // 0b7: ifle 126
      // 0ba: aload 0
      // 0bb: getfield a/oj.x La/Ra;
      // 0be: fload 1
      // 0bf: fload 2
      // 0c0: fload 3
      // 0c1: fload 4
      // 0c3: invokevirtual a/Ra.w (FFFF)V
      // 0c6: aload 18
      // 0c8: aload 0
      // 0c9: getfield a/oj.y [La/WC;
      // 0cc: aload 0
      // 0cd: getfield a/oj.X I
      // 0d0: aaload
      // 0d1: aload 0
      // 0d2: getfield a/oj.x La/Ra;
      // 0d5: fconst_0
      // 0d6: fload 5
      // 0d8: invokestatic java/lang/Math.max (FF)F
      // 0db: lload 15
      // 0dd: fload 6
      // 0df: aload 19
      // 0e1: aload 18
      // 0e3: invokeinterface a/V.T (La/nR;)La/CNw; 2
      // 0e8: bipush 6
      // 0ea: anewarray 4
      // 0ed: dup_x1
      // 0ee: swap
      // 0ef: bipush 5
      // 0f0: swap
      // 0f1: aastore
      // 0f2: dup_x1
      // 0f3: swap
      // 0f4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0f7: bipush 4
      // 0f8: swap
      // 0f9: aastore
      // 0fa: dup_x2
      // 0fb: dup_x2
      // 0fc: pop
      // 0fd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 100: bipush 3
      // 101: swap
      // 102: aastore
      // 103: dup_x1
      // 104: swap
      // 105: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 108: bipush 2
      // 109: swap
      // 10a: aastore
      // 10b: dup_x1
      // 10c: swap
      // 10d: bipush 1
      // 10e: swap
      // 10f: aastore
      // 110: dup_x1
      // 111: swap
      // 112: bipush 0
      // 113: swap
      // 114: aastore
      // 115: invokevirtual a/nR.J ([Ljava/lang/Object;)V
      // 118: goto 126
      // 11b: ldc2_w -2197663747031021032
      // 11e: lload 8
      // 120: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: athrow
      // 126: return
      // try (87 -> 93): 94 java/lang/IllegalStateException
      // try (90 -> 99): 100 java/lang/IllegalStateException
      // try (104 -> 167): 168 java/lang/IllegalStateException
   }

   @Override
   public void T(gP var1, float var2, float var3, Is var4) {
      Objects.requireNonNull(var1, null);
      this.Y(var1, 0, var1.z(), var2, var3, var4);
   }

   @Override
   public void Y(gP var1, int var2, int var3, float var4, float var5, Is var6) {
      long var7 = a ^ 119240000913127L;
      long var9 = var7 ^ 104547320761223L;
      Object[] var10011 = new Object[]{null, null, null, null, null, null, null, null, Float.NaN};
      var10011[7] = Float.NaN;
      var10011[6] = var6;
      var10011[5] = var5;
      var10011[4] = var4;
      var10011[3] = var3;
      var10011[2] = var2;
      var10011[1] = var9;
      var10011[0] = var1;
      this.c(var10011);
   }

   @Override
   public void d(gP param1, float param2, float param3, Is param4, float param5, float param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/oj.a J
      // 03: ldc2_w 53688663318423
      // 06: lxor
      // 07: lstore 7
      // 09: lload 7
      // 0b: dup2
      // 0c: ldc2_w 4068235520759
      // 0f: lxor
      // 10: lstore 9
      // 12: pop2
      // 13: ldc2_w -6602572540592034954
      // 16: lload 7
      // 18: invokedynamic ú (JJ)[La/AY; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: astore 11
      // 1f: aload 11
      // 21: aload 1
      // 22: aconst_null
      // 23: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 26: pop
      // 27: ifnonnull b9
      // 2a: fload 6
      // 2c: fload 5
      // 2e: fcmpl
      // 2f: ifgt 5a
      // 32: goto 40
      // 35: ldc2_w -6602817335849119802
      // 38: lload 7
      // 3a: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: new java/lang/IllegalArgumentException
      // 43: dup
      // 44: fload 5
      // 46: fload 6
      // 48: pop
      // 49: pop
      // 4a: aconst_null
      // 4b: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 4e: athrow
      // 4f: ldc2_w -6602817335849119802
      // 52: lload 7
      // 54: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: aload 0
      // 5b: aload 1
      // 5c: lload 9
      // 5e: bipush 0
      // 5f: aload 1
      // 60: invokevirtual a/gP.z ()I
      // 63: fload 2
      // 64: fload 3
      // 65: aload 4
      // 67: fload 5
      // 69: fload 6
      // 6b: bipush 9
      // 6d: anewarray 4
      // 70: dup_x1
      // 71: swap
      // 72: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 75: bipush 8
      // 77: swap
      // 78: aastore
      // 79: dup_x1
      // 7a: swap
      // 7b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 7e: bipush 7
      // 80: swap
      // 81: aastore
      // 82: dup_x1
      // 83: swap
      // 84: bipush 6
      // 86: swap
      // 87: aastore
      // 88: dup_x1
      // 89: swap
      // 8a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 8d: bipush 5
      // 8e: swap
      // 8f: aastore
      // 90: dup_x1
      // 91: swap
      // 92: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 95: bipush 4
      // 96: swap
      // 97: aastore
      // 98: dup_x1
      // 99: swap
      // 9a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 9d: bipush 3
      // 9e: swap
      // 9f: aastore
      // a0: dup_x1
      // a1: swap
      // a2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a5: bipush 2
      // a6: swap
      // a7: aastore
      // a8: dup_x2
      // a9: dup_x2
      // aa: pop
      // ab: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ae: bipush 1
      // af: swap
      // b0: aastore
      // b1: dup_x1
      // b2: swap
      // b3: bipush 0
      // b4: swap
      // b5: aastore
      // b6: invokevirtual a/oj.c ([Ljava/lang/Object;)V
      // b9: return
      // try (14 -> 24): 25 java/lang/IllegalStateException
      // try (20 -> 38): 38 java/lang/IllegalStateException
   }

   private void c(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 8
      // 004: aaload
      // 005: checkcast java/lang/Float
      // 008: invokevirtual java/lang/Float.floatValue ()F
      // 00b: fstore 4
      // 00d: dup
      // 00e: bipush 6
      // 010: aaload
      // 011: checkcast a/Is
      // 014: astore 8
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast java/lang/Long
      // 01c: invokevirtual java/lang/Long.longValue ()J
      // 01f: lstore 10
      // 021: dup
      // 022: bipush 5
      // 023: aaload
      // 024: checkcast java/lang/Float
      // 027: invokevirtual java/lang/Float.floatValue ()F
      // 02a: fstore 9
      // 02c: dup
      // 02d: bipush 0
      // 02e: aaload
      // 02f: checkcast a/gP
      // 032: astore 7
      // 034: dup
      // 035: bipush 4
      // 036: aaload
      // 037: checkcast java/lang/Float
      // 03a: invokevirtual java/lang/Float.floatValue ()F
      // 03d: fstore 6
      // 03f: dup
      // 040: bipush 7
      // 042: aaload
      // 043: checkcast java/lang/Float
      // 046: invokevirtual java/lang/Float.floatValue ()F
      // 049: fstore 5
      // 04b: dup
      // 04c: bipush 3
      // 04d: aaload
      // 04e: checkcast java/lang/Integer
      // 051: invokevirtual java/lang/Integer.intValue ()I
      // 054: istore 2
      // 055: dup
      // 056: bipush 2
      // 057: aaload
      // 058: checkcast java/lang/Integer
      // 05b: invokevirtual java/lang/Integer.intValue ()I
      // 05e: istore 3
      // 05f: pop
      // 060: getstatic a/oj.a J
      // 063: lload 10
      // 065: lxor
      // 066: lstore 10
      // 068: lload 10
      // 06a: dup2
      // 06b: ldc2_w 103917846808912
      // 06e: lxor
      // 06f: lstore 12
      // 071: dup2
      // 072: ldc2_w 101407751697730
      // 075: lxor
      // 076: dup2
      // 077: bipush 48
      // 079: lushr
      // 07a: l2i
      // 07b: istore 14
      // 07d: dup2
      // 07e: bipush 16
      // 080: lshl
      // 081: bipush 32
      // 083: lushr
      // 084: l2i
      // 085: istore 15
      // 087: dup2
      // 088: bipush 48
      // 08a: lshl
      // 08b: bipush 48
      // 08d: lushr
      // 08e: l2i
      // 08f: istore 16
      // 091: pop2
      // 092: dup2
      // 093: ldc2_w 34001768059283
      // 096: lxor
      // 097: lstore 17
      // 099: pop2
      // 09a: ldc2_w 3846510278412728905
      // 09d: lload 10
      // 09f: invokedynamic ú (JJ)[La/AY; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: aload 0
      // 0a5: lload 12
      // 0a7: bipush 1
      // 0a8: anewarray 4
      // 0ab: dup_x2
      // 0ac: dup_x2
      // 0ad: pop
      // 0ae: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b1: bipush 0
      // 0b2: swap
      // 0b3: aastore
      // 0b4: invokevirtual a/oj.h ([Ljava/lang/Object;)La/nR;
      // 0b7: astore 20
      // 0b9: astore 19
      // 0bb: aload 7
      // 0bd: aconst_null
      // 0be: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 0c1: pop
      // 0c2: iload 3
      // 0c3: dup
      // 0c4: istore 23
      // 0c6: aload 19
      // 0c8: ifnonnull 11a
      // 0cb: iflt 0fb
      // 0ce: goto 0dc
      // 0d1: ldc2_w 3846473666875531001
      // 0d4: lload 10
      // 0d6: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: iload 23
      // 0de: sipush 28448
      // 0e1: ldc2_w 7331192621464171133
      // 0e4: lconst_0
      // 0e5: lload 10
      // 0e7: lcmp
      // 0e8: ifgt 106
      // 0eb: lload 10
      // 0ed: lxor
      // 0ee: invokedynamic h (IJ)I bsm=a/oj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: ixor
      // 0f4: istore 24
      // 0f6: aload 19
      // 0f8: ifnull 37e
      // 0fb: iload 23
      // 0fd: sipush 26838
      // 100: ldc2_w 2004275218462717318
      // 103: lload 10
      // 105: lxor
      // 106: invokedynamic h (IJ)I bsm=a/oj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: ixor
      // 10c: goto 11a
      // 10f: ldc2_w 3846473666875531001
      // 112: lload 10
      // 114: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: athrow
      // 11a: istore 24
      // 11c: aload 19
      // 11e: ifnull 37e
      // 121: iload 2
      // 122: aload 7
      // 124: invokevirtual a/gP.z ()I
      // 127: aload 19
      // 129: ifnonnull 18c
      // 12c: lconst_1
      // 12d: lload 10
      // 12f: lcmp
      // 130: ifgt 391
      // 133: goto 141
      // 136: ldc2_w 3846473666875531001
      // 139: lload 10
      // 13b: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: athrow
      // 141: swap
      // 142: lload 10
      // 144: lconst_0
      // 145: lcmp
      // 146: iflt 17e
      // 149: dup_x1
      // 14a: istore 23
      // 14c: if_icmpgt 16e
      // 14f: iload 23
      // 151: sipush 28816
      // 154: ldc2_w 1203360980086304198
      // 157: lload 10
      // 159: lconst_1
      // 15a: lload 10
      // 15c: lcmp
      // 15d: ifgt 38b
      // 160: lxor
      // 161: invokedynamic h (IJ)I bsm=a/oj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: ixor
      // 167: istore 24
      // 169: aload 19
      // 16b: ifnull 37e
      // 16e: iload 23
      // 170: sipush 32571
      // 173: ldc2_w 4459214446364435045
      // 176: lload 10
      // 178: lxor
      // 179: invokedynamic h (IJ)I bsm=a/oj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: goto 18c
      // 181: ldc2_w 3846473666875531001
      // 184: lload 10
      // 186: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: athrow
      // 18c: ixor
      // 18d: lconst_0
      // 18e: lload 10
      // 190: lcmp
      // 191: ifge 392
      // 194: istore 24
      // 196: aload 19
      // 198: ifnull 37e
      // 19b: iload 3
      // 19c: iload 2
      // 19d: swap
      // 19e: aload 19
      // 1a0: ifnonnull 202
      // 1a3: lload 10
      // 1a5: lconst_0
      // 1a6: lcmp
      // 1a7: iflt 391
      // 1aa: goto 1b8
      // 1ad: ldc2_w 3846473666875531001
      // 1b0: lload 10
      // 1b2: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: athrow
      // 1b8: dup_x1
      // 1b9: istore 23
      // 1bb: lload 10
      // 1bd: lconst_0
      // 1be: lcmp
      // 1bf: ifle 1f4
      // 1c2: if_icmple 1e4
      // 1c5: iload 23
      // 1c7: sipush 19547
      // 1ca: ldc2_w 2589049649789538569
      // 1cd: lload 10
      // 1cf: lxor
      // 1d0: lload 10
      // 1d2: lconst_1
      // 1d3: lcmp
      // 1d4: iflt 38c
      // 1d7: invokedynamic h (IJ)I bsm=a/oj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dc: ixor
      // 1dd: istore 24
      // 1df: aload 19
      // 1e1: ifnull 37e
      // 1e4: iload 23
      // 1e6: sipush 31729
      // 1e9: ldc2_w 3798197209947383464
      // 1ec: lload 10
      // 1ee: lxor
      // 1ef: invokedynamic h (IJ)I bsm=a/oj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: goto 202
      // 1f7: ldc2_w 3846473666875531001
      // 1fa: lload 10
      // 1fc: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: athrow
      // 202: ixor
      // 203: lconst_0
      // 204: lload 10
      // 206: lcmp
      // 207: ifge 392
      // 20a: istore 24
      // 20c: aload 19
      // 20e: ifnull 37e
      // 211: new java/lang/IllegalArgumentException
      // 214: dup
      // 215: iload 3
      // 216: iload 2
      // 217: aload 7
      // 219: invokevirtual a/gP.z ()I
      // 21c: pop
      // 21d: pop
      // 21e: pop
      // 21f: aconst_null
      // 220: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 223: athrow
      // 224: aload 0
      // 225: iload 14
      // 227: i2s
      // 228: aload 8
      // 22a: iload 15
      // 22c: iload 16
      // 22e: bipush 4
      // 22f: anewarray 4
      // 232: dup_x1
      // 233: swap
      // 234: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 237: bipush 3
      // 238: swap
      // 239: aastore
      // 23a: dup_x1
      // 23b: swap
      // 23c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 23f: bipush 2
      // 240: swap
      // 241: aastore
      // 242: dup_x1
      // 243: swap
      // 244: bipush 1
      // 245: swap
      // 246: aastore
      // 247: dup_x1
      // 248: swap
      // 249: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 24c: bipush 0
      // 24d: swap
      // 24e: aastore
      // 24f: invokevirtual a/oj.T ([Ljava/lang/Object;)La/V;
      // 252: aload 20
      // 254: invokeinterface a/V.T (La/nR;)La/CNw; 2
      // 259: astore 21
      // 25b: aload 21
      // 25d: lload 10
      // 25f: lconst_1
      // 260: lcmp
      // 261: ifle 290
      // 264: aload 19
      // 266: ifnonnull 290
      // 269: invokevirtual a/CNw.Q ()La/Pu;
      // 26c: getstatic a/Pu.o La/Pu;
      // 26f: if_acmpne 299
      // 272: goto 280
      // 275: ldc2_w 3846473666875531001
      // 278: lload 10
      // 27a: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27f: athrow
      // 280: aload 21
      // 282: goto 290
      // 285: ldc2_w 3846473666875531001
      // 288: lload 10
      // 28a: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28f: athrow
      // 290: invokevirtual a/CNw.x ()La/ac;
      // 293: getstatic a/ac.V La/ac;
      // 296: if_acmpne 2b3
      // 299: new java/lang/IllegalArgumentException
      // 29c: dup
      // 29d: aload 8
      // 29f: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 2a2: pop
      // 2a3: aconst_null
      // 2a4: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 2a7: athrow
      // 2a8: ldc2_w 3846473666875531001
      // 2ab: lload 10
      // 2ad: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b2: athrow
      // 2b3: bipush 0
      // 2b4: istore 22
      // 2b6: iload 22
      // 2b8: aload 7
      // 2ba: invokevirtual a/gP.z ()I
      // 2bd: if_icmpge 307
      // 2c0: aload 19
      // 2c2: ifnonnull 37d
      // 2c5: aload 7
      // 2c7: iload 22
      // 2c9: invokevirtual a/gP.B (I)La/L4;
      // 2cc: instanceof a/CNo
      // 2cf: ifne 2ff
      // 2d2: goto 2e0
      // 2d5: ldc2_w 3846473666875531001
      // 2d8: lload 10
      // 2da: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2df: athrow
      // 2e0: new java/lang/IllegalArgumentException
      // 2e3: dup
      // 2e4: aload 7
      // 2e6: iload 22
      // 2e8: invokevirtual a/gP.B (I)La/L4;
      // 2eb: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 2ee: pop
      // 2ef: aconst_null
      // 2f0: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 2f3: athrow
      // 2f4: ldc2_w 3846473666875531001
      // 2f7: lload 10
      // 2f9: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fe: athrow
      // 2ff: iinc 22 1
      // 302: aload 19
      // 304: ifnull 2b6
      // 307: lconst_1
      // 308: lload 10
      // 30a: lcmp
      // 30b: ifge 2c0
      // 30e: aload 20
      // 310: aload 0
      // 311: getfield a/oj.y [La/WC;
      // 314: aload 0
      // 315: getfield a/oj.X I
      // 318: aaload
      // 319: aload 7
      // 31b: iload 3
      // 31c: lload 17
      // 31e: iload 2
      // 31f: fload 6
      // 321: fload 9
      // 323: aload 21
      // 325: fload 5
      // 327: fload 4
      // 329: bipush 10
      // 32b: anewarray 4
      // 32e: dup_x1
      // 32f: swap
      // 330: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 333: bipush 9
      // 335: swap
      // 336: aastore
      // 337: dup_x1
      // 338: swap
      // 339: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 33c: bipush 8
      // 33e: swap
      // 33f: aastore
      // 340: dup_x1
      // 341: swap
      // 342: bipush 7
      // 344: swap
      // 345: aastore
      // 346: dup_x1
      // 347: swap
      // 348: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 34b: bipush 6
      // 34d: swap
      // 34e: aastore
      // 34f: dup_x1
      // 350: swap
      // 351: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 354: bipush 5
      // 355: swap
      // 356: aastore
      // 357: dup_x1
      // 358: swap
      // 359: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 35c: bipush 4
      // 35d: swap
      // 35e: aastore
      // 35f: dup_x2
      // 360: dup_x2
      // 361: pop
      // 362: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 365: bipush 3
      // 366: swap
      // 367: aastore
      // 368: dup_x1
      // 369: swap
      // 36a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 36d: bipush 2
      // 36e: swap
      // 36f: aastore
      // 370: dup_x1
      // 371: swap
      // 372: bipush 1
      // 373: swap
      // 374: aastore
      // 375: dup_x1
      // 376: swap
      // 377: bipush 0
      // 378: swap
      // 379: aastore
      // 37a: invokevirtual a/nR.V ([Ljava/lang/Object;)V
      // 37d: return
      // 37e: iload 24
      // 380: iload 23
      // 382: ixor
      // 383: sipush 26838
      // 386: ldc2_w 2004275218462717318
      // 389: lload 10
      // 38b: lxor
      // 38c: invokedynamic h (IJ)I bsm=a/oj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 391: ixor
      // 392: tableswitch 38 0 5 -385 -503 -385 -385 -366 -625
      // 3b8: aconst_null
      // 3b9: athrow
      // try (115 -> 118): 119 java/lang/IllegalStateException
      // try (135 -> 144): 145 java/lang/IllegalStateException
      // try (150 -> 157): 162 java/lang/IllegalStateException
      // try (186 -> 194): 195 java/lang/IllegalStateException
      // try (205 -> 212): 217 java/lang/IllegalStateException
      // try (240 -> 248): 249 java/lang/IllegalStateException
      // try (308 -> 318): 319 java/lang/IllegalStateException
      // try (315 -> 324): 325 java/lang/IllegalStateException
      // try (329 -> 340): 340 java/lang/IllegalStateException
      // try (350 -> 357): 358 java/lang/IllegalStateException
      // try (352 -> 372): 372 java/lang/IllegalStateException
   }

   @Override
   public void z(Bs param1, float param2, float param3, float param4, float param5, G4 param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/oj.a J
      // 003: ldc2_w 12777580731413
      // 006: lxor
      // 007: lstore 7
      // 009: lload 7
      // 00b: dup2
      // 00c: ldc2_w 139838725642464
      // 00f: lxor
      // 010: lstore 9
      // 012: dup2
      // 013: ldc2_w 28855589624813
      // 016: lxor
      // 017: lstore 11
      // 019: dup2
      // 01a: ldc2_w 109089970116290
      // 01d: lxor
      // 01e: lstore 13
      // 020: pop2
      // 021: ldc2_w 2872390610933704948
      // 024: lload 7
      // 026: invokedynamic ú (JJ)[La/AY; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: aload 0
      // 02c: lload 11
      // 02e: bipush 1
      // 02f: anewarray 4
      // 032: dup_x2
      // 033: dup_x2
      // 034: pop
      // 035: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 038: bipush 0
      // 039: swap
      // 03a: aastore
      // 03b: invokevirtual a/oj.h ([Ljava/lang/Object;)La/nR;
      // 03e: astore 16
      // 040: aload 6
      // 042: aconst_null
      // 043: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 046: pop
      // 047: astore 15
      // 049: aload 0
      // 04a: getfield a/oj.x La/Ra;
      // 04d: fload 2
      // 04e: fload 3
      // 04f: fload 4
      // 051: fload 5
      // 053: invokevirtual a/Ra.w (FFFF)V
      // 056: aload 1
      // 057: aload 15
      // 059: ifnonnull 0d6
      // 05c: instanceof a/Tf
      // 05f: ifeq 0c7
      // 062: goto 070
      // 065: ldc2_w 2872223261166505028
      // 068: lload 7
      // 06a: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: athrow
      // 070: aload 1
      // 071: checkcast a/Tf
      // 074: astore 18
      // 076: aload 15
      // 078: aload 16
      // 07a: aload 0
      // 07b: getfield a/oj.y [La/WC;
      // 07e: aload 0
      // 07f: getfield a/oj.X I
      // 082: aaload
      // 083: aload 0
      // 084: getfield a/oj.x La/Ra;
      // 087: lload 9
      // 089: dup2_x1
      // 08a: pop2
      // 08b: aload 6
      // 08d: aload 18
      // 08f: aload 0
      // 090: getfield a/oj.r La/_F;
      // 093: aconst_null
      // 094: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 097: checkcast a/_F
      // 09a: bipush 6
      // 09c: anewarray 4
      // 09f: dup_x1
      // 0a0: swap
      // 0a1: bipush 5
      // 0a2: swap
      // 0a3: aastore
      // 0a4: dup_x1
      // 0a5: swap
      // 0a6: bipush 4
      // 0a7: swap
      // 0a8: aastore
      // 0a9: dup_x1
      // 0aa: swap
      // 0ab: bipush 3
      // 0ac: swap
      // 0ad: aastore
      // 0ae: dup_x1
      // 0af: swap
      // 0b0: bipush 2
      // 0b1: swap
      // 0b2: aastore
      // 0b3: dup_x2
      // 0b4: dup_x2
      // 0b5: pop
      // 0b6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b9: bipush 1
      // 0ba: swap
      // 0bb: aastore
      // 0bc: dup_x1
      // 0bd: swap
      // 0be: bipush 0
      // 0bf: swap
      // 0c0: aastore
      // 0c1: invokevirtual a/nR.N ([Ljava/lang/Object;)V
      // 0c4: ifnull 15c
      // 0c7: aload 1
      // 0c8: goto 0d6
      // 0cb: ldc2_w 2872223261166505028
      // 0ce: lload 7
      // 0d0: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: athrow
      // 0d6: aload 15
      // 0d8: ifnonnull 0fe
      // 0db: instanceof a/WF
      // 0de: ifeq 143
      // 0e1: goto 0ef
      // 0e4: ldc2_w 2872223261166505028
      // 0e7: lload 7
      // 0e9: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: athrow
      // 0ef: aload 1
      // 0f0: goto 0fe
      // 0f3: ldc2_w 2872223261166505028
      // 0f6: lload 7
      // 0f8: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: athrow
      // 0fe: checkcast a/WF
      // 101: astore 17
      // 103: aload 15
      // 105: aload 16
      // 107: aload 0
      // 108: getfield a/oj.y [La/WC;
      // 10b: aload 0
      // 10c: getfield a/oj.X I
      // 10f: aaload
      // 110: aload 0
      // 111: getfield a/oj.x La/Ra;
      // 114: lload 13
      // 116: dup2_x1
      // 117: pop2
      // 118: aload 6
      // 11a: aload 17
      // 11c: bipush 5
      // 11d: anewarray 4
      // 120: dup_x1
      // 121: swap
      // 122: bipush 4
      // 123: swap
      // 124: aastore
      // 125: dup_x1
      // 126: swap
      // 127: bipush 3
      // 128: swap
      // 129: aastore
      // 12a: dup_x1
      // 12b: swap
      // 12c: bipush 2
      // 12d: swap
      // 12e: aastore
      // 12f: dup_x2
      // 130: dup_x2
      // 131: pop
      // 132: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 135: bipush 1
      // 136: swap
      // 137: aastore
      // 138: dup_x1
      // 139: swap
      // 13a: bipush 0
      // 13b: swap
      // 13c: aastore
      // 13d: invokevirtual a/nR.L ([Ljava/lang/Object;)V
      // 140: ifnull 15c
      // 143: new java/lang/IllegalArgumentException
      // 146: dup
      // 147: aload 1
      // 148: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 14b: pop
      // 14c: aconst_null
      // 14d: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 150: athrow
      // 151: ldc2_w 2872223261166505028
      // 154: lload 7
      // 156: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: athrow
      // 15c: return
      // try (39 -> 51): 52 java/lang/IllegalStateException
      // try (59 -> 115): 116 java/lang/IllegalStateException
      // try (120 -> 124): 125 java/lang/IllegalStateException
      // try (122 -> 130): 131 java/lang/IllegalStateException
      // try (137 -> 190): 190 java/lang/IllegalStateException
   }

   @Override
   public void L(wD param1, float param2, float param3, float param4, float param5, G4 param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/oj.a J
      // 003: ldc2_w 128255976504776
      // 006: lxor
      // 007: lstore 7
      // 009: lload 7
      // 00b: dup2
      // 00c: ldc2_w 111070537136688
      // 00f: lxor
      // 010: lstore 9
      // 012: dup2
      // 013: ldc2_w 13211127481254
      // 016: lxor
      // 017: lstore 11
      // 019: dup2
      // 01a: ldc2_w 52260454960854
      // 01d: lxor
      // 01e: lstore 13
      // 020: pop2
      // 021: ldc2_w 5044514475158047017
      // 024: lload 7
      // 026: invokedynamic ú (JJ)[La/AY; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: aload 0
      // 02c: lload 9
      // 02e: bipush 1
      // 02f: anewarray 4
      // 032: dup_x2
      // 033: dup_x2
      // 034: pop
      // 035: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 038: bipush 0
      // 039: swap
      // 03a: aastore
      // 03b: invokevirtual a/oj.h ([Ljava/lang/Object;)La/nR;
      // 03e: astore 16
      // 040: astore 15
      // 042: aload 6
      // 044: aconst_null
      // 045: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 048: pop
      // 049: aload 1
      // 04a: aload 15
      // 04c: ifnonnull 072
      // 04f: instanceof a/Ss
      // 052: ifeq 07c
      // 055: goto 063
      // 058: ldc2_w 5044402034148896153
      // 05b: lload 7
      // 05d: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: aload 1
      // 064: goto 072
      // 067: ldc2_w 5044402034148896153
      // 06a: lload 7
      // 06c: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: checkcast a/Ss
      // 075: astore 17
      // 077: aload 15
      // 079: ifnull 095
      // 07c: new java/lang/IllegalArgumentException
      // 07f: dup
      // 080: aload 1
      // 081: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 084: pop
      // 085: aconst_null
      // 086: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 089: athrow
      // 08a: ldc2_w 5044402034148896153
      // 08d: lload 7
      // 08f: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: aload 17
      // 097: aload 0
      // 098: getfield a/oj.r La/_F;
      // 09b: aconst_null
      // 09c: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 09f: checkcast a/_F
      // 0a2: aload 0
      // 0a3: getfield a/oj.U La/ME;
      // 0a6: invokevirtual a/Ss.F (La/_F;La/ME;)Z
      // 0a9: ifeq 107
      // 0ac: aload 0
      // 0ad: getfield a/oj.x La/Ra;
      // 0b0: fload 2
      // 0b1: fload 3
      // 0b2: fload 4
      // 0b4: fload 5
      // 0b6: invokevirtual a/Ra.w (FFFF)V
      // 0b9: aload 15
      // 0bb: aload 16
      // 0bd: aload 0
      // 0be: getfield a/oj.y [La/WC;
      // 0c1: aload 0
      // 0c2: getfield a/oj.X I
      // 0c5: aaload
      // 0c6: aload 0
      // 0c7: getfield a/oj.x La/Ra;
      // 0ca: aload 6
      // 0cc: aload 0
      // 0cd: getfield a/oj.U La/ME;
      // 0d0: lload 11
      // 0d2: bipush 5
      // 0d3: anewarray 4
      // 0d6: dup_x2
      // 0d7: dup_x2
      // 0d8: pop
      // 0d9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0dc: bipush 4
      // 0dd: swap
      // 0de: aastore
      // 0df: dup_x1
      // 0e0: swap
      // 0e1: bipush 3
      // 0e2: swap
      // 0e3: aastore
      // 0e4: dup_x1
      // 0e5: swap
      // 0e6: bipush 2
      // 0e7: swap
      // 0e8: aastore
      // 0e9: dup_x1
      // 0ea: swap
      // 0eb: bipush 1
      // 0ec: swap
      // 0ed: aastore
      // 0ee: dup_x1
      // 0ef: swap
      // 0f0: bipush 0
      // 0f1: swap
      // 0f2: aastore
      // 0f3: invokevirtual a/nR.Q ([Ljava/lang/Object;)V
      // 0f6: ifnull 12f
      // 0f9: goto 107
      // 0fc: ldc2_w 5044402034148896153
      // 0ff: lload 7
      // 101: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: athrow
      // 107: aload 0
      // 108: aload 17
      // 10a: lload 13
      // 10c: bipush 2
      // 10d: anewarray 4
      // 110: dup_x2
      // 111: dup_x2
      // 112: pop
      // 113: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 116: bipush 1
      // 117: swap
      // 118: aastore
      // 119: dup_x1
      // 11a: swap
      // 11b: bipush 0
      // 11c: swap
      // 11d: aastore
      // 11e: invokevirtual a/oj.T ([Ljava/lang/Object;)V
      // 121: goto 12f
      // 124: ldc2_w 5044402034148896153
      // 127: lload 7
      // 129: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: athrow
      // 12f: return
      // try (35 -> 44): 45 java/lang/IllegalStateException
      // try (42 -> 50): 51 java/lang/IllegalStateException
      // try (57 -> 67): 67 java/lang/IllegalStateException
      // try (71 -> 132): 133 java/lang/IllegalStateException
      // try (81 -> 155): 156 java/lang/IllegalStateException
   }

   private void T(Object[] param1) {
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
      // 04: checkcast a/Ss
      // 07: astore 2
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: getstatic a/oj.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: ldc2_w -927771267370369993
      // 1c: lload 3
      // 1d: invokedynamic ú (JJ)[La/AY; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: bipush 0
      // 23: istore 6
      // 25: astore 5
      // 27: iload 6
      // 29: aload 0
      // 2a: getfield a/oj.H I
      // 2d: if_icmpge 60
      // 30: aload 5
      // 32: ifnonnull b6
      // 35: aload 0
      // 36: getfield a/oj.V [La/Ss;
      // 39: iload 6
      // 3b: aaload
      // 3c: aload 2
      // 3d: if_acmpne 58
      // 40: goto 4d
      // 43: ldc2_w -928019497846286201
      // 46: lload 3
      // 47: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: return
      // 4e: ldc2_w -928019497846286201
      // 51: lload 3
      // 52: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: iinc 6 1
      // 5b: aload 5
      // 5d: ifnull 27
      // 60: lload 3
      // 61: lconst_1
      // 62: lcmp
      // 63: iflt 30
      // 66: aload 0
      // 67: aload 5
      // 69: ifnonnull a6
      // 6c: getfield a/oj.H I
      // 6f: aload 0
      // 70: getfield a/oj.V [La/Ss;
      // 73: arraylength
      // 74: if_icmpne a5
      // 77: goto 84
      // 7a: ldc2_w -928019497846286201
      // 7d: lload 3
      // 7e: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: aload 0
      // 85: aload 0
      // 86: getfield a/oj.V [La/Ss;
      // 89: aload 0
      // 8a: getfield a/oj.H I
      // 8d: bipush 2
      // 8e: imul
      // 8f: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
      // 92: checkcast [La/Ss;
      // 95: putfield a/oj.V [La/Ss;
      // 98: goto a5
      // 9b: ldc2_w -928019497846286201
      // 9e: lload 3
      // 9f: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: aload 0
      // a6: getfield a/oj.V [La/Ss;
      // a9: aload 0
      // aa: dup
      // ab: getfield a/oj.H I
      // ae: dup_x1
      // af: bipush 1
      // b0: iadd
      // b1: putfield a/oj.H I
      // b4: aload 2
      // b5: aastore
      // b6: return
      // try (27 -> 35): 36 java/lang/IllegalStateException
      // try (29 -> 41): 41 java/lang/IllegalStateException
      // try (48 -> 60): 61 java/lang/IllegalStateException
      // try (55 -> 75): 76 java/lang/IllegalStateException
   }

   @Override
   public void l(CJr param1, float param2, float param3, float param4, float param5, G4 param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/oj.a J
      // 003: ldc2_w 42610646868636
      // 006: lxor
      // 007: lstore 7
      // 009: lload 7
      // 00b: dup2
      // 00c: ldc2_w 60887142114660
      // 00f: lxor
      // 010: lstore 9
      // 012: dup2
      // 013: ldc2_w 53846708533189
      // 016: lxor
      // 017: lstore 11
      // 019: dup2
      // 01a: ldc2_w 108091319326326
      // 01d: lxor
      // 01e: lstore 13
      // 020: dup2
      // 021: ldc2_w 131133809525187
      // 024: lxor
      // 025: lstore 15
      // 027: dup2
      // 028: ldc2_w 56232829582802
      // 02b: lxor
      // 02c: lstore 17
      // 02e: pop2
      // 02f: aload 0
      // 030: lload 9
      // 032: bipush 1
      // 033: anewarray 4
      // 036: dup_x2
      // 037: dup_x2
      // 038: pop
      // 039: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 03c: bipush 0
      // 03d: swap
      // 03e: aastore
      // 03f: invokevirtual a/oj.h ([Ljava/lang/Object;)La/nR;
      // 042: astore 20
      // 044: aload 1
      // 045: aconst_null
      // 046: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 049: pop
      // 04a: ldc2_w 6437303394952517245
      // 04d: lload 7
      // 04f: invokedynamic ú (JJ)[La/AY; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: aload 6
      // 056: aconst_null
      // 057: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 05a: pop
      // 05b: astore 19
      // 05d: aload 0
      // 05e: getfield a/oj.W La/cg;
      // 061: bipush 0
      // 062: anewarray 4
      // 065: invokevirtual a/cg.H ([Ljava/lang/Object;)La/Qr;
      // 068: lload 11
      // 06a: bipush 1
      // 06b: anewarray 4
      // 06e: dup_x2
      // 06f: dup_x2
      // 070: pop
      // 071: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 074: bipush 0
      // 075: swap
      // 076: aastore
      // 077: invokevirtual a/Qr.P ([Ljava/lang/Object;)Z
      // 07a: istore 21
      // 07c: aload 0
      // 07d: getfield a/oj.y [La/WC;
      // 080: aload 0
      // 081: getfield a/oj.X I
      // 084: aaload
      // 085: astore 22
      // 087: aload 22
      // 089: getfield a/WC.L Z
      // 08c: dup
      // 08d: istore 27
      // 08f: aload 19
      // 091: ifnonnull 0dc
      // 094: ifeq 0bd
      // 097: goto 0a5
      // 09a: ldc2_w 6437054027919323853
      // 09d: lload 7
      // 09f: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: athrow
      // 0a5: iload 27
      // 0a7: sipush 32548
      // 0aa: ldc2_w 2786178317782470223
      // 0ad: lload 7
      // 0af: lxor
      // 0b0: invokedynamic h (IJ)I bsm=a/oj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: ixor
      // 0b6: istore 28
      // 0b8: aload 19
      // 0ba: ifnull 357
      // 0bd: iload 27
      // 0bf: sipush 16450
      // 0c2: ldc2_w 955590576437260577
      // 0c5: lload 7
      // 0c7: lxor
      // 0c8: invokedynamic h (IJ)I bsm=a/oj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: ixor
      // 0ce: goto 0dc
      // 0d1: ldc2_w 6437054027919323853
      // 0d4: lload 7
      // 0d6: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: istore 28
      // 0de: aload 19
      // 0e0: ifnull 357
      // 0e3: fload 2
      // 0e4: aload 22
      // 0e6: getfield a/WC.E F
      // 0e9: invokestatic java/lang/Math.min (FF)F
      // 0ec: fstore 23
      // 0ee: fload 3
      // 0ef: aload 22
      // 0f1: getfield a/WC.h F
      // 0f4: invokestatic java/lang/Math.min (FF)F
      // 0f7: fstore 24
      // 0f9: fload 2
      // 0fa: fload 4
      // 0fc: fadd
      // 0fd: aload 22
      // 0ff: getfield a/WC.E F
      // 102: aload 22
      // 104: getfield a/WC.x F
      // 107: fadd
      // 108: invokestatic java/lang/Math.max (FF)F
      // 10b: fstore 25
      // 10d: fload 3
      // 10e: fload 5
      // 110: fadd
      // 111: aload 22
      // 113: getfield a/WC.h F
      // 116: aload 22
      // 118: getfield a/WC.W F
      // 11b: fadd
      // 11c: invokestatic java/lang/Math.max (FF)F
      // 11f: fstore 26
      // 121: aload 0
      // 122: invokevirtual a/oj.R ()V
      // 125: aload 0
      // 126: fload 2
      // 127: fload 3
      // 128: fload 4
      // 12a: fload 5
      // 12c: aload 6
      // 12e: invokevirtual a/oj.u (FFFFLa/G4;)V
      // 131: aload 0
      // 132: getfield a/oj.y [La/WC;
      // 135: aload 0
      // 136: getfield a/oj.X I
      // 139: aaload
      // 13a: sipush 15831
      // 13d: ldc2_w 3494155941971102907
      // 140: lload 7
      // 142: lxor
      // 143: invokedynamic h (IJ)I bsm=a/oj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: putfield a/WC.L Z
      // 14b: aload 0
      // 14c: aload 1
      // 14d: fload 23
      // 14f: fload 24
      // 151: fload 25
      // 153: fload 23
      // 155: fsub
      // 156: fload 26
      // 158: fload 24
      // 15a: fsub
      // 15b: getstatic a/G4.H La/G4;
      // 15e: invokevirtual a/oj.l (La/CJr;FFFFLa/G4;)V
      // 161: aload 0
      // 162: invokevirtual a/oj.p ()V
      // 165: return
      // 166: aload 0
      // 167: getfield a/oj.x La/Ra;
      // 16a: fload 2
      // 16b: fload 3
      // 16c: fload 4
      // 16e: fload 5
      // 170: invokevirtual a/Ra.w (FFFF)V
      // 173: iload 21
      // 175: aload 19
      // 177: ifnonnull 1b7
      // 17a: dup
      // 17b: istore 27
      // 17d: ifeq 198
      // 180: iload 27
      // 182: sipush 11992
      // 185: ldc2_w 2688141315363512248
      // 188: lload 7
      // 18a: lxor
      // 18b: invokedynamic h (IJ)I bsm=a/oj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: ixor
      // 191: istore 28
      // 193: aload 19
      // 195: ifnull 357
      // 198: iload 27
      // 19a: sipush 30182
      // 19d: ldc2_w 5798032406299591822
      // 1a0: lload 7
      // 1a2: lxor
      // 1a3: invokedynamic h (IJ)I bsm=a/oj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: ixor
      // 1a9: goto 1b7
      // 1ac: ldc2_w 6437054027919323853
      // 1af: lload 7
      // 1b1: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: athrow
      // 1b7: istore 28
      // 1b9: aload 19
      // 1bb: ifnull 357
      // 1be: aload 1
      // 1bf: aload 19
      // 1c1: ifnonnull 1f5
      // 1c4: goto 1d2
      // 1c7: ldc2_w 6437054027919323853
      // 1ca: lload 7
      // 1cc: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: athrow
      // 1d2: getstatic a/CJr.S La/CJr;
      // 1d5: if_acmpeq 20e
      // 1d8: goto 1e6
      // 1db: ldc2_w 6437054027919323853
      // 1de: lload 7
      // 1e0: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: athrow
      // 1e6: aload 1
      // 1e7: goto 1f5
      // 1ea: ldc2_w 6437054027919323853
      // 1ed: lload 7
      // 1ef: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: athrow
      // 1f5: aload 19
      // 1f7: ifnonnull 24f
      // 1fa: getstatic a/CJr.Z La/CJr;
      // 1fd: if_acmpne 24e
      // 200: goto 20e
      // 203: ldc2_w 6437054027919323853
      // 206: lload 7
      // 208: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20d: athrow
      // 20e: aload 20
      // 210: aload 0
      // 211: getfield a/oj.y [La/WC;
      // 214: aload 0
      // 215: getfield a/oj.X I
      // 218: aaload
      // 219: lload 17
      // 21b: dup2_x1
      // 21c: pop2
      // 21d: aload 0
      // 21e: getfield a/oj.x La/Ra;
      // 221: aload 6
      // 223: bipush 4
      // 224: anewarray 4
      // 227: dup_x1
      // 228: swap
      // 229: bipush 3
      // 22a: swap
      // 22b: aastore
      // 22c: dup_x1
      // 22d: swap
      // 22e: bipush 2
      // 22f: swap
      // 230: aastore
      // 231: dup_x1
      // 232: swap
      // 233: bipush 1
      // 234: swap
      // 235: aastore
      // 236: dup_x2
      // 237: dup_x2
      // 238: pop
      // 239: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 23c: bipush 0
      // 23d: swap
      // 23e: aastore
      // 23f: invokevirtual a/nR.B ([Ljava/lang/Object;)V
      // 242: return
      // 243: ldc2_w 6437054027919323853
      // 246: lload 7
      // 248: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24d: athrow
      // 24e: aload 1
      // 24f: aload 19
      // 251: ifnonnull 277
      // 254: getstatic a/CJr.r La/CJr;
      // 257: if_acmpeq 2f1
      // 25a: goto 268
      // 25d: ldc2_w 6437054027919323853
      // 260: lload 7
      // 262: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: athrow
      // 268: aload 1
      // 269: goto 277
      // 26c: ldc2_w 6437054027919323853
      // 26f: lload 7
      // 271: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 276: athrow
      // 277: getstatic a/CJr.S La/CJr;
      // 27a: if_acmpne 2f5
      // 27d: aload 0
      // 27e: getfield a/oj.W La/cg;
      // 281: bipush 0
      // 282: anewarray 4
      // 285: invokevirtual a/cg.H ([Ljava/lang/Object;)La/Qr;
      // 288: lload 15
      // 28a: bipush 1
      // 28b: anewarray 4
      // 28e: dup_x2
      // 28f: dup_x2
      // 290: pop
      // 291: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 294: bipush 0
      // 295: swap
      // 296: aastore
      // 297: invokevirtual a/Qr.f ([Ljava/lang/Object;)Z
      // 29a: aload 19
      // 29c: ifnonnull 2ea
      // 29f: goto 2ad
      // 2a2: ldc2_w 6437054027919323853
      // 2a5: lload 7
      // 2a7: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: athrow
      // 2ad: dup
      // 2ae: istore 27
      // 2b0: ifeq 2cb
      // 2b3: iload 27
      // 2b5: sipush 12682
      // 2b8: ldc2_w 7991410711938629871
      // 2bb: lload 7
      // 2bd: lxor
      // 2be: invokedynamic h (IJ)I bsm=a/oj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c3: ixor
      // 2c4: istore 28
      // 2c6: aload 19
      // 2c8: ifnull 357
      // 2cb: iload 27
      // 2cd: sipush 13096
      // 2d0: ldc2_w 6837202600571863622
      // 2d3: lload 7
      // 2d5: lxor
      // 2d6: invokedynamic h (IJ)I bsm=a/oj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2db: ixor
      // 2dc: goto 2ea
      // 2df: ldc2_w 6437054027919323853
      // 2e2: lload 7
      // 2e4: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e9: athrow
      // 2ea: istore 28
      // 2ec: aload 19
      // 2ee: ifnull 357
      // 2f1: bipush 1
      // 2f2: goto 2f6
      // 2f5: bipush 0
      // 2f6: istore 23
      // 2f8: aload 20
      // 2fa: aload 0
      // 2fb: getfield a/oj.y [La/WC;
      // 2fe: aload 0
      // 2ff: getfield a/oj.X I
      // 302: aaload
      // 303: aload 0
      // 304: getfield a/oj.x La/Ra;
      // 307: aload 6
      // 309: iload 23
      // 30b: aload 1
      // 30c: getstatic a/CJr.Z La/CJr;
      // 30f: if_acmpeq 321
      // 312: bipush 1
      // 313: goto 322
      // 316: ldc2_w 6437054027919323853
      // 319: lload 7
      // 31b: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 320: athrow
      // 321: bipush 0
      // 322: lload 13
      // 324: dup2_x1
      // 325: pop2
      // 326: bipush 6
      // 328: anewarray 4
      // 32b: dup_x1
      // 32c: swap
      // 32d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 330: bipush 5
      // 331: swap
      // 332: aastore
      // 333: dup_x2
      // 334: dup_x2
      // 335: pop
      // 336: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 339: bipush 4
      // 33a: swap
      // 33b: aastore
      // 33c: dup_x1
      // 33d: swap
      // 33e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 341: bipush 3
      // 342: swap
      // 343: aastore
      // 344: dup_x1
      // 345: swap
      // 346: bipush 2
      // 347: swap
      // 348: aastore
      // 349: dup_x1
      // 34a: swap
      // 34b: bipush 1
      // 34c: swap
      // 34d: aastore
      // 34e: dup_x1
      // 34f: swap
      // 350: bipush 0
      // 351: swap
      // 352: aastore
      // 353: invokevirtual a/nR.e ([Ljava/lang/Object;)V
      // 356: return
      // 357: iload 28
      // 359: iload 27
      // 35b: ixor
      // 35c: sipush 12682
      // 35f: ldc2_w 7991410711938629871
      // 362: lload 7
      // 364: lxor
      // 365: invokedynamic h (IJ)I bsm=a/oj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36a: ixor
      // 36b: tableswitch 37 0 5 -122 -517 -648 -429 -285 -118
      // 390: aconst_null
      // 391: athrow
      // try (78 -> 81): 82 java/lang/IllegalStateException
      // try (94 -> 103): 104 java/lang/IllegalStateException
      // try (197 -> 206): 207 java/lang/IllegalStateException
      // try (212 -> 217): 218 java/lang/IllegalStateException
      // try (214 -> 224): 225 java/lang/IllegalStateException
      // try (222 -> 230): 231 java/lang/IllegalStateException
      // try (235 -> 239): 240 java/lang/IllegalStateException
      // try (237 -> 282): 282 java/lang/IllegalStateException
      // try (287 -> 291): 292 java/lang/IllegalStateException
      // try (289 -> 297): 298 java/lang/IllegalStateException
      // try (302 -> 322): 323 java/lang/IllegalStateException
      // try (338 -> 347): 348 java/lang/IllegalStateException
      // try (359 -> 374): 374 java/lang/IllegalStateException
   }

   @Override
   public void R(float param1, float param2, float param3, float param4, G4 param5, float param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/oj.a J
      // 003: ldc2_w 35837336183203
      // 006: lxor
      // 007: lstore 7
      // 009: lload 7
      // 00b: dup2
      // 00c: ldc2_w 54122824017499
      // 00f: lxor
      // 010: lstore 9
      // 012: pop2
      // 013: ldc2_w 6515269459144774978
      // 016: lload 7
      // 018: invokedynamic ú (JJ)[La/AY; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: aload 0
      // 01e: lload 9
      // 020: bipush 1
      // 021: anewarray 4
      // 024: dup_x2
      // 025: dup_x2
      // 026: pop
      // 027: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 02a: bipush 0
      // 02b: swap
      // 02c: aastore
      // 02d: invokevirtual a/oj.h ([Ljava/lang/Object;)La/nR;
      // 030: pop
      // 031: astore 11
      // 033: aload 5
      // 035: aconst_null
      // 036: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 039: pop
      // 03a: fload 3
      // 03b: fconst_0
      // 03c: aload 11
      // 03e: ifnonnull 064
      // 041: fcmpl
      // 042: iflt 14c
      // 045: goto 053
      // 048: ldc2_w 6515025109221765618
      // 04b: lload 7
      // 04d: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: athrow
      // 053: fload 4
      // 055: fconst_0
      // 056: goto 064
      // 059: ldc2_w 6515025109221765618
      // 05c: lload 7
      // 05e: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: athrow
      // 064: aload 11
      // 066: ifnonnull 09f
      // 069: fcmpl
      // 06a: iflt 14c
      // 06d: goto 07b
      // 070: ldc2_w 6515025109221765618
      // 073: lload 7
      // 075: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: athrow
      // 07b: fload 6
      // 07d: aload 11
      // 07f: ifnonnull 0b2
      // 082: goto 090
      // 085: ldc2_w 6515025109221765618
      // 088: lload 7
      // 08a: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: athrow
      // 090: fconst_0
      // 091: goto 09f
      // 094: ldc2_w 6515025109221765618
      // 097: lload 7
      // 099: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: athrow
      // 09f: fcmpl
      // 0a0: iflt 14c
      // 0a3: fload 1
      // 0a4: goto 0b2
      // 0a7: ldc2_w 6515025109221765618
      // 0aa: lload 7
      // 0ac: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: aload 11
      // 0b4: ifnonnull 0da
      // 0b7: invokestatic java/lang/Float.isFinite (F)Z
      // 0ba: ifeq 14c
      // 0bd: goto 0cb
      // 0c0: ldc2_w 6515025109221765618
      // 0c3: lload 7
      // 0c5: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: fload 2
      // 0cc: goto 0da
      // 0cf: ldc2_w 6515025109221765618
      // 0d2: lload 7
      // 0d4: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: aload 11
      // 0dc: ifnonnull 107
      // 0df: invokestatic java/lang/Float.isFinite (F)Z
      // 0e2: ifeq 14c
      // 0e5: goto 0f3
      // 0e8: ldc2_w 6515025109221765618
      // 0eb: lload 7
      // 0ed: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: fload 3
      // 0f4: aload 11
      // 0f6: ifnonnull 11d
      // 0f9: goto 107
      // 0fc: ldc2_w 6515025109221765618
      // 0ff: lload 7
      // 101: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: athrow
      // 107: invokestatic java/lang/Float.isFinite (F)Z
      // 10a: ifeq 14c
      // 10d: fload 4
      // 10f: goto 11d
      // 112: ldc2_w 6515025109221765618
      // 115: lload 7
      // 117: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: athrow
      // 11d: aload 11
      // 11f: ifnonnull 146
      // 122: invokestatic java/lang/Float.isFinite (F)Z
      // 125: ifeq 14c
      // 128: goto 136
      // 12b: ldc2_w 6515025109221765618
      // 12e: lload 7
      // 130: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: athrow
      // 136: fload 6
      // 138: goto 146
      // 13b: ldc2_w 6515025109221765618
      // 13e: lload 7
      // 140: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: athrow
      // 146: invokestatic java/lang/Float.isFinite (F)Z
      // 149: ifne 16c
      // 14c: new java/lang/IllegalArgumentException
      // 14f: dup
      // 150: fload 1
      // 151: fload 2
      // 152: fload 3
      // 153: fload 4
      // 155: fload 6
      // 157: pop
      // 158: pop
      // 159: pop
      // 15a: pop
      // 15b: pop
      // 15c: aconst_null
      // 15d: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 160: athrow
      // 161: ldc2_w 6515025109221765618
      // 164: lload 7
      // 166: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: athrow
      // 16c: aload 0
      // 16d: getfield a/oj.y [La/WC;
      // 170: aload 0
      // 171: getfield a/oj.X I
      // 174: aaload
      // 175: astore 12
      // 177: aload 12
      // 179: sipush 4973
      // 17c: ldc2_w 7345057531664605493
      // 17f: lload 7
      // 181: lxor
      // 182: invokedynamic h (IJ)I bsm=a/oj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: putfield a/WC.L Z
      // 18a: aload 12
      // 18c: fload 1
      // 18d: putfield a/WC.E F
      // 190: aload 12
      // 192: fload 2
      // 193: putfield a/WC.h F
      // 196: aload 12
      // 198: fload 3
      // 199: putfield a/WC.x F
      // 19c: aload 12
      // 19e: fload 4
      // 1a0: putfield a/WC.W F
      // 1a3: aload 12
      // 1a5: aload 5
      // 1a7: putfield a/WC.g La/G4;
      // 1aa: aload 12
      // 1ac: fload 6
      // 1ae: putfield a/WC.U F
      // 1b1: return
      // try (27 -> 37): 38 java/lang/IllegalStateException
      // try (35 -> 44): 45 java/lang/IllegalStateException
      // try (49 -> 53): 54 java/lang/IllegalStateException
      // try (51 -> 61): 62 java/lang/IllegalStateException
      // try (58 -> 67): 68 java/lang/IllegalStateException
      // try (72 -> 75): 76 java/lang/IllegalStateException
      // try (80 -> 84): 85 java/lang/IllegalStateException
      // try (82 -> 90): 91 java/lang/IllegalStateException
      // try (95 -> 99): 100 java/lang/IllegalStateException
      // try (97 -> 107): 108 java/lang/IllegalStateException
      // try (112 -> 115): 116 java/lang/IllegalStateException
      // try (120 -> 124): 125 java/lang/IllegalStateException
      // try (122 -> 130): 131 java/lang/IllegalStateException
      // try (135 -> 152): 152 java/lang/IllegalStateException
   }

   @Override
   public void k(float param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/oj.a J
      // 03: ldc2_w 104676823259885
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 86391335656725
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -2223480078175949300
      // 14: lload 2
      // 15: invokedynamic ú (JJ)[La/AY; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 0
      // 1b: lload 4
      // 1d: bipush 1
      // 1e: anewarray 4
      // 21: dup_x2
      // 22: dup_x2
      // 23: pop
      // 24: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 27: bipush 0
      // 28: swap
      // 29: aastore
      // 2a: invokevirtual a/oj.h ([Ljava/lang/Object;)La/nR;
      // 2d: pop
      // 2e: astore 6
      // 30: fload 1
      // 31: fconst_0
      // 32: aload 6
      // 34: ifnonnull 58
      // 37: fcmpl
      // 38: iflt 5c
      // 3b: goto 48
      // 3e: ldc2_w -2223516550377944388
      // 41: lload 2
      // 42: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: fload 1
      // 49: ldc Infinity
      // 4b: goto 58
      // 4e: ldc2_w -2223516550377944388
      // 51: lload 2
      // 52: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: fcmpg
      // 59: iflt 71
      // 5c: new java/lang/IllegalArgumentException
      // 5f: dup
      // 60: fload 1
      // 61: pop
      // 62: aconst_null
      // 63: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 66: athrow
      // 67: ldc2_w -2223516550377944388
      // 6a: lload 2
      // 6b: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: athrow
      // 71: aload 0
      // 72: getfield a/oj.y [La/WC;
      // 75: aload 0
      // 76: getfield a/oj.X I
      // 79: aaload
      // 7a: fload 1
      // 7b: putfield a/WC.d F
      // 7e: return
      // try (27 -> 33): 34 java/lang/IllegalStateException
      // try (31 -> 40): 41 java/lang/IllegalStateException
      // try (45 -> 54): 54 java/lang/IllegalStateException
   }

   @Override
   public void Z(float param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/oj.a J
      // 03: ldc2_w 122929123107589
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 139006057997565
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 1786992647949309924
      // 14: lload 2
      // 15: invokedynamic ú (JJ)[La/AY; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 0
      // 1b: lload 4
      // 1d: bipush 1
      // 1e: anewarray 4
      // 21: dup_x2
      // 22: dup_x2
      // 23: pop
      // 24: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 27: bipush 0
      // 28: swap
      // 29: aastore
      // 2a: invokevirtual a/oj.h ([Ljava/lang/Object;)La/nR;
      // 2d: pop
      // 2e: astore 6
      // 30: fload 1
      // 31: fconst_0
      // 32: aload 6
      // 34: ifnonnull 58
      // 37: fcmpl
      // 38: iflt 5c
      // 3b: goto 48
      // 3e: ldc2_w 1786886183355134804
      // 41: lload 2
      // 42: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: fload 1
      // 49: ldc Infinity
      // 4b: goto 58
      // 4e: ldc2_w 1786886183355134804
      // 51: lload 2
      // 52: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: fcmpg
      // 59: iflt 71
      // 5c: new java/lang/IllegalArgumentException
      // 5f: dup
      // 60: fload 1
      // 61: pop
      // 62: aconst_null
      // 63: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 66: athrow
      // 67: ldc2_w 1786886183355134804
      // 6a: lload 2
      // 6b: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: athrow
      // 71: aload 0
      // 72: getfield a/oj.y [La/WC;
      // 75: aload 0
      // 76: getfield a/oj.X I
      // 79: aaload
      // 7a: fload 1
      // 7b: putfield a/WC.k F
      // 7e: return
      // try (27 -> 33): 34 java/lang/IllegalStateException
      // try (31 -> 40): 41 java/lang/IllegalStateException
      // try (45 -> 54): 54 java/lang/IllegalStateException
   }

   private void j(Object[] var1) {
      long var4 = (Long)var1[5];
      var4 = a ^ var4;
      long var10 = var4 ^ 33241296497065L;
      this.h(new Object[]{var10});
      this.y[this.X].w.u(this.q.t((Float)var1[0], (Float)var1[1], (Float)var1[2], (Float)var1[3], (Float)var1[4], (Float)var1[6]));
   }

   private void a(Object[] param1) {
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
      // 004: checkcast a/Is
      // 007: astore 2
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast a/G4
      // 00e: astore 5
      // 010: dup
      // 011: bipush 2
      // 012: aaload
      // 013: checkcast java/lang/Long
      // 016: invokevirtual java/lang/Long.longValue ()J
      // 019: lstore 3
      // 01a: pop
      // 01b: getstatic a/oj.a J
      // 01e: lload 3
      // 01f: lxor
      // 020: lstore 3
      // 021: lload 3
      // 022: dup2
      // 023: ldc2_w 77633412644248
      // 026: lxor
      // 027: lstore 6
      // 029: dup2
      // 02a: ldc2_w 74916991304074
      // 02d: lxor
      // 02e: dup2
      // 02f: bipush 48
      // 031: lushr
      // 032: l2i
      // 033: istore 8
      // 035: dup2
      // 036: bipush 16
      // 038: lshl
      // 039: bipush 32
      // 03b: lushr
      // 03c: l2i
      // 03d: istore 9
      // 03f: dup2
      // 040: bipush 48
      // 042: lshl
      // 043: bipush 48
      // 045: lushr
      // 046: l2i
      // 047: istore 10
      // 049: pop2
      // 04a: dup2
      // 04b: ldc2_w 75982715016018
      // 04e: lxor
      // 04f: lstore 11
      // 051: dup2
      // 052: ldc2_w 24667632706953
      // 055: lxor
      // 056: lstore 13
      // 058: pop2
      // 059: ldc2_w -4491895670293262719
      // 05c: lload 3
      // 05d: invokedynamic ú (JJ)[La/AY; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: aload 0
      // 063: lload 6
      // 065: bipush 1
      // 066: anewarray 4
      // 069: dup_x2
      // 06a: dup_x2
      // 06b: pop
      // 06c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06f: bipush 0
      // 070: swap
      // 071: aastore
      // 072: invokevirtual a/oj.h ([Ljava/lang/Object;)La/nR;
      // 075: astore 16
      // 077: astore 15
      // 079: aload 0
      // 07a: getfield a/oj.y [La/WC;
      // 07d: aload 0
      // 07e: getfield a/oj.X I
      // 081: aaload
      // 082: astore 17
      // 084: aload 15
      // 086: ifnonnull 11b
      // 089: aload 17
      // 08b: getfield a/WC.L Z
      // 08e: ifeq 120
      // 091: goto 09e
      // 094: ldc2_w -4491932213324977615
      // 097: lload 3
      // 098: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: aload 16
      // 0a0: aload 17
      // 0a2: aload 0
      // 0a3: getfield a/oj.x La/Ra;
      // 0a6: aload 5
      // 0a8: fconst_0
      // 0a9: aload 0
      // 0aa: iload 8
      // 0ac: i2s
      // 0ad: aload 2
      // 0ae: iload 9
      // 0b0: iload 10
      // 0b2: bipush 4
      // 0b3: anewarray 4
      // 0b6: dup_x1
      // 0b7: swap
      // 0b8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0bb: bipush 3
      // 0bc: swap
      // 0bd: aastore
      // 0be: dup_x1
      // 0bf: swap
      // 0c0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c3: bipush 2
      // 0c4: swap
      // 0c5: aastore
      // 0c6: dup_x1
      // 0c7: swap
      // 0c8: bipush 1
      // 0c9: swap
      // 0ca: aastore
      // 0cb: dup_x1
      // 0cc: swap
      // 0cd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d0: bipush 0
      // 0d1: swap
      // 0d2: aastore
      // 0d3: invokevirtual a/oj.T ([Ljava/lang/Object;)La/V;
      // 0d6: aload 16
      // 0d8: invokeinterface a/V.T (La/nR;)La/CNw; 2
      // 0dd: lload 11
      // 0df: dup2_x1
      // 0e0: pop2
      // 0e1: bipush 6
      // 0e3: anewarray 4
      // 0e6: dup_x1
      // 0e7: swap
      // 0e8: bipush 5
      // 0e9: swap
      // 0ea: aastore
      // 0eb: dup_x2
      // 0ec: dup_x2
      // 0ed: pop
      // 0ee: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f1: bipush 4
      // 0f2: swap
      // 0f3: aastore
      // 0f4: dup_x1
      // 0f5: swap
      // 0f6: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0f9: bipush 3
      // 0fa: swap
      // 0fb: aastore
      // 0fc: dup_x1
      // 0fd: swap
      // 0fe: bipush 2
      // 0ff: swap
      // 100: aastore
      // 101: dup_x1
      // 102: swap
      // 103: bipush 1
      // 104: swap
      // 105: aastore
      // 106: dup_x1
      // 107: swap
      // 108: bipush 0
      // 109: swap
      // 10a: aastore
      // 10b: invokevirtual a/nR.W ([Ljava/lang/Object;)V
      // 10e: goto 11b
      // 111: ldc2_w -4491932213324977615
      // 114: lload 3
      // 115: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: athrow
      // 11b: aload 15
      // 11d: ifnull 19d
      // 120: aload 16
      // 122: aload 17
      // 124: aload 0
      // 125: getfield a/oj.x La/Ra;
      // 128: lload 13
      // 12a: dup2_x1
      // 12b: pop2
      // 12c: aload 5
      // 12e: fconst_0
      // 12f: aload 0
      // 130: iload 8
      // 132: i2s
      // 133: aload 2
      // 134: iload 9
      // 136: iload 10
      // 138: bipush 4
      // 139: anewarray 4
      // 13c: dup_x1
      // 13d: swap
      // 13e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 141: bipush 3
      // 142: swap
      // 143: aastore
      // 144: dup_x1
      // 145: swap
      // 146: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 149: bipush 2
      // 14a: swap
      // 14b: aastore
      // 14c: dup_x1
      // 14d: swap
      // 14e: bipush 1
      // 14f: swap
      // 150: aastore
      // 151: dup_x1
      // 152: swap
      // 153: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 156: bipush 0
      // 157: swap
      // 158: aastore
      // 159: invokevirtual a/oj.T ([Ljava/lang/Object;)La/V;
      // 15c: aload 16
      // 15e: invokeinterface a/V.T (La/nR;)La/CNw; 2
      // 163: bipush 6
      // 165: anewarray 4
      // 168: dup_x1
      // 169: swap
      // 16a: bipush 5
      // 16b: swap
      // 16c: aastore
      // 16d: dup_x1
      // 16e: swap
      // 16f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 172: bipush 4
      // 173: swap
      // 174: aastore
      // 175: dup_x1
      // 176: swap
      // 177: bipush 3
      // 178: swap
      // 179: aastore
      // 17a: dup_x1
      // 17b: swap
      // 17c: bipush 2
      // 17d: swap
      // 17e: aastore
      // 17f: dup_x2
      // 180: dup_x2
      // 181: pop
      // 182: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 185: bipush 1
      // 186: swap
      // 187: aastore
      // 188: dup_x1
      // 189: swap
      // 18a: bipush 0
      // 18b: swap
      // 18c: aastore
      // 18d: invokevirtual a/nR.l ([Ljava/lang/Object;)V
      // 190: goto 19d
      // 193: ldc2_w -4491932213324977615
      // 196: lload 3
      // 197: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: athrow
      // 19d: return
      // try (82 -> 87): 88 java/lang/IllegalStateException
      // try (84 -> 171): 172 java/lang/IllegalStateException
      // try (176 -> 257): 258 java/lang/IllegalStateException
   }

   private V T(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 3
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 5
      // 0c: dup
      // 0d: bipush 0
      // 0e: aaload
      // 0f: checkcast java/lang/Integer
      // 12: invokevirtual java/lang/Integer.intValue ()I
      // 15: istore 4
      // 17: dup
      // 18: bipush 2
      // 19: aaload
      // 1a: checkcast java/lang/Integer
      // 1d: invokevirtual java/lang/Integer.intValue ()I
      // 20: istore 3
      // 21: dup
      // 22: bipush 1
      // 23: aaload
      // 24: checkcast a/Is
      // 27: astore 2
      // 28: pop
      // 29: iload 4
      // 2b: i2l
      // 2c: bipush 48
      // 2e: lshl
      // 2f: iload 3
      // 30: i2l
      // 31: bipush 32
      // 33: lshl
      // 34: bipush 16
      // 36: lushr
      // 37: lor
      // 38: iload 5
      // 3a: i2l
      // 3b: bipush 48
      // 3d: lshl
      // 3e: bipush 48
      // 40: lushr
      // 41: lor
      // 42: getstatic a/oj.a J
      // 45: lxor
      // 46: lstore 6
      // 48: ldc2_w 8929420663248958659
      // 4b: lload 6
      // 4d: invokedynamic ú (JJ)[La/AY; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: astore 8
      // 54: aload 2
      // 55: aload 8
      // 57: ifnonnull 7d
      // 5a: instanceof a/V
      // 5d: ifeq a3
      // 60: goto 6e
      // 63: ldc2_w 8929313236056264819
      // 66: lload 6
      // 68: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: aload 2
      // 6f: goto 7d
      // 72: ldc2_w 8929313236056264819
      // 75: lload 6
      // 77: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: checkcast a/V
      // 80: astore 9
      // 82: aload 9
      // 84: aload 8
      // 86: ifnonnull be
      // 89: invokeinterface a/V.V ()La/cg; 1
      // 8e: aload 0
      // 8f: getfield a/oj.W La/cg;
      // 92: if_acmpeq bc
      // 95: goto a3
      // 98: ldc2_w 8929313236056264819
      // 9b: lload 6
      // 9d: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: athrow
      // a3: new java/lang/IllegalArgumentException
      // a6: dup
      // a7: aload 2
      // a8: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // ab: pop
      // ac: aconst_null
      // ad: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // b0: athrow
      // b1: ldc2_w 8929313236056264819
      // b4: lload 6
      // b6: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: athrow
      // bc: aload 9
      // be: areturn
      // try (50 -> 55): 56 java/lang/IllegalStateException
      // try (53 -> 61): 62 java/lang/IllegalStateException
      // try (68 -> 75): 76 java/lang/IllegalStateException
      // try (71 -> 88): 88 java/lang/IllegalStateException
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static void X(Object[] var0) {
      WC var1 = (WC)var0[2];
      nR var4 = (nR)var0[1];
      long var2 = (Long)var0[0];
      var2 = a ^ var2;
      long var5 = var2 ^ 109646580967267L;
      AY[] var7 = d<"ú">(-320435896984062811L, var2);

      label20:
      while (true) {
         if (var1.v > 0) {
            var4.p(new Object[]{var5});
         } else if (var2 > 1L) {
            return;
         }

         do {
            var1.v--;
            if (var7 == null) {
               continue label20;
            }
         } while (var2 <= 1L);

         return;
      }
   }

   private nR h(Object[] param1) {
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
      // 0c: getstatic a/oj.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 5186368250235095249
      // 15: lload 2
      // 16: invokedynamic ú (JJ)[La/AY; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: aload 4
      // 20: ifnonnull 4a
      // 23: getfield a/oj.Y La/nR;
      // 26: ifnonnull 49
      // 29: goto 36
      // 2c: ldc2_w 5186257456292949089
      // 2f: lload 2
      // 30: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: new java/lang/IllegalStateException
      // 39: dup
      // 3a: aconst_null
      // 3b: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 3e: athrow
      // 3f: ldc2_w 5186257456292949089
      // 42: lload 2
      // 43: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: aload 0
      // 4a: getfield a/oj.Y La/nR;
      // 4d: areturn
      // try (16 -> 21): 22 java/lang/IllegalStateException
      // try (19 -> 31): 31 java/lang/IllegalStateException
   }

   private static WC[] E(Object[] var0) {
      int var1 = (Integer)var0[2];
      WC[] var4 = (WC[])var0[0];
      long var2 = (Long)var0[1];
      var2 = a ^ var2;
      AY[] var10000 = d<"ú">(-4778658134458862970L, var2);
      WC[] var6 = Arrays.copyOf(var4, var1);
      int var7 = var4.length;
      AY[] var5 = var10000;

      while (var7 < var1) {
         do {
            try {
               if (var5 != null) {
                  return var6;
               }

               var6[var7] = new WC();
               var7++;
               if (var5 == null) {
                  break;
               }
            } catch (IllegalStateException var8) {
               throw d<"ú">(var8, -4778833352605886922L, var2);
            }
         } while (0L > var2);
         break;
      }

      return var6;
   }

   static {
      b();
      long var0 = a ^ 108688793201494L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[15];
      int var5 = 0;
      String var6 = "Æ\"\u0099Ã\r 4\u009f\u0084UÙ ¹ÐÉé\u0080\u0011m5\u0082ú\u0083õ>qÖ\u007fùíñ\u0080Y{ìïx\u009aLþ`Õ\u0096²>ñÀH~\u009e°wËëàÛeÌØ×Þç\u008c+ê8i,\r¢ò\u0006\u000eÕ\u0087\u0087´É\u0085\u0012#mn\u0007TJ\u0095c\u001e\u0082\u0082\u0093\u0083Ahã\u0001\u0002O>®äÿé";
      int var7 = "Æ\"\u0099Ã\r 4\u009f\u0084UÙ ¹ÐÉé\u0080\u0011m5\u0082ú\u0083õ>qÖ\u007fùíñ\u0080Y{ìïx\u009aLþ`Õ\u0096²>ñÀH~\u009e°wËëàÛeÌØ×Þç\u008c+ê8i,\r¢ò\u0006\u000eÕ\u0087\u0087´É\u0085\u0012#mn\u0007TJ\u0095c\u001e\u0082\u0082\u0093\u0083Ahã\u0001\u0002O>®äÿé"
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
                     f = var8;
                     g = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "~·(\u0002D\u0083\u0010¼\u0095Oçþ\u0084\u0085¯É";
                  var7 = "~·(\u0002D\u0083\u0010¼\u0095Oçþ\u0084\u0085¯É".length();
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

   private static IllegalStateException a(IllegalStateException var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 26676;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = g.get(var14);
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
      long var5 = f[var3];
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
      Object[] var9 = (Object[])h.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            h.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/oj", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = g.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/oj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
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
         case 0 -> 43;
         case 1 -> 37;
         case 2 -> 26;
         case 3 -> 53;
         case 4 -> 1;
         case 5 -> 13;
         case 6 -> 44;
         case 7 -> 35;
         case 8 -> 59;
         case 9 -> 23;
         case 10 -> 3;
         case 11 -> 18;
         case 12 -> 4;
         case 13 -> 47;
         case 14 -> 16;
         case 15 -> 55;
         case 16 -> 17;
         case 17 -> 36;
         case 18 -> 46;
         case 19 -> 25;
         case 20 -> 54;
         case 21 -> 57;
         case 22 -> 56;
         case 23 -> 31;
         case 24 -> 33;
         case 25 -> 11;
         case 26 -> 50;
         case 27 -> 19;
         case 28 -> 49;
         case 29 -> 10;
         case 30 -> 21;
         case 31 -> 39;
         case 32 -> 0;
         case 33 -> 30;
         case 34 -> 28;
         case 35 -> 29;
         case 36 -> 62;
         case 37 -> 24;
         case 38 -> 7;
         case 39 -> 2;
         case 40 -> 12;
         case 41 -> 34;
         case 42 -> 15;
         case 43 -> 41;
         case 44 -> 5;
         case 45 -> 63;
         case 46 -> 52;
         case 47 -> 27;
         case 48 -> 32;
         case 49 -> 6;
         case 50 -> 51;
         case 51 -> 61;
         case 52 -> 45;
         case 53 -> 22;
         case 54 -> 48;
         case 55 -> 9;
         case 56 -> 14;
         case 57 -> 38;
         case 58 -> 58;
         case 59 -> 60;
         case 60 -> 20;
         case 61 -> 8;
         case 62 -> 42;
         default -> 40;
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

   private static void b() {
      k[0] = "%V\u0004~";
      k[1] = "o\u001f\"#}[d\u00103l\u001a[i\u001b3#?dq\u001f '\u0016Of\u001b$6:Xk";
      k[2] = "\\Jg:";
      k[3] = "|mV\f@\u001f\u001c";
      k[4] = "v\u001fn]BG}\u0010\u007f\u0012#Iv\u001b{H";
      k[5] = "$a$Mr\u0019qm-v~ix,*\u001f|\u0005ye+\u0011\u0017Pqv)\u001d{Q8w'v";
      k[6] = "m\\Q\u00044}(\u0005\n\u0011\u000b[W\\SCj6g\u001b_\u0007i\u0006";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4], false, oj.class.getClassLoader());
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            k[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(341238791982554L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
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
            k[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(341238791982554L, 0L);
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
            var23 = f(341238791982554L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'z' && var8 != 248 && var8 != 203 && var8 != 234) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)k[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'j') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 250) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)k[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 248) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 203) {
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
         throw new RuntimeException("a/oj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
