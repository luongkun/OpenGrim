package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class Wh {
   private static int[] c;
   private static long a;
   private static Object[] b;
   private static String[] d;

   public static boolean U(fS param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Wh.a J
      // 03: ldc2_w 52183297047011
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 3341698620144797520
      // 0b: lload 1
      // 0c: invokedynamic E (JJ)[Ljava/lang/String; bsm=a/Wh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w 3345129645241058743
      // 15: lload 1
      // 16: invokedynamic E (JJ)La/ia; bsm=a/Wh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: ldc2_w 3345197487514554662
      // 1e: lload 1
      // 1f: invokedynamic ¤ (Ljava/lang/Object;JJ)La/eq; bsm=a/Wh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: ldc2_w 3346166154439806217
      // 27: lload 1
      // 28: invokedynamic ¤ (Ljava/lang/Object;JJ)La/CT; bsm=a/Wh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: ldc2_w 3345804164273487059
      // 30: lload 1
      // 31: invokedynamic ¤ (Ljava/lang/Object;JJ)Z bsm=a/Wh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: aload 3
      // 37: ifnull 5a
      // 3a: ifeq 56
      // 3d: goto 4a
      // 40: ldc2_w 3345916004086414452
      // 43: lload 1
      // 44: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: bipush 0
      // 4b: ireturn
      // 4c: ldc2_w 3345916004086414452
      // 4f: lload 1
      // 50: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: aload 0
      // 57: invokestatic a/Wh.k (La/fS;)Z
      // 5a: aload 3
      // 5b: ifnonnull 8f
      // 5e: ldc2_w 3345831949640881420
      // 61: lload 1
      // 62: invokedynamic E (JJ)Z bsm=a/Wh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: ifeq 85
      // 6a: goto 77
      // 6d: ldc2_w 3345916004086414452
      // 70: lload 1
      // 71: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: bipush 0
      // 78: goto 86
      // 7b: ldc2_w 3345916004086414452
      // 7e: lload 1
      // 7f: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: athrow
      // 85: bipush 1
      // 86: ldc2_w 3345475050984600364
      // 89: lload 1
      // 8a: invokedynamic E (ZJJ)V bsm=a/Wh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: ireturn
      // try (8 -> 23): 24 a/Pl
      // try (22 -> 30): 30 a/Pl
      // try (36 -> 42): 43 a/Pl
      // try (38 -> 49): 49 a/Pl
   }

   public static native boolean k(fS var0);

   public static native boolean t();

   public static native boolean R();

   public static native boolean X();

   public static native boolean P(fS var0);

   public static native boolean r(fS var0);

   public static native boolean g(fS var0);

   public static native boolean I(fS var0);

   public static void O(int[] var0) {
      c = var0;
   }

   public static int[] p() {
      return c;
   }

   static {
      Loader.initClass(Wh.class);
      _8eaf9e99a526c9d2951ccfcb70acb1a5();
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

   private static native void _8eaf9e99a526c9d2951ccfcb70acb1a5();
}
