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
import lombok.Generated;
import native.Loader;

public class xm extends xC {
   private final bZ o;
   private final ri I;
   private final ri l;
   private final bF F;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long[] f;
   private static ConcurrentMap g;
   private static Map h;
   private static long j;
   private static Object[] k;
   private static String[] n;

   public xm() {
      long var1 = a ^ 40286744485902L;
      super(eu.B(78, true, zO.r));
      c<"ç">(-4861381750682051549L, var1);
      this.o = new bZ(
         this,
         c<"ç">(
            new int[]{
               77,
               111,
               100,
               101
            },
            -4860697070688561814L,
            var1
         )
      );

      try {
         bZ var10003 = this.o;
         this.I = new ri(var10003, "Enable For All");
         var10003 = this.o;
         this.l = c<"G">(new ri(var10003, "Specific Servers"), -4861517465830310145L, var1);
         this.F = (bF)c<"G">(
            c<"G">(
               c<"G">(new bF(this, "Servers"), 1024, -4861623066958418184L, var1),
               "hypixel.net, play.example.com",
               -4861288837277562690L,
               var1
            ),
            "anarchia.gg",
            -4862285829913261190L,
            var1
         );
         c<"G">(this.F, this.l::P, -4859539323092337762L, var1);
         if (!c<"ç">(-4860830867651146916L, var1)) {
            c<"ç">("ciO7s", -4861271933438370350L, var1);
         }
      } catch (Pl var4) {
         throw c<"ç">(var4, -4859909451170385581L, var1);
      }
   }

   @Override
   public native void W();

