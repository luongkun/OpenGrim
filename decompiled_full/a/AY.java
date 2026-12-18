package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import lombok.Generated;

public abstract class AY {
   public static final String h;
   private static final String m;
   private static final String L;
   protected final int[] F;
   private String g;
   protected xr r;
   protected De b;
   protected Supplier<Boolean> l = () -> true;
   private boolean u;
   private final yx W = new yx(this);
   private final List<Runnable> y = new ArrayList<>();
   private final List<Runnable> f = new ArrayList<>();
   private static boolean X;
   private static final long bb = odd.eD(MethodHandles.lookup().lookupClass());
   private static final String[] cb;
   private static final ConcurrentMap db;
   private static final Map eb = new HashMap(13);
   private static final long fb;
   private static final Object[] ib = new Object[10];
   private static final String[] jb = new String[10];

   protected AY(N9 var1) {
      this.F = var1.k();
   }

   protected AY(xr var1, N9 var2) {
      this(var2);
      if (var1 != null) {
         this.r = var1;
         var1.S(this);
      }
   }

   public String f() {
      long var1 = bb ^ 87034473087277L;
      String[] var10000 = e<"È">(-6986207035386071581L, var1);
      String var4 = this.g;
      String[] var3 = var10000;

      try {
         if (var3 != null) {
            return var4;
         }

         if (var4 != null) {
            return var4;
         }
      } catch (Pl var5) {
         throw e<"È">(var5, -6986128976982205308L, var1);
      }

      var4 = Arrays.toString(this.F);
      this.g = var4;
      return var4;
   }

   public List<AY> H() {
      return List.of();
   }

