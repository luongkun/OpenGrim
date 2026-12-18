package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class gk {
   private static double o;
   private static double v;
   private static long a;
   private static long b;
   private static Object[] c;
   private static String[] d;

   public static boolean I(i9 param0, CEs param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/gk.a J
      // 03: ldc2_w 33549921980095
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 4222738970911000438
      // 0b: lload 2
      // 0c: invokedynamic Ö (JJ)[Ljava/lang/String; bsm=a/gk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: ldc2_w 4222275258967402542
      // 17: lload 2
      // 18: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=a/gk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: aload 4
      // 1f: ifnonnull 33
      // 22: ifne 34
      // 25: goto 32
      // 28: ldc2_w 4222442261002593785
      // 2b: lload 2
      // 2c: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/gk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: bipush 1
      // 33: ireturn
      // 34: aload 1
      // 35: ldc2_w 4222176072041068163
      // 38: lload 2
      // 39: invokedynamic b (Ljava/lang/Object;JJ)La/CJT; bsm=a/gk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: astore 5
      // 40: bipush 0
      // 41: istore 6
      // 43: iload 6
      // 45: getstatic a/gk.b J
      // 48: l2i
      // 49: if_icmpge a6
      // 4c: ldc2_w 4222509957213314837
      // 4f: lload 2
      // 50: invokedynamic Ö (JJ)La/ia; bsm=a/gk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w 4222346415218916384
      // 58: lload 2
      // 59: invokedynamic b (Ljava/lang/Object;JJ)La/mE; bsm=a/gk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: aload 5
      // 60: iload 6
      // 62: ldc2_w 4223194124405058361
      // 65: lload 2
      // 66: invokedynamic b (Ljava/lang/Object;IJJ)La/Pg; bsm=a/gk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: aload 0
      // 6c: ldc2_w 4223106155972638713
      // 6f: lload 2
      // 70: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/gk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: aload 4
      // 77: ifnonnull a7
      // 7a: aload 4
      // 7c: ifnonnull 9d
      // 7f: goto 8c
      // 82: ldc2_w 4222442261002593785
      // 85: lload 2
      // 86: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/gk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: athrow
      // 8c: ifeq 9e
      // 8f: goto 9c
      // 92: ldc2_w 4222442261002593785
      // 95: lload 2
      // 96: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/gk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: athrow
      // 9c: bipush 1
      // 9d: ireturn
      // 9e: iinc 6 1
      // a1: aload 4
      // a3: ifnull 43
      // a6: bipush 0
      // a7: ireturn
      // try (8 -> 15): 16 a/Pl
      // try (33 -> 52): 53 a/Pl
      // try (50 -> 58): 59 a/Pl
   }

   public static double o(i9 var0, CEs var1) {
      long var2 = a ^ 50913231399519L;
      long var4 = var2 ^ 101048476430269L;
      String[] var10000 = a<"Ö">(-2415584758808075370L, var2);
      float var7 = a<"b">(
         a<"b">(a<"Ö">(-2415778081063879691L, var2), -2415297591095309423L, var2), a<"b">(var0, -2415741498814478742L, var2), -2416083253365550251L, var2
      );
      String[] var6 = var10000;

      try {
         if (var7 < 0.0F) {
            return Double.POSITIVE_INFINITY;
         }
      } catch (Pl var12) {
         throw a<"Ö">(var12, -2415882063370206951L, var2);
      }

      Pg var13 = a<"Ð">(-2415153841573621918L, var2);
      Object[] var10005 = new Object[]{null, null, null, var7};
      var10005[2] = var4;
      var10005[1] = var0;
      var10005[0] = var13;
      double var8 = I(var10005);
      CJT var10 = a<"b">(var1, -2416148175492115869L, var2);
      int var11 = 0;

      while (true) {
         if (var11 < (int)b) {
            var14 = var8;
            if (var6 != null) {
               break;
            }

            Pg var10001 = a<"b">(var10, var11, -2415059272609902631L, var2);
            Object[] var10006 = new Object[]{null, null, null, var7};
            var10006[2] = var4;
            var10006[1] = var0;
            var10006[0] = var10001;
            var8 = Math.min(var8, I(var10006));
            var11++;
            if (var6 == null) {
               continue;
            }
         }

         var14 = var8;
         break;
      }

      return var14;
   }

   public static native int n(i9 var0, CEs var1);

   private static double I(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 3
      // 0d: aaload
      // 0e: checkcast java/lang/Float
      // 11: invokevirtual java/lang/Float.floatValue ()F
      // 14: fstore 1
      // 15: dup
      // 16: bipush 1
      // 17: aaload
      // 18: checkcast a/i9
      // 1b: astore 2
      // 1c: dup
      // 1d: bipush 0
      // 1e: aaload
      // 1f: checkcast a/Pg
      // 22: astore 5
      // 24: pop
      // 25: getstatic a/gk.a J
      // 28: lload 3
      // 29: lxor
      // 2a: lstore 3
      // 2b: ldc2_w -8798510185530460151
      // 2e: lload 3
      // 2f: invokedynamic Ö (JJ)[Ljava/lang/String; bsm=a/gk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: astore 6
      // 36: aload 2
      // 37: ldc2_w -8797834816663218351
      // 3a: lload 3
      // 3b: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=a/gk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: aload 6
      // 42: ifnonnull 96
      // 45: ifeq 95
      // 48: goto 55
      // 4b: ldc2_w -8798230474133759354
      // 4e: lload 3
      // 4f: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/gk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: ldc2_w -8798316999380148118
      // 58: lload 3
      // 59: invokedynamic Ö (JJ)La/ia; bsm=a/gk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: ldc2_w -8797906583702879393
      // 61: lload 3
      // 62: invokedynamic b (Ljava/lang/Object;JJ)La/mE; bsm=a/gk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: aload 5
      // 69: aload 2
      // 6a: ldc2_w -8798842289409095546
      // 6d: lload 3
      // 6e: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/gk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: aload 6
      // 75: ifnonnull 96
      // 78: goto 85
      // 7b: ldc2_w -8798230474133759354
      // 7e: lload 3
      // 7f: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/gk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: athrow
      // 85: ifeq 99
      // 88: goto 95
      // 8b: ldc2_w -8798230474133759354
      // 8e: lload 3
      // 8f: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/gk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: bipush 1
      // 96: goto 9a
      // 99: bipush 0
      // 9a: istore 7
      // 9c: fconst_1
      // 9d: ldc2_w -8798316999380148118
      // a0: lload 3
      // a1: invokedynamic Ö (JJ)La/ia; bsm=a/gk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: ldc2_w -8797906583702879393
      // a9: lload 3
      // aa: invokedynamic b (Ljava/lang/Object;JJ)La/mE; bsm=a/gk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: aload 5
      // b1: aload 2
      // b2: ldc2_w -8798186854999672284
      // b5: lload 3
      // b6: invokedynamic b (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/gk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: invokestatic java/lang/Math.max (FF)F
      // be: fstore 8
      // c0: fload 1
      // c1: f2d
      // c2: iload 7
      // c4: ifeq d7
      // c7: ldc2_w 30.0
      // ca: goto da
      // cd: ldc2_w -8798230474133759354
      // d0: lload 3
      // d1: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/gk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d6: athrow
      // d7: ldc2_w 100.0
      // da: dmul
      // db: fload 8
      // dd: f2d
      // de: ddiv
      // df: dreturn
      // try (32 -> 39): 40 a/Pl
      // try (38 -> 57): 58 a/Pl
      // try (44 -> 63): 64 a/Pl
      // try (86 -> 92): 92 a/Pl
   }

   static {
      Loader.initClass(gk.class);
      _fb8a7fea32e4ed2f2e8d5df58b083979();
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

   private static native void _fb8a7fea32e4ed2f2e8d5df58b083979();
}
