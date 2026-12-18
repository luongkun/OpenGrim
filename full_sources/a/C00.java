package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentMap;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class C00 {
   private final Map<CNH, x1> b = new IdentityHashMap<>();
   private final List<x1> J = new ArrayList<>();
   private final List<x1> m = Collections.unmodifiableList(this.J);
   private static long a;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map e;
   private static Object[] f;
   private static String[] g;

   public native List<x1> z();

   public @Nullable x1 d(CNH param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C00.a J
      // 03: ldc2_w 49980648460439
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1065499411776407941
      // 0b: lload 2
      // 0c: invokedynamic w (JJ)I bsm=a/C00.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/C00.b Ljava/util/Map;
      // 15: aload 1
      // 16: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 1b: checkcast a/x1
      // 1e: astore 5
      // 20: istore 4
      // 22: aload 5
      // 24: iload 4
      // 26: ifeq 3b
      // 29: ifnull 65
      // 2c: goto 39
      // 2f: ldc2_w -1067099248221163017
      // 32: lload 2
      // 33: invokedynamic w (Ljava/lang/Object;JJ)La/Pl; bsm=a/C00.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: aload 5
      // 3b: iload 4
      // 3d: ifeq 62
      // 40: getfield a/x1.g I
      // 43: ifle 65
      // 46: goto 53
      // 49: ldc2_w -1067099248221163017
      // 4c: lload 2
      // 4d: invokedynamic w (Ljava/lang/Object;JJ)La/Pl; bsm=a/C00.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: aload 5
      // 55: goto 62
      // 58: ldc2_w -1067099248221163017
      // 5b: lload 2
      // 5c: invokedynamic w (Ljava/lang/Object;JJ)La/Pl; bsm=a/C00.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: goto 66
      // 65: aconst_null
      // 66: areturn
      // try (14 -> 18): 19 a/Pl
      // try (24 -> 28): 29 a/Pl
      // try (26 -> 34): 35 a/Pl
   }

   public native void B(i9 var1, i9 var2);

   private native void H(Object[] var1);

   public native void c();

   public native void G(CJT var1);

   public native void b();

   public int F(CJT param1, CNH param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/C00.a J
      // 003: ldc2_w 66852053243242
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 139665441736629
      // 00d: lxor
      // 00e: lstore 5
      // 010: pop2
      // 011: ldc2_w 3804279815524266886
      // 014: lload 3
      // 015: invokedynamic w (JJ)I bsm=a/C00.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: bipush 0
      // 01b: istore 8
      // 01d: istore 7
      // 01f: bipush 0
      // 020: istore 9
      // 022: iload 9
      // 024: aload 1
      // 025: ldc2_w 3803398362791452714
      // 028: lload 3
      // 029: invokedynamic D (Ljava/lang/Object;JJ)I bsm=a/C00.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: if_icmpge 0c3
      // 031: aload 1
      // 032: iload 9
      // 034: ldc2_w 3803479449298706749
      // 037: lload 3
      // 038: invokedynamic D (Ljava/lang/Object;IJJ)La/Pg; bsm=a/C00.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: astore 10
      // 03f: iload 7
      // 041: ifeq 0be
      // 044: lload 5
      // 046: iload 9
      // 048: bipush 2
      // 049: anewarray 4
      // 04c: dup_x1
      // 04d: swap
      // 04e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 051: bipush 1
      // 052: swap
      // 053: aastore
      // 054: dup_x2
      // 055: dup_x2
      // 056: pop
      // 057: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05a: bipush 0
      // 05b: swap
      // 05c: aastore
      // 05d: invokestatic a/C00.O ([Ljava/lang/Object;)Z
      // 060: ifeq 0bb
      // 063: goto 070
      // 066: ldc2_w 3804969230472721418
      // 069: lload 3
      // 06a: invokedynamic w (Ljava/lang/Object;JJ)La/Pl; bsm=a/C00.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: athrow
      // 070: aload 10
      // 072: aload 2
      // 073: ldc2_w 3803873109941009793
      // 076: lload 3
      // 077: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/C00.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: iload 7
      // 07e: ifeq 0b9
      // 081: goto 08e
      // 084: ldc2_w 3804969230472721418
      // 087: lload 3
      // 088: invokedynamic w (Ljava/lang/Object;JJ)La/Pl; bsm=a/C00.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: ifeq 0bb
      // 091: goto 09e
      // 094: ldc2_w 3804969230472721418
      // 097: lload 3
      // 098: invokedynamic w (Ljava/lang/Object;JJ)La/Pl; bsm=a/C00.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: iload 8
      // 0a0: aload 10
      // 0a2: ldc2_w 3805327496939908791
      // 0a5: lload 3
      // 0a6: invokedynamic D (Ljava/lang/Object;JJ)I bsm=a/C00.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: iadd
      // 0ac: goto 0b9
      // 0af: ldc2_w 3804969230472721418
      // 0b2: lload 3
      // 0b3: invokedynamic w (Ljava/lang/Object;JJ)La/Pl; bsm=a/C00.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: istore 8
      // 0bb: iinc 9 1
      // 0be: iload 7
      // 0c0: ifne 022
      // 0c3: aload 0
      // 0c4: aload 2
      // 0c5: ldc2_w 3804834239781839365
      // 0c8: lload 3
      // 0c9: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)La/x1; bsm=a/C00.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: astore 9
      // 0d0: bipush 0
      // 0d1: iload 8
      // 0d3: aload 9
      // 0d5: iload 7
      // 0d7: ifeq 0fa
      // 0da: ifnonnull 0f8
      // 0dd: goto 0ea
      // 0e0: ldc2_w 3804969230472721418
      // 0e3: lload 3
      // 0e4: invokedynamic w (Ljava/lang/Object;JJ)La/Pl; bsm=a/C00.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: athrow
      // 0ea: bipush 0
      // 0eb: goto 103
      // 0ee: ldc2_w 3804969230472721418
      // 0f1: lload 3
      // 0f2: invokedynamic w (Ljava/lang/Object;JJ)La/Pl; bsm=a/C00.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: aload 9
      // 0fa: ldc2_w 3804585416599838080
      // 0fd: lload 3
      // 0fe: invokedynamic D (Ljava/lang/Object;JJ)I bsm=a/C00.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: isub
      // 104: invokestatic java/lang/Math.max (II)I
      // 107: ireturn
      // try (30 -> 51): 52 a/Pl
      // try (32 -> 63): 64 a/Pl
      // try (56 -> 69): 70 a/Pl
      // try (68 -> 80): 81 a/Pl
      // try (95 -> 101): 102 a/Pl
      // try (100 -> 108): 108 a/Pl
   }

   public static native int S(CJT var0, CNH var1);

   public static native int q(i9 var0);

   private static native boolean O(Object[] var0);

   static {
      Loader.initClass(C00.class);
      _cd8e0f11ff510fd2fc679a8ea1410311();
   }

   private static native Pl a(Pl var0);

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

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1744817146113299L, 0L);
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
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1744817146113299L, 0L);
         }
      }
   }

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _cd8e0f11ff510fd2fc679a8ea1410311();
}
