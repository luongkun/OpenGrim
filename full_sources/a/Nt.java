package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import lombok.Generated;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class Nt<T extends C0c> {
   protected final List<T> E;
   private static String[] x;
   private static long b;
   private static Object[] d;
   private static String[] e;

   public @Nullable T y(CNH param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Nt.b J
      // 03: ldc2_w 65968263310973
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -2048536729980554578
      // 0b: lload 2
      // 0c: invokedynamic X (JJ)[Ljava/lang/String; bsm=a/Nt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/Nt.E Ljava/util/List;
      // 15: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1a: astore 5
      // 1c: astore 4
      // 1e: aload 5
      // 20: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 25: ifeq 6a
      // 28: aload 5
      // 2a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2f: checkcast a/C0c
      // 32: astore 6
      // 34: aload 6
      // 36: aload 4
      // 38: ifnull 64
      // 3b: aload 1
      // 3c: ldc2_w -2047498949222642362
      // 3f: lload 2
      // 40: invokedynamic Y (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Nt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: ifeq 65
      // 48: goto 55
      // 4b: ldc2_w -2047918353037837003
      // 4e: lload 2
      // 4f: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 6
      // 57: goto 64
      // 5a: ldc2_w -2047918353037837003
      // 5d: lload 2
      // 5e: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: areturn
      // 65: aload 4
      // 67: ifnonnull 1e
      // 6a: aconst_null
      // 6b: areturn
      // try (19 -> 27): 28 a/Pl
      // try (22 -> 33): 34 a/Pl
   }

   public @Nullable T F(Predicate<Pg> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Nt.b J
      // 03: ldc2_w 90829425429050
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 564440711562188521
      // 0b: lload 2
      // 0c: invokedynamic X (JJ)[Ljava/lang/String; bsm=a/Nt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/Nt.E Ljava/util/List;
      // 15: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1a: astore 5
      // 1c: astore 4
      // 1e: aload 5
      // 20: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 25: ifeq 6a
      // 28: aload 5
      // 2a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2f: checkcast a/C0c
      // 32: astore 6
      // 34: aload 6
      // 36: aload 4
      // 38: ifnull 64
      // 3b: aload 1
      // 3c: ldc2_w 563910341258530637
      // 3f: lload 2
      // 40: invokedynamic Y (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Nt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: ifeq 65
      // 48: goto 55
      // 4b: ldc2_w 563860894634269042
      // 4e: lload 2
      // 4f: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 6
      // 57: goto 64
      // 5a: ldc2_w 563860894634269042
      // 5d: lload 2
      // 5e: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: areturn
      // 65: aload 4
      // 67: ifnonnull 1e
      // 6a: aconst_null
      // 6b: areturn
      // try (19 -> 27): 28 a/Pl
      // try (22 -> 33): 34 a/Pl
   }

   public @Nullable T M(ToDoubleFunction<Pg> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Nt.b J
      // 03: ldc2_w 21055192107700
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 5141714857371014759
      // 0b: lload 2
      // 0c: invokedynamic X (JJ)[Ljava/lang/String; bsm=a/Nt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aconst_null
      // 12: astore 5
      // 14: astore 4
      // 16: ldc2_w -Infinity
      // 19: dstore 6
      // 1b: aload 0
      // 1c: getfield a/Nt.E Ljava/util/List;
      // 1f: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 24: astore 8
      // 26: aload 8
      // 28: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 2d: ifeq b0
      // 30: aload 8
      // 32: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 37: checkcast a/C0c
      // 3a: aload 4
      // 3c: ifnull b2
      // 3f: astore 9
      // 41: aload 4
      // 43: aload 9
      // 45: ldc2_w 5142530949168365765
      // 48: lload 2
      // 49: invokedynamic Y (Ljava/lang/Object;JJ)La/Pg; bsm=a/Nt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: astore 10
      // 50: aload 1
      // 51: aload 10
      // 53: invokeinterface java/util/function/ToDoubleFunction.applyAsDouble (Ljava/lang/Object;)D 2
      // 58: dstore 11
      // 5a: ifnull a7
      // 5d: aload 5
      // 5f: ifnull 96
      // 62: goto 6f
      // 65: ldc2_w 5142404624186382844
      // 68: lload 2
      // 69: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: dload 11
      // 71: aload 4
      // 73: ifnull a5
      // 76: goto 83
      // 79: ldc2_w 5142404624186382844
      // 7c: lload 2
      // 7d: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: dload 6
      // 85: dcmpl
      // 86: ifle ab
      // 89: goto 96
      // 8c: ldc2_w 5142404624186382844
      // 8f: lload 2
      // 90: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: athrow
      // 96: dload 11
      // 98: goto a5
      // 9b: ldc2_w 5142404624186382844
      // 9e: lload 2
      // 9f: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: dstore 6
      // a7: aload 9
      // a9: astore 5
      // ab: aload 4
      // ad: ifnonnull 26
      // b0: aload 5
      // b2: areturn
      // try (35 -> 38): 39 a/Pl
      // try (36 -> 46): 47 a/Pl
      // try (43 -> 54): 55 a/Pl
      // try (51 -> 60): 61 a/Pl
   }

   public @Nullable T X(Predicate<Pg> param1, ToDoubleFunction<Pg> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Nt.b J
      // 03: ldc2_w 30595099969662
      // 06: lxor
      // 07: lstore 3
      // 08: aconst_null
      // 09: astore 6
      // 0b: ldc2_w -Infinity
      // 0e: dstore 7
      // 10: ldc2_w -8822267315117796179
      // 13: lload 3
      // 14: invokedynamic X (JJ)[Ljava/lang/String; bsm=a/Nt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: aload 0
      // 1a: getfield a/Nt.E Ljava/util/List;
      // 1d: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 22: astore 9
      // 24: astore 5
      // 26: aload 9
      // 28: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 2d: ifeq cd
      // 30: aload 9
      // 32: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 37: checkcast a/C0c
      // 3a: aload 5
      // 3c: ifnull cf
      // 3f: astore 10
      // 41: aload 10
      // 43: ldc2_w -8820308306216238577
      // 46: lload 3
      // 47: invokedynamic Y (Ljava/lang/Object;JJ)La/Pg; bsm=a/Nt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: astore 11
      // 4e: aload 1
      // 4f: aload 11
      // 51: invokeinterface java/util/function/Predicate.test (Ljava/lang/Object;)Z 2
      // 56: ifne 6b
      // 59: aload 5
      // 5b: ifnonnull 26
      // 5e: goto 6b
      // 61: ldc2_w -8820452463365891274
      // 64: lload 3
      // 65: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: aload 2
      // 6c: aload 11
      // 6e: invokeinterface java/util/function/ToDoubleFunction.applyAsDouble (Ljava/lang/Object;)D 2
      // 73: dstore 12
      // 75: aload 5
      // 77: ifnull c4
      // 7a: aload 6
      // 7c: ifnull b3
      // 7f: goto 8c
      // 82: ldc2_w -8820452463365891274
      // 85: lload 3
      // 86: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: athrow
      // 8c: dload 12
      // 8e: aload 5
      // 90: ifnull c2
      // 93: goto a0
      // 96: ldc2_w -8820452463365891274
      // 99: lload 3
      // 9a: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: athrow
      // a0: dload 7
      // a2: dcmpl
      // a3: ifle c8
      // a6: goto b3
      // a9: ldc2_w -8820452463365891274
      // ac: lload 3
      // ad: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: athrow
      // b3: dload 12
      // b5: goto c2
      // b8: ldc2_w -8820452463365891274
      // bb: lload 3
      // bc: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1: athrow
      // c2: dstore 7
      // c4: aload 10
      // c6: astore 6
      // c8: aload 5
      // ca: ifnonnull 26
      // cd: aload 6
      // cf: areturn
      // try (30 -> 36): 37 a/Pl
      // try (45 -> 49): 50 a/Pl
      // try (47 -> 57): 58 a/Pl
      // try (54 -> 65): 66 a/Pl
      // try (62 -> 71): 72 a/Pl
   }

   public native List<T> T(CNH var1);

   public native List<T> Q();

   public native List<T> Y(Predicate<Pg> var1);

   public native @Nullable T s();

   public native boolean n(CNH var1);

   public native boolean c(Predicate<Pg> var1);

   public native int L(CNH var1);

   public native List<Pg> A();

   public Nt<C0c> M(Nt<? extends C0c> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Nt.b J
      // 03: ldc2_w 10910124907720
      // 06: lxor
      // 07: lstore 2
      // 08: new java/util/ArrayList
      // 0b: dup
      // 0c: aload 0
      // 0d: getfield a/Nt.E Ljava/util/List;
      // 10: invokeinterface java/util/List.size ()I 1
      // 15: aload 1
      // 16: getfield a/Nt.E Ljava/util/List;
      // 19: invokeinterface java/util/List.size ()I 1
      // 1e: iadd
      // 1f: invokespecial java/util/ArrayList.<init> (I)V
      // 22: astore 5
      // 24: aload 5
      // 26: aload 0
      // 27: getfield a/Nt.E Ljava/util/List;
      // 2a: invokevirtual java/util/ArrayList.addAll (Ljava/util/Collection;)Z
      // 2d: pop
      // 2e: ldc2_w -3375711108712955877
      // 31: lload 2
      // 32: invokedynamic X (JJ)[Ljava/lang/String; bsm=a/Nt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: aload 5
      // 39: aload 1
      // 3a: getfield a/Nt.E Ljava/util/List;
      // 3d: invokevirtual java/util/ArrayList.addAll (Ljava/util/Collection;)Z
      // 40: pop
      // 41: astore 4
      // 43: new a/Nt
      // 46: dup
      // 47: aload 5
      // 49: invokespecial a/Nt.<init> (Ljava/util/List;)V
      // 4c: aload 4
      // 4e: ifnonnull 82
      // 51: ldc2_w -3377267550030335844
      // 54: lload 2
      // 55: invokedynamic X (JJ)Z bsm=a/Nt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: ifeq 78
      // 5d: goto 6a
      // 60: ldc2_w -3377304957486821504
      // 63: lload 2
      // 64: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: bipush 0
      // 6b: goto 79
      // 6e: ldc2_w -3377304957486821504
      // 71: lload 2
      // 72: invokedynamic X (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: bipush 1
      // 79: ldc2_w -3377673184303079543
      // 7c: lload 2
      // 7d: invokedynamic X (ZJJ)V bsm=a/Nt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: areturn
      // try (29 -> 39): 40 a/Pl
      // try (35 -> 46): 46 a/Pl
   }

   public native Nt<C0c> e(C0c var1);

   @Generated
   public Nt(List<T> var1) {
      this.E = var1;
   }

   public static native void d(String[] var0);

   public static String[] o() {
      return x;
   }

   static {
      Loader.initClass(Nt.class);
      _5cd618fbfb4f8f0335ff84cf5bc1cb5c();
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

   private static native void _5cd618fbfb4f8f0335ff84cf5bc1cb5c();
}
