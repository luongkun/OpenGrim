package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class Nz {
   private final int B;
   private final long n;
   private final jC o;
   private static long a;
   private static long b;
   private static Object[] c;
   private static String[] d;

   public Nz(int param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Nz.a J
      // 03: ldc2_w 52777655885056
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -344519413452433908
      // 0c: lload 4
      // 0e: invokedynamic í (JJ)[I bsm=a/Nz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: aload 0
      // 14: invokespecial java/lang/Object.<init> ()V
      // 17: astore 6
      // 19: aload 0
      // 1a: new a/jC
      // 1d: dup
      // 1e: getstatic a/Nz.b J
      // 21: invokespecial a/jC.<init> (J)V
      // 24: putfield a/Nz.o La/jC;
      // 27: iload 1
      // 28: aload 6
      // 2a: ifnonnull 57
      // 2d: ifge 54
      // 30: goto 3e
      // 33: ldc2_w -342289817382361234
      // 36: lload 4
      // 38: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Nz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: new java/lang/IllegalArgumentException
      // 41: dup
      // 42: iload 1
      // 43: pop
      // 44: aconst_null
      // 45: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 48: athrow
      // 49: ldc2_w -342289817382361234
      // 4c: lload 4
      // 4e: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Nz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: lload 2
      // 55: lconst_1
      // 56: lcmp
      // 57: ifge 70
      // 5a: new java/lang/IllegalArgumentException
      // 5d: dup
      // 5e: lload 2
      // 5f: pop2
      // 60: aconst_null
      // 61: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 64: athrow
      // 65: ldc2_w -342289817382361234
      // 68: lload 4
      // 6a: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Nz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: aload 0
      // 71: iload 1
      // 72: putfield a/Nz.B I
      // 75: aload 0
      // 76: lload 2
      // 77: putfield a/Nz.n J
      // 7a: return
      // try (10 -> 20): 21 java/lang/IllegalArgumentException
      // try (19 -> 32): 32 java/lang/IllegalArgumentException
      // try (39 -> 47): 47 java/lang/IllegalArgumentException
   }

   public boolean T(int param1, int param2, long param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Nz.a J
      // 03: ldc2_w 122691792077072
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w -6401766827110675940
      // 0c: lload 5
      // 0e: invokedynamic í (JJ)[I bsm=a/Nz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: aload 0
      // 14: getfield a/Nz.B I
      // 17: ineg
      // 18: istore 8
      // 1a: astore 7
      // 1c: iload 8
      // 1e: aload 0
      // 1f: getfield a/Nz.B I
      // 22: if_icmpgt a4
      // 25: aload 0
      // 26: getfield a/Nz.B I
      // 29: aload 7
      // 2b: ifnonnull c1
      // 2e: ineg
      // 2f: istore 9
      // 31: iload 9
      // 33: aload 0
      // 34: getfield a/Nz.B I
      // 37: if_icmpgt 9c
      // 3a: aload 0
      // 3b: getfield a/Nz.o La/jC;
      // 3e: iload 1
      // 3f: iload 8
      // 41: iadd
      // 42: aload 7
      // 44: ifnonnull a9
      // 47: iload 2
      // 48: iload 9
      // 4a: iadd
      // 4b: ldc2_w -6399850507988397351
      // 4e: lload 5
      // 50: invokedynamic í (IIJJ)J bsm=a/Nz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w -6401671408956497743
      // 58: lload 5
      // 5a: invokedynamic É (Ljava/lang/Object;JJJ)J bsm=a/Nz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: lload 3
      // 60: aload 0
      // 61: getfield a/Nz.n J
      // 64: ldc2_w -6399812623459342892
      // 67: lload 5
      // 69: invokedynamic í (JJJJJ)Z bsm=a/Nz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: aload 7
      // 70: ifnonnull 93
      // 73: goto 81
      // 76: ldc2_w -6399704475984872578
      // 79: lload 5
      // 7b: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Nz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: ifeq 94
      // 84: goto 92
      // 87: ldc2_w -6399704475984872578
      // 8a: lload 5
      // 8c: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Nz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: athrow
      // 92: bipush 0
      // 93: ireturn
      // 94: iinc 9 1
      // 97: aload 7
      // 99: ifnull 31
      // 9c: iinc 8 1
      // 9f: aload 7
      // a1: ifnull 1c
      // a4: aload 0
      // a5: getfield a/Nz.o La/jC;
      // a8: iload 1
      // a9: iload 2
      // aa: ldc2_w -6399850507988397351
      // ad: lload 5
      // af: invokedynamic í (IIJJ)J bsm=a/Nz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: lload 3
      // b5: ldc2_w -6401598452659042068
      // b8: lload 5
      // ba: invokedynamic É (Ljava/lang/Object;JJJJ)J bsm=a/Nz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: pop2
      // c0: bipush 1
      // c1: ireturn
      // try (26 -> 50): 51 java/lang/IllegalArgumentException
      // try (33 -> 56): 57 java/lang/IllegalArgumentException
   }

   public native void X();

   static {
      Loader.initClass(Nz.class);
      _2d6213cab50e3e13339995ce90a4f706();
   }

   private static native IllegalArgumentException a(IllegalArgumentException var0);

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

   private static native void _2d6213cab50e3e13339995ce90a4f706();
}
