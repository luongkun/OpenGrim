package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;

public enum C0b {
   private static final long a = odd.zp(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   public static od x(pD var0) {
      long var1 = a ^ 132270247482061L;
      String var10000 = a<"Q">(-6412195267794752369L, var1);
      double var4 = var0.properties().Hs();
      String var3 = var10000;

      label58: {
         label47: {
            try {
               var11 = var0 instanceof sz;
               if (var3 != null) {
                  break label47;
               }

               if (var11 != 0) {
                  break label58;
               }
            } catch (IllegalArgumentException var10) {
               throw a<"Q">(var10, -6412080099238938696L, var1);
            }

            double var14;
            var11 = (byte)((var14 = var4 - 1.0) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1));
         }

         try {
            if (var11 >= 0) {
               return od.T;
            }
         } catch (IllegalArgumentException var9) {
            throw a<"Q">(var9, -6412080099238938696L, var1);
         }

         return new od(1.0, 1.0, 1.0, i(var0));
      }

      sz var6 = (sz)var0;
      od var7 = var6.j();

      try {
         if (var4 >= 1.0) {
            return var7;
         }
      } catch (IllegalArgumentException var8) {
         throw a<"Q">(var8, -6412080099238938696L, var1);
      }

      return new od(C(new Object[]{var7.iR()}), C(new Object[]{var7.iT()}), C(new Object[]{var7.ii()}), i(var0));
   }

   public static double i(pD param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C0b.a J
      // 03: ldc2_w 111927995542418
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2187715741704295888
      // 0b: lload 1
      // 0c: invokedynamic Q (JJ)Ljava/lang/String; bsm=a/C0b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokeinterface a/pD.properties ()La/m; 1
      // 17: invokevirtual a/m.Hs ()D
      // 1a: dstore 4
      // 1c: astore 3
      // 1d: aload 0
      // 1e: instanceof a/sz
      // 21: aload 3
      // 22: ifnonnull 9e
      // 25: ifeq 89
      // 28: goto 35
      // 2b: ldc2_w 2187811121035300583
      // 2e: lload 1
      // 2f: invokedynamic Q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 0
      // 36: checkcast a/sz
      // 39: astore 6
      // 3b: aload 6
      // 3d: invokeinterface a/sz.j ()La/od; 1
      // 42: invokevirtual a/od.iW ()D
      // 45: dstore 7
      // 47: dload 4
      // 49: aload 3
      // 4a: ifnonnull 78
      // 4d: dconst_1
      // 4e: dcmpl
      // 4f: iflt 6e
      // 52: goto 5f
      // 55: ldc2_w 2187811121035300583
      // 58: lload 1
      // 59: invokedynamic Q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: dload 7
      // 61: goto 88
      // 64: ldc2_w 2187811121035300583
      // 67: lload 1
      // 68: invokedynamic Q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: dload 7
      // 70: dload 4
      // 72: dconst_0
      // 73: dconst_1
      // 74: invokestatic java/lang/Math.clamp (DDD)D
      // 77: dmul
      // 78: bipush 1
      // 79: anewarray 84
      // 7c: dup_x2
      // 7d: dup_x2
      // 7e: pop
      // 7f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 82: bipush 0
      // 83: swap
      // 84: aastore
      // 85: invokestatic a/C0b.C ([Ljava/lang/Object;)D
      // 88: dreturn
      // 89: dload 4
      // 8b: aload 3
      // 8c: ifnonnull b3
      // 8f: dconst_1
      // 90: dcmpl
      // 91: goto 9e
      // 94: ldc2_w 2187811121035300583
      // 97: lload 1
      // 98: invokedynamic Q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: athrow
      // 9e: iflt af
      // a1: dconst_1
      // a2: goto b8
      // a5: ldc2_w 2187811121035300583
      // a8: lload 1
      // a9: invokedynamic Q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: athrow
      // af: dload 4
      // b1: d2f
      // b2: f2d
      // b3: dconst_0
      // b4: dconst_1
      // b5: invokestatic java/lang/Math.clamp (DDD)D
      // b8: dreturn
      // try (12 -> 17): 18 java/lang/IllegalArgumentException
      // try (29 -> 35): 36 java/lang/IllegalArgumentException
      // try (32 -> 42): 42 java/lang/IllegalArgumentException
      // try (63 -> 68): 69 java/lang/IllegalArgumentException
      // try (73 -> 76): 76 java/lang/IllegalArgumentException
   }

