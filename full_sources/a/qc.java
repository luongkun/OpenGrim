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

public class qc extends OB {
   private static final float DM = 16.0F;
   private static final float DJ = 32.0F;
   private static final float Ds = 4.0F;
   private static final float Dr = 26.0F;
   private static final float Dp = 3.0F;
   private static final int Dg;
   private final Hp DF;
   public final MY DZ;
   public final MW<@Nullable mt> DA;
   public final Mk Di;
   public final Mk Dn;
   public final Mk Df;
   public final Mk DU;
   public final Mk DL;
   private final S7 DV;
   private @Nullable Po DH;
   private @Nullable Is DQ;
   private @Nullable Is Dt;
   private @Nullable Is Dx;
   private int Dl;
   private static final long ab = odd.dM(MethodHandles.lookup().lookupClass());
   private static final long[] bb;
   private static final ConcurrentMap db;
   private static final Map eb = new HashMap(13);
   private static final Object[] gb = new Object[58];
   private static final String[] ib = new String[58];

   public qc() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/qc.ab J
      // 003: ldc2_w 139514448927584
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: invokespecial a/OB.<init> ()V
      // 00c: ldc2_w -5637627910053107680
      // 00f: lload 1
      // 010: invokedynamic R (JJ)[I bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 015: aload 0
      // 016: new a/Hp
      // 019: dup
      // 01a: invokespecial a/Hp.<init> ()V
      // 01d: putfield a/qc.DF La/Hp;
      // 020: aload 0
      // 021: new a/MY
      // 024: dup
      // 025: aload 0
      // 026: sipush 17085
      // 029: ldc2_w 357406347682137476
      // 02c: lload 1
      // 02d: lxor
      // 02e: invokedynamic s (IJ)I bsm=a/qc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: ldc2_w -5636502722637613064
      // 036: lload 1
      // 037: invokedynamic a (JJ)La/Kw; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: invokespecial a/MY.<init> (La/OB;ILa/Kw;)V
      // 03f: putfield a/qc.DZ La/MY;
      // 042: aload 0
      // 043: new a/MW
      // 046: dup
      // 047: aload 0
      // 048: aconst_null
      // 049: ldc2_w -5636502722637613064
      // 04c: lload 1
      // 04d: invokedynamic a (JJ)La/Kw; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: invokespecial a/MW.<init> (La/OB;Ljava/lang/Object;La/Kw;)V
      // 055: putfield a/qc.DA La/MW;
      // 058: astore 3
      // 059: aload 0
      // 05a: new a/Mk
      // 05d: dup
      // 05e: aload 0
      // 05f: fconst_1
      // 060: ldc2_w -5636502722637613064
      // 063: lload 1
      // 064: invokedynamic a (JJ)La/Kw; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: invokespecial a/Mk.<init> (La/OB;FLa/Kw;)V
      // 06c: putfield a/qc.Di La/Mk;
      // 06f: aload 0
      // 070: new a/Mk
      // 073: dup
      // 074: aload 0
      // 075: fconst_0
      // 076: ldc2_w -5636502722637613064
      // 079: lload 1
      // 07a: invokedynamic a (JJ)La/Kw; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: invokespecial a/Mk.<init> (La/OB;FLa/Kw;)V
      // 082: putfield a/qc.Dn La/Mk;
      // 085: aload 0
      // 086: new a/Mk
      // 089: dup
      // 08a: aload 0
      // 08b: fconst_0
      // 08c: ldc2_w -5636502722637613064
      // 08f: lload 1
      // 090: invokedynamic a (JJ)La/Kw; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: invokespecial a/Mk.<init> (La/OB;FLa/Kw;)V
      // 098: putfield a/qc.Df La/Mk;
      // 09b: aload 0
      // 09c: new a/Mk
      // 09f: dup
      // 0a0: aload 0
      // 0a1: fconst_1
      // 0a2: ldc2_w -5636502722637613064
      // 0a5: lload 1
      // 0a6: invokedynamic a (JJ)La/Kw; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: invokespecial a/Mk.<init> (La/OB;FLa/Kw;)V
      // 0ae: putfield a/qc.DU La/Mk;
      // 0b1: aload 0
      // 0b2: new a/Mk
      // 0b5: dup
      // 0b6: aload 0
      // 0b7: fconst_0
      // 0b8: ldc2_w -5636502722637613064
      // 0bb: lload 1
      // 0bc: invokedynamic a (JJ)La/Kw; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: invokespecial a/Mk.<init> (La/OB;FLa/Kw;)V
      // 0c4: putfield a/qc.DL La/Mk;
      // 0c7: aload 0
      // 0c8: new a/S7
      // 0cb: dup
      // 0cc: aload 0
      // 0cd: invokespecial a/S7.<init> (La/qc;)V
      // 0d0: putfield a/qc.DV La/S7;
      // 0d3: aload 3
      // 0d4: ifnonnull 108
      // 0d7: ldc2_w -5638166088156571747
      // 0da: lload 1
      // 0db: invokedynamic R (JJ)Z bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: ifeq 0fe
      // 0e3: goto 0f0
      // 0e6: ldc2_w -5634074697563002373
      // 0e9: lload 1
      // 0ea: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: bipush 0
      // 0f1: goto 0ff
      // 0f4: ldc2_w -5634074697563002373
      // 0f7: lload 1
      // 0f8: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: athrow
      // 0fe: bipush 1
      // 0ff: ldc2_w -5634518821146756941
      // 102: lload 1
      // 103: invokedynamic R (ZJJ)V bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: return
      // try (39 -> 101): 102 a/Pl
      // try (97 -> 108): 108 a/Pl
   }

   @Override
   protected void l(MQ param1, long param2, Po param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/qc.ab J
      // 03: ldc2_w 58203900992875
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w 4019556424929013291
      // 0c: lload 5
      // 0e: invokedynamic R (JJ)[I bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 7
      // 15: aload 0
      // 16: aload 7
      // 18: ifnull 50
      // 1b: getfield a/qc.DH La/Po;
      // 1e: aload 4
      // 20: if_acmpeq 54
      // 23: goto 31
      // 26: ldc2_w 4018606033487343600
      // 29: lload 5
      // 2b: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: aload 0
      // 32: aload 4
      // 34: putfield a/qc.DH La/Po;
      // 37: aload 0
      // 38: aconst_null
      // 39: putfield a/qc.DQ La/Is;
      // 3c: aload 0
      // 3d: aconst_null
      // 3e: putfield a/qc.Dt La/Is;
      // 41: aload 0
      // 42: goto 50
      // 45: ldc2_w 4018606033487343600
      // 48: lload 5
      // 4a: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aconst_null
      // 51: putfield a/qc.Dx La/Is;
      // 54: return
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 29): 30 a/Pl
   }

   @Override
   protected void I(float var1, float var2, float var3, float var4) {
      long var5 = ab ^ 139614277953725L;
      d<"$">(this, Math.clamp(16.0F, var1, var2), Math.clamp(16.0F, var3, var4), -9071087740267305393L, var5);
   }

   @Override
   protected int W() {
      return 0;
   }

   @Override
   public void A(KN param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/qc.ab J
      // 003: ldc2_w 98969044863836
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 48259123524277
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w -6773629716455950308
      // 014: lload 2
      // 015: invokedynamic R (JJ)[I bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: aload 0
      // 01b: getfield a/qc.Df La/Mk;
      // 01e: ldc2_w -6775509734701907594
      // 021: lload 2
      // 022: invokedynamic $ (Ljava/lang/Object;JJ)F bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: fstore 7
      // 029: astore 6
      // 02b: fload 7
      // 02d: fconst_0
      // 02e: fcmpl
      // 02f: dup
      // 030: istore 15
      // 032: aload 6
      // 034: ifnull 07b
      // 037: ifle 05e
      // 03a: goto 047
      // 03d: ldc2_w -6776903646550050361
      // 040: lload 2
      // 041: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: athrow
      // 047: iload 15
      // 049: sipush 20086
      // 04c: ldc2_w 1891071140067203441
      // 04f: lload 2
      // 050: lxor
      // 051: invokedynamic s (IJ)I bsm=a/qc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: ixor
      // 057: istore 16
      // 059: aload 6
      // 05b: ifnonnull 3de
      // 05e: iload 15
      // 060: sipush 26696
      // 063: ldc2_w 4079066236560015179
      // 066: lload 2
      // 067: lxor
      // 068: invokedynamic s (IJ)I bsm=a/qc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: ixor
      // 06e: goto 07b
      // 071: ldc2_w -6776903646550050361
      // 074: lload 2
      // 075: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: athrow
      // 07b: istore 16
      // 07d: aload 6
      // 07f: ifnonnull 3de
      // 082: aload 1
      // 083: ldc2_w -6775315816563183531
      // 086: lload 2
      // 087: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: aload 6
      // 08e: aload 1
      // 08f: fconst_0
      // 090: fconst_0
      // 091: aload 0
      // 092: ldc2_w -6777157361375257089
      // 095: lload 2
      // 096: invokedynamic $ (Ljava/lang/Object;JJ)F bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: aload 0
      // 09c: ldc2_w -6773891106667160516
      // 09f: lload 2
      // 0a0: invokedynamic $ (Ljava/lang/Object;JJ)F bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: ldc2_w -6775163344956684493
      // 0a8: lload 2
      // 0a9: invokedynamic $ (Ljava/lang/Object;FFFFJJ)V bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: aload 1
      // 0af: aload 0
      // 0b0: getfield a/qc.DV La/S7;
      // 0b3: aload 0
      // 0b4: ldc2_w -6777157361375257089
      // 0b7: lload 2
      // 0b8: invokedynamic $ (Ljava/lang/Object;JJ)F bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: fload 7
      // 0bf: fsub
      // 0c0: fconst_2
      // 0c1: fdiv
      // 0c2: aload 0
      // 0c3: ldc2_w -6773891106667160516
      // 0c6: lload 2
      // 0c7: invokedynamic $ (Ljava/lang/Object;JJ)F bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: fload 7
      // 0ce: fsub
      // 0cf: fconst_2
      // 0d0: fdiv
      // 0d1: fload 7
      // 0d3: fload 7
      // 0d5: ldc2_w -6775665112714928368
      // 0d8: lload 2
      // 0d9: invokedynamic a (JJ)La/G4; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: ldc2_w -6773775176776947442
      // 0e1: lload 2
      // 0e2: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;FFFFLjava/lang/Object;JJ)V bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: aload 1
      // 0e8: ldc2_w -6773423673771975465
      // 0eb: lload 2
      // 0ec: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: ifnonnull 265
      // 0f4: goto 101
      // 0f7: ldc2_w -6776903646550050361
      // 0fa: lload 2
      // 0fb: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: aload 0
      // 102: getfield a/qc.DL La/Mk;
      // 105: ldc2_w -6775509734701907594
      // 108: lload 2
      // 109: invokedynamic $ (Ljava/lang/Object;JJ)F bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: fconst_0
      // 10f: fcmpl
      // 110: dup
      // 111: aload 6
      // 113: ifnull 15b
      // 116: goto 123
      // 119: ldc2_w -6776903646550050361
      // 11c: lload 2
      // 11d: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: athrow
      // 123: istore 15
      // 125: ifle 13f
      // 128: iload 15
      // 12a: sipush 11094
      // 12d: ldc2_w 408674654045092948
      // 130: lload 2
      // 131: lxor
      // 132: invokedynamic s (IJ)I bsm=a/qc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: ixor
      // 138: istore 16
      // 13a: aload 6
      // 13c: ifnonnull 3de
      // 13f: iload 15
      // 141: sipush 8864
      // 144: ldc2_w 6038762514851673510
      // 147: lload 2
      // 148: lxor
      // 149: invokedynamic s (IJ)I bsm=a/qc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: goto 15b
      // 151: ldc2_w -6776903646550050361
      // 154: lload 2
      // 155: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: athrow
      // 15b: ixor
      // 15c: istore 16
      // 15e: aload 6
      // 160: ifnonnull 3de
      // 163: fconst_1
      // 164: aload 0
      // 165: getfield a/qc.DL La/Mk;
      // 168: ldc2_w -6775509734701907594
      // 16b: lload 2
      // 16c: invokedynamic $ (Ljava/lang/Object;JJ)F bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: ldc 5.0
      // 173: fdiv
      // 174: fadd
      // 175: fstore 8
      // 177: aload 6
      // 179: aload 1
      // 17a: ldc2_w -6775315816563183531
      // 17d: lload 2
      // 17e: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: aload 1
      // 184: aload 0
      // 185: ldc2_w -6777157361375257089
      // 188: lload 2
      // 189: invokedynamic $ (Ljava/lang/Object;JJ)F bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: fconst_2
      // 18f: fdiv
      // 190: aload 0
      // 191: ldc2_w -6773891106667160516
      // 194: lload 2
      // 195: invokedynamic $ (Ljava/lang/Object;JJ)F bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: fconst_2
      // 19b: fdiv
      // 19c: ldc2_w -6777093061087274678
      // 19f: lload 2
      // 1a0: invokedynamic $ (Ljava/lang/Object;FFJJ)V bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: aload 1
      // 1a6: fconst_1
      // 1a7: fload 8
      // 1a9: fdiv
      // 1aa: fload 8
      // 1ac: fconst_1
      // 1ad: fadd
      // 1ae: fconst_2
      // 1af: fdiv
      // 1b0: ldc2_w -6774003523210224530
      // 1b3: lload 2
      // 1b4: invokedynamic $ (Ljava/lang/Object;FFJJ)V bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: aload 1
      // 1ba: aload 0
      // 1bb: ldc2_w -6777157361375257089
      // 1be: lload 2
      // 1bf: invokedynamic $ (Ljava/lang/Object;JJ)F bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: fneg
      // 1c5: fconst_2
      // 1c6: fdiv
      // 1c7: aload 0
      // 1c8: ldc2_w -6773891106667160516
      // 1cb: lload 2
      // 1cc: invokedynamic $ (Ljava/lang/Object;JJ)F bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: fneg
      // 1d2: fconst_2
      // 1d3: fdiv
      // 1d4: ldc2_w -6777093061087274678
      // 1d7: lload 2
      // 1d8: invokedynamic $ (Ljava/lang/Object;FFJJ)V bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: aload 1
      // 1de: aload 0
      // 1df: getfield a/qc.DV La/S7;
      // 1e2: fconst_0
      // 1e3: fconst_0
      // 1e4: aload 0
      // 1e5: ldc2_w -6777157361375257089
      // 1e8: lload 2
      // 1e9: invokedynamic $ (Ljava/lang/Object;JJ)F bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: aload 0
      // 1ef: ldc2_w -6773891106667160516
      // 1f2: lload 2
      // 1f3: invokedynamic $ (Ljava/lang/Object;JJ)F bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: aload 0
      // 1f9: ldc2_w -6773511420178949447
      // 1fc: lload 2
      // 1fd: invokedynamic $ (Ljava/lang/Object;JJ)La/EJ; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: ldc2_w -6777263168522183878
      // 205: lload 2
      // 206: invokedynamic $ (Ljava/lang/Object;JJ)La/G4; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: ldc2_w -6773775176776947442
      // 20e: lload 2
      // 20f: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;FFFFLjava/lang/Object;JJ)V bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: aload 1
      // 215: ldc2_w -6773423673771975465
      // 218: lload 2
      // 219: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e: ifnonnull 265
      // 221: aload 1
      // 222: aload 0
      // 223: getfield a/qc.DV La/S7;
      // 226: fconst_0
      // 227: fconst_0
      // 228: aload 0
      // 229: ldc2_w -6777157361375257089
      // 22c: lload 2
      // 22d: invokedynamic $ (Ljava/lang/Object;JJ)F bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: aload 0
      // 233: ldc2_w -6773891106667160516
      // 236: lload 2
      // 237: invokedynamic $ (Ljava/lang/Object;JJ)F bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: aload 0
      // 23d: ldc2_w -6773511420178949447
      // 240: lload 2
      // 241: invokedynamic $ (Ljava/lang/Object;JJ)La/EJ; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: ldc2_w -6777263168522183878
      // 249: lload 2
      // 24a: invokedynamic $ (Ljava/lang/Object;JJ)La/G4; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: ldc2_w -6773775176776947442
      // 252: lload 2
      // 253: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;FFFFLjava/lang/Object;JJ)V bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: goto 265
      // 25b: ldc2_w -6776903646550050361
      // 25e: lload 2
      // 25f: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: athrow
      // 265: aload 0
      // 266: getfield a/qc.DH La/Po;
      // 269: astore 8
      // 26b: aload 8
      // 26d: ifnonnull 27b
      // 270: return
      // 271: ldc2_w -6776903646550050361
      // 274: lload 2
      // 275: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: athrow
      // 27b: aload 0
      // 27c: ldc2_w -6777157361375257089
      // 27f: lload 2
      // 280: invokedynamic $ (Ljava/lang/Object;JJ)F bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 285: ldc 32.0
      // 287: fdiv
      // 288: fstore 9
      // 28a: aload 0
      // 28b: getfield a/qc.Di La/Mk;
      // 28e: ldc2_w -6775509734701907594
      // 291: lload 2
      // 292: invokedynamic $ (Ljava/lang/Object;JJ)F bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 297: fconst_0
      // 298: fconst_1
      // 299: invokestatic java/lang/Math.clamp (FFF)F
      // 29c: fstore 10
      // 29e: fload 10
      // 2a0: aload 6
      // 2a2: ifnull 310
      // 2a5: fconst_1
      // 2a6: fcmpg
      // 2a7: ifge 2fe
      // 2aa: goto 2b7
      // 2ad: ldc2_w -6776903646550050361
      // 2b0: lload 2
      // 2b1: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b6: athrow
      // 2b7: aload 0
      // 2b8: lload 4
      // 2ba: aload 1
      // 2bb: aload 8
      // 2bd: fload 10
      // 2bf: fload 9
      // 2c1: bipush 5
      // 2c2: anewarray 250
      // 2c5: dup_x1
      // 2c6: swap
      // 2c7: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2ca: bipush 4
      // 2cb: swap
      // 2cc: aastore
      // 2cd: dup_x1
      // 2ce: swap
      // 2cf: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2d2: bipush 3
      // 2d3: swap
      // 2d4: aastore
      // 2d5: dup_x1
      // 2d6: swap
      // 2d7: bipush 2
      // 2d8: swap
      // 2d9: aastore
      // 2da: dup_x1
      // 2db: swap
      // 2dc: bipush 1
      // 2dd: swap
      // 2de: aastore
      // 2df: dup_x2
      // 2e0: dup_x2
      // 2e1: pop
      // 2e2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2e5: bipush 0
      // 2e6: swap
      // 2e7: aastore
      // 2e8: ldc2_w -6774105239033072680
      // 2eb: lload 2
      // 2ec: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f1: goto 2fe
      // 2f4: ldc2_w -6776903646550050361
      // 2f7: lload 2
      // 2f8: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fd: athrow
      // 2fe: aload 0
      // 2ff: getfield a/qc.Dn La/Mk;
      // 302: ldc2_w -6775509734701907594
      // 305: lload 2
      // 306: invokedynamic $ (Ljava/lang/Object;JJ)F bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30b: fconst_0
      // 30c: fconst_1
      // 30d: invokestatic java/lang/Math.clamp (FFF)F
      // 310: fstore 11
      // 312: fload 11
      // 314: fconst_0
      // 315: fcmpl
      // 316: ifle 3b8
      // 319: aload 0
      // 31a: getfield a/qc.Dt La/Is;
      // 31d: astore 12
      // 31f: aload 6
      // 321: ifnull 361
      // 324: aload 12
      // 326: ifnonnull 367
      // 329: goto 336
      // 32c: ldc2_w -6776903646550050361
      // 32f: lload 2
      // 330: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 335: athrow
      // 336: aload 8
      // 338: ldc2_w -6774294883405371665
      // 33b: lload 2
      // 33c: invokedynamic a (JJ)La/od; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 341: ldc2_w 0.5
      // 344: ldc2_w -6775400839949211742
      // 347: lload 2
      // 348: invokedynamic $ (Ljava/lang/Object;DJJ)La/od; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34d: ldc2_w -6774396336386044008
      // 350: lload 2
      // 351: invokedynamic R (Ljava/lang/Object;JJ)La/Wi; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 356: ldc2_w -6775245462075600656
      // 359: lload 2
      // 35a: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35f: astore 12
      // 361: aload 0
      // 362: aload 12
      // 364: putfield a/qc.Dt La/Is;
      // 367: ldc 32.0
      // 369: fconst_1
      // 36a: fload 11
      // 36c: fsub
      // 36d: fmul
      // 36e: f2d
      // 36f: invokestatic java/lang/Math.floor (D)D
      // 372: d2f
      // 373: fstore 13
      // 375: ldc 32.0
      // 377: fload 11
      // 379: fmul
      // 37a: f2d
      // 37b: invokestatic java/lang/Math.ceil (D)D
      // 37e: d2f
      // 37f: fstore 14
      // 381: aload 1
      // 382: fconst_0
      // 383: fload 13
      // 385: aload 0
      // 386: ldc2_w -6773891106667160516
      // 389: lload 2
      // 38a: invokedynamic $ (Ljava/lang/Object;JJ)F bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38f: fmul
      // 390: ldc 32.0
      // 392: fdiv
      // 393: aload 0
      // 394: ldc2_w -6777157361375257089
      // 397: lload 2
      // 398: invokedynamic $ (Ljava/lang/Object;JJ)F bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39d: fload 14
      // 39f: aload 0
      // 3a0: ldc2_w -6773891106667160516
      // 3a3: lload 2
      // 3a4: invokedynamic $ (Ljava/lang/Object;JJ)F bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a9: fmul
      // 3aa: ldc 32.0
      // 3ac: fdiv
      // 3ad: aload 12
      // 3af: ldc2_w -6773584276264220316
      // 3b2: lload 2
      // 3b3: invokedynamic $ (Ljava/lang/Object;FFFFLjava/lang/Object;JJ)V bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b8: ldc2_w -6774438425312835444
      // 3bb: lload 2
      // 3bc: invokedynamic R (JJ)Z bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c1: ifne 3dd
      // 3c4: bipush 4
      // 3c5: newarray 10
      // 3c7: ldc2_w -6774137945363813355
      // 3ca: lload 2
      // 3cb: invokedynamic R (Ljava/lang/Object;JJ)V bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d0: goto 3dd
      // 3d3: ldc2_w -6776903646550050361
      // 3d6: lload 2
      // 3d7: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3dc: athrow
      // 3dd: return
      // 3de: iload 16
      // 3e0: iload 15
      // 3e2: ixor
      // 3e3: sipush 8864
      // 3e6: ldc2_w 6038762514851673510
      // 3e9: lload 2
      // 3ea: lxor
      // 3eb: invokedynamic s (IJ)I bsm=a/qc.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f0: ixor
      // 3f1: tableswitch 31 0 3 -464 -879 -654 -752
      // 410: aconst_null
      // 411: athrow
      // try (25 -> 28): 29 a/Pl
      // try (41 -> 50): 51 a/Pl
      // try (56 -> 109): 110 a/Pl
      // try (58 -> 124): 125 a/Pl
      // try (139 -> 147): 148 a/Pl
      // try (166 -> 268): 269 a/Pl
      // try (276 -> 279): 279 a/Pl
      // try (299 -> 305): 306 a/Pl
      // try (302 -> 350): 351 a/Pl
      // try (371 -> 375): 376 a/Pl
      // try (440 -> 449): 450 a/Pl
   }

   private void j(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 5
      // 00c: dup
      // 00d: bipush 3
      // 00e: aaload
      // 00f: checkcast java/lang/Float
      // 012: invokevirtual java/lang/Float.floatValue ()F
      // 015: fstore 6
      // 017: dup
      // 018: bipush 1
      // 019: aaload
      // 01a: checkcast a/KN
      // 01d: astore 7
      // 01f: dup
      // 020: bipush 2
      // 021: aaload
      // 022: checkcast a/Po
      // 025: astore 4
      // 027: dup
      // 028: bipush 0
      // 029: aaload
      // 02a: checkcast java/lang/Long
      // 02d: invokevirtual java/lang/Long.longValue ()J
      // 030: lstore 2
      // 031: pop
      // 032: getstatic a/qc.ab J
      // 035: lload 2
      // 036: lxor
      // 037: lstore 2
      // 038: ldc2_w 8782925307291246592
      // 03b: lload 2
      // 03c: invokedynamic R (JJ)[I bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: astore 8
      // 043: aload 8
      // 045: aload 0
      // 046: getfield a/qc.DQ La/Is;
      // 049: astore 9
      // 04b: ifnull 08b
      // 04e: aload 9
      // 050: ifnonnull 091
      // 053: goto 060
      // 056: ldc2_w 8786410347896201691
      // 059: lload 2
      // 05a: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: athrow
      // 060: aload 4
      // 062: ldc2_w 8784102959420954147
      // 065: lload 2
      // 066: invokedynamic a (JJ)La/od; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: ldc2_w 0.3
      // 06e: ldc2_w 8783412853367340990
      // 071: lload 2
      // 072: invokedynamic $ (Ljava/lang/Object;DJJ)La/od; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: ldc2_w 8782161994758117252
      // 07a: lload 2
      // 07b: invokedynamic R (Ljava/lang/Object;JJ)La/Wi; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: ldc2_w 8783564668868675820
      // 083: lload 2
      // 084: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: astore 9
      // 08b: aload 0
      // 08c: aload 9
      // 08e: putfield a/qc.DQ La/Is;
      // 091: fload 6
      // 093: ldc 3.0
      // 095: fdiv
      // 096: fconst_1
      // 097: fconst_1
      // 098: ldc2_w 8782628860953126787
      // 09b: lload 2
      // 09c: invokedynamic R (FFFJJ)La/od; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: astore 10
      // 0a3: aload 8
      // 0a5: aload 10
      // 0a7: ldc2_w 8783587213789433359
      // 0aa: lload 2
      // 0ab: invokedynamic $ (Ljava/lang/Object;JJ)I bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: istore 11
      // 0b2: aload 0
      // 0b3: getfield a/qc.Dx La/Is;
      // 0b6: astore 12
      // 0b8: ifnull 119
      // 0bb: aload 12
      // 0bd: lload 2
      // 0be: lconst_0
      // 0bf: lcmp
      // 0c0: ifle 111
      // 0c3: ifnull 0fb
      // 0c6: goto 0d3
      // 0c9: ldc2_w 8786410347896201691
      // 0cc: lload 2
      // 0cd: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: athrow
      // 0d3: aload 0
      // 0d4: aload 8
      // 0d6: ifnull 120
      // 0d9: goto 0e6
      // 0dc: ldc2_w 8786410347896201691
      // 0df: lload 2
      // 0e0: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: athrow
      // 0e6: getfield a/qc.Dl I
      // 0e9: iload 11
      // 0eb: if_icmpeq 11f
      // 0ee: goto 0fb
      // 0f1: ldc2_w 8786410347896201691
      // 0f4: lload 2
      // 0f5: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: athrow
      // 0fb: aload 4
      // 0fd: aload 10
      // 0ff: ldc2_w 8782161994758117252
      // 102: lload 2
      // 103: invokedynamic R (Ljava/lang/Object;JJ)La/Wi; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: ldc2_w 8783564668868675820
      // 10b: lload 2
      // 10c: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: astore 12
      // 113: aload 0
      // 114: aload 12
      // 116: putfield a/qc.Dx La/Is;
      // 119: aload 0
      // 11a: iload 11
      // 11c: putfield a/qc.Dl I
      // 11f: aload 0
      // 120: ldc2_w 8782668315351041056
      // 123: lload 2
      // 124: invokedynamic $ (Ljava/lang/Object;JJ)F bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: ldc 32.0
      // 12b: fdiv
      // 12c: fstore 13
      // 12e: aload 8
      // 130: aload 0
      // 131: getfield a/qc.DF La/Hp;
      // 134: ldc_w 1.4
      // 137: fload 5
      // 139: fmul
      // 13a: f2d
      // 13b: ldc2_w 8783230454167047784
      // 13e: lload 2
      // 13f: invokedynamic $ (Ljava/lang/Object;DJJ)La/G4; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: astore 14
      // 146: ldc_w 13.0
      // 149: fload 6
      // 14b: fmul
      // 14c: invokestatic java/lang/Math.round (F)I
      // 14f: i2f
      // 150: fstore 15
      // 152: aload 7
      // 154: ldc2_w 8783494303450441801
      // 157: lload 2
      // 158: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: aload 7
      // 15f: ldc_w 0.5
      // 162: ldc2_w 8786456609128551705
      // 165: lload 2
      // 166: invokedynamic $ (Ljava/lang/Object;FJJ)V bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: ifnull 1e8
      // 16e: aload 7
      // 170: lconst_1
      // 171: lload 2
      // 172: lcmp
      // 173: ifge 1df
      // 176: ldc 4.0
      // 178: fload 5
      // 17a: fmul
      // 17b: ldc 26.0
      // 17d: fload 13
      // 17f: fmul
      // 180: ldc 26.0
      // 182: fload 5
      // 184: fmul
      // 185: ldc 3.0
      // 187: fload 13
      // 189: fmul
      // 18a: aload 14
      // 18c: aload 9
      // 18e: ldc2_w 8782820407181846741
      // 191: lload 2
      // 192: invokedynamic $ (Ljava/lang/Object;FFFFLjava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: fload 15
      // 199: fconst_0
      // 19a: fcmpl
      // 19b: ifle 1dd
      // 19e: goto 1ab
      // 1a1: ldc2_w 8786410347896201691
      // 1a4: lload 2
      // 1a5: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: athrow
      // 1ab: aload 7
      // 1ad: ldc 4.0
      // 1af: fload 5
      // 1b1: fmul
      // 1b2: ldc 26.0
      // 1b4: fload 13
      // 1b6: fmul
      // 1b7: fconst_2
      // 1b8: fload 15
      // 1ba: fmul
      // 1bb: fload 5
      // 1bd: fmul
      // 1be: ldc 3.0
      // 1c0: fload 13
      // 1c2: fmul
      // 1c3: aload 14
      // 1c5: aload 12
      // 1c7: ldc2_w 8782820407181846741
      // 1ca: lload 2
      // 1cb: invokedynamic $ (Ljava/lang/Object;FFFFLjava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: goto 1dd
      // 1d3: ldc2_w 8786410347896201691
      // 1d6: lload 2
      // 1d7: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dc: athrow
      // 1dd: aload 7
      // 1df: ldc2_w 8783132730774209739
      // 1e2: lload 2
      // 1e3: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=a/qc.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: return
      // try (42 -> 45): 46 a/Pl
      // try (86 -> 93): 94 a/Pl
      // try (87 -> 101): 102 a/Pl
      // try (98 -> 109): 110 a/Pl
      // try (153 -> 189): 190 a/Pl
      // try (163 -> 214): 215 a/Pl
   }

   static {
      c();
      long var0 = ab ^ 131583380804671L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[6];
      int var5 = 0;
      String var6 = "5\u0005ôÒ\f}\u0006`\u0084Ãt^¼pÈã÷Ã\u0012AV¾\u008fý*íÿZÂªÂå";
      int var7 = "5\u0005ôÒ\f}\u0006`\u0084Ãt^¼pÈã÷Ã\u0012AV¾\u008fý*íÿZÂªÂå".length();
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
                     bb = var8;
                     db = new ConcurrentHashMap();
                     Dg = b<"s">(5259, var0 ^ 7700189693199850732L);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "Â\u0087kÂ\u009fÁÉõ»\\Eý¥cÏü";
                  var7 = "Â\u0087kÂ\u009fÁÉõ»\\Eý¥cÏü".length();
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

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 14067;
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
         throw new RuntimeException("a/qc", var15);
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
         throw new RuntimeException("a/qc" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 45;
         case 1 -> 41;
         case 2 -> 19;
         case 3 -> 18;
         case 4 -> 2;
         case 5 -> 32;
         case 6 -> 28;
         case 7 -> 10;
         case 8 -> 27;
         case 9 -> 24;
         case 10 -> 54;
         case 11 -> 22;
         case 12 -> 29;
         case 13 -> 53;
         case 14 -> 50;
         case 15 -> 39;
         case 16 -> 60;
         case 17 -> 11;
         case 18 -> 34;
         case 19 -> 25;
         case 20 -> 3;
         case 21 -> 38;
         case 22 -> 13;
         case 23 -> 31;
         case 24 -> 44;
         case 25 -> 16;
         case 26 -> 23;
         case 27 -> 62;
         case 28 -> 30;
         case 29 -> 33;
         case 30 -> 35;
         case 31 -> 37;
         case 32 -> 8;
         case 33 -> 47;
         case 34 -> 6;
         case 35 -> 7;
         case 36 -> 12;
         case 37 -> 52;
         case 38 -> 63;
         case 39 -> 48;
         case 40 -> 0;
         case 41 -> 4;
         case 42 -> 49;
         case 43 -> 59;
         case 44 -> 51;
         case 45 -> 26;
         case 46 -> 43;
         case 47 -> 58;
         case 48 -> 36;
         case 49 -> 55;
         case 50 -> 14;
         case 51 -> 20;
         case 52 -> 1;
         case 53 -> 5;
         case 54 -> 17;
         case 55 -> 61;
         case 56 -> 57;
         case 57 -> 42;
         case 58 -> 40;
         case 59 -> 15;
         case 60 -> 21;
         case 61 -> 46;
         case 62 -> 56;
         default -> 9;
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
      gb[0] = "y\n_e";
      gb[1] = "\u0006\u0010x]";
      gb[2] = "hi\u0018&";
      gb[3] = "Q\u0010\u00051";
      gb[4] = float.class;
      ib[4] = "java/lang/Float";
      gb[5] = "\u0006\u0014YI";
      gb[6] = void.class;
      ib[6] = "java/lang/Void";
      gb[7] = "\fjRm";
      gb[8] = "nG";
      gb[9] = "{!\u0016~";
      gb[10] = "\u00008\u001b\u0002";
      gb[11] = "wj/\u007f";
      gb[12] = "\u0018;\u0017P";
      gb[13] = "\\M";
      gb[14] = "zs@p";
      gb[15] = "Z \u00065";
      gb[16] = "W2sP";
      gb[17] = "\u001ai%Z\u001b\u0012oI.U\n]\u000eG%^\u000e\u0007z";
      gb[18] = "WX\u001c+";
      gb[19] = boolean.class;
      ib[19] = "java/lang/Boolean";
      gb[20] = double.class;
      ib[20] = "java/lang/Double";
      gb[21] = "\u001dNt9";
      gb[22] = int.class;
      ib[22] = "java/lang/Integer";
      gb[23] = "\u0012a(d";
      gb[24] = "K0!\n";
      gb[25] = "\u000b!6\u000eVp\u0000.'A7~\u000b%#\u001b";
      gb[26] = "*xkXLKz||A.V\u0010'yWL\u000bqd|M\\5,}fJ\u0013Wb{gA.";
      gb[27] = "W'6\u0004qr\u00144oV\u0000kig;\u0010>p\u00101i\u001ax\u0002V3(Vr{\u0000a\"\u0010\u0000";
      gb[28] = "6\t\u007fI#Vy\\ \u001fRD\u0006P K?C<\u0002~\\,<";
      gb[29] = "\u00027sB\u0007e\u001cglYe%nfhG\u0002g\u001e5c\u0019\n]RjkDX?\u001cljOe";
      gb[30] = "r\u001d\u0007U+y\"\u0019\u0010LIeHB\u0015Z+9)\u0001\u0010@;\u0007r\u0006\u0014Gwf1\u0003\u000eWI;(\u0019\t\u0018+u.\u0018\u0002%";
      gb[31] = "K:b!-\u001e\b);s\\6u\u007fz2>P\u0014<\u007f(.n";
      gb[32] = "nJCRx07Y\u0017^\u0019\u0004S\u0017MYf2/\u0017PV`^oFI_$<!@HT\u0019";
      gb[33] = "&w>VJ\u00188'!M(@J&%SO\u001a:u.\rG ";
      gb[34] = ";\u0007\\W-\u0011k\u0003KNO1\u0001XNX-Q`\u001bKB=o;\u001cOEq\u000ex\u0019UUOSa\u0003R\u001a-\u001dg\u0002Y'";
      gb[35] = "C\bv:\u0015\r\u0000\u001b/hd\u001f}\u001c,j\u001cF\u0017\bpiZ}A\u0017q4Y\u001f\u000f\u0011p?d";
      gb[36] = "R\u0014zKVSLDeP4\">EaNSQN\u0016j\u0010[k";
      gb[37] = "Z.+,< \u0019=r~M\u0011dk3?/n\u0005(6%?P^/2\"s1\u001d*(2Ml\u00040/}/\"\u00021$@";
      gb[38] = "[U/O!l\u0000\f ,\u0007W[U/O!l\u0000\f ";
      gb[39] = "A/=>.6\u0011z\"\u007fO+x %\",*C{|-Oi\u0006ny&?i\bt;O";
      gb[40] = "\u0005{\u001e`[\u0007U\u007f\ty9;?$\fo[G^g\tuKy\u0005`\rr\u0007\u0018Fe\u0017b9CAa\u0010.X\u0000D{\u0000\u0010\u0003\u0007@|Lq@\u0002Zlr+K\u0019CbL*Y\tZ\u001eNpX\u001b\u0002|\u0000vY\u0010?";
      gb[41] = ".6\u0007lx!w%S`\u0019=\u0013k\tgf#ok\u0014h`O";
      gb[42] = "H9\u001bq!\u0005\u0018=\fhC\u0003r`\u0017`!F\u0010.\u0011a*{";
      gb[43] = "-(\u0010;\b?n;Iiy\u0014\u0013g\u001fj\u0015>y(J5CO";
      gb[44] = "x`H'-Z;s\u0011u\\QF%P4>\u0014'fU..*";
      gb[45] = "\\$\u0006\f]n\u0007}\to{UV:\u0014\r\u00194\u0015?\u000e\u001d'o\u0012;\tQF,\u0017!\u0019o\u001d+\u0013&U\u000e^.\t6k_G8\u000f>P\u0004\u001e7l";
      gb[46] = "E'\u0013\f\u001b}\u0015#\u0004\u0015yY\u007fx\u0001\u0003\u001b=\u001e;\u0004\u0019\u000b\u0003E<\u0000\u001eGb\u00069\u001a\u000ey9\u0001=\u001dB\u0018z\u0004'\r|C}\u0000 A\u001d\u0000x\u001a0\u007fL\u001bm\u0012=E\u001eEz\u0001BD\u000e\u0019\u007f\u0003|E\u001c\tf\u007f~\u001f\u001d\u001b>\u001d0\u0019\u001c\u0010\u0003";
      gb[47] = "^j1z02\u000en&cR\bd>'mm#\\7mr\"L^q\"hl-\u001dt8xRv\u001ap?435\u001fj/\nh2\u001bmck+7\u0001}]0,3\u00061<s))\u0016\u000fmh<!\u001b5?6+2d3=k0q\u0006};j;L";
      gb[48] = "\u001b\u0015Q\te\u0011\u001e\nW\u0002X\u0002r\u0011\\\u00032\u000b\u001f\u001b@T:{I\t[\u0018$EH\u001bK\u0001X";
      gb[49] = "F:z&`q\u0016>m?\u0002U|cv7`2\u001e-p6k\u000f";
      gb[50] = "\u0015yo{HmE}xb*m/&}tH-NexnX\u0013\u0015b|i\u0014rVgfy*)Qca5KjTyq\u000b\u0010mP~=jShJn\u00037JrM!ayLsF\u001c";
      gb[51] = "|)\u0019SD\u001e'p\u00160[%\"xM\\T\u001a<)\u001e\b>";
      gb[52] = "\u0000y\u0019s'>\u0004u\u0012o@>o)\u001br>k\u0011<\n<<R_&\u001co?h\rx\u000b|@";
      gb[53] = "\u0011Z\u0016c(uC\u0004\u0001pW\u000f!\b\u001a`:0\u001bZDw)";
      gb[54] = "rA@{v|)\u0018O\u0018oG/H]f59:Y\u0013d\fw\"LNb7,{C-";
      gb[55] = "\r:01H\u001c\r?2(0,`z*1RL\u00019/+Br";
      gb[56] = "\u0007$\u0019WM\u0019\\}\u00164f\"\u0007$\u0019WM\u0019\\}\u0016";
      gb[57] = "9E\u0017Q\u001e8o\u0004GFbGVS\u000f_\r{i\u0005N\u000f\u001a";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = gb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(ib[var4], false, qc.class.getClassLoader());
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
            var12 = f(1807345774593971L, 0L);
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
            var23 = f(1807345774593971L, 0L);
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
            var23 = f(1807345774593971L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 206 && var8 != 226 && var8 != 'a' && var8 != 238) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)gb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == '$') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'R') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)gb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 206) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 226) {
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
         throw new RuntimeException("a/qc" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
