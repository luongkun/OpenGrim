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

public class RN {
   private static final float a = 90.0F;
   private static final CFO k;
   private static final long i;
   private static final CFO f;
   private static final CFO Z;
   private static final CFO H;
   private static final long K;
   private static final CFO N;
   private static final CFO B;
   private static final long o;
   private final ZE t;
   private final Le L;
   private final Le V;
   private final Le I;
   private final Le l;
   private final Le s;
   private @Nullable sh h;
   private @Nullable yR A;
   private @Nullable yR c;
   private @Nullable yR g;
   private @Nullable yR M;
   private long e;
   private long r;
   private long G;
   private long y;
   private static final long b = odd.cn(MethodHandles.lookup().lookupClass());
   private static final long[] d;
   private static final ConcurrentMap j;
   private static final Map m = new HashMap(13);
   private static final Object[] n = new Object[53];
   private static final String[] p = new String[53];

   public RN() {
      this(new ZE());
   }

   public RN(ZE param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/RN.b J
      // 03: ldc2_w 103774342541831
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: invokespecial java/lang/Object.<init> ()V
      // 0c: aload 0
      // 0d: sipush 15334
      // 10: ldc2_w 3665820111947568727
      // 13: lload 2
      // 14: lxor
      // 15: invokedynamic v (IJ)J bsm=a/RN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: putfield a/RN.e J
      // 1d: aload 0
      // 1e: sipush 15334
      // 21: ldc2_w 3665820111947568727
      // 24: lload 2
      // 25: lxor
      // 26: invokedynamic v (IJ)J bsm=a/RN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: putfield a/RN.r J
      // 2e: aload 0
      // 2f: sipush 861
      // 32: ldc2_w 7270199154901823214
      // 35: lload 2
      // 36: lxor
      // 37: invokedynamic v (IJ)J bsm=a/RN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: putfield a/RN.G J
      // 3f: aload 0
      // 40: sipush 15334
      // 43: ldc2_w 3665820111947568727
      // 46: lload 2
      // 47: lxor
      // 48: invokedynamic v (IJ)J bsm=a/RN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: putfield a/RN.y J
      // 50: aload 0
      // 51: aload 1
      // 52: putfield a/RN.t La/ZE;
      // 55: ldc2_w 487414868071773600
      // 58: lload 2
      // 59: invokedynamic Ö (JJ)I bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: aload 0
      // 5f: aload 1
      // 60: fconst_0
      // 61: ldc2_w 490101682797892808
      // 64: lload 2
      // 65: invokedynamic b (Ljava/lang/Object;FJJ)La/Le; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: putfield a/RN.L La/Le;
      // 6d: istore 4
      // 6f: aload 0
      // 70: aload 1
      // 71: fconst_0
      // 72: ldc2_w 486844949588918930
      // 75: lload 2
      // 76: invokedynamic b (Ljava/lang/Object;FJJ)La/Le; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: putfield a/RN.V La/Le;
      // 7e: aload 0
      // 7f: aload 1
      // 80: fconst_0
      // 81: ldc2_w 486914872814712199
      // 84: lload 2
      // 85: invokedynamic b (Ljava/lang/Object;FJJ)La/Le; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: putfield a/RN.I La/Le;
      // 8d: aload 0
      // 8e: aload 1
      // 8f: fconst_1
      // 90: ldc2_w 486914872814712199
      // 93: lload 2
      // 94: invokedynamic b (Ljava/lang/Object;FJJ)La/Le; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: putfield a/RN.l La/Le;
      // 9c: aload 0
      // 9d: aload 1
      // 9e: fconst_0
      // 9f: ldc2_w 486914872814712199
      // a2: lload 2
      // a3: invokedynamic b (Ljava/lang/Object;FJJ)La/Le; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: putfield a/RN.s La/Le;
      // ab: iload 4
      // ad: ifne e1
      // b0: ldc2_w 487497045063315953
      // b3: lload 2
      // b4: invokedynamic Ö (JJ)Z bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: ifeq d7
      // bc: goto c9
      // bf: ldc2_w 486597747217900533
      // c2: lload 2
      // c3: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c8: athrow
      // c9: bipush 0
      // ca: goto d8
      // cd: ldc2_w 486597747217900533
      // d0: lload 2
      // d1: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d6: athrow
      // d7: bipush 1
      // d8: ldc2_w 490221653745828022
      // db: lload 2
      // dc: invokedynamic Ö (ZJJ)V bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e1: return
      // try (48 -> 82): 83 a/Pl
      // try (78 -> 89): 89 a/Pl
   }

