package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class dh {
   private final ER t;
   private final List<a> f;
   private List<xC> L;
   private int[] v;
   private long R;
   private static int[] k;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public dh(ER var1) {
      long var2 = a ^ 50893604059990L;
      super();
      this.f = new ArrayList<>();
      this.v = new int[0];
      this.t = var1;
      a<"Ç">(this, 5106035718763106213L, var2);
   }

   @EventHandler(priority = Priority.CRITICAL)
   public native void n(Y5 var1);

   private void g(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 46552515996500L;
      a<"ö">(this, new Object[]{var4}, -8966469564623769963L, var2);
      Y4 var6 = new Y4();
      a<"ö">(var6, -8966072380720021681L, var2);
      this.t.z();
      this.R++;
   }

   @EventHandler
   public native void e(Yr var1);

   @EventHandler
   public native void B(Ya var1);

   public native zD p(Object var1, tY var2, Priority var3);

   public native @Nullable zD M(Object var1, Priority var2, CEb var3, CEb... var4);

   public boolean w(Object var1, CEb var2) {
      return G1.F(var1, var2);
   }

   public native @Nullable Object Y(CEb var1);

   public native void y(Object var1, CEb var2);

   public native long m();

   public @Nullable zC h() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/dh.a J
      // 03: ldc2_w 38555976492720
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 105222874722919
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w -2648512019235484844
      // 13: lload 1
      // 14: invokedynamic Ç (JJ)[I bsm=a/dh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: aload 0
      // 1a: lload 3
      // 1b: bipush 1
      // 1c: anewarray 4
      // 1f: dup_x2
      // 20: dup_x2
      // 21: pop
      // 22: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 25: bipush 0
      // 26: swap
      // 27: aastore
      // 28: invokevirtual a/dh.W ([Ljava/lang/Object;)Ljava/util/List;
      // 2b: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 30: astore 6
      // 32: astore 5
      // 34: aload 6
      // 36: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 3b: ifeq b2
      // 3e: aload 6
      // 40: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 45: checkcast a/xC
      // 48: astore 7
      // 4a: aload 7
      // 4c: aload 5
      // 4e: ifnonnull 79
      // 51: ldc2_w -2652318880744561514
      // 54: lload 1
      // 55: invokedynamic ö (Ljava/lang/Object;JJ)Z bsm=a/dh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: ifeq ad
      // 5d: goto 6a
      // 60: ldc2_w -2652065800586126402
      // 63: lload 1
      // 64: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/dh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: aload 7
      // 6c: goto 79
      // 6f: ldc2_w -2652065800586126402
      // 72: lload 1
      // 73: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/dh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: aload 5
      // 7b: ifnonnull a9
      // 7e: checkcast a/zC
      // 81: ldc2_w -2648840569469850830
      // 84: lload 1
      // 85: invokedynamic ö (Ljava/lang/Object;JJ)La/zr; bsm=a/dh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: ifnull ad
      // 8d: goto 9a
      // 90: ldc2_w -2652065800586126402
      // 93: lload 1
      // 94: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/dh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: athrow
      // 9a: aload 7
      // 9c: goto a9
      // 9f: ldc2_w -2652065800586126402
      // a2: lload 1
      // a3: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/dh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: athrow
      // a9: checkcast a/zC
      // ac: areturn
      // ad: aload 5
      // af: ifnull 34
      // b2: aconst_null
      // b3: areturn
      // try (35 -> 42): 43 a/Pl
      // try (38 -> 48): 49 a/Pl
      // try (53 -> 60): 61 a/Pl
      // try (55 -> 66): 67 a/Pl
   }

   public native zr N();

   public boolean w() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/dh.a J
      // 03: ldc2_w 15000933347910
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 124273571407505
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w 1137360032654434210
      // 13: lload 1
      // 14: invokedynamic Ç (JJ)[I bsm=a/dh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: aload 0
      // 1a: lload 3
      // 1b: bipush 1
      // 1c: anewarray 4
      // 1f: dup_x2
      // 20: dup_x2
      // 21: pop
      // 22: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 25: bipush 0
      // 26: swap
      // 27: aastore
      // 28: invokevirtual a/dh.W ([Ljava/lang/Object;)Ljava/util/List;
      // 2b: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 30: astore 6
      // 32: astore 5
      // 34: aload 6
      // 36: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 3b: ifeq 83
      // 3e: aload 6
      // 40: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 45: checkcast a/xC
      // 48: astore 7
      // 4a: aload 7
      // 4c: ldc2_w 1136944168219537504
      // 4f: lload 1
      // 50: invokedynamic ö (Ljava/lang/Object;JJ)Z bsm=a/dh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: aload 5
      // 57: ifnonnull 84
      // 5a: aload 5
      // 5c: ifnonnull 7d
      // 5f: goto 6c
      // 62: ldc2_w 1137113280693653320
      // 65: lload 1
      // 66: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/dh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: ifeq 7e
      // 6f: goto 7c
      // 72: ldc2_w 1137113280693653320
      // 75: lload 1
      // 76: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/dh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: bipush 1
      // 7d: ireturn
      // 7e: aload 5
      // 80: ifnull 34
      // 83: bipush 0
      // 84: ireturn
      // try (35 -> 43): 44 a/Pl
      // try (41 -> 49): 50 a/Pl
   }

   public native @Nullable dy y(double var1);

   private native void c(Object[] var1);

   private void w(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = (var2 ^ 106095834356429L) >>> 16;
      int var6 = (int)((var2 ^ 106095834356429L) << 48 >>> 48);
      this.f.removeIf(var3 -> {
         long var4x = (var4 << 16 | (long)var2x << 48 >>> 48) ^ a;
         int[] var6x = a<"Ç">(-5617501053968801184L, var4x);

         try {
            boolean var10000x = a<"ö">(var3, -5618144226617777330L, var4x).k();
            if (var6x != null) {
               return var10000x;
            }

            if (!var10000x) {
               return true;
            }
         } catch (Pl var7x) {
            throw a<"Ç">(var7x, -5618872889256611190L, var4x);
         }

         return false;
      });
      int[] var10000 = a<"Ç">(-3079922464734329557L, var2);
      Iterator var8 = this.f.iterator();
      int[] var7 = var10000;

      while (var8.hasNext()) {
         a var9 = (a)var8.next();
         if (-978133525414061229L < var2) {
            try {
               if (a<"ö">(a<"ö">(var9, -3079584956796353531L, var2), -3079994363178681227L, var2)) {
                  this.t.P(a<"ö">(var9, -3080389280084102366L, var2), a<"ö">(var9, -3079656305552430009L, var2), a<"ö">(var9, -3079768298506168214L, var2));
               }
            } catch (Pl var10) {
               throw a<"Ç">(var10, -3076368958261815871L, var2);
            }
         }

         if (var7 != null) {
            break;
         }
      }
   }

   private native List W(Object[] var1);

   private native int m(Object[] var1);

   public static void K(int[] var0) {
      k = var0;
   }

   public static int[] F() {
      return k;
   }

   static {
      Loader.initClass(dh.class);
      _afcab02b19108e7ed0c67a0cf04de19f();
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

   private static native void _afcab02b19108e7ed0c67a0cf04de19f();
}
