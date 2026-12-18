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
import java.util.Optional;
import java.util.concurrent.ConcurrentMap;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class H5 {
   private static int x;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public static native C01 Y(int var0);

   public static native @Nullable C01 V(boolean var0);

   public static native C0y H(int var0);

   public static native C0H R(int var0);

   public static native C0H d();

   public static native C0H M();

   public static native C0H Z();

   public static native C0H R();

   public static native C08 w();

   public static native void f(int var0);

   public static native boolean q();

   public static native int U(int var0);

   public static native boolean R(zr var0);

   public static native Optional<M3> O(CNH var0);

   public static native boolean t(M3 var0);

   private static List y(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 3
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 4
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast java/lang/Integer
      // 01c: invokevirtual java/lang/Integer.intValue ()I
      // 01f: istore 3
      // 020: pop
      // 021: getstatic a/H5.a J
      // 024: lload 4
      // 026: lxor
      // 027: lstore 4
      // 029: lload 4
      // 02b: dup2
      // 02c: ldc2_w 115047858421520
      // 02f: lxor
      // 030: lstore 6
      // 032: pop2
      // 033: ldc2_w -2749975513814295325
      // 036: lload 4
      // 038: invokedynamic ë (JJ)I bsm=a/H5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: ldc2_w -2751176734672551635
      // 040: lload 4
      // 042: invokedynamic H (JJ)La/mx; bsm=a/H5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: ldc2_w -2749524998912300349
      // 04a: lload 4
      // 04c: invokedynamic x (Ljava/lang/Object;JJ)La/z1; bsm=a/H5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: ldc2_w -2750842204306354445
      // 054: lload 4
      // 056: invokedynamic x (Ljava/lang/Object;JJ)La/CJT; bsm=a/H5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: astore 9
      // 05d: istore 8
      // 05f: new java/util/ArrayList
      // 062: dup
      // 063: invokespecial java/util/ArrayList.<init> ()V
      // 066: astore 10
      // 068: iload 3
      // 069: istore 11
      // 06b: iload 11
      // 06d: iload 2
      // 06e: if_icmpgt 116
      // 071: aload 9
      // 073: iload 11
      // 075: ldc2_w -2752876972340549094
      // 078: lload 4
      // 07a: invokedynamic x (Ljava/lang/Object;IJJ)La/Pg; bsm=a/H5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: astore 12
      // 081: iload 8
      // 083: lconst_1
      // 084: lload 4
      // 086: lcmp
      // 087: ifge 08f
      // 08a: ifne 12d
      // 08d: iload 8
      // 08f: lload 4
      // 091: lconst_1
      // 092: lcmp
      // 093: ifle 113
      // 096: ifne 111
      // 099: goto 0a7
      // 09c: ldc2_w -2750275127535768117
      // 09f: lload 4
      // 0a1: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/H5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: athrow
      // 0a7: aload 12
      // 0a9: ldc2_w -2753393114091860894
      // 0ac: lload 4
      // 0ae: invokedynamic x (Ljava/lang/Object;JJ)Z bsm=a/H5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: ifne 10e
      // 0b6: goto 0c4
      // 0b9: ldc2_w -2750275127535768117
      // 0bc: lload 4
      // 0be: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/H5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: athrow
      // 0c4: aload 12
      // 0c6: aload 0
      // 0c7: bipush 0
      // 0c8: aaload
      // 0c9: checkcast a/Zu
      // 0cc: invokestatic a/CFi.C (La/Pg;La/Zu;)Z
      // 0cf: iload 8
      // 0d1: ifne 10d
      // 0d4: goto 0e2
      // 0d7: ldc2_w -2750275127535768117
      // 0da: lload 4
      // 0dc: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/H5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: athrow
      // 0e2: ifeq 10e
      // 0e5: goto 0f3
      // 0e8: ldc2_w -2750275127535768117
      // 0eb: lload 4
      // 0ed: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/H5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: aload 10
      // 0f5: iload 11
      // 0f7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0fa: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0ff: goto 10d
      // 102: ldc2_w -2750275127535768117
      // 105: lload 4
      // 107: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/H5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: pop
      // 10e: iinc 11 1
      // 111: iload 8
      // 113: ifeq 06b
      // 116: lconst_0
      // 117: lload 4
      // 119: lcmp
      // 11a: ifge 12d
      // 11d: aload 10
      // 11f: aload 9
      // 121: lload 6
      // 123: invokedynamic compare (La/CJT;J)Ljava/util/Comparator; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)I, a/H5.lambda$findBestArmorSlots$0 (La/CJT;JLjava/lang/Integer;Ljava/lang/Integer;)I, (Ljava/lang/Integer;Ljava/lang/Integer;)I ]
      // 128: invokeinterface java/util/List.sort (Ljava/util/Comparator;)V 2
      // 12d: aload 10
      // 12f: areturn
      // try (59 -> 71): 72 java/lang/MatchException
      // try (65 -> 81): 82 java/lang/MatchException
      // try (76 -> 94): 95 java/lang/MatchException
      // try (86 -> 100): 101 java/lang/MatchException
      // try (99 -> 109): 110 java/lang/MatchException
   }

   public static <T extends C0c> @Nullable T E(List<T> param0, Zu param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/H5.a J
      // 003: ldc2_w 46974077609014
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 131407997543959
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 23961557237230
      // 014: lxor
      // 015: lstore 6
      // 017: pop2
      // 018: ldc2_w -253507958756951730
      // 01b: lload 2
      // 01c: invokedynamic ë (JJ)I bsm=a/H5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: aload 1
      // 022: bipush 0
      // 023: sipush 31255
      // 026: ldc2_w 8765619510539969179
      // 029: lload 2
      // 02a: lxor
      // 02b: invokedynamic t (IJ)I bsm=a/H5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: lload 6
      // 032: bipush 4
      // 033: anewarray 4
      // 036: dup_x2
      // 037: dup_x2
      // 038: pop
      // 039: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 03c: bipush 3
      // 03d: swap
      // 03e: aastore
      // 03f: dup_x1
      // 040: swap
      // 041: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 044: bipush 2
      // 045: swap
      // 046: aastore
      // 047: dup_x1
      // 048: swap
      // 049: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 04c: bipush 1
      // 04d: swap
      // 04e: aastore
      // 04f: dup_x1
      // 050: swap
      // 051: bipush 0
      // 052: swap
      // 053: aastore
      // 054: ldc2_w -254207493000509622
      // 057: lload 2
      // 058: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/H5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 062: astore 9
      // 064: istore 8
      // 066: aload 9
      // 068: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 06d: ifeq 0ee
      // 070: aload 9
      // 072: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 077: checkcast java/lang/Integer
      // 07a: invokevirtual java/lang/Integer.intValue ()I
      // 07d: istore 10
      // 07f: aload 0
      // 080: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 085: astore 11
      // 087: aload 11
      // 089: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 08e: ifeq 0e9
      // 091: aload 11
      // 093: iload 8
      // 095: ifne 068
      // 098: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 09d: checkcast a/C0c
      // 0a0: astore 12
      // 0a2: aload 12
      // 0a4: iload 8
      // 0a6: ifne 0e3
      // 0a9: lload 4
      // 0ab: dup2_x1
      // 0ac: pop2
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
      // 0bf: invokestatic a/H5.i ([Ljava/lang/Object;)I
      // 0c2: iload 10
      // 0c4: if_icmpne 0e4
      // 0c7: goto 0d4
      // 0ca: ldc2_w -254370528888993690
      // 0cd: lload 2
      // 0ce: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/H5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: aload 12
      // 0d6: goto 0e3
      // 0d9: ldc2_w -254370528888993690
      // 0dc: lload 2
      // 0dd: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/H5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: areturn
      // 0e4: iload 8
      // 0e6: ifeq 087
      // 0e9: iload 8
      // 0eb: ifeq 066
      // 0ee: aconst_null
      // 0ef: ldc2_w -254028046279392946
      // 0f2: lload 2
      // 0f3: invokedynamic ë (JJ)Z bsm=a/H5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: ifne 116
      // 0fb: iinc 8 1
      // 0fe: iload 8
      // 100: ldc2_w -253694906569006916
      // 103: lload 2
      // 104: invokedynamic ë (IJJ)V bsm=a/H5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: goto 116
      // 10c: ldc2_w -254370528888993690
      // 10f: lload 2
      // 110: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/H5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: athrow
      // 116: areturn
      // try (77 -> 100): 101 java/lang/MatchException
      // try (80 -> 106): 107 java/lang/MatchException
      // try (116 -> 126): 127 java/lang/MatchException
   }

   private static native int i(Object[] var0);

   private static native int L(Object[] var0);

   public static void m(int var0) {
      x = var0;
   }

   public static int z() {
      return x;
   }

   public static int o() {
      int var0 = z();
      return var0 == 0 ? 110 : 0;
   }

   static {
      Loader.initClass(H5.class);
      _45b41e8a54346317aade883cd3cecffc();
   }

   private static native MatchException a(MatchException var0);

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

   private static native void _45b41e8a54346317aade883cd3cecffc();
}
