package a;

import com.mojang.blaze3d.buffers.GpuFence;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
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

class pg {
   private static final int Q;
   private static final long E;
   private final List<WW> n = new ArrayList<>();
   private final G8 G = new G8();
   private int c;
   private boolean U;
   private GpuFence C;
   private static final long a = odd.Br(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map h;
   private static final Object[] i = new Object[7];
   private static final String[] j = new String[7];

   public Gg H(int var1, int var2, String var3) {
      long var4 = a ^ 112941358456330L;
      long var6 = var4 ^ 48784522006594L;
      Object[] var10006 = new Object[]{null, null, var2, var3};
      var10006[1] = var6;
      var10006[0] = var1;
      WW var8 = this.N(var10006);
      long var9 = var8.q(var1, var2);
      this.U = (boolean)a<"z">(22496, 8467703898489171427L ^ var4);
      return new Gg(var8.p(), var9, var1, Math.toIntExact(var9 / var2));
   }

   public void Q() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/pg.a J
      // 003: ldc2_w 116137857232254
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 95697884120110
      // 00d: lxor
      // 00e: dup2
      // 00f: bipush 48
      // 011: lushr
      // 012: l2i
      // 013: istore 3
      // 014: dup2
      // 015: bipush 16
      // 017: lshl
      // 018: bipush 32
      // 01a: lushr
      // 01b: l2i
      // 01c: istore 4
      // 01e: dup2
      // 01f: bipush 48
      // 021: lshl
      // 022: bipush 48
      // 024: lushr
      // 025: l2i
      // 026: istore 5
      // 028: pop2
      // 029: pop2
      // 02a: ldc2_w 3659537394001331720
      // 02d: lload 1
      // 02e: invokedynamic Þ (JJ)Ljava/lang/String; bsm=a/pg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: astore 6
      // 035: aload 0
      // 036: aload 6
      // 038: ifnull 0c3
      // 03b: getfield a/pg.C Lcom/mojang/blaze3d/buffers/GpuFence;
      // 03e: ifnull 0a7
      // 041: goto 04e
      // 044: ldc2_w 3659638804568404980
      // 047: lload 1
      // 048: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/pg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: athrow
      // 04e: aload 0
      // 04f: aload 6
      // 051: ifnull 0a3
      // 054: goto 061
      // 057: ldc2_w 3659638804568404980
      // 05a: lload 1
      // 05b: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/pg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: athrow
      // 061: getfield a/pg.C Lcom/mojang/blaze3d/buffers/GpuFence;
      // 064: sipush 9025
      // 067: ldc2_w 8647768086318624872
      // 06a: lload 1
      // 06b: lxor
      // 06c: invokedynamic k (IJ)J bsm=a/pg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: invokeinterface com/mojang/blaze3d/buffers/GpuFence.awaitCompletion (J)Z 3
      // 076: ifne 099
      // 079: goto 086
      // 07c: ldc2_w 3659638804568404980
      // 07f: lload 1
      // 080: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/pg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: new java/lang/IllegalStateException
      // 089: dup
      // 08a: aconst_null
      // 08b: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 08e: athrow
      // 08f: ldc2_w 3659638804568404980
      // 092: lload 1
      // 093: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/pg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: aload 0
      // 09a: getfield a/pg.C Lcom/mojang/blaze3d/buffers/GpuFence;
      // 09d: invokeinterface com/mojang/blaze3d/buffers/GpuFence.close ()V 1
      // 0a2: aload 0
      // 0a3: aconst_null
      // 0a4: putfield a/pg.C Lcom/mojang/blaze3d/buffers/GpuFence;
      // 0a7: aload 0
      // 0a8: getfield a/pg.G La/G8;
      // 0ab: aload 0
      // 0ac: invokevirtual a/pg.o ()I
      // 0af: invokevirtual a/G8.b (I)Ljava/util/OptionalInt;
      // 0b2: aload 0
      // 0b3: iload 3
      // 0b4: i2s
      // 0b5: iload 4
      // 0b7: iload 5
      // 0b9: i2s
      // 0ba: invokedynamic accept (La/pg;SIS)Ljava/util/function/IntConsumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (I)V, a/pg.N (SISI)V, (I)V ]
      // 0bf: invokevirtual java/util/OptionalInt.ifPresent (Ljava/util/function/IntConsumer;)V
      // 0c2: aload 0
      // 0c3: getfield a/pg.n Ljava/util/List;
      // 0c6: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0cb: astore 7
      // 0cd: aload 7
      // 0cf: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0d4: ifeq 0ff
      // 0d7: aload 7
      // 0d9: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0de: checkcast a/WW
      // 0e1: astore 8
      // 0e3: aload 6
      // 0e5: aload 8
      // 0e7: invokevirtual a/WW.M ()V
      // 0ea: ifnull 121
      // 0ed: aload 6
      // 0ef: ifnonnull 0cd
      // 0f2: goto 0ff
      // 0f5: ldc2_w 3659638804568404980
      // 0f8: lload 1
      // 0f9: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/pg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: aload 0
      // 100: sipush 28450
      // 103: ldc2_w 8190811002143680086
      // 106: lload 1
      // 107: lxor
      // 108: invokedynamic z (IJ)I bsm=a/pg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: putfield a/pg.c I
      // 110: aload 0
      // 111: sipush 28450
      // 114: ldc2_w 8190811002143680086
      // 117: lload 1
      // 118: lxor
      // 119: invokedynamic z (IJ)I bsm=a/pg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: putfield a/pg.U Z
      // 121: return
      // try (33 -> 38): 39 java/lang/IllegalStateException
      // try (36 -> 46): 47 java/lang/IllegalStateException
      // try (43 -> 59): 60 java/lang/IllegalStateException
      // try (51 -> 69): 69 java/lang/IllegalStateException
      // try (103 -> 109): 110 java/lang/IllegalStateException
   }