   public void z(Kb param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/RN.b J
      // 003: ldc2_w 119170213631916
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 40540554075079
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w -6671916551794601973
      // 014: lload 2
      // 015: invokedynamic Ö (JJ)I bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: istore 6
      // 01c: aload 0
      // 01d: iload 6
      // 01f: ifeq 066
      // 022: getfield a/RN.g La/yR;
      // 025: ifnull 065
      // 028: goto 035
      // 02b: ldc2_w -6671084418142108066
      // 02e: lload 2
      // 02f: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: athrow
      // 035: aload 1
      // 036: aload 0
      // 037: getfield a/RN.g La/yR;
      // 03a: ldc2_w -6670845200944641344
      // 03d: lload 2
      // 03e: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: ifne 065
      // 046: goto 053
      // 049: ldc2_w -6671084418142108066
      // 04c: lload 2
      // 04d: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: athrow
      // 053: aload 0
      // 054: aconst_null
      // 055: putfield a/RN.g La/yR;
      // 058: goto 065
      // 05b: ldc2_w -6671084418142108066
      // 05e: lload 2
      // 05f: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: athrow
      // 065: aload 0
      // 066: iload 6
      // 068: ifeq 0b8
      // 06b: getfield a/RN.c La/yR;
      // 06e: ifnull 0b7
      // 071: goto 07e
      // 074: ldc2_w -6671084418142108066
      // 077: lload 2
      // 078: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: athrow
      // 07e: aload 1
      // 07f: aload 0
      // 080: getfield a/RN.c La/yR;
      // 083: ldc2_w -6670845200944641344
      // 086: lload 2
      // 087: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: ifne 0b7
      // 08f: goto 09c
      // 092: ldc2_w -6671084418142108066
      // 095: lload 2
      // 096: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: aload 0
      // 09d: aload 1
      // 09e: ldc2_w -6672081959464267567
      // 0a1: lload 2
      // 0a2: invokedynamic b (Ljava/lang/Object;JJ)La/yR; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: putfield a/RN.c La/yR;
      // 0aa: goto 0b7
      // 0ad: ldc2_w -6671084418142108066
      // 0b0: lload 2
      // 0b1: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: aload 0
      // 0b8: iload 6
      // 0ba: ifeq 10a
      // 0bd: getfield a/RN.A La/yR;
      // 0c0: ifnull 109
      // 0c3: goto 0d0
      // 0c6: ldc2_w -6671084418142108066
      // 0c9: lload 2
      // 0ca: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: aload 1
      // 0d1: aload 0
      // 0d2: getfield a/RN.A La/yR;
      // 0d5: ldc2_w -6670845200944641344
      // 0d8: lload 2
      // 0d9: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: ifne 109
      // 0e1: goto 0ee
      // 0e4: ldc2_w -6671084418142108066
      // 0e7: lload 2
      // 0e8: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: aload 0
      // 0ef: aload 1
      // 0f0: ldc2_w -6672081959464267567
      // 0f3: lload 2
      // 0f4: invokedynamic b (Ljava/lang/Object;JJ)La/yR; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: putfield a/RN.A La/yR;
      // 0fc: goto 109
      // 0ff: ldc2_w -6671084418142108066
      // 102: lload 2
      // 103: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: athrow
      // 109: aload 0
      // 10a: aload 1
      // 10b: ldc2_w -6671627660734239147
      // 10e: lload 2
      // 10f: invokedynamic b (Ljava/lang/Object;JJ)La/sh; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: aload 1
      // 115: ldc2_w -6672081959464267567
      // 118: lload 2
      // 119: invokedynamic b (Ljava/lang/Object;JJ)La/yR; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: aload 1
      // 11f: ldc2_w -6672163166819869321
      // 122: lload 2
      // 123: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: aload 1
      // 129: ldc2_w -6671203611903056337
      // 12c: lload 2
      // 12d: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: lload 4
      // 134: dup2_x1
      // 135: pop2
      // 136: bipush 5
      // 137: anewarray 4
      // 13a: dup_x1
      // 13b: swap
      // 13c: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 13f: bipush 4
      // 140: swap
      // 141: aastore
      // 142: dup_x2
      // 143: dup_x2
      // 144: pop
      // 145: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 148: bipush 3
      // 149: swap
      // 14a: aastore
      // 14b: dup_x1
      // 14c: swap
      // 14d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 150: bipush 2
      // 151: swap
      // 152: aastore
      // 153: dup_x1
      // 154: swap
      // 155: bipush 1
      // 156: swap
      // 157: aastore
      // 158: dup_x1
      // 159: swap
      // 15a: bipush 0
      // 15b: swap
      // 15c: aastore
      // 15d: ldc2_w -6671689291913260450
      // 160: lload 2
      // 161: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: return
      // try (14 -> 19): 20 a/Pl
      // try (17 -> 31): 32 a/Pl
      // try (24 -> 39): 40 a/Pl
      // try (45 -> 49): 50 a/Pl
      // try (47 -> 61): 62 a/Pl
      // try (54 -> 72): 73 a/Pl
      // try (78 -> 82): 83 a/Pl
      // try (80 -> 94): 95 a/Pl
      // try (87 -> 105): 106 a/Pl
   }

