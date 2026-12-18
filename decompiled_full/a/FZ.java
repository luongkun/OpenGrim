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
import java.util.Iterator;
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

public class FZ {
   private static final int w;
   private static final int J;
   private static final int T;
   private static final OW v;
   private final String X;
   private final NV x;
   private volatile long F;
   private final float h;
   private final float D;
   private final float m;
   private final @Nullable OW[] W;
   private final ConcurrentHashMap<Integer, OW> b;
   private final ConcurrentHashMap<Long, Float> M;
   private final jd r;
   private final jd g;
   private static final long a = odd.Is(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final Object[] i = new Object[12];
   private static final String[] j = new String[12];

   public FZ(String param1, NV param2, long param3, float[] param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/FZ.a J
      // 03: ldc2_w 23304905553704
      // 06: lxor
      // 07: lstore 6
      // 09: aload 0
      // 0a: invokespecial java/lang/Object.<init> ()V
      // 0d: aload 0
      // 0e: sipush 355
      // 11: ldc2_w 502691044777704258
      // 14: lload 6
      // 16: lxor
      // 17: invokedynamic b (IJ)I bsm=a/FZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c: anewarray 65
      // 1f: putfield a/FZ.W [La/OW;
      // 22: ldc2_w -2458829230802879153
      // 25: lload 6
      // 27: invokedynamic ÿ (JJ)Ljava/lang/String; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: aload 0
      // 2d: new java/util/concurrent/ConcurrentHashMap
      // 30: dup
      // 31: invokespecial java/util/concurrent/ConcurrentHashMap.<init> ()V
      // 34: putfield a/FZ.b Ljava/util/concurrent/ConcurrentHashMap;
      // 37: aload 0
      // 38: new java/util/concurrent/ConcurrentHashMap
      // 3b: dup
      // 3c: invokespecial java/util/concurrent/ConcurrentHashMap.<init> ()V
      // 3f: putfield a/FZ.M Ljava/util/concurrent/ConcurrentHashMap;
      // 42: aload 0
      // 43: new a/jd
      // 46: dup
      // 47: invokespecial a/jd.<init> ()V
      // 4a: putfield a/FZ.r La/jd;
      // 4d: aload 0
      // 4e: new a/jd
      // 51: dup
      // 52: invokespecial a/jd.<init> ()V
      // 55: putfield a/FZ.g La/jd;
      // 58: aload 0
      // 59: aload 1
      // 5a: putfield a/FZ.X Ljava/lang/String;
      // 5d: aload 0
      // 5e: aload 2
      // 5f: putfield a/FZ.x La/NV;
      // 62: aload 0
      // 63: lload 3
      // 64: putfield a/FZ.F J
      // 67: aload 0
      // 68: aload 5
      // 6a: bipush 0
      // 6b: faload
      // 6c: putfield a/FZ.h F
      // 6f: aload 0
      // 70: aload 5
      // 72: bipush 1
      // 73: faload
      // 74: putfield a/FZ.D F
      // 77: aload 0
      // 78: aload 5
      // 7a: bipush 2
      // 7b: faload
      // 7c: putfield a/FZ.m F
      // 7f: astore 8
      // 81: aload 8
      // 83: ifnull bb
      // 86: ldc2_w -2458805979628337992
      // 89: lload 6
      // 8b: invokedynamic ÿ (JJ)Z bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: ifeq b0
      // 93: goto a1
      // 96: ldc2_w -2458946513646207949
      // 99: lload 6
      // 9b: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: athrow
      // a1: bipush 0
      // a2: goto b1
      // a5: ldc2_w -2458946513646207949
      // a8: lload 6
      // aa: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: athrow
      // b0: bipush 1
      // b1: ldc2_w -2458711751447552932
      // b4: lload 6
      // b6: invokedynamic ÿ (ZJJ)V bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: return
      // try (62 -> 68): 69 a/Pl
      // try (64 -> 75): 75 a/Pl
   }

   public String Y() {
      return this.X;
   }

   public void v(long var1) {
      this.F = var1;
      Gp.w(new Object[0]);
   }

   public float F() {
      return this.h;
   }

   public @Nullable OW H(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/FZ.a J
      // 003: ldc2_w 96708742341127
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -3976897199358105504
      // 00b: lload 2
      // 00c: invokedynamic ÿ (JJ)Ljava/lang/String; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: iload 1
      // 014: aload 4
      // 016: ifnonnull 02a
      // 019: iflt 05d
      // 01c: goto 029
      // 01f: ldc2_w -3976867679867197156
      // 022: lload 2
      // 023: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: athrow
      // 029: iload 1
      // 02a: aload 4
      // 02c: ifnonnull 05a
      // 02f: sipush 355
      // 032: ldc2_w 502617625891221101
      // 035: lload 2
      // 036: lxor
      // 037: invokedynamic b (IJ)I bsm=a/FZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: if_icmpge 05d
      // 03f: goto 04c
      // 042: ldc2_w -3976867679867197156
      // 045: lload 2
      // 046: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: athrow
      // 04c: bipush 1
      // 04d: goto 05a
      // 050: ldc2_w -3976867679867197156
      // 053: lload 2
      // 054: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: goto 05e
      // 05d: bipush 0
      // 05e: istore 5
      // 060: iload 5
      // 062: ifeq 078
      // 065: aload 0
      // 066: getfield a/FZ.W [La/OW;
      // 069: iload 1
      // 06a: aaload
      // 06b: goto 086
      // 06e: ldc2_w -3976867679867197156
      // 071: lload 2
      // 072: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: aload 0
      // 079: getfield a/FZ.b Ljava/util/concurrent/ConcurrentHashMap;
      // 07c: iload 1
      // 07d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 080: invokevirtual java/util/concurrent/ConcurrentHashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 083: checkcast a/OW
      // 086: astore 6
      // 088: aload 6
      // 08a: aload 4
      // 08c: ifnonnull 0a1
      // 08f: ifnull 0b8
      // 092: goto 09f
      // 095: ldc2_w -3976867679867197156
      // 098: lload 2
      // 099: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: athrow
      // 09f: aload 6
      // 0a1: getstatic a/FZ.v La/OW;
      // 0a4: if_acmpne 0b5
      // 0a7: aconst_null
      // 0a8: goto 0b7
      // 0ab: ldc2_w -3976867679867197156
      // 0ae: lload 2
      // 0af: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: aload 6
      // 0b7: areturn
      // 0b8: sipush 27345
      // 0bb: ldc2_w 5706814498333410780
      // 0be: lload 2
      // 0bf: lxor
      // 0c0: invokedynamic b (IJ)I bsm=a/FZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: newarray 6
      // 0c7: astore 7
      // 0c9: aload 0
      // 0ca: getfield a/FZ.x La/NV;
      // 0cd: aload 0
      // 0ce: getfield a/FZ.F J
      // 0d1: iload 1
      // 0d2: aload 7
      // 0d4: invokeinterface a/NV.E (JI[F)La/CE7; 5
      // 0d9: astore 8
      // 0db: aload 8
      // 0dd: aload 4
      // 0df: ifnonnull 103
      // 0e2: getstatic a/CE7.P La/CE7;
      // 0e5: if_acmpne 101
      // 0e8: goto 0f5
      // 0eb: ldc2_w -3976867679867197156
      // 0ee: lload 2
      // 0ef: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: aconst_null
      // 0f6: areturn
      // 0f7: ldc2_w -3976867679867197156
      // 0fa: lload 2
      // 0fb: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: aload 8
      // 103: getstatic a/CE7.a La/CE7;
      // 106: if_acmpne 119
      // 109: getstatic a/FZ.v La/OW;
      // 10c: goto 122
      // 10f: ldc2_w -3976867679867197156
      // 112: lload 2
      // 113: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: athrow
      // 119: new a/OW
      // 11c: dup
      // 11d: aload 7
      // 11f: invokespecial a/OW.<init> ([F)V
      // 122: astore 9
      // 124: iload 5
      // 126: aload 4
      // 128: ifnonnull 17b
      // 12b: ifeq 155
      // 12e: goto 13b
      // 131: ldc2_w -3976867679867197156
      // 134: lload 2
      // 135: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: athrow
      // 13b: aload 0
      // 13c: getfield a/FZ.W [La/OW;
      // 13f: iload 1
      // 140: aload 9
      // 142: aastore
      // 143: aload 4
      // 145: ifnull 1ad
      // 148: goto 155
      // 14b: ldc2_w -3976867679867197156
      // 14e: lload 2
      // 14f: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: athrow
      // 155: aload 0
      // 156: aload 4
      // 158: ifnonnull 1ac
      // 15b: goto 168
      // 15e: ldc2_w -3976867679867197156
      // 161: lload 2
      // 162: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: athrow
      // 168: getfield a/FZ.b Ljava/util/concurrent/ConcurrentHashMap;
      // 16b: invokevirtual java/util/concurrent/ConcurrentHashMap.size ()I
      // 16e: goto 17b
      // 171: ldc2_w -3976867679867197156
      // 174: lload 2
      // 175: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: athrow
      // 17b: sipush 11190
      // 17e: ldc2_w 6534100732217427134
      // 181: lload 2
      // 182: lxor
      // 183: invokedynamic b (IJ)I bsm=a/FZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: if_icmplt 19f
      // 18b: aload 0
      // 18c: getfield a/FZ.b Ljava/util/concurrent/ConcurrentHashMap;
      // 18f: invokevirtual java/util/concurrent/ConcurrentHashMap.clear ()V
      // 192: goto 19f
      // 195: ldc2_w -3976867679867197156
      // 198: lload 2
      // 199: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: athrow
      // 19f: aload 0
      // 1a0: getfield a/FZ.b Ljava/util/concurrent/ConcurrentHashMap;
      // 1a3: iload 1
      // 1a4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1a7: aload 9
      // 1a9: invokevirtual java/util/concurrent/ConcurrentHashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 1ac: pop
      // 1ad: aload 9
      // 1af: getstatic a/FZ.v La/OW;
      // 1b2: if_acmpne 1c3
      // 1b5: aconst_null
      // 1b6: goto 1c5
      // 1b9: ldc2_w -3976867679867197156
      // 1bc: lload 2
      // 1bd: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: athrow
      // 1c3: aload 9
      // 1c5: areturn
      // try (8 -> 12): 13 a/Pl
      // try (18 -> 26): 27 a/Pl
      // try (20 -> 32): 33 a/Pl
      // try (40 -> 47): 47 a/Pl
      // try (58 -> 62): 63 a/Pl
      // try (68 -> 72): 72 a/Pl
      // try (93 -> 98): 99 a/Pl
      // try (96 -> 105): 105 a/Pl
      // try (110 -> 114): 114 a/Pl
      // try (123 -> 127): 128 a/Pl
      // try (126 -> 139): 140 a/Pl
      // try (132 -> 147): 148 a/Pl
      // try (144 -> 154): 155 a/Pl
      // try (159 -> 168): 169 a/Pl
      // try (180 -> 185): 185 a/Pl
   }

   public float f(int param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/FZ.a J
      // 03: ldc2_w 56757003094808
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 2436550182666125695
      // 0b: lload 3
      // 0c: invokedynamic ÿ (JJ)Ljava/lang/String; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: iload 1
      // 12: i2l
      // 13: sipush 734
      // 16: ldc2_w 6441069267590202570
      // 19: lload 3
      // 1a: lxor
      // 1b: invokedynamic b (IJ)I bsm=a/FZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: lshl
      // 21: iload 2
      // 22: i2l
      // 23: getstatic a/FZ.f J
      // 26: land
      // 27: lor
      // 28: lstore 6
      // 2a: astore 5
      // 2c: aload 0
      // 2d: getfield a/FZ.M Ljava/util/concurrent/ConcurrentHashMap;
      // 30: lload 6
      // 32: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 35: invokevirtual java/util/concurrent/ConcurrentHashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 38: checkcast java/lang/Float
      // 3b: astore 8
      // 3d: aload 8
      // 3f: aload 5
      // 41: ifnonnull 73
      // 44: ifnull 64
      // 47: goto 54
      // 4a: ldc2_w 2436508422811762691
      // 4d: lload 3
      // 4e: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: aload 8
      // 56: invokevirtual java/lang/Float.floatValue ()F
      // 59: freturn
      // 5a: ldc2_w 2436508422811762691
      // 5d: lload 3
      // 5e: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: aload 0
      // 65: getfield a/FZ.x La/NV;
      // 68: aload 0
      // 69: getfield a/FZ.F J
      // 6c: iload 1
      // 6d: iload 2
      // 6e: invokeinterface a/NV.L (JII)Ljava/lang/Float; 5
      // 73: astore 9
      // 75: aload 9
      // 77: ifnonnull 86
      // 7a: fconst_0
      // 7b: freturn
      // 7c: ldc2_w 2436508422811762691
      // 7f: lload 3
      // 80: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: aload 0
      // 87: aload 5
      // 89: ifnonnull d1
      // 8c: getfield a/FZ.M Ljava/util/concurrent/ConcurrentHashMap;
      // 8f: invokevirtual java/util/concurrent/ConcurrentHashMap.size ()I
      // 92: sipush 355
      // 95: ldc2_w 502657663660803954
      // 98: lload 3
      // 99: lxor
      // 9a: invokedynamic b (IJ)I bsm=a/FZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: if_icmplt c3
      // a2: goto af
      // a5: ldc2_w 2436508422811762691
      // a8: lload 3
      // a9: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: athrow
      // af: aload 0
      // b0: getfield a/FZ.M Ljava/util/concurrent/ConcurrentHashMap;
      // b3: invokevirtual java/util/concurrent/ConcurrentHashMap.clear ()V
      // b6: goto c3
      // b9: ldc2_w 2436508422811762691
      // bc: lload 3
      // bd: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2: athrow
      // c3: aload 0
      // c4: getfield a/FZ.M Ljava/util/concurrent/ConcurrentHashMap;
      // c7: lload 6
      // c9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // cc: aload 9
      // ce: invokevirtual java/util/concurrent/ConcurrentHashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // d1: pop
      // d2: aload 9
      // d4: invokevirtual java/lang/Float.floatValue ()F
      // d7: freturn
      // try (29 -> 33): 34 a/Pl
      // try (32 -> 41): 41 a/Pl
      // try (53 -> 57): 57 a/Pl
      // try (61 -> 72): 73 a/Pl
      // try (64 -> 80): 81 a/Pl
   }

   public float q(String var1, float var2) {
      long var3 = a ^ 32105120973994L;
      long var5 = var3 ^ 16250755742238L;
      int var10004 = var1.length();
      Object[] var10007 = new Object[]{null, null, null, null, var2};
      var10007[3] = var10004;
      var10007[2] = var5;
      var10007[1] = 0;
      var10007[0] = var1;
      return this.y(var10007);
   }

   private float M(Object[] var1) {
      long var4 = (Long)var1[0];
      float var2 = (Float)var1[2];
      int[] var3 = (int[])var1[1];
      var4 = a ^ var4;
      long var6 = var4 ^ 23133351242007L;
      int var10004 = var3.length;
      Object[] var10007 = new Object[]{null, null, null, null, var2};
      var10007[3] = var10004;
      var10007[2] = var6;
      var10007[1] = 0;
      var10007[0] = var3;
      return this.l(var10007);
   }

   private float y(Object[] var1) {
      long var3 = (Long)var1[2];
      float var7 = (Float)var1[4];
      var3 = a ^ var3;
      long var8 = var3 ^ 9741299684329L;
      int[] var10 = ((String)var1[0]).substring((Integer)var1[1], (Integer)var1[3]).codePoints().toArray();
      int var10004 = var10.length;
      Object[] var10007 = new Object[]{null, null, null, null, var7};
      var10007[3] = var10004;
      var10007[2] = var8;
      var10007[1] = 0;
      var10007[0] = var10;
      return this.l(var10007);
   }

   private float l(Object[] var1) {
      float var4 = (Float)var1[4];
      long var5 = (Long)var1[2];
      int var3 = (Integer)var1[3];
      int[] var2 = (int[])var1[0];
      int var7 = (Integer)var1[1];
      var5 = a ^ var5;
      long var8 = var5 ^ 30808331334561L;
      String var10 = b<"ÿ">(546472453767718714L, var5);

      int[] var15;
      label29: {
         label28: {
            label27: {
               try {
                  var10000 = var7;
                  if (var10 != null) {
                     break label27;
                  }

                  if (var7 != 0) {
                     break label28;
                  }
               } catch (Pl var13) {
                  throw b<"ÿ">(var13, 546377247332197958L, var5);
               }

               var10000 = var3;
            }

            try {
               if (var10000 == var2.length) {
                  var15 = var2;
                  break label29;
               }
            } catch (Pl var12) {
               throw b<"ÿ">(var12, 546377247332197958L, var5);
            }
         }

         var15 = Arrays.copyOfRange(var2, var7, var3);
      }

      int[] var11 = var15;
      Object[] var10007 = new Object[]{null, null, null, null, -1};
      var10007[3] = var8;
      var10007[2] = 0.0F;
      var10007[1] = var4;
      var10007[0] = var11;
      return this.t(var10007).ju();
   }

   private float P(Object[] param1) {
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
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Float
      // 011: invokevirtual java/lang/Float.floatValue ()F
      // 014: fstore 5
      // 016: dup
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast java/lang/String
      // 01c: astore 2
      // 01d: pop
      // 01e: getstatic a/FZ.a J
      // 021: lload 3
      // 022: lxor
      // 023: lstore 3
      // 024: lload 3
      // 025: dup2
      // 026: ldc2_w 124639366239343
      // 029: lxor
      // 02a: lstore 6
      // 02c: pop2
      // 02d: fconst_0
      // 02e: fstore 9
      // 030: bipush 0
      // 031: istore 10
      // 033: ldc2_w 4617047558874669244
      // 036: lload 3
      // 037: invokedynamic ÿ (JJ)Ljava/lang/String; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: bipush 0
      // 03d: istore 11
      // 03f: getstatic a/Gp.k La/FZ;
      // 042: astore 12
      // 044: astore 8
      // 046: bipush 0
      // 047: istore 13
      // 049: iload 13
      // 04b: aload 2
      // 04c: invokevirtual java/lang/String.length ()I
      // 04f: if_icmpge 210
      // 052: aload 2
      // 053: iload 13
      // 055: invokevirtual java/lang/String.charAt (I)C
      // 058: lconst_0
      // 059: lload 3
      // 05a: lcmp
      // 05b: ifgt 218
      // 05e: aload 8
      // 060: ifnonnull 218
      // 063: istore 14
      // 065: aload 8
      // 067: lconst_1
      // 068: lload 3
      // 069: lcmp
      // 06a: ifge 20d
      // 06d: ifnonnull 20b
      // 070: iload 14
      // 072: sipush 10147
      // 075: ldc2_w 8592511532477612153
      // 078: lload 3
      // 079: lxor
      // 07a: invokedynamic b (IJ)I bsm=a/FZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: if_icmpne 208
      // 082: goto 08f
      // 085: ldc2_w 4617146957188833728
      // 088: lload 3
      // 089: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: iload 13
      // 091: bipush 1
      // 092: ldc2_w -7098724411578681927
      // 095: lload 3
      // 096: lcmp
      // 097: ifgt 0e4
      // 09a: aload 8
      // 09c: ifnonnull 0e4
      // 09f: goto 0ac
      // 0a2: ldc2_w 4617146957188833728
      // 0a5: lload 3
      // 0a6: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: athrow
      // 0ac: iadd
      // 0ad: aload 2
      // 0ae: invokevirtual java/lang/String.length ()I
      // 0b1: if_icmpge 208
      // 0b4: goto 0c1
      // 0b7: ldc2_w 4617146957188833728
      // 0ba: lload 3
      // 0bb: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: athrow
      // 0c1: iload 13
      // 0c3: aload 8
      // 0c5: ifnonnull 154
      // 0c8: goto 0d5
      // 0cb: ldc2_w 4617146957188833728
      // 0ce: lload 3
      // 0cf: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: iload 10
      // 0d7: goto 0e4
      // 0da: ldc2_w 4617146957188833728
      // 0dd: lload 3
      // 0de: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: if_icmple 148
      // 0e7: iload 11
      // 0e9: ifeq 108
      // 0ec: goto 0f9
      // 0ef: ldc2_w 4617146957188833728
      // 0f2: lload 3
      // 0f3: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: athrow
      // 0f9: aload 12
      // 0fb: goto 109
      // 0fe: ldc2_w 4617146957188833728
      // 101: lload 3
      // 102: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: aload 0
      // 109: astore 15
      // 10b: fload 9
      // 10d: aload 15
      // 10f: aload 2
      // 110: iload 10
      // 112: lload 6
      // 114: iload 13
      // 116: fload 5
      // 118: bipush 5
      // 119: anewarray 4
      // 11c: dup_x1
      // 11d: swap
      // 11e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 121: bipush 4
      // 122: swap
      // 123: aastore
      // 124: dup_x1
      // 125: swap
      // 126: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 129: bipush 3
      // 12a: swap
      // 12b: aastore
      // 12c: dup_x2
      // 12d: dup_x2
      // 12e: pop
      // 12f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 132: bipush 2
      // 133: swap
      // 134: aastore
      // 135: dup_x1
      // 136: swap
      // 137: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 13a: bipush 1
      // 13b: swap
      // 13c: aastore
      // 13d: dup_x1
      // 13e: swap
      // 13f: bipush 0
      // 140: swap
      // 141: aastore
      // 142: invokevirtual a/FZ.y ([Ljava/lang/Object;)F
      // 145: fadd
      // 146: fstore 9
      // 148: aload 2
      // 149: iinc 13 1
      // 14c: iload 13
      // 14e: invokevirtual java/lang/String.charAt (I)C
      // 151: invokestatic java/lang/Character.toLowerCase (C)C
      // 154: istore 15
      // 156: lconst_1
      // 157: lload 3
      // 158: lcmp
      // 159: ifgt 1c3
      // 15c: iload 15
      // 15e: aload 8
      // 160: ifnonnull 1c1
      // 163: invokestatic a/Kf.n (C)Z
      // 166: lconst_0
      // 167: lload 3
      // 168: lcmp
      // 169: ifgt 1b4
      // 16c: ifne 1b3
      // 16f: goto 17c
      // 172: ldc2_w 4617146957188833728
      // 175: lload 3
      // 176: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: athrow
      // 17c: iload 15
      // 17e: lconst_1
      // 17f: lload 3
      // 180: lcmp
      // 181: ifge 1d7
      // 184: aload 8
      // 186: ifnonnull 1d7
      // 189: goto 196
      // 18c: ldc2_w 4617146957188833728
      // 18f: lload 3
      // 190: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: athrow
      // 196: sipush 32455
      // 199: ldc2_w 3611859250065070364
      // 19c: lload 3
      // 19d: lxor
      // 19e: invokedynamic b (IJ)I bsm=a/FZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: if_icmpne 1c8
      // 1a6: goto 1b3
      // 1a9: ldc2_w 4617146957188833728
      // 1ac: lload 3
      // 1ad: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: athrow
      // 1b3: bipush 0
      // 1b4: goto 1c1
      // 1b7: ldc2_w 4617146957188833728
      // 1ba: lload 3
      // 1bb: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: athrow
      // 1c1: istore 11
      // 1c3: aload 8
      // 1c5: ifnull 202
      // 1c8: iload 15
      // 1ca: goto 1d7
      // 1cd: ldc2_w 4617146957188833728
      // 1d0: lload 3
      // 1d1: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: athrow
      // 1d7: aload 8
      // 1d9: ifnonnull 206
      // 1dc: sipush 3087
      // 1df: lload 3
      // 1e0: lconst_1
      // 1e1: lcmp
      // 1e2: iflt 205
      // 1e5: ldc2_w 2740376135869410268
      // 1e8: lload 3
      // 1e9: lxor
      // 1ea: invokedynamic b (IJ)I bsm=a/FZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: if_icmpne 202
      // 1f2: goto 1ff
      // 1f5: ldc2_w 4617146957188833728
      // 1f8: lload 3
      // 1f9: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: athrow
      // 1ff: bipush 1
      // 200: istore 11
      // 202: iload 13
      // 204: bipush 1
      // 205: iadd
      // 206: istore 10
      // 208: iinc 13 1
      // 20b: aload 8
      // 20d: ifnull 049
      // 210: lconst_0
      // 211: lload 3
      // 212: lcmp
      // 213: ifgt 258
      // 216: iload 10
      // 218: aload 8
      // 21a: lload 3
      // 21b: lconst_0
      // 21c: lcmp
      // 21d: ifle 224
      // 220: ifnonnull 246
      // 223: aload 2
      // 224: invokevirtual java/lang/String.length ()I
      // 227: if_icmpge 29c
      // 22a: goto 237
      // 22d: ldc2_w 4617146957188833728
      // 230: lload 3
      // 231: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: athrow
      // 237: iload 11
      // 239: goto 246
      // 23c: ldc2_w 4617146957188833728
      // 23f: lload 3
      // 240: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 245: athrow
      // 246: ifeq 258
      // 249: aload 12
      // 24b: goto 259
      // 24e: ldc2_w 4617146957188833728
      // 251: lload 3
      // 252: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 257: athrow
      // 258: aload 0
      // 259: astore 13
      // 25b: fload 9
      // 25d: aload 13
      // 25f: aload 2
      // 260: iload 10
      // 262: aload 2
      // 263: invokevirtual java/lang/String.length ()I
      // 266: lload 6
      // 268: dup2_x1
      // 269: pop2
      // 26a: fload 5
      // 26c: bipush 5
      // 26d: anewarray 4
      // 270: dup_x1
      // 271: swap
      // 272: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 275: bipush 4
      // 276: swap
      // 277: aastore
      // 278: dup_x1
      // 279: swap
      // 27a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 27d: bipush 3
      // 27e: swap
      // 27f: aastore
      // 280: dup_x2
      // 281: dup_x2
      // 282: pop
      // 283: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 286: bipush 2
      // 287: swap
      // 288: aastore
      // 289: dup_x1
      // 28a: swap
      // 28b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 28e: bipush 1
      // 28f: swap
      // 290: aastore
      // 291: dup_x1
      // 292: swap
      // 293: bipush 0
      // 294: swap
      // 295: aastore
      // 296: invokevirtual a/FZ.y ([Ljava/lang/Object;)F
      // 299: fadd
      // 29a: fstore 9
      // 29c: fload 9
      // 29e: freturn
      // try (57 -> 70): 71 a/Pl
      // try (63 -> 83): 84 a/Pl
      // try (75 -> 92): 93 a/Pl
      // try (88 -> 100): 101 a/Pl
      // try (97 -> 106): 107 a/Pl
      // try (111 -> 114): 115 a/Pl
      // try (112 -> 121): 121 a/Pl
      // try (179 -> 188): 189 a/Pl
      // try (182 -> 200): 201 a/Pl
      // try (193 -> 211): 212 a/Pl
      // try (205 -> 217): 218 a/Pl
      // try (223 -> 226): 227 a/Pl
      // try (231 -> 243): 244 a/Pl
      // try (262 -> 271): 272 a/Pl
      // try (268 -> 277): 278 a/Pl
      // try (282 -> 285): 285 a/Pl
   }

   private float w(Object[] param1) {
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
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast [I
      // 012: astore 3
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: checkcast java/lang/Float
      // 019: invokevirtual java/lang/Float.floatValue ()F
      // 01c: fstore 2
      // 01d: pop
      // 01e: getstatic a/FZ.a J
      // 021: lload 4
      // 023: lxor
      // 024: lstore 4
      // 026: lload 4
      // 028: dup2
      // 029: ldc2_w 82902489610146
      // 02c: lxor
      // 02d: lstore 6
      // 02f: pop2
      // 030: fconst_0
      // 031: fstore 9
      // 033: ldc2_w -7278562248467219886
      // 036: lload 4
      // 038: invokedynamic ÿ (JJ)Ljava/lang/String; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: bipush 0
      // 03e: istore 10
      // 040: bipush 0
      // 041: istore 11
      // 043: getstatic a/Gp.k La/FZ;
      // 046: astore 12
      // 048: astore 8
      // 04a: bipush 0
      // 04b: istore 13
      // 04d: iload 13
      // 04f: aload 3
      // 050: arraylength
      // 051: if_icmpge 213
      // 054: aload 3
      // 055: iload 13
      // 057: iaload
      // 058: lconst_1
      // 059: lload 4
      // 05b: lcmp
      // 05c: ifge 21e
      // 05f: aload 8
      // 061: ifnonnull 21e
      // 064: istore 14
      // 066: aload 8
      // 068: lconst_1
      // 069: lload 4
      // 06b: lcmp
      // 06c: ifgt 210
      // 06f: ifnonnull 20e
      // 072: iload 14
      // 074: sipush 10147
      // 077: ldc2_w 8592566610445949591
      // 07a: lload 4
      // 07c: lxor
      // 07d: invokedynamic b (IJ)I bsm=a/FZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: if_icmpne 20b
      // 085: goto 093
      // 088: ldc2_w -7278607779252536530
      // 08b: lload 4
      // 08d: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: iload 13
      // 095: bipush 1
      // 096: lload 4
      // 098: lconst_1
      // 099: lcmp
      // 09a: ifle 0e9
      // 09d: aload 8
      // 09f: ifnonnull 0e9
      // 0a2: goto 0b0
      // 0a5: ldc2_w -7278607779252536530
      // 0a8: lload 4
      // 0aa: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: iadd
      // 0b1: aload 3
      // 0b2: arraylength
      // 0b3: if_icmpge 20b
      // 0b6: goto 0c4
      // 0b9: ldc2_w -7278607779252536530
      // 0bc: lload 4
      // 0be: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: athrow
      // 0c4: iload 13
      // 0c6: aload 8
      // 0c8: ifnonnull 159
      // 0cb: goto 0d9
      // 0ce: ldc2_w -7278607779252536530
      // 0d1: lload 4
      // 0d3: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: athrow
      // 0d9: iload 10
      // 0db: goto 0e9
      // 0de: ldc2_w -7278607779252536530
      // 0e1: lload 4
      // 0e3: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: athrow
      // 0e9: if_icmple 14e
      // 0ec: iload 11
      // 0ee: ifeq 10f
      // 0f1: goto 0ff
      // 0f4: ldc2_w -7278607779252536530
      // 0f7: lload 4
      // 0f9: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: aload 12
      // 101: goto 110
      // 104: ldc2_w -7278607779252536530
      // 107: lload 4
      // 109: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: athrow
      // 10f: aload 0
      // 110: astore 15
      // 112: fload 9
      // 114: aload 15
      // 116: aload 3
      // 117: iload 10
      // 119: lload 6
      // 11b: iload 13
      // 11d: fload 2
      // 11e: bipush 5
      // 11f: anewarray 4
      // 122: dup_x1
      // 123: swap
      // 124: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 127: bipush 4
      // 128: swap
      // 129: aastore
      // 12a: dup_x1
      // 12b: swap
      // 12c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 12f: bipush 3
      // 130: swap
      // 131: aastore
      // 132: dup_x2
      // 133: dup_x2
      // 134: pop
      // 135: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 138: bipush 2
      // 139: swap
      // 13a: aastore
      // 13b: dup_x1
      // 13c: swap
      // 13d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 140: bipush 1
      // 141: swap
      // 142: aastore
      // 143: dup_x1
      // 144: swap
      // 145: bipush 0
      // 146: swap
      // 147: aastore
      // 148: invokevirtual a/FZ.l ([Ljava/lang/Object;)F
      // 14b: fadd
      // 14c: fstore 9
      // 14e: aload 3
      // 14f: iinc 13 1
      // 152: iload 13
      // 154: iaload
      // 155: i2c
      // 156: invokestatic java/lang/Character.toLowerCase (C)C
      // 159: istore 15
      // 15b: lconst_0
      // 15c: lload 4
      // 15e: lcmp
      // 15f: ifge 1c2
      // 162: aload 8
      // 164: ifnonnull 1c2
      // 167: iload 15
      // 169: lload 4
      // 16b: lconst_1
      // 16c: lcmp
      // 16d: iflt 1c0
      // 170: invokestatic a/Kf.n (C)Z
      // 173: ifne 1bf
      // 176: goto 184
      // 179: ldc2_w -7278607779252536530
      // 17c: lload 4
      // 17e: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: athrow
      // 184: iload 15
      // 186: lload 4
      // 188: lconst_0
      // 189: lcmp
      // 18a: ifle 1d7
      // 18d: aload 8
      // 18f: ifnonnull 1d7
      // 192: goto 1a0
      // 195: ldc2_w -7278607779252536530
      // 198: lload 4
      // 19a: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: athrow
      // 1a0: sipush 32455
      // 1a3: ldc2_w 3611799634991875058
      // 1a6: lload 4
      // 1a8: lxor
      // 1a9: invokedynamic b (IJ)I bsm=a/FZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: if_icmpne 1c7
      // 1b1: goto 1bf
      // 1b4: ldc2_w -7278607779252536530
      // 1b7: lload 4
      // 1b9: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: athrow
      // 1bf: bipush 0
      // 1c0: istore 11
      // 1c2: aload 8
      // 1c4: ifnull 205
      // 1c7: iload 15
      // 1c9: goto 1d7
      // 1cc: ldc2_w -7278607779252536530
      // 1cf: lload 4
      // 1d1: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: athrow
      // 1d7: aload 8
      // 1d9: ifnonnull 209
      // 1dc: sipush 3087
      // 1df: lload 4
      // 1e1: lconst_1
      // 1e2: lcmp
      // 1e3: iflt 208
      // 1e6: ldc2_w 2740321538626679090
      // 1e9: lload 4
      // 1eb: lxor
      // 1ec: invokedynamic b (IJ)I bsm=a/FZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: if_icmpne 205
      // 1f4: goto 202
      // 1f7: ldc2_w -7278607779252536530
      // 1fa: lload 4
      // 1fc: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: athrow
      // 202: bipush 1
      // 203: istore 11
      // 205: iload 13
      // 207: bipush 1
      // 208: iadd
      // 209: istore 10
      // 20b: iinc 13 1
      // 20e: aload 8
      // 210: ifnull 04d
      // 213: lload 4
      // 215: ldc2_w -5290635124273646220
      // 218: lcmp
      // 219: iflt 259
      // 21c: iload 10
      // 21e: aload 8
      // 220: ifnonnull 246
      // 223: aload 3
      // 224: arraylength
      // 225: if_icmpge 29a
      // 228: goto 236
      // 22b: ldc2_w -7278607779252536530
      // 22e: lload 4
      // 230: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: athrow
      // 236: iload 11
      // 238: goto 246
      // 23b: ldc2_w -7278607779252536530
      // 23e: lload 4
      // 240: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 245: athrow
      // 246: ifeq 259
      // 249: aload 12
      // 24b: goto 25a
      // 24e: ldc2_w -7278607779252536530
      // 251: lload 4
      // 253: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: athrow
      // 259: aload 0
      // 25a: astore 13
      // 25c: fload 9
      // 25e: aload 13
      // 260: aload 3
      // 261: iload 10
      // 263: aload 3
      // 264: arraylength
      // 265: lload 6
      // 267: dup2_x1
      // 268: pop2
      // 269: fload 2
      // 26a: bipush 5
      // 26b: anewarray 4
      // 26e: dup_x1
      // 26f: swap
      // 270: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 273: bipush 4
      // 274: swap
      // 275: aastore
      // 276: dup_x1
      // 277: swap
      // 278: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 27b: bipush 3
      // 27c: swap
      // 27d: aastore
      // 27e: dup_x2
      // 27f: dup_x2
      // 280: pop
      // 281: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 284: bipush 2
      // 285: swap
      // 286: aastore
      // 287: dup_x1
      // 288: swap
      // 289: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 28c: bipush 1
      // 28d: swap
      // 28e: aastore
      // 28f: dup_x1
      // 290: swap
      // 291: bipush 0
      // 292: swap
      // 293: aastore
      // 294: invokevirtual a/FZ.l ([Ljava/lang/Object;)F
      // 297: fadd
      // 298: fstore 9
      // 29a: fload 9
      // 29c: freturn
      // try (57 -> 70): 71 a/Pl
      // try (63 -> 83): 84 a/Pl
      // try (75 -> 92): 93 a/Pl
      // try (88 -> 100): 101 a/Pl
      // try (97 -> 106): 107 a/Pl
      // try (111 -> 114): 115 a/Pl
      // try (112 -> 121): 121 a/Pl
      // try (180 -> 189): 190 a/Pl
      // try (182 -> 201): 202 a/Pl
      // try (194 -> 212): 213 a/Pl
      // try (219 -> 222): 223 a/Pl
      // try (227 -> 239): 240 a/Pl
      // try (258 -> 263): 264 a/Pl
      // try (260 -> 269): 270 a/Pl
      // try (274 -> 277): 277 a/Pl
   }

   private static long t(Object[] var0) {
      long var3 = (Long)var0[2];
      var3 = a ^ var3;
      int var5 = ((String)var0[0]).hashCode();
      return var5 & f ^ (long)Float.floatToIntBits((Float)var0[1]) << a<"b">(734, 6441097367860135432L ^ var3);
   }

   private static long R(Object[] var0) {
      long var1 = (Long)var0[2];
      var1 = a ^ var1;
      int var5 = Arrays.hashCode((int[])var0[0]);
      return var5 & f ^ (long)Float.floatToIntBits((Float)var0[1]) << a<"b">(734, 6441096973867902936L ^ var1);
   }

   private boolean I(Object @Nullable [] param1) {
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
      // 0a: lstore 4
      // 0c: dup
      // 0d: bipush 1
      // 0e: aaload
      // 0f: checkcast a/i6
      // 12: astore 3
      // 13: pop
      // 14: getstatic a/FZ.a J
      // 17: lload 4
      // 19: lxor
      // 1a: lstore 4
      // 1c: ldc2_w -3313149863493127510
      // 1f: lload 4
      // 21: invokedynamic ÿ (JJ)Ljava/lang/String; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: astore 6
      // 28: aload 3
      // 29: aload 6
      // 2b: ifnonnull 40
      // 2e: ifnull 93
      // 31: goto 3f
      // 34: ldc2_w -3313179021938740266
      // 37: lload 4
      // 39: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 3
      // 40: aload 6
      // 42: ifnonnull 6d
      // 45: invokevirtual a/i6.yh ()J
      // 48: aload 0
      // 49: getfield a/FZ.F J
      // 4c: lcmp
      // 4d: ifne 93
      // 50: goto 5e
      // 53: ldc2_w -3313179021938740266
      // 56: lload 4
      // 58: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: aload 3
      // 5f: goto 6d
      // 62: ldc2_w -3313179021938740266
      // 65: lload 4
      // 67: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: invokevirtual a/i6.IT ()Ljava/lang/CharSequence;
      // 70: aload 1
      // 71: bipush 2
      // 72: aaload
      // 73: checkcast java/lang/String
      // 76: invokestatic java/lang/CharSequence.compare (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)I
      // 79: aload 6
      // 7b: ifnonnull 90
      // 7e: ifne 93
      // 81: goto 8f
      // 84: ldc2_w -3313179021938740266
      // 87: lload 4
      // 89: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: athrow
      // 8f: bipush 1
      // 90: goto 94
      // 93: bipush 0
      // 94: ireturn
      // try (21 -> 25): 26 a/Pl
      // try (31 -> 38): 39 a/Pl
      // try (33 -> 44): 45 a/Pl
      // try (49 -> 58): 59 a/Pl
   }

   private boolean Y(Object @Nullable [] param1) {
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
      // 0b: dup
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast [I
      // 11: astore 5
      // 13: dup
      // 14: bipush 1
      // 15: aaload
      // 16: checkcast a/i6
      // 19: astore 4
      // 1b: pop
      // 1c: getstatic a/FZ.a J
      // 1f: lload 2
      // 20: lxor
      // 21: lstore 2
      // 22: lload 2
      // 23: dup2
      // 24: ldc2_w 83762497631754
      // 27: lxor
      // 28: lstore 6
      // 2a: pop2
      // 2b: ldc2_w -4977867223050233276
      // 2e: lload 2
      // 2f: invokedynamic ÿ (JJ)Ljava/lang/String; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: astore 8
      // 36: aload 4
      // 38: aload 8
      // 3a: ifnonnull 4f
      // 3d: ifnull b5
      // 40: goto 4d
      // 43: ldc2_w -4977749888993535176
      // 46: lload 2
      // 47: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 4
      // 4f: aload 8
      // 51: ifnonnull 7b
      // 54: invokevirtual a/i6.yh ()J
      // 57: aload 0
      // 58: getfield a/FZ.F J
      // 5b: lcmp
      // 5c: ifne b5
      // 5f: goto 6c
      // 62: ldc2_w -4977749888993535176
      // 65: lload 2
      // 66: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: aload 4
      // 6e: goto 7b
      // 71: ldc2_w -4977749888993535176
      // 74: lload 2
      // 75: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: invokevirtual a/i6.IT ()Ljava/lang/CharSequence;
      // 7e: aload 5
      // 80: lload 6
      // 82: bipush 3
      // 83: anewarray 4
      // 86: dup_x2
      // 87: dup_x2
      // 88: pop
      // 89: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8c: bipush 2
      // 8d: swap
      // 8e: aastore
      // 8f: dup_x1
      // 90: swap
      // 91: bipush 1
      // 92: swap
      // 93: aastore
      // 94: dup_x1
      // 95: swap
      // 96: bipush 0
      // 97: swap
      // 98: aastore
      // 99: invokestatic a/FZ.S ([Ljava/lang/Object;)Z
      // 9c: aload 8
      // 9e: ifnonnull b2
      // a1: ifeq b5
      // a4: goto b1
      // a7: ldc2_w -4977749888993535176
      // aa: lload 2
      // ab: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: athrow
      // b1: bipush 1
      // b2: goto b6
      // b5: bipush 0
      // b6: ireturn
      // try (32 -> 36): 37 a/Pl
      // try (42 -> 49): 50 a/Pl
      // try (44 -> 55): 56 a/Pl
      // try (60 -> 86): 87 a/Pl
   }

   private static @Nullable CharSequence D(Object[] param0) {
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
      // 0e: checkcast [I
      // 11: astore 1
      // 12: pop
      // 13: getstatic a/FZ.a J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: ldc2_w 2844079475456034775
      // 1c: lload 2
      // 1d: invokedynamic ÿ (JJ)Ljava/lang/String; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: aload 1
      // 23: astore 5
      // 25: astore 4
      // 27: aload 5
      // 29: arraylength
      // 2a: istore 6
      // 2c: bipush 0
      // 2d: istore 7
      // 2f: iload 7
      // 31: iload 6
      // 33: if_icmpge 76
      // 36: aload 5
      // 38: aload 4
      // 3a: ifnonnull 77
      // 3d: iload 7
      // 3f: iaload
      // 40: istore 8
      // 42: aload 4
      // 44: lconst_1
      // 45: lload 2
      // 46: lcmp
      // 47: ifge 73
      // 4a: ifnonnull 71
      // 4d: iload 8
      // 4f: invokestatic java/lang/Character.isValidCodePoint (I)Z
      // 52: ifne 6e
      // 55: goto 62
      // 58: ldc2_w 2844121905265526443
      // 5b: lload 2
      // 5c: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: aconst_null
      // 63: areturn
      // 64: ldc2_w 2844121905265526443
      // 67: lload 2
      // 68: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: iinc 7 1
      // 71: aload 4
      // 73: ifnull 2f
      // 76: aload 1
      // 77: invokestatic a/N9.N ([I)La/N9;
      // 7a: areturn
      // try (37 -> 46): 47 a/Pl
      // try (43 -> 53): 53 a/Pl
   }

   private static boolean S(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast [I
      // 11: astore 2
      // 12: dup
      // 13: bipush 0
      // 14: aaload
      // 15: checkcast java/lang/CharSequence
      // 18: astore 1
      // 19: pop
      // 1a: getstatic a/FZ.a J
      // 1d: lload 3
      // 1e: lxor
      // 1f: lstore 3
      // 20: bipush 0
      // 21: istore 6
      // 23: ldc2_w 2750354213753734788
      // 26: lload 3
      // 27: invokedynamic ÿ (JJ)Ljava/lang/String; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: bipush 0
      // 2d: istore 7
      // 2f: astore 5
      // 31: iload 7
      // 33: aload 1
      // 34: invokeinterface java/lang/CharSequence.length ()I 1
      // 39: if_icmpge b7
      // 3c: aload 5
      // 3e: lconst_1
      // 3f: lload 3
      // 40: lcmp
      // 41: ifge 48
      // 44: ifnonnull e7
      // 47: aload 1
      // 48: iload 7
      // 4a: invokestatic java/lang/Character.codePointAt (Ljava/lang/CharSequence;I)I
      // 4d: istore 8
      // 4f: iload 6
      // 51: aload 5
      // 53: ifnonnull a4
      // 56: aload 2
      // 57: arraylength
      // 58: if_icmpge 96
      // 5b: goto 68
      // 5e: ldc2_w 2750382633455273976
      // 61: lload 3
      // 62: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: aload 2
      // 69: iload 6
      // 6b: iaload
      // 6c: aload 5
      // 6e: ifnonnull b0
      // 71: goto 7e
      // 74: ldc2_w 2750382633455273976
      // 77: lload 3
      // 78: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: athrow
      // 7e: iload 8
      // 80: lload 3
      // 81: lconst_0
      // 82: lcmp
      // 83: ifle af
      // 86: if_icmpeq a5
      // 89: goto 96
      // 8c: ldc2_w 2750382633455273976
      // 8f: lload 3
      // 90: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: athrow
      // 96: bipush 0
      // 97: goto a4
      // 9a: ldc2_w 2750382633455273976
      // 9d: lload 3
      // 9e: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: athrow
      // a4: ireturn
      // a5: iinc 6 1
      // a8: iload 7
      // aa: iload 8
      // ac: invokestatic java/lang/Character.charCount (I)I
      // af: iadd
      // b0: istore 7
      // b2: aload 5
      // b4: ifnull 31
      // b7: lload 3
      // b8: lconst_1
      // b9: lcmp
      // ba: ifle e7
      // bd: iload 6
      // bf: aload 5
      // c1: ifnonnull e4
      // c4: aload 2
      // c5: arraylength
      // c6: if_icmpne e7
      // c9: goto d6
      // cc: ldc2_w 2750382633455273976
      // cf: lload 3
      // d0: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d5: athrow
      // d6: bipush 1
      // d7: goto e4
      // da: ldc2_w 2750382633455273976
      // dd: lload 3
      // de: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e3: athrow
      // e4: goto e8
      // e7: bipush 0
      // e8: ireturn
      // try (44 -> 50): 51 a/Pl
      // try (47 -> 60): 61 a/Pl
      // try (55 -> 71): 72 a/Pl
      // try (65 -> 77): 78 a/Pl
      // try (95 -> 101): 102 a/Pl
      // try (98 -> 107): 108 a/Pl
   }

   public float j(String param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/FZ.a J
      // 003: ldc2_w 18849531504994
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 105077086063218
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 95408826950531
      // 014: lxor
      // 015: lstore 7
      // 017: dup2
      // 018: ldc2_w 102343675640188
      // 01b: lxor
      // 01c: lstore 9
      // 01e: dup2
      // 01f: ldc2_w 79818224171877
      // 022: lxor
      // 023: lstore 11
      // 025: dup2
      // 026: ldc2_w 25366277220723
      // 029: lxor
      // 02a: lstore 13
      // 02c: pop2
      // 02d: ldc2_w 264163995757929221
      // 030: lload 3
      // 031: invokedynamic ÿ (JJ)Ljava/lang/String; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: astore 15
      // 038: aload 1
      // 039: aload 15
      // 03b: ifnonnull 04f
      // 03e: ifnull 067
      // 041: goto 04e
      // 044: ldc2_w 264046867599483513
      // 047: lload 3
      // 048: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: athrow
      // 04e: aload 1
      // 04f: aload 15
      // 051: ifnonnull 074
      // 054: invokevirtual java/lang/String.isEmpty ()Z
      // 057: ifeq 073
      // 05a: goto 067
      // 05d: ldc2_w 264046867599483513
      // 060: lload 3
      // 061: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: fconst_0
      // 068: freturn
      // 069: ldc2_w 264046867599483513
      // 06c: lload 3
      // 06d: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: aload 1
      // 074: aload 15
      // 076: ifnonnull 0ba
      // 079: invokestatic a/Kf.Z (Ljava/lang/String;)Z
      // 07c: ifeq 0b9
      // 07f: goto 08c
      // 082: ldc2_w 264046867599483513
      // 085: lload 3
      // 086: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: athrow
      // 08c: aload 0
      // 08d: aload 1
      // 08e: fload 2
      // 08f: lload 13
      // 091: bipush 3
      // 092: anewarray 4
      // 095: dup_x2
      // 096: dup_x2
      // 097: pop
      // 098: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09b: bipush 2
      // 09c: swap
      // 09d: aastore
      // 09e: dup_x1
      // 09f: swap
      // 0a0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0a3: bipush 1
      // 0a4: swap
      // 0a5: aastore
      // 0a6: dup_x1
      // 0a7: swap
      // 0a8: bipush 0
      // 0a9: swap
      // 0aa: aastore
      // 0ab: invokevirtual a/FZ.P ([Ljava/lang/Object;)F
      // 0ae: freturn
      // 0af: ldc2_w 264046867599483513
      // 0b2: lload 3
      // 0b3: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: aload 1
      // 0ba: fload 2
      // 0bb: lload 5
      // 0bd: bipush 3
      // 0be: anewarray 4
      // 0c1: dup_x2
      // 0c2: dup_x2
      // 0c3: pop
      // 0c4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c7: bipush 2
      // 0c8: swap
      // 0c9: aastore
      // 0ca: dup_x1
      // 0cb: swap
      // 0cc: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0cf: bipush 1
      // 0d0: swap
      // 0d1: aastore
      // 0d2: dup_x1
      // 0d3: swap
      // 0d4: bipush 0
      // 0d5: swap
      // 0d6: aastore
      // 0d7: invokestatic a/FZ.t ([Ljava/lang/Object;)J
      // 0da: lstore 16
      // 0dc: aload 0
      // 0dd: getfield a/FZ.r La/jd;
      // 0e0: lload 16
      // 0e2: lload 7
      // 0e4: bipush 2
      // 0e5: anewarray 4
      // 0e8: dup_x2
      // 0e9: dup_x2
      // 0ea: pop
      // 0eb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ee: bipush 1
      // 0ef: swap
      // 0f0: aastore
      // 0f1: dup_x2
      // 0f2: dup_x2
      // 0f3: pop
      // 0f4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f7: bipush 0
      // 0f8: swap
      // 0f9: aastore
      // 0fa: invokevirtual a/jd.z ([Ljava/lang/Object;)La/i6;
      // 0fd: astore 18
      // 0ff: aload 0
      // 100: aload 15
      // 102: ifnonnull 145
      // 105: lload 11
      // 107: aload 18
      // 109: aload 1
      // 10a: bipush 3
      // 10b: anewarray 4
      // 10e: dup_x1
      // 10f: swap
      // 110: bipush 2
      // 111: swap
      // 112: aastore
      // 113: dup_x1
      // 114: swap
      // 115: bipush 1
      // 116: swap
      // 117: aastore
      // 118: dup_x2
      // 119: dup_x2
      // 11a: pop
      // 11b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11e: bipush 0
      // 11f: swap
      // 120: aastore
      // 121: invokevirtual a/FZ.I ([Ljava/lang/Object;)Z
      // 124: ifeq 144
      // 127: goto 134
      // 12a: ldc2_w 264046867599483513
      // 12d: lload 3
      // 12e: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: athrow
      // 134: aload 18
      // 136: invokevirtual a/i6.NM ()F
      // 139: freturn
      // 13a: ldc2_w 264046867599483513
      // 13d: lload 3
      // 13e: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: athrow
      // 144: aload 0
      // 145: getfield a/FZ.F J
      // 148: lstore 19
      // 14a: aload 0
      // 14b: aload 1
      // 14c: fload 2
      // 14d: invokevirtual a/FZ.q (Ljava/lang/String;F)F
      // 150: fstore 21
      // 152: aload 0
      // 153: getfield a/FZ.r La/jd;
      // 156: lload 16
      // 158: aload 1
      // 159: fload 21
      // 15b: lload 19
      // 15d: lload 9
      // 15f: bipush 5
      // 160: anewarray 4
      // 163: dup_x2
      // 164: dup_x2
      // 165: pop
      // 166: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 169: bipush 4
      // 16a: swap
      // 16b: aastore
      // 16c: dup_x2
      // 16d: dup_x2
      // 16e: pop
      // 16f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 172: bipush 3
      // 173: swap
      // 174: aastore
      // 175: dup_x1
      // 176: swap
      // 177: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 17a: bipush 2
      // 17b: swap
      // 17c: aastore
      // 17d: dup_x1
      // 17e: swap
      // 17f: bipush 1
      // 180: swap
      // 181: aastore
      // 182: dup_x2
      // 183: dup_x2
      // 184: pop
      // 185: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 188: bipush 0
      // 189: swap
      // 18a: aastore
      // 18b: invokevirtual a/jd.t ([Ljava/lang/Object;)V
      // 18e: fload 21
      // 190: freturn
      // try (30 -> 34): 35 a/Pl
      // try (40 -> 44): 45 a/Pl
      // try (42 -> 51): 51 a/Pl
      // try (56 -> 60): 61 a/Pl
      // try (58 -> 91): 91 a/Pl
      // try (142 -> 169): 170 a/Pl
      // try (145 -> 177): 177 a/Pl
   }

   public float z(List<eM> var1, float var2) {
      long var3 = a ^ 56615423843302L;
      long var5 = var3 ^ 57519845868826L;
      String var10000 = b<"ÿ">(3543872865680118145L, var3);
      eN var8 = new eN(0.0F, -1);
      String var7 = var10000;
      Iterator var9 = var1.iterator();

      while (true) {
         if (var9.hasNext()) {
            eM var10 = (eM)var9.next();
            int[] var10001 = var10.uK().codePoints().toArray();
            float var10003 = var8.ju();
            Object[] var10007 = new Object[]{null, null, null, null, var8.wv()};
            var10007[3] = var5;
            var10007[2] = var10003;
            var10007[1] = var2;
            var10007[0] = var10001;
            var11 = this.t(var10007);
            if (var7 != null) {
               break;
            }

            var8 = var11;
            if (var7 == null) {
               continue;
            }
         }

         var11 = var8;
         break;
      }

      return var11.ju();
   }

   public float O(int[] param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/FZ.a J
      // 003: ldc2_w 77016606844535
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 9629224412343
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 101523931962526
      // 014: lxor
      // 015: lstore 7
      // 017: dup2
      // 018: ldc2_w 2102216764566
      // 01b: lxor
      // 01c: lstore 9
      // 01e: dup2
      // 01f: ldc2_w 11252054193769
      // 022: lxor
      // 023: lstore 11
      // 025: dup2
      // 026: ldc2_w 139918515372301
      // 029: lxor
      // 02a: lstore 13
      // 02c: dup2
      // 02d: ldc2_w 24487192673416
      // 030: lxor
      // 031: lstore 15
      // 033: dup2
      // 034: ldc2_w 79342075175485
      // 037: lxor
      // 038: lstore 17
      // 03a: pop2
      // 03b: ldc2_w 918497852836441104
      // 03e: lload 3
      // 03f: invokedynamic ÿ (JJ)Ljava/lang/String; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: astore 19
      // 046: aload 1
      // 047: aload 19
      // 049: ifnonnull 05d
      // 04c: ifnull 073
      // 04f: goto 05c
      // 052: ldc2_w 918525508303285612
      // 055: lload 3
      // 056: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: athrow
      // 05c: aload 1
      // 05d: aload 19
      // 05f: ifnonnull 080
      // 062: arraylength
      // 063: ifne 07f
      // 066: goto 073
      // 069: ldc2_w 918525508303285612
      // 06c: lload 3
      // 06d: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: fconst_0
      // 074: freturn
      // 075: ldc2_w 918525508303285612
      // 078: lload 3
      // 079: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: aload 1
      // 080: aload 19
      // 082: ifnonnull 0c6
      // 085: invokestatic a/Kf.n ([I)Z
      // 088: ifeq 0c5
      // 08b: goto 098
      // 08e: ldc2_w 918525508303285612
      // 091: lload 3
      // 092: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: athrow
      // 098: aload 0
      // 099: lload 15
      // 09b: aload 1
      // 09c: fload 2
      // 09d: bipush 3
      // 09e: anewarray 4
      // 0a1: dup_x1
      // 0a2: swap
      // 0a3: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0a6: bipush 2
      // 0a7: swap
      // 0a8: aastore
      // 0a9: dup_x1
      // 0aa: swap
      // 0ab: bipush 1
      // 0ac: swap
      // 0ad: aastore
      // 0ae: dup_x2
      // 0af: dup_x2
      // 0b0: pop
      // 0b1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b4: bipush 0
      // 0b5: swap
      // 0b6: aastore
      // 0b7: invokevirtual a/FZ.w ([Ljava/lang/Object;)F
      // 0ba: freturn
      // 0bb: ldc2_w 918525508303285612
      // 0be: lload 3
      // 0bf: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: aload 1
      // 0c6: fload 2
      // 0c7: lload 5
      // 0c9: bipush 3
      // 0ca: anewarray 4
      // 0cd: dup_x2
      // 0ce: dup_x2
      // 0cf: pop
      // 0d0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d3: bipush 2
      // 0d4: swap
      // 0d5: aastore
      // 0d6: dup_x1
      // 0d7: swap
      // 0d8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0db: bipush 1
      // 0dc: swap
      // 0dd: aastore
      // 0de: dup_x1
      // 0df: swap
      // 0e0: bipush 0
      // 0e1: swap
      // 0e2: aastore
      // 0e3: invokestatic a/FZ.R ([Ljava/lang/Object;)J
      // 0e6: lstore 20
      // 0e8: aload 0
      // 0e9: getfield a/FZ.r La/jd;
      // 0ec: lload 20
      // 0ee: lload 9
      // 0f0: bipush 2
      // 0f1: anewarray 4
      // 0f4: dup_x2
      // 0f5: dup_x2
      // 0f6: pop
      // 0f7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fa: bipush 1
      // 0fb: swap
      // 0fc: aastore
      // 0fd: dup_x2
      // 0fe: dup_x2
      // 0ff: pop
      // 100: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 103: bipush 0
      // 104: swap
      // 105: aastore
      // 106: invokevirtual a/jd.z ([Ljava/lang/Object;)La/i6;
      // 109: astore 22
      // 10b: aload 0
      // 10c: aload 19
      // 10e: ifnonnull 151
      // 111: lload 7
      // 113: aload 22
      // 115: aload 1
      // 116: bipush 3
      // 117: anewarray 4
      // 11a: dup_x1
      // 11b: swap
      // 11c: bipush 2
      // 11d: swap
      // 11e: aastore
      // 11f: dup_x1
      // 120: swap
      // 121: bipush 1
      // 122: swap
      // 123: aastore
      // 124: dup_x2
      // 125: dup_x2
      // 126: pop
      // 127: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12a: bipush 0
      // 12b: swap
      // 12c: aastore
      // 12d: invokevirtual a/FZ.Y ([Ljava/lang/Object;)Z
      // 130: ifeq 150
      // 133: goto 140
      // 136: ldc2_w 918525508303285612
      // 139: lload 3
      // 13a: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: athrow
      // 140: aload 22
      // 142: invokevirtual a/i6.NM ()F
      // 145: freturn
      // 146: ldc2_w 918525508303285612
      // 149: lload 3
      // 14a: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: athrow
      // 150: aload 0
      // 151: getfield a/FZ.F J
      // 154: lstore 23
      // 156: aload 0
      // 157: lload 17
      // 159: aload 1
      // 15a: fload 2
      // 15b: bipush 3
      // 15c: anewarray 4
      // 15f: dup_x1
      // 160: swap
      // 161: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 164: bipush 2
      // 165: swap
      // 166: aastore
      // 167: dup_x1
      // 168: swap
      // 169: bipush 1
      // 16a: swap
      // 16b: aastore
      // 16c: dup_x2
      // 16d: dup_x2
      // 16e: pop
      // 16f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 172: bipush 0
      // 173: swap
      // 174: aastore
      // 175: invokevirtual a/FZ.M ([Ljava/lang/Object;)F
      // 178: fstore 25
      // 17a: lload 13
      // 17c: aload 1
      // 17d: bipush 2
      // 17e: anewarray 4
      // 181: dup_x1
      // 182: swap
      // 183: bipush 1
      // 184: swap
      // 185: aastore
      // 186: dup_x2
      // 187: dup_x2
      // 188: pop
      // 189: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 18c: bipush 0
      // 18d: swap
      // 18e: aastore
      // 18f: invokestatic a/FZ.D ([Ljava/lang/Object;)Ljava/lang/CharSequence;
      // 192: astore 26
      // 194: aload 26
      // 196: ifnull 1e3
      // 199: aload 0
      // 19a: getfield a/FZ.r La/jd;
      // 19d: lload 20
      // 19f: aload 26
      // 1a1: fload 25
      // 1a3: lload 23
      // 1a5: lload 11
      // 1a7: bipush 5
      // 1a8: anewarray 4
      // 1ab: dup_x2
      // 1ac: dup_x2
      // 1ad: pop
      // 1ae: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b1: bipush 4
      // 1b2: swap
      // 1b3: aastore
      // 1b4: dup_x2
      // 1b5: dup_x2
      // 1b6: pop
      // 1b7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ba: bipush 3
      // 1bb: swap
      // 1bc: aastore
      // 1bd: dup_x1
      // 1be: swap
      // 1bf: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1c2: bipush 2
      // 1c3: swap
      // 1c4: aastore
      // 1c5: dup_x1
      // 1c6: swap
      // 1c7: bipush 1
      // 1c8: swap
      // 1c9: aastore
      // 1ca: dup_x2
      // 1cb: dup_x2
      // 1cc: pop
      // 1cd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d0: bipush 0
      // 1d1: swap
      // 1d2: aastore
      // 1d3: invokevirtual a/jd.t ([Ljava/lang/Object;)V
      // 1d6: goto 1e3
      // 1d9: ldc2_w 918525508303285612
      // 1dc: lload 3
      // 1dd: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: athrow
      // 1e3: fload 25
      // 1e5: freturn
      // try (38 -> 42): 43 a/Pl
      // try (48 -> 52): 53 a/Pl
      // try (50 -> 59): 59 a/Pl
      // try (64 -> 68): 69 a/Pl
      // try (66 -> 99): 99 a/Pl
      // try (150 -> 177): 178 a/Pl
      // try (153 -> 185): 185 a/Pl
      // try (236 -> 280): 281 a/Pl
   }

   public float G(float var1) {
      return this.m * var1;
   }

   public float F(float var1) {
      return this.D * var1;
   }

   private float X(Object[] param1) {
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
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Float
      // 011: invokevirtual java/lang/Float.floatValue ()F
      // 014: fstore 2
      // 015: dup
      // 016: bipush 0
      // 017: aaload
      // 018: checkcast java/lang/String
      // 01b: astore 5
      // 01d: pop
      // 01e: getstatic a/FZ.a J
      // 021: lload 3
      // 022: lxor
      // 023: lstore 3
      // 024: ldc2_w -2847367649999537965
      // 027: lload 3
      // 028: invokedynamic ÿ (JJ)Ljava/lang/String; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: aload 0
      // 02e: fload 2
      // 02f: invokevirtual a/FZ.G (F)F
      // 032: fstore 7
      // 034: aload 0
      // 035: fload 2
      // 036: invokevirtual a/FZ.F (F)F
      // 039: fstore 8
      // 03b: astore 6
      // 03d: aload 5
      // 03f: aload 6
      // 041: ifnonnull 056
      // 044: ifnull 06e
      // 047: goto 054
      // 04a: ldc2_w -2847272434713904721
      // 04d: lload 3
      // 04e: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: athrow
      // 054: aload 5
      // 056: invokevirtual java/lang/String.isEmpty ()Z
      // 059: aload 6
      // 05b: ifnonnull 07c
      // 05e: ifeq 07b
      // 061: goto 06e
      // 064: ldc2_w -2847272434713904721
      // 067: lload 3
      // 068: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: fload 7
      // 070: freturn
      // 071: ldc2_w -2847272434713904721
      // 074: lload 3
      // 075: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: athrow
      // 07b: bipush 0
      // 07c: istore 9
      // 07e: fconst_0
      // 07f: fstore 10
      // 081: fconst_0
      // 082: fstore 11
      // 084: bipush 1
      // 085: istore 12
      // 087: bipush 0
      // 088: istore 13
      // 08a: iload 13
      // 08c: aload 5
      // 08e: invokevirtual java/lang/String.length ()I
      // 091: if_icmpge 198
      // 094: aload 5
      // 096: iload 13
      // 098: invokevirtual java/lang/String.charAt (I)C
      // 09b: istore 14
      // 09d: lload 3
      // 09e: lconst_0
      // 09f: lcmp
      // 0a0: iflt 0a8
      // 0a3: aload 6
      // 0a5: ifnonnull 1bb
      // 0a8: iload 9
      // 0aa: lconst_1
      // 0ab: lload 3
      // 0ac: lcmp
      // 0ad: ifge 0ef
      // 0b0: aload 6
      // 0b2: ifnonnull 0ef
      // 0b5: goto 0c2
      // 0b8: ldc2_w -2847272434713904721
      // 0bb: lload 3
      // 0bc: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: athrow
      // 0c2: ifeq 0e0
      // 0c5: goto 0d2
      // 0c8: ldc2_w -2847272434713904721
      // 0cb: lload 3
      // 0cc: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: bipush 0
      // 0d3: istore 9
      // 0d5: lload 3
      // 0d6: lconst_1
      // 0d7: lcmp
      // 0d8: ifle 193
      // 0db: aload 6
      // 0dd: ifnull 190
      // 0e0: iload 14
      // 0e2: goto 0ef
      // 0e5: ldc2_w -2847272434713904721
      // 0e8: lload 3
      // 0e9: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: athrow
      // 0ef: aload 6
      // 0f1: ifnonnull 12e
      // 0f4: sipush 10147
      // 0f7: ldc2_w 8592491819971844118
      // 0fa: lload 3
      // 0fb: lxor
      // 0fc: invokedynamic b (IJ)I bsm=a/FZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: if_icmpne 11f
      // 104: goto 111
      // 107: ldc2_w -2847272434713904721
      // 10a: lload 3
      // 10b: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: athrow
      // 111: bipush 1
      // 112: istore 9
      // 114: lload 3
      // 115: lconst_1
      // 116: lcmp
      // 117: iflt 193
      // 11a: aload 6
      // 11c: ifnull 190
      // 11f: iload 14
      // 121: goto 12e
      // 124: ldc2_w -2847272434713904721
      // 127: lload 3
      // 128: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: sipush 22257
      // 131: ldc2_w 150403668605233483
      // 134: lload 3
      // 135: lxor
      // 136: invokedynamic b (IJ)I bsm=a/FZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: if_icmpne 15b
      // 13e: fload 11
      // 140: fload 7
      // 142: fload 10
      // 144: invokestatic java/lang/Math.max (FF)F
      // 147: fadd
      // 148: fstore 11
      // 14a: lload 3
      // 14b: lconst_1
      // 14c: lcmp
      // 14d: ifle 193
      // 150: aload 6
      // 152: fconst_0
      // 153: fstore 10
      // 155: iinc 12 1
      // 158: ifnull 190
      // 15b: aload 0
      // 15c: iload 14
      // 15e: invokevirtual a/FZ.H (I)La/OW;
      // 161: astore 15
      // 163: aload 15
      // 165: ifnonnull 182
      // 168: aload 6
      // 16a: ldc2_w 4407302612932018408
      // 16d: lload 3
      // 16e: lcmp
      // 16f: iflt 195
      // 172: ifnull 190
      // 175: goto 182
      // 178: ldc2_w -2847272434713904721
      // 17b: lload 3
      // 17c: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: athrow
      // 182: fload 10
      // 184: aload 15
      // 186: invokevirtual a/OW.r ()F
      // 189: fload 2
      // 18a: fmul
      // 18b: invokestatic java/lang/Math.max (FF)F
      // 18e: fstore 10
      // 190: iinc 13 1
      // 193: aload 6
      // 195: ifnull 08a
      // 198: fload 11
      // 19a: fload 7
      // 19c: fload 10
      // 19e: invokestatic java/lang/Math.max (FF)F
      // 1a1: fadd
      // 1a2: fstore 11
      // 1a4: lload 3
      // 1a5: lconst_1
      // 1a6: lcmp
      // 1a7: ifle 1bb
      // 1aa: fload 11
      // 1ac: bipush 0
      // 1ad: iload 12
      // 1af: bipush 1
      // 1b0: isub
      // 1b1: invokestatic java/lang/Math.max (II)I
      // 1b4: i2f
      // 1b5: fload 8
      // 1b7: fmul
      // 1b8: fadd
      // 1b9: fstore 11
      // 1bb: fload 11
      // 1bd: freturn
      // try (35 -> 39): 40 a/Pl
      // try (45 -> 49): 50 a/Pl
      // try (48 -> 56): 56 a/Pl
      // try (82 -> 91): 92 a/Pl
      // try (84 -> 97): 98 a/Pl
      // try (108 -> 111): 112 a/Pl
      // try (116 -> 124): 125 a/Pl
      // try (135 -> 138): 139 a/Pl
      // try (168 -> 176): 177 a/Pl
   }

   private float s(Object[] param1) {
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
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 5
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast [I
      // 012: astore 4
      // 014: dup
      // 015: bipush 1
      // 016: aaload
      // 017: checkcast java/lang/Long
      // 01a: invokevirtual java/lang/Long.longValue ()J
      // 01d: lstore 2
      // 01e: pop
      // 01f: getstatic a/FZ.a J
      // 022: lload 2
      // 023: lxor
      // 024: lstore 2
      // 025: ldc2_w 2446046914476065117
      // 028: lload 2
      // 029: invokedynamic ÿ (JJ)Ljava/lang/String; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: aload 0
      // 02f: fload 5
      // 031: invokevirtual a/FZ.G (F)F
      // 034: fstore 7
      // 036: astore 6
      // 038: aload 0
      // 039: fload 5
      // 03b: invokevirtual a/FZ.F (F)F
      // 03e: fstore 8
      // 040: aload 4
      // 042: aload 6
      // 044: ifnonnull 059
      // 047: ifnull 06f
      // 04a: goto 057
      // 04d: ldc2_w 2446141030265929761
      // 050: lload 2
      // 051: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: athrow
      // 057: aload 4
      // 059: arraylength
      // 05a: aload 6
      // 05c: ifnonnull 07d
      // 05f: ifne 07c
      // 062: goto 06f
      // 065: ldc2_w 2446141030265929761
      // 068: lload 2
      // 069: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: athrow
      // 06f: fload 7
      // 071: freturn
      // 072: ldc2_w 2446141030265929761
      // 075: lload 2
      // 076: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: athrow
      // 07c: bipush 0
      // 07d: istore 9
      // 07f: fconst_0
      // 080: fstore 10
      // 082: fconst_0
      // 083: fstore 11
      // 085: bipush 1
      // 086: istore 12
      // 088: aload 4
      // 08a: astore 13
      // 08c: aload 13
      // 08e: arraylength
      // 08f: istore 14
      // 091: bipush 0
      // 092: istore 15
      // 094: iload 15
      // 096: iload 14
      // 098: if_icmpge 19e
      // 09b: aload 13
      // 09d: iload 15
      // 09f: iaload
      // 0a0: istore 16
      // 0a2: lconst_1
      // 0a3: lload 2
      // 0a4: lcmp
      // 0a5: ifge 0ad
      // 0a8: aload 6
      // 0aa: ifnonnull 1c1
      // 0ad: iload 9
      // 0af: lload 2
      // 0b0: lconst_0
      // 0b1: lcmp
      // 0b2: ifle 0f4
      // 0b5: aload 6
      // 0b7: ifnonnull 0f4
      // 0ba: goto 0c7
      // 0bd: ldc2_w 2446141030265929761
      // 0c0: lload 2
      // 0c1: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: ifeq 0e5
      // 0ca: goto 0d7
      // 0cd: ldc2_w 2446141030265929761
      // 0d0: lload 2
      // 0d1: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: athrow
      // 0d7: bipush 0
      // 0d8: istore 9
      // 0da: lload 2
      // 0db: lconst_1
      // 0dc: lcmp
      // 0dd: iflt 199
      // 0e0: aload 6
      // 0e2: ifnull 196
      // 0e5: iload 16
      // 0e7: goto 0f4
      // 0ea: ldc2_w 2446141030265929761
      // 0ed: lload 2
      // 0ee: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: aload 6
      // 0f6: ifnonnull 135
      // 0f9: sipush 10147
      // 0fc: ldc2_w 8592495671825719704
      // 0ff: lload 2
      // 100: lxor
      // 101: invokedynamic b (IJ)I bsm=a/FZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: if_icmpne 126
      // 109: goto 116
      // 10c: ldc2_w 2446141030265929761
      // 10f: lload 2
      // 110: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: athrow
      // 116: bipush 1
      // 117: istore 9
      // 119: lload 2
      // 11a: ldc2_w 6115046613133327725
      // 11d: lcmp
      // 11e: ifge 199
      // 121: aload 6
      // 123: ifnull 196
      // 126: iload 16
      // 128: goto 135
      // 12b: ldc2_w 2446141030265929761
      // 12e: lload 2
      // 12f: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: athrow
      // 135: sipush 22257
      // 138: ldc2_w 150399816919060677
      // 13b: lload 2
      // 13c: lxor
      // 13d: invokedynamic b (IJ)I bsm=a/FZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: if_icmpne 162
      // 145: fload 11
      // 147: fload 7
      // 149: fload 10
      // 14b: invokestatic java/lang/Math.max (FF)F
      // 14e: fadd
      // 14f: fstore 11
      // 151: lload 2
      // 152: lconst_1
      // 153: lcmp
      // 154: ifle 199
      // 157: aload 6
      // 159: fconst_0
      // 15a: fstore 10
      // 15c: iinc 12 1
      // 15f: ifnull 196
      // 162: aload 0
      // 163: iload 16
      // 165: invokevirtual a/FZ.H (I)La/OW;
      // 168: astore 17
      // 16a: aload 17
      // 16c: ifnonnull 187
      // 16f: aload 6
      // 171: lload 2
      // 172: lconst_1
      // 173: lcmp
      // 174: iflt 19b
      // 177: ifnull 196
      // 17a: goto 187
      // 17d: ldc2_w 2446141030265929761
      // 180: lload 2
      // 181: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: athrow
      // 187: fload 10
      // 189: aload 17
      // 18b: invokevirtual a/OW.r ()F
      // 18e: fload 5
      // 190: fmul
      // 191: invokestatic java/lang/Math.max (FF)F
      // 194: fstore 10
      // 196: iinc 15 1
      // 199: aload 6
      // 19b: ifnull 094
      // 19e: fload 11
      // 1a0: fload 7
      // 1a2: fload 10
      // 1a4: invokestatic java/lang/Math.max (FF)F
      // 1a7: fadd
      // 1a8: fstore 11
      // 1aa: lload 2
      // 1ab: lconst_1
      // 1ac: lcmp
      // 1ad: ifle 1c1
      // 1b0: fload 11
      // 1b2: bipush 0
      // 1b3: iload 12
      // 1b5: bipush 1
      // 1b6: isub
      // 1b7: invokestatic java/lang/Math.max (II)I
      // 1ba: i2f
      // 1bb: fload 8
      // 1bd: fmul
      // 1be: fadd
      // 1bf: fstore 11
      // 1c1: fload 11
      // 1c3: freturn
      // try (35 -> 39): 40 a/Pl
      // try (45 -> 49): 50 a/Pl
      // try (48 -> 56): 56 a/Pl
      // try (86 -> 95): 96 a/Pl
      // try (88 -> 101): 102 a/Pl
      // try (112 -> 115): 116 a/Pl
      // try (120 -> 128): 129 a/Pl
      // try (139 -> 142): 143 a/Pl
      // try (172 -> 180): 181 a/Pl
   }

   public float C(String param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/FZ.a J
      // 003: ldc2_w 114723942549022
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 42754957993230
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 52457007467775
      // 014: lxor
      // 015: lstore 7
      // 017: dup2
      // 018: ldc2_w 40025842030080
      // 01b: lxor
      // 01c: lstore 9
      // 01e: dup2
      // 01f: ldc2_w 54888081069081
      // 022: lxor
      // 023: lstore 11
      // 025: dup2
      // 026: ldc2_w 136469207195232
      // 029: lxor
      // 02a: lstore 13
      // 02c: pop2
      // 02d: ldc2_w -1380908871317484423
      // 030: lload 3
      // 031: invokedynamic ÿ (JJ)Ljava/lang/String; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: aload 1
      // 037: fload 2
      // 038: lload 5
      // 03a: bipush 3
      // 03b: anewarray 4
      // 03e: dup_x2
      // 03f: dup_x2
      // 040: pop
      // 041: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 044: bipush 2
      // 045: swap
      // 046: aastore
      // 047: dup_x1
      // 048: swap
      // 049: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 04c: bipush 1
      // 04d: swap
      // 04e: aastore
      // 04f: dup_x1
      // 050: swap
      // 051: bipush 0
      // 052: swap
      // 053: aastore
      // 054: invokestatic a/FZ.t ([Ljava/lang/Object;)J
      // 057: lstore 16
      // 059: aload 0
      // 05a: getfield a/FZ.g La/jd;
      // 05d: lload 16
      // 05f: lload 7
      // 061: bipush 2
      // 062: anewarray 4
      // 065: dup_x2
      // 066: dup_x2
      // 067: pop
      // 068: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06b: bipush 1
      // 06c: swap
      // 06d: aastore
      // 06e: dup_x2
      // 06f: dup_x2
      // 070: pop
      // 071: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 074: bipush 0
      // 075: swap
      // 076: aastore
      // 077: invokevirtual a/jd.z ([Ljava/lang/Object;)La/i6;
      // 07a: astore 18
      // 07c: astore 15
      // 07e: aload 0
      // 07f: aload 15
      // 081: ifnonnull 0c4
      // 084: lload 11
      // 086: aload 18
      // 088: aload 1
      // 089: bipush 3
      // 08a: anewarray 4
      // 08d: dup_x1
      // 08e: swap
      // 08f: bipush 2
      // 090: swap
      // 091: aastore
      // 092: dup_x1
      // 093: swap
      // 094: bipush 1
      // 095: swap
      // 096: aastore
      // 097: dup_x2
      // 098: dup_x2
      // 099: pop
      // 09a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09d: bipush 0
      // 09e: swap
      // 09f: aastore
      // 0a0: invokevirtual a/FZ.I ([Ljava/lang/Object;)Z
      // 0a3: ifeq 0c3
      // 0a6: goto 0b3
      // 0a9: ldc2_w -1380797172216984315
      // 0ac: lload 3
      // 0ad: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: aload 18
      // 0b5: invokevirtual a/i6.NM ()F
      // 0b8: freturn
      // 0b9: ldc2_w -1380797172216984315
      // 0bc: lload 3
      // 0bd: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: aload 0
      // 0c4: getfield a/FZ.F J
      // 0c7: lstore 19
      // 0c9: aload 0
      // 0ca: aload 1
      // 0cb: fload 2
      // 0cc: lload 13
      // 0ce: bipush 3
      // 0cf: anewarray 4
      // 0d2: dup_x2
      // 0d3: dup_x2
      // 0d4: pop
      // 0d5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d8: bipush 2
      // 0d9: swap
      // 0da: aastore
      // 0db: dup_x1
      // 0dc: swap
      // 0dd: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0e0: bipush 1
      // 0e1: swap
      // 0e2: aastore
      // 0e3: dup_x1
      // 0e4: swap
      // 0e5: bipush 0
      // 0e6: swap
      // 0e7: aastore
      // 0e8: invokevirtual a/FZ.X ([Ljava/lang/Object;)F
      // 0eb: fstore 21
      // 0ed: aload 0
      // 0ee: getfield a/FZ.g La/jd;
      // 0f1: lload 16
      // 0f3: aload 1
      // 0f4: fload 21
      // 0f6: lload 19
      // 0f8: lload 9
      // 0fa: bipush 5
      // 0fb: anewarray 4
      // 0fe: dup_x2
      // 0ff: dup_x2
      // 100: pop
      // 101: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 104: bipush 4
      // 105: swap
      // 106: aastore
      // 107: dup_x2
      // 108: dup_x2
      // 109: pop
      // 10a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10d: bipush 3
      // 10e: swap
      // 10f: aastore
      // 110: dup_x1
      // 111: swap
      // 112: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 115: bipush 2
      // 116: swap
      // 117: aastore
      // 118: dup_x1
      // 119: swap
      // 11a: bipush 1
      // 11b: swap
      // 11c: aastore
      // 11d: dup_x2
      // 11e: dup_x2
      // 11f: pop
      // 120: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 123: bipush 0
      // 124: swap
      // 125: aastore
      // 126: invokevirtual a/jd.t ([Ljava/lang/Object;)V
      // 129: fload 21
      // 12b: freturn
      // try (77 -> 104): 105 a/Pl
      // try (80 -> 112): 112 a/Pl
   }

   public float d(int[] param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/FZ.a J
      // 003: ldc2_w 8282077373777
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 25570332214433
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 80549892433809
      // 014: lxor
      // 015: lstore 7
      // 017: dup2
      // 018: ldc2_w 32806585442232
      // 01b: lxor
      // 01c: lstore 9
      // 01e: dup2
      // 01f: ldc2_w 70828118749104
      // 022: lxor
      // 023: lstore 11
      // 025: dup2
      // 026: ldc2_w 83255047550287
      // 029: lxor
      // 02a: lstore 13
      // 02c: dup2
      // 02d: ldc2_w 69006439580203
      // 030: lxor
      // 031: lstore 15
      // 033: pop2
      // 034: ldc2_w -8099326534680056010
      // 037: lload 3
      // 038: invokedynamic ÿ (JJ)Ljava/lang/String; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: astore 17
      // 03f: aload 1
      // 040: aload 17
      // 042: ifnonnull 083
      // 045: ifnonnull 082
      // 048: goto 055
      // 04b: ldc2_w -8099438508601184694
      // 04e: lload 3
      // 04f: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: athrow
      // 055: aload 0
      // 056: aload 1
      // 057: lload 5
      // 059: fload 2
      // 05a: bipush 3
      // 05b: anewarray 4
      // 05e: dup_x1
      // 05f: swap
      // 060: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 063: bipush 2
      // 064: swap
      // 065: aastore
      // 066: dup_x2
      // 067: dup_x2
      // 068: pop
      // 069: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06c: bipush 1
      // 06d: swap
      // 06e: aastore
      // 06f: dup_x1
      // 070: swap
      // 071: bipush 0
      // 072: swap
      // 073: aastore
      // 074: invokevirtual a/FZ.s ([Ljava/lang/Object;)F
      // 077: freturn
      // 078: ldc2_w -8099438508601184694
      // 07b: lload 3
      // 07c: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: aload 1
      // 083: fload 2
      // 084: lload 7
      // 086: bipush 3
      // 087: anewarray 4
      // 08a: dup_x2
      // 08b: dup_x2
      // 08c: pop
      // 08d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 090: bipush 2
      // 091: swap
      // 092: aastore
      // 093: dup_x1
      // 094: swap
      // 095: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 098: bipush 1
      // 099: swap
      // 09a: aastore
      // 09b: dup_x1
      // 09c: swap
      // 09d: bipush 0
      // 09e: swap
      // 09f: aastore
      // 0a0: invokestatic a/FZ.R ([Ljava/lang/Object;)J
      // 0a3: lstore 18
      // 0a5: aload 0
      // 0a6: getfield a/FZ.g La/jd;
      // 0a9: lload 18
      // 0ab: lload 11
      // 0ad: bipush 2
      // 0ae: anewarray 4
      // 0b1: dup_x2
      // 0b2: dup_x2
      // 0b3: pop
      // 0b4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b7: bipush 1
      // 0b8: swap
      // 0b9: aastore
      // 0ba: dup_x2
      // 0bb: dup_x2
      // 0bc: pop
      // 0bd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c0: bipush 0
      // 0c1: swap
      // 0c2: aastore
      // 0c3: invokevirtual a/jd.z ([Ljava/lang/Object;)La/i6;
      // 0c6: astore 20
      // 0c8: aload 0
      // 0c9: aload 17
      // 0cb: ifnonnull 10e
      // 0ce: lload 9
      // 0d0: aload 20
      // 0d2: aload 1
      // 0d3: bipush 3
      // 0d4: anewarray 4
      // 0d7: dup_x1
      // 0d8: swap
      // 0d9: bipush 2
      // 0da: swap
      // 0db: aastore
      // 0dc: dup_x1
      // 0dd: swap
      // 0de: bipush 1
      // 0df: swap
      // 0e0: aastore
      // 0e1: dup_x2
      // 0e2: dup_x2
      // 0e3: pop
      // 0e4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e7: bipush 0
      // 0e8: swap
      // 0e9: aastore
      // 0ea: invokevirtual a/FZ.Y ([Ljava/lang/Object;)Z
      // 0ed: ifeq 10d
      // 0f0: goto 0fd
      // 0f3: ldc2_w -8099438508601184694
      // 0f6: lload 3
      // 0f7: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: aload 20
      // 0ff: invokevirtual a/i6.NM ()F
      // 102: freturn
      // 103: ldc2_w -8099438508601184694
      // 106: lload 3
      // 107: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: aload 0
      // 10e: getfield a/FZ.F J
      // 111: lstore 21
      // 113: aload 0
      // 114: aload 1
      // 115: lload 5
      // 117: fload 2
      // 118: bipush 3
      // 119: anewarray 4
      // 11c: dup_x1
      // 11d: swap
      // 11e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 121: bipush 2
      // 122: swap
      // 123: aastore
      // 124: dup_x2
      // 125: dup_x2
      // 126: pop
      // 127: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12a: bipush 1
      // 12b: swap
      // 12c: aastore
      // 12d: dup_x1
      // 12e: swap
      // 12f: bipush 0
      // 130: swap
      // 131: aastore
      // 132: invokevirtual a/FZ.s ([Ljava/lang/Object;)F
      // 135: fstore 23
      // 137: lload 15
      // 139: aload 1
      // 13a: bipush 2
      // 13b: anewarray 4
      // 13e: dup_x1
      // 13f: swap
      // 140: bipush 1
      // 141: swap
      // 142: aastore
      // 143: dup_x2
      // 144: dup_x2
      // 145: pop
      // 146: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 149: bipush 0
      // 14a: swap
      // 14b: aastore
      // 14c: invokestatic a/FZ.D ([Ljava/lang/Object;)Ljava/lang/CharSequence;
      // 14f: astore 24
      // 151: aload 24
      // 153: ifnull 1a0
      // 156: aload 0
      // 157: getfield a/FZ.g La/jd;
      // 15a: lload 18
      // 15c: aload 24
      // 15e: fload 23
      // 160: lload 21
      // 162: lload 13
      // 164: bipush 5
      // 165: anewarray 4
      // 168: dup_x2
      // 169: dup_x2
      // 16a: pop
      // 16b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 16e: bipush 4
      // 16f: swap
      // 170: aastore
      // 171: dup_x2
      // 172: dup_x2
      // 173: pop
      // 174: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 177: bipush 3
      // 178: swap
      // 179: aastore
      // 17a: dup_x1
      // 17b: swap
      // 17c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 17f: bipush 2
      // 180: swap
      // 181: aastore
      // 182: dup_x1
      // 183: swap
      // 184: bipush 1
      // 185: swap
      // 186: aastore
      // 187: dup_x2
      // 188: dup_x2
      // 189: pop
      // 18a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 18d: bipush 0
      // 18e: swap
      // 18f: aastore
      // 190: invokevirtual a/jd.t ([Ljava/lang/Object;)V
      // 193: goto 1a0
      // 196: ldc2_w -8099438508601184694
      // 199: lload 3
      // 19a: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: athrow
      // 1a0: fload 23
      // 1a2: freturn
      // try (34 -> 38): 39 a/Pl
      // try (37 -> 69): 69 a/Pl
      // try (120 -> 147): 148 a/Pl
      // try (123 -> 155): 155 a/Pl
      // try (206 -> 250): 251 a/Pl
   }

   public void m() {
      Arrays.fill(this.W, null);
      this.b.clear();
      this.M.clear();
      this.r.Q(new Object[0]);
      this.g.Q(new Object[0]);
   }

   public wi M(float var1) {
      return new wi(this, var1);
   }

   private eN t(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 3
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast java/lang/Float
      // 011: invokevirtual java/lang/Float.floatValue ()F
      // 014: fstore 4
      // 016: dup
      // 017: bipush 3
      // 018: aaload
      // 019: checkcast java/lang/Long
      // 01c: invokevirtual java/lang/Long.longValue ()J
      // 01f: lstore 6
      // 021: dup
      // 022: bipush 0
      // 023: aaload
      // 024: checkcast [I
      // 027: astore 2
      // 028: dup
      // 029: bipush 1
      // 02a: aaload
      // 02b: checkcast java/lang/Float
      // 02e: invokevirtual java/lang/Float.floatValue ()F
      // 031: fstore 5
      // 033: pop
      // 034: getstatic a/FZ.a J
      // 037: lload 6
      // 039: lxor
      // 03a: lstore 6
      // 03c: ldc2_w 2233237110832135761
      // 03f: lload 6
      // 041: invokedynamic ÿ (JJ)Ljava/lang/String; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: bipush 0
      // 047: istore 9
      // 049: aload 2
      // 04a: astore 10
      // 04c: astore 8
      // 04e: aload 10
      // 050: arraylength
      // 051: istore 11
      // 053: bipush 0
      // 054: istore 12
      // 056: iload 12
      // 058: iload 11
      // 05a: if_icmpge 160
      // 05d: aload 10
      // 05f: iload 12
      // 061: iaload
      // 062: istore 13
      // 064: iload 9
      // 066: lconst_0
      // 067: lload 6
      // 069: lcmp
      // 06a: ifgt 0a4
      // 06d: aload 8
      // 06f: ifnonnull 0a4
      // 072: ifeq 094
      // 075: goto 083
      // 078: ldc2_w 2233336449234992941
      // 07b: lload 6
      // 07d: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: bipush 0
      // 084: istore 9
      // 086: lload 6
      // 088: ldc2_w -4372802536264510589
      // 08b: lcmp
      // 08c: ifle 15b
      // 08f: aload 8
      // 091: ifnull 158
      // 094: iload 13
      // 096: goto 0a4
      // 099: ldc2_w 2233336449234992941
      // 09c: lload 6
      // 09e: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: aload 8
      // 0a6: ifnonnull 0d7
      // 0a9: sipush 10147
      // 0ac: ldc2_w 8592510394186587796
      // 0af: lload 6
      // 0b1: lxor
      // 0b2: invokedynamic b (IJ)I bsm=a/FZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: if_icmpne 0e5
      // 0ba: goto 0c8
      // 0bd: ldc2_w 2233336449234992941
      // 0c0: lload 6
      // 0c2: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: bipush 1
      // 0c9: goto 0d7
      // 0cc: ldc2_w 2233336449234992941
      // 0cf: lload 6
      // 0d1: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: athrow
      // 0d7: istore 9
      // 0d9: lconst_0
      // 0da: lload 6
      // 0dc: lcmp
      // 0dd: ifge 15b
      // 0e0: aload 8
      // 0e2: ifnull 158
      // 0e5: aload 0
      // 0e6: iload 13
      // 0e8: invokevirtual a/FZ.H (I)La/OW;
      // 0eb: astore 14
      // 0ed: lload 6
      // 0ef: lconst_1
      // 0f0: lcmp
      // 0f1: iflt 115
      // 0f4: aload 14
      // 0f6: ifnonnull 115
      // 0f9: aload 8
      // 0fb: lload 6
      // 0fd: ldc2_w 6804903389309480338
      // 100: lcmp
      // 101: ifgt 15d
      // 104: ifnull 158
      // 107: goto 115
      // 10a: ldc2_w 2233336449234992941
      // 10d: lload 6
      // 10f: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: iload 3
      // 116: aload 8
      // 118: ifnonnull 157
      // 11b: goto 129
      // 11e: ldc2_w 2233336449234992941
      // 121: lload 6
      // 123: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: athrow
      // 129: iflt 149
      // 12c: goto 13a
      // 12f: ldc2_w 2233336449234992941
      // 132: lload 6
      // 134: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/FZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: athrow
      // 13a: fload 4
      // 13c: aload 0
      // 13d: iload 3
      // 13e: iload 13
      // 140: invokevirtual a/FZ.f (II)F
      // 143: fload 5
      // 145: fmul
      // 146: fadd
      // 147: fstore 4
      // 149: fload 4
      // 14b: aload 14
      // 14d: fload 5
      // 14f: invokevirtual a/OW.S (F)F
      // 152: fadd
      // 153: fstore 4
      // 155: iload 13
      // 157: istore 3
      // 158: iinc 12 1
      // 15b: aload 8
      // 15d: ifnull 056
      // 160: new a/eN
      // 163: dup
      // 164: fload 4
      // 166: iload 3
      // 167: invokespecial a/eN.<init> (FI)V
      // 16a: areturn
      // try (55 -> 63): 64 a/Pl
      // try (74 -> 77): 78 a/Pl
      // try (82 -> 90): 91 a/Pl
      // try (84 -> 96): 97 a/Pl
      // try (116 -> 124): 125 a/Pl
      // try (118 -> 132): 133 a/Pl
      // try (129 -> 138): 139 a/Pl
   }

   static {
      long var16 = a ^ 6745658719875L;
      a();
      Cipher var5;
      Cipher var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var11 = new long[10];
      int var8 = 0;
      String var9 = "r\u008bPXj1wÃK{2V¸Âc\u0094\u0004\u0010/ì\u0014BèoP×UjìO\u0084&.(\u001d\u0015ò¿\u00046yï\u008dxh0§Íì{Ïx²\u0012\u007f\u001f\u0002mm:;\u0091¢e";
      int var10 = "r\u008bPXj1wÃK{2V¸Âc\u0094\u0004\u0010/ì\u0014BèoP×UjìO\u0084&.(\u001d\u0015ò¿\u00046yï\u008dxh0§Íì{Ïx²\u0012\u007f\u001f\u0002mm:;\u0091¢e"
         .length();
      byte var7 = 0;

      label33:
      while (true) {
         int var10001 = var7;
         var7 += 8;
         byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
         long[] var19 = var11;
         var10001 = var8++;
         long var24 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var28 = -1;

         while (true) {
            long var13 = var24;
            byte[] var15 = var5.doFinal(
               new byte[]{
                  (byte)(var13 >>> 56),
                  (byte)(var13 >>> 48),
                  (byte)(var13 >>> 40),
                  (byte)(var13 >>> 32),
                  (byte)(var13 >>> 24),
                  (byte)(var13 >>> 16),
                  (byte)(var13 >>> 8),
                  (byte)var13
               }
            );
            long var31 = (var15[0] & 255L) << 56
               | (var15[1] & 255L) << 48
               | (var15[2] & 255L) << 40
               | (var15[3] & 255L) << 32
               | (var15[4] & 255L) << 24
               | (var15[5] & 255L) << 16
               | (var15[6] & 255L) << 8
               | var15[7] & 255L;
            switch (var28) {
               case 0:
                  var19[var10001] = var31;
                  if (var7 >= var10) {
                     c = var11;
                     d = new ConcurrentHashMap();
                     T = a<"b">(15078, var16 ^ 4234153945195448680L);
                     w = a<"b">(7925, var16 ^ 8071542170851356029L);
                     J = a<"b">(15078, var16 ^ 4234153945195448680L);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -3713593432196995274L;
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
                     long var27 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     byte var23 = -1;
                     f = var27;
                     v = new OW(new float[a<"b">(27345, 5706901143567391064L ^ var16)]);
                     return;
                  }
                  break;
               default:
                  var19[var10001] = var31;
                  if (var7 < var10) {
                     continue label33;
                  }

                  var9 = "Âóõî\b\u0007{¼+\u0006Û¶¢>Âc";
                  var10 = "Âóõî\b\u0007{¼+\u0006Û¶¢>Âc".length();
                  var7 = 0;
            }

            byte var22 = var7;
            var7 += 8;
            var12 = var9.substring(var22, var7).getBytes("ISO-8859-1");
            var19 = var11;
            var10001 = var8++;
            var24 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            var28 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 26563;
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
         throw new RuntimeException("a/FZ", var15);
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
         throw new RuntimeException("a/FZ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 14;
         case 1 -> 46;
         case 2 -> 47;
         case 3 -> 11;
         case 4 -> 10;
         case 5 -> 32;
         case 6 -> 25;
         case 7 -> 9;
         case 8 -> 38;
         case 9 -> 41;
         case 10 -> 36;
         case 11 -> 21;
         case 12 -> 3;
         case 13 -> 22;
         case 14 -> 23;
         case 15 -> 30;
         case 16 -> 54;
         case 17 -> 53;
         case 18 -> 40;
         case 19 -> 51;
         case 20 -> 63;
         case 21 -> 61;
         case 22 -> 33;
         case 23 -> 15;
         case 24 -> 27;
         case 25 -> 28;
         case 26 -> 12;
         case 27 -> 2;
         case 28 -> 50;
         case 29 -> 0;
         case 30 -> 39;
         case 31 -> 1;
         case 32 -> 7;
         case 33 -> 13;
         case 34 -> 42;
         case 35 -> 44;
         case 36 -> 18;
         case 37 -> 24;
         case 38 -> 62;
         case 39 -> 57;
         case 40 -> 29;
         case 41 -> 45;
         case 42 -> 55;
         case 43 -> 37;
         case 44 -> 43;
         case 45 -> 5;
         case 46 -> 6;
         case 47 -> 16;
         case 48 -> 60;
         case 49 -> 17;
         case 50 -> 8;
         case 51 -> 31;
         case 52 -> 56;
         case 53 -> 26;
         case 54 -> 35;
         case 55 -> 34;
         case 56 -> 48;
         case 57 -> 52;
         case 58 -> 59;
         case 59 -> 19;
         case 60 -> 58;
         case 61 -> 20;
         case 62 -> 49;
         default -> 4;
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

      j[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      i[0] = "@a\u001dd";
      i[1] = "wg&3NS|h7|3Koo>5";
      i[2] = "TW$\u0005";
      i[3] = "\u007fc^=";
      i[4] = "\nbG]";
      i[5] = boolean.class;
      j[5] = "java/lang/Boolean";
      i[6] = void.class;
      j[6] = "java/lang/Void";
      i[7] = "D-<\u000bf\u0001O\"-D\u0007\u000fD))\u001e";
      i[8] = "J#W!z\u0007R ^F|vXc\\~`\u0016Ur\u0005F";
      i[9] = "D\"m[_\\M6sP W}h+OQE\u00064*\u0006B>GnfO[E\u001bo/\\ ";
      i[10] = "yZX5\u0011BzI[$cVC\u0013D!\rD%\u0012Z.\u001a.\u007fC\r9Z\u0017,MS&c";
      i[11] = "HEj4xNKVi%\nBr\fv dH\u0014\rh/s\"";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, FZ.class.getClassLoader());
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            i[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  i[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(496225502200361L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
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
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(496225502200361L, 0L);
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
                  i[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(496225502200361L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Y' && var8 != 'y' && var8 != 249 && var8 != 196) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 199) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 255) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'y') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 249) {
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
         throw new RuntimeException("a/FZ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
