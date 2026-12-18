package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Consumer;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class WJ {
   private static int G;
   private static double Q;
   private static double I;
   private static int u;
   private static int g;
   private static int c;
   private static int K;
   private final CQ<CFv> w;
   private final Gn X;
   private final CJq H;
   private static long a;
   private static String b;
   private static long[] d;
   private static ConcurrentMap e;
   private static Map f;
   private static Object[] h;
   private static String[] i;

   public WJ() {
      long var1 = a ^ 100200433670786L;
      super();
      this.w = new CQ<>(a<"y">(2824, 698603897259602206L ^ var1));
      this.X = new Gn();
      this.H = new CJq();
   }

   public native void d(M var1, CFv var2);

   public native void M();

   public native double h(long var1, double var3);

   public native int Q();

   public native wV W();

   public void F(Consumer<pr> var1) {
      long var2 = a ^ 12064585757398L;
      boolean var10000 = b<"x">(-1845114949513279587L, var2);
      Iterator var5 = this.w.M().iterator();
      boolean var4 = var10000;

      while (var5.hasNext()) {
         CFv var6 = (CFv)var5.next();
         Iterator var7 = b<"G">(var6, -1842727992391387913L, var2).iterator();

         while (true) {
            if (var7.hasNext()) {
               pr var8 = (pr)var7.next();
               if (var4) {
                  break;
               }

               try {
                  if (this.S(var8)) {
                     var1.accept(var8);
                  }
               } catch (Pl var9) {
                  throw b<"x">(var9, -1843767943780197230L, var2);
               }

               if (!var4) {
                  continue;
               }
            }

            if (var4) {
               return;
            }
            break;
         }
      }
   }

   public List<CFj> K(M param1, int param2, Set<jw> param3, Set<Sm> param4, Cv param5, int param6, double param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/WJ.a J
      // 003: ldc2_w 30984067804426
      // 006: lxor
      // 007: lstore 9
      // 009: ldc2_w 4159289131940993089
      // 00c: lload 9
      // 00e: invokedynamic x (JJ)Z bsm=a/WJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: aload 0
      // 014: getfield a/WJ.H La/CJq;
      // 017: invokevirtual a/CJq.v ()V
      // 01a: istore 11
      // 01c: aload 0
      // 01d: getfield a/WJ.w La/CQ;
      // 020: invokevirtual a/CQ.M ()Ljava/util/Collection;
      // 023: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 028: astore 12
      // 02a: aload 12
      // 02c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 031: ifeq 06b
      // 034: aload 12
      // 036: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 03b: checkcast a/CFv
      // 03e: astore 13
      // 040: aload 0
      // 041: iload 11
      // 043: ifne 09e
      // 046: getfield a/WJ.H La/CJq;
      // 049: aload 13
      // 04b: ldc2_w 4158189093570965221
      // 04e: lload 9
      // 050: invokedynamic G (Ljava/lang/Object;JJ)J bsm=a/WJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: invokevirtual a/CJq.J (J)V
      // 058: iload 11
      // 05a: ifeq 02a
      // 05d: goto 06b
      // 060: ldc2_w 4158379389991076686
      // 063: lload 9
      // 065: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/WJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: athrow
      // 06b: aload 0
      // 06c: getfield a/WJ.X La/Gn;
      // 06f: aload 1
      // 070: ldc2_w 4157821890103799270
      // 073: lload 9
      // 075: invokedynamic G (Ljava/lang/Object;JJ)I bsm=a/WJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: aload 1
      // 07b: ldc2_w 4157571265319891701
      // 07e: lload 9
      // 080: invokedynamic G (Ljava/lang/Object;JJ)I bsm=a/WJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: iload 2
      // 086: iload 6
      // 088: iadd
      // 089: getstatic a/WJ.K I
      // 08c: invokevirtual a/Gn.m (IIII)V
      // 08f: aload 0
      // 090: getfield a/WJ.w La/CQ;
      // 093: aload 0
      // 094: aload 3
      // 095: invokedynamic T (La/WJ;Ljava/util/Set;)La/er; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (JLjava/lang/Object;)V, a/WJ.lambda$candidates$0 (Ljava/util/Set;JLa/CFv;)V, (JLa/CFv;)V ]
      // 09a: invokevirtual a/CQ.V (La/er;)V
      // 09d: aload 0
      // 09e: getfield a/WJ.X La/Gn;
      // 0a1: ldc2_w 4159233206464878440
      // 0a4: lload 9
      // 0a6: invokedynamic G (Ljava/lang/Object;JJ)V bsm=a/WJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: new java/util/ArrayList
      // 0ae: dup
      // 0af: invokespecial java/util/ArrayList.<init> ()V
      // 0b2: astore 12
      // 0b4: aload 0
      // 0b5: getfield a/WJ.w La/CQ;
      // 0b8: aload 0
      // 0b9: aload 1
      // 0ba: iload 2
      // 0bb: aload 4
      // 0bd: iload 6
      // 0bf: aload 3
      // 0c0: aload 5
      // 0c2: dload 7
      // 0c4: aload 12
      // 0c6: invokedynamic T (La/WJ;La/M;ILjava/util/Set;ILjava/util/Set;La/Cv;DLjava/util/List;)La/er; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (JLjava/lang/Object;)V, a/WJ.lambda$candidates$1 (La/M;ILjava/util/Set;ILjava/util/Set;La/Cv;DLjava/util/List;JLa/CFv;)V, (JLa/CFv;)V ]
      // 0cb: invokevirtual a/CQ.V (La/er;)V
      // 0ce: aload 12
      // 0d0: invokestatic a/WJ.J (Ljava/util/List;)V
      // 0d3: aload 12
      // 0d5: invokedynamic applyAsDouble ()Ljava/util/function/ToDoubleFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)D, a/CFj.V ()D, (La/CFj;)D ]
      // 0da: invokestatic java/util/Comparator.comparingDouble (Ljava/util/function/ToDoubleFunction;)Ljava/util/Comparator;
      // 0dd: invokeinterface java/util/Comparator.reversed ()Ljava/util/Comparator; 1
      // 0e2: invokeinterface java/util/List.sort (Ljava/util/Comparator;)V 2
      // 0e7: aload 12
      // 0e9: ldc2_w 4159017324863035812
      // 0ec: lload 9
      // 0ee: invokedynamic x (JJ)Z bsm=a/WJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: ifeq 123
      // 0f6: iload 11
      // 0f8: ifeq 118
      // 0fb: goto 109
      // 0fe: ldc2_w 4158379389991076686
      // 101: lload 9
      // 103: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/WJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: athrow
      // 109: bipush 0
      // 10a: goto 119
      // 10d: ldc2_w 4158379389991076686
      // 110: lload 9
      // 112: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/WJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: bipush 1
      // 119: ldc2_w 4157313801945293126
      // 11c: lload 9
      // 11e: invokedynamic x (ZJJ)V bsm=a/WJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: areturn
      // try (23 -> 34): 35 a/Pl
      // try (69 -> 96): 97 a/Pl
      // try (94 -> 103): 103 a/Pl
   }

   private native @Nullable vl v(CFv var1, Set<Sm> var2, List<C0x> var3);

   private native boolean S(pr var1);

   private void K(int param1, int param2, int param3, Set<jw> param4, List<C0x> param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/WJ.a J
      // 03: ldc2_w 40920240639018
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -7451619994156609261
      // 0c: lload 6
      // 0e: invokedynamic x (JJ)Z bsm=a/WJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: aload 4
      // 15: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 1a: astore 9
      // 1c: istore 8
      // 1e: aload 9
      // 20: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 25: ifeq ae
      // 28: aload 9
      // 2a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2f: checkcast a/jw
      // 32: astore 10
      // 34: aload 0
      // 35: getfield a/WJ.X La/Gn;
      // 38: bipush 2
      // 39: aload 10
      // 3b: invokevirtual a/jw.ordinal ()I
      // 3e: iadd
      // 3f: iload 1
      // 40: iload 2
      // 41: iload 3
      // 42: ldc2_w -7452032860711393753
      // 45: lload 6
      // 47: invokedynamic G (Ljava/lang/Object;IIIIJJ)D bsm=a/WJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: dstore 11
      // 4e: dload 11
      // 50: dconst_0
      // 51: dcmpl
      // 52: iload 8
      // 54: ifeq a8
      // 57: ifle a9
      // 5a: goto 68
      // 5d: ldc2_w -7451855271987781010
      // 60: lload 6
      // 62: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/WJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: aload 5
      // 6a: new a/C0x
      // 6d: dup
      // 6e: ldc2_w -7451962995151796111
      // 71: lload 6
      // 73: invokedynamic P (JJ)La/CFr; bsm=a/WJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: aload 10
      // 7a: invokevirtual a/jw.z ()Ljava/lang/String;
      // 7d: dload 11
      // 7f: aload 10
      // 81: ldc2_w -7453137964032035772
      // 84: lload 6
      // 86: invokedynamic G (Ljava/lang/Object;JJ)D bsm=a/WJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: ddiv
      // 8c: invokestatic java/lang/Math.round (D)J
      // 8f: l2i
      // 90: dload 11
      // 92: invokespecial a/C0x.<init> (La/CFr;Ljava/lang/String;ID)V
      // 95: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 9a: goto a8
      // 9d: ldc2_w -7451855271987781010
      // a0: lload 6
      // a2: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/WJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: athrow
      // a8: pop
      // a9: iload 8
      // ab: ifne 1e
      // ae: return
      // try (31 -> 37): 38 a/Pl
      // try (36 -> 61): 62 a/Pl
   }

   private static native void J(List<CFj> var0);

   private static native boolean X(Wp var0, Set<jw> var1);

   static {
      Loader.initClass(WJ.class);
      _042d3384f618c7200a7e3d2e1ea19598();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _042d3384f618c7200a7e3d2e1ea19598();
}