   public boolean G() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/RN.b J
      // 03: ldc2_w 32567369206975
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -541585609219470568
      // 0b: lload 1
      // 0c: invokedynamic Ö (JJ)I bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: getfield a/RN.e J
      // 16: lconst_0
      // 17: lcmp
      // 18: iload 3
      // 19: ifeq 54
      // 1c: ifge 53
      // 1f: goto 2c
      // 22: ldc2_w -542404557095412403
      // 25: lload 1
      // 26: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: aload 0
      // 2d: getfield a/RN.r J
      // 30: lconst_0
      // 31: lcmp
      // 32: iload 3
      // 33: ifeq 54
      // 36: goto 43
      // 39: ldc2_w -542404557095412403
      // 3c: lload 1
      // 3d: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: iflt 57
      // 46: goto 53
      // 49: ldc2_w -542404557095412403
      // 4c: lload 1
      // 4d: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: bipush 1
      // 54: goto 58
      // 57: bipush 0
      // 58: ireturn
      // try (8 -> 15): 16 a/Pl
      // try (14 -> 26): 27 a/Pl
      // try (20 -> 32): 33 a/Pl
   }

   public long g() {
      return this.G;
   }

   public Ra J(float var1, float var2, float var3) {
      long var4 = b ^ 48439862817708L;
      float var6 = var3 * b<"b">(this, 533267632679329902L, var4);
      float var7 = var6 * (float)Math.max(0.0, Math.cos(Math.toRadians(b<"b">(this.L, 535090048101358679L, var4))));
      return new Ra(var1 + (var3 - var7) / 2.0F, var2 + (var3 - var6) / 2.0F, var7, var6);
   }

   void V(Object @Nullable [] param1) {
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
      // 004: checkcast java/lang/Boolean
      // 007: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast a/yR
      // 011: astore 7
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast a/sh
      // 019: astore 4
      // 01b: dup
      // 01c: bipush 3
      // 01d: aaload
      // 01e: checkcast java/lang/Long
      // 021: invokevirtual java/lang/Long.longValue ()J
      // 024: lstore 5
      // 026: dup
      // 027: bipush 4
      // 028: aaload
      // 029: checkcast java/lang/Boolean
      // 02c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 02f: istore 3
      // 030: pop
      // 031: getstatic a/RN.b J
      // 034: lload 5
      // 036: lxor
      // 037: lstore 5
      // 039: lload 5
      // 03b: dup2
      // 03c: ldc2_w 39585812112664
      // 03f: lxor
      // 040: lstore 8
      // 042: dup2
      // 043: ldc2_w 139938934050474
      // 046: lxor
      // 047: lstore 10
      // 049: dup2
      // 04a: ldc2_w 16246315932082
      // 04d: lxor
      // 04e: lstore 12
      // 050: dup2
      // 051: ldc2_w 34596128465245
      // 054: lxor
      // 055: lstore 14
      // 057: dup2
      // 058: ldc2_w 79292983369104
      // 05b: lxor
      // 05c: lstore 16
      // 05e: pop2
      // 05f: ldc2_w 5504418704482189056
      // 062: lload 5
      // 064: invokedynamic Ö (JJ)I bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: aload 0
      // 06a: getfield a/RN.t La/ZE;
      // 06d: ldc2_w 5504031415869905201
      // 070: lload 5
      // 072: invokedynamic b (Ljava/lang/Object;JJ)J bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: lstore 19
      // 079: istore 18
      // 07b: aload 0
      // 07c: getfield a/RN.y J
      // 07f: lconst_0
      // 080: lcmp
      // 081: iload 18
      // 083: ifeq 0d2
      // 086: iflt 0d1
      // 089: goto 097
      // 08c: ldc2_w 5503544473917450581
      // 08f: lload 5
      // 091: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: lload 19
      // 099: aload 0
      // 09a: getfield a/RN.y J
      // 09d: lsub
      // 09e: sipush 24449
      // 0a1: ldc2_w 6947156868683020435
      // 0a4: lload 5
      // 0a6: lxor
      // 0a7: invokedynamic v (IJ)J bsm=a/RN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: lcmp
      // 0ad: iload 18
      // 0af: ifeq 0d2
      // 0b2: goto 0c0
      // 0b5: ldc2_w 5503544473917450581
      // 0b8: lload 5
      // 0ba: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: athrow
      // 0c0: ifle 0d5
      // 0c3: goto 0d1
      // 0c6: ldc2_w 5503544473917450581
      // 0c9: lload 5
      // 0cb: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: athrow
      // 0d1: bipush 1
      // 0d2: goto 0d6
      // 0d5: bipush 0
      // 0d6: istore 21
      // 0d8: aload 0
      // 0d9: lload 19
      // 0db: putfield a/RN.y J
      // 0de: aload 4
      // 0e0: ifnull 104
      // 0e3: iload 3
      // 0e4: ifne 104
      // 0e7: goto 0f5
      // 0ea: ldc2_w 5503544473917450581
      // 0ed: lload 5
      // 0ef: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: fconst_1
      // 0f6: goto 105
      // 0f9: ldc2_w 5503544473917450581
      // 0fc: lload 5
      // 0fe: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: athrow
      // 104: fconst_0
      // 105: fstore 22
      // 107: lload 5
      // 109: lconst_0
      // 10a: lcmp
      // 10b: iflt 113
      // 10e: iload 18
      // 110: ifeq 1a6
      // 113: aload 4
      // 115: ifnull 161
      // 118: goto 126
      // 11b: ldc2_w 5503544473917450581
      // 11e: lload 5
      // 120: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: athrow
      // 126: aload 0
      // 127: iload 18
      // 129: ifeq 186
      // 12c: goto 13a
      // 12f: ldc2_w 5503544473917450581
      // 132: lload 5
      // 134: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: athrow
      // 13a: getfield a/RN.h La/sh;
      // 13d: ifnull 161
      // 140: goto 14e
      // 143: ldc2_w 5503544473917450581
      // 146: lload 5
      // 148: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: athrow
      // 14e: iload 21
      // 150: ifeq 1a7
      // 153: goto 161
      // 156: ldc2_w 5503544473917450581
      // 159: lload 5
      // 15b: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: athrow
      // 161: aload 0
      // 162: aload 4
      // 164: putfield a/RN.h La/sh;
      // 167: aload 0
      // 168: getfield a/RN.s La/Le;
      // 16b: fload 22
      // 16d: ldc2_w 5505437691979781269
      // 170: lload 5
      // 172: invokedynamic b (Ljava/lang/Object;FJJ)V bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: aload 0
      // 178: goto 186
      // 17b: ldc2_w 5503544473917450581
      // 17e: lload 5
      // 180: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: athrow
      // 186: lload 12
      // 188: aload 7
      // 18a: bipush 2
      // 18b: anewarray 4
      // 18e: dup_x1
      // 18f: swap
      // 190: bipush 1
      // 191: swap
      // 192: aastore
      // 193: dup_x2
      // 194: dup_x2
      // 195: pop
      // 196: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 199: bipush 0
      // 19a: swap
      // 19b: aastore
      // 19c: ldc2_w 5507010449116065382
      // 19f: lload 5
      // 1a1: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: return
      // 1a7: aload 0
      // 1a8: getfield a/RN.s La/Le;
      // 1ab: lconst_0
      // 1ac: lload 5
      // 1ae: lcmp
      // 1af: ifge 1ed
      // 1b2: iload 18
      // 1b4: ifeq 1ed
      // 1b7: fload 22
      // 1b9: getstatic a/RN.B La/CFO;
      // 1bc: ldc2_w 5504236347239788977
      // 1bf: lload 5
      // 1c1: invokedynamic b (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: aload 0
      // 1c7: getfield a/RN.g La/yR;
      // 1ca: ifnull 227
      // 1cd: goto 1db
      // 1d0: ldc2_w 5503544473917450581
      // 1d3: lload 5
      // 1d5: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: athrow
      // 1db: aload 0
      // 1dc: getfield a/RN.l La/Le;
      // 1df: goto 1ed
      // 1e2: ldc2_w 5503544473917450581
      // 1e5: lload 5
      // 1e7: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: athrow
      // 1ed: ldc2_w 5506871259252597336
      // 1f0: lload 5
      // 1f2: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: lload 5
      // 1f9: lconst_0
      // 1fa: lcmp
      // 1fb: ifle 237
      // 1fe: iload 18
      // 200: ifeq 237
      // 203: ifne 227
      // 206: goto 214
      // 209: ldc2_w 5503544473917450581
      // 20c: lload 5
      // 20e: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 213: athrow
      // 214: aload 0
      // 215: aconst_null
      // 216: putfield a/RN.g La/yR;
      // 219: goto 227
      // 21c: ldc2_w 5503544473917450581
      // 21f: lload 5
      // 221: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: athrow
      // 227: aload 4
      // 229: aload 0
      // 22a: getfield a/RN.h La/sh;
      // 22d: ldc2_w 5505612053037711975
      // 230: lload 5
      // 232: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: iload 18
      // 239: ifeq 2a6
      // 23c: ifne 286
      // 23f: goto 24d
      // 242: ldc2_w 5503544473917450581
      // 245: lload 5
      // 247: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: athrow
      // 24d: aload 0
      // 24e: aload 4
      // 250: putfield a/RN.h La/sh;
      // 253: aload 0
      // 254: lload 19
      // 256: lload 14
      // 258: bipush 2
      // 259: anewarray 4
      // 25c: dup_x2
      // 25d: dup_x2
      // 25e: pop
      // 25f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 262: bipush 1
      // 263: swap
      // 264: aastore
      // 265: dup_x2
      // 266: dup_x2
      // 267: pop
      // 268: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 26b: bipush 0
      // 26c: swap
      // 26d: aastore
      // 26e: ldc2_w 5503477538138333661
      // 271: lload 5
      // 273: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: goto 286
      // 27b: ldc2_w 5503544473917450581
      // 27e: lload 5
      // 280: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 285: athrow
      // 286: aload 0
      // 287: getfield a/RN.r J
      // 28a: lconst_0
      // 28b: lconst_1
      // 28c: lload 5
      // 28e: lcmp
      // 28f: ifge 30c
      // 292: iload 18
      // 294: ifeq 30c
      // 297: lcmp
      // 298: goto 2a6
      // 29b: ldc2_w 5503544473917450581
      // 29e: lload 5
      // 2a0: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a5: athrow
      // 2a6: iflt 2f9
      // 2a9: lload 19
      // 2ab: aload 0
      // 2ac: getfield a/RN.r J
      // 2af: lcmp
      // 2b0: iflt 440
      // 2b3: goto 2c1
      // 2b6: ldc2_w 5503544473917450581
      // 2b9: lload 5
      // 2bb: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c0: athrow
      // 2c1: aload 0
      // 2c2: lload 19
      // 2c4: lload 16
      // 2c6: bipush 2
      // 2c7: anewarray 4
      // 2ca: dup_x2
      // 2cb: dup_x2
      // 2cc: pop
      // 2cd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2d0: bipush 1
      // 2d1: swap
      // 2d2: aastore
      // 2d3: dup_x2
      // 2d4: dup_x2
      // 2d5: pop
      // 2d6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2d9: bipush 0
      // 2da: swap
      // 2db: aastore
      // 2dc: ldc2_w 5503796540047910452
      // 2df: lload 5
      // 2e1: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e6: iload 18
      // 2e8: ifne 440
      // 2eb: goto 2f9
      // 2ee: ldc2_w 5503544473917450581
      // 2f1: lload 5
      // 2f3: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f8: athrow
      // 2f9: aload 0
      // 2fa: getfield a/RN.e J
      // 2fd: lconst_0
      // 2fe: goto 30c
      // 301: ldc2_w 5503544473917450581
      // 304: lload 5
      // 306: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30b: athrow
      // 30c: lcmp
      // 30d: lconst_1
      // 30e: lload 5
      // 310: lcmp
      // 311: ifgt 40e
      // 314: iload 18
      // 316: ifeq 40e
      // 319: iflt 3f0
      // 31c: goto 32a
      // 31f: ldc2_w 5503544473917450581
      // 322: lload 5
      // 324: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 329: athrow
      // 32a: iload 2
      // 32b: iload 18
      // 32d: ifeq 3ae
      // 330: goto 33e
      // 333: ldc2_w 5503544473917450581
      // 336: lload 5
      // 338: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33d: athrow
      // 33e: ifeq 38a
      // 341: goto 34f
      // 344: ldc2_w 5503544473917450581
      // 347: lload 5
      // 349: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34e: athrow
      // 34f: aload 7
      // 351: aload 0
      // 352: getfield a/RN.M La/yR;
      // 355: ldc2_w 5503687171415053931
      // 358: lload 5
      // 35a: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35f: lconst_1
      // 360: lload 5
      // 362: lcmp
      // 363: ifgt 3ae
      // 366: iload 18
      // 368: ifeq 3ae
      // 36b: goto 379
      // 36e: ldc2_w 5503544473917450581
      // 371: lload 5
      // 373: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 378: athrow
      // 379: ifeq 3b1
      // 37c: goto 38a
      // 37f: ldc2_w 5503544473917450581
      // 382: lload 5
      // 384: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 389: athrow
      // 38a: lload 19
      // 38c: aload 0
      // 38d: getfield a/RN.e J
      // 390: lsub
      // 391: sipush 9968
      // 394: ldc2_w 3758704111977447904
      // 397: lload 5
      // 399: lxor
      // 39a: invokedynamic v (IJ)J bsm=a/RN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39f: lcmp
      // 3a0: goto 3ae
      // 3a3: ldc2_w 5503544473917450581
      // 3a6: lload 5
      // 3a8: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ad: athrow
      // 3ae: iflt 440
      // 3b1: aload 0
      // 3b2: aload 7
      // 3b4: lload 19
      // 3b6: lload 8
      // 3b8: bipush 3
      // 3b9: anewarray 4
      // 3bc: dup_x2
      // 3bd: dup_x2
      // 3be: pop
      // 3bf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3c2: bipush 2
      // 3c3: swap
      // 3c4: aastore
      // 3c5: dup_x2
      // 3c6: dup_x2
      // 3c7: pop
      // 3c8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3cb: bipush 1
      // 3cc: swap
      // 3cd: aastore
      // 3ce: dup_x1
      // 3cf: swap
      // 3d0: bipush 0
      // 3d1: swap
      // 3d2: aastore
      // 3d3: ldc2_w 5507154251137641823
      // 3d6: lload 5
      // 3d8: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3dd: iload 18
      // 3df: ifne 440
      // 3e2: goto 3f0
      // 3e5: ldc2_w 5503544473917450581
      // 3e8: lload 5
      // 3ea: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ef: athrow
      // 3f0: aload 7
      // 3f2: aload 0
      // 3f3: getfield a/RN.A La/yR;
      // 3f6: ldc2_w 5503687171415053931
      // 3f9: lload 5
      // 3fb: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 400: goto 40e
      // 403: ldc2_w 5503544473917450581
      // 406: lload 5
      // 408: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40d: athrow
      // 40e: ifne 440
      // 411: aload 0
      // 412: aload 7
      // 414: lload 10
      // 416: bipush 2
      // 417: anewarray 4
      // 41a: dup_x2
      // 41b: dup_x2
      // 41c: pop
      // 41d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 420: bipush 1
      // 421: swap
      // 422: aastore
      // 423: dup_x1
      // 424: swap
      // 425: bipush 0
      // 426: swap
      // 427: aastore
      // 428: ldc2_w 5503645236485816955
      // 42b: lload 5
      // 42d: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 432: goto 440
      // 435: ldc2_w 5503544473917450581
      // 438: lload 5
      // 43a: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43f: athrow
      // 440: return
      // try (66 -> 73): 74 a/Pl
      // try (72 -> 90): 91 a/Pl
      // try (78 -> 96): 97 a/Pl
      // try (105 -> 112): 113 a/Pl
      // try (110 -> 119): 119 a/Pl
      // try (129 -> 133): 134 a/Pl
      // try (131 -> 141): 142 a/Pl
      // try (138 -> 148): 149 a/Pl
      // try (146 -> 155): 156 a/Pl
      // try (153 -> 170): 171 a/Pl
      // try (195 -> 211): 212 a/Pl
      // try (203 -> 218): 219 a/Pl
      // try (223 -> 233): 234 a/Pl
      // try (232 -> 241): 242 a/Pl
      // try (252 -> 255): 256 a/Pl
      // try (254 -> 285): 286 a/Pl
      // try (290 -> 300): 301 a/Pl
      // try (305 -> 311): 312 a/Pl
      // try (306 -> 340): 341 a/Pl
      // try (316 -> 348): 349 a/Pl
      // try (353 -> 361): 362 a/Pl
      // try (360 -> 369): 370 a/Pl
      // try (366 -> 375): 376 a/Pl
      // try (374 -> 392): 393 a/Pl
      // try (380 -> 398): 399 a/Pl
      // try (397 -> 413): 414 a/Pl
      // try (418 -> 449): 450 a/Pl
      // try (419 -> 460): 461 a/Pl
      // try (465 -> 486): 487 a/Pl
   }

   public @Nullable yR J() {
      return this.A;
   }

   public @Nullable yR e() {
      return this.g;
   }

   public double n() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/RN.b J
      // 03: ldc2_w 20710713278151
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -3887629537579770828
      // 0b: lload 1
      // 0c: invokedynamic Ö (JJ)I bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifne 38
      // 17: getfield a/RN.g La/yR;
      // 1a: ifnull 4d
      // 1d: goto 2a
      // 20: ldc2_w -3890843285936509131
      // 23: lload 1
      // 24: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w -3890843285936509131
      // 31: lload 1
      // 32: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: getfield a/RN.l La/Le;
      // 3b: ldc2_w -3889356047470014148
      // 3e: lload 1
      // 3f: invokedynamic b (Ljava/lang/Object;JJ)F bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: f2d
      // 45: dconst_0
      // 46: dconst_1
      // 47: invokestatic java/lang/Math.clamp (DDD)D
      // 4a: goto 4e
      // 4d: dconst_1
      // 4e: dreturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 20 a/Pl
   }

   public double L() {
      long var1 = b ^ 65813931580004L;
      return b<"b">(this.V, -5862259250121788001L, var1) * b<"b">(this, -5859574799570630234L, var1);
   }

   public double B() {
      long var1 = b ^ 124721308375107L;
      return Math.clamp(b<"b">(this.I, -1404462341835884616L, var1), 0.0, 1.0);
   }

   public double p() {
      long var1 = b ^ 88580736754438L;
      long var3 = var1 ^ 109393761173368L;
      return 1.0 - 0.28 * b<"b">(this, new Object[]{var3}, -2898444136954943401L, var1);
   }

   public float P() {
      long var1 = b ^ 15517635739351L;
      long var3 = var1 ^ 68111943672489L;
      return (float)(1.0 - 0.07999999999999996 * b<"b">(this, new Object[]{var3}, -8496050707343870586L, var1));
   }

   public static boolean h(float var0) {
      long var1 = b ^ 89148443034338L;
      int var3 = b<"Ö">(8513679375298463045L, var1);

      try {
         float var5;
         int var10000 = (var5 = var0 - 0.01F) == 0.0F ? 0 : (var5 < 0.0F ? -1 : 1);
         if (var3 == 0) {
            return (boolean)var10000;
         }

         if (var10000 >= 0) {
            return true;
         }
      } catch (Pl var4) {
         throw b<"Ö">(var4, 8513405726737617680L, var1);
      }

      return false;
   }

   double x(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      return b<"b">(this.L, -5750472357269198072L, var2);
   }

   double j(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      return b<"b">(this.V, -794831201745145918L, var2);
   }

   double r(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      return Math.clamp(b<"b">(this.s, 6661727872218548041L, var2), 0.0, 1.0);
   }

   private void I(Object[] param1) {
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
      // 00a: lstore 4
      // 00c: pop
      // 00d: getstatic a/RN.b J
      // 010: lload 4
      // 012: lxor
      // 013: lstore 4
      // 015: ldc2_w 1869746558973143697
      // 018: lload 4
      // 01a: invokedynamic Ö (JJ)I bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f: istore 6
      // 021: aload 0
      // 022: aload 0
      // 023: iload 6
      // 025: ifeq 051
      // 028: getfield a/RN.r J
      // 02b: lconst_0
      // 02c: lcmp
      // 02d: iflt 050
      // 030: goto 03e
      // 033: ldc2_w 1869477325823720644
      // 036: lload 4
      // 038: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: athrow
      // 03e: aload 0
      // 03f: getfield a/RN.c La/yR;
      // 042: goto 054
      // 045: ldc2_w 1869477325823720644
      // 048: lload 4
      // 04a: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: athrow
      // 050: aload 0
      // 051: getfield a/RN.A La/yR;
      // 054: putfield a/RN.M La/yR;
      // 057: lload 4
      // 059: lconst_1
      // 05a: lcmp
      // 05b: iflt 063
      // 05e: iload 6
      // 060: ifeq 12c
      // 063: aload 0
      // 064: lload 4
      // 066: lconst_0
      // 067: lcmp
      // 068: ifle 110
      // 06b: getfield a/RN.r J
      // 06e: lconst_0
      // 06f: lcmp
      // 070: iflt 100
      // 073: goto 081
      // 076: ldc2_w 1869477325823720644
      // 079: lload 4
      // 07b: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: athrow
      // 081: aload 0
      // 082: iload 6
      // 084: ifeq 12d
      // 087: goto 095
      // 08a: ldc2_w 1869477325823720644
      // 08d: lload 4
      // 08f: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: getfield a/RN.L La/Le;
      // 098: lload 4
      // 09a: lconst_1
      // 09b: lcmp
      // 09c: iflt 113
      // 09f: ldc2_w 1871103071079924429
      // 0a2: lload 4
      // 0a4: invokedynamic b (Ljava/lang/Object;JJ)F bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: fconst_1
      // 0aa: fcmpl
      // 0ab: ifle 100
      // 0ae: goto 0bc
      // 0b1: ldc2_w 1869477325823720644
      // 0b4: lload 4
      // 0b6: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: athrow
      // 0bc: getstatic a/RN.H La/CFO;
      // 0bf: astore 7
      // 0c1: lconst_0
      // 0c2: lload 4
      // 0c4: lcmp
      // 0c5: ifgt 15f
      // 0c8: iload 6
      // 0ca: aload 0
      // 0cb: getfield a/RN.L La/Le;
      // 0ce: fconst_0
      // 0cf: aload 7
      // 0d1: ldc2_w 1870061439494005792
      // 0d4: lload 4
      // 0d6: invokedynamic b (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: aload 0
      // 0dc: getfield a/RN.V La/Le;
      // 0df: fconst_0
      // 0e0: aload 7
      // 0e2: ldc2_w 1870061439494005792
      // 0e5: lload 4
      // 0e7: invokedynamic b (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: aload 0
      // 0ed: getfield a/RN.I La/Le;
      // 0f0: fconst_0
      // 0f1: aload 7
      // 0f3: ldc2_w 1870061439494005792
      // 0f6: lload 4
      // 0f8: invokedynamic b (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: ifne 13b
      // 100: aload 0
      // 101: getfield a/RN.L La/Le;
      // 104: fconst_0
      // 105: ldc2_w 1870697376620413188
      // 108: lload 4
      // 10a: invokedynamic b (Ljava/lang/Object;FJJ)V bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: aload 0
      // 110: getfield a/RN.V La/Le;
      // 113: fconst_0
      // 114: ldc2_w 1870697376620413188
      // 117: lload 4
      // 119: invokedynamic b (Ljava/lang/Object;FJJ)V bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: goto 12c
      // 121: ldc2_w 1869477325823720644
      // 124: lload 4
      // 126: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: athrow
      // 12c: aload 0
      // 12d: getfield a/RN.I La/Le;
      // 130: fconst_0
      // 131: ldc2_w 1870697376620413188
      // 134: lload 4
      // 136: invokedynamic b (Ljava/lang/Object;FJJ)V bsm=a/RN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: aload 0
      // 13c: sipush 15334
      // 13f: ldc2_w 3665809509318461798
      // 142: lload 4
      // 144: lxor
      // 145: invokedynamic v (IJ)J bsm=a/RN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: putfield a/RN.r J
      // 14d: aload 0
      // 14e: aconst_null
      // 14f: putfield a/RN.c La/yR;
      // 152: aload 0
      // 153: aload 1
      // 154: bipush 0
      // 155: aaload
      // 156: checkcast java/lang/Long
      // 159: invokevirtual java/lang/Long.longValue ()J
      // 15c: putfield a/RN.e J
      // 15f: return
      // try (16 -> 24): 25 a/Pl
      // try (20 -> 32): 32 a/Pl
      // try (38 -> 54): 55 a/Pl
      // try (45 -> 62): 63 a/Pl
      // try (59 -> 78): 79 a/Pl
      // try (89 -> 124): 125 a/Pl
   }

   private void g(Object[] var1) {
      long var5 = (Long)var1[2];
      long var3 = (Long)var1[1];
      var5 = b ^ var5;
      this.e = a<"v">(15334, 3665834595172699427L ^ var5);
      this.M = null;
      this.c = (yR)var1[0];
      this.g = null;
      this.r = var3 + a<"v">(9295, 7087537261859361422L ^ var5);
      b<"b">(this.L, 90.0F, k, 6752850289424097381L, var5);
      b<"b">(this.V, 6.0F, k, 6752850289424097381L, var5);
      b<"b">(this.I, 0.15F, k, 6752850289424097381L, var5);
   }

   private void Y(Object[] var1) {
      long var4 = (Long)var1[1];
      var4 = b ^ var4;
      this.r = a<"v">(15334, 3665865471628211627L ^ var4);
      this.A = this.c;
      this.c = null;
      b<"b">(this.L, 90.0F, -1928848850636833335L, var4);
      b<"b">(this.V, 12.0F, -1928848850636833335L, var4);
      b<"b">(this.L, 0.0F, f, -1927930337948870419L, var4);
      b<"b">(this.I, 0.0F, f, -1927930337948870419L, var4);
      b<"b">(this.V, 0.0F, Z, -1927930337948870419L, var4);
      this.G = (Long)var1[0];
   }

   private void S(Object[] var1) {
      long var3 = (Long)var1[1];
      var3 = b ^ var3;
      this.g = this.A;
      this.A = (yR)var1[0];
      b<"b">(this.l, 0.0F, -720174157526864141L, var3);
      b<"b">(this.l, 1.0F, N, -719262257074877481L, var3);
   }

   private void q(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      this.A = (yR)var1[1];
      this.c = null;
      this.g = null;
      this.M = null;
      this.e = a<"v">(15334, 3665793629382537609L ^ var2);
      this.r = a<"v">(15334, 3665793629382537609L ^ var2);
      b<"b">(this.L, 0.0F, 6996655295726778859L, var2);
      b<"b">(this.V, 0.0F, 6996655295726778859L, var2);
      b<"b">(this.I, 0.0F, 6996655295726778859L, var2);
      b<"b">(this.l, 1.0F, 6996655295726778859L, var2);
   }

   static {
      long var11 = b ^ 46760264390255L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[8];
      int var3 = 0;
      String var4 = "l¬\u0001:\u001fÃ¨Þ\u001db±Ý\u000eVHåÜ¶\u0087\u0087\u0096À\u001aõÅ¥6_}5k\u0089\u00190\u008d\u001eÇ\u0099\r\fëKÀÜ\u009bfk\u0014";
      int var5 = "l¬\u0001:\u001fÃ¨Þ\u001db±Ý\u000eVHåÜ¶\u0087\u0087\u0096À\u001aõÅ¥6_}5k\u0089\u00190\u008d\u001eÇ\u0099\r\fëKÀÜ\u009bfk\u0014".length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var14 = var6;
         var10001 = var3++;
         long var17 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var8 = var17;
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
            long var21 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var2 >= var5) {
                     d = var6;
                     j = new ConcurrentHashMap();
                     K = a<"v">(1367, var11 ^ 6456203360813091979L);
                     o = a<"v">(25807, var11 ^ 496494785036021009L);
                     i = a<"v">(30892, var11 ^ 724306916818973043L);
                     k = b<"Ö">(0.18, 1.0, 2498113554344273534L, var11);
                     f = b<"Ö">(0.23, 1.0, 2498113554344273534L, var11);
                     Z = b<"Ö">(0.42, 1.0, 2498113554344273534L, var11);
                     H = b<"Ö">(0.08, 1.0, 2498113554344273534L, var11);
                     N = b<"Ö">(0.27, 1.0, 2498113554344273534L, var11);
                     B = b<"Ö">(0.2, 1.0, 2498113554344273534L, var11);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "\u008d\u0012³êî·Þ\u0019j\u001d\u00152ý×Wn";
                  var5 = "\u008d\u0012³êî·Þ\u0019j\u001d\u00152ý×Wn".length();
                  var2 = 0;
            }

            byte var16 = var2;
            var2 += 8;
            var7 = var4.substring(var16, var2).getBytes("ISO-8859-1");
            var14 = var6;
            var10001 = var3++;
            var17 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static long a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11135;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = j.get(var14);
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
      Object[] var9 = (Object[])m.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            m.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/RN", var15);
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
      var10000 = j.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/RN" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (p[var4] != null) {
         return var4;
      }

      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 63;
         case 1 -> 5;
         case 2 -> 9;
         case 3 -> 39;
         case 4 -> 46;
         case 5 -> 6;
         case 6 -> 61;
         case 7 -> 0;
         case 8 -> 58;
         case 9 -> 36;
         case 10 -> 56;
         case 11 -> 59;
         case 12 -> 62;
         case 13 -> 17;
         case 14 -> 38;
         case 15 -> 33;
         case 16 -> 14;
         case 17 -> 3;
         case 18 -> 35;
         case 19 -> 13;
         case 20 -> 15;
         case 21 -> 40;
         case 22 -> 16;
         case 23 -> 57;
         case 24 -> 21;
         case 25 -> 10;
         case 26 -> 8;
         case 27 -> 30;
         case 28 -> 25;
         case 29 -> 26;
         case 30 -> 45;
         case 31 -> 44;
         case 32 -> 27;
         case 33 -> 20;
         case 34 -> 42;
         case 35 -> 50;
         case 36 -> 47;
         case 37 -> 55;
         case 38 -> 19;
         case 39 -> 22;
         case 40 -> 54;
         case 41 -> 34;
         case 42 -> 4;
         case 43 -> 32;
         case 44 -> 28;
         case 45 -> 31;
         case 46 -> 11;
         case 47 -> 48;
         case 48 -> 37;
         case 49 -> 23;
         case 50 -> 7;
         case 51 -> 2;
         case 52 -> 12;
         case 53 -> 18;
         case 54 -> 52;
         case 55 -> 43;
         case 56 -> 60;
         case 57 -> 41;
         case 58 -> 24;
         case 59 -> 29;
         case 60 -> 51;
         case 61 -> 53;
         case 62 -> 49;
         default -> 1;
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

      p[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      n[0] = "\u0018\u0010\u001c\u0010";
      n[1] = float.class;
      p[1] = "java/lang/Float";
      n[2] = " \\{R";
      n[3] = "I8)^";
      n[4] = boolean.class;
      p[4] = "java/lang/Boolean";
      n[5] = void.class;
      p[5] = "java/lang/Void";
      n[6] = "JU|<";
      n[7] = int.class;
      p[7] = "java/lang/Integer";
      n[8] = "?\u0006c\u007f";
      n[9] = "\u000e\u0006wu";
      n[10] = "N#Bx";
      n[11] = "UX.d\u0011M x%k\u0000\u0002Av.`\u0004X5";
      n[12] = "eJ0\u000f";
      n[13] = "P\u001fK";
      n[14] = "h\u00127\u00068k\u001d2<\t)$|<7\u0002-~\b";
      n[15] = ";tX?(tNTS09;/ZX;=a[";
      n[16] = "\u001enOB\bTkNDM\u0019\u001b\n@OF\u001dA~";
      n[17] = "Zf!|\u0018g/F*s\t(NH!x\rr:";
      n[18] = long.class;
      p[18] = "java/lang/Long";
      n[19] = "\u001e]kl\u001eTk}`c\u000f\u001b\nskh\u000bA~";
      n[20] = "\bEV4F|\u0003JG{'r\bAC!";
      n[21] = "b:\u000e=Q";
      n[22] = double.class;
      p[22] = "java/lang/Double";
      n[23] = "iK\n\r_\u001a\u001ck\u0001\u0002NU}e\n\tJ\u000f\t";
      n[24] = "Qthw!F\u0014w>yJSl~ld%U\u0001,cz!<Wsyxt\f\fw3}J";
      n[25] = "$\u001d\u001aj\u007fA!\u0006\u001b\u0013q}{U\u0016taL'\u0000\u001ca\u001eD%T\u001b/ \u0007?X\u001a\u0013";
      n[26] = "l\u007f\u0014\u0003\u007f.)|B\r\u0014\fQ#N\u0003s+`\u007f\u001b\tfT";
      n[27] = "lx\u0005o[Y2h\nig\u0010V#\u0011\u007f^\u00164sC*\u001ehmz\u0003uYX6~Ipg";
      n[28] = "a\u0005=\u001bh\u0005\"\u001f1\u001aTxXYe\u0013mE:\t7F-;";
      n[29] = "z\u007f\rv|Fy~@z\u001ffF:\u0000+tMzk\u0002k!\"";
      n[30] = "B&C\u0005M\u0005\u0007%\u0015\u000b&\u0006\u007f,G\u0016I\u0016\u0012~H\bM\u007fD!R\n\u0018O\u001f%\u0018\u000f&";
      n[31] = "\u0011la2,\u000e\u0012m,>O\u0011-/89v\u0014O\u007fjl6j";
      n[32] = "-^Aw![{\u0018J*SgC\tL`6_;\\_}>'-\u0006V~+_x\u0015KvSIz\u000bAi/\u001f<\u0000\u001c\u001b";
      n[33] = ";\n<U2O8\u000bqYQs\u0007M7]-V:MuMk+";
      n[34] = "\u00175g l\u001dI%h&Pe-ns0iRO>!e),";
      n[35] = "e\u0006\u000b\u000e?5f\u0007F\u0002\\\u001fYC\u0006S7>e\u0012\u0004\u0013bQ";
      n[36] = " \u001a\u007f3]he\u0019)=6L\u001d\u0010{ Y{pBt>]\u0012&\u001dn<\b\"}\u0019$96";
      n[37] = "\u000e[\u00012yt\u000b@\u0000KxH\u0003X\u00013yw\u0010\u0018\u0018%\u0018";
      n[38] = "#=MVk\b`'AWWM\u001acL[0I+?\u0019Q%6+kAW7M+g\u000e\nW\rx!\u001c\ngV|k\u00194";
      n[39] = "$b+\u0007\u0004f'cf\u000bgH\u0018*~\u000f\u0002;q~'X]\u0002";
      n[40] = "ARx\u0005yW\u0004Q.\u000b\u0012||X|\u0016}D\u0011\ns\by-GUi\n,\u001d\u001cQ#\u000f\u0012";
      n[41] = "gAR\nRFg\u0003BL/\u0016!\u0007R\u0012T{5ECN\u0010\t$\u001eY\u001b/@1\u0010\u0002\bM\u0010cEBv";
      n[42] = "\u0005|\fk/\u0018\u0000g\r\u00125$Z4\u0000u1\u0015\u0006a\n`N\u001d\u00045\r.p^\u001e9\f\u0012";
      n[43] = "\u0015cys\u0002\b\u0010xx\n\u000e4J+um\u001c\u0005\u0016~\u007fxc\r\u0014*x6]N\u000e&y\n";
      n[44] = "\u000eJc;W}KI55<F3@g(Sn^\u0012h6W\u0007\bMr4\u00027SI81<";
      n[45] = "\fK<x:z\u000fJqtY~0\bes``RX7& \u001e";
      n[46] = ";ZJ&{~~Y\u001c(\u0010_\u0006PN5\u007fmk\u0002A+{\u0004=][).4fY\u0011,\u0010";
      n[47] = "1\u001es\u000f+Nt\u001d%\u0001@]\fEa\u001cy\u0005rKb\r/42\u0003eYqJ<\u0000t\u000f@";
      n[48] = "8S\u0010^D\u0010;R]R'\u001f\u0004\u0014\u001bV[\t9\u0014YF\u001dt?BJ\u0006Y\u0016o\u0010\u001fF'";
      n[49] = "qI3X#R2S?Y\u001f-H\u00172Ux\u0013yKg_mlsLyZ!\\(H3_\u001f";
      n[50] = "i\u0012E+T4=K\u0012tm0 \nE*\u0016]4HTvR/%\u0013N#mf0\u001d\u00150\u000f6bHUN";
      n[51] = "0*\u007f\b\u000eyu))\u0006ey\r {\u001b\nj`rt\u0005\u000e\u0003c.n\u0002\u001d{6=s\ne";
      n[52] = "\u0007r+7\u0005\u0004Dh'69v>,*:^E\u000fp\u007f0K:";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = n[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(p[var4], false, RN.class.getClassLoader());
            n[var4] = var5;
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
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = p[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            n[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  n[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1443546750243146L, 0L);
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
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = p[var4];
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
            n[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1443546750243146L, 0L);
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
                  n[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1443546750243146L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 223 && var8 != 225 && var8 != 'i' && var8 != 192) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)n[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'b') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 214) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)n[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 223) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 225) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'i') {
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
         throw new RuntimeException("a/RN" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