   public void o(GpuFence param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/pg.a J
      // 03: ldc2_w 90055498280100
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -5542961813514041390
      // 0b: lload 2
      // 0c: invokedynamic Þ (JJ)Ljava/lang/String; bsm=a/pg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 4
      // 16: ifnull 43
      // 19: getfield a/pg.C Lcom/mojang/blaze3d/buffers/GpuFence;
      // 1c: ifnull 42
      // 1f: goto 2c
      // 22: ldc2_w -5542912591026884050
      // 25: lload 2
      // 26: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/pg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: aload 0
      // 2d: getfield a/pg.C Lcom/mojang/blaze3d/buffers/GpuFence;
      // 30: invokeinterface com/mojang/blaze3d/buffers/GpuFence.close ()V 1
      // 35: goto 42
      // 38: ldc2_w -5542912591026884050
      // 3b: lload 2
      // 3c: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/pg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 0
      // 43: aload 1
      // 44: putfield a/pg.C Lcom/mojang/blaze3d/buffers/GpuFence;
      // 47: return
      // try (8 -> 13): 14 java/lang/IllegalStateException
      // try (11 -> 21): 22 java/lang/IllegalStateException
   }

   public boolean F() {
      return this.U;
   }

   public int o() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/pg.a J
      // 03: ldc2_w 3845078740209
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -917006983289010297
      // 0b: lload 1
      // 0c: invokedynamic Þ (JJ)Ljava/lang/String; bsm=a/pg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnull 38
      // 17: getfield a/pg.U Z
      // 1a: ifeq 40
      // 1d: goto 2a
      // 20: ldc2_w -916820326103633285
      // 23: lload 1
      // 24: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/pg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w -916820326103633285
      // 31: lload 1
      // 32: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/pg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: getfield a/pg.c I
      // 3b: bipush 1
      // 3c: iadd
      // 3d: goto 41
      // 40: bipush 0
      // 41: ireturn
      // try (8 -> 13): 14 java/lang/IllegalStateException
      // try (11 -> 19): 20 java/lang/IllegalStateException
   }

   public int N() {
      return this.n.size();
   }

   public long H() {
      long var1 = a ^ 3152372078009L;
      String var10000 = c<"Þ">(724554675139411663L, var1);
      long var4 = 0L;
      Iterator var6 = this.n.iterator();
      String var3 = var10000;

      while (true) {
         if (var6.hasNext()) {
            WW var7 = (WW)var6.next();
            var8 = var4;
            if (var3 == null) {
               break;
            }

            var4 += var7.h();
            if (var3 != null) {
               continue;
            }
         }

         var8 = var4;
         break;
      }

      return var8;
   }

   public void f() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/pg.a J
      // 03: ldc2_w 70084008852226
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2645055279275659380
      // 0b: lload 1
      // 0c: invokedynamic Þ (JJ)Ljava/lang/String; bsm=a/pg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnull 46
      // 17: getfield a/pg.C Lcom/mojang/blaze3d/buffers/GpuFence;
      // 1a: ifnull 45
      // 1d: goto 2a
      // 20: ldc2_w 2645284271945868680
      // 23: lload 1
      // 24: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/pg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: getfield a/pg.C Lcom/mojang/blaze3d/buffers/GpuFence;
      // 2e: invokeinterface com/mojang/blaze3d/buffers/GpuFence.close ()V 1
      // 33: aload 0
      // 34: aconst_null
      // 35: putfield a/pg.C Lcom/mojang/blaze3d/buffers/GpuFence;
      // 38: goto 45
      // 3b: ldc2_w 2645284271945868680
      // 3e: lload 1
      // 3f: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/pg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: aload 0
      // 46: getfield a/pg.n Ljava/util/List;
      // 49: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 4e: astore 4
      // 50: aload 4
      // 52: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 57: ifeq 80
      // 5a: aload 4
      // 5c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 61: checkcast a/WW
      // 64: astore 5
      // 66: aload 3
      // 67: aload 5
      // 69: invokevirtual a/WW.I ()V
      // 6c: ifnull 89
      // 6f: aload 3
      // 70: ifnonnull 50
      // 73: goto 80
      // 76: ldc2_w 2645284271945868680
      // 79: lload 1
      // 7a: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/pg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: aload 0
      // 81: getfield a/pg.n Ljava/util/List;
      // 84: invokeinterface java/util/List.clear ()V 1
      // 89: return
      // try (8 -> 13): 14 java/lang/IllegalStateException
      // try (11 -> 24): 25 java/lang/IllegalStateException
      // try (40 -> 46): 47 java/lang/IllegalStateException
   }

   private void N(short param1, int param2, short param3, int param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Could not find destination nodes for stat id {Do}:16 from source 13_tail
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.setEdges(FlattenStatementsHelper.java:563)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.buildDirectGraph(FlattenStatementsHelper.java:50)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.splitVariables(SFormsConstructor.java:74)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:54)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:43)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:317)
      //
      // Bytecode:
      // 00: iload 1
      // 01: i2l
      // 02: bipush 48
      // 04: lshl
      // 05: iload 2
      // 06: i2l
      // 07: bipush 32
      // 09: lshl
      // 0a: bipush 16
      // 0c: lushr
      // 0d: lor
      // 0e: iload 3
      // 0f: i2l
      // 10: bipush 48
      // 12: lshl
      // 13: bipush 48
      // 15: lushr
      // 16: lor
      // 17: getstatic a/pg.a J
      // 1a: lxor
      // 1b: lstore 5
      // 1d: ldc2_w 2977292540060982672
      // 20: lload 5
      // 22: invokedynamic Þ (JJ)Ljava/lang/String; bsm=a/pg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: astore 7
      // 29: aload 0
      // 2a: getfield a/pg.n Ljava/util/List;
      // 2d: invokeinterface java/util/List.size ()I 1
      // 32: iload 4
      // 34: if_icmple 4b
      // 37: aload 0
      // 38: getfield a/pg.n Ljava/util/List;
      // 3b: invokeinterface java/util/List.removeLast ()Ljava/lang/Object; 1
      // 40: checkcast a/WW
      // 43: invokevirtual a/WW.I ()V
      // 46: aload 7
      // 48: ifnonnull 29
      // 4b: iload 3
      // 4c: ifge 46
      // 4f: return
   }

   private WW N(Object[] param1) {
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
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 5
      // 016: pop
      // 017: getstatic a/pg.a J
      // 01a: lload 3
      // 01b: lxor
      // 01c: lstore 3
      // 01d: lload 3
      // 01e: dup2
      // 01f: ldc2_w 39820782143163
      // 022: lxor
      // 023: lstore 7
      // 025: pop2
      // 026: ldc2_w -3582328155164329336
      // 029: lload 3
      // 02a: invokedynamic Þ (JJ)Ljava/lang/String; bsm=a/pg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: astore 9
      // 031: aload 0
      // 032: getfield a/pg.c I
      // 035: aload 0
      // 036: getfield a/pg.n Ljava/util/List;
      // 039: invokeinterface java/util/List.size ()I 1
      // 03e: if_icmpge 09f
      // 041: aload 0
      // 042: getfield a/pg.n Ljava/util/List;
      // 045: aload 0
      // 046: getfield a/pg.c I
      // 049: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 04e: checkcast a/WW
      // 051: aload 9
      // 053: ifnull 0e5
      // 056: astore 10
      // 058: aload 9
      // 05a: lconst_0
      // 05b: lload 3
      // 05c: lcmp
      // 05d: ifge 09c
      // 060: ifnull 09a
      // 063: aload 10
      // 065: iload 5
      // 067: aload 1
      // 068: bipush 2
      // 069: aaload
      // 06a: checkcast java/lang/Integer
      // 06d: invokevirtual java/lang/Integer.intValue ()I
      // 070: invokevirtual a/WW.o (II)Z
      // 073: ifeq 090
      // 076: goto 083
      // 079: ldc2_w -3582072263174713484
      // 07c: lload 3
      // 07d: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/pg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: aload 10
      // 085: areturn
      // 086: ldc2_w -3582072263174713484
      // 089: lload 3
      // 08a: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/pg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: athrow
      // 090: aload 0
      // 091: dup
      // 092: getfield a/pg.c I
      // 095: bipush 1
      // 096: iadd
      // 097: putfield a/pg.c I
      // 09a: aload 9
      // 09c: ifnonnull 031
      // 09f: aload 0
      // 0a0: ldc2_w 3890134266254218042
      // 0a3: lload 3
      // 0a4: lcmp
      // 0a5: ifle 04e
      // 0a8: aload 9
      // 0aa: ifnull 0e2
      // 0ad: getfield a/pg.n Ljava/util/List;
      // 0b0: lload 3
      // 0b1: lconst_0
      // 0b2: lcmp
      // 0b3: ifle 0dd
      // 0b6: invokeinterface java/util/List.isEmpty ()Z 1
      // 0bb: ifeq 0d9
      // 0be: goto 0cb
      // 0c1: ldc2_w -3582072263174713484
      // 0c4: lload 3
      // 0c5: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/pg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: lconst_0
      // 0cc: goto 0e8
      // 0cf: ldc2_w -3582072263174713484
      // 0d2: lload 3
      // 0d3: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/pg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: athrow
      // 0d9: aload 0
      // 0da: getfield a/pg.n Ljava/util/List;
      // 0dd: invokeinterface java/util/List.getLast ()Ljava/lang/Object; 1
      // 0e2: checkcast a/WW
      // 0e5: invokevirtual a/WW.h ()J
      // 0e8: lstore 10
      // 0ea: lload 10
      // 0ec: lload 7
      // 0ee: iload 5
      // 0f0: bipush 3
      // 0f1: anewarray 4
      // 0f4: dup_x1
      // 0f5: swap
      // 0f6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f9: bipush 2
      // 0fa: swap
      // 0fb: aastore
      // 0fc: dup_x2
      // 0fd: dup_x2
      // 0fe: pop
      // 0ff: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 102: bipush 1
      // 103: swap
      // 104: aastore
      // 105: dup_x2
      // 106: dup_x2
      // 107: pop
      // 108: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10b: bipush 0
      // 10c: swap
      // 10d: aastore
      // 10e: invokestatic a/pg.Z ([Ljava/lang/Object;)J
      // 111: lstore 12
      // 113: new a/WW
      // 116: dup
      // 117: lload 12
      // 119: aload 1
      // 11a: bipush 3
      // 11b: aaload
      // 11c: checkcast java/lang/String
      // 11f: invokespecial a/WW.<init> (JLjava/lang/String;)V
      // 122: astore 14
      // 124: aload 0
      // 125: getfield a/pg.n Ljava/util/List;
      // 128: aload 14
      // 12a: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 12f: pop
      // 130: aload 14
      // 132: areturn
      // try (43 -> 58): 59 java/lang/IllegalStateException
      // try (49 -> 65): 65 java/lang/IllegalStateException
      // try (77 -> 91): 92 java/lang/IllegalStateException
      // try (84 -> 98): 98 java/lang/IllegalStateException
   }

   private static long Z(Object[] param0) {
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
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 4
      // 16: pop
      // 17: getstatic a/pg.a J
      // 1a: lload 4
      // 1c: lxor
      // 1d: lstore 4
      // 1f: lload 4
      // 21: dup2
      // 22: ldc2_w 102555781187260
      // 25: lxor
      // 26: lstore 6
      // 28: pop2
      // 29: ldc2_w 6288237494752781189
      // 2c: lload 4
      // 2e: invokedynamic Þ (JJ)Ljava/lang/String; bsm=a/pg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: sipush 25538
      // 36: ldc2_w 7234591985728492898
      // 39: lload 4
      // 3b: lxor
      // 3c: invokedynamic k (IJ)J bsm=a/pg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: aload 0
      // 42: bipush 2
      // 43: aaload
      // 44: checkcast java/lang/Integer
      // 47: invokevirtual java/lang/Integer.intValue ()I
      // 4a: lload 6
      // 4c: bipush 2
      // 4d: anewarray 4
      // 50: dup_x2
      // 51: dup_x2
      // 52: pop
      // 53: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 56: bipush 1
      // 57: swap
      // 58: aastore
      // 59: dup_x1
      // 5a: swap
      // 5b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5e: bipush 0
      // 5f: swap
      // 60: aastore
      // 61: invokestatic a/pg.h ([Ljava/lang/Object;)J
      // 64: invokestatic java/lang/Math.max (JJ)J
      // 67: lstore 9
      // 69: astore 8
      // 6b: lload 2
      // 6c: aload 8
      // 6e: ifnull 96
      // 71: lconst_0
      // 72: lcmp
      // 73: ifne 94
      // 76: goto 84
      // 79: ldc2_w 6288328464293795449
      // 7c: lload 4
      // 7e: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/pg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: lload 9
      // 86: goto a9
      // 89: ldc2_w 6288328464293795449
      // 8c: lload 4
      // 8e: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/pg.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: athrow
      // 94: lload 9
      // 96: lload 2
      // 97: sipush 23708
      // 9a: ldc2_w 4259577132744747583
      // 9d: lload 4
      // 9f: lxor
      // a0: invokedynamic k (IJ)J bsm=a/pg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: lmul
      // a6: invokestatic java/lang/Math.max (JJ)J
      // a9: lstore 11
      // ab: lload 9
      // ad: sipush 23374
      // b0: ldc2_w 8756760697025900015
      // b3: lload 4
      // b5: lxor
      // b6: invokedynamic k (IJ)J bsm=a/pg.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: lload 11
      // bd: invokestatic java/lang/Math.min (JJ)J
      // c0: invokestatic java/lang/Math.max (JJ)J
      // c3: lreturn
      // try (57 -> 63): 64 java/lang/IllegalStateException
      // try (60 -> 70): 70 java/lang/IllegalStateException
   }

   private static long h(Object[] var0) {
      long var1 = (Long)var0[1];
      int var3 = (Integer)var0[0];
      var1 = a ^ var1;

      try {
         if (var3 <= 1) {
            return 1L;
         }
      } catch (IllegalStateException var4) {
         throw c<"Þ">(var4, -8192446638635462797L, var1);
      }

      return 1L << a<"z">(22774, 8289810806384307460L ^ var1) - Integer.numberOfLeadingZeros(var3 - 1);
   }

   static {
      a();
      long var11 = a ^ 49302211656670L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var19 = new long[4];
      int var16 = 0;
      String var17 = ",V\u000b\u0093b\u0004Ê\u000fE¥/åÿ\u0002\u0006\u0098";
      int var18 = ",V\u000b\u0093b\u0004Ê\u000fE¥/åÿ\u0002\u0006\u0098".length();
      byte var15 = 0;

      label50:
      while (true) {
         int var10001 = var15;
         var15 += 8;
         byte[] var20 = var17.substring(var10001, var15).getBytes("ISO-8859-1");
         long[] var26 = var19;
         var10001 = var16++;
         long var34 = (var20[0] & 255L) << 56
            | (var20[1] & 255L) << 48
            | (var20[2] & 255L) << 40
            | (var20[3] & 255L) << 32
            | (var20[4] & 255L) << 24
            | (var20[5] & 255L) << 16
            | (var20[6] & 255L) << 8
            | var20[7] & 255L;
         byte var39 = -1;

         while (true) {
            long var21 = var34;
            byte[] var23 = var13.doFinal(
               new byte[]{
                  (byte)(var21 >>> 56),
                  (byte)(var21 >>> 48),
                  (byte)(var21 >>> 40),
                  (byte)(var21 >>> 32),
                  (byte)(var21 >>> 24),
                  (byte)(var21 >>> 16),
                  (byte)(var21 >>> 8),
                  (byte)var21
               }
            );
            long var44 = (var23[0] & 255L) << 56
               | (var23[1] & 255L) << 48
               | (var23[2] & 255L) << 40
               | (var23[3] & 255L) << 32
               | (var23[4] & 255L) << 24
               | (var23[5] & 255L) << 16
               | (var23[6] & 255L) << 8
               | var23[7] & 255L;
            switch (var39) {
               case 0:
                  var26[var10001] = var44;
                  if (var15 >= var18) {
                     b = var19;
                     d = new ConcurrentHashMap();
                     Q = a<"z">(14183, var11 ^ 6306937749930879153L);
                     h = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[5];
                     int var3 = 0;
                     String var4 = "_h¦\u008a\u0086-\t\u0087\u0001j\u0011\u0005b\u0012l5m\t\u0081X28ç\u0087";
                     int var5 = "_h¦\u008a\u0086-\t\u0087\u0001j\u0011\u0005b\u0012l5m\t\u0081X28ç\u0087".length();
                     byte var2 = 0;

                     label34:
                     while (true) {
                        int var31 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var31, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var31 = var3++;
                        long var37 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var42 = -1;

                        while (true) {
                           long var8 = var37;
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
                           var44 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var42) {
                              case 0:
                                 var28[var31] = var44;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new ConcurrentHashMap();
                                    E = b<"k">(18518, var11 ^ 4758391964219477465L);
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var31] = var44;
                                 if (var2 < var5) {
                                    continue label34;
                                 }

                                 var4 = "à¡\u0097\u0002Õ\têíçLÀ¹\u0096¾7\u001b";
                                 var5 = "à¡\u0097\u0002Õ\têíçLÀ¹\u0096¾7\u001b".length();
                                 var2 = 0;
                           }

                           byte var33 = var2;
                           var2 += 8;
                           var7 = var4.substring(var33, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var31 = var3++;
                           var37 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var42 = 0;
                        }
                     }
                  }
                  break;
               default:
                  var26[var10001] = var44;
                  if (var15 < var18) {
                     continue label50;
                  }

                  var17 = "mÎ\u0088\u001a\"I*×R\u001e\u0002$n²î\u0084";
                  var18 = "mÎ\u0088\u001a\"I*×R\u001e\u0002$n²î\u0084".length();
                  var15 = 0;
            }

            byte var30 = var15;
            var15 += 8;
            var20 = var17.substring(var30, var15).getBytes("ISO-8859-1");
            var26 = var19;
            var10001 = var16++;
            var34 = (var20[0] & 255L) << 56
               | (var20[1] & 255L) << 48
               | (var20[2] & 255L) << 40
               | (var20[3] & 255L) << 32
               | (var20[4] & 255L) << 24
               | (var20[5] & 255L) << 16
               | (var20[6] & 255L) << 8
               | var20[7] & 255L;
            var39 = 0;
         }
      }
   }

   private static IllegalStateException a(IllegalStateException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31679;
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
      long var5 = b[var3];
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
         throw new RuntimeException("a/pg", var15);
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
         throw new RuntimeException("a/pg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 8677;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = g.get(var14);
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
         throw new RuntimeException("a/pg", var15);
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
      var10000 = g.putIfAbsent(var14, var17);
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

   private static long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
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
         throw new RuntimeException("a/pg" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 19;
         case 1 -> 56;
         case 2 -> 55;
         case 3 -> 57;
         case 4 -> 14;
         case 5 -> 9;
         case 6 -> 48;
         case 7 -> 49;
         case 8 -> 16;
         case 9 -> 50;
         case 10 -> 51;
         case 11 -> 63;
         case 12 -> 43;
         case 13 -> 37;
         case 14 -> 31;
         case 15 -> 58;
         case 16 -> 62;
         case 17 -> 38;
         case 18 -> 34;
         case 19 -> 22;
         case 20 -> 23;
         case 21 -> 10;
         case 22 -> 35;
         case 23 -> 32;
         case 24 -> 40;
         case 25 -> 61;
         case 26 -> 4;
         case 27 -> 18;
         case 28 -> 8;
         case 29 -> 6;
         case 30 -> 15;
         case 31 -> 59;
         case 32 -> 24;
         case 33 -> 1;
         case 34 -> 27;
         case 35 -> 60;
         case 36 -> 3;
         case 37 -> 46;
         case 38 -> 7;
         case 39 -> 20;
         case 40 -> 5;
         case 41 -> 53;
         case 42 -> 39;
         case 43 -> 13;
         case 44 -> 21;
         case 45 -> 29;
         case 46 -> 33;
         case 47 -> 47;
         case 48 -> 2;
         case 49 -> 42;
         case 50 -> 45;
         case 51 -> 0;
         case 52 -> 26;
         case 53 -> 41;
         case 54 -> 28;
         case 55 -> 52;
         case 56 -> 30;
         case 57 -> 44;
         case 58 -> 12;
         case 59 -> 17;
         case 60 -> 25;
         case 61 -> 54;
         case 62 -> 36;
         default -> 11;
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
      i[0] = "\u001cVvU";
      i[1] = "\u0002C$\u001a\u00187\tL5Ue/\u001aK<\u001c";
      i[2] = "\u007f]+w";
      i[3] = "\u0015\u001c\u000b\u001eY0\u001e\u0013\u001aQ>0\u0013\u0018\u001a\u001e\u001b\u000f\u000b\u001c\t\u001a2$\u001c\u0018\r\u000b\u001e3\u0011";
      i[4] = "E)q9,=N&`vM3E-d,";
      i[5] = "ox`y,+:%`C\u0005\u0016;%{s\u007f'| &xO";
      i[6] = "-{[\t|s&,\u000e\u0014Ef\u0017{\u000eRz2&0\u001fS%\u000f-+XQx>f:Y\u000eE";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, pg.class.getClassLoader());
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
            var12 = b(298242931973514L, 0L);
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
            var23 = b(298242931973514L, 0L);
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
            var23 = b(298242931973514L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 207 && var8 != 'M' && var8 != 198 && var8 != 163) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'b') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 222) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 207) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'M') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 198) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/pg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