   public static int t(pD param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C0b.a J
      // 03: ldc2_w 7940627634044
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2500114708668918078
      // 0b: lload 1
      // 0c: invokedynamic Q (JJ)Ljava/lang/String; bsm=a/C0b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: instanceof a/sz
      // 16: aload 3
      // 17: ifnonnull 4b
      // 1a: ifeq 34
      // 1d: goto 2a
      // 20: ldc2_w 2500281105414189577
      // 23: lload 1
      // 24: invokedynamic Q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: checkcast a/sz
      // 2e: astore 4
      // 30: aload 3
      // 31: ifnull 4c
      // 34: dconst_1
      // 35: dconst_1
      // 36: dconst_1
      // 37: aload 0
      // 38: invokestatic a/C0b.i (La/pD;)D
      // 3b: invokestatic a/od.C (DDDD)I
      // 3e: goto 4b
      // 41: ldc2_w 2500281105414189577
      // 44: lload 1
      // 45: invokedynamic Q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: ireturn
      // 4c: aload 4
      // 4e: invokeinterface a/sz.j ()La/od; 1
      // 53: astore 5
      // 55: aload 0
      // 56: invokeinterface a/pD.properties ()La/m; 1
      // 5b: invokevirtual a/m.Hs ()D
      // 5e: aload 3
      // 5f: ifnonnull 99
      // 62: dconst_1
      // 63: dcmpl
      // 64: iflt 84
      // 67: goto 74
      // 6a: ldc2_w 2500281105414189577
      // 6d: lload 1
      // 6e: invokedynamic Q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: aload 5
      // 76: invokevirtual a/od.m ()I
      // 79: ireturn
      // 7a: ldc2_w 2500281105414189577
      // 7d: lload 1
      // 7e: invokedynamic Q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: aload 5
      // 86: invokevirtual a/od.iR ()D
      // 89: bipush 1
      // 8a: anewarray 84
      // 8d: dup_x2
      // 8e: dup_x2
      // 8f: pop
      // 90: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 93: bipush 0
      // 94: swap
      // 95: aastore
      // 96: invokestatic a/C0b.C ([Ljava/lang/Object;)D
      // 99: aload 5
      // 9b: invokevirtual a/od.iT ()D
      // 9e: bipush 1
      // 9f: anewarray 84
      // a2: dup_x2
      // a3: dup_x2
      // a4: pop
      // a5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a8: bipush 0
      // a9: swap
      // aa: aastore
      // ab: invokestatic a/C0b.C ([Ljava/lang/Object;)D
      // ae: aload 5
      // b0: invokevirtual a/od.ii ()D
      // b3: bipush 1
      // b4: anewarray 84
      // b7: dup_x2
      // b8: dup_x2
      // b9: pop
      // ba: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // bd: bipush 0
      // be: swap
      // bf: aastore
      // c0: invokestatic a/C0b.C ([Ljava/lang/Object;)D
      // c3: aload 0
      // c4: invokestatic a/C0b.i (La/pD;)D
      // c7: invokestatic a/od.C (DDDD)I
      // ca: ireturn
      // try (8 -> 13): 14 java/lang/IllegalArgumentException
      // try (21 -> 29): 30 java/lang/IllegalArgumentException
      // try (38 -> 46): 47 java/lang/IllegalArgumentException
      // try (43 -> 54): 54 java/lang/IllegalArgumentException
   }

