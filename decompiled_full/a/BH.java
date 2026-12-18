package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import lombok.Generated;
import native.Loader;

public class BH implements AutoCloseable {
   public static String G;
   public static String v;
   public static String Z;
   public static String U;
   public static String h;
   public static String q;
   private final AtomicBoolean K;
   private final CEx u;
   private final iN k;
   private final CF4 X;
   private final mY f;
   private final cr s;
   private static String[] d;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map e;
   private static Object[] g;
   private static String[] i;

   public BH(CEx param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/BH.a J
      // 03: ldc2_w 65855973579738
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -6021062294861608489
      // 0b: lload 2
      // 0c: invokedynamic G (JJ)[Ljava/lang/String; bsm=a/BH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokespecial java/lang/Object.<init> ()V
      // 15: aload 0
      // 16: new java/util/concurrent/atomic/AtomicBoolean
      // 19: dup
      // 1a: invokespecial java/util/concurrent/atomic/AtomicBoolean.<init> ()V
      // 1d: putfield a/BH.K Ljava/util/concurrent/atomic/AtomicBoolean;
      // 20: aload 0
      // 21: new a/mY
      // 24: dup
      // 25: invokespecial a/mY.<init> ()V
      // 28: putfield a/BH.f La/mY;
      // 2b: aload 0
      // 2c: aload 1
      // 2d: putfield a/BH.u La/CEx;
      // 30: aload 0
      // 31: new a/iN
      // 34: dup
      // 35: aload 1
      // 36: invokespecial a/iN.<init> (La/CEx;)V
      // 39: putfield a/BH.k La/iN;
      // 3c: aload 0
      // 3d: new a/CF4
      // 40: dup
      // 41: aload 1
      // 42: invokespecial a/CF4.<init> (La/CEx;)V
      // 45: putfield a/BH.X La/CF4;
      // 48: aload 0
      // 49: new a/cr
      // 4c: dup
      // 4d: aload 1
      // 4e: aload 0
      // 4f: getfield a/BH.k La/iN;
      // 52: invokespecial a/cr.<init> (La/CEx;La/iN;)V
      // 55: putfield a/BH.s La/cr;
      // 58: astore 4
      // 5a: aload 1
      // 5b: aload 0
      // 5c: getfield a/BH.f La/mY;
      // 5f: dup
      // 60: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 63: pop
      // 64: invokedynamic accept (La/mY;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/mY.W (Ljava/util/Map;)V, (Ljava/util/Map;)V ]
      // 69: invokeinterface a/CEx.e (Ljava/util/function/Consumer;)V 2
      // 6e: aload 4
      // 70: ifnonnull a4
      // 73: ldc2_w -6020403994644079200
      // 76: lload 2
      // 77: invokedynamic G (JJ)Z bsm=a/BH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: ifeq 9a
      // 7f: goto 8c
      // 82: ldc2_w -6020302440406515217
      // 85: lload 2
      // 86: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/BH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: athrow
      // 8c: bipush 0
      // 8d: goto 9b
      // 90: ldc2_w -6020302440406515217
      // 93: lload 2
      // 94: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/BH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: athrow
      // 9a: bipush 1
      // 9b: ldc2_w -6020783673494195807
      // 9e: lload 2
      // 9f: invokedynamic G (ZJJ)V bsm=a/BH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: return
      // try (43 -> 57): 58 a/Pl
      // try (53 -> 64): 64 a/Pl
   }

   public native void m();

   public native void F();

   @EventHandler
   public native void u(Yl var1);

   public native void c();

   @EventHandler
   public native void v(Yr var1);

   public native CompletableFuture<Void> K(String var1);

   public native void A();

   private native void C(Object[] var1);

   private native void A(Object[] var1);

   private native void y(Object[] var1);

   private native String v(Object[] var1);

   private static native String q(Object[] var0);

