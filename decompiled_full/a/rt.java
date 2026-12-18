package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class rt {
   private static String w;
   private static List<String> s;
   private static List<FE> p;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long e;
   private static Object[] f;
   private static String[] g;

   public static native Path k();

   public static native List<Path> p();

   public static native Path J();

   private static native boolean E(Object[] var0);

   public static native List<String> R();

   private static native @Nullable Path R(Object[] var0);

   public static native @Nullable Nh w(String var0);

   public static native @Nullable Nh P(Path var0);

   private static native @Nullable sG e(Object[] var0);

   private static @Nullable Path O(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/lang/String
      // 011: astore 1
      // 012: pop
      // 013: getstatic a/rt.a J
      // 016: lload 2
      // 017: lxor
      // 018: lstore 2
      // 019: lload 2
      // 01a: dup2
      // 01b: ldc2_w 70168556342654
      // 01e: lxor
      // 01f: lstore 4
      // 021: pop2
      // 022: ldc2_w -71952685654310300
      // 025: lload 2
      // 026: invokedynamic m (JJ)I bsm=a/rt.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: istore 6
      // 02d: aload 1
      // 02e: iload 6
      // 030: ifeq 044
      // 033: ifnull 05c
      // 036: goto 043
      // 039: ldc2_w -71852665126989409
      // 03c: lload 2
      // 03d: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/rt.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: athrow
      // 043: aload 1
      // 044: iload 6
      // 046: ifeq 072
      // 049: invokevirtual java/lang/String.isBlank ()Z
      // 04c: ifeq 068
      // 04f: goto 05c
      // 052: ldc2_w -71852665126989409
      // 055: lload 2
      // 056: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/rt.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: athrow
      // 05c: aconst_null
      // 05d: areturn
      // 05e: ldc2_w -71852665126989409
      // 061: lload 2
      // 062: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/rt.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: athrow
      // 068: aload 1
      // 069: invokevirtual java/lang/String.trim ()Ljava/lang/String;
      // 06c: getstatic java/util/Locale.ROOT Ljava/util/Locale;
      // 06f: invokevirtual java/lang/String.toLowerCase (Ljava/util/Locale;)Ljava/lang/String;
      // 072: astore 7
      // 074: invokestatic a/rt.p ()Ljava/util/List;
      // 077: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 07c: astore 8
      // 07e: aload 8
      // 080: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 085: ifeq 18e
      // 088: aload 8
      // 08a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 08f: checkcast java/nio/file/Path
      // 092: astore 9
      // 094: invokestatic a/rt.R ()Ljava/util/List;
      // 097: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 09c: astore 10
      // 09e: aload 10
      // 0a0: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0a5: ifeq 183
      // 0a8: aload 10
      // 0aa: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0af: checkcast java/lang/String
      // 0b2: iload 6
      // 0b4: ifeq 08f
      // 0b7: astore 11
      // 0b9: lload 2
      // 0ba: aload 11
      // 0bc: getstatic java/util/Locale.ROOT Ljava/util/Locale;
      // 0bf: invokevirtual java/lang/String.toLowerCase (Ljava/util/Locale;)Ljava/lang/String;
      // 0c2: astore 12
      // 0c4: ldc2_w -3866757019996527567
      // 0c7: lcmp
      // 0c8: ifle 183
      // 0cb: aload 12
      // 0cd: aload 7
      // 0cf: lload 2
      // 0d0: lconst_0
      // 0d1: lcmp
      // 0d2: iflt 115
      // 0d5: iload 6
      // 0d7: ifeq 115
      // 0da: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0dd: ifne 139
      // 0e0: goto 0ed
      // 0e3: ldc2_w -71852665126989409
      // 0e6: lload 2
      // 0e7: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/rt.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: athrow
      // 0ed: lload 4
      // 0ef: aload 12
      // 0f1: bipush 2
      // 0f2: anewarray 4
      // 0f5: dup_x1
      // 0f6: swap
      // 0f7: bipush 1
      // 0f8: swap
      // 0f9: aastore
      // 0fa: dup_x2
      // 0fb: dup_x2
      // 0fc: pop
      // 0fd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 100: bipush 0
      // 101: swap
      // 102: aastore
      // 103: invokestatic a/rt.Y ([Ljava/lang/Object;)Ljava/lang/String;
      // 106: aload 7
      // 108: goto 115
      // 10b: ldc2_w -71852665126989409
      // 10e: lload 2
      // 10f: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/rt.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 118: lload 2
      // 119: lconst_1
      // 11a: lcmp
      // 11b: ifle 123
      // 11e: ifne 139
      // 121: iload 6
      // 123: lload 2
      // 124: lconst_1
      // 125: lcmp
      // 126: ifle 0a5
      // 129: ifne 09e
      // 12c: goto 139
      // 12f: ldc2_w -71852665126989409
      // 132: lload 2
      // 133: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/rt.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: athrow
      // 139: aload 9
      // 13b: aload 11
      // 13d: invokeinterface java/nio/file/Path.resolve (Ljava/lang/String;)Ljava/nio/file/Path; 2
      // 142: astore 13
      // 144: aload 13
      // 146: iload 6
      // 148: lconst_1
      // 149: lload 2
      // 14a: lcmp
      // 14b: ifge 152
      // 14e: ifeq 17d
      // 151: bipush 0
      // 152: anewarray 135
      // 155: invokestatic java/nio/file/Files.isRegularFile (Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z
      // 158: lload 2
      // 159: lconst_1
      // 15a: lcmp
      // 15b: iflt 180
      // 15e: ifeq 17e
      // 161: goto 16e
      // 164: ldc2_w -71852665126989409
      // 167: lload 2
      // 168: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/rt.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: athrow
      // 16e: aload 13
      // 170: goto 17d
      // 173: ldc2_w -71852665126989409
      // 176: lload 2
      // 177: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/rt.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: athrow
      // 17d: areturn
      // 17e: iload 6
      // 180: ifne 09e
      // 183: lconst_1
      // 184: lload 2
      // 185: lcmp
      // 186: ifge 094
      // 189: iload 6
      // 18b: ifne 07e
      // 18e: aconst_null
      // 18f: areturn
      // try (27 -> 31): 32 a/Pl
      // try (37 -> 41): 42 a/Pl
      // try (39 -> 48): 48 a/Pl
      // try (85 -> 97): 98 a/Pl
      // try (95 -> 120): 121 a/Pl
      // try (125 -> 137): 138 a/Pl
      // try (146 -> 161): 162 a/Pl
      // try (153 -> 167): 168 a/Pl
   }

   private static native boolean z(int var0, long var1, String var3);

   private static native String Y(Object[] var0);

   static {
      Loader.initClass(rt.class);
      _6e9a27b671a3153abbb81ef6d673f71e();
   }

   private static native Throwable a(Throwable var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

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

   private static native void _6e9a27b671a3153abbb81ef6d673f71e();
}
