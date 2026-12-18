package a;

import com.mojang.blaze3d.opengl.GlTexture;
import com.mojang.blaze3d.systems.GpuSurface;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutorService;
import native.Loader;
import org.lwjgl.opengl.GL32C;
import org.lwjgl.opengl.GLCapabilities;

public class ye extends yn {
   private GLCapabilities R;
   private SY v;
   private ExecutorService o;
   private CompletableFuture<Long> P;
   private long z;
   private long L;
   private GLCapabilities O;
   private static int u;
   private static long b;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map e;
   private static long[] f;
   private static ConcurrentMap g;
   private static Map h;
   private static Object[] k;
   private static String[] l;

   @Override
   public native int z();

   @Override
   public native boolean i();

   @Override
   public native long R(long var1);

   @Override
   public native long Z(int var1, int var2, CharSequence var3, long var4);

   @Override
   public native boolean w(long var1);

   @Override
   public native void d();

   @Override
   public boolean A() {
      long var1 = b ^ 124632094937491L;
      int var10000 = d<"â">(-1654742775327570739L, var1);
      d<"W">(this, -1654136422024847520L, var1);
      int var3 = var10000;

      try {
         long var10;
         var10000 = (var10 = this.z - 0L) == 0L ? 0 : (var10 < 0L ? -1 : 1);
         if (var3 != 0) {
            return (boolean)var10000;
         }

         if (!var10000) {
            return true;
         }
      } catch (RuntimeException var8) {
         throw d<"â">(var8, -1655014923089896803L, var1);
      }

      try {
         GL32C.glWaitSync(this.z, 0, b<"y">(13000, 4026759089828264371L ^ var1));
      } finally {
         GL32C.glDeleteSync(this.z);
         this.z = b<"y">(4831, 1684783736973941157L ^ var1);
      }

      return true;
   }

