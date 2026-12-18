package a;

import com.mojang.blaze3d.GpuFormat;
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
import net.minecraft.world.phys.Vec2;

public class BK implements a9 {
   private static final List<BK> Q;
   private jf E;
   private final GpuFormat v;
   private Runnable V;
   private boolean N;
   private je m;
   private boolean X;
   private boolean G;
   private jI l;
   private long g;
   private static final long a = odd.Ps(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e;
   private static final long f;
   private static final Object[] h = new Object[12];
   private static final String[] i = new String[12];

   public BK() {
      long var1 = a ^ 138596657831006L;
      long var10001 = var1 ^ 73709377278892L;
      int var3 = (int)((var1 ^ 73709377278892L) >>> 48);
      int var4 = (int)((var1 ^ 73709377278892L) << 16 >>> 32);
      int var5 = (int)(var10001 << 48 >>> 48);
      this((char)var3, GpuFormat.RGBA8_UNORM, var4, var5);
   }

   BK(char var1, GpuFormat var2, int var3, int var4) {
      long var5 = ((long)var1 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ a;
      super();
      this.g = f;
      this.v = var2;
   }

   private jf f(Object[] param1) {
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
      // 0c: getstatic a/BK.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 110369650957746
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: ldc2_w -6673320613501197487
      // 1e: lload 2
      // 1f: invokedynamic ô (JJ)Z bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: istore 6
      // 26: aload 0
      // 27: iload 6
      // 29: ifne 70
      // 2c: getfield a/BK.E La/jf;
      // 2f: ifnonnull 6f
      // 32: goto 3f
      // 35: ldc2_w -6674074915695183167
      // 38: lload 2
      // 39: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 0
      // 40: lload 4
      // 42: bipush 1
      // 43: anewarray 4
      // 46: dup_x2
      // 47: dup_x2
      // 48: pop
      // 49: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4c: bipush 0
      // 4d: swap
      // 4e: aastore
      // 4f: invokevirtual a/BK.v ([Ljava/lang/Object;)V
      // 52: aload 0
      // 53: new a/jf
      // 56: dup
      // 57: aload 0
      // 58: getfield a/BK.v Lcom/mojang/blaze3d/GpuFormat;
      // 5b: bipush 1
      // 5c: invokespecial a/jf.<init> (Lcom/mojang/blaze3d/GpuFormat;Z)V
      // 5f: putfield a/BK.E La/jf;
      // 62: goto 6f
      // 65: ldc2_w -6674074915695183167
      // 68: lload 2
      // 69: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: aload 0
      // 70: getfield a/BK.E La/jf;
      // 73: areturn
      // try (22 -> 27): 28 java/lang/IllegalStateException
      // try (25 -> 52): 53 java/lang/IllegalStateException
   }

   private void v(Object[] param1) {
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
      // 0c: getstatic a/BK.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -1536402429946926433
      // 15: lload 2
      // 16: invokedynamic ô (JJ)Z bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: aload 0
      // 1e: iload 4
      // 20: ifne 44
      // 23: getfield a/BK.E La/jf;
      // 26: ifnonnull 61
      // 29: goto 36
      // 2c: ldc2_w -1536030547423530225
      // 2f: lload 2
      // 30: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: goto 44
      // 3a: ldc2_w -1536030547423530225
      // 3d: lload 2
      // 3e: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: getfield a/BK.l La/jI;
      // 47: ifnonnull 61
      // 4a: getstatic a/BK.Q Ljava/util/List;
      // 4d: aload 0
      // 4e: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 53: pop
      // 54: goto 61
      // 57: ldc2_w -1536030547423530225
      // 5a: lload 2
      // 5b: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: return
      // try (16 -> 21): 22 java/lang/IllegalStateException
      // try (19 -> 27): 28 java/lang/IllegalStateException
      // try (32 -> 38): 39 java/lang/IllegalStateException
   }

   public jf j(Runnable var1) {
      return this.y(var1, false);
   }

   public jf y(Runnable param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/BK.a J
      // 03: ldc2_w 132229098601192
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 4199975737738
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 14: getfield net/minecraft/client/Minecraft.gameRenderer Lnet/minecraft/client/renderer/GameRenderer;
      // 17: invokevirtual net/minecraft/client/renderer/GameRenderer.mainRenderTarget ()Lcom/mojang/blaze3d/pipeline/RenderTarget;
      // 1a: astore 8
      // 1c: ldc2_w -1254711153197064186
      // 1f: lload 3
      // 20: invokedynamic ô (JJ)Z bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: aload 0
      // 26: lload 5
      // 28: bipush 1
      // 29: anewarray 4
      // 2c: dup_x2
      // 2d: dup_x2
      // 2e: pop
      // 2f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 32: bipush 0
      // 33: swap
      // 34: aastore
      // 35: invokevirtual a/BK.f ([Ljava/lang/Object;)La/jf;
      // 38: astore 9
      // 3a: istore 7
      // 3c: aload 9
      // 3e: iload 7
      // 40: ifeq ae
      // 43: aload 8
      // 45: invokevirtual a/jf.D (Lcom/mojang/blaze3d/pipeline/RenderTarget;)V
      // 48: aload 9
      // 4a: invokevirtual a/jf.r ()V
      // 4d: iload 2
      // 4e: ifeq 72
      // 51: goto 5e
      // 54: ldc2_w -1254661607067027657
      // 57: lload 3
      // 58: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: aload 9
      // 60: aload 8
      // 62: invokevirtual a/jf.copyDepthFrom (Lcom/mojang/blaze3d/pipeline/RenderTarget;)V
      // 65: goto 72
      // 68: ldc2_w -1254661607067027657
      // 6b: lload 3
      // 6c: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: aload 0
      // 73: sipush 24824
      // 76: ldc2_w 7590419038636074689
      // 79: lload 3
      // 7a: lxor
      // 7b: invokedynamic b (IJ)I bsm=a/BK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: putfield a/BK.G Z
      // 83: aload 0
      // 84: sipush 24824
      // 87: ldc2_w 7590419038636074689
      // 8a: lload 3
      // 8b: lxor
      // 8c: invokedynamic b (IJ)I bsm=a/BK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: putfield a/BK.X Z
      // 94: aload 0
      // 95: aload 1
      // 96: putfield a/BK.V Ljava/lang/Runnable;
      // 99: aload 0
      // 9a: iload 2
      // 9b: putfield a/BK.N Z
      // 9e: getstatic a/BK.b Ljava/lang/String;
      // a1: aload 9
      // a3: aload 1
      // a4: invokedynamic run (La/jf;Ljava/lang/Runnable;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/BK.lambda$capture$0 (La/jf;Ljava/lang/Runnable;)V, ()V ]
      // a9: invokestatic a/oR.s (Ljava/lang/String;Ljava/lang/Runnable;)V
      // ac: aload 9
      // ae: ldc2_w -1254804312265995596
      // b1: lload 3
      // b2: invokedynamic ô (JJ)Z bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: ifne e4
      // ba: iload 7
      // bc: ifeq da
      // bf: goto cc
      // c2: ldc2_w -1254661607067027657
      // c5: lload 3
      // c6: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb: athrow
      // cc: bipush 0
      // cd: goto db
      // d0: ldc2_w -1254661607067027657
      // d3: lload 3
      // d4: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d9: athrow
      // da: bipush 1
      // db: ldc2_w -1254592448212560195
      // de: lload 3
      // df: invokedynamic ô (ZJJ)V bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e4: areturn
      // try (31 -> 40): 41 java/lang/IllegalStateException
      // try (34 -> 48): 49 java/lang/IllegalStateException
      // try (79 -> 85): 86 java/lang/IllegalStateException
      // try (83 -> 92): 92 java/lang/IllegalStateException
   }

   public void c() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/BK.a J
      // 03: ldc2_w 123748067526208
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 12627823078636
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w -3297209561835482609
      // 13: lload 1
      // 14: invokedynamic ô (JJ)Z bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: invokestatic a/ia.N ()La/ia;
      // 1c: invokeinterface a/ia.K ()La/pX; 1
      // 21: astore 6
      // 23: istore 5
      // 25: invokestatic a/ia.N ()La/ia;
      // 28: invokeinterface a/ia.J ()La/DN; 1
      // 2d: invokeinterface a/DN.S ()La/rq; 1
      // 32: astore 7
      // 34: iload 5
      // 36: ifne 98
      // 39: aload 0
      // 3a: getfield a/BK.l La/jI;
      // 3d: ifnonnull 7b
      // 40: goto 4d
      // 43: ldc2_w -3297053682811876449
      // 46: lload 1
      // 47: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 0
      // 4e: lload 3
      // 4f: bipush 1
      // 50: anewarray 4
      // 53: dup_x2
      // 54: dup_x2
      // 55: pop
      // 56: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 59: bipush 0
      // 5a: swap
      // 5b: aastore
      // 5c: invokevirtual a/BK.v ([Ljava/lang/Object;)V
      // 5f: aload 0
      // 60: aload 6
      // 62: getstatic a/ef.I La/ef;
      // 65: bipush 0
      // 66: invokeinterface a/pX.A (La/ef;Z)La/jI; 3
      // 6b: putfield a/BK.l La/jI;
      // 6e: goto 7b
      // 71: ldc2_w -3297053682811876449
      // 74: lload 1
      // 75: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: aload 0
      // 7c: iload 5
      // 7e: ifne b0
      // 81: getfield a/BK.l La/jI;
      // 84: aload 7
      // 86: invokeinterface a/jI.f (La/rq;)V 2
      // 8b: goto 98
      // 8e: ldc2_w -3297053682811876449
      // 91: lload 1
      // 92: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: athrow
      // 98: aload 7
      // 9a: invokeinterface a/rq.T ()La/FR; 1
      // 9f: ifnull cd
      // a2: aload 0
      // a3: goto b0
      // a6: ldc2_w -3297053682811876449
      // a9: lload 1
      // aa: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: athrow
      // b0: iload 5
      // b2: ifne e6
      // b5: getfield a/BK.l La/jI;
      // b8: invokeinterface a/jI.T ()La/FR; 1
      // bd: ifnonnull d8
      // c0: goto cd
      // c3: ldc2_w -3297053682811876449
      // c6: lload 1
      // c7: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cc: athrow
      // cd: return
      // ce: ldc2_w -3297053682811876449
      // d1: lload 1
      // d2: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d7: athrow
      // d8: aload 6
      // da: aload 7
      // dc: aload 0
      // dd: getfield a/BK.l La/jI;
      // e0: invokeinterface a/pX.f (La/rq;La/rq;)V 3
      // e5: aload 0
      // e6: aload 6
      // e8: invokeinterface a/pX.M ()J 1
      // ed: putfield a/BK.g J
      // f0: return
      // try (21 -> 26): 27 java/lang/IllegalStateException
      // try (23 -> 49): 50 java/lang/IllegalStateException
      // try (54 -> 60): 61 java/lang/IllegalStateException
      // try (65 -> 69): 70 java/lang/IllegalStateException
      // try (74 -> 79): 80 java/lang/IllegalStateException
      // try (76 -> 85): 85 java/lang/IllegalStateException
   }

   @Override
   public rq o() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/BK.a J
      // 03: ldc2_w 6768093329269
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -2086537994620572261
      // 0b: lload 1
      // 0c: invokedynamic ô (JJ)Z bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 46
      // 17: getfield a/BK.g J
      // 1a: invokestatic a/ia.N ()La/ia;
      // 1d: invokeinterface a/ia.K ()La/pX; 1
      // 22: invokeinterface a/pX.M ()J 1
      // 27: lcmp
      // 28: ifne 4c
      // 2b: goto 38
      // 2e: ldc2_w -2086304006337070422
      // 31: lload 1
      // 32: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: aload 0
      // 39: goto 46
      // 3c: ldc2_w -2086304006337070422
      // 3f: lload 1
      // 40: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: getfield a/BK.l La/jI;
      // 49: goto 59
      // 4c: invokestatic a/ia.N ()La/ia;
      // 4f: invokeinterface a/ia.J ()La/DN; 1
      // 54: invokeinterface a/DN.S ()La/rq; 1
      // 59: areturn
      // try (8 -> 17): 18 java/lang/IllegalStateException
      // try (11 -> 23): 24 java/lang/IllegalStateException
   }