   public static od k(pD param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C0b.a J
      // 03: ldc2_w 27194401817197
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 118219376023935
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w 4009099322335673391
      // 13: lload 1
      // 14: invokedynamic Q (JJ)Ljava/lang/String; bsm=a/C0b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: astore 5
      // 1b: aload 0
      // 1c: aload 5
      // 1e: ifnonnull 42
      // 21: instanceof a/sz
      // 24: ifeq 4c
      // 27: goto 34
      // 2a: ldc2_w 4009285486671980312
      // 2d: lload 1
      // 2e: invokedynamic Q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aload 0
      // 35: goto 42
      // 38: ldc2_w 4009285486671980312
      // 3b: lload 1
      // 3c: invokedynamic Q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: checkcast a/sz
      // 45: astore 6
      // 47: aload 5
      // 49: ifnull 69
      // 4c: new java/lang/IllegalArgumentException
      // 4f: dup
      // 50: aload 0
      // 51: invokeinterface a/pD.getClass ()Ljava/lang/Class; 1
      // 56: invokevirtual java/lang/Class.getSimpleName ()Ljava/lang/String;
      // 59: pop
      // 5a: aconst_null
      // 5b: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 5e: athrow
      // 5f: ldc2_w 4009285486671980312
      // 62: lload 1
      // 63: invokedynamic Q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: aload 0
      // 6a: aload 5
      // 6c: ifnonnull ab
      // 6f: invokeinterface a/pD.properties ()La/m; 1
      // 74: invokevirtual a/m.Ci ()La/KO;
      // 77: getstatic a/KO.O La/KO;
      // 7a: if_acmpeq aa
      // 7d: goto 8a
      // 80: ldc2_w 4009285486671980312
      // 83: lload 1
      // 84: invokedynamic Q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: new java/lang/IllegalArgumentException
      // 8d: dup
      // 8e: aload 0
      // 8f: invokeinterface a/pD.properties ()La/m; 1
      // 94: invokevirtual a/m.Ci ()La/KO;
      // 97: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 9a: pop
      // 9b: aconst_null
      // 9c: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 9f: athrow
      // a0: ldc2_w 4009285486671980312
      // a3: lload 1
      // a4: invokedynamic Q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: athrow
      // aa: aload 0
      // ab: aload 6
      // ad: invokeinterface a/sz.j ()La/od; 1
      // b2: lload 3
      // b3: dup2_x1
      // b4: pop2
      // b5: bipush 3
      // b6: anewarray 84
      // b9: dup_x1
      // ba: swap
      // bb: bipush 2
      // bc: swap
      // bd: aastore
      // be: dup_x2
      // bf: dup_x2
      // c0: pop
      // c1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c4: bipush 1
      // c5: swap
      // c6: aastore
      // c7: dup_x1
      // c8: swap
      // c9: bipush 0
      // ca: swap
      // cb: aastore
      // cc: invokestatic a/C0b.e ([Ljava/lang/Object;)La/od;
      // cf: areturn
      // try (14 -> 19): 20 java/lang/IllegalArgumentException
      // try (17 -> 25): 26 java/lang/IllegalArgumentException
      // try (32 -> 43): 43 java/lang/IllegalArgumentException
      // try (47 -> 54): 55 java/lang/IllegalArgumentException
      // try (50 -> 69): 69 java/lang/IllegalArgumentException
   }

   public static od S(pD param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C0b.a J
      // 03: ldc2_w 745243784352
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 127075813781426
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w -9120292265514300702
      // 13: lload 1
      // 14: invokedynamic Q (JJ)Ljava/lang/String; bsm=a/C0b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: aload 0
      // 1a: aconst_null
      // 1b: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 1e: checkcast a/pD
      // 21: dup
      // 22: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 25: pop
      // 26: astore 7
      // 28: astore 5
      // 2a: bipush 0
      // 2b: istore 8
      // 2d: aload 7
      // 2f: aload 5
      // 31: ifnonnull 6d
      // 34: iload 8
      // 36: invokedynamic typeSwitch (La/pD;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ a/sz, a/MU ]
      // 3b: lookupswitch 91 2 0 35 1 65
      // 54: ldc2_w -9120123504352374315
      // 57: lload 1
      // 58: invokedynamic Q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: aload 7
      // 60: goto 6d
      // 63: ldc2_w -9120123504352374315
      // 66: lload 1
      // 67: invokedynamic Q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: checkcast a/sz
      // 70: astore 9
      // 72: aload 9
      // 74: invokeinterface a/sz.j ()La/od; 1
      // 79: goto a9
      // 7c: aload 7
      // 7e: checkcast a/MU
      // 81: astore 10
      // 83: aload 10
      // 85: invokevirtual a/MU.m_ ()Ljava/util/List;
      // 88: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // 8d: checkcast a/b5
      // 90: invokevirtual a/b5.Zy ()La/od;
      // 93: goto a9
      // 96: new java/lang/IllegalArgumentException
      // 99: dup
      // 9a: aload 0
      // 9b: invokeinterface a/pD.getClass ()Ljava/lang/Class; 1
      // a0: invokevirtual java/lang/Class.getSimpleName ()Ljava/lang/String;
      // a3: pop
      // a4: aconst_null
      // a5: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // a8: athrow
      // a9: astore 6
      // ab: aload 0
      // ac: lload 3
      // ad: aload 6
      // af: bipush 3
      // b0: anewarray 84
      // b3: dup_x1
      // b4: swap
      // b5: bipush 2
      // b6: swap
      // b7: aastore
      // b8: dup_x2
      // b9: dup_x2
      // ba: pop
      // bb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // be: bipush 1
      // bf: swap
      // c0: aastore
      // c1: dup_x1
      // c2: swap
      // c3: bipush 0
      // c4: swap
      // c5: aastore
      // c6: invokestatic a/C0b.e ([Ljava/lang/Object;)La/od;
      // c9: areturn
      // try (24 -> 30): 30 java/lang/IllegalArgumentException
      // try (27 -> 35): 36 java/lang/IllegalArgumentException
   }

