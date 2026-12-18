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
import java.util.function.Predicate;

public class Tk {
   private static final long a = odd.iz(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   public static boolean a(Pg param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Tk.a J
      // 03: ldc2_w 125033259945378
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 4199858175617948478
      // 0b: lload 1
      // 0c: invokedynamic Ç (JJ)[Ljava/lang/String; bsm=a/Tk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: invokestatic a/ia.N ()La/ia;
      // 14: invokeinterface a/ia.A ()La/mE; 1
      // 19: aload 0
      // 1a: invokeinterface a/Pg.Q ()La/CNH; 1
      // 1f: invokeinterface a/mE.u (La/CNH;)La/CNM; 2
      // 24: astore 4
      // 26: astore 3
      // 27: aload 4
      // 29: ifnull 68
      // 2c: invokestatic a/ia.N ()La/ia;
      // 2f: invokeinterface a/ia.w ()La/CE3; 1
      // 34: aload 4
      // 36: invokeinterface a/CE3.V (La/CNM;)La/i9; 2
      // 3b: getstatic a/ct.T La/CNu;
      // 3e: invokeinterface a/i9.p (La/CNu;)Z 2
      // 43: aload 3
      // 44: ifnonnull 65
      // 47: goto 54
      // 4a: ldc2_w 4199611790798388697
      // 4d: lload 1
      // 4e: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: ifeq 68
      // 57: goto 64
      // 5a: ldc2_w 4199611790798388697
      // 5d: lload 1
      // 5e: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: bipush 1
      // 65: goto 69
      // 68: bipush 0
      // 69: ireturn
      // try (14 -> 24): 25 a/Pl
      // try (16 -> 30): 31 a/Pl
   }

   public static boolean m(Pg param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Tk.a J
      // 03: ldc2_w 11373992917763
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -3681236200791757409
      // 0b: lload 1
      // 0c: invokedynamic Ç (JJ)[Ljava/lang/String; bsm=a/Tk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 3c
      // 17: getstatic a/LC.a La/CNH;
      // 1a: invokeinterface a/Pg.G (La/CNH;)Z 2
      // 1f: ifne 3b
      // 22: goto 2f
      // 25: ldc2_w -3681271290417542280
      // 28: lload 1
      // 29: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: bipush 0
      // 30: ireturn
      // 31: ldc2_w -3681271290417542280
      // 34: lload 1
      // 35: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: aload 0
      // 3c: getstatic a/LC.U La/CNH;
      // 3f: invokeinterface a/Pg.T (La/CNH;)Z 2
      // 44: aload 3
      // 45: ifnonnull ad
      // 48: ifne ac
      // 4b: goto 58
      // 4e: ldc2_w -3681271290417542280
      // 51: lload 1
      // 52: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: aload 0
      // 59: getstatic a/LC.b La/CNH;
      // 5c: invokeinterface a/Pg.T (La/CNH;)Z 2
      // 61: aload 3
      // 62: ifnonnull ad
      // 65: goto 72
      // 68: ldc2_w -3681271290417542280
      // 6b: lload 1
      // 6c: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: ifne ac
      // 75: goto 82
      // 78: ldc2_w -3681271290417542280
      // 7b: lload 1
      // 7c: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: aload 0
      // 83: getstatic a/LC.Mf La/CNH;
      // 86: invokeinterface a/Pg.T (La/CNH;)Z 2
      // 8b: aload 3
      // 8c: ifnonnull ad
      // 8f: goto 9c
      // 92: ldc2_w -3681271290417542280
      // 95: lload 1
      // 96: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: athrow
      // 9c: ifeq b0
      // 9f: goto ac
      // a2: ldc2_w -3681271290417542280
      // a5: lload 1
      // a6: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: athrow
      // ac: bipush 1
      // ad: goto b1
      // b0: bipush 0
      // b1: ireturn
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 21): 21 a/Pl
      // try (26 -> 31): 32 a/Pl
      // try (30 -> 41): 42 a/Pl
      // try (36 -> 47): 48 a/Pl
      // try (46 -> 57): 58 a/Pl
      // try (52 -> 63): 64 a/Pl
   }

