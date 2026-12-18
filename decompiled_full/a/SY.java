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
import native.Loader;

public class SY {
   private static String d;
   private static String C;
   private static int a;
   private final int b;
   private final int k;
   private int h;
   private int G;
   private int F;
   private static String Y;
   private static long c;
   private static String[] e;
   private static ConcurrentMap f;
   private static Map g;
   private static long[] i;
   private static ConcurrentMap j;
   private static Map l;
   private static Object[] m;
   private static String[] n;

   public SY() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/SY.c J
      // 003: ldc2_w 8441330730847
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 70273208399510
      // 00d: lxor
      // 00e: lstore 3
      // 00f: pop2
      // 010: ldc2_w 7347419446131441470
      // 013: lload 1
      // 014: invokedynamic Y (JJ)Ljava/lang/String; bsm=a/SY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: aload 0
      // 01a: invokespecial java/lang/Object.<init> ()V
      // 01d: aload 0
      // 01e: sipush 10307
      // 021: ldc2_w 2939288902223798004
      // 024: lload 1
      // 025: lxor
      // 026: invokedynamic g (IJ)I bsm=a/SY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: putfield a/SY.h I
      // 02e: aload 0
      // 02f: sipush 10307
      // 032: ldc2_w 2939288902223798004
      // 035: lload 1
      // 036: lxor
      // 037: invokedynamic g (IJ)I bsm=a/SY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: putfield a/SY.G I
      // 03f: aload 0
      // 040: sipush 10307
      // 043: ldc2_w 2939288902223798004
      // 046: lload 1
      // 047: lxor
      // 048: invokedynamic g (IJ)I bsm=a/SY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: putfield a/SY.F I
      // 050: bipush -1
      // 051: istore 7
      // 053: bipush -1
      // 054: istore 8
      // 056: astore 5
      // 058: lload 3
      // 059: getstatic com/mojang/blaze3d/shaders/ShaderType.VERTEX Lcom/mojang/blaze3d/shaders/ShaderType;
      // 05c: sipush 7073
      // 05f: ldc2_w 5240707161875562710
      // 062: lload 1
      // 063: lxor
      // 064: invokedynamic g (IJ)Ljava/lang/String; bsm=a/SY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: bipush 3
      // 06a: anewarray 4
      // 06d: dup_x1
      // 06e: swap
      // 06f: bipush 2
      // 070: swap
      // 071: aastore
      // 072: dup_x1
      // 073: swap
      // 074: bipush 1
      // 075: swap
      // 076: aastore
      // 077: dup_x2
      // 078: dup_x2
      // 079: pop
      // 07a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07d: bipush 0
      // 07e: swap
      // 07f: aastore
      // 080: invokestatic a/SY.Q ([Ljava/lang/Object;)La/tP;
      // 083: astore 9
      // 085: aload 9
      // 087: invokevirtual a/tP.mM ()I
      // 08a: istore 7
      // 08c: aload 9
      // 08e: invokevirtual a/tP.pd ()Ljava/lang/String;
      // 091: astore 6
      // 093: lload 3
      // 094: getstatic com/mojang/blaze3d/shaders/ShaderType.FRAGMENT Lcom/mojang/blaze3d/shaders/ShaderType;
      // 097: aload 6
      // 099: bipush 3
      // 09a: anewarray 4
      // 09d: dup_x1
      // 09e: swap
      // 09f: bipush 2
      // 0a0: swap
      // 0a1: aastore
      // 0a2: dup_x1
      // 0a3: swap
      // 0a4: bipush 1
      // 0a5: swap
      // 0a6: aastore
      // 0a7: dup_x2
      // 0a8: dup_x2
      // 0a9: pop
      // 0aa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ad: bipush 0
      // 0ae: swap
      // 0af: aastore
      // 0b0: invokestatic a/SY.Q ([Ljava/lang/Object;)La/tP;
      // 0b3: invokevirtual a/tP.mM ()I
      // 0b6: istore 8
      // 0b8: goto 0c2
      // 0bb: astore 9
      // 0bd: aload 9
      // 0bf: invokestatic a/H9.y (Ljava/lang/Throwable;)V
      // 0c2: bipush -1
      // 0c3: istore 9
      // 0c5: iload 7
      // 0c7: aload 5
      // 0c9: ifnonnull 182
      // 0cc: bipush -1
      // 0cd: if_icmpeq 180
      // 0d0: goto 0dd
      // 0d3: ldc2_w 7347587591458828837
      // 0d6: lload 1
      // 0d7: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/SY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: iload 8
      // 0df: aload 5
      // 0e1: ifnonnull 182
      // 0e4: goto 0f1
      // 0e7: ldc2_w 7347587591458828837
      // 0ea: lload 1
      // 0eb: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/SY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: bipush -1
      // 0f2: if_icmpeq 180
      // 0f5: goto 102
      // 0f8: ldc2_w 7347587591458828837
      // 0fb: lload 1
      // 0fc: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/SY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: invokestatic org/lwjgl/opengl/GL20C.glCreateProgram ()I
      // 105: istore 10
      // 107: iload 10
      // 109: iload 7
      // 10b: invokestatic org/lwjgl/opengl/GL20C.glAttachShader (II)V
      // 10e: iload 10
      // 110: iload 8
      // 112: invokestatic org/lwjgl/opengl/GL20C.glAttachShader (II)V
      // 115: iload 10
      // 117: aload 5
      // 119: ifnonnull 17d
      // 11c: invokestatic org/lwjgl/opengl/GL20C.glLinkProgram (I)V
      // 11f: iload 10
      // 121: sipush 19945
      // 124: ldc2_w 5769784850016566101
      // 127: lload 1
      // 128: lxor
      // 129: invokedynamic g (IJ)I bsm=a/SY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: invokestatic org/lwjgl/opengl/GL20C.glGetProgrami (II)I
      // 131: ifeq 17b
      // 134: goto 141
      // 137: ldc2_w 7347587591458828837
      // 13a: lload 1
      // 13b: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/SY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: athrow
      // 141: iload 10
      // 143: istore 9
      // 145: aload 5
      // 147: ifnull 180
      // 14a: ldc2_w 7347175674081937656
      // 14d: lload 1
      // 14e: invokedynamic Y (JJ)Z bsm=a/SY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: ifeq 171
      // 156: goto 163
      // 159: ldc2_w 7347587591458828837
      // 15c: lload 1
      // 15d: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/SY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: athrow
      // 163: bipush 0
      // 164: goto 172
      // 167: ldc2_w 7347587591458828837
      // 16a: lload 1
      // 16b: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/SY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: athrow
      // 171: bipush 1
      // 172: ldc2_w 7347385838284853234
      // 175: lload 1
      // 176: invokedynamic Y (ZJJ)V bsm=a/SY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: iload 10
      // 17d: invokestatic org/lwjgl/opengl/GL20C.glDeleteProgram (I)V
      // 180: iload 7
      // 182: aload 5
      // 184: ifnonnull 1ac
      // 187: bipush -1
      // 188: if_icmpeq 1aa
      // 18b: goto 198
      // 18e: ldc2_w 7347587591458828837
      // 191: lload 1
      // 192: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/SY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: athrow
      // 198: iload 7
      // 19a: invokestatic org/lwjgl/opengl/GL20C.glDeleteShader (I)V
      // 19d: goto 1aa
      // 1a0: ldc2_w 7347587591458828837
      // 1a3: lload 1
      // 1a4: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/SY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: athrow
      // 1aa: iload 8
      // 1ac: aload 5
      // 1ae: ifnonnull 1d1
      // 1b1: bipush -1
      // 1b2: if_icmpeq 1d4
      // 1b5: goto 1c2
      // 1b8: ldc2_w 7347587591458828837
      // 1bb: lload 1
      // 1bc: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/SY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: athrow
      // 1c2: iload 8
      // 1c4: goto 1d1
      // 1c7: ldc2_w 7347587591458828837
      // 1ca: lload 1
      // 1cb: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/SY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: athrow
      // 1d1: invokestatic org/lwjgl/opengl/GL20C.glDeleteShader (I)V
      // 1d4: aload 0
      // 1d5: iload 9
      // 1d7: aload 5
      // 1d9: ifnonnull 207
      // 1dc: putfield a/SY.b I
      // 1df: aload 0
      // 1e0: aload 0
      // 1e1: getfield a/SY.b I
      // 1e4: bipush -1
      // 1e5: if_icmpne 203
      // 1e8: goto 1f5
      // 1eb: ldc2_w 7347587591458828837
      // 1ee: lload 1
      // 1ef: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/SY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: athrow
      // 1f5: bipush -1
      // 1f6: goto 217
      // 1f9: ldc2_w 7347587591458828837
      // 1fc: lload 1
      // 1fd: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/SY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: athrow
      // 203: aload 0
      // 204: getfield a/SY.b I
      // 207: sipush 10187
      // 20a: ldc2_w 7659652200795307197
      // 20d: lload 1
      // 20e: lxor
      // 20f: invokedynamic g (IJ)Ljava/lang/String; bsm=a/SY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: invokestatic org/lwjgl/opengl/GL20C.glGetUniformLocation (ILjava/lang/CharSequence;)I
      // 217: putfield a/SY.k I
      // 21a: return
      // try (41 -> 100): 101 java/lang/RuntimeException
      // try (106 -> 111): 112 java/lang/RuntimeException
      // try (109 -> 119): 120 java/lang/RuntimeException
      // try (116 -> 126): 127 java/lang/RuntimeException
      // try (133 -> 151): 152 java/lang/RuntimeException
      // try (158 -> 164): 165 java/lang/RuntimeException
      // try (160 -> 171): 171 java/lang/RuntimeException
      // try (182 -> 186): 187 java/lang/RuntimeException
      // try (184 -> 193): 194 java/lang/RuntimeException
      // try (199 -> 203): 204 java/lang/RuntimeException
      // try (201 -> 209): 210 java/lang/RuntimeException
      // try (215 -> 225): 226 java/lang/RuntimeException
      // try (219 -> 232): 232 java/lang/RuntimeException
   }

   boolean T(Object[] param1) {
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
      // 0c: getstatic a/SY.c J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -5274557645556749308
      // 15: lload 2
      // 16: invokedynamic Y (JJ)Ljava/lang/String; bsm=a/SY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: getfield a/SY.b I
      // 21: aload 4
      // 23: ifnonnull 45
      // 26: bipush -1
      // 27: if_icmpeq 48
      // 2a: goto 37
      // 2d: ldc2_w -5274391129028402913
      // 30: lload 2
      // 31: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/SY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: bipush 1
      // 38: goto 45
      // 3b: ldc2_w -5274391129028402913
      // 3e: lload 2
      // 3f: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/SY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: goto 49
      // 48: bipush 0
      // 49: ireturn
      // try (16 -> 22): 23 java/lang/RuntimeException
      // try (20 -> 28): 29 java/lang/RuntimeException
   }

   public void W(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/SY.c J
      // 03: ldc2_w 132056360124201
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2126042868272088904
      // 0b: lload 2
      // 0c: invokedynamic Y (JJ)Ljava/lang/String; bsm=a/SY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: getfield a/SY.b I
      // 17: aload 4
      // 19: ifnonnull a9
      // 1c: bipush -1
      // 1d: if_icmpne 38
      // 20: goto 2d
      // 23: ldc2_w 2126156745663498835
      // 26: lload 2
      // 27: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/SY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: return
      // 2e: ldc2_w 2126156745663498835
      // 31: lload 2
      // 32: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/SY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: aload 0
      // 39: ldc2_w 2126249359944328830
      // 3c: lload 2
      // 3d: invokedynamic Ë (Ljava/lang/Object;JJ)V bsm=a/SY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: sipush 1189
      // 45: aload 0
      // 46: getfield a/SY.b I
      // 49: invokestatic org/lwjgl/opengl/GL20C.glUseProgram (I)V
      // 4c: ldc2_w 351635994176047721
      // 4f: lload 2
      // 50: lxor
      // 51: invokedynamic g (IJ)I bsm=a/SY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: invokestatic org/lwjgl/opengl/GL13C.glActiveTexture (I)V
      // 59: sipush 5383
      // 5c: ldc2_w 3432717628019366863
      // 5f: lload 2
      // 60: lxor
      // 61: invokedynamic g (IJ)I bsm=a/SY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: iload 1
      // 67: invokestatic org/lwjgl/opengl/GL11C.glBindTexture (II)V
      // 6a: bipush 0
      // 6b: aload 0
      // 6c: getfield a/SY.h I
      // 6f: invokestatic org/lwjgl/opengl/GL33C.glBindSampler (II)V
      // 72: aload 0
      // 73: getfield a/SY.k I
      // 76: bipush 0
      // 77: invokestatic org/lwjgl/opengl/GL20C.glUniform1i (II)V
      // 7a: aload 0
      // 7b: getfield a/SY.G I
      // 7e: invokestatic org/lwjgl/opengl/GL30C.glBindVertexArray (I)V
      // 81: bipush 4
      // 82: bipush 0
      // 83: sipush 10079
      // 86: ldc2_w 1656503260085840263
      // 89: lload 2
      // 8a: lxor
      // 8b: invokedynamic g (IJ)I bsm=a/SY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: invokestatic org/lwjgl/opengl/GL11C.glDrawArrays (III)V
      // 93: sipush 5383
      // 96: bipush 0
      // 97: invokestatic org/lwjgl/opengl/GL30C.glBindVertexArray (I)V
      // 9a: ldc2_w 3432717628019366863
      // 9d: lload 2
      // 9e: lxor
      // 9f: invokedynamic g (IJ)I bsm=a/SY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: bipush 0
      // a5: invokestatic org/lwjgl/opengl/GL11C.glBindTexture (II)V
      // a8: bipush 0
      // a9: invokestatic org/lwjgl/opengl/GL20C.glUseProgram (I)V
      // ac: return
      // try (8 -> 14): 15 java/lang/RuntimeException
      // try (12 -> 20): 20 java/lang/RuntimeException
   }

   public void B() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/SY.c J
      // 03: ldc2_w 65998327004208
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 33879275597250
      // 0d: lxor
      // 0e: lstore 3
      // 0f: dup2
      // 10: ldc2_w 127411994967639
      // 13: lxor
      // 14: lstore 5
      // 16: pop2
      // 17: ldc2_w 6816335087863661649
      // 1a: lload 1
      // 1b: invokedynamic Y (JJ)Ljava/lang/String; bsm=a/SY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: astore 7
      // 22: aload 0
      // 23: aload 7
      // 25: ifnonnull 5b
      // 28: getfield a/SY.b I
      // 2b: bipush -1
      // 2c: if_icmpne 47
      // 2f: goto 3c
      // 32: ldc2_w 6816449099155081546
      // 35: lload 1
      // 36: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/SY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: return
      // 3d: ldc2_w 6816449099155081546
      // 40: lload 1
      // 41: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/SY.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: aload 0
      // 48: lload 5
      // 4a: bipush 1
      // 4b: anewarray 4
      // 4e: dup_x2
      // 4f: dup_x2
      // 50: pop
      // 51: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 54: bipush 0
      // 55: swap
      // 56: aastore
      // 57: invokevirtual a/SY.G ([Ljava/lang/Object;)V
      // 5a: aload 0
      // 5b: lload 3
      // 5c: bipush 1
      // 5d: anewarray 4
      // 60: dup_x2
      // 61: dup_x2
      // 62: pop
      // 63: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 66: bipush 0
      // 67: swap
      // 68: aastore
      // 69: invokevirtual a/SY.t ([Ljava/lang/Object;)V
      // 6c: return
      // try (18 -> 24): 25 java/lang/RuntimeException
      // try (21 -> 30): 30 java/lang/RuntimeException
   }

   public native void X();

   public native void b();

   private native void G(Object[] var1);

   private native void t(Object[] var1);

   private static native tP Q(Object[] var0);

   static native String l(Object[] var0);

   public static void K(String var0) {
      Y = var0;
   }

   public static String N() {
      return Y;
   }

   static {
      Loader.initClass(SY.class);
      _4a31c2d27e979805de26d0920f8c2562();
   }

   private static native Exception a(Exception var0);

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

   private static native void _4a31c2d27e979805de26d0920f8c2562();
}
