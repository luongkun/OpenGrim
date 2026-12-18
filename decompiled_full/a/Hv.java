package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class Hv {
   private static long a;
   private static Object[] b;
   private static String[] c;

   static boolean p(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast a/bf
      // 007: astore 5
      // 009: dup
      // 00a: bipush 3
      // 00b: aaload
      // 00c: checkcast a/wX
      // 00f: astore 4
      // 011: dup
      // 012: bipush 2
      // 013: aaload
      // 014: checkcast a/tt
      // 017: astore 1
      // 018: dup
      // 019: bipush 0
      // 01a: aaload
      // 01b: checkcast java/lang/Long
      // 01e: invokevirtual java/lang/Long.longValue ()J
      // 021: lstore 2
      // 022: pop
      // 023: getstatic a/Hv.a J
      // 026: lload 2
      // 027: lxor
      // 028: lstore 2
      // 029: lload 2
      // 02a: dup2
      // 02b: ldc2_w 126083956763067
      // 02e: lxor
      // 02f: lstore 6
      // 031: dup2
      // 032: ldc2_w 66910789056370
      // 035: lxor
      // 036: lstore 8
      // 038: pop2
      // 039: ldc2_w -1327194139593588616
      // 03c: lload 2
      // 03d: invokedynamic H (JJ)[Ljava/lang/String; bsm=a/Hv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: new java/util/HashSet
      // 045: dup
      // 046: invokespecial java/util/HashSet.<init> ()V
      // 049: astore 11
      // 04b: new java/util/ArrayDeque
      // 04e: dup
      // 04f: invokespecial java/util/ArrayDeque.<init> ()V
      // 052: astore 12
      // 054: aload 11
      // 056: aload 4
      // 058: ldc2_w -1326083510312702455
      // 05b: lload 2
      // 05c: invokedynamic æ (Ljava/lang/Object;JJ)La/wX; bsm=a/Hv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 066: pop
      // 067: aload 12
      // 069: aload 4
      // 06b: ldc2_w -1326083510312702455
      // 06e: lload 2
      // 06f: invokedynamic æ (Ljava/lang/Object;JJ)La/wX; bsm=a/Hv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: invokevirtual java/util/ArrayDeque.add (Ljava/lang/Object;)Z
      // 077: pop
      // 078: astore 10
      // 07a: aload 12
      // 07c: invokevirtual java/util/ArrayDeque.isEmpty ()Z
      // 07f: ifne 268
      // 082: aload 12
      // 084: invokevirtual java/util/ArrayDeque.poll ()Ljava/lang/Object;
      // 087: checkcast a/wX
      // 08a: astore 13
      // 08c: lload 6
      // 08e: aload 5
      // 090: aload 1
      // 091: aload 13
      // 093: ldc2_w -1327389992240407537
      // 096: lload 2
      // 097: invokedynamic æ (Ljava/lang/Object;JJ)La/wX; bsm=a/Hv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: bipush 4
      // 09d: anewarray 4
      // 0a0: dup_x1
      // 0a1: swap
      // 0a2: bipush 3
      // 0a3: swap
      // 0a4: aastore
      // 0a5: dup_x1
      // 0a6: swap
      // 0a7: bipush 2
      // 0a8: swap
      // 0a9: aastore
      // 0aa: dup_x1
      // 0ab: swap
      // 0ac: bipush 1
      // 0ad: swap
      // 0ae: aastore
      // 0af: dup_x2
      // 0b0: dup_x2
      // 0b1: pop
      // 0b2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b5: bipush 0
      // 0b6: swap
      // 0b7: aastore
      // 0b8: invokestatic a/Hv.U ([Ljava/lang/Object;)Z
      // 0bb: aload 10
      // 0bd: ifnonnull 269
      // 0c0: aload 10
      // 0c2: ifnonnull 0d6
      // 0c5: ifeq 0d7
      // 0c8: goto 0d5
      // 0cb: ldc2_w -1326129355872539075
      // 0ce: lload 2
      // 0cf: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: bipush 1
      // 0d6: ireturn
      // 0d7: aload 1
      // 0d8: aload 13
      // 0da: ldc2_w -1326527245862805917
      // 0dd: lload 2
      // 0de: invokedynamic æ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i9; bsm=a/Hv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: astore 14
      // 0e5: ldc2_w -1325436943205108599
      // 0e8: lload 2
      // 0e9: invokedynamic H (JJ)[La/iq; bsm=a/Hv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: astore 15
      // 0f0: aload 15
      // 0f2: arraylength
      // 0f3: istore 16
      // 0f5: bipush 0
      // 0f6: istore 17
      // 0f8: iload 17
      // 0fa: iload 16
      // 0fc: if_icmpge 25d
      // 0ff: aload 15
      // 101: iload 17
      // 103: aaload
      // 104: astore 18
      // 106: aload 13
      // 108: aload 18
      // 10a: ldc2_w -1325564812629324949
      // 10d: lload 2
      // 10e: invokedynamic æ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/wX; bsm=a/Hv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: aload 10
      // 115: ifnonnull 08a
      // 118: astore 19
      // 11a: aload 5
      // 11c: lconst_0
      // 11d: lload 2
      // 11e: lcmp
      // 11f: ifge 087
      // 122: aload 19
      // 124: ldc2_w -1326186174384708761
      // 127: lload 2
      // 128: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Hv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: aload 10
      // 12f: ifnonnull 1aa
      // 132: ifeq 196
      // 135: goto 142
      // 138: ldc2_w -1326129355872539075
      // 13b: lload 2
      // 13c: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: athrow
      // 142: aload 14
      // 144: aload 18
      // 146: lload 8
      // 148: bipush 3
      // 149: anewarray 4
      // 14c: dup_x2
      // 14d: dup_x2
      // 14e: pop
      // 14f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 152: bipush 2
      // 153: swap
      // 154: aastore
      // 155: dup_x1
      // 156: swap
      // 157: bipush 1
      // 158: swap
      // 159: aastore
      // 15a: dup_x1
      // 15b: swap
      // 15c: bipush 0
      // 15d: swap
      // 15e: aastore
      // 15f: invokestatic a/Hv.m ([Ljava/lang/Object;)Z
      // 162: lload 2
      // 163: lconst_0
      // 164: lcmp
      // 165: iflt 1aa
      // 168: aload 10
      // 16a: ifnonnull 1aa
      // 16d: goto 17a
      // 170: ldc2_w -1326129355872539075
      // 173: lload 2
      // 174: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: athrow
      // 17a: ifeq 196
      // 17d: goto 18a
      // 180: ldc2_w -1326129355872539075
      // 183: lload 2
      // 184: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: athrow
      // 18a: bipush 1
      // 18b: ireturn
      // 18c: ldc2_w -1326129355872539075
      // 18f: lload 2
      // 190: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: athrow
      // 196: aload 18
      // 198: ldc2_w -1325711225566106392
      // 19b: lload 2
      // 19c: invokedynamic æ (Ljava/lang/Object;JJ)La/CU; bsm=a/Hv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: ldc2_w -1327019417793502724
      // 1a4: lload 2
      // 1a5: invokedynamic æ (Ljava/lang/Object;JJ)Z bsm=a/Hv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: aload 10
      // 1ac: lload 2
      // 1ad: ldc2_w -6544264628639530390
      // 1b0: lcmp
      // 1b1: ifle 1fc
      // 1b4: ifnonnull 1fa
      // 1b7: ifeq 255
      // 1ba: goto 1c7
      // 1bd: ldc2_w -1326129355872539075
      // 1c0: lload 2
      // 1c1: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: athrow
      // 1c7: lload 6
      // 1c9: aload 5
      // 1cb: aload 1
      // 1cc: aload 19
      // 1ce: bipush 4
      // 1cf: anewarray 4
      // 1d2: dup_x1
      // 1d3: swap
      // 1d4: bipush 3
      // 1d5: swap
      // 1d6: aastore
      // 1d7: dup_x1
      // 1d8: swap
      // 1d9: bipush 2
      // 1da: swap
      // 1db: aastore
      // 1dc: dup_x1
      // 1dd: swap
      // 1de: bipush 1
      // 1df: swap
      // 1e0: aastore
      // 1e1: dup_x2
      // 1e2: dup_x2
      // 1e3: pop
      // 1e4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e7: bipush 0
      // 1e8: swap
      // 1e9: aastore
      // 1ea: invokestatic a/Hv.U ([Ljava/lang/Object;)Z
      // 1ed: goto 1fa
      // 1f0: ldc2_w -1326129355872539075
      // 1f3: lload 2
      // 1f4: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: athrow
      // 1fa: aload 10
      // 1fc: lconst_0
      // 1fd: lload 2
      // 1fe: lcmp
      // 1ff: ifgt 22d
      // 202: ifnonnull 22b
      // 205: ifeq 255
      // 208: goto 215
      // 20b: ldc2_w -1326129355872539075
      // 20e: lload 2
      // 20f: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: athrow
      // 215: aload 11
      // 217: aload 19
      // 219: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 21e: goto 22b
      // 221: ldc2_w -1326129355872539075
      // 224: lload 2
      // 225: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: athrow
      // 22b: aload 10
      // 22d: ifnonnull 254
      // 230: ifeq 255
      // 233: goto 240
      // 236: ldc2_w -1326129355872539075
      // 239: lload 2
      // 23a: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23f: athrow
      // 240: aload 12
      // 242: aload 19
      // 244: invokevirtual java/util/ArrayDeque.add (Ljava/lang/Object;)Z
      // 247: goto 254
      // 24a: ldc2_w -1326129355872539075
      // 24d: lload 2
      // 24e: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: athrow
      // 254: pop
      // 255: iinc 17 1
      // 258: aload 10
      // 25a: ifnull 0f8
      // 25d: lconst_1
      // 25e: lload 2
      // 25f: lcmp
      // 260: ifge 08c
      // 263: aload 10
      // 265: ifnull 07a
      // 268: bipush 0
      // 269: ireturn
      // try (104 -> 107): 108 a/Pl
      // try (144 -> 156): 157 a/Pl
      // try (155 -> 190): 191 a/Pl
      // try (161 -> 196): 197 a/Pl
      // try (195 -> 203): 203 a/Pl
      // try (214 -> 221): 222 a/Pl
      // try (220 -> 255): 256 a/Pl
      // try (260 -> 267): 268 a/Pl
      // try (266 -> 275): 276 a/Pl
      // try (280 -> 283): 284 a/Pl
      // try (282 -> 291): 292 a/Pl
   }

   private static native boolean m(Object[] var0);

   private static native boolean U(Object[] var0);

   static {
      Loader.initClass(Hv.class);
      _9bf4ce853b0a81bc8702a3555071fb64();
   }

   private static native Pl a(Pl var0);

   private static native int a(long var0, long var2);

   private static native void a();

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

   private static native Field c(long var0, long var2);

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _9bf4ce853b0a81bc8702a3555071fb64();
}