   public List<Er> R() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AY.bb J
      // 03: ldc2_w 41586048368958
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -6980742916612000272
      // 0b: lload 1
      // 0c: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokevirtual a/AY.H ()Ljava/util/List;
      // 15: astore 4
      // 17: astore 3
      // 18: aload 4
      // 1a: aload 3
      // 1b: ifnonnull 43
      // 1e: invokeinterface java/util/List.isEmpty ()Z 1
      // 23: ifeq 46
      // 26: goto 33
      // 29: ldc2_w -6980823172948452201
      // 2c: lload 1
      // 2d: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: invokestatic java/util/List.of ()Ljava/util/List;
      // 36: goto 43
      // 39: ldc2_w -6980823172948452201
      // 3c: lload 1
      // 3d: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: goto 53
      // 46: new a/Er
      // 49: dup
      // 4a: aconst_null
      // 4b: aload 4
      // 4d: invokespecial a/Er.<init> ([ILjava/util/List;)V
      // 50: invokestatic java/util/List.of (Ljava/lang/Object;)Ljava/util/List;
      // 53: areturn
      // try (11 -> 16): 17 a/Pl
      // try (14 -> 22): 23 a/Pl
   }

   public <T extends AY> T Z(Runnable var1) {
      this.y.add(var1);
      return (T)this;
   }

   public <T extends AY> T J(Runnable var1) {
      this.f.add(var1);
      return (T)this;
   }

   public <T extends AY> T P(Supplier<Boolean> var1) {
      long var2 = bb ^ 27001210789949L;
      String[] var4 = e<"È">(9087232782349079795L, var2);

      AY var10000;
      Supplier var10001;
      label22: {
         label21: {
            try {
               var10000 = this;
               var10001 = var1;
               if (var4 != null) {
                  break label22;
               }

               if (var1 != null) {
                  break label21;
               }
            } catch (Pl var5) {
               throw e<"È">(var5, 9087172316145679764L, var2);
            }

            var10001 = () -> true;
            break label22;
         }

         var10001 = var1;
      }

      var10000.l = var10001;
      return (T)this;
   }

   public <T extends AY> T W() {
      long var1 = bb ^ 98842626222711L;
      this.u = (boolean)((int)fb);
      return (T)this;
   }

   public <T extends AY> T y(De var1) {
      this.b = var1;
      return (T)this;
   }

   public <T extends AY> T B(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AY.bb J
      // 03: ldc2_w 96657298672826
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 5952379334836861044
      // 0b: lload 2
      // 0c: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 4
      // 16: ifnonnull 43
      // 19: getfield a/AY.r La/xr;
      // 1c: ifnull 42
      // 1f: goto 2c
      // 22: ldc2_w 5952439796725993747
      // 25: lload 2
      // 26: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: aload 0
      // 2d: getfield a/AY.r La/xr;
      // 30: aload 0
      // 31: iload 1
      // 32: invokevirtual a/xr.F (La/AY;I)V
      // 35: goto 42
      // 38: ldc2_w 5952439796725993747
      // 3b: lload 2
      // 3c: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 0
      // 43: areturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 23): 24 a/Pl
   }

   public <T extends AY> T R(AY param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AY.bb J
      // 03: ldc2_w 77947292270763
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 96463180076769
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 6812266713108362341
      // 14: lload 2
      // 15: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 6
      // 1c: aload 0
      // 1d: aload 6
      // 1f: ifnonnull 62
      // 22: lload 4
      // 24: aload 1
      // 25: bipush 2
      // 26: anewarray 4
      // 29: dup_x1
      // 2a: swap
      // 2b: bipush 1
      // 2c: swap
      // 2d: aastore
      // 2e: dup_x2
      // 2f: dup_x2
      // 30: pop
      // 31: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 34: bipush 0
      // 35: swap
      // 36: aastore
      // 37: invokevirtual a/AY.g ([Ljava/lang/Object;)Z
      // 3a: ifeq 61
      // 3d: goto 4a
      // 40: ldc2_w 6812329376136912130
      // 43: lload 2
      // 44: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: aload 0
      // 4b: getfield a/AY.r La/xr;
      // 4e: aload 0
      // 4f: aload 1
      // 50: bipush 0
      // 51: invokevirtual a/xr.G (La/AY;La/AY;Z)V
      // 54: goto 61
      // 57: ldc2_w 6812329376136912130
      // 5a: lload 2
      // 5b: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: aload 0
      // 62: areturn
      // try (14 -> 35): 36 a/Pl
      // try (17 -> 46): 47 a/Pl
   }

   public <T extends AY> T L(AY param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AY.bb J
      // 03: ldc2_w 85055728145458
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 101174485811832
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -3885757910477299460
      // 14: lload 2
      // 15: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 6
      // 1c: aload 0
      // 1d: aload 6
      // 1f: ifnonnull 62
      // 22: lload 4
      // 24: aload 1
      // 25: bipush 2
      // 26: anewarray 4
      // 29: dup_x1
      // 2a: swap
      // 2b: bipush 1
      // 2c: swap
      // 2d: aastore
      // 2e: dup_x2
      // 2f: dup_x2
      // 30: pop
      // 31: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 34: bipush 0
      // 35: swap
      // 36: aastore
      // 37: invokevirtual a/AY.g ([Ljava/lang/Object;)Z
      // 3a: ifeq 61
      // 3d: goto 4a
      // 40: ldc2_w -3885679837124900453
      // 43: lload 2
      // 44: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: aload 0
      // 4b: getfield a/AY.r La/xr;
      // 4e: aload 0
      // 4f: aload 1
      // 50: bipush 1
      // 51: invokevirtual a/xr.G (La/AY;La/AY;Z)V
      // 54: goto 61
      // 57: ldc2_w -3885679837124900453
      // 5a: lload 2
      // 5b: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: aload 0
      // 62: areturn
      // try (14 -> 35): 36 a/Pl
      // try (17 -> 46): 47 a/Pl
   }

   public final CJQ u() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AY.bb J
      // 03: ldc2_w 116069801751061
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: invokevirtual a/AY.j ()La/CJQ;
      // 0c: astore 3
      // 0d: aload 0
      // 0e: getfield a/AY.W La/yx;
      // 11: invokevirtual a/yx.y ()La/CJG;
      // 14: astore 4
      // 16: aload 4
      // 18: ifnonnull 3b
      // 1b: aload 0
      // 1c: getfield a/AY.u Z
      // 1f: ifne 3b
      // 22: goto 2f
      // 25: ldc2_w -1426394177935052868
      // 28: lload 1
      // 29: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: aload 3
      // 30: areturn
      // 31: ldc2_w -1426394177935052868
      // 34: lload 1
      // 35: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: new a/C0E
      // 3e: dup
      // 3f: invokespecial a/C0E.<init> ()V
      // 42: astore 5
      // 44: aload 3
      // 45: ifnull 68
      // 48: aload 5
      // 4a: sipush 14442
      // 4d: ldc2_w 5868168809860418608
      // 50: lload 1
      // 51: lxor
      // 52: invokedynamic t (IJ)Ljava/lang/String; bsm=a/AY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: aload 3
      // 58: invokevirtual a/C0E.w (Ljava/lang/String;La/CJQ;)V
      // 5b: goto 68
      // 5e: ldc2_w -1426394177935052868
      // 61: lload 1
      // 62: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: aload 4
      // 6a: ifnull 8e
      // 6d: aload 5
      // 6f: sipush 21345
      // 72: ldc2_w 6955231028682434365
      // 75: lload 1
      // 76: lxor
      // 77: invokedynamic t (IJ)Ljava/lang/String; bsm=a/AY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: aload 4
      // 7e: invokevirtual a/C0E.w (Ljava/lang/String;La/CJQ;)V
      // 81: goto 8e
      // 84: ldc2_w -1426394177935052868
      // 87: lload 1
      // 88: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: aload 0
      // 8f: getfield a/AY.u Z
      // 92: ifeq b8
      // 95: aload 5
      // 97: sipush 18828
      // 9a: ldc2_w 925897275765210583
      // 9d: lload 1
      // 9e: lxor
      // 9f: invokedynamic t (IJ)Ljava/lang/String; bsm=a/AY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: bipush 1
      // a5: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // a8: invokevirtual a/C0E.z (Ljava/lang/String;Ljava/lang/Boolean;)V
      // ab: goto b8
      // ae: ldc2_w -1426394177935052868
      // b1: lload 1
      // b2: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: athrow
      // b8: aload 5
      // ba: areturn
      // try (11 -> 16): 17 a/Pl
      // try (13 -> 23): 23 a/Pl
      // try (31 -> 41): 42 a/Pl
      // try (46 -> 56): 57 a/Pl
      // try (61 -> 73): 74 a/Pl
   }

   public final void f(CJQ param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/AY.bb J
      // 003: ldc2_w 79975512677801
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 101514845013994
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w -8968911907114817177
      // 014: lload 2
      // 015: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: astore 6
      // 01c: aload 0
      // 01d: aload 6
      // 01f: ifnonnull 113
      // 022: getfield a/AY.W La/yx;
      // 025: invokevirtual a/yx.O ()V
      // 028: aload 1
      // 029: invokevirtual a/CJQ.p ()Z
      // 02c: ifeq 112
      // 02f: goto 03c
      // 032: ldc2_w -8968831654064455680
      // 035: lload 2
      // 036: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: athrow
      // 03c: aload 1
      // 03d: aload 6
      // 03f: ifnonnull 087
      // 042: goto 04f
      // 045: ldc2_w -8968831654064455680
      // 048: lload 2
      // 049: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: invokevirtual a/CJQ.e ()La/C0E;
      // 052: lload 4
      // 054: bipush 2
      // 055: anewarray 4
      // 058: dup_x2
      // 059: dup_x2
      // 05a: pop
      // 05b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05e: bipush 1
      // 05f: swap
      // 060: aastore
      // 061: dup_x1
      // 062: swap
      // 063: bipush 0
      // 064: swap
      // 065: aastore
      // 066: invokestatic a/AY.Z ([Ljava/lang/Object;)Z
      // 069: ifeq 112
      // 06c: goto 079
      // 06f: ldc2_w -8968831654064455680
      // 072: lload 2
      // 073: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: aload 1
      // 07a: goto 087
      // 07d: ldc2_w -8968831654064455680
      // 080: lload 2
      // 081: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: athrow
      // 087: invokevirtual a/CJQ.e ()La/C0E;
      // 08a: astore 7
      // 08c: aload 7
      // 08e: aload 6
      // 090: ifnonnull 0db
      // 093: sipush 21345
      // 096: ldc2_w 6955194900571703425
      // 099: lload 2
      // 09a: lxor
      // 09b: invokedynamic t (IJ)Ljava/lang/String; bsm=a/AY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: invokevirtual a/C0E.M (Ljava/lang/String;)Z
      // 0a3: ifeq 0d9
      // 0a6: goto 0b3
      // 0a9: ldc2_w -8968831654064455680
      // 0ac: lload 2
      // 0ad: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: aload 0
      // 0b4: getfield a/AY.W La/yx;
      // 0b7: aload 7
      // 0b9: sipush 21345
      // 0bc: ldc2_w 6955194900571703425
      // 0bf: lload 2
      // 0c0: lxor
      // 0c1: invokedynamic t (IJ)Ljava/lang/String; bsm=a/AY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: invokevirtual a/C0E.k (Ljava/lang/String;)La/CJQ;
      // 0c9: invokevirtual a/yx.W (La/CJQ;)V
      // 0cc: goto 0d9
      // 0cf: ldc2_w -8968831654064455680
      // 0d2: lload 2
      // 0d3: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: athrow
      // 0d9: aload 7
      // 0db: sipush 14442
      // 0de: ldc2_w 5868134640053298060
      // 0e1: lload 2
      // 0e2: lxor
      // 0e3: invokedynamic t (IJ)Ljava/lang/String; bsm=a/AY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: invokevirtual a/C0E.M (Ljava/lang/String;)Z
      // 0eb: ifeq 111
      // 0ee: aload 0
      // 0ef: aload 7
      // 0f1: sipush 14442
      // 0f4: ldc2_w 5868134640053298060
      // 0f7: lload 2
      // 0f8: lxor
      // 0f9: invokedynamic t (IJ)Ljava/lang/String; bsm=a/AY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: invokevirtual a/C0E.k (Ljava/lang/String;)La/CJQ;
      // 101: invokevirtual a/AY.r (La/CJQ;)V
      // 104: goto 111
      // 107: ldc2_w -8968831654064455680
      // 10a: lload 2
      // 10b: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: athrow
      // 111: return
      // 112: aload 0
      // 113: aload 1
      // 114: invokevirtual a/AY.r (La/CJQ;)V
      // 117: return
      // try (14 -> 22): 23 a/Pl
      // try (17 -> 30): 31 a/Pl
      // try (27 -> 53): 54 a/Pl
      // try (35 -> 59): 60 a/Pl
      // try (66 -> 76): 77 a/Pl
      // try (69 -> 91): 92 a/Pl
      // try (97 -> 113): 114 a/Pl
   }

   protected abstract CJQ j();

   protected abstract void r(CJQ var1);

   protected void o(xr var1) {
      this.r = var1;

      for (AY var3 : this.H()) {
         var3.o(var1);
      }
   }

   protected final void y(Iterable<? extends AY> var1) {
      try {
         if (this.r == null) {
            return;
         }
      } catch (Pl var4) {
         throw d(var4);
      }

      for (AY var3 : var1) {
         var3.o(this.r);
      }
   }

   protected final void c() {
      long var1 = bb ^ 40378183626059L;
      long var3 = var1 ^ 128612389859967L;
      Fm.V(new Object[]{var3, this});
   }

   final void M(Object[] var1) {
      long var3 = (Long)var1[1];
      boolean var2 = (Boolean)var1[0];
      var3 = bb ^ var3;

      for (Runnable var6 : this.y) {
         if (var3 < -8557677880666339200L) {
            break;
         }

         var6.run();
         if (-4280240346114860597L > var3) {
            break;
         }
      }

      try {
         if (var2) {
            return;
         }
      } catch (Pl var7) {
         throw e<"È">(var7, 4287740316284237833L, var3);
      }

      for (Runnable var10 : this.f) {
         var10.run();
         if (0L > var3) {
            break;
         }
      }
   }

   private static boolean Z(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast a/C0E
      // 11: astore 1
      // 12: pop
      // 13: getstatic a/AY.bb J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: ldc2_w -2719885309620637522
      // 1c: lload 2
      // 1d: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 4
      // 24: aload 1
      // 25: sipush 21345
      // 28: ldc2_w 6955194387735974216
      // 2b: lload 2
      // 2c: lxor
      // 2d: invokedynamic t (IJ)Ljava/lang/String; bsm=a/AY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: invokevirtual a/C0E.M (Ljava/lang/String;)Z
      // 35: aload 4
      // 37: ifnonnull 7e
      // 3a: ifne 7d
      // 3d: goto 4a
      // 40: ldc2_w -2719805038299850295
      // 43: lload 2
      // 44: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: aload 1
      // 4b: sipush 18828
      // 4e: ldc2_w 925862584833510306
      // 51: lload 2
      // 52: lxor
      // 53: invokedynamic t (IJ)Ljava/lang/String; bsm=a/AY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: invokevirtual a/C0E.M (Ljava/lang/String;)Z
      // 5b: aload 4
      // 5d: ifnonnull 7e
      // 60: goto 6d
      // 63: ldc2_w -2719805038299850295
      // 66: lload 2
      // 67: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: ifeq 81
      // 70: goto 7d
      // 73: ldc2_w -2719805038299850295
      // 76: lload 2
      // 77: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: bipush 1
      // 7e: goto 82
      // 81: bipush 0
      // 82: ireturn
      // try (21 -> 31): 32 a/Pl
      // try (30 -> 45): 46 a/Pl
      // try (36 -> 51): 52 a/Pl
   }

   private boolean g(Object[] param1) {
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
      // 04: checkcast a/AY
      // 07: astore 2
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: getstatic a/AY.bb J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: ldc2_w -3006149415569376089
      // 1c: lload 3
      // 1d: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 5
      // 24: aload 2
      // 25: aload 5
      // 27: ifnonnull 3b
      // 2a: ifnull a3
      // 2d: goto 3a
      // 30: ldc2_w -3006071343307369024
      // 33: lload 3
      // 34: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 2
      // 3b: aload 5
      // 3d: lconst_0
      // 3e: lload 3
      // 3f: lcmp
      // 40: ifgt 67
      // 43: ifnonnull 65
      // 46: aload 0
      // 47: if_acmpeq a3
      // 4a: goto 57
      // 4d: ldc2_w -3006071343307369024
      // 50: lload 3
      // 51: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: aload 0
      // 58: goto 65
      // 5b: ldc2_w -3006071343307369024
      // 5e: lload 3
      // 5f: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: aload 5
      // 67: ifnonnull 8b
      // 6a: getfield a/AY.r La/xr;
      // 6d: ifnull a3
      // 70: goto 7d
      // 73: ldc2_w -3006071343307369024
      // 76: lload 3
      // 77: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: aload 0
      // 7e: goto 8b
      // 81: ldc2_w -3006071343307369024
      // 84: lload 3
      // 85: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: athrow
      // 8b: getfield a/AY.r La/xr;
      // 8e: aload 2
      // 8f: getfield a/AY.r La/xr;
      // 92: if_acmpne a3
      // 95: bipush 1
      // 96: goto a4
      // 99: ldc2_w -3006071343307369024
      // 9c: lload 3
      // 9d: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/AY.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: athrow
      // a3: bipush 0
      // a4: ireturn
      // try (21 -> 25): 26 a/Pl
      // try (31 -> 39): 40 a/Pl
      // try (37 -> 45): 46 a/Pl
      // try (50 -> 54): 55 a/Pl
      // try (52 -> 60): 61 a/Pl
      // try (65 -> 71): 71 a/Pl
   }

   @Generated
   public int[] q() {
      return this.F;
   }

   @Generated
   public xr U() {
      return this.r;
   }

   @Generated
   public De x() {
      return this.b;
   }

   @Generated
   public Supplier<Boolean> L() {
      return this.l;
   }

   @Generated
   public yx U() {
      return this.W;
   }

   public static void p(boolean var0) {
      X = var0;
   }

   public static boolean h() {
      return X;
   }

   public static boolean A() {
      boolean var0 = h();
      return !var0;
   }

   static {
      long var14 = bb ^ 77741596390533L;
      ab();
      e<"È">(false, 3073663869911207014L, var14);
      Cipher var5;
      Cipher var10000 = var5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var14 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var12 = new String[6];
      int var10 = 0;
      String var9 = "\u0014G\u009e\tS\u0088¨@tÄ&\u0082\u008d_Åý\u0018/\u0018©1Óð\u0084Ó-`á\u0096íû\u0093¶®R&'£=\nÂ\u0018_\u009b©¶zµ;\u008bñKèâ\u009fåC3Â\u0098Ø4ÓØÔ½\u0010\u000b3Ð\u0087+0W\u007fé«ÜJ;\u001aô©";
      int var11 = "\u0014G\u009e\tS\u0088¨@tÄ&\u0082\u008d_Åý\u0018/\u0018©1Óð\u0084Ó-`á\u0096íû\u0093¶®R&'£=\nÂ\u0018_\u009b©¶zµ;\u008bñKèâ\u009fåC3Â\u0098Ø4ÓØÔ½\u0010\u000b3Ð\u0087+0W\u007fé«ÜJ;\u001aô©"
         .length();
      char var8 = 16;
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var9.substring(++var17, var17 + var8);
         byte var10001 = -1;

         while (true) {
            byte[] var13 = var5.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = a(var13).intern();
            switch (var10001) {
               case 0:
                  var12[var10++] = var26;
                  if ((var17 += var8) >= var11) {
                     cb = var12;
                     db = new ConcurrentHashMap();
                     m = a<"t">(21721, 6518766649508259344L ^ var14);
                     L = a<"t">(5932, 9010946502780167649L ^ var14);
                     h = a<"t">(16188, 1656017655834938868L ^ var14);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 442642115290555591L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)(var2 >>> 56),
                           (byte)(var2 >>> 48),
                           (byte)(var2 >>> 40),
                           (byte)(var2 >>> 32),
                           (byte)(var2 >>> 24),
                           (byte)(var2 >>> 16),
                           (byte)(var2 >>> 8),
                           (byte)var2
                        }
                     );
                     long var30 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     var10001 = -1;
                     fb = var30;
                     return;
                  }

                  var8 = var9.charAt(var17);
                  break;
               default:
                  var12[var10++] = var26;
                  if ((var17 += var8) < var11) {
                     var8 = var9.charAt(var17);
                     continue label37;
                  }

                  var9 = "\u001aj¿¿lgüjÈ\u0080o\u001eéKzT\u0099a\u0098â\u0017\t4PòÃ0ÏU\u0098º\u0084 \u0095\u000bkÿ9h²,¹î¢D\u0002k`¡\u0086nÃÿéü\u0013\u008bwÃÿÍ¶\u0093\nE";
                  var11 = "\u001aj¿¿lgüjÈ\u0080o\u001eéKzT\u0099a\u0098â\u0017\t4PòÃ0ÏU\u0098º\u0084 \u0095\u000bkÿ9h²,¹î¢D\u0002k`¡\u0086nÃÿéü\u0013\u008bwÃÿÍ¶\u0093\nE"
                     .length();
                  var8 = ' ';
                  var17 = -1;
            }

            var18 = var9.substring(++var17, var17 + var8);
            var10001 = 0;
         }
      }
   }

   private static Pl d(Pl var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 6255;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = db.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])eb.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            eb.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/AY", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = cb[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = db.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String a(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/AY" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (jb[var4] != null) {
         return var4;
      }

      Object var5 = ib[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 49;
         case 1 -> 3;
         case 2 -> 9;
         case 3 -> 52;
         case 4 -> 45;
         case 5 -> 29;
         case 6 -> 25;
         case 7 -> 24;
         case 8 -> 51;
         case 9 -> 8;
         case 10 -> 6;
         case 11 -> 34;
         case 12 -> 10;
         case 13 -> 0;
         case 14 -> 1;
         case 15 -> 53;
         case 16 -> 30;
         case 17 -> 23;
         case 18 -> 5;
         case 19 -> 38;
         case 20 -> 62;
         case 21 -> 26;
         case 22 -> 60;
         case 23 -> 15;
         case 24 -> 63;
         case 25 -> 44;
         case 26 -> 12;
         case 27 -> 57;
         case 28 -> 39;
         case 29 -> 61;
         case 30 -> 41;
         case 31 -> 36;
         case 32 -> 59;
         case 33 -> 31;
         case 34 -> 27;
         case 35 -> 7;
         case 36 -> 54;
         case 37 -> 28;
         case 38 -> 11;
         case 39 -> 16;
         case 40 -> 47;
         case 41 -> 48;
         case 42 -> 18;
         case 43 -> 56;
         case 44 -> 33;
         case 45 -> 55;
         case 46 -> 22;
         case 47 -> 35;
         case 48 -> 14;
         case 49 -> 42;
         case 50 -> 50;
         case 51 -> 21;
         case 52 -> 58;
         case 53 -> 17;
         case 54 -> 13;
         case 55 -> 43;
         case 56 -> 32;
         case 57 -> 4;
         case 58 -> 2;
         case 59 -> 37;
         case 60 -> 20;
         case 61 -> 46;
         case 62 -> 40;
         default -> 19;
      };
      int[] var7 = new int[6];

      for (int var8 = 0; var8 < 6; var8++) {
         int var9 = 7 * (5 - var8);
         int var10 = (int)(var0 >>> var9 & 127L);
         var10 -= var6;
         if (var10 < 0) {
            var10 += 128;
         }

         var7[var8] = var10;
      }

      char[] var13 = ((String)var5).toCharArray();

      for (int var14 = 0; var14 < var13.length; var14++) {
         int var16 = var7[var14 % var7.length];
         if (var16 == 0) {
            break;
         }

         var13[var14] = (char)(var13[var14] ^ var16);
      }

      jb[var4] = new String(var13);
      return var4;
   }

   private static void ab() {
      ib[0] = "%\u0015<l";
      ib[1] = "\t:0u\u0019y|\u001a;z\b6\u0001\u0002(}\u0001\u007fi";
      ib[2] = "t?}H";
      ib[3] = "<%E ";
      ib[4] = boolean.class;
      jb[4] = "java/lang/Boolean";
      ib[5] = void.class;
      jb[5] = "java/lang/Void";
      ib[6] = "6R\u0002<oE=]\u0013s\u000eK6V\u0017)";
      ib[7] = "P0G\u0001\u0007K\u0012sSS7BivJ\u0015\u000b\u0005\u00177VT]:R*\f\u001cQ\u0001\u001b\"K\u001d7";
      ib[8] = "*#fgG8{7pV[H,w72G6. y$ ";
      ib[9] = "\u001fm\tms7].\u001d?C*&+\u001dpz\"YvIk2F\u001ct\b9'9A \u0013qC";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = ib[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(jb[var4], false, AY.class.getClassLoader());
            ib[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = b(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = ib[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = jb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            ib[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  ib[var4] = new SimpleImmutableEntry<>(var13, var8);
                  return var13;
               }
            }
         }

         if (var12.getName().equals("java.lang.Object")) {
            StringBuffer var19 = new StringBuffer();
            var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
            throw new RuntimeException(var19.toString());
         }

         var12 = var12.getSuperclass();
         if (var12 == null) {
            var12 = b(469991037856187L, 0L);
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = b(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = ib[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = jb[var4];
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
            ib[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(469991037856187L, 0L);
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
                  ib[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(469991037856187L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 252 && var8 != 225 && var8 != 'e' && var8 != 236) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)ib[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'G') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 200) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)ib[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 252) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 225) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'e') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments(var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/AY" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
