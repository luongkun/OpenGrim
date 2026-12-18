package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class fN {
   static double R;
   private static int a;
   private static int Y;
   private static int X;
   private static double C;
   private final wg K = new wg();
   private static long b;
   private static Object[] c;
   private static String[] d;

   void L(Object[] param1) {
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
      // 004: checkcast a/mz
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast a/wX
      // 00f: astore 3
      // 010: dup
      // 011: bipush 0
      // 012: aaload
      // 013: checkcast a/bf
      // 016: astore 9
      // 018: dup
      // 019: bipush 5
      // 01a: aaload
      // 01b: checkcast java/util/List
      // 01e: astore 2
      // 01f: dup
      // 020: bipush 3
      // 021: aaload
      // 022: checkcast java/lang/Long
      // 025: invokevirtual java/lang/Long.longValue ()J
      // 028: lstore 7
      // 02a: dup
      // 02b: bipush 2
      // 02c: aaload
      // 02d: checkcast java/lang/Double
      // 030: invokevirtual java/lang/Double.doubleValue ()D
      // 033: dstore 5
      // 035: pop
      // 036: getstatic a/fN.b J
      // 039: lload 7
      // 03b: lxor
      // 03c: lstore 7
      // 03e: lload 7
      // 040: dup2
      // 041: ldc2_w 2020933174062
      // 044: lxor
      // 045: lstore 10
      // 047: dup2
      // 048: ldc2_w 2082574179332
      // 04b: lxor
      // 04c: lstore 12
      // 04e: pop2
      // 04f: aload 2
      // 050: invokeinterface java/util/List.clear ()V 1
      // 055: ldc2_w -5522465021717036289
      // 058: lload 7
      // 05a: invokedynamic ï (JJ)[Ljava/lang/String; bsm=a/fN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: aload 3
      // 060: ldc2_w -5521636243127358561
      // 063: lload 7
      // 065: invokedynamic ï (Ljava/lang/Object;JJ)La/mz; bsm=a/fN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: astore 15
      // 06c: astore 14
      // 06e: dload 5
      // 070: dconst_1
      // 071: dadd
      // 072: dload 5
      // 074: dconst_1
      // 075: dadd
      // 076: dmul
      // 077: dstore 16
      // 079: aload 3
      // 07a: ldc2_w -5522496952172351319
      // 07d: lload 7
      // 07f: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=a/fN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: bipush 5
      // 085: isub
      // 086: istore 18
      // 088: iload 18
      // 08a: aload 3
      // 08b: ldc2_w -5522496952172351319
      // 08e: lload 7
      // 090: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=a/fN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: bipush 3
      // 096: iadd
      // 097: if_icmpgt 22c
      // 09a: aload 14
      // 09c: ifnonnull 245
      // 09f: aload 3
      // 0a0: ldc2_w -5522167061518721793
      // 0a3: lload 7
      // 0a5: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=a/fN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: bipush 5
      // 0ab: isub
      // 0ac: istore 19
      // 0ae: iload 19
      // 0b0: aload 3
      // 0b1: ldc2_w -5522167061518721793
      // 0b4: lload 7
      // 0b6: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=a/fN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: bipush 5
      // 0bc: iadd
      // 0bd: if_icmpgt 21d
      // 0c0: aload 3
      // 0c1: ldc2_w -5521441088668280761
      // 0c4: lload 7
      // 0c6: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=a/fN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: aload 14
      // 0cd: ifnonnull 08a
      // 0d0: bipush 5
      // 0d1: lload 7
      // 0d3: lconst_0
      // 0d4: lcmp
      // 0d5: ifle 0ab
      // 0d8: isub
      // 0d9: istore 20
      // 0db: iload 20
      // 0dd: aload 3
      // 0de: ldc2_w -5521441088668280761
      // 0e1: lload 7
      // 0e3: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=a/fN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: bipush 5
      // 0e9: iadd
      // 0ea: if_icmpgt 20e
      // 0ed: iload 20
      // 0ef: i2d
      // 0f0: ldc2_w 0.5
      // 0f3: dadd
      // 0f4: aload 15
      // 0f6: ldc2_w -5522021308701606892
      // 0f9: lload 7
      // 0fb: invokedynamic Ð (Ljava/lang/Object;JJ)D bsm=a/fN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: dsub
      // 101: dstore 21
      // 103: aload 14
      // 105: ldc2_w -3703078923171135067
      // 108: lload 7
      // 10a: lcmp
      // 10b: ifge 21a
      // 10e: ifnonnull 218
      // 111: iload 18
      // 113: i2d
      // 114: ldc2_w 1.62
      // 117: dadd
      // 118: aload 15
      // 11a: ldc2_w -5522238438524176580
      // 11d: lload 7
      // 11f: invokedynamic Ð (Ljava/lang/Object;JJ)D bsm=a/fN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: dsub
      // 125: dstore 23
      // 127: aload 14
      // 129: iload 19
      // 12b: i2d
      // 12c: ldc2_w 0.5
      // 12f: dadd
      // 130: aload 15
      // 132: ldc2_w -5521891829807620207
      // 135: lload 7
      // 137: invokedynamic Ð (Ljava/lang/Object;JJ)D bsm=a/fN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: dsub
      // 13d: dstore 25
      // 13f: dload 21
      // 141: dload 21
      // 143: dmul
      // 144: dload 23
      // 146: dload 23
      // 148: dmul
      // 149: dadd
      // 14a: dload 25
      // 14c: dload 25
      // 14e: dmul
      // 14f: dadd
      // 150: dstore 27
      // 152: lconst_1
      // 153: lload 7
      // 155: lcmp
      // 156: ifge 20b
      // 159: ifnonnull 209
      // 15c: dload 27
      // 15e: dload 16
      // 160: dcmpg
      // 161: ifgt 206
      // 164: goto 172
      // 167: ldc2_w -5522105610771464317
      // 16a: lload 7
      // 16c: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: athrow
      // 172: aload 0
      // 173: aload 9
      // 175: aload 3
      // 176: iload 20
      // 178: iload 18
      // 17a: lload 12
      // 17c: iload 19
      // 17e: bipush 6
      // 180: anewarray 4
      // 183: dup_x1
      // 184: swap
      // 185: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 188: bipush 5
      // 189: swap
      // 18a: aastore
      // 18b: dup_x2
      // 18c: dup_x2
      // 18d: pop
      // 18e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 191: bipush 4
      // 192: swap
      // 193: aastore
      // 194: dup_x1
      // 195: swap
      // 196: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 199: bipush 3
      // 19a: swap
      // 19b: aastore
      // 19c: dup_x1
      // 19d: swap
      // 19e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1a1: bipush 2
      // 1a2: swap
      // 1a3: aastore
      // 1a4: dup_x1
      // 1a5: swap
      // 1a6: bipush 1
      // 1a7: swap
      // 1a8: aastore
      // 1a9: dup_x1
      // 1aa: swap
      // 1ab: bipush 0
      // 1ac: swap
      // 1ad: aastore
      // 1ae: invokevirtual a/fN.Z ([Ljava/lang/Object;)Z
      // 1b1: aload 14
      // 1b3: ifnonnull 205
      // 1b6: goto 1c4
      // 1b9: ldc2_w -5522105610771464317
      // 1bc: lload 7
      // 1be: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: athrow
      // 1c4: ifeq 206
      // 1c7: goto 1d5
      // 1ca: ldc2_w -5522105610771464317
      // 1cd: lload 7
      // 1cf: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: athrow
      // 1d5: aload 2
      // 1d6: new a/mz
      // 1d9: dup
      // 1da: iload 20
      // 1dc: i2d
      // 1dd: ldc2_w 0.5
      // 1e0: dadd
      // 1e1: iload 18
      // 1e3: i2d
      // 1e4: ldc2_w 1.62
      // 1e7: dadd
      // 1e8: iload 19
      // 1ea: i2d
      // 1eb: ldc2_w 0.5
      // 1ee: dadd
      // 1ef: invokespecial a/mz.<init> (DDD)V
      // 1f2: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1f7: goto 205
      // 1fa: ldc2_w -5522105610771464317
      // 1fd: lload 7
      // 1ff: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/fN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: athrow
      // 205: pop
      // 206: iinc 20 1
      // 209: aload 14
      // 20b: ifnull 0db
      // 20e: lload 7
      // 210: lconst_0
      // 211: lcmp
      // 212: ifle 218
      // 215: iinc 19 1
      // 218: aload 14
      // 21a: ifnull 0ae
      // 21d: lconst_1
      // 21e: lload 7
      // 220: lcmp
      // 221: ifgt 245
      // 224: iinc 18 1
      // 227: aload 14
      // 229: ifnull 088
      // 22c: lload 7
      // 22e: lconst_0
      // 22f: lcmp
      // 230: ifle 09a
      // 233: aload 2
      // 234: lload 10
      // 236: aload 4
      // 238: invokedynamic applyAsDouble (JLa/mz;)Ljava/util/function/ToDoubleFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)D, a/fN.lambda$around$0 (JLa/mz;La/mz;)D, (La/mz;)D ]
      // 23d: invokestatic java/util/Comparator.comparingDouble (Ljava/util/function/ToDoubleFunction;)Ljava/util/Comparator;
      // 240: invokeinterface java/util/List.sort (Ljava/util/Comparator;)V 2
      // 245: return
      // try (173 -> 178): 179 a/Pl
      // try (174 -> 230): 231 a/Pl
      // try (183 -> 236): 237 a/Pl
      // try (235 -> 258): 259 a/Pl
   }

   private native boolean Z(Object[] var1);

   static {
      Loader.initClass(fN.class);
      _c79b47ef937a67d3d3ff5f364049d600();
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

   private static native void _c79b47ef937a67d3d3ff5f364049d600();
}