   public static od f(pD param0, double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/C0b.a J
      // 003: ldc2_w 53905193534812
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 72809907314254
      // 00d: lxor
      // 00e: lstore 5
      // 010: pop2
      // 011: ldc2_w -5723504296137114850
      // 014: lload 3
      // 015: invokedynamic Q (JJ)Ljava/lang/String; bsm=a/C0b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: astore 7
      // 01c: aload 0
      // 01d: aload 7
      // 01f: ifnonnull 04e
      // 022: instanceof a/MU
      // 025: ifeq 040
      // 028: goto 035
      // 02b: ldc2_w -5723232535350681559
      // 02e: lload 3
      // 02f: invokedynamic Q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: athrow
      // 035: aload 0
      // 036: checkcast a/MU
      // 039: astore 8
      // 03b: aload 7
      // 03d: ifnull 052
      // 040: aload 0
      // 041: goto 04e
      // 044: ldc2_w -5723232535350681559
      // 047: lload 3
      // 048: invokedynamic Q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: athrow
      // 04e: invokestatic a/C0b.k (La/pD;)La/od;
      // 051: areturn
      // 052: dload 1
      // 053: dconst_0
      // 054: dconst_1
      // 055: invokestatic java/lang/Math.clamp (DDD)D
      // 058: dstore 9
      // 05a: aload 8
      // 05c: invokevirtual a/MU.m_ ()Ljava/util/List;
      // 05f: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // 064: checkcast a/b5
      // 067: astore 11
      // 069: aload 8
      // 06b: invokevirtual a/MU.m_ ()Ljava/util/List;
      // 06e: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 073: astore 12
      // 075: aload 12
      // 077: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 07c: ifeq 138
      // 07f: aload 12
      // 081: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 086: checkcast a/b5
      // 089: astore 13
      // 08b: aload 7
      // 08d: ifnonnull 133
      // 090: aload 13
      // 092: invokevirtual a/b5.VP ()D
      // 095: dload 9
      // 097: dcmpl
      // 098: iflt 12f
      // 09b: goto 0a8
      // 09e: ldc2_w -5723232535350681559
      // 0a1: lload 3
      // 0a2: invokedynamic Q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: aload 13
      // 0aa: invokevirtual a/b5.VP ()D
      // 0ad: aload 11
      // 0af: invokevirtual a/b5.VP ()D
      // 0b2: dsub
      // 0b3: dstore 14
      // 0b5: dload 14
      // 0b7: aload 7
      // 0b9: ifnonnull 0e4
      // 0bc: dconst_0
      // 0bd: dcmpg
      // 0be: ifgt 0dc
      // 0c1: goto 0ce
      // 0c4: ldc2_w -5723232535350681559
      // 0c7: lload 3
      // 0c8: invokedynamic Q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: athrow
      // 0ce: dconst_0
      // 0cf: goto 0e7
      // 0d2: ldc2_w -5723232535350681559
      // 0d5: lload 3
      // 0d6: invokedynamic Q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: dload 9
      // 0de: aload 11
      // 0e0: invokevirtual a/b5.VP ()D
      // 0e3: dsub
      // 0e4: dload 14
      // 0e6: ddiv
      // 0e7: dstore 16
      // 0e9: aload 0
      // 0ea: aload 11
      // 0ec: invokevirtual a/b5.Zy ()La/od;
      // 0ef: aload 13
      // 0f1: invokevirtual a/b5.Zy ()La/od;
      // 0f4: dload 16
      // 0f6: bipush 3
      // 0f7: anewarray 84
      // 0fa: dup_x2
      // 0fb: dup_x2
      // 0fc: pop
      // 0fd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 100: bipush 2
      // 101: swap
      // 102: aastore
      // 103: dup_x1
      // 104: swap
      // 105: bipush 1
      // 106: swap
      // 107: aastore
      // 108: dup_x1
      // 109: swap
      // 10a: bipush 0
      // 10b: swap
      // 10c: aastore
      // 10d: invokestatic a/C0b.O ([Ljava/lang/Object;)La/od;
      // 110: lload 5
      // 112: dup2_x1
      // 113: pop2
      // 114: bipush 3
      // 115: anewarray 84
      // 118: dup_x1
      // 119: swap
      // 11a: bipush 2
      // 11b: swap
      // 11c: aastore
      // 11d: dup_x2
      // 11e: dup_x2
      // 11f: pop
      // 120: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 123: bipush 1
      // 124: swap
      // 125: aastore
      // 126: dup_x1
      // 127: swap
      // 128: bipush 0
      // 129: swap
      // 12a: aastore
      // 12b: invokestatic a/C0b.e ([Ljava/lang/Object;)La/od;
      // 12e: areturn
      // 12f: aload 13
      // 131: astore 11
      // 133: aload 7
      // 135: ifnull 075
      // 138: aload 0
      // 139: aload 8
      // 13b: invokevirtual a/MU.m_ ()Ljava/util/List;
      // 13e: invokeinterface java/util/List.getLast ()Ljava/lang/Object; 1
      // 143: checkcast a/b5
      // 146: invokevirtual a/b5.Zy ()La/od;
      // 149: lload 5
      // 14b: dup2_x1
      // 14c: pop2
      // 14d: bipush 3
      // 14e: anewarray 84
      // 151: dup_x1
      // 152: swap
      // 153: bipush 2
      // 154: swap
      // 155: aastore
      // 156: dup_x2
      // 157: dup_x2
      // 158: pop
      // 159: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 15c: bipush 1
      // 15d: swap
      // 15e: aastore
      // 15f: dup_x1
      // 160: swap
      // 161: bipush 0
      // 162: swap
      // 163: aastore
      // 164: invokestatic a/C0b.e ([Ljava/lang/Object;)La/od;
      // 167: areturn
      // try (14 -> 19): 20 java/lang/IllegalArgumentException
      // try (27 -> 30): 31 java/lang/IllegalArgumentException
      // try (58 -> 65): 66 java/lang/IllegalArgumentException
      // try (76 -> 82): 83 java/lang/IllegalArgumentException
      // try (79 -> 89): 89 java/lang/IllegalArgumentException
   }