   public static boolean K(Pg param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Tk.a J
      // 03: ldc2_w 88310534223385
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4471013243456544635
      // 0b: lload 1
      // 0c: invokedynamic Ç (JJ)[Ljava/lang/String; bsm=a/Tk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 3d
      // 17: getstatic a/LC.MG La/CNH;
      // 1a: invokeinterface a/Pg.G (La/CNH;)Z 2
      // 1f: ifeq 91
      // 22: goto 2f
      // 25: ldc2_w -4471189002403543454
      // 28: lload 1
      // 29: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: aload 0
      // 30: goto 3d
      // 33: ldc2_w -4471189002403543454
      // 36: lload 1
      // 37: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 3
      // 3e: ifnonnull 74
      // 41: getstatic a/VA.r La/CNg;
      // 44: invokeinterface a/Pg.o (La/CNg;)I 2
      // 49: ifle 91
      // 4c: goto 59
      // 4f: ldc2_w -4471189002403543454
      // 52: lload 1
      // 53: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: getstatic a/an.L La/mx;
      // 5c: invokeinterface a/mx.B ()La/z1; 1
      // 61: aload 0
      // 62: invokeinterface a/z1.k (La/Pg;)La/Pg; 2
      // 67: goto 74
      // 6a: ldc2_w -4471189002403543454
      // 6d: lload 1
      // 6e: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: invokeinterface a/Pg.W ()Z 1
      // 79: aload 3
      // 7a: ifnonnull 8e
      // 7d: ifne 91
      // 80: goto 8d
      // 83: ldc2_w -4471189002403543454
      // 86: lload 1
      // 87: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: bipush 1
      // 8e: goto 92
      // 91: bipush 0
      // 92: ireturn
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 20): 21 a/Pl
      // try (25 -> 30): 31 a/Pl
      // try (27 -> 39): 40 a/Pl
      // try (44 -> 48): 49 a/Pl
   }

   public static boolean N(Predicate<Pg> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Tk.a J
      // 03: ldc2_w 90810412597366
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -604388473648736534
      // 0b: lload 1
      // 0c: invokedynamic Ç (JJ)[Ljava/lang/String; bsm=a/Tk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: getstatic a/an.L La/mx;
      // 16: invokeinterface a/mx.B ()La/z1; 1
      // 1b: invokeinterface a/z1.E ()La/Pg; 1
      // 20: invokeinterface java/util/function/Predicate.test (Ljava/lang/Object;)Z 2
      // 25: aload 3
      // 26: ifnonnull 92
      // 29: ifne 84
      // 2c: goto 39
      // 2f: ldc2_w -604564764630339571
      // 32: lload 1
      // 33: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: aload 0
      // 3a: getstatic a/an.L La/mx;
      // 3d: invokeinterface a/mx.B ()La/z1; 1
      // 42: invokeinterface a/z1.s ()La/Pg; 1
      // 47: invokeinterface java/util/function/Predicate.test (Ljava/lang/Object;)Z 2
      // 4c: aload 3
      // 4d: ifnonnull 92
      // 50: goto 5d
      // 53: ldc2_w -604564764630339571
      // 56: lload 1
      // 57: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: ifne 84
      // 60: goto 6d
      // 63: ldc2_w -604564764630339571
      // 66: lload 1
      // 67: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: invokestatic a/zP.o ()La/Nt;
      // 70: aload 0
      // 71: invokevirtual a/Nt.F (Ljava/util/function/Predicate;)La/C0c;
      // 74: ifnull 95
      // 77: goto 84
      // 7a: ldc2_w -604564764630339571
      // 7d: lload 1
      // 7e: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: bipush 1
      // 85: goto 92
      // 88: ldc2_w -604564764630339571
      // 8b: lload 1
      // 8c: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: athrow
      // 92: goto 96
      // 95: bipush 0
      // 96: ireturn
      // try (8 -> 16): 17 a/Pl
      // try (15 -> 28): 29 a/Pl
      // try (21 -> 34): 35 a/Pl
      // try (33 -> 43): 44 a/Pl
      // try (39 -> 49): 50 a/Pl
   }

   public static M3 a(Predicate<Pg> param0, Predicate<C01> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Tk.a J
      // 03: ldc2_w 90601550098636
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -4096367926452115888
      // 0b: lload 2
      // 0c: invokedynamic Ç (JJ)[Ljava/lang/String; bsm=a/Tk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: getstatic a/an.L La/mx;
      // 17: invokeinterface a/mx.B ()La/z1; 1
      // 1c: invokeinterface a/z1.E ()La/Pg; 1
      // 21: aload 4
      // 23: ifnonnull 57
      // 26: invokeinterface java/util/function/Predicate.test (Ljava/lang/Object;)Z 2
      // 2b: ifeq 49
      // 2e: goto 3b
      // 31: ldc2_w -4096543392766721865
      // 34: lload 2
      // 35: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: getstatic a/M3.x La/M3;
      // 3e: areturn
      // 3f: ldc2_w -4096543392766721865
      // 42: lload 2
      // 43: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: aload 0
      // 4a: getstatic a/an.L La/mx;
      // 4d: invokeinterface a/mx.B ()La/z1; 1
      // 52: invokeinterface a/z1.s ()La/Pg; 1
      // 57: invokeinterface java/util/function/Predicate.test (Ljava/lang/Object;)Z 2
      // 5c: ifeq 6d
      // 5f: getstatic a/M3.i La/M3;
      // 62: areturn
      // 63: ldc2_w -4096543392766721865
      // 66: lload 2
      // 67: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: invokestatic a/zP.o ()La/Nt;
      // 70: aload 0
      // 71: invokevirtual a/Nt.F (Ljava/util/function/Predicate;)La/C0c;
      // 74: checkcast a/C01
      // 77: astore 5
      // 79: aload 5
      // 7b: ifnonnull 8a
      // 7e: aconst_null
      // 7f: areturn
      // 80: ldc2_w -4096543392766721865
      // 83: lload 2
      // 84: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: aload 1
      // 8b: aload 5
      // 8d: invokeinterface java/util/function/Predicate.test (Ljava/lang/Object;)Z 2
      // 92: ifeq a5
      // 95: getstatic a/M3.i La/M3;
      // 98: goto a6
      // 9b: ldc2_w -4096543392766721865
      // 9e: lload 2
      // 9f: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tk.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: aconst_null
      // a6: areturn
      // try (8 -> 16): 17 a/Pl
      // try (14 -> 23): 23 a/Pl
      // try (31 -> 35): 35 a/Pl
      // try (44 -> 48): 48 a/Pl
      // try (52 -> 58): 58 a/Pl
   }

   public static Predicate<C01> u(Object var0) {
      return var1 -> _P.P().W(CFG.Q(var0, var1.S()).w(true).M().O(Priority.CRITICAL).d());
   }

   static {
      a();
   }

   private static Pl a(Pl var0) {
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
         case 0 -> 61;
         case 1 -> 4;
         case 2 -> 56;
         case 3 -> 24;
         case 4 -> 8;
         case 5 -> 12;
         case 6 -> 21;
         case 7 -> 27;
         case 8 -> 36;
         case 9 -> 47;
         case 10 -> 50;
         case 11 -> 34;
         case 12 -> 48;
         case 13 -> 53;
         case 14 -> 54;
         case 15 -> 33;
         case 16 -> 18;
         case 17 -> 38;
         case 18 -> 28;
         case 19 -> 11;
         case 20 -> 6;
         case 21 -> 5;
         case 22 -> 0;
         case 23 -> 46;
         case 24 -> 43;
         case 25 -> 58;
         case 26 -> 20;
         case 27 -> 51;
         case 28 -> 15;
         case 29 -> 41;
         case 30 -> 52;
         case 31 -> 10;
         case 32 -> 32;
         case 33 -> 63;
         case 34 -> 60;
         case 35 -> 7;
         case 36 -> 30;
         case 37 -> 2;
         case 38 -> 1;
         case 39 -> 19;
         case 40 -> 29;
         case 41 -> 39;
         case 42 -> 26;
         case 43 -> 13;
         case 44 -> 42;
         case 45 -> 57;
         case 46 -> 16;
         case 47 -> 55;
         case 48 -> 59;
         case 49 -> 44;
         case 50 -> 25;
         case 51 -> 23;
         case 52 -> 17;
         case 53 -> 9;
         case 54 -> 3;
         case 55 -> 37;
         case 56 -> 31;
         case 57 -> 45;
         case 58 -> 22;
         case 59 -> 14;
         case 60 -> 40;
         case 61 -> 35;
         case 62 -> 62;
         default -> 49;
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
      b[0] = "\u0014Jg\u0011";
      b[1] = "(r\tV";
      b[2] = "PF,)";
      b[3] = ")J\\\u0012(\u0015\\jW\u001d9Z!rD\u001a0\u0013I";
      b[4] = "f\u001fpY|\tm\u0010a\u0016\u001d\u0007f\u001beL";
      b[5] = "40Q89<{(K\u0007h\u00022zOj`a2zX\u007f\u0001;;3[fb;;$N\u0007";
      b[6] = "k\u0015&;o? \u0018g:\u0010\nRMo;`~ \u001e&nyE";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Tk.class.getClassLoader());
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
            var12 = b(318317832649481L, 0L);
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
            var23 = b(318317832649481L, 0L);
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
            var23 = b(318317832649481L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Q' && var8 != 'h' && var8 != 229 && var8 != 235) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 223) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 199) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Q') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'h') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 229) {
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
         throw new RuntimeException("a/Tk" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
