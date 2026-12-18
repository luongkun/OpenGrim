package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.function.IntFunction;
import java.util.regex.Pattern;
import native.Loader;

public class Qo {
   public static Pattern q;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long[] e;
   private static ConcurrentMap f;
   private static Map g;
   private static Object[] h;
   private static String[] i;

   public static native String K();

   public static native String h();

   private static native String S(Object[] var0);

   private static native String U(Object[] var0);

   private static eY W(Object[] param0) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 1
      // 00b: pop
      // 00c: getstatic a/Qo.a J
      // 00f: lload 1
      // 010: lxor
      // 011: lstore 1
      // 012: lload 1
      // 013: dup2
      // 014: ldc2_w 58823345396923
      // 017: lxor
      // 018: lstore 4
      // 01a: pop2
      // 01b: ldc2_w -7242972984578398214
      // 01e: lload 1
      // 01f: invokedynamic K (JJ)[I bsm=a/Qo.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: aload 0
      // 025: bipush 0
      // 026: aaload
      // 027: checkcast java/lang/String
      // 02a: invokevirtual java/lang/String.trim ()Ljava/lang/String;
      // 02d: astore 7
      // 02f: astore 6
      // 031: aload 7
      // 033: sipush 10985
      // 036: ldc2_w 1922609871458708404
      // 039: lload 1
      // 03a: lxor
      // 03b: invokedynamic k (IJ)Ljava/lang/String; bsm=a/Qo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: invokevirtual java/lang/String.indexOf (Ljava/lang/String;)I
      // 043: istore 8
      // 045: iload 8
      // 047: aload 6
      // 049: ifnonnull 079
      // 04c: iflt 067
      // 04f: goto 05c
      // 052: ldc2_w -7243143247121331215
      // 055: lload 1
      // 056: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Qo.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: athrow
      // 05c: aload 7
      // 05e: iload 8
      // 060: bipush 3
      // 061: iadd
      // 062: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 065: astore 7
      // 067: aload 7
      // 069: sipush 23650
      // 06c: ldc2_w 493146448060635734
      // 06f: lload 1
      // 070: lxor
      // 071: invokedynamic q (IJ)I bsm=a/Qo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: invokevirtual java/lang/String.indexOf (I)I
      // 079: istore 9
      // 07b: iload 9
      // 07d: aload 6
      // 07f: ifnonnull 0b5
      // 082: iflt 09c
      // 085: goto 092
      // 088: ldc2_w -7243143247121331215
      // 08b: lload 1
      // 08c: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Qo.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: aload 7
      // 094: bipush 0
      // 095: iload 9
      // 097: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 09a: astore 7
      // 09c: aload 7
      // 09e: aload 6
      // 0a0: ifnonnull 153
      // 0a3: ldc "["
      // 0a5: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 0a8: goto 0b5
      // 0ab: ldc2_w -7243143247121331215
      // 0ae: lload 1
      // 0af: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Qo.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: ifeq 151
      // 0b8: aload 7
      // 0ba: sipush 20241
      // 0bd: ldc2_w 8502404082744871229
      // 0c0: lload 1
      // 0c1: lxor
      // 0c2: invokedynamic q (IJ)I bsm=a/Qo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: invokevirtual java/lang/String.indexOf (I)I
      // 0ca: istore 10
      // 0cc: aload 6
      // 0ce: ifnonnull 165
      // 0d1: iload 10
      // 0d3: ifle 151
      // 0d6: goto 0e3
      // 0d9: ldc2_w -7243143247121331215
      // 0dc: lload 1
      // 0dd: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Qo.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: aload 7
      // 0e5: bipush 1
      // 0e6: iload 10
      // 0e8: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 0eb: astore 11
      // 0ed: aload 7
      // 0ef: iload 10
      // 0f1: bipush 1
      // 0f2: iadd
      // 0f3: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 0f6: astore 12
      // 0f8: aload 12
      // 0fa: aload 6
      // 0fc: ifnonnull 13e
      // 0ff: ldc ":"
      // 101: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 104: ifeq 141
      // 107: goto 114
      // 10a: ldc2_w -7243143247121331215
      // 10d: lload 1
      // 10e: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Qo.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: athrow
      // 114: aload 12
      // 116: bipush 1
      // 117: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 11a: lload 4
      // 11c: bipush 2
      // 11d: anewarray 4
      // 120: dup_x2
      // 121: dup_x2
      // 122: pop
      // 123: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 126: bipush 1
      // 127: swap
      // 128: aastore
      // 129: dup_x1
      // 12a: swap
      // 12b: bipush 0
      // 12c: swap
      // 12d: aastore
      // 12e: invokestatic a/Qo.j ([Ljava/lang/Object;)Ljava/lang/String;
      // 131: goto 13e
      // 134: ldc2_w -7243143247121331215
      // 137: lload 1
      // 138: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Qo.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: athrow
      // 13e: goto 143
      // 141: ldc ""
      // 143: astore 13
      // 145: new a/eY
      // 148: dup
      // 149: aload 11
      // 14b: aload 13
      // 14d: invokespecial a/eY.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 150: areturn
      // 151: aload 7
      // 153: sipush 18901
      // 156: ldc2_w 2911602722153943039
      // 159: lload 1
      // 15a: lxor
      // 15b: invokedynamic q (IJ)I bsm=a/Qo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: invokevirtual java/lang/String.indexOf (I)I
      // 163: istore 10
      // 165: aload 7
      // 167: sipush 18901
      // 16a: ldc2_w 2911602722153943039
      // 16d: lload 1
      // 16e: lxor
      // 16f: invokedynamic q (IJ)I bsm=a/Qo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: invokevirtual java/lang/String.lastIndexOf (I)I
      // 177: istore 11
      // 179: iload 10
      // 17b: lload 1
      // 17c: lconst_0
      // 17d: lcmp
      // 17e: iflt 198
      // 181: aload 6
      // 183: ifnonnull 198
      // 186: iflt 1d7
      // 189: goto 196
      // 18c: ldc2_w -7243143247121331215
      // 18f: lload 1
      // 190: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Qo.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: athrow
      // 196: iload 10
      // 198: iload 11
      // 19a: if_icmpne 1d7
      // 19d: new a/eY
      // 1a0: dup
      // 1a1: aload 7
      // 1a3: bipush 0
      // 1a4: iload 10
      // 1a6: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 1a9: aload 7
      // 1ab: iload 10
      // 1ad: bipush 1
      // 1ae: iadd
      // 1af: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 1b2: lload 4
      // 1b4: bipush 2
      // 1b5: anewarray 4
      // 1b8: dup_x2
      // 1b9: dup_x2
      // 1ba: pop
      // 1bb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1be: bipush 1
      // 1bf: swap
      // 1c0: aastore
      // 1c1: dup_x1
      // 1c2: swap
      // 1c3: bipush 0
      // 1c4: swap
      // 1c5: aastore
      // 1c6: invokestatic a/Qo.j ([Ljava/lang/Object;)Ljava/lang/String;
      // 1c9: invokespecial a/eY.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 1cc: areturn
      // 1cd: ldc2_w -7243143247121331215
      // 1d0: lload 1
      // 1d1: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Qo.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: athrow
      // 1d7: new a/eY
      // 1da: dup
      // 1db: aload 7
      // 1dd: ldc ""
      // 1df: invokespecial a/eY.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 1e2: areturn
      // try (36 -> 40): 41 java/lang/RuntimeException
      // try (59 -> 63): 64 java/lang/RuntimeException
      // try (73 -> 78): 79 java/lang/RuntimeException
      // try (92 -> 96): 97 java/lang/RuntimeException
      // try (112 -> 118): 119 java/lang/RuntimeException
      // try (115 -> 142): 143 java/lang/RuntimeException
      // try (172 -> 180): 181 java/lang/RuntimeException
      // try (186 -> 217): 217 java/lang/RuntimeException
   }

   private static native String j(Object[] var0);

   private static native boolean L(Object[] var0);

   private static native boolean E(Object[] var0);

   public static native String O();

   public static native boolean p(String var0);

   public static native boolean u(String var0);

   public static void W(IntFunction<dY> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Qo.a J
      // 03: ldc2_w 47316207039794
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 117256049903830
      // 0d: lxor
      // 0e: dup2
      // 0f: bipush 32
      // 11: lushr
      // 12: lstore 3
      // 13: dup2
      // 14: bipush 32
      // 16: lshl
      // 17: bipush 32
      // 19: lushr
      // 1a: l2i
      // 1b: istore 5
      // 1d: pop2
      // 1e: pop2
      // 1f: ldc2_w 1430344608099381080
      // 22: lload 1
      // 23: invokedynamic K (JJ)[I bsm=a/Qo.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ldc2_w 1430069205338532314
      // 2b: lload 1
      // 2c: invokedynamic K (JJ)La/ia; bsm=a/Qo.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: ldc2_w 1430964523967979586
      // 34: lload 1
      // 35: invokedynamic F (Ljava/lang/Object;JJ)La/aa; bsm=a/Qo.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: astore 7
      // 3c: astore 6
      // 3e: aload 7
      // 40: ldc2_w 1429939620542604266
      // 43: lload 1
      // 44: invokedynamic F (Ljava/lang/Object;JJ)Z bsm=a/Qo.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: ifeq 80
      // 4c: ldc2_w 1430106730858995193
      // 4f: lload 1
      // 50: invokedynamic ¥ (JJ)La/mx; bsm=a/Qo.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: aload 6
      // 57: ifnonnull 94
      // 5a: goto 67
      // 5d: ldc2_w 1430314211443786579
      // 60: lload 1
      // 61: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Qo.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: ldc2_w 1430397420986218822
      // 6a: lload 1
      // 6b: invokedynamic F (Ljava/lang/Object;JJ)La/CE2; bsm=a/Qo.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: ifnonnull 8b
      // 73: goto 80
      // 76: ldc2_w 1430314211443786579
      // 79: lload 1
      // 7a: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Qo.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: return
      // 81: ldc2_w 1430314211443786579
      // 84: lload 1
      // 85: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Qo.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: athrow
      // 8b: ldc2_w 1430106730858995193
      // 8e: lload 1
      // 8f: invokedynamic ¥ (JJ)La/mx; bsm=a/Qo.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: ldc2_w 1430397420986218822
      // 97: lload 1
      // 98: invokedynamic F (Ljava/lang/Object;JJ)La/CE2; bsm=a/Qo.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: aload 7
      // 9f: lload 3
      // a0: aload 0
      // a1: iload 5
      // a3: invokedynamic accept (La/aa;JLjava/util/function/IntFunction;I)Ljava/util/function/IntConsumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (I)V, a/Qo.lambda$sendPredictiveAction$0 (La/aa;JLjava/util/function/IntFunction;II)V, (I)V ]
      // a8: ldc2_w 1430900204976804955
      // ab: lload 1
      // ac: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Qo.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: return
      // try (32 -> 42): 43 java/lang/RuntimeException
      // try (37 -> 51): 52 java/lang/RuntimeException
      // try (47 -> 57): 57 java/lang/RuntimeException
   }

   static {
      Loader.initClass(Qo.class);
      _1c714eafc34cc00a55fe017e907ef6dc();
   }

   private static native RuntimeException a(RuntimeException var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int b(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _1c714eafc34cc00a55fe017e907ef6dc();
}