   private static od O(Object[] var0) {
      od var4 = (od)var0[0];
      double var1 = (Double)var0[2];
      od var3 = (od)var0[1];
      return new od(
         var4.iR() + (var3.iR() - var4.iR()) * var1,
         var4.iT() + (var3.iT() - var4.iT()) * var1,
         var4.ii() + (var3.ii() - var4.ii()) * var1,
         var4.iW() + (var3.iW() - var4.iW()) * var1
      );
   }

   private static od e(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast a/pD
      // 07: astore 3
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 1
      // 12: dup
      // 13: bipush 2
      // 14: aaload
      // 15: checkcast a/od
      // 18: astore 4
      // 1a: pop
      // 1b: getstatic a/C0b.a J
      // 1e: lload 1
      // 1f: lxor
      // 20: lstore 1
      // 21: ldc2_w -2660774795693043553
      // 24: lload 1
      // 25: invokedynamic Q (JJ)Ljava/lang/String; bsm=a/C0b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: astore 5
      // 2c: aload 3
      // 2d: aload 5
      // 2f: ifnonnull 5c
      // 32: invokeinterface a/pD.properties ()La/m; 1
      // 37: invokevirtual a/m.fJ ()Z
      // 3a: ifne 5b
      // 3d: goto 4a
      // 40: ldc2_w -2660503591008957528
      // 43: lload 1
      // 44: invokedynamic Q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: aload 4
      // 4c: dconst_0
      // 4d: invokevirtual a/od.m (D)La/od;
      // 50: areturn
      // 51: ldc2_w -2660503591008957528
      // 54: lload 1
      // 55: invokedynamic Q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: aload 3
      // 5c: invokeinterface a/pD.properties ()La/m; 1
      // 61: invokevirtual a/m.Hs ()D
      // 64: dstore 6
      // 66: dload 6
      // 68: dconst_1
      // 69: dcmpl
      // 6a: ifne 7c
      // 6d: aload 4
      // 6f: goto 85
      // 72: ldc2_w -2660503591008957528
      // 75: lload 1
      // 76: invokedynamic Q (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/C0b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: aload 4
      // 7e: dload 6
      // 80: d2f
      // 81: f2d
      // 82: invokevirtual a/od.k (D)La/od;
      // 85: areturn
      // try (26 -> 32): 33 java/lang/IllegalArgumentException
      // try (29 -> 41): 41 java/lang/IllegalArgumentException
      // try (49 -> 55): 55 java/lang/IllegalArgumentException
   }

