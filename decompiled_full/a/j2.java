package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentMap;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class j2 {
   private static int F;
   private static int N;
   private final NL i;
   private final au b = new au();
   private final jB T = new jB();
   private final wg E = new wg();
   private static long a;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map e;
   private static Object[] f;
   private static String[] g;

   j2(NL var1) {
      this.i = Objects.requireNonNull(var1, null);
   }

   native boolean h(Object[] var1);

   boolean J(Object[] param1) {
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
      // 04: checkcast a/bf
      // 07: astore 2
      // 08: dup
      // 09: bipush 3
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 4
      // 13: dup
      // 14: bipush 4
      // 15: aaload
      // 16: checkcast a/wX
      // 19: astore 3
      // 1a: dup
      // 1b: bipush 2
      // 1c: aaload
      // 1d: checkcast a/ST
      // 20: astore 7
      // 22: dup
      // 23: bipush 1
      // 24: aaload
      // 25: checkcast a/tt
      // 28: astore 6
      // 2a: pop
      // 2b: getstatic a/j2.a J
      // 2e: lload 4
      // 30: lxor
      // 31: lstore 4
      // 33: lload 4
      // 35: dup2
      // 36: ldc2_w 40829791807264
      // 39: lxor
      // 3a: lstore 8
      // 3c: pop2
      // 3d: ldc2_w 5680835093377964199
      // 40: lload 4
      // 42: invokedynamic Æ (JJ)[Ljava/lang/String; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: astore 10
      // 49: aload 7
      // 4b: ldc2_w 5679805284352179950
      // 4e: lload 4
      // 50: invokedynamic ø (Ljava/lang/Object;JJ)Z bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: aload 10
      // 57: ifnonnull d9
      // 5a: ifne d8
      // 5d: goto 6b
      // 60: ldc2_w 5679112915578820883
      // 63: lload 4
      // 65: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: aload 0
      // 6c: aload 2
      // 6d: aload 6
      // 6f: aload 7
      // 71: ldc2_w 5677866871458912581
      // 74: lload 4
      // 76: invokedynamic ø (Ljava/lang/Object;JJ)La/wX; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: aload 7
      // 7d: ldc2_w 5677768165957693518
      // 80: lload 4
      // 82: invokedynamic ø (Ljava/lang/Object;JJ)La/mz; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: lload 8
      // 89: aload 3
      // 8a: bipush 6
      // 8c: anewarray 4
      // 8f: dup_x1
      // 90: swap
      // 91: bipush 5
      // 92: swap
      // 93: aastore
      // 94: dup_x2
      // 95: dup_x2
      // 96: pop
      // 97: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9a: bipush 4
      // 9b: swap
      // 9c: aastore
      // 9d: dup_x1
      // 9e: swap
      // 9f: bipush 3
      // a0: swap
      // a1: aastore
      // a2: dup_x1
      // a3: swap
      // a4: bipush 2
      // a5: swap
      // a6: aastore
      // a7: dup_x1
      // a8: swap
      // a9: bipush 1
      // aa: swap
      // ab: aastore
      // ac: dup_x1
      // ad: swap
      // ae: bipush 0
      // af: swap
      // b0: aastore
      // b1: invokevirtual a/j2.h ([Ljava/lang/Object;)Z
      // b4: aload 10
      // b6: ifnonnull d9
      // b9: goto c7
      // bc: ldc2_w 5679112915578820883
      // bf: lload 4
      // c1: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c6: athrow
      // c7: ifeq dc
      // ca: goto d8
      // cd: ldc2_w 5679112915578820883
      // d0: lload 4
      // d2: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d7: athrow
      // d8: bipush 1
      // d9: goto dd
      // dc: bipush 0
      // dd: ireturn
      // try (42 -> 49): 50 a/Pl
      // try (48 -> 104): 105 a/Pl
      // try (54 -> 110): 111 a/Pl
   }

   private static native boolean x(Object[] var0);

   private native boolean O(Object[] var1);

   private boolean c(Object[] param1) {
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
      // 004: checkcast java/lang/Boolean
      // 007: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 00a: istore 4
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast a/tt
      // 012: astore 6
      // 014: dup
      // 015: bipush 0
      // 016: aaload
      // 017: checkcast a/bf
      // 01a: astore 2
      // 01b: dup
      // 01c: bipush 2
      // 01d: aaload
      // 01e: checkcast a/wX
      // 021: astore 3
      // 022: dup
      // 023: bipush 5
      // 024: aaload
      // 025: checkcast java/lang/Long
      // 028: invokevirtual java/lang/Long.longValue ()J
      // 02b: lstore 7
      // 02d: dup
      // 02e: bipush 3
      // 02f: aaload
      // 030: checkcast a/wX
      // 033: astore 5
      // 035: pop
      // 036: getstatic a/j2.a J
      // 039: lload 7
      // 03b: lxor
      // 03c: lstore 7
      // 03e: lload 7
      // 040: dup2
      // 041: ldc2_w 11916150218901
      // 044: lxor
      // 045: lstore 9
      // 047: dup2
      // 048: ldc2_w 77904506801102
      // 04b: lxor
      // 04c: lstore 11
      // 04e: dup2
      // 04f: ldc2_w 1327117442861
      // 052: lxor
      // 053: lstore 13
      // 055: dup2
      // 056: ldc2_w 122729094813194
      // 059: lxor
      // 05a: lstore 15
      // 05c: dup2
      // 05d: ldc2_w 9336495237343
      // 060: lxor
      // 061: lstore 17
      // 063: pop2
      // 064: ldc2_w 9057677224335371202
      // 067: lload 7
      // 069: invokedynamic Æ (JJ)[Ljava/lang/String; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: aload 0
      // 06f: getfield a/j2.b La/au;
      // 072: ldc2_w 9058400980732832181
      // 075: lload 7
      // 077: invokedynamic ø (Ljava/lang/Object;JJ)V bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: astore 23
      // 07e: aload 0
      // 07f: getfield a/j2.T La/jB;
      // 082: ldc2_w 9056992368429550986
      // 085: lload 7
      // 087: invokedynamic ø (Ljava/lang/Object;JJ)V bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: aload 0
      // 08d: lload 15
      // 08f: aload 3
      // 090: bipush 2
      // 091: anewarray 4
      // 094: dup_x1
      // 095: swap
      // 096: bipush 1
      // 097: swap
      // 098: aastore
      // 099: dup_x2
      // 09a: dup_x2
      // 09b: pop
      // 09c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09f: bipush 0
      // 0a0: swap
      // 0a1: aastore
      // 0a2: invokevirtual a/j2.p ([Ljava/lang/Object;)V
      // 0a5: aload 0
      // 0a6: getfield a/j2.b La/au;
      // 0a9: ldc2_w 9056376919503230946
      // 0ac: lload 7
      // 0ae: invokedynamic ø (Ljava/lang/Object;JJ)Z bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: ifne 635
      // 0b6: aload 0
      // 0b7: aload 23
      // 0b9: ifnonnull 109
      // 0bc: getfield a/j2.T La/jB;
      // 0bf: ldc2_w 9057538378327296285
      // 0c2: lload 7
      // 0c4: invokedynamic ø (Ljava/lang/Object;JJ)I bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: aload 23
      // 0cb: ifnonnull 63d
      // 0ce: goto 0dc
      // 0d1: ldc2_w 9058277079934741110
      // 0d4: lload 7
      // 0d6: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: sipush 9443
      // 0df: ldc2_w 3077964562373906098
      // 0e2: lload 7
      // 0e4: lxor
      // 0e5: invokedynamic u (IJ)I bsm=a/j2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: if_icmple 108
      // 0ed: goto 0fb
      // 0f0: ldc2_w 9058277079934741110
      // 0f3: lload 7
      // 0f5: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: athrow
      // 0fb: bipush 1
      // 0fc: ireturn
      // 0fd: ldc2_w 9058277079934741110
      // 100: lload 7
      // 102: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: aload 0
      // 109: getfield a/j2.b La/au;
      // 10c: ldc2_w 9058744864790331318
      // 10f: lload 7
      // 111: invokedynamic ø (Ljava/lang/Object;JJ)J bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: ldc2_w 9057350406351586276
      // 119: lload 7
      // 11b: invokedynamic Æ (JJJ)La/wX; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: astore 24
      // 122: aload 24
      // 124: ldc2_w 9057450175833761114
      // 127: lload 7
      // 129: invokedynamic ø (Ljava/lang/Object;JJ)La/wX; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: astore 25
      // 130: iload 4
      // 132: lconst_1
      // 133: lload 7
      // 135: lcmp
      // 136: ifge 1d3
      // 139: aload 23
      // 13b: ifnonnull 1d3
      // 13e: ifeq 198
      // 141: goto 14f
      // 144: ldc2_w 9058277079934741110
      // 147: lload 7
      // 149: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: athrow
      // 14f: aload 0
      // 150: getfield a/j2.i La/NL;
      // 153: lload 7
      // 155: lconst_1
      // 156: lcmp
      // 157: iflt 1e7
      // 15a: aload 23
      // 15c: ifnonnull 1e7
      // 15f: goto 16d
      // 162: ldc2_w 9058277079934741110
      // 165: lload 7
      // 167: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: athrow
      // 16d: aload 25
      // 16f: ldc2_w 9055657739281667054
      // 172: lload 7
      // 174: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: ifne 1e3
      // 17c: goto 18a
      // 17f: ldc2_w 9058277079934741110
      // 182: lload 7
      // 184: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: athrow
      // 18a: goto 1d6
      // 18d: ldc2_w 9058277079934741110
      // 190: lload 7
      // 192: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: athrow
      // 198: aload 0
      // 199: aload 23
      // 19b: lconst_1
      // 19c: lload 7
      // 19e: lcmp
      // 19f: ifgt 1c2
      // 1a2: ifnonnull 1e4
      // 1a5: aload 6
      // 1a7: aload 25
      // 1a9: lload 9
      // 1ab: bipush 3
      // 1ac: anewarray 4
      // 1af: dup_x2
      // 1b0: dup_x2
      // 1b1: pop
      // 1b2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b5: bipush 2
      // 1b6: swap
      // 1b7: aastore
      // 1b8: dup_x1
      // 1b9: swap
      // 1ba: bipush 1
      // 1bb: swap
      // 1bc: aastore
      // 1bd: dup_x1
      // 1be: swap
      // 1bf: bipush 0
      // 1c0: swap
      // 1c1: aastore
      // 1c2: invokevirtual a/j2.Q ([Ljava/lang/Object;)Z
      // 1c5: goto 1d3
      // 1c8: ldc2_w 9058277079934741110
      // 1cb: lload 7
      // 1cd: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: athrow
      // 1d3: ifeq 1e3
      // 1d6: bipush 1
      // 1d7: ireturn
      // 1d8: ldc2_w 9058277079934741110
      // 1db: lload 7
      // 1dd: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: athrow
      // 1e3: aload 0
      // 1e4: getfield a/j2.i La/NL;
      // 1e7: aload 25
      // 1e9: ldc2_w 9055657739281667054
      // 1ec: lload 7
      // 1ee: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: lload 7
      // 1f5: lconst_1
      // 1f6: lcmp
      // 1f7: ifle 23f
      // 1fa: aload 23
      // 1fc: ifnonnull 23f
      // 1ff: ifeq 2c0
      // 202: goto 210
      // 205: ldc2_w 9058277079934741110
      // 208: lload 7
      // 20a: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20f: athrow
      // 210: aload 25
      // 212: aload 23
      // 214: ifnonnull 288
      // 217: goto 225
      // 21a: ldc2_w 9058277079934741110
      // 21d: lload 7
      // 21f: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: athrow
      // 225: aload 5
      // 227: ldc2_w 9058661154315980035
      // 22a: lload 7
      // 22c: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: goto 23f
      // 234: ldc2_w 9058277079934741110
      // 237: lload 7
      // 239: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23e: athrow
      // 23f: ifne 2c0
      // 242: aload 0
      // 243: lload 17
      // 245: aload 2
      // 246: aload 24
      // 248: aload 5
      // 24a: aload 25
      // 24c: bipush 0
      // 24d: bipush 6
      // 24f: anewarray 4
      // 252: dup_x1
      // 253: swap
      // 254: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 257: bipush 5
      // 258: swap
      // 259: aastore
      // 25a: dup_x1
      // 25b: swap
      // 25c: bipush 4
      // 25d: swap
      // 25e: aastore
      // 25f: dup_x1
      // 260: swap
      // 261: bipush 3
      // 262: swap
      // 263: aastore
      // 264: dup_x1
      // 265: swap
      // 266: bipush 2
      // 267: swap
      // 268: aastore
      // 269: dup_x1
      // 26a: swap
      // 26b: bipush 1
      // 26c: swap
      // 26d: aastore
      // 26e: dup_x2
      // 26f: dup_x2
      // 270: pop
      // 271: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 274: bipush 0
      // 275: swap
      // 276: aastore
      // 277: invokevirtual a/j2.K ([Ljava/lang/Object;)La/wX;
      // 27a: goto 288
      // 27d: ldc2_w 9058277079934741110
      // 280: lload 7
      // 282: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: athrow
      // 288: astore 26
      // 28a: lload 7
      // 28c: ldc2_w 3534597604220777763
      // 28f: lcmp
      // 290: ifge 2b2
      // 293: aload 26
      // 295: ifnull 2c0
      // 298: aload 0
      // 299: lload 15
      // 29b: aload 26
      // 29d: bipush 2
      // 29e: anewarray 4
      // 2a1: dup_x1
      // 2a2: swap
      // 2a3: bipush 1
      // 2a4: swap
      // 2a5: aastore
      // 2a6: dup_x2
      // 2a7: dup_x2
      // 2a8: pop
      // 2a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ac: bipush 0
      // 2ad: swap
      // 2ae: aastore
      // 2af: invokevirtual a/j2.p ([Ljava/lang/Object;)V
      // 2b2: goto 2c0
      // 2b5: ldc2_w 9058277079934741110
      // 2b8: lload 7
      // 2ba: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bf: athrow
      // 2c0: ldc2_w 9056197023171499085
      // 2c3: lload 7
      // 2c5: invokedynamic Ì (JJ)La/Ca; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ca: ldc2_w 9058320283526317306
      // 2cd: lload 7
      // 2cf: invokedynamic ø (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d4: astore 26
      // 2d6: aload 26
      // 2d8: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 2dd: ifeq 627
      // 2e0: aload 26
      // 2e2: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2e7: checkcast a/iq
      // 2ea: astore 27
      // 2ec: aload 23
      // 2ee: ifnonnull 0a5
      // 2f1: aload 24
      // 2f3: aload 27
      // 2f5: ldc2_w 9055765647032121555
      // 2f8: lload 7
      // 2fa: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)La/wX; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ff: lconst_1
      // 300: lload 7
      // 302: lcmp
      // 303: ifgt 12e
      // 306: astore 28
      // 308: aload 0
      // 309: aload 2
      // 30a: aload 28
      // 30c: aload 5
      // 30e: aconst_null
      // 30f: aload 23
      // 311: ifnonnull 46a
      // 314: astore 19
      // 316: astore 20
      // 318: astore 21
      // 31a: lload 7
      // 31c: lconst_1
      // 31d: lcmp
      // 31e: ifle 432
      // 321: lload 11
      // 323: aload 21
      // 325: aload 20
      // 327: aload 19
      // 329: bipush 5
      // 32a: anewarray 4
      // 32d: dup_x1
      // 32e: swap
      // 32f: bipush 4
      // 330: swap
      // 331: aastore
      // 332: dup_x1
      // 333: swap
      // 334: bipush 3
      // 335: swap
      // 336: aastore
      // 337: dup_x1
      // 338: swap
      // 339: bipush 2
      // 33a: swap
      // 33b: aastore
      // 33c: dup_x2
      // 33d: dup_x2
      // 33e: pop
      // 33f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 342: bipush 1
      // 343: swap
      // 344: aastore
      // 345: dup_x1
      // 346: swap
      // 347: bipush 0
      // 348: swap
      // 349: aastore
      // 34a: invokevirtual a/j2.b ([Ljava/lang/Object;)Z
      // 34d: ifeq 430
      // 350: aload 0
      // 351: aload 2
      // 352: aload 28
      // 354: lload 7
      // 356: lconst_0
      // 357: lcmp
      // 358: ifle 44d
      // 35b: ldc2_w 9055926026774188620
      // 35e: lload 7
      // 360: invokedynamic ø (Ljava/lang/Object;JJ)La/wX; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 365: aload 23
      // 367: ifnonnull 44d
      // 36a: goto 378
      // 36d: ldc2_w 9058277079934741110
      // 370: lload 7
      // 372: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 377: athrow
      // 378: aload 5
      // 37a: aconst_null
      // 37b: astore 19
      // 37d: astore 20
      // 37f: lload 7
      // 381: lconst_0
      // 382: lcmp
      // 383: iflt 43f
      // 386: astore 21
      // 388: lload 11
      // 38a: aload 21
      // 38c: aload 20
      // 38e: aload 19
      // 390: bipush 5
      // 391: anewarray 4
      // 394: dup_x1
      // 395: swap
      // 396: bipush 4
      // 397: swap
      // 398: aastore
      // 399: dup_x1
      // 39a: swap
      // 39b: bipush 3
      // 39c: swap
      // 39d: aastore
      // 39e: dup_x1
      // 39f: swap
      // 3a0: bipush 2
      // 3a1: swap
      // 3a2: aastore
      // 3a3: dup_x2
      // 3a4: dup_x2
      // 3a5: pop
      // 3a6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3a9: bipush 1
      // 3aa: swap
      // 3ab: aastore
      // 3ac: dup_x1
      // 3ad: swap
      // 3ae: bipush 0
      // 3af: swap
      // 3b0: aastore
      // 3b1: invokevirtual a/j2.b ([Ljava/lang/Object;)Z
      // 3b4: ifeq 430
      // 3b7: aload 0
      // 3b8: lload 17
      // 3ba: aload 2
      // 3bb: aload 28
      // 3bd: aload 5
      // 3bf: aconst_null
      // 3c0: bipush 0
      // 3c1: bipush 6
      // 3c3: anewarray 4
      // 3c6: dup_x1
      // 3c7: swap
      // 3c8: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 3cb: bipush 5
      // 3cc: swap
      // 3cd: aastore
      // 3ce: dup_x1
      // 3cf: swap
      // 3d0: bipush 4
      // 3d1: swap
      // 3d2: aastore
      // 3d3: dup_x1
      // 3d4: swap
      // 3d5: bipush 3
      // 3d6: swap
      // 3d7: aastore
      // 3d8: dup_x1
      // 3d9: swap
      // 3da: bipush 2
      // 3db: swap
      // 3dc: aastore
      // 3dd: dup_x1
      // 3de: swap
      // 3df: bipush 1
      // 3e0: swap
      // 3e1: aastore
      // 3e2: dup_x2
      // 3e3: dup_x2
      // 3e4: pop
      // 3e5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3e8: bipush 0
      // 3e9: swap
      // 3ea: aastore
      // 3eb: invokevirtual a/j2.K ([Ljava/lang/Object;)La/wX;
      // 3ee: astore 29
      // 3f0: lconst_0
      // 3f1: lload 7
      // 3f3: lcmp
      // 3f4: ifge 424
      // 3f7: aload 29
      // 3f9: ifnull 424
      // 3fc: aload 0
      // 3fd: lload 15
      // 3ff: aload 29
      // 401: bipush 2
      // 402: anewarray 4
      // 405: dup_x1
      // 406: swap
      // 407: bipush 1
      // 408: swap
      // 409: aastore
      // 40a: dup_x2
      // 40b: dup_x2
      // 40c: pop
      // 40d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 410: bipush 0
      // 411: swap
      // 412: aastore
      // 413: invokevirtual a/j2.p ([Ljava/lang/Object;)V
      // 416: goto 424
      // 419: ldc2_w 9058277079934741110
      // 41c: lload 7
      // 41e: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 423: athrow
      // 424: aload 23
      // 426: lconst_0
      // 427: lload 7
      // 429: lcmp
      // 42a: ifge 624
      // 42d: ifnull 622
      // 430: aload 0
      // 431: aload 2
      // 432: aload 24
      // 434: bipush 2
      // 435: ldc2_w 9056854241458298867
      // 438: lload 7
      // 43a: invokedynamic ø (Ljava/lang/Object;IJJ)La/wX; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43f: goto 44d
      // 442: ldc2_w 9058277079934741110
      // 445: lload 7
      // 447: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44c: athrow
      // 44d: aload 5
      // 44f: lconst_0
      // 450: lload 7
      // 452: lcmp
      // 453: ifge 4da
      // 456: aload 23
      // 458: ifnonnull 4d7
      // 45b: aconst_null
      // 45c: goto 46a
      // 45f: ldc2_w 9058277079934741110
      // 462: lload 7
      // 464: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 469: athrow
      // 46a: astore 19
      // 46c: astore 20
      // 46e: astore 21
      // 470: lload 7
      // 472: lconst_1
      // 473: lcmp
      // 474: ifle 4a8
      // 477: lload 11
      // 479: aload 21
      // 47b: aload 20
      // 47d: aload 19
      // 47f: bipush 5
      // 480: anewarray 4
      // 483: dup_x1
      // 484: swap
      // 485: bipush 4
      // 486: swap
      // 487: aastore
      // 488: dup_x1
      // 489: swap
      // 48a: bipush 3
      // 48b: swap
      // 48c: aastore
      // 48d: dup_x1
      // 48e: swap
      // 48f: bipush 2
      // 490: swap
      // 491: aastore
      // 492: dup_x2
      // 493: dup_x2
      // 494: pop
      // 495: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 498: bipush 1
      // 499: swap
      // 49a: aastore
      // 49b: dup_x1
      // 49c: swap
      // 49d: bipush 0
      // 49e: swap
      // 49f: aastore
      // 4a0: invokevirtual a/j2.b ([Ljava/lang/Object;)Z
      // 4a3: ifeq 622
      // 4a6: aload 0
      // 4a7: aload 2
      // 4a8: aload 28
      // 4aa: aload 23
      // 4ac: ifnonnull 531
      // 4af: goto 4bd
      // 4b2: ldc2_w 9058277079934741110
      // 4b5: lload 7
      // 4b7: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bc: athrow
      // 4bd: ldc2_w 9055926026774188620
      // 4c0: lload 7
      // 4c2: invokedynamic ø (Ljava/lang/Object;JJ)La/wX; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c7: aload 5
      // 4c9: goto 4d7
      // 4cc: ldc2_w 9058277079934741110
      // 4cf: lload 7
      // 4d1: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d6: athrow
      // 4d7: aconst_null
      // 4d8: astore 19
      // 4da: astore 20
      // 4dc: lconst_0
      // 4dd: lload 7
      // 4df: lcmp
      // 4e0: ifge 523
      // 4e3: astore 21
      // 4e5: lload 11
      // 4e7: aload 21
      // 4e9: aload 20
      // 4eb: aload 19
      // 4ed: bipush 5
      // 4ee: anewarray 4
      // 4f1: dup_x1
      // 4f2: swap
      // 4f3: bipush 4
      // 4f4: swap
      // 4f5: aastore
      // 4f6: dup_x1
      // 4f7: swap
      // 4f8: bipush 3
      // 4f9: swap
      // 4fa: aastore
      // 4fb: dup_x1
      // 4fc: swap
      // 4fd: bipush 2
      // 4fe: swap
      // 4ff: aastore
      // 500: dup_x2
      // 501: dup_x2
      // 502: pop
      // 503: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 506: bipush 1
      // 507: swap
      // 508: aastore
      // 509: dup_x1
      // 50a: swap
      // 50b: bipush 0
      // 50c: swap
      // 50d: aastore
      // 50e: invokevirtual a/j2.b ([Ljava/lang/Object;)Z
      // 511: ifeq 622
      // 514: aload 0
      // 515: aload 2
      // 516: aload 28
      // 518: bipush 2
      // 519: ldc2_w 9056854241458298867
      // 51c: lload 7
      // 51e: invokedynamic ø (Ljava/lang/Object;IJJ)La/wX; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 523: goto 531
      // 526: ldc2_w 9058277079934741110
      // 529: lload 7
      // 52b: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 530: athrow
      // 531: aload 5
      // 533: lconst_0
      // 534: lload 7
      // 536: lcmp
      // 537: ifge 5b0
      // 53a: aconst_null
      // 53b: aload 23
      // 53d: ifnonnull 5ae
      // 540: astore 19
      // 542: astore 20
      // 544: astore 21
      // 546: lload 11
      // 548: aload 21
      // 54a: aload 20
      // 54c: aload 19
      // 54e: bipush 5
      // 54f: anewarray 4
      // 552: dup_x1
      // 553: swap
      // 554: bipush 4
      // 555: swap
      // 556: aastore
      // 557: dup_x1
      // 558: swap
      // 559: bipush 3
      // 55a: swap
      // 55b: aastore
      // 55c: dup_x1
      // 55d: swap
      // 55e: bipush 2
      // 55f: swap
      // 560: aastore
      // 561: dup_x2
      // 562: dup_x2
      // 563: pop
      // 564: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 567: bipush 1
      // 568: swap
      // 569: aastore
      // 56a: dup_x1
      // 56b: swap
      // 56c: bipush 0
      // 56d: swap
      // 56e: aastore
      // 56f: invokevirtual a/j2.b ([Ljava/lang/Object;)Z
      // 572: ifeq 622
      // 575: aload 0
      // 576: aload 23
      // 578: lload 7
      // 57a: lconst_0
      // 57b: lcmp
      // 57c: iflt 61f
      // 57f: ifnonnull 5fd
      // 582: goto 590
      // 585: ldc2_w 9058277079934741110
      // 588: lload 7
      // 58a: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58f: athrow
      // 590: aload 2
      // 591: aload 28
      // 593: ldc2_w 9055926026774188620
      // 596: lload 7
      // 598: invokedynamic ø (Ljava/lang/Object;JJ)La/wX; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59d: aload 5
      // 59f: aconst_null
      // 5a0: goto 5ae
      // 5a3: ldc2_w 9058277079934741110
      // 5a6: lload 7
      // 5a8: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ad: athrow
      // 5ae: astore 19
      // 5b0: astore 20
      // 5b2: astore 21
      // 5b4: astore 22
      // 5b6: lload 7
      // 5b8: lconst_0
      // 5b9: lcmp
      // 5ba: ifle 5ef
      // 5bd: lload 13
      // 5bf: aload 22
      // 5c1: aload 21
      // 5c3: aload 20
      // 5c5: aload 19
      // 5c7: bipush 5
      // 5c8: anewarray 4
      // 5cb: dup_x1
      // 5cc: swap
      // 5cd: bipush 4
      // 5ce: swap
      // 5cf: aastore
      // 5d0: dup_x1
      // 5d1: swap
      // 5d2: bipush 3
      // 5d3: swap
      // 5d4: aastore
      // 5d5: dup_x1
      // 5d6: swap
      // 5d7: bipush 2
      // 5d8: swap
      // 5d9: aastore
      // 5da: dup_x1
      // 5db: swap
      // 5dc: bipush 1
      // 5dd: swap
      // 5de: aastore
      // 5df: dup_x2
      // 5e0: dup_x2
      // 5e1: pop
      // 5e2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5e5: bipush 0
      // 5e6: swap
      // 5e7: aastore
      // 5e8: invokevirtual a/j2.I ([Ljava/lang/Object;)Z
      // 5eb: ifeq 622
      // 5ee: aload 0
      // 5ef: goto 5fd
      // 5f2: ldc2_w 9058277079934741110
      // 5f5: lload 7
      // 5f7: invokedynamic Æ (Ljava/lang/Object;JJ)La/Pl; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fc: athrow
      // 5fd: aload 28
      // 5ff: ldc2_w 9055926026774188620
      // 602: lload 7
      // 604: invokedynamic ø (Ljava/lang/Object;JJ)La/wX; bsm=a/j2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 609: lload 15
      // 60b: dup2_x1
      // 60c: pop2
      // 60d: bipush 2
      // 60e: anewarray 4
      // 611: dup_x1
      // 612: swap
      // 613: bipush 1
      // 614: swap
      // 615: aastore
      // 616: dup_x2
      // 617: dup_x2
      // 618: pop
      // 619: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 61c: bipush 0
      // 61d: swap
      // 61e: aastore
      // 61f: invokevirtual a/j2.p ([Ljava/lang/Object;)V
      // 622: aload 23
      // 624: ifnull 2d6
      // 627: ldc2_w -2857158618044295339
      // 62a: lload 7
      // 62c: lcmp
      // 62d: ifge 0a5
      // 630: aload 23
      // 632: ifnull 0a5
      // 635: lload 7
      // 637: lconst_1
      // 638: lcmp
      // 639: iflt 0b6
      // 63c: bipush 0
      // 63d: ireturn
      // try (98 -> 107): 108 a/Pl
      // try (101 -> 118): 119 a/Pl
      // try (112 -> 125): 125 a/Pl
      // try (143 -> 151): 152 a/Pl
      // try (150 -> 164): 165 a/Pl
      // try (156 -> 174): 175 a/Pl
      // try (169 -> 180): 180 a/Pl
      // try (184 -> 214): 215 a/Pl
      // try (219 -> 222): 222 a/Pl
      // try (228 -> 239): 240 a/Pl
      // try (238 -> 247): 248 a/Pl
      // try (244 -> 256): 257 a/Pl
      // try (261 -> 305): 306 a/Pl
      // try (315 -> 335): 336 a/Pl
      // try (380 -> 427): 428 a/Pl
      // try (524 -> 544): 545 a/Pl
      // try (549 -> 562): 563 a/Pl
      // try (567 -> 575): 576 a/Pl
      // try (587 -> 627): 628 a/Pl
      // try (622 -> 636): 637 a/Pl
      // try (649 -> 691): 692 a/Pl
      // try (707 -> 749): 750 a/Pl
      // try (742 -> 761): 762 a/Pl
      // try (774 -> 811): 812 a/Pl
   }

   private native @Nullable wX K(Object[] var1);

   private native boolean A(Object[] var1);

   private native boolean I(Object[] var1);

   private native boolean Q(Object[] var1);

   private native void p(Object[] var1);

   private native boolean b(Object[] var1);

   static {
      Loader.initClass(j2.class);
      _7935192444257030812c11668d75ea5f();
   }

   private static native Pl a(Pl var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int a(long var0, long var2);

   private static native void a();

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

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
            var12 = b(1658565167856794L, 0L);
         }
      }
   }

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _7935192444257030812c11668d75ea5f();
}