   @Override
   public void n() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ye.b J
      // 03: ldc2_w 122770301221832
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -8984062488945709418
      // 0b: lload 1
      // 0c: invokedynamic â (JJ)I bsm=a/ye.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifne 36
      // 17: getfield a/ye.P Ljava/util/concurrent/CompletableFuture;
      // 1a: ifnonnull 35
      // 1d: goto 2a
      // 20: ldc2_w -8983790374475534138
      // 23: lload 1
      // 24: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/ye.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: return
      // 2b: ldc2_w -8983790374475534138
      // 2e: lload 1
      // 2f: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/ye.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 0
      // 36: getfield a/ye.P Ljava/util/concurrent/CompletableFuture;
      // 39: astore 4
      // 3b: aload 0
      // 3c: aconst_null
      // 3d: putfield a/ye.P Ljava/util/concurrent/CompletableFuture;
      // 40: aload 0
      // 41: aload 4
      // 43: invokevirtual java/util/concurrent/CompletableFuture.join ()Ljava/lang/Object;
      // 46: checkcast java/lang/Long
      // 49: invokevirtual java/lang/Long.longValue ()J
      // 4c: putfield a/ye.z J
      // 4f: return
      // try (8 -> 13): 14 java/lang/RuntimeException
      // try (11 -> 19): 19 java/lang/RuntimeException
   }

   @Override
   public boolean n(GpuSurface var1, GpuTextureView var2) {
      long var3 = b ^ 84453580800789L;
      long var5 = var3 ^ 65670832488963L;

      try {
         boolean var7 = d<"W">(this, new Object[]{var5, (GlTexture)var2.texture()}, -321831323427809071L, var3);
         d<"W">(this, -320478891649249818L, var3);
         return var7;
      } finally {
         var1.present();
      }
   }

   @Override
   public native void C();

   private boolean o(Object[] param1) {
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
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast com/mojang/blaze3d/opengl/GlTexture
      // 011: astore 2
      // 012: pop
      // 013: getstatic a/ye.b J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w 23843985736948
      // 01e: lxor
      // 01f: dup2
      // 020: bipush 48
      // 022: lushr
      // 023: l2i
      // 024: istore 5
      // 026: dup2
      // 027: bipush 16
      // 029: lshl
      // 02a: bipush 32
      // 02c: lushr
      // 02d: l2i
      // 02e: istore 6
      // 030: dup2
      // 031: bipush 48
      // 033: lshl
      // 034: bipush 48
      // 036: lushr
      // 037: l2i
      // 038: istore 7
      // 03a: pop2
      // 03b: pop2
      // 03c: ldc2_w -9146126000945124138
      // 03f: lload 3
      // 040: invokedynamic â (JJ)I bsm=a/ye.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: aload 0
      // 046: getfield a/ye.o Ljava/util/concurrent/ExecutorService;
      // 049: astore 9
      // 04b: istore 8
      // 04d: aload 9
      // 04f: ifnonnull 065
      // 052: new java/lang/IllegalStateException
      // 055: dup
      // 056: aconst_null
      // 057: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 05a: athrow
      // 05b: ldc2_w -9145836293768940922
      // 05e: lload 3
      // 05f: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/ye.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: athrow
      // 065: aload 0
      // 066: lload 3
      // 067: lconst_0
      // 068: lcmp
      // 069: iflt 092
      // 06c: iload 8
      // 06e: ifne 092
      // 071: getfield a/ye.P Ljava/util/concurrent/CompletableFuture;
      // 074: ifnonnull 0ac
      // 077: goto 084
      // 07a: ldc2_w -9145836293768940922
      // 07d: lload 3
      // 07e: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/ye.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: athrow
      // 084: aload 0
      // 085: goto 092
      // 088: ldc2_w -9145836293768940922
      // 08b: lload 3
      // 08c: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/ye.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: iload 8
      // 094: ifne 0c0
      // 097: getfield a/ye.z J
      // 09a: lconst_0
      // 09b: lcmp
      // 09c: ifeq 0bf
      // 09f: goto 0ac
      // 0a2: ldc2_w -9145836293768940922
      // 0a5: lload 3
      // 0a6: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/ye.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: athrow
      // 0ac: new java/lang/IllegalStateException
      // 0af: dup
      // 0b0: aconst_null
      // 0b1: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 0b4: athrow
      // 0b5: ldc2_w -9145836293768940922
      // 0b8: lload 3
      // 0b9: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/ye.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: aload 0
      // 0c0: ldc2_w -9146736386067504293
      // 0c3: lload 3
      // 0c4: invokedynamic W (Ljava/lang/Object;JJ)[I bsm=a/ye.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: astore 10
      // 0cb: aload 10
      // 0cd: bipush 0
      // 0ce: iaload
      // 0cf: iload 8
      // 0d1: ifne 10b
      // 0d4: ifle 10a
      // 0d7: goto 0e4
      // 0da: ldc2_w -9145836293768940922
      // 0dd: lload 3
      // 0de: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/ye.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: aload 10
      // 0e6: bipush 1
      // 0e7: iaload
      // 0e8: iload 8
      // 0ea: ifne 110
      // 0ed: goto 0fa
      // 0f0: ldc2_w -9145836293768940922
      // 0f3: lload 3
      // 0f4: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/ye.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: athrow
      // 0fa: ifgt 10c
      // 0fd: goto 10a
      // 100: ldc2_w -9145836293768940922
      // 103: lload 3
      // 104: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/ye.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: bipush 0
      // 10b: ireturn
      // 10c: aload 2
      // 10d: invokevirtual com/mojang/blaze3d/opengl/GlTexture.glId ()I
      // 110: istore 11
      // 112: sipush 10238
      // 115: aload 2
      // 116: bipush 0
      // 117: invokevirtual com/mojang/blaze3d/opengl/GlTexture.getWidth (I)I
      // 11a: istore 12
      // 11c: ldc2_w 5255015393415148050
      // 11f: lload 3
      // 120: lxor
      // 121: aload 2
      // 122: bipush 0
      // 123: invokevirtual com/mojang/blaze3d/opengl/GlTexture.getHeight (I)I
      // 126: istore 13
      // 128: invokedynamic k (IJ)I bsm=a/ye.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: bipush 0
      // 12e: invokestatic org/lwjgl/opengl/GL32C.glFenceSync (II)J
      // 131: lstore 14
      // 133: invokestatic org/lwjgl/opengl/GL11C.glFlush ()V
      // 136: aload 0
      // 137: aload 0
      // 138: iload 5
      // 13a: i2s
      // 13b: iload 6
      // 13d: iload 7
      // 13f: iload 11
      // 141: iload 12
      // 143: iload 13
      // 145: aload 10
      // 147: lload 14
      // 149: invokedynamic get (La/ye;SIIIII[IJ)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/ye.lambda$presentOverlay$0 (SIIIII[IJ)Ljava/lang/Long;, ()Ljava/lang/Long; ]
      // 14e: aload 9
      // 150: invokestatic java/util/concurrent/CompletableFuture.supplyAsync (Ljava/util/function/Supplier;Ljava/util/concurrent/Executor;)Ljava/util/concurrent/CompletableFuture;
      // 153: putfield a/ye.P Ljava/util/concurrent/CompletableFuture;
      // 156: goto 189
      // 159: astore 16
      // 15b: lload 14
      // 15d: iload 8
      // 15f: ifne 183
      // 162: lconst_0
      // 163: lcmp
      // 164: ifeq 186
      // 167: goto 174
      // 16a: ldc2_w -9145836293768940922
      // 16d: lload 3
      // 16e: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/ye.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: athrow
      // 174: lload 14
      // 176: goto 183
      // 179: ldc2_w -9145836293768940922
      // 17c: lload 3
      // 17d: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/ye.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: athrow
      // 183: invokestatic org/lwjgl/opengl/GL32C.glDeleteSync (J)V
      // 186: aload 16
      // 188: athrow
      // 189: bipush 1
      // 18a: ireturn
      // try (116 -> 127): 128 java/lang/RuntimeException
      // try (110 -> 121): 122 java/lang/RuntimeException
      // try (105 -> 111): 112 java/lang/RuntimeException
      // try (82 -> 96): 96 java/lang/RuntimeException
      // try (80 -> 86): 87 java/lang/RuntimeException
      // try (67 -> 75): 76 java/lang/RuntimeException
      // try (60 -> 69): 70 java/lang/RuntimeException
      // try (49 -> 56): 56 java/lang/RuntimeException
      // try (154 -> 169): 170 java/lang/RuntimeException
      // try (171 -> 177): 178 java/lang/RuntimeException
      // try (174 -> 183): 184 java/lang/RuntimeException
   }

   private native long q(Object[] var1);

   private native void H(Object[] var1);

   private native void Y(Object[] var1);

   private native void a(Object[] var1);

   public static void V(int var0) {
      u = var0;
   }

   public static int p() {
      return u;
   }

   public static native int b();

   static {
      Loader.initClass(ye.class);
      _bf76bb14936e7cbfc007b04e1f6d68d7();
   }

   private static native RuntimeException a(RuntimeException var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native long b(int var0, long var1);

   private static native long a(int var0, long var1, long var3, int var5, long var6);

   private static native long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native int e(long var0, long var2);

   private static native void c();

   private static native Class f(long var0, long var2);

   private static native Field c(Class var0, String var1, Class var2);

   private static native Field d(Class var0, String var1, Class var2);

   private static native Field g(long var0, long var2);

   private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method h(long var0, long var2);

   private static native MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite d(Lookup var0, String var1, MethodType var2);

   private static native void _bf76bb14936e7cbfc007b04e1f6d68d7();
}
