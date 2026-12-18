package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class tt {
   private final Nh n;
   private wX p;
   private _J D;
   private NN s;
   private wq c;
   private wq i;
   private int l;
   private static int g;
   private static long a;
   private static Object[] b;
   private static String[] d;

   public tt(Nh var1, wX var2) {
      long var3 = a ^ 115890944232571L;
      long var5 = var3 ^ 21599884252363L;
      super();
      this.D = a<"á">(-4965806841667804778L, var3);
      this.s = a<"á">(-4965766018699558683L, var3);
      this.c = a<"á">(-4964826946223200919L, var3);
      this.n = Objects.requireNonNull(var1, null);
      this.p = a<"U">(Objects.requireNonNull(var2, null), -4966445902798905284L, var3);
      this.z(new Object[]{var5});
   }

   public native Nh Z();

   public native wX w();

   public void i(wX var1) {
      long var2 = a ^ 121999575847582L;
      long var4 = var2 ^ 22225761356334L;
      this.p = a<"U">(Objects.requireNonNull(var1, null), 7347240505816383193L, var2);
      this.z(new Object[]{var4});
   }

   public native _J B();

   public native void e(_J var1);

   public NN t() {
      return this.s;
   }

   public void J(NN var1) {
      long var2 = a ^ 4553317320423L;
      long var4 = var2 ^ 139534044061271L;
      this.s = Objects.requireNonNull(var1, null);
      this.z(new Object[]{var4});
   }

   public native tt W();

   public native wq F();

   public native int E();

   public W5 J() {
      long var1 = a ^ 58864144853702L;
      return new W5(
         a<"U">(this.p, 6748945706389345888L, var1),
         a<"U">(this.p, 6749553700538338514L, var1),
         a<"U">(this.p, 6748040287494963536L, var1),
         a<"U">(this.p, 6748945706389345888L, var1) + a<"U">(this.i, 6747901299891502255L, var1),
         a<"U">(this.p, 6749553700538338514L, var1) + a<"U">(this.i, 6749744889314170960L, var1),
         a<"U">(this.p, 6748040287494963536L, var1) + a<"U">(this.i, 6750526363019859392L, var1)
      );
   }

   public boolean Q(wX param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/tt.a J
      // 003: ldc2_w 18373767557462
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -8774466414894038567
      // 00b: lload 2
      // 00c: invokedynamic ï (JJ)I bsm=a/tt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 1
      // 012: ldc2_w -8774921512085959184
      // 015: lload 2
      // 016: invokedynamic U (Ljava/lang/Object;JJ)I bsm=a/tt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: aload 0
      // 01c: getfield a/tt.p La/wX;
      // 01f: ldc2_w -8774921512085959184
      // 022: lload 2
      // 023: invokedynamic U (Ljava/lang/Object;JJ)I bsm=a/tt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: isub
      // 029: istore 5
      // 02b: aload 1
      // 02c: ldc2_w -8774386013208307902
      // 02f: lload 2
      // 030: invokedynamic U (Ljava/lang/Object;JJ)I bsm=a/tt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: aload 0
      // 036: getfield a/tt.p La/wX;
      // 039: ldc2_w -8774386013208307902
      // 03c: lload 2
      // 03d: invokedynamic U (Ljava/lang/Object;JJ)I bsm=a/tt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: isub
      // 043: istore 6
      // 045: istore 4
      // 047: aload 1
      // 048: ldc2_w -8775826965287707968
      // 04b: lload 2
      // 04c: invokedynamic U (Ljava/lang/Object;JJ)I bsm=a/tt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: aload 0
      // 052: getfield a/tt.p La/wX;
      // 055: ldc2_w -8775826965287707968
      // 058: lload 2
      // 059: invokedynamic U (Ljava/lang/Object;JJ)I bsm=a/tt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: isub
      // 05f: istore 7
      // 061: iload 5
      // 063: iload 4
      // 065: ifne 07a
      // 068: iflt 13d
      // 06b: goto 078
      // 06e: ldc2_w -8774566240171844273
      // 071: lload 2
      // 072: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/tt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: iload 6
      // 07a: iload 4
      // 07c: ifne 091
      // 07f: iflt 13d
      // 082: goto 08f
      // 085: ldc2_w -8774566240171844273
      // 088: lload 2
      // 089: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/tt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: iload 7
      // 091: iload 4
      // 093: ifne 0a8
      // 096: iflt 13d
      // 099: goto 0a6
      // 09c: ldc2_w -8774566240171844273
      // 09f: lload 2
      // 0a0: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/tt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: iload 5
      // 0a8: aload 0
      // 0a9: iload 4
      // 0ab: ifne 0da
      // 0ae: getfield a/tt.i La/wq;
      // 0b1: ldc2_w -8775974955444656321
      // 0b4: lload 2
      // 0b5: invokedynamic U (Ljava/lang/Object;JJ)I bsm=a/tt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: if_icmpge 13d
      // 0bd: goto 0ca
      // 0c0: ldc2_w -8774566240171844273
      // 0c3: lload 2
      // 0c4: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/tt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: athrow
      // 0ca: iload 6
      // 0cc: aload 0
      // 0cd: goto 0da
      // 0d0: ldc2_w -8774566240171844273
      // 0d3: lload 2
      // 0d4: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/tt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: iload 4
      // 0dc: ifne 11d
      // 0df: getfield a/tt.i La/wq;
      // 0e2: ldc2_w -8774195099010169920
      // 0e5: lload 2
      // 0e6: invokedynamic U (Ljava/lang/Object;JJ)I bsm=a/tt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: if_icmpge 13d
      // 0ee: goto 0fb
      // 0f1: ldc2_w -8774566240171844273
      // 0f4: lload 2
      // 0f5: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/tt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: athrow
      // 0fb: iload 7
      // 0fd: iload 4
      // 0ff: ifne 13a
      // 102: goto 10f
      // 105: ldc2_w -8774566240171844273
      // 108: lload 2
      // 109: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/tt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: athrow
      // 10f: aload 0
      // 110: goto 11d
      // 113: ldc2_w -8774566240171844273
      // 116: lload 2
      // 117: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/tt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: athrow
      // 11d: getfield a/tt.i La/wq;
      // 120: ldc2_w -8773422421682713008
      // 123: lload 2
      // 124: invokedynamic U (Ljava/lang/Object;JJ)I bsm=a/tt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: if_icmpge 13d
      // 12c: bipush 1
      // 12d: goto 13a
      // 130: ldc2_w -8774566240171844273
      // 133: lload 2
      // 134: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/tt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: athrow
      // 13a: goto 13e
      // 13d: bipush 0
      // 13e: ireturn
      // try (41 -> 45): 46 a/Pl
      // try (51 -> 54): 55 a/Pl
      // try (60 -> 63): 64 a/Pl
      // try (69 -> 77): 78 a/Pl
      // try (72 -> 84): 85 a/Pl
      // try (89 -> 96): 97 a/Pl
      // try (91 -> 104): 105 a/Pl
      // try (101 -> 110): 111 a/Pl
      // try (115 -> 121): 122 a/Pl
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public @Nullable i9 i(wX var1) {
      long var2 = a ^ 84941029766264L;
      long var4 = var2 ^ 65491319389768L;
      long var6 = var2 ^ 65469576311303L;
      int var10000 = a<"ï">(224024550232398525L, var2);
      i9 var9 = this.q(new Object[]{var6, var1});
      int var8 = var10000;

      label31: {
         label30: {
            try {
               var13 = var9;
               if (var8 == 0) {
                  break label30;
               }

               if (var9 == null) {
                  break label31;
               }
            } catch (Pl var12) {
               throw a<"ï">(var12, 221845762326698081L, var2);
            }

            var13 = var9;
         }

         try {
            if (!a<"ï">(var13, 222498562830746687L, var2)) {
               return this.e(new Object[]{var9, var4});
            }
         } catch (Pl var11) {
            throw a<"ï">(var11, 221845762326698081L, var2);
         }
      }

      try {
         return null;
      } catch (Pl var10) {
         throw a<"ï">(var10, 221845762326698081L, var2);
      }
   }

   public boolean t(wX var1) {
      long var2 = a ^ 138391537736180L;
      long var4 = var2 ^ 12190312783755L;
      int var10000 = a<"ï">(-5865736063494624901L, var2);
      i9 var7 = this.q(new Object[]{var4, var1});
      int var6 = var10000;

      label33: {
         try {
            var10 = var7;
            if (var6 != 0) {
               break label33;
            }

            if (var7 == null) {
               return false;
            }
         } catch (Pl var9) {
            throw a<"ï">(var9, -5865913128306526739L, var2);
         }

         var10 = var7;
      }

      try {
         boolean var11 = a<"U">(var10, -5866260470418952626L, var2);
         if (var6 != 0) {
            return var11;
         }

         if (var11) {
            return true;
         }
      } catch (Pl var8) {
         throw a<"ï">(var8, -5865913128306526739L, var2);
      }

      return false;
   }

   private native @Nullable i9 q(Object[] var1);

   public native long q();

   public native void Z(EI var1);

   public native void x(long var1, long var3, EI var5);

   private native i9 e(Object[] var1);

   private native void z(Object[] var1);

   private native int u(Object[] var1);

   private native int s(Object[] var1);

   private native int X(Object[] var1);

   private native int G(Object[] var1);

   public static native void d(int var0);

   public static int M() {
      return g;
   }

   public static int A() {
      int var0 = M();
      return var0 == 0 ? 116 : 0;
   }

   static {
      Loader.initClass(tt.class);
      _bf4b03e8a870942237a2c998c0494525();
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

   private static native void _bf4b03e8a870942237a2c998c0494525();
}