   public static String t(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/BH.a J
      // 003: ldc2_w 28438760171836
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 6815847868610214705
      // 00b: lload 1
      // 00c: invokedynamic G (JJ)[Ljava/lang/String; bsm=a/BH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 3
      // 012: aload 0
      // 013: aload 3
      // 014: ifnull 066
      // 017: ifnull 04c
      // 01a: goto 027
      // 01d: ldc2_w 6815552536481428233
      // 020: lload 1
      // 021: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/BH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: athrow
      // 027: aload 0
      // 028: aload 3
      // 029: ifnull 074
      // 02c: goto 039
      // 02f: ldc2_w 6815552536481428233
      // 032: lload 1
      // 033: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/BH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: athrow
      // 039: invokevirtual java/lang/String.isBlank ()Z
      // 03c: ifeq 067
      // 03f: goto 04c
      // 042: ldc2_w 6815552536481428233
      // 045: lload 1
      // 046: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/BH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: athrow
      // 04c: sipush 9192
      // 04f: ldc2_w 5662611615809086425
      // 052: lload 1
      // 053: lxor
      // 054: invokedynamic u (IJ)Ljava/lang/String; bsm=a/BH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: goto 066
      // 05c: ldc2_w 6815552536481428233
      // 05f: lload 1
      // 060: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/BH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: areturn
      // 067: sipush 2391
      // 06a: ldc2_w 967036616156907883
      // 06d: lload 1
      // 06e: lxor
      // 06f: invokedynamic u (IJ)Ljava/lang/String; bsm=a/BH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: aload 0
      // 075: aload 3
      // 076: ifnull 0b2
      // 079: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 07c: ifeq 0a4
      // 07f: goto 08c
      // 082: ldc2_w 6815552536481428233
      // 085: lload 1
      // 086: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/BH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: athrow
      // 08c: sipush 9852
      // 08f: ldc2_w 819037556672669263
      // 092: lload 1
      // 093: lxor
      // 094: invokedynamic u (IJ)Ljava/lang/String; bsm=a/BH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: areturn
      // 09a: ldc2_w 6815552536481428233
      // 09d: lload 1
      // 09e: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/BH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: sipush 14983
      // 0a7: ldc2_w 3789997686697441978
      // 0aa: lload 1
      // 0ab: lxor
      // 0ac: invokedynamic u (IJ)Ljava/lang/String; bsm=a/BH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: aload 0
      // 0b2: aload 3
      // 0b3: ifnull 100
      // 0b6: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0b9: ifeq 0e1
      // 0bc: goto 0c9
      // 0bf: ldc2_w 6815552536481428233
      // 0c2: lload 1
      // 0c3: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/BH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: sipush 10692
      // 0cc: ldc2_w 1794975975166880252
      // 0cf: lload 1
      // 0d0: lxor
      // 0d1: invokedynamic u (IJ)Ljava/lang/String; bsm=a/BH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: areturn
      // 0d7: ldc2_w 6815552536481428233
      // 0da: lload 1
      // 0db: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/BH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: athrow
      // 0e1: sipush 11869
      // 0e4: ldc2_w 1382255789011644006
      // 0e7: lload 1
      // 0e8: lxor
      // 0e9: invokedynamic u (IJ)Ljava/lang/String; bsm=a/BH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: aload 3
      // 0ef: ifnull 11f
      // 0f2: aload 0
      // 0f3: goto 100
      // 0f6: ldc2_w 6815552536481428233
      // 0f9: lload 1
      // 0fa: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/BH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 103: ifeq 11e
      // 106: sipush 4227
      // 109: ldc2_w 4855691662322372794
      // 10c: lload 1
      // 10d: lxor
      // 10e: invokedynamic u (IJ)Ljava/lang/String; bsm=a/BH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: areturn
      // 114: ldc2_w 6815552536481428233
      // 117: lload 1
      // 118: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/BH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: athrow
      // 11e: aload 0
      // 11f: areturn
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 20): 21 a/Pl
      // try (17 -> 27): 28 a/Pl
      // try (25 -> 37): 38 a/Pl
      // try (48 -> 53): 54 a/Pl
      // try (51 -> 64): 64 a/Pl
      // try (74 -> 78): 79 a/Pl
      // try (76 -> 89): 89 a/Pl
      // try (93 -> 101): 102 a/Pl
      // try (106 -> 114): 114 a/Pl
   }

   public static String d(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/BH.a J
      // 03: ldc2_w 104441532080980
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 33986641906386
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w -7710577464190914215
      // 13: lload 1
      // 14: invokedynamic G (JJ)[Ljava/lang/String; bsm=a/BH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: astore 5
      // 1b: aload 0
      // 1c: aload 5
      // 1e: ifnull 9f
      // 21: ifnull 90
      // 24: goto 31
      // 27: ldc2_w -7710738930720229023
      // 2a: lload 1
      // 2b: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/BH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: aload 0
      // 32: aload 5
      // 34: ifnull 9f
      // 37: goto 44
      // 3a: ldc2_w -7710738930720229023
      // 3d: lload 1
      // 3e: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/BH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: invokevirtual java/lang/String.isBlank ()Z
      // 47: ifne 90
      // 4a: goto 57
      // 4d: ldc2_w -7710738930720229023
      // 50: lload 1
      // 51: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/BH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: aload 0
      // 58: aload 5
      // 5a: ifnull a1
      // 5d: goto 6a
      // 60: ldc2_w -7710738930720229023
      // 63: lload 1
      // 64: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/BH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: lload 3
      // 6b: bipush 2
      // 6c: anewarray 4
      // 6f: dup_x2
      // 70: dup_x2
      // 71: pop
      // 72: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 75: bipush 1
      // 76: swap
      // 77: aastore
      // 78: dup_x1
      // 79: swap
      // 7a: bipush 0
      // 7b: swap
      // 7c: aastore
      // 7d: invokestatic a/BH.Z ([Ljava/lang/Object;)Z
      // 80: ifeq a0
      // 83: goto 90
      // 86: ldc2_w -7710738930720229023
      // 89: lload 1
      // 8a: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/BH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: ldc ""
      // 92: goto 9f
      // 95: ldc2_w -7710738930720229023
      // 98: lload 1
      // 99: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/BH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: athrow
      // 9f: areturn
      // a0: aload 0
      // a1: areturn
      // try (14 -> 18): 19 a/Pl
      // try (17 -> 26): 27 a/Pl
      // try (23 -> 33): 34 a/Pl
      // try (31 -> 41): 42 a/Pl
      // try (38 -> 63): 64 a/Pl
      // try (46 -> 69): 70 a/Pl
   }

   private static native boolean Z(Object[] var0);

   @Override
   public native void close();

   @Generated
   public native iN Q();

   @Generated
   public native CF4 R();

   @Generated
   public native mY Q();

   public static void e(String[] var0) {
      d = var0;
   }

   public static String[] U() {
      return d;
   }

   static {
      Loader.initClass(BH.class);
      _104aabac2451554d9caafce66246eef2();
   }

   private static native Exception a(Exception var0);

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

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = g[var4];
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
            g[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1034272623566661L, 0L);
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
                  g[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1034272623566661L, 0L);
         }
      }
   }

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _104aabac2451554d9caafce66246eef2();
}