   @EventHandler
   public void m(Yo param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/xm.a J
      // 003: ldc2_w 119922354290845
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 32810454587102
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 119278315214157
      // 014: lxor
      // 015: dup2
      // 016: bipush 48
      // 018: lushr
      // 019: l2i
      // 01a: istore 6
      // 01c: dup2
      // 01d: bipush 16
      // 01f: lshl
      // 020: bipush 32
      // 022: lushr
      // 023: l2i
      // 024: istore 7
      // 026: dup2
      // 027: bipush 48
      // 029: lshl
      // 02a: bipush 48
      // 02c: lushr
      // 02d: l2i
      // 02e: istore 8
      // 030: pop2
      // 031: dup2
      // 032: ldc2_w 17342502653717
      // 035: lxor
      // 036: lstore 9
      // 038: dup2
      // 039: ldc2_w 71817173032487
      // 03c: lxor
      // 03d: dup2
      // 03e: bipush 48
      // 040: lushr
      // 041: l2i
      // 042: istore 11
      // 044: dup2
      // 045: bipush 16
      // 047: lshl
      // 048: bipush 32
      // 04a: lushr
      // 04b: l2i
      // 04c: istore 12
      // 04e: dup2
      // 04f: bipush 48
      // 051: lshl
      // 052: bipush 48
      // 054: lushr
      // 055: l2i
      // 056: istore 13
      // 058: pop2
      // 059: pop2
      // 05a: ldc2_w -7197967441554850640
      // 05d: lload 2
      // 05e: invokedynamic ç (JJ)Ljava/lang/String; bsm=a/xm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: aload 1
      // 064: ldc2_w -7197339553959925361
      // 067: lload 2
      // 068: invokedynamic G (Ljava/lang/Object;JJ)La/Di; bsm=a/xm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: astore 16
      // 06f: astore 14
      // 071: aload 16
      // 073: aload 14
      // 075: ifnull 09a
      // 078: instanceof a/yA
      // 07b: ifeq 0a4
      // 07e: goto 08b
      // 081: ldc2_w -7197478260066692672
      // 084: lload 2
      // 085: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/xm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: aload 16
      // 08d: goto 09a
      // 090: ldc2_w -7197478260066692672
      // 093: lload 2
      // 094: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/xm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: athrow
      // 09a: checkcast a/yA
      // 09d: astore 15
      // 09f: aload 14
      // 0a1: ifnonnull 0af
      // 0a4: return
      // 0a5: ldc2_w -7197478260066692672
      // 0a8: lload 2
      // 0a9: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/xm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: athrow
      // 0af: aload 0
      // 0b0: aload 14
      // 0b2: ifnull 0ee
      // 0b5: lload 4
      // 0b7: bipush 1
      // 0b8: anewarray 271
      // 0bb: dup_x2
      // 0bc: dup_x2
      // 0bd: pop
      // 0be: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c1: bipush 0
      // 0c2: swap
      // 0c3: aastore
      // 0c4: invokevirtual a/xm.l ([Ljava/lang/Object;)Z
      // 0c7: ifne 0e2
      // 0ca: goto 0d7
      // 0cd: ldc2_w -7197478260066692672
      // 0d0: lload 2
      // 0d1: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/xm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: athrow
      // 0d7: return
      // 0d8: ldc2_w -7197478260066692672
      // 0db: lload 2
      // 0dc: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/xm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: athrow
      // 0e2: aload 1
      // 0e3: bipush 1
      // 0e4: ldc2_w -7198186992743068578
      // 0e7: lload 2
      // 0e8: invokedynamic G (Ljava/lang/Object;ZJJ)V bsm=a/xm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: aload 0
      // 0ee: ldc2_w -7198250839579239789
      // 0f1: lload 2
      // 0f2: invokedynamic ç (Ljava/lang/Object;JJ)La/CPV; bsm=a/xm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: aload 15
      // 0f9: ldc2_w -7198463409817343423
      // 0fc: lload 2
      // 0fd: invokedynamic G (Ljava/lang/Object;JJ)Ljava/util/UUID; bsm=a/xm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: invokevirtual a/CPV.q (Ljava/lang/Object;)La/CPV;
      // 105: aload 0
      // 106: iload 11
      // 108: i2s
      // 109: iload 12
      // 10b: iload 13
      // 10d: i2c
      // 10e: aload 15
      // 110: invokedynamic run (La/xm;SICLa/yA;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/xm.lambda$onPacket$0 (SICLa/yA;)V, ()V ]
      // 115: invokevirtual a/CPV.c (Ljava/lang/Runnable;)La/CPV;
      // 118: getstatic a/xm.j J
      // 11b: invokevirtual a/CPV.v (J)La/CPV;
      // 11e: aload 0
      // 11f: aload 15
      // 121: iload 6
      // 123: i2s
      // 124: iload 7
      // 126: iload 8
      // 128: i2c
      // 129: invokedynamic run (La/xm;La/yA;SIC)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/xm.lambda$onPacket$1 (La/yA;SIC)V, ()V ]
      // 12e: invokevirtual a/CPV.c (Ljava/lang/Runnable;)La/CPV;
      // 131: invokevirtual a/CPV.n ()La/Wc;
      // 134: astore 16
      // 136: ldc2_w -7197923840363494955
      // 139: lload 2
      // 13a: invokedynamic ç (JJ)La/ia; bsm=a/xm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: ldc2_w -7198634764254820368
      // 142: lload 2
      // 143: invokedynamic G (Ljava/lang/Object;JJ)La/jp; bsm=a/xm.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: lload 9
      // 14a: aload 16
      // 14c: invokedynamic run (JLa/Wc;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/xm.lambda$onPacket$2 (JLa/Wc;)V, ()V ]
      // 151: invokeinterface a/jp.execute (Ljava/lang/Runnable;)V 2
      // 156: return
      // try (69 -> 74): 75 a/Pl
      // try (72 -> 80): 81 a/Pl
      // try (87 -> 90): 90 a/Pl
      // try (94 -> 109): 110 a/Pl
      // try (97 -> 115): 115 a/Pl
   }

   private native void F(Object[] var1);

   private native boolean l(Object[] var1);

   private native boolean P(Object[] var1);

   private native boolean x(Object[] var1);

   private native String k(Object[] var1);

   private native String s(Object[] var1);

   private native boolean H(Object[] var1);

   private native boolean Q(Object[] var1);

   @Generated
   public native bZ D();

   @Generated
   public native ri u();

   @Generated
   public native ri b();

   @Generated
   public native bF p();

   static {
      Loader.initClass(xm.class);
      _82fbe61c423e0e48f6f6d904565f9fc7();
   }

   private static native Pl a(Pl var0);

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

   private static native void _82fbe61c423e0e48f6f6d904565f9fc7();
}
