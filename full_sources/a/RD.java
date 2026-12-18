package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentMap;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class RD {
   private static long Y;
   private static double M;
   private final List<E0> G;
   private final List<E0> d;
   private final Pw<si> i;
   private final Jg S;
   private final Jg U;
   private @Nullable jl j;
   private long n;
   private String l;
   private String B;
   private final aZ g;
   private final aZ m;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map e;
   private static long[] f;
   private static ConcurrentMap h;
   private static Map k;
   private static long[] o;
   private static ConcurrentMap p;
   private static Map q;
   private static Object[] r;
   private static String[] s;

   public RD() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/RD.a J
      // 03: ldc2_w 20994954395095
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 86833029807074
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w -5873205683458805803
      // 13: lload 1
      // 14: invokedynamic x (JJ)[I bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: aload 0
      // 1a: invokespecial java/lang/Object.<init> ()V
      // 1d: aload 0
      // 1e: new java/util/concurrent/CopyOnWriteArrayList
      // 21: dup
      // 22: invokespecial java/util/concurrent/CopyOnWriteArrayList.<init> ()V
      // 25: putfield a/RD.G Ljava/util/List;
      // 28: aload 0
      // 29: aload 0
      // 2a: getfield a/RD.G Ljava/util/List;
      // 2d: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
      // 30: putfield a/RD.d Ljava/util/List;
      // 33: aload 0
      // 34: sipush 22099
      // 37: ldc2_w 3987005550045492317
      // 3a: lload 1
      // 3b: lxor
      // 3c: invokedynamic s (IJ)Ljava/lang/String; bsm=a/RD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ldc2_w -5873163092255932021
      // 44: lload 1
      // 45: invokedynamic ö (JJ)La/Xr; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: aload 0
      // 4b: lload 3
      // 4c: invokedynamic D (La/RD;J)La/CFD; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (La/Uj;)Ljava/lang/Object;, a/RD.lambda$new$0 (JLa/Uj;)La/si;, (La/Uj;)La/si; ]
      // 51: ldc2_w -5875727971182104779
      // 54: lload 1
      // 55: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/Pw; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: putfield a/RD.i La/Pw;
      // 5d: astore 5
      // 5f: aload 0
      // 60: sipush 12746
      // 63: ldc2_w 4539662401149863938
      // 66: lload 1
      // 67: lxor
      // 68: invokedynamic u (IJ)I bsm=a/RD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: sipush 7385
      // 70: ldc2_w 2508975711136122038
      // 73: lload 1
      // 74: lxor
      // 75: invokedynamic i (IJ)J bsm=a/RD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: invokestatic java/time/Duration.ofSeconds (J)Ljava/time/Duration;
      // 7d: invokestatic a/Jg.G (ILjava/time/Duration;)La/Jg;
      // 80: putfield a/RD.S La/Jg;
      // 83: aload 0
      // 84: sipush 32685
      // 87: ldc2_w 8307785874327881280
      // 8a: lload 1
      // 8b: lxor
      // 8c: invokedynamic u (IJ)I bsm=a/RD.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: lconst_1
      // 92: invokestatic java/time/Duration.ofMinutes (J)Ljava/time/Duration;
      // 95: invokestatic a/Jg.G (ILjava/time/Duration;)La/Jg;
      // 98: putfield a/RD.U La/Jg;
      // 9b: aload 0
      // 9c: ldc ""
      // 9e: putfield a/RD.l Ljava/lang/String;
      // a1: aload 0
      // a2: ldc ""
      // a4: putfield a/RD.B Ljava/lang/String;
      // a7: aload 0
      // a8: ldc2_w -5874581277087145809
      // ab: lload 1
      // ac: invokedynamic x (JJ)La/aZ; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: putfield a/RD.g La/aZ;
      // b4: aload 0
      // b5: ldc2_w -5874581277087145809
      // b8: lload 1
      // b9: invokedynamic x (JJ)La/aZ; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: putfield a/RD.m La/aZ;
      // c1: aload 5
      // c3: ifnull f7
      // c6: ldc2_w -5874461685912960751
      // c9: lload 1
      // ca: invokedynamic x (JJ)Z bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cf: ifeq ed
      // d2: goto df
      // d5: ldc2_w -5873978189659292769
      // d8: lload 1
      // d9: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // de: athrow
      // df: bipush 0
      // e0: goto ee
      // e3: ldc2_w -5873978189659292769
      // e6: lload 1
      // e7: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ec: athrow
      // ed: bipush 1
      // ee: ldc2_w -5881348469831737583
      // f1: lload 1
      // f2: invokedynamic x (ZJJ)V bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f7: return
      // try (42 -> 88): 89 java/lang/RuntimeException
      // try (84 -> 95): 95 java/lang/RuntimeException
   }

   public native List<E0> u();

   public native void b();

   public native EP Y(String var1, mz var2);

   private native EP Q(Object[] var1);

   public native EF F(mz var1);

   public native EF L(SI var1);

   public native EF O(mz var1);

   public native EF V(SI var1);

   public native EF E(UUID var1, UUID var2, mz var3, String var4);

   public native EF l(UUID var1, UUID var2, SI var3);

   public native void g(E0 var1);

   private native boolean D(Object[] var1);

   private native boolean Y(Object[] var1);

   private native void o(Object[] var1);

   private native void V(Object[] var1);

   public boolean h(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/RD.a J
      // 003: ldc2_w 100466497452698
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 12850263477088
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 132746910364555
      // 014: lxor
      // 015: lstore 6
      // 017: dup2
      // 018: ldc2_w 62729270309708
      // 01b: lxor
      // 01c: lstore 8
      // 01e: pop2
      // 01f: ldc2_w -6254542433249793896
      // 022: lload 2
      // 023: invokedynamic x (JJ)[I bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: astore 10
      // 02a: aload 1
      // 02b: ifnonnull 03a
      // 02e: bipush 0
      // 02f: ireturn
      // 030: ldc2_w -6253767384350376750
      // 033: lload 2
      // 034: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: athrow
      // 03a: bipush 0
      // 03b: istore 11
      // 03d: bipush 0
      // 03e: istore 12
      // 040: aload 0
      // 041: getfield a/RD.G Ljava/util/List;
      // 044: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 049: astore 13
      // 04b: aload 13
      // 04d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 052: ifeq 124
      // 055: aload 13
      // 057: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 05c: checkcast a/E0
      // 05f: astore 14
      // 061: aload 10
      // 063: ifnonnull 15b
      // 066: aload 1
      // 067: aload 14
      // 069: invokevirtual a/E0.J ()Ljava/lang/String;
      // 06c: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 06f: aload 10
      // 071: ifnonnull 0cf
      // 074: goto 081
      // 077: ldc2_w -6253767384350376750
      // 07a: lload 2
      // 07b: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: athrow
      // 081: ifne 0a3
      // 084: goto 091
      // 087: ldc2_w -6253767384350376750
      // 08a: lload 2
      // 08b: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: athrow
      // 091: aload 10
      // 093: ifnull 04b
      // 096: goto 0a3
      // 099: ldc2_w -6253767384350376750
      // 09c: lload 2
      // 09d: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: aload 0
      // 0a4: aload 10
      // 0a6: ifnonnull 0f3
      // 0a9: lload 8
      // 0ab: aload 14
      // 0ad: bipush 2
      // 0ae: anewarray 4
      // 0b1: dup_x1
      // 0b2: swap
      // 0b3: bipush 1
      // 0b4: swap
      // 0b5: aastore
      // 0b6: dup_x2
      // 0b7: dup_x2
      // 0b8: pop
      // 0b9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bc: bipush 0
      // 0bd: swap
      // 0be: aastore
      // 0bf: invokevirtual a/RD.s ([Ljava/lang/Object;)Z
      // 0c2: goto 0cf
      // 0c5: ldc2_w -6253767384350376750
      // 0c8: lload 2
      // 0c9: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: ifeq 0f2
      // 0d2: aload 0
      // 0d3: lload 4
      // 0d5: bipush 1
      // 0d6: anewarray 4
      // 0d9: dup_x2
      // 0da: dup_x2
      // 0db: pop
      // 0dc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0df: bipush 0
      // 0e0: swap
      // 0e1: aastore
      // 0e2: invokevirtual a/RD.t ([Ljava/lang/Object;)V
      // 0e5: goto 0f2
      // 0e8: ldc2_w -6253767384350376750
      // 0eb: lload 2
      // 0ec: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: athrow
      // 0f2: aload 0
      // 0f3: getfield a/RD.G Ljava/util/List;
      // 0f6: aload 14
      // 0f8: invokeinterface java/util/List.remove (Ljava/lang/Object;)Z 2
      // 0fd: aload 10
      // 0ff: ifnonnull 11d
      // 102: ifeq 11f
      // 105: goto 112
      // 108: ldc2_w -6253767384350376750
      // 10b: lload 2
      // 10c: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: athrow
      // 112: bipush 1
      // 113: istore 11
      // 115: iload 12
      // 117: aload 14
      // 119: instanceof a/EP
      // 11c: ior
      // 11d: istore 12
      // 11f: aload 10
      // 121: ifnull 04b
      // 124: iload 12
      // 126: aload 10
      // 128: ifnonnull 15d
      // 12b: ifeq 15b
      // 12e: goto 13b
      // 131: ldc2_w -6253767384350376750
      // 134: lload 2
      // 135: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: athrow
      // 13b: aload 0
      // 13c: lload 6
      // 13e: bipush 1
      // 13f: anewarray 4
      // 142: dup_x2
      // 143: dup_x2
      // 144: pop
      // 145: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 148: bipush 0
      // 149: swap
      // 14a: aastore
      // 14b: invokevirtual a/RD.j ([Ljava/lang/Object;)V
      // 14e: goto 15b
      // 151: ldc2_w -6253767384350376750
      // 154: lload 2
      // 155: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: athrow
      // 15b: iload 11
      // 15d: ireturn
      // try (22 -> 26): 26 java/lang/RuntimeException
      // try (45 -> 53): 54 java/lang/RuntimeException
      // try (47 -> 59): 60 java/lang/RuntimeException
      // try (58 -> 66): 67 java/lang/RuntimeException
      // try (71 -> 91): 92 java/lang/RuntimeException
      // try (96 -> 109): 110 java/lang/RuntimeException
      // try (115 -> 121): 122 java/lang/RuntimeException
      // try (135 -> 139): 140 java/lang/RuntimeException
      // try (138 -> 156): 157 java/lang/RuntimeException
   }

   public native boolean a(String var1);

   public native boolean w(String var1);

   public native void x();

   public native boolean w();

   public native boolean K(UUID var1, UUID var2);

   public native void H(UUID var1);

   public native void l();

   private native void x(Object[] var1);

   public native boolean T(SI var1);

   public native boolean R(mz var1);

   private native boolean X(Object[] var1);

   private native void i(Object[] var1);

   private native void b(Object[] var1);

   @EventHandler
   public void s(Y5 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/RD.a J
      // 003: ldc2_w 116192735614896
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 63073611998794
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 23064239240666
      // 014: lxor
      // 015: lstore 6
      // 017: pop2
      // 018: ldc2_w -8928012182112254542
      // 01b: lload 2
      // 01c: invokedynamic x (JJ)[I bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: astore 8
      // 023: aload 0
      // 024: aload 8
      // 026: ifnonnull 081
      // 029: getfield a/RD.G Ljava/util/List;
      // 02c: lload 6
      // 02e: invokedynamic test (J)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/RD.o (JLa/E0;)Z, (La/E0;)Z ]
      // 033: invokeinterface java/util/List.removeIf (Ljava/util/function/Predicate;)Z 2
      // 038: pop
      // 039: ldc2_w -8926406010730790851
      // 03c: lload 2
      // 03d: invokedynamic ö (JJ)La/mx; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: ldc2_w -8927305498256043717
      // 045: lload 2
      // 046: invokedynamic â (Ljava/lang/Object;JJ)Z bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: ifne 073
      // 04e: goto 05b
      // 051: ldc2_w -8927236995852267016
      // 054: lload 2
      // 055: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: athrow
      // 05b: aload 0
      // 05c: getfield a/RD.i La/Pw;
      // 05f: ldc2_w -8933820907956909956
      // 062: lload 2
      // 063: invokedynamic â (Ljava/lang/Object;JJ)V bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: return
      // 069: ldc2_w -8927236995852267016
      // 06c: lload 2
      // 06d: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: aload 0
      // 074: getfield a/RD.i La/Pw;
      // 077: ldc2_w -8933292634829725447
      // 07a: lload 2
      // 07b: invokedynamic â (Ljava/lang/Object;JJ)V bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: aload 0
      // 081: getfield a/RD.i La/Pw;
      // 084: ldc2_w -8933026091555521308
      // 087: lload 2
      // 088: invokedynamic â (Ljava/lang/Object;JJ)V bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: ldc2_w -8926406010730790851
      // 090: lload 2
      // 091: invokedynamic ö (JJ)La/mx; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: ldc2_w -8927715534512478476
      // 099: lload 2
      // 09a: invokedynamic â (Ljava/lang/Object;JJ)La/z1; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: ldc2_w -8929669331436318993
      // 0a2: lload 2
      // 0a3: invokedynamic â (Ljava/lang/Object;JJ)La/mz; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: astore 9
      // 0aa: aload 0
      // 0ab: getfield a/RD.G Ljava/util/List;
      // 0ae: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0b3: astore 10
      // 0b5: aload 10
      // 0b7: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0bc: ifeq 1d9
      // 0bf: aload 10
      // 0c1: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0c6: checkcast a/E0
      // 0c9: astore 11
      // 0cb: aload 8
      // 0cd: aload 11
      // 0cf: invokevirtual a/E0.O ()La/mz;
      // 0d2: astore 12
      // 0d4: ifnonnull 1f8
      // 0d7: aload 11
      // 0d9: aload 8
      // 0db: ifnonnull 100
      // 0de: goto 0eb
      // 0e1: ldc2_w -8927236995852267016
      // 0e4: lload 2
      // 0e5: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: invokevirtual a/E0.H ()Z
      // 0ee: ifeq 0b5
      // 0f1: goto 0fe
      // 0f4: ldc2_w -8927236995852267016
      // 0f7: lload 2
      // 0f8: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: athrow
      // 0fe: aload 11
      // 100: invokevirtual a/E0.W ()Z
      // 103: aload 8
      // 105: ifnonnull 0bc
      // 108: ifeq 0b5
      // 10b: aload 12
      // 10d: ifnull 0b5
      // 110: aload 11
      // 112: aload 8
      // 114: ifnonnull 175
      // 117: instanceof a/EP
      // 11a: ifeq 15d
      // 11d: goto 12a
      // 120: ldc2_w -8927236995852267016
      // 123: lload 2
      // 124: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: athrow
      // 12a: aload 11
      // 12c: aload 8
      // 12e: ifnonnull 175
      // 131: goto 13e
      // 134: ldc2_w -8927236995852267016
      // 137: lload 2
      // 138: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: athrow
      // 13e: checkcast a/EP
      // 141: astore 13
      // 143: aload 13
      // 145: invokevirtual a/EP.o ()Z
      // 148: ifeq 15d
      // 14b: aload 8
      // 14d: ifnull 0b5
      // 150: goto 15d
      // 153: ldc2_w -8927236995852267016
      // 156: lload 2
      // 157: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: athrow
      // 15d: aload 0
      // 15e: getfield a/RD.i La/Pw;
      // 161: aload 11
      // 163: bipush 0
      // 164: anewarray 4
      // 167: invokevirtual a/E0.B ([Ljava/lang/Object;)J
      // 16a: aload 12
      // 16c: ldc2_w -8933909620506859918
      // 16f: lload 2
      // 170: invokedynamic â (Ljava/lang/Object;JLjava/lang/Object;JJ)Ljava/lang/Object; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: checkcast a/si
      // 178: astore 13
      // 17a: aload 8
      // 17c: aload 13
      // 17e: aload 11
      // 180: bipush 1
      // 181: anewarray 4
      // 184: dup_x1
      // 185: swap
      // 186: bipush 0
      // 187: swap
      // 188: aastore
      // 189: invokevirtual a/si.u ([Ljava/lang/Object;)V
      // 18c: aload 13
      // 18e: getfield a/si.g La/LA;
      // 191: aload 11
      // 193: invokevirtual a/E0.J ()Ljava/lang/String;
      // 196: ldc2_w -8934004898764116085
      // 199: lload 2
      // 19a: invokedynamic â (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: aload 13
      // 1a1: getfield a/si.a La/LA;
      // 1a4: aload 9
      // 1a6: aload 12
      // 1a8: ldc2_w -8926942176881637891
      // 1ab: lload 2
      // 1ac: invokedynamic â (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: ldc2_w -8926869376561138643
      // 1b4: lload 2
      // 1b5: invokedynamic x (DJJ)Ljava/lang/String; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: ldc2_w -8934004898764116085
      // 1bd: lload 2
      // 1be: invokedynamic â (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: aload 13
      // 1c5: getfield a/si.e La/HO;
      // 1c8: aload 11
      // 1ca: invokevirtual a/E0.x ()Z
      // 1cd: ldc2_w -8932958126660535478
      // 1d0: lload 2
      // 1d1: invokedynamic â (Ljava/lang/Object;ZJJ)V bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: ifnull 0b5
      // 1d9: aload 0
      // 1da: aload 8
      // 1dc: ifnonnull 22d
      // 1df: getfield a/RD.i La/Pw;
      // 1e2: ldc2_w -8927793105229891369
      // 1e5: lload 2
      // 1e6: invokedynamic â (Ljava/lang/Object;JJ)V bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: goto 1f8
      // 1ee: ldc2_w -8927236995852267016
      // 1f1: lload 2
      // 1f2: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: athrow
      // 1f8: ldc2_w -8927346327670380929
      // 1fb: lload 2
      // 1fc: invokedynamic x (JJ)La/ia; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: ldc2_w -8933368538490757217
      // 204: lload 2
      // 205: invokedynamic â (Ljava/lang/Object;JJ)La/eq; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: ldc2_w -8929572155611217913
      // 20d: lload 2
      // 20e: invokedynamic â (Ljava/lang/Object;JJ)La/CT; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 213: ldc2_w -8927614518545581217
      // 216: lload 2
      // 217: invokedynamic ö (JJ)La/CT; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: if_acmpeq 23f
      // 21f: aload 0
      // 220: goto 22d
      // 223: ldc2_w -8927236995852267016
      // 226: lload 2
      // 227: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c: athrow
      // 22d: lload 4
      // 22f: bipush 1
      // 230: anewarray 4
      // 233: dup_x2
      // 234: dup_x2
      // 235: pop
      // 236: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 239: bipush 0
      // 23a: swap
      // 23b: aastore
      // 23c: invokevirtual a/RD.t ([Ljava/lang/Object;)V
      // 23f: return
      // try (18 -> 33): 34 java/lang/RuntimeException
      // try (21 -> 44): 44 java/lang/RuntimeException
      // try (83 -> 87): 88 java/lang/RuntimeException
      // try (84 -> 94): 95 java/lang/RuntimeException
      // try (106 -> 111): 112 java/lang/RuntimeException
      // try (109 -> 119): 120 java/lang/RuntimeException
      // try (126 -> 131): 132 java/lang/RuntimeException
      // try (187 -> 194): 195 java/lang/RuntimeException
      // try (199 -> 213): 214 java/lang/RuntimeException
   }

   private static native boolean o(long var0, E0 var2);

   @EventHandler
   public native void T(J9 var1);

   @EventHandler
   public native void Z(Yl var1);

   @EventHandler
   public void h(Yw var1) {
      long var2 = a ^ 121767508596633L;
      long var10001 = var2 ^ 83944899475958L;
      int var4 = (int)((var2 ^ 83944899475958L) >>> 48);
      int var5 = (int)((var2 ^ 83944899475958L) << 16 >>> 48);
      int var6 = (int)(var10001 << 32 >>> 32);
      char var7 = (char)var4;
      char var10002 = (char)var5;
      Object[] var10005 = new Object[]{null, null, var6};
      var10005[1] = Integer.valueOf(var10002);
      var10005[0] = Integer.valueOf(var7);
      this.Z(var10005);
   }

   @EventHandler
   public native void R(Yr var1);

   private native void N(long var1, E0 var3);

   private native void t(Object[] var1);

   private boolean s(Object @Nullable [] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast a/E0
      // 07: astore 4
      // 09: dup
      // 0a: bipush 0
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: pop
      // 14: getstatic a/RD.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: ldc2_w -3907918983666038673
      // 1d: lload 2
      // 1e: invokedynamic x (JJ)[I bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: astore 5
      // 25: aload 0
      // 26: getfield a/RD.j La/jl;
      // 29: ifnull 7f
      // 2c: aload 4
      // 2e: ldc2_w -7838178942950993213
      // 31: lload 2
      // 32: lcmp
      // 33: ifgt 6c
      // 36: aload 5
      // 38: ifnonnull 6c
      // 3b: goto 48
      // 3e: ldc2_w -3908832991928755163
      // 41: lload 2
      // 42: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: ifnull 7f
      // 4b: goto 58
      // 4e: ldc2_w -3908832991928755163
      // 51: lload 2
      // 52: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: aload 0
      // 59: getfield a/RD.j La/jl;
      // 5c: invokevirtual a/jl.Y ()La/E0;
      // 5f: goto 6c
      // 62: ldc2_w -3908832991928755163
      // 65: lload 2
      // 66: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: aload 4
      // 6e: if_acmpne 7f
      // 71: bipush 1
      // 72: goto 80
      // 75: ldc2_w -3908832991928755163
      // 78: lload 2
      // 79: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: bipush 0
      // 80: ireturn
      // try (21 -> 31): 32 java/lang/RuntimeException
      // try (24 -> 37): 38 java/lang/RuntimeException
      // try (36 -> 45): 46 java/lang/RuntimeException
      // try (50 -> 54): 54 java/lang/RuntimeException
   }

   private native jl K(Object[] var1);

   private native void M(Object[] var1);

   private native boolean B(Object[] var1);

   private native void E(Object[] var1);

   private native boolean L(Object[] var1);

   private native void q(int var1, int var2, int var3);

   private native void Z(Object[] var1);

   private native void R(Object[] var1);

   private native void N(Object[] var1);

   private native void j(Object[] var1);

   private native List q(Object[] var1);

   private native List p(Object[] var1);

   private List h(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/util/List
      // 07: astore 2
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: getstatic a/RD.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: ldc2_w -7457022498295326424
      // 1c: lload 3
      // 1d: invokedynamic x (JJ)[I bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: new java/util/ArrayList
      // 25: dup
      // 26: invokespecial java/util/ArrayList.<init> ()V
      // 29: astore 6
      // 2b: astore 5
      // 2d: aload 2
      // 2e: aload 5
      // 30: ifnonnull 51
      // 33: ifnonnull 50
      // 36: goto 43
      // 39: ldc2_w -7456249099804471966
      // 3c: lload 3
      // 3d: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: aload 6
      // 45: areturn
      // 46: ldc2_w -7456249099804471966
      // 49: lload 3
      // 4a: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 2
      // 51: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 56: astore 7
      // 58: aload 7
      // 5a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 5f: ifeq e9
      // 62: aload 7
      // 64: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 69: checkcast a/Q9
      // 6c: astore 8
      // 6e: aload 8
      // 70: lload 3
      // 71: lconst_1
      // 72: lcmp
      // 73: iflt 8d
      // 76: aload 5
      // 78: ifnonnull 8d
      // 7b: ifnull e4
      // 7e: goto 8b
      // 81: ldc2_w -7456249099804471966
      // 84: lload 3
      // 85: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: athrow
      // 8b: aload 8
      // 8d: invokevirtual a/Q9.H ()Z
      // 90: aload 5
      // 92: ifnonnull e3
      // 95: ifeq e4
      // 98: goto a5
      // 9b: ldc2_w -7456249099804471966
      // 9e: lload 3
      // 9f: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: aload 6
      // a7: new a/Q9
      // aa: dup
      // ab: aload 8
      // ad: invokevirtual a/Q9.H ()Ljava/lang/String;
      // b0: aload 8
      // b2: invokevirtual a/Q9.P ()Ljava/lang/String;
      // b5: aload 8
      // b7: invokevirtual a/Q9.s ()Ljava/lang/String;
      // ba: aload 8
      // bc: invokevirtual a/Q9.u ()D
      // bf: aload 8
      // c1: invokevirtual a/Q9.z ()D
      // c4: aload 8
      // c6: invokevirtual a/Q9.k ()D
      // c9: aload 8
      // cb: invokevirtual a/Q9.o ()Z
      // ce: invokespecial a/Q9.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDDZ)V
      // d1: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // d6: goto e3
      // d9: ldc2_w -7456249099804471966
      // dc: lload 3
      // dd: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/RD.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e2: athrow
      // e3: pop
      // e4: aload 5
      // e6: ifnull 58
      // e9: aload 6
      // eb: lconst_1
      // ec: lload 3
      // ed: lcmp
      // ee: ifge 69
      // f1: areturn
      // try (25 -> 29): 30 java/lang/RuntimeException
      // try (28 -> 36): 36 java/lang/RuntimeException
      // try (50 -> 58): 59 java/lang/RuntimeException
      // try (64 -> 68): 69 java/lang/RuntimeException
      // try (67 -> 92): 93 java/lang/RuntimeException
   }

   private native String k(Object[] var1);

   private native String w(Object[] var1);

   private native boolean m(Object[] var1);

   private native boolean x(Object[] var1);

   static {
      Loader.initClass(RD.class);
      _be4224c3be67d09a9d2aab79ed7d3bc0();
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

   private static native long c(int var0, long var1);

   private static native long a(int var0, long var1, long var3, int var5, long var6);

   private static native long c(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite d(Lookup var0, String var1, MethodType var2);

   private static native void _be4224c3be67d09a9d2aab79ed7d3bc0();
}