   public jf o() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/BK.a J
      // 03: ldc2_w 131581608805569
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 23395141022403
      // 0d: lxor
      // 0e: dup2
      // 0f: bipush 48
      // 11: lushr
      // 12: l2i
      // 13: istore 3
      // 14: dup2
      // 15: bipush 16
      // 17: lshl
      // 18: bipush 16
      // 1a: lushr
      // 1b: lstore 4
      // 1d: pop2
      // 1e: pop2
      // 1f: ldc2_w -3404913507902562769
      // 22: lload 1
      // 23: invokedynamic ô (JJ)Z bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: istore 6
      // 2a: aload 0
      // 2b: iload 6
      // 2d: ifeq 57
      // 30: getfield a/BK.V Ljava/lang/Runnable;
      // 33: ifnonnull 56
      // 36: goto 43
      // 39: ldc2_w -3404857637566887650
      // 3c: lload 1
      // 3d: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: new java/lang/IllegalStateException
      // 46: dup
      // 47: aconst_null
      // 48: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 4b: athrow
      // 4c: ldc2_w -3404857637566887650
      // 4f: lload 1
      // 50: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: aload 0
      // 57: iload 6
      // 59: ifeq 88
      // 5c: getfield a/BK.m La/je;
      // 5f: ifnonnull 87
      // 62: goto 6f
      // 65: ldc2_w -3404857637566887650
      // 68: lload 1
      // 69: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: aload 0
      // 70: new a/je
      // 73: dup
      // 74: invokespecial a/je.<init> ()V
      // 77: putfield a/BK.m La/je;
      // 7a: goto 87
      // 7d: ldc2_w -3404857637566887650
      // 80: lload 1
      // 81: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: aload 0
      // 88: iload 6
      // 8a: ifeq f4
      // 8d: getfield a/BK.X Z
      // 90: ifne f3
      // 93: goto a0
      // 96: ldc2_w -3404857637566887650
      // 99: lload 1
      // 9a: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: athrow
      // a0: aload 0
      // a1: getfield a/BK.m La/je;
      // a4: aload 0
      // a5: getfield a/BK.V Ljava/lang/Runnable;
      // a8: aload 0
      // a9: getfield a/BK.N Z
      // ac: iload 3
      // ad: i2c
      // ae: lload 4
      // b0: bipush 4
      // b1: anewarray 4
      // b4: dup_x2
      // b5: dup_x2
      // b6: pop
      // b7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ba: bipush 3
      // bb: swap
      // bc: aastore
      // bd: dup_x1
      // be: swap
      // bf: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // c2: bipush 2
      // c3: swap
      // c4: aastore
      // c5: dup_x1
      // c6: swap
      // c7: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // ca: bipush 1
      // cb: swap
      // cc: aastore
      // cd: dup_x1
      // ce: swap
      // cf: bipush 0
      // d0: swap
      // d1: aastore
      // d2: invokevirtual a/je.L ([Ljava/lang/Object;)V
      // d5: aload 0
      // d6: sipush 29527
      // d9: ldc2_w 4512185027064941382
      // dc: lload 1
      // dd: lxor
      // de: invokedynamic b (IJ)I bsm=a/BK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e3: putfield a/BK.X Z
      // e6: goto f3
      // e9: ldc2_w -3404857637566887650
      // ec: lload 1
      // ed: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f2: athrow
      // f3: aload 0
      // f4: getfield a/BK.m La/je;
      // f7: bipush 0
      // f8: anewarray 4
      // fb: invokevirtual a/je.O ([Ljava/lang/Object;)La/jf;
      // fe: areturn
      // try (25 -> 30): 31 java/lang/IllegalStateException
      // try (28 -> 40): 40 java/lang/IllegalStateException
      // try (45 -> 49): 50 java/lang/IllegalStateException
      // try (47 -> 59): 60 java/lang/IllegalStateException
      // try (65 -> 69): 70 java/lang/IllegalStateException
      // try (67 -> 117): 118 java/lang/IllegalStateException
   }

   public jf T() {
      long var1 = a ^ 698677254083L;
      long var3 = var1 ^ 135453371298977L;
      return this.f(new Object[]{var3});
   }

   public jf C() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/BK.a J
      // 03: ldc2_w 126792808801778
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 81533218956505
      // 0d: lxor
      // 0e: lstore 3
      // 0f: dup2
      // 10: ldc2_w 9630896391824
      // 13: lxor
      // 14: lstore 5
      // 16: pop2
      // 17: ldc2_w -5652027967458954819
      // 1a: lload 1
      // 1b: invokedynamic ô (JJ)Z bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: istore 7
      // 22: iload 7
      // 24: aload 0
      // 25: lload 5
      // 27: bipush 1
      // 28: anewarray 4
      // 2b: dup_x2
      // 2c: dup_x2
      // 2d: pop
      // 2e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 31: bipush 0
      // 32: swap
      // 33: aastore
      // 34: invokevirtual a/BK.f ([Ljava/lang/Object;)La/jf;
      // 37: astore 8
      // 39: ifne 6e
      // 3c: aload 0
      // 3d: getfield a/BK.G Z
      // 40: ifne 78
      // 43: goto 50
      // 46: ldc2_w -5653001621943769043
      // 49: lload 1
      // 4a: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 0
      // 51: sipush 29527
      // 54: ldc2_w 4512189687998425717
      // 57: lload 1
      // 58: lxor
      // 59: invokedynamic b (IJ)I bsm=a/BK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: putfield a/BK.G Z
      // 61: goto 6e
      // 64: ldc2_w -5653001621943769043
      // 67: lload 1
      // 68: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: aload 0
      // 6f: lload 3
      // 70: invokedynamic run (La/BK;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/BK.lambda$coverage$0 (J)V, ()V ]
      // 75: invokestatic a/CJB.R (Ljava/lang/Runnable;)V
      // 78: aload 8
      // 7a: areturn
      // try (32 -> 36): 37 java/lang/IllegalStateException
      // try (33 -> 48): 49 java/lang/IllegalStateException
   }

   private void A(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/BK.a J
      // 003: lload 1
      // 004: lxor
      // 005: lstore 1
      // 006: lload 1
      // 007: dup2
      // 008: ldc2_w 61354832973338
      // 00b: lxor
      // 00c: lstore 3
      // 00d: pop2
      // 00e: ldc2_w -7453335138606606848
      // 011: lload 1
      // 012: invokedynamic ô (JJ)Z bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 017: getstatic a/od.T La/od;
      // 01a: invokevirtual a/od.m ()I
      // 01d: istore 6
      // 01f: aload 0
      // 020: lload 3
      // 021: bipush 1
      // 022: anewarray 4
      // 025: dup_x2
      // 026: dup_x2
      // 027: pop
      // 028: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 02b: bipush 0
      // 02c: swap
      // 02d: aastore
      // 02e: invokevirtual a/BK.b ([Ljava/lang/Object;)Lnet/minecraft/world/phys/Vec2;
      // 031: astore 7
      // 033: getstatic com/mojang/blaze3d/vertex/DefaultVertexFormat.POSITION_COLOR Lcom/mojang/blaze3d/vertex/VertexFormat;
      // 036: invokevirtual com/mojang/blaze3d/vertex/VertexFormat.getVertexSize ()I
      // 039: bipush 4
      // 03a: imul
      // 03b: invokestatic a/s9.B (I)La/ir;
      // 03e: astore 8
      // 040: istore 5
      // 042: new com/mojang/blaze3d/vertex/BufferBuilder
      // 045: dup
      // 046: aload 8
      // 048: invokevirtual a/ir.j ()Lcom/mojang/blaze3d/vertex/ByteBufferBuilder;
      // 04b: getstatic com/mojang/blaze3d/PrimitiveTopology.QUADS Lcom/mojang/blaze3d/PrimitiveTopology;
      // 04e: getstatic com/mojang/blaze3d/vertex/DefaultVertexFormat.POSITION_COLOR Lcom/mojang/blaze3d/vertex/VertexFormat;
      // 051: invokespecial com/mojang/blaze3d/vertex/BufferBuilder.<init> (Lcom/mojang/blaze3d/vertex/ByteBufferBuilder;Lcom/mojang/blaze3d/PrimitiveTopology;Lcom/mojang/blaze3d/vertex/VertexFormat;)V
      // 054: astore 9
      // 056: aload 9
      // 058: fconst_0
      // 059: fconst_0
      // 05a: fconst_0
      // 05b: invokevirtual com/mojang/blaze3d/vertex/BufferBuilder.addVertex (FFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;
      // 05e: iload 6
      // 060: invokeinterface com/mojang/blaze3d/vertex/VertexConsumer.setColor (I)Lcom/mojang/blaze3d/vertex/VertexConsumer; 2
      // 065: pop
      // 066: aload 9
      // 068: fconst_0
      // 069: aload 7
      // 06b: getfield net/minecraft/world/phys/Vec2.y F
      // 06e: fconst_0
      // 06f: invokevirtual com/mojang/blaze3d/vertex/BufferBuilder.addVertex (FFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;
      // 072: iload 6
      // 074: invokeinterface com/mojang/blaze3d/vertex/VertexConsumer.setColor (I)Lcom/mojang/blaze3d/vertex/VertexConsumer; 2
      // 079: pop
      // 07a: aload 9
      // 07c: aload 7
      // 07e: getfield net/minecraft/world/phys/Vec2.x F
      // 081: aload 7
      // 083: getfield net/minecraft/world/phys/Vec2.y F
      // 086: fconst_0
      // 087: invokevirtual com/mojang/blaze3d/vertex/BufferBuilder.addVertex (FFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;
      // 08a: iload 6
      // 08c: invokeinterface com/mojang/blaze3d/vertex/VertexConsumer.setColor (I)Lcom/mojang/blaze3d/vertex/VertexConsumer; 2
      // 091: pop
      // 092: aload 9
      // 094: aload 7
      // 096: getfield net/minecraft/world/phys/Vec2.x F
      // 099: fconst_0
      // 09a: fconst_0
      // 09b: invokevirtual com/mojang/blaze3d/vertex/BufferBuilder.addVertex (FFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;
      // 09e: iload 6
      // 0a0: invokeinterface com/mojang/blaze3d/vertex/VertexConsumer.setColor (I)Lcom/mojang/blaze3d/vertex/VertexConsumer; 2
      // 0a5: pop
      // 0a6: aload 9
      // 0a8: invokevirtual com/mojang/blaze3d/vertex/BufferBuilder.build ()Lcom/mojang/blaze3d/vertex/MeshData;
      // 0ab: astore 10
      // 0ad: aload 10
      // 0af: iload 5
      // 0b1: ifeq 0e3
      // 0b4: ifnull 0e1
      // 0b7: goto 0c4
      // 0ba: ldc2_w -7453252742536003279
      // 0bd: lload 1
      // 0be: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: athrow
      // 0c4: aload 0
      // 0c5: getfield a/BK.E La/jf;
      // 0c8: getstatic a/n_.B La/n_;
      // 0cb: invokestatic a/QD.J (La/gv;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 0ce: aload 10
      // 0d0: aconst_null
      // 0d1: invokestatic a/C.L (Lcom/mojang/blaze3d/pipeline/RenderTarget;Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lcom/mojang/blaze3d/vertex/MeshData;Ljava/util/function/Consumer;)V
      // 0d4: goto 0e1
      // 0d7: ldc2_w -7453252742536003279
      // 0da: lload 1
      // 0db: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: athrow
      // 0e1: aload 10
      // 0e3: iload 5
      // 0e5: ifeq 0fa
      // 0e8: ifnull 12d
      // 0eb: goto 0f8
      // 0ee: ldc2_w -7453252742536003279
      // 0f1: lload 1
      // 0f2: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: aload 10
      // 0fa: invokevirtual com/mojang/blaze3d/vertex/MeshData.close ()V
      // 0fd: goto 12d
      // 100: astore 11
      // 102: iload 5
      // 104: ifeq 11e
      // 107: aload 10
      // 109: ifnull 12a
      // 10c: goto 119
      // 10f: ldc2_w -7453252742536003279
      // 112: lload 1
      // 113: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: athrow
      // 119: aload 10
      // 11b: invokevirtual com/mojang/blaze3d/vertex/MeshData.close ()V
      // 11e: goto 12a
      // 121: astore 12
      // 123: aload 11
      // 125: aload 12
      // 127: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 12a: aload 11
      // 12c: athrow
      // 12d: aload 8
      // 12f: iload 5
      // 131: ifeq 146
      // 134: ifnull 179
      // 137: goto 144
      // 13a: ldc2_w -7453252742536003279
      // 13d: lload 1
      // 13e: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: athrow
      // 144: aload 8
      // 146: invokevirtual a/ir.close ()V
      // 149: goto 179
      // 14c: astore 9
      // 14e: iload 5
      // 150: ifeq 16a
      // 153: aload 8
      // 155: ifnull 176
      // 158: goto 165
      // 15b: ldc2_w -7453252742536003279
      // 15e: lload 1
      // 15f: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: athrow
      // 165: aload 8
      // 167: invokevirtual a/ir.close ()V
      // 16a: goto 176
      // 16d: astore 10
      // 16f: aload 9
      // 171: aload 10
      // 173: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 176: aload 9
      // 178: athrow
      // 179: return
      // try (86 -> 99): 100 java/lang/Throwable
      // try (83 -> 87): 88 java/lang/Throwable
      // try (83 -> 104): 116 java/lang/Throwable
      // try (117 -> 121): 122 java/lang/Throwable
      // try (105 -> 108): 109 java/lang/Throwable
      // try (126 -> 128): 129 java/lang/Throwable
      // try (36 -> 135): 147 java/lang/Throwable
      // try (148 -> 152): 153 java/lang/Throwable
      // try (135 -> 139): 140 java/lang/Throwable
      // try (157 -> 159): 160 java/lang/Throwable
   }

   private Vec2 b(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      nW var4 = G6.y();

      Vec2 var10000;
      Vec2 var10001;
      float var10002;
      label22: {
         try {
            var10000 = new Vec2;
            var10001 = var10000;
            if (var4.sY() > 0.0F) {
               var10002 = var4.sY();
               break label22;
            }
         } catch (IllegalStateException var5) {
            throw b<"ô">(var5, 4825301138526985047L, var2);
         }

         var10002 = this.E.width;
      }

      var10001./* $VF: Unable to resugar constructor */<init>(var10002, var4.s8() > 0.0F ? var4.s8() : this.E.height);
      return var10000;
   }

   public static void m() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/BK.a J
      // 03: ldc2_w 40240199355055
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w 6832700923967758048
      // 0b: lload 0
      // 0c: invokedynamic ô (JJ)Z bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: getstatic a/BK.Q Ljava/util/List;
      // 14: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 19: astore 3
      // 1a: istore 2
      // 1b: aload 3
      // 1c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 21: ifeq 91
      // 24: aload 3
      // 25: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2a: checkcast a/BK
      // 2d: astore 4
      // 2f: aload 4
      // 31: iload 2
      // 32: ifne 5f
      // 35: getfield a/BK.E La/jf;
      // 38: ifnull 5d
      // 3b: goto 48
      // 3e: ldc2_w 6832478718100260720
      // 41: lload 0
      // 42: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: aload 4
      // 4a: getfield a/BK.E La/jf;
      // 4d: invokevirtual a/jf.destroyBuffers ()V
      // 50: goto 5d
      // 53: ldc2_w 6832478718100260720
      // 56: lload 0
      // 57: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: aload 4
      // 5f: iload 2
      // 60: ifne 85
      // 63: getfield a/BK.l La/jI;
      // 66: ifnull 8d
      // 69: goto 76
      // 6c: ldc2_w 6832478718100260720
      // 6f: lload 0
      // 70: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: aload 4
      // 78: goto 85
      // 7b: ldc2_w 6832478718100260720
      // 7e: lload 0
      // 7f: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/BK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: athrow
      // 85: getfield a/BK.l La/jI;
      // 88: invokeinterface a/jI.Q ()V 1
      // 8d: iload 2
      // 8e: ifeq 1b
      // 91: return
      // try (18 -> 23): 24 java/lang/IllegalStateException
      // try (21 -> 31): 32 java/lang/IllegalStateException
      // try (37 -> 41): 42 java/lang/IllegalStateException
      // try (39 -> 47): 48 java/lang/IllegalStateException
   }

   static {
      a();
      long var16 = a ^ 25733779877605L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var16 << var19 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var20 = var18.doFinal("ÞÎíÉ\u0088û-³\u0004©\u000e\u0016àrçç".getBytes("ISO-8859-1"));
      String var26 = a(var20).intern();
      int var10001 = -1;
      b = var26;
      e = new HashMap(13);
      Cipher var5;
      var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var11 = new long[2];
      int var8 = 0;
      String var9 = "·æÈ¸þ\u0010\u0082}wCçr 0Â\u001b";
      int var10 = "·æÈ¸þ\u0010\u0082}wCçr 0Â\u001b".length();
      byte var7 = 0;

      do {
         var10001 = var7;
         var7 += 8;
         byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
         var10001 = var8++;
         long var13 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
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
         long var10004 = (var15[0] & 255L) << 56
            | (var15[1] & 255L) << 48
            | (var15[2] & 255L) << 40
            | (var15[3] & 255L) << 32
            | (var15[4] & 255L) << 24
            | (var15[5] & 255L) << 16
            | (var15[6] & 255L) << 8
            | var15[7] & 255L;
         byte var31 = -1;
         var11[var10001] = var10004;
      } while (var7 < var10);

      c = var11;
      d = new ConcurrentHashMap();
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -8469702021090859619L;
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
      long var29 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      byte var25 = -1;
      f = var29;
      Q = new ArrayList<>();
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 26796;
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
         throw new RuntimeException("a/BK", var15);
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
         throw new RuntimeException("a/BK" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 48;
         case 1 -> 16;
         case 2 -> 53;
         case 3 -> 29;
         case 4 -> 45;
         case 5 -> 12;
         case 6 -> 38;
         case 7 -> 9;
         case 8 -> 19;
         case 9 -> 6;
         case 10 -> 31;
         case 11 -> 28;
         case 12 -> 51;
         case 13 -> 59;
         case 14 -> 34;
         case 15 -> 39;
         case 16 -> 27;
         case 17 -> 8;
         case 18 -> 30;
         case 19 -> 37;
         case 20 -> 42;
         case 21 -> 63;
         case 22 -> 44;
         case 23 -> 56;
         case 24 -> 14;
         case 25 -> 61;
         case 26 -> 26;
         case 27 -> 22;
         case 28 -> 3;
         case 29 -> 62;
         case 30 -> 5;
         case 31 -> 10;
         case 32 -> 58;
         case 33 -> 36;
         case 34 -> 43;
         case 35 -> 11;
         case 36 -> 25;
         case 37 -> 41;
         case 38 -> 54;
         case 39 -> 49;
         case 40 -> 55;
         case 41 -> 50;
         case 42 -> 4;
         case 43 -> 7;
         case 44 -> 13;
         case 45 -> 2;
         case 46 -> 18;
         case 47 -> 20;
         case 48 -> 60;
         case 49 -> 47;
         case 50 -> 32;
         case 51 -> 15;
         case 52 -> 23;
         case 53 -> 52;
         case 54 -> 40;
         case 55 -> 21;
         case 56 -> 17;
         case 57 -> 1;
         case 58 -> 46;
         case 59 -> 24;
         case 60 -> 57;
         case 61 -> 35;
         case 62 -> 0;
         default -> 33;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      h[0] = "2Z\"\u0017";
      h[1] = "\u0015qYjE4\u001e~H%?0\r\u007fXj\t4\u001a";
      h[2] = "A~al";
      h[3] = boolean.class;
      i[3] = "java/lang/Boolean";
      h[4] = void.class;
      i[4] = "java/lang/Void";
      h[5] = "J}'|";
      h[6] = "D4BM\\\u0003O;S\u0002=\rD0WX";
      h[7] = "\u0018u\u00039\u0018FJm\u001f3ge!3\u001dk\u0018ZL1B1\u0005*";
      h[8] = "s\u0004\u001dSOs+\u0015\tD4UHL\u0001JKl%N^\u0010V\u001c";
      h[9] = "\t\u007fgau\u0013[g{k\n\u001209y3u\u000f];&ih\u007f";
      h[10] = "#\tS\\p\r4\u0011\u0005?kr}\u001eA^~\u0012~HZS\u0002K-\u000b\\CbH{\u0010Q?";
      h[11] = "/;J;K\u0011}#V14$\u0016}TiK\r{\u007f\u000b3V}-{Sg\u0005\u0018i#Eg4";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, BK.class.getClassLoader());
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            h[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  h[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(452039894668325L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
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
            h[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(452039894668325L, 0L);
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
                  h[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(452039894668325L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'r' && var8 != 209 && var8 != '$' && var8 != 'k') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'n') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 244) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'r') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 209) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == '$') {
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
         throw new RuntimeException("a/BK" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