   private static double C(Object[] var0) {
      double var1 = (Double)var0[0];
      return Math.clamp((float)(var1 * 255.0), 0.0F, 255.0F) / 255.0;
   }

   static {
      a();
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 28;
         case 1 -> 33;
         case 2 -> 10;
         case 3 -> 42;
         case 4 -> 47;
         case 5 -> 27;
         case 6 -> 23;
         case 7 -> 45;
         case 8 -> 4;
         case 9 -> 3;
         case 10 -> 6;
         case 11 -> 8;
         case 12 -> 20;
         case 13 -> 43;
         case 14 -> 63;
         case 15 -> 39;
         case 16 -> 25;
         case 17 -> 1;
         case 18 -> 36;
         case 19 -> 15;
         case 20 -> 16;
         case 21 -> 18;
         case 22 -> 7;
         case 23 -> 31;
         case 24 -> 2;
         case 25 -> 62;
         case 26 -> 44;
         case 27 -> 54;
         case 28 -> 29;
         case 29 -> 41;
         case 30 -> 55;
         case 31 -> 58;
         case 32 -> 9;
         case 33 -> 26;
         case 34 -> 50;
         case 35 -> 57;
         case 36 -> 5;
         case 37 -> 51;
         case 38 -> 49;
         case 39 -> 60;
         case 40 -> 38;
         case 41 -> 52;
         case 42 -> 46;
         case 43 -> 35;
         case 44 -> 11;
         case 45 -> 24;
         case 46 -> 59;
         case 47 -> 17;
         case 48 -> 53;
         case 49 -> 37;
         case 50 -> 13;
         case 51 -> 34;
         case 52 -> 0;
         case 53 -> 21;
         case 54 -> 22;
         case 55 -> 19;
         case 56 -> 48;
         case 57 -> 30;
         case 58 -> 32;
         case 59 -> 40;
         case 60 -> 14;
         case 61 -> 56;
         case 62 -> 61;
         default -> 12;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "\u0010~n\u0018";
      b[1] = "\r\u0010(jWs\u0006\u001f9%*k\u0015\u00180l";
      b[2] = "DwkbM";
      b[3] = "we\u001b(\u0013J|j\ngtJqa\n(Qgoc\u0018$XHiA\u0015*XVim\u0002'";
      b[4] = "vJ\u0003W\u0014h}E\u0012\u0018ufvN\u0016B";
      b[5] = "\u0003I\u001fG\rQ\u0000\u0018J}/l\u001bP\u0011\u0006\u001c\u0017\u0006\u0010\r}";
      b[6] = "]\u001d}4\u0000h\u000fBv(``dF> \u001boT\u0015? \u001d\t^\u0005?#\u00069\r\u0004?%`";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, C0b.class.getClassLoader());
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(335917733816088L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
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
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(335917733816088L, 0L);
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
                  b[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(335917733816088L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'u' && var8 != 'e' && var8 != 203 && var8 != 170) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 196) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'Q') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'u') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'e') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 203) {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/C0b" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
