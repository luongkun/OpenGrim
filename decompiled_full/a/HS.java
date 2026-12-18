package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.time.Instant;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import lombok.Generated;

public class HS {
   private int[] U;
   private int[] t;
   private int[] g;
   private gu b;
   private int[] u;
   private String a;
   private int m;
   private int y;
   private int V;
   private Instant N;
   private Instant j;
   private static int p;
   private static final long c = odd.Fv(MethodHandles.lookup().lookupClass());
   private static final String[] e;
   private static final ConcurrentMap f;
   private static final Map h = new HashMap(13);
   private static final long[] k;
   private static final ConcurrentMap l;
   private static final Map n;
   private static final Object[] s = new Object[38];
   private static final String[] v = new String[38];

   public CompletableFuture<int[]> f() {
      long var1 = c ^ 10187165629303L;
      return d<"í">(4804756006436296251L, var1).U(Pb.Z(this.u));
   }

   public int p() {
      return this.m + this.y;
   }

   public int i() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/HS.c J
      // 03: ldc2_w 43236579624922
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 9083533281536764248
      // 0b: lload 1
      // 0c: invokedynamic í (JJ)I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifne 3d
      // 17: ldc2_w 9079411949652927928
      // 1a: lload 1
      // 1b: invokedynamic Æ (Ljava/lang/Object;JJ)I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: ifne 3c
      // 23: goto 30
      // 26: ldc2_w 9080266335977184336
      // 29: lload 1
      // 2a: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: bipush 0
      // 31: ireturn
      // 32: ldc2_w 9080266335977184336
      // 35: lload 1
      // 36: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: aload 0
      // 3d: getfield a/HS.m I
      // 40: i2d
      // 41: aload 0
      // 42: ldc2_w 9079411949652927928
      // 45: lload 1
      // 46: invokedynamic Æ (Ljava/lang/Object;JJ)I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: i2d
      // 4c: ddiv
      // 4d: ldc2_w 100.0
      // 50: dmul
      // 51: d2i
      // 52: ireturn
      // try (8 -> 15): 16 a/Pl
      // try (11 -> 22): 22 a/Pl
   }

   public boolean i() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/HS.c J
      // 03: ldc2_w 72063312968055
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -9177676622042753035
      // 0b: lload 1
      // 0c: invokedynamic í (JJ)I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: ldc2_w -9174319928611168984
      // 14: lload 1
      // 15: invokedynamic í (JJ)La/MO; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: invokevirtual a/MO.B ()La/fr;
      // 1d: astore 4
      // 1f: istore 3
      // 20: aload 4
      // 22: iload 3
      // 23: ifne 44
      // 26: ifnonnull 42
      // 29: goto 36
      // 2c: ldc2_w -9174130649978084611
      // 2f: lload 1
      // 30: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: bipush 0
      // 37: ireturn
      // 38: ldc2_w -9174130649978084611
      // 3b: lload 1
      // 3c: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 4
      // 44: iload 3
      // 45: ifne 69
      // 48: invokevirtual a/fr.q ()Ljava/util/List;
      // 4b: ifnonnull 67
      // 4e: goto 5b
      // 51: ldc2_w -9174130649978084611
      // 54: lload 1
      // 55: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: bipush 0
      // 5c: ireturn
      // 5d: ldc2_w -9174130649978084611
      // 60: lload 1
      // 61: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: aload 4
      // 69: invokevirtual a/fr.q ()Ljava/util/List;
      // 6c: aload 0
      // 6d: getfield a/HS.U [I
      // 70: invokestatic a/Pb.g (Ljava/util/List;[I)Z
      // 73: ireturn
      // try (13 -> 17): 18 a/Pl
      // try (16 -> 24): 24 a/Pl
      // try (29 -> 33): 34 a/Pl
      // try (31 -> 40): 40 a/Pl
   }

   public boolean T() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/HS.c J
      // 03: ldc2_w 95859495393653
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -2260735435754145801
      // 0b: lload 1
      // 0c: invokedynamic í (JJ)I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: ldc2_w -2257339134402593494
      // 14: lload 1
      // 15: invokedynamic í (JJ)La/MO; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: invokevirtual a/MO.B ()La/fr;
      // 1d: astore 4
      // 1f: istore 3
      // 20: aload 4
      // 22: iload 3
      // 23: ifne 44
      // 26: ifnonnull 42
      // 29: goto 36
      // 2c: ldc2_w -2257176003463347457
      // 2f: lload 1
      // 30: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: bipush 0
      // 37: ireturn
      // 38: ldc2_w -2257176003463347457
      // 3b: lload 1
      // 3c: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 4
      // 44: invokevirtual a/fr.f ()[I
      // 47: iload 3
      // 48: ifne 6f
      // 4b: invokestatic a/Pb.S ([I)Z
      // 4e: ifeq 6a
      // 51: goto 5e
      // 54: ldc2_w -2257176003463347457
      // 57: lload 1
      // 58: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: bipush 0
      // 5f: ireturn
      // 60: ldc2_w -2257176003463347457
      // 63: lload 1
      // 64: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: aload 4
      // 6c: invokevirtual a/fr.f ()[I
      // 6f: aload 0
      // 70: getfield a/HS.U [I
      // 73: invokestatic a/Pb.j ([I[I)Z
      // 76: ireturn
      // try (13 -> 17): 18 a/Pl
      // try (16 -> 24): 24 a/Pl
      // try (29 -> 34): 35 a/Pl
      // try (32 -> 41): 41 a/Pl
   }

   public boolean B() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/HS.c J
      // 03: ldc2_w 37442287491149
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -2190848982853162392
      // 0b: lload 1
      // 0c: invokedynamic í (JJ)I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: ldc2_w -2192084070881723374
      // 14: lload 1
      // 15: invokedynamic í (JJ)La/MO; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: invokevirtual a/MO.B ()La/fr;
      // 1d: astore 4
      // 1f: istore 3
      // 20: aload 4
      // 22: iload 3
      // 23: ifeq 44
      // 26: ifnonnull 42
      // 29: goto 36
      // 2c: ldc2_w -2191965211389525049
      // 2f: lload 1
      // 30: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: bipush 0
      // 37: ireturn
      // 38: ldc2_w -2191965211389525049
      // 3b: lload 1
      // 3c: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 4
      // 44: iload 3
      // 45: ifeq 69
      // 48: invokevirtual a/fr.u ()Ljava/util/List;
      // 4b: ifnonnull 67
      // 4e: goto 5b
      // 51: ldc2_w -2191965211389525049
      // 54: lload 1
      // 55: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: bipush 0
      // 5c: ireturn
      // 5d: ldc2_w -2191965211389525049
      // 60: lload 1
      // 61: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: aload 4
      // 69: invokevirtual a/fr.u ()Ljava/util/List;
      // 6c: aload 0
      // 6d: getfield a/HS.U [I
      // 70: invokestatic a/Pb.g (Ljava/util/List;[I)Z
      // 73: ireturn
      // try (13 -> 17): 18 a/Pl
      // try (16 -> 24): 24 a/Pl
      // try (29 -> 33): 34 a/Pl
      // try (31 -> 40): 40 a/Pl
   }

   public boolean r() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/HS.c J
      // 03: ldc2_w 103749285565320
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -1559010274406007542
      // 0b: lload 1
      // 0c: invokedynamic í (JJ)I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: ldc2_w -1562367027447040041
      // 14: lload 1
      // 15: invokedynamic í (JJ)La/MO; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: invokevirtual a/MO.B ()La/fr;
      // 1d: astore 4
      // 1f: istore 3
      // 20: aload 4
      // 22: iload 3
      // 23: ifne 44
      // 26: ifnonnull 42
      // 29: goto 36
      // 2c: ldc2_w -1562204738312992766
      // 2f: lload 1
      // 30: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: bipush 0
      // 37: ireturn
      // 38: ldc2_w -1562204738312992766
      // 3b: lload 1
      // 3c: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 4
      // 44: iload 3
      // 45: ifne 69
      // 48: invokevirtual a/fr.O ()Ljava/util/List;
      // 4b: ifnonnull 67
      // 4e: goto 5b
      // 51: ldc2_w -1562204738312992766
      // 54: lload 1
      // 55: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: bipush 0
      // 5c: ireturn
      // 5d: ldc2_w -1562204738312992766
      // 60: lload 1
      // 61: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: aload 4
      // 69: invokevirtual a/fr.O ()Ljava/util/List;
      // 6c: aload 0
      // 6d: getfield a/HS.U [I
      // 70: invokestatic a/Pb.g (Ljava/util/List;[I)Z
      // 73: ireturn
      // try (13 -> 17): 18 a/Pl
      // try (16 -> 24): 24 a/Pl
      // try (29 -> 33): 34 a/Pl
      // try (31 -> 40): 40 a/Pl
   }

   public boolean O() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/HS.c J
      // 03: ldc2_w 80456850709435
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -6742203840013162082
      // 0b: lload 1
      // 0c: invokedynamic í (JJ)I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: ldc2_w -6745745695922044956
      // 14: lload 1
      // 15: invokedynamic í (JJ)La/MO; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: invokevirtual a/MO.B ()La/fr;
      // 1d: astore 4
      // 1f: istore 3
      // 20: aload 4
      // 22: iload 3
      // 23: ifeq 44
      // 26: ifnonnull 42
      // 29: goto 36
      // 2c: ldc2_w -6745556193883570127
      // 2f: lload 1
      // 30: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: bipush 0
      // 37: ireturn
      // 38: ldc2_w -6745556193883570127
      // 3b: lload 1
      // 3c: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 4
      // 44: iload 3
      // 45: ifeq 69
      // 48: invokevirtual a/fr.L ()Ljava/util/List;
      // 4b: ifnonnull 67
      // 4e: goto 5b
      // 51: ldc2_w -6745556193883570127
      // 54: lload 1
      // 55: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: bipush 0
      // 5c: ireturn
      // 5d: ldc2_w -6745556193883570127
      // 60: lload 1
      // 61: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: aload 4
      // 69: invokevirtual a/fr.L ()Ljava/util/List;
      // 6c: aload 0
      // 6d: getfield a/HS.U [I
      // 70: invokestatic a/Pb.g (Ljava/util/List;[I)Z
      // 73: ireturn
      // try (13 -> 17): 18 a/Pl
      // try (16 -> 24): 24 a/Pl
      // try (29 -> 33): 34 a/Pl
      // try (31 -> 40): 40 a/Pl
   }

   public boolean M() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/HS.c J
      // 03: ldc2_w 115086512550187
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -3963518608762551538
      // 0b: lload 1
      // 0c: invokedynamic í (JJ)I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: ldc2_w -3966987921851853452
      // 14: lload 1
      // 15: invokedynamic í (JJ)La/MO; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: invokevirtual a/MO.B ()La/fr;
      // 1d: astore 4
      // 1f: istore 3
      // 20: aload 4
      // 22: iload 3
      // 23: ifeq 44
      // 26: ifnonnull 42
      // 29: goto 36
      // 2c: ldc2_w -3966868735942120799
      // 2f: lload 1
      // 30: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: bipush 0
      // 37: ireturn
      // 38: ldc2_w -3966868735942120799
      // 3b: lload 1
      // 3c: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 4
      // 44: iload 3
      // 45: ifeq 69
      // 48: invokevirtual a/fr.J ()Ljava/util/List;
      // 4b: ifnonnull 67
      // 4e: goto 5b
      // 51: ldc2_w -3966868735942120799
      // 54: lload 1
      // 55: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: bipush 0
      // 5c: ireturn
      // 5d: ldc2_w -3966868735942120799
      // 60: lload 1
      // 61: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: aload 4
      // 69: invokevirtual a/fr.J ()Ljava/util/List;
      // 6c: aload 0
      // 6d: getfield a/HS.U [I
      // 70: invokestatic a/Pb.g (Ljava/util/List;[I)Z
      // 73: ireturn
      // try (13 -> 17): 18 a/Pl
      // try (16 -> 24): 24 a/Pl
      // try (29 -> 33): 34 a/Pl
      // try (31 -> 40): 40 a/Pl
   }

   @Generated
   public int[] Y() {
      return this.U;
   }

   @Generated
   public int[] e() {
      return this.t;
   }

   @Generated
   public int[] R() {
      return this.g;
   }

   @Generated
   public gu a() {
      return this.b;
   }

   @Generated
   public int[] b() {
      return this.u;
   }

   @Generated
   public String T() {
      return this.a;
   }

   @Generated
   public int g() {
      return this.m;
   }

   @Generated
   public int x() {
      return this.y;
   }

   @Generated
   public int I() {
      return this.V;
   }

   @Generated
   public Instant z() {
      return this.N;
   }

   @Generated
   public Instant L() {
      return this.j;
   }

   @Generated
   public HS A(int[] var1) {
      this.U = var1;
      return this;
   }

   @Generated
   public HS f(int[] var1) {
      this.t = var1;
      return this;
   }

   @Generated
   public HS l(int[] var1) {
      this.g = var1;
      return this;
   }

   @Generated
   public HS h(gu var1) {
      this.b = var1;
      return this;
   }

   @Generated
   public HS K(int[] var1) {
      this.u = var1;
      return this;
   }

   @Generated
   public HS P(String var1) {
      this.a = var1;
      return this;
   }

   @Generated
   public HS P(int var1) {
      this.m = var1;
      return this;
   }

   @Generated
   public HS h(int var1) {
      this.y = var1;
      return this;
   }

   @Generated
   public HS a(int var1) {
      this.V = var1;
      return this;
   }

   @Generated
   public HS B(Instant var1) {
      this.N = var1;
      return this;
   }

   @Generated
   public HS M(Instant var1) {
      this.j = var1;
      return this;
   }

   @Generated
   @Override
   public boolean equals(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/HS.c J
      // 003: ldc2_w 5066687892951
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -864107640140700843
      // 00b: lload 2
      // 00c: invokedynamic í (JJ)I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 4
      // 013: aload 1
      // 014: iload 4
      // 016: ifne 037
      // 019: aload 0
      // 01a: if_acmpne 036
      // 01d: goto 02a
      // 020: ldc2_w -860550544043665827
      // 023: lload 2
      // 024: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: athrow
      // 02a: bipush 1
      // 02b: ireturn
      // 02c: ldc2_w -860550544043665827
      // 02f: lload 2
      // 030: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: athrow
      // 036: aload 1
      // 037: iload 4
      // 039: ifne 05c
      // 03c: instanceof a/HS
      // 03f: ifne 05b
      // 042: goto 04f
      // 045: ldc2_w -860550544043665827
      // 048: lload 2
      // 049: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: bipush 0
      // 050: ireturn
      // 051: ldc2_w -860550544043665827
      // 054: lload 2
      // 055: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: athrow
      // 05b: aload 1
      // 05c: checkcast a/HS
      // 05f: astore 5
      // 061: aload 5
      // 063: aload 0
      // 064: ldc2_w -860305664753203330
      // 067: lload 2
      // 068: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: dup
      // 06e: istore 14
      // 070: iload 4
      // 072: ifne 0b9
      // 075: ifne 09c
      // 078: goto 085
      // 07b: ldc2_w -860550544043665827
      // 07e: lload 2
      // 07f: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: athrow
      // 085: iload 14
      // 087: sipush 31042
      // 08a: ldc2_w 1634477445075107680
      // 08d: lload 2
      // 08e: lxor
      // 08f: invokedynamic n (IJ)I bsm=a/HS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: ixor
      // 095: istore 15
      // 097: iload 4
      // 099: ifeq 487
      // 09c: iload 14
      // 09e: sipush 1651
      // 0a1: ldc2_w 458761485233815637
      // 0a4: lload 2
      // 0a5: lxor
      // 0a6: invokedynamic n (IJ)I bsm=a/HS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: ixor
      // 0ac: goto 0b9
      // 0af: ldc2_w -860550544043665827
      // 0b2: lload 2
      // 0b3: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: istore 15
      // 0bb: iload 4
      // 0bd: ifeq 487
      // 0c0: bipush 0
      // 0c1: ireturn
      // 0c2: ldc2_w -860550544043665827
      // 0c5: lload 2
      // 0c6: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: athrow
      // 0cc: aload 0
      // 0cd: ldc2_w -860947571534464161
      // 0d0: lload 2
      // 0d1: invokedynamic Æ (Ljava/lang/Object;JJ)I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: aload 5
      // 0d8: iload 4
      // 0da: ifne 120
      // 0dd: ldc2_w -860947571534464161
      // 0e0: lload 2
      // 0e1: invokedynamic Æ (Ljava/lang/Object;JJ)I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: if_icmpeq 102
      // 0e9: goto 0f6
      // 0ec: ldc2_w -860550544043665827
      // 0ef: lload 2
      // 0f0: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: athrow
      // 0f6: bipush 0
      // 0f7: ireturn
      // 0f8: ldc2_w -860550544043665827
      // 0fb: lload 2
      // 0fc: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: aload 0
      // 103: iload 4
      // 105: ifne 139
      // 108: ldc2_w -864050489970763721
      // 10b: lload 2
      // 10c: invokedynamic Æ (Ljava/lang/Object;JJ)I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: aload 5
      // 113: goto 120
      // 116: ldc2_w -860550544043665827
      // 119: lload 2
      // 11a: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: athrow
      // 120: ldc2_w -864050489970763721
      // 123: lload 2
      // 124: invokedynamic Æ (Ljava/lang/Object;JJ)I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: if_icmpeq 138
      // 12c: bipush 0
      // 12d: ireturn
      // 12e: ldc2_w -860550544043665827
      // 131: lload 2
      // 132: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: athrow
      // 138: aload 0
      // 139: ldc2_w -860380069222044375
      // 13c: lload 2
      // 13d: invokedynamic Æ (Ljava/lang/Object;JJ)I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: iload 4
      // 144: ifne 18d
      // 147: aload 5
      // 149: ldc2_w -860380069222044375
      // 14c: lload 2
      // 14d: invokedynamic Æ (Ljava/lang/Object;JJ)I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: swap
      // 153: dup_x1
      // 154: istore 14
      // 156: if_icmpeq 170
      // 159: iload 14
      // 15b: sipush 9155
      // 15e: ldc2_w 1104681355650246119
      // 161: lload 2
      // 162: lxor
      // 163: invokedynamic n (IJ)I bsm=a/HS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: ixor
      // 169: istore 15
      // 16b: iload 4
      // 16d: ifeq 487
      // 170: iload 14
      // 172: sipush 9091
      // 175: ldc2_w 4427586472765400482
      // 178: lload 2
      // 179: lxor
      // 17a: invokedynamic n (IJ)I bsm=a/HS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: ixor
      // 180: goto 18d
      // 183: ldc2_w -860550544043665827
      // 186: lload 2
      // 187: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: athrow
      // 18d: istore 15
      // 18f: iload 4
      // 191: ifeq 487
      // 194: bipush 0
      // 195: ireturn
      // 196: ldc2_w -860550544043665827
      // 199: lload 2
      // 19a: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: athrow
      // 1a0: aload 0
      // 1a1: iload 4
      // 1a3: ifne 1da
      // 1a6: ldc2_w -861243615848995962
      // 1a9: lload 2
      // 1aa: invokedynamic Æ (Ljava/lang/Object;JJ)[I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: aload 5
      // 1b1: ldc2_w -861243615848995962
      // 1b4: lload 2
      // 1b5: invokedynamic Æ (Ljava/lang/Object;JJ)[I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: invokestatic java/util/Arrays.equals ([I[I)Z
      // 1bd: ifne 1d9
      // 1c0: goto 1cd
      // 1c3: ldc2_w -860550544043665827
      // 1c6: lload 2
      // 1c7: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: athrow
      // 1cd: bipush 0
      // 1ce: ireturn
      // 1cf: ldc2_w -860550544043665827
      // 1d2: lload 2
      // 1d3: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: athrow
      // 1d9: aload 0
      // 1da: ldc2_w -861109484367001551
      // 1dd: lload 2
      // 1de: invokedynamic Æ (Ljava/lang/Object;JJ)[I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: aload 5
      // 1e5: ldc2_w -861109484367001551
      // 1e8: lload 2
      // 1e9: invokedynamic Æ (Ljava/lang/Object;JJ)[I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: invokestatic java/util/Arrays.equals ([I[I)Z
      // 1f1: dup
      // 1f2: iload 4
      // 1f4: ifne 22f
      // 1f7: istore 14
      // 1f9: ifne 213
      // 1fc: iload 14
      // 1fe: sipush 10150
      // 201: ldc2_w 5425581889098391942
      // 204: lload 2
      // 205: lxor
      // 206: invokedynamic n (IJ)I bsm=a/HS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: ixor
      // 20c: istore 15
      // 20e: iload 4
      // 210: ifeq 487
      // 213: iload 14
      // 215: sipush 1731
      // 218: ldc2_w 6219314575337652448
      // 21b: lload 2
      // 21c: lxor
      // 21d: invokedynamic n (IJ)I bsm=a/HS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222: goto 22f
      // 225: ldc2_w -860550544043665827
      // 228: lload 2
      // 229: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: athrow
      // 22f: ixor
      // 230: istore 15
      // 232: iload 4
      // 234: ifeq 487
      // 237: bipush 0
      // 238: ireturn
      // 239: aload 0
      // 23a: iload 4
      // 23c: ifne 273
      // 23f: ldc2_w -860537846697264464
      // 242: lload 2
      // 243: invokedynamic Æ (Ljava/lang/Object;JJ)[I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: aload 5
      // 24a: ldc2_w -860537846697264464
      // 24d: lload 2
      // 24e: invokedynamic Æ (Ljava/lang/Object;JJ)[I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: invokestatic java/util/Arrays.equals ([I[I)Z
      // 256: ifne 272
      // 259: goto 266
      // 25c: ldc2_w -860550544043665827
      // 25f: lload 2
      // 260: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: athrow
      // 266: bipush 0
      // 267: ireturn
      // 268: ldc2_w -860550544043665827
      // 26b: lload 2
      // 26c: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 271: athrow
      // 272: aload 0
      // 273: ldc2_w -861180392252657441
      // 276: lload 2
      // 277: invokedynamic Æ (Ljava/lang/Object;JJ)La/gu; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27c: astore 6
      // 27e: aload 5
      // 280: ldc2_w -861180392252657441
      // 283: lload 2
      // 284: invokedynamic Æ (Ljava/lang/Object;JJ)La/gu; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: astore 7
      // 28b: aload 6
      // 28d: iload 4
      // 28f: ifne 2c3
      // 292: ifnonnull 2c1
      // 295: goto 2a2
      // 298: ldc2_w -860550544043665827
      // 29b: lload 2
      // 29c: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a1: athrow
      // 2a2: aload 7
      // 2a4: ifnull 2e9
      // 2a7: goto 2b4
      // 2aa: ldc2_w -860550544043665827
      // 2ad: lload 2
      // 2ae: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b3: athrow
      // 2b4: goto 2dd
      // 2b7: ldc2_w -860550544043665827
      // 2ba: lload 2
      // 2bb: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c0: athrow
      // 2c1: aload 6
      // 2c3: aload 7
      // 2c5: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 2c8: iload 4
      // 2ca: ifne 313
      // 2cd: ifne 2e9
      // 2d0: goto 2dd
      // 2d3: ldc2_w -860550544043665827
      // 2d6: lload 2
      // 2d7: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dc: athrow
      // 2dd: bipush 0
      // 2de: ireturn
      // 2df: ldc2_w -860550544043665827
      // 2e2: lload 2
      // 2e3: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e8: athrow
      // 2e9: aload 0
      // 2ea: iload 4
      // 2ec: ifne 323
      // 2ef: ldc2_w -860961942650088460
      // 2f2: lload 2
      // 2f3: invokedynamic Æ (Ljava/lang/Object;JJ)[I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f8: aload 5
      // 2fa: ldc2_w -860961942650088460
      // 2fd: lload 2
      // 2fe: invokedynamic Æ (Ljava/lang/Object;JJ)[I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 303: invokestatic java/util/Arrays.equals ([I[I)Z
      // 306: goto 313
      // 309: ldc2_w -860550544043665827
      // 30c: lload 2
      // 30d: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 312: athrow
      // 313: ifne 322
      // 316: bipush 0
      // 317: ireturn
      // 318: ldc2_w -860550544043665827
      // 31b: lload 2
      // 31c: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 321: athrow
      // 322: aload 0
      // 323: ldc2_w -863843274905761320
      // 326: lload 2
      // 327: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32c: astore 8
      // 32e: aload 5
      // 330: ldc2_w -863843274905761320
      // 333: lload 2
      // 334: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 339: astore 9
      // 33b: aload 8
      // 33d: iload 4
      // 33f: ifne 373
      // 342: ifnonnull 371
      // 345: goto 352
      // 348: ldc2_w -860550544043665827
      // 34b: lload 2
      // 34c: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 351: athrow
      // 352: aload 9
      // 354: ifnull 38f
      // 357: goto 364
      // 35a: ldc2_w -860550544043665827
      // 35d: lload 2
      // 35e: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 363: athrow
      // 364: goto 38d
      // 367: ldc2_w -860550544043665827
      // 36a: lload 2
      // 36b: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 370: athrow
      // 371: aload 8
      // 373: aload 9
      // 375: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 378: iload 4
      // 37a: ifne 38e
      // 37d: ifne 38f
      // 380: goto 38d
      // 383: ldc2_w -860550544043665827
      // 386: lload 2
      // 387: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38c: athrow
      // 38d: bipush 0
      // 38e: ireturn
      // 38f: aload 0
      // 390: ldc2_w -863740100957750484
      // 393: lload 2
      // 394: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/time/Instant; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 399: astore 10
      // 39b: aload 5
      // 39d: ldc2_w -863740100957750484
      // 3a0: lload 2
      // 3a1: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/time/Instant; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a6: astore 11
      // 3a8: aload 10
      // 3aa: iload 4
      // 3ac: ifne 3e8
      // 3af: ifnonnull 3e6
      // 3b2: goto 3bf
      // 3b5: ldc2_w -860550544043665827
      // 3b8: lload 2
      // 3b9: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3be: athrow
      // 3bf: aload 11
      // 3c1: iload 4
      // 3c3: ifne 418
      // 3c6: goto 3d3
      // 3c9: ldc2_w -860550544043665827
      // 3cc: lload 2
      // 3cd: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d2: athrow
      // 3d3: ifnull 40e
      // 3d6: goto 3e3
      // 3d9: ldc2_w -860550544043665827
      // 3dc: lload 2
      // 3dd: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e2: athrow
      // 3e3: goto 402
      // 3e6: aload 10
      // 3e8: iload 4
      // 3ea: ifne 418
      // 3ed: aload 11
      // 3ef: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 3f2: ifne 40e
      // 3f5: goto 402
      // 3f8: ldc2_w -860550544043665827
      // 3fb: lload 2
      // 3fc: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 401: athrow
      // 402: bipush 0
      // 403: ireturn
      // 404: ldc2_w -860550544043665827
      // 407: lload 2
      // 408: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40d: athrow
      // 40e: aload 0
      // 40f: ldc2_w -863865922183886978
      // 412: lload 2
      // 413: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/time/Instant; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 418: astore 12
      // 41a: aload 5
      // 41c: ldc2_w -863865922183886978
      // 41f: lload 2
      // 420: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/time/Instant; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 425: astore 13
      // 427: aload 12
      // 429: iload 4
      // 42b: ifne 45f
      // 42e: ifnonnull 45d
      // 431: goto 43e
      // 434: ldc2_w -860550544043665827
      // 437: lload 2
      // 438: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43d: athrow
      // 43e: aload 13
      // 440: ifnull 485
      // 443: goto 450
      // 446: ldc2_w -860550544043665827
      // 449: lload 2
      // 44a: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44f: athrow
      // 450: goto 479
      // 453: ldc2_w -860550544043665827
      // 456: lload 2
      // 457: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45c: athrow
      // 45d: aload 12
      // 45f: aload 13
      // 461: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 464: iload 4
      // 466: ifne 486
      // 469: ifne 485
      // 46c: goto 479
      // 46f: ldc2_w -860550544043665827
      // 472: lload 2
      // 473: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 478: athrow
      // 479: bipush 0
      // 47a: ireturn
      // 47b: ldc2_w -860550544043665827
      // 47e: lload 2
      // 47f: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 484: athrow
      // 485: bipush 1
      // 486: ireturn
      // 487: iload 15
      // 489: iload 14
      // 48b: ixor
      // 48c: sipush 10150
      // 48f: ldc2_w 5425581889098391942
      // 492: lload 2
      // 493: lxor
      // 494: invokedynamic n (IJ)I bsm=a/HS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 499: ixor
      // 49a: tableswitch 38 0 5 -611 -986 -762 -609 -974 -774
      // 4c0: aconst_null
      // 4c1: athrow
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 20): 20 a/Pl
      // try (25 -> 29): 30 a/Pl
      // try (27 -> 36): 36 a/Pl
      // try (50 -> 53): 54 a/Pl
      // try (66 -> 75): 76 a/Pl
      // try (81 -> 85): 85 a/Pl
      // try (89 -> 100): 101 a/Pl
      // try (96 -> 107): 107 a/Pl
      // try (111 -> 118): 119 a/Pl
      // try (123 -> 129): 129 a/Pl
      // try (155 -> 164): 165 a/Pl
      // try (170 -> 174): 174 a/Pl
      // try (178 -> 190): 191 a/Pl
      // try (181 -> 197): 197 a/Pl
      // try (223 -> 231): 232 a/Pl
      // try (242 -> 254): 255 a/Pl
      // try (245 -> 261): 261 a/Pl
      // try (275 -> 279): 280 a/Pl
      // try (278 -> 286): 287 a/Pl
      // try (284 -> 292): 292 a/Pl
      // try (297 -> 302): 303 a/Pl
      // try (301 -> 309): 309 a/Pl
      // try (313 -> 324): 325 a/Pl
      // try (329 -> 332): 332 a/Pl
      // try (346 -> 350): 351 a/Pl
      // try (349 -> 357): 358 a/Pl
      // try (355 -> 363): 363 a/Pl
      // try (368 -> 373): 374 a/Pl
      // try (390 -> 394): 395 a/Pl
      // try (393 -> 402): 403 a/Pl
      // try (399 -> 408): 409 a/Pl
      // try (415 -> 420): 421 a/Pl
      // try (417 -> 427): 427 a/Pl
      // try (441 -> 445): 446 a/Pl
      // try (444 -> 452): 453 a/Pl
      // try (450 -> 458): 458 a/Pl
      // try (463 -> 468): 469 a/Pl
      // try (467 -> 475): 475 a/Pl
   }

   @Generated
   protected boolean y(Object var1) {
      return var1 instanceof HS;
   }

   @Generated
   @Override
   public int hashCode() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/HS.c J
      // 003: ldc2_w 25044127762261
      // 006: lxor
      // 007: lstore 1
      // 008: sipush 8141
      // 00b: ldc2_w 2059134296520856424
      // 00e: lload 1
      // 00f: lxor
      // 010: invokedynamic n (IJ)I bsm=a/HS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 015: istore 4
      // 017: bipush 1
      // 018: istore 5
      // 01a: ldc2_w -107876661077543568
      // 01d: lload 1
      // 01e: invokedynamic í (JJ)I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: iload 5
      // 025: sipush 8141
      // 028: ldc2_w 2059134296520856424
      // 02b: lload 1
      // 02c: lxor
      // 02d: invokedynamic n (IJ)I bsm=a/HS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: imul
      // 033: aload 0
      // 034: ldc2_w -103759940039675427
      // 037: lload 1
      // 038: invokedynamic Æ (Ljava/lang/Object;JJ)I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: iadd
      // 03e: istore 5
      // 040: iload 5
      // 042: sipush 8141
      // 045: ldc2_w 2059134296520856424
      // 048: lload 1
      // 049: lxor
      // 04a: invokedynamic n (IJ)I bsm=a/HS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: imul
      // 050: aload 0
      // 051: ldc2_w -107992980329246027
      // 054: lload 1
      // 055: invokedynamic Æ (Ljava/lang/Object;JJ)I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: iadd
      // 05b: istore 5
      // 05d: iload 5
      // 05f: sipush 8141
      // 062: ldc2_w 2059134296520856424
      // 065: lload 1
      // 066: lxor
      // 067: invokedynamic n (IJ)I bsm=a/HS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: imul
      // 06d: aload 0
      // 06e: ldc2_w -104353832174704725
      // 071: lload 1
      // 072: invokedynamic Æ (Ljava/lang/Object;JJ)I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: iadd
      // 078: istore 5
      // 07a: iload 5
      // 07c: sipush 8141
      // 07f: ldc2_w 2059134296520856424
      // 082: lload 1
      // 083: lxor
      // 084: invokedynamic n (IJ)I bsm=a/HS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: imul
      // 08a: aload 0
      // 08b: ldc2_w -104096116520752892
      // 08e: lload 1
      // 08f: invokedynamic Æ (Ljava/lang/Object;JJ)[I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: invokestatic java/util/Arrays.hashCode ([I)I
      // 097: iadd
      // 098: istore 5
      // 09a: iload 5
      // 09c: sipush 8141
      // 09f: ldc2_w 2059134296520856424
      // 0a2: lload 1
      // 0a3: lxor
      // 0a4: invokedynamic n (IJ)I bsm=a/HS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: imul
      // 0aa: aload 0
      // 0ab: ldc2_w -103957583766568269
      // 0ae: lload 1
      // 0af: invokedynamic Æ (Ljava/lang/Object;JJ)[I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: invokestatic java/util/Arrays.hashCode ([I)I
      // 0b7: iadd
      // 0b8: istore 5
      // 0ba: istore 3
      // 0bb: iload 5
      // 0bd: sipush 8141
      // 0c0: ldc2_w 2059134296520856424
      // 0c3: lload 1
      // 0c4: lxor
      // 0c5: invokedynamic n (IJ)I bsm=a/HS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: imul
      // 0cb: aload 0
      // 0cc: ldc2_w -104476419913715662
      // 0cf: lload 1
      // 0d0: invokedynamic Æ (Ljava/lang/Object;JJ)[I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: invokestatic java/util/Arrays.hashCode ([I)I
      // 0d8: iadd
      // 0d9: istore 5
      // 0db: aload 0
      // 0dc: ldc2_w -104028495817426339
      // 0df: lload 1
      // 0e0: invokedynamic Æ (Ljava/lang/Object;JJ)La/gu; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: astore 6
      // 0e7: iload 5
      // 0e9: sipush 8141
      // 0ec: ldc2_w 2059134296520856424
      // 0ef: lload 1
      // 0f0: lxor
      // 0f1: invokedynamic n (IJ)I bsm=a/HS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: imul
      // 0f7: aload 6
      // 0f9: iload 3
      // 0fa: ifeq 129
      // 0fd: ifnonnull 127
      // 100: goto 10d
      // 103: ldc2_w -104524478923072289
      // 106: lload 1
      // 107: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: sipush 5023
      // 110: ldc2_w 1120794217025576760
      // 113: lload 1
      // 114: lxor
      // 115: invokedynamic n (IJ)I bsm=a/HS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: goto 12c
      // 11d: ldc2_w -104524478923072289
      // 120: lload 1
      // 121: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: athrow
      // 127: aload 6
      // 129: invokevirtual java/lang/Object.hashCode ()I
      // 12c: iadd
      // 12d: istore 5
      // 12f: iload 5
      // 131: sipush 8141
      // 134: ldc2_w 2059134296520856424
      // 137: lload 1
      // 138: lxor
      // 139: invokedynamic n (IJ)I bsm=a/HS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: imul
      // 13f: aload 0
      // 140: ldc2_w -103813757066471050
      // 143: lload 1
      // 144: invokedynamic Æ (Ljava/lang/Object;JJ)[I bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: invokestatic java/util/Arrays.hashCode ([I)I
      // 14c: iadd
      // 14d: istore 5
      // 14f: aload 0
      // 150: ldc2_w -107785936924392614
      // 153: lload 1
      // 154: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: astore 7
      // 15b: iload 5
      // 15d: sipush 8141
      // 160: ldc2_w 2059134296520856424
      // 163: lload 1
      // 164: lxor
      // 165: invokedynamic n (IJ)I bsm=a/HS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: imul
      // 16b: aload 7
      // 16d: iload 3
      // 16e: ifeq 19d
      // 171: ifnonnull 19b
      // 174: goto 181
      // 177: ldc2_w -104524478923072289
      // 17a: lload 1
      // 17b: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: athrow
      // 181: sipush 5023
      // 184: ldc2_w 1120794217025576760
      // 187: lload 1
      // 188: lxor
      // 189: invokedynamic n (IJ)I bsm=a/HS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: goto 1a0
      // 191: ldc2_w -104524478923072289
      // 194: lload 1
      // 195: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: athrow
      // 19b: aload 7
      // 19d: invokevirtual java/lang/Object.hashCode ()I
      // 1a0: iadd
      // 1a1: istore 5
      // 1a3: aload 0
      // 1a4: ldc2_w -107678845966995026
      // 1a7: lload 1
      // 1a8: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/time/Instant; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: astore 8
      // 1af: iload 5
      // 1b1: sipush 8141
      // 1b4: ldc2_w 2059134296520856424
      // 1b7: lload 1
      // 1b8: lxor
      // 1b9: invokedynamic n (IJ)I bsm=a/HS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: imul
      // 1bf: aload 8
      // 1c1: iload 3
      // 1c2: ifeq 1f1
      // 1c5: ifnonnull 1ef
      // 1c8: goto 1d5
      // 1cb: ldc2_w -104524478923072289
      // 1ce: lload 1
      // 1cf: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: athrow
      // 1d5: sipush 5023
      // 1d8: ldc2_w 1120794217025576760
      // 1db: lload 1
      // 1dc: lxor
      // 1dd: invokedynamic n (IJ)I bsm=a/HS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: goto 1f4
      // 1e5: ldc2_w -104524478923072289
      // 1e8: lload 1
      // 1e9: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: athrow
      // 1ef: aload 8
      // 1f1: invokevirtual java/lang/Object.hashCode ()I
      // 1f4: iadd
      // 1f5: istore 5
      // 1f7: aload 0
      // 1f8: ldc2_w -107808378178433540
      // 1fb: lload 1
      // 1fc: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/time/Instant; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: astore 9
      // 203: iload 5
      // 205: sipush 8141
      // 208: ldc2_w 2059134296520856424
      // 20b: lload 1
      // 20c: lxor
      // 20d: invokedynamic n (IJ)I bsm=a/HS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: imul
      // 213: aload 9
      // 215: iload 3
      // 216: ifeq 245
      // 219: ifnonnull 243
      // 21c: goto 229
      // 21f: ldc2_w -104524478923072289
      // 222: lload 1
      // 223: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: athrow
      // 229: sipush 5023
      // 22c: ldc2_w 1120794217025576760
      // 22f: lload 1
      // 230: lxor
      // 231: invokedynamic n (IJ)I bsm=a/HS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: goto 248
      // 239: ldc2_w -104524478923072289
      // 23c: lload 1
      // 23d: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 242: athrow
      // 243: aload 9
      // 245: invokevirtual java/lang/Object.hashCode ()I
      // 248: iadd
      // 249: istore 5
      // 24b: iload 5
      // 24d: iload 3
      // 24e: ifne 282
      // 251: ldc2_w -103929509798434918
      // 254: lload 1
      // 255: invokedynamic í (JJ)Z bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a: ifeq 278
      // 25d: goto 26a
      // 260: ldc2_w -104524478923072289
      // 263: lload 1
      // 264: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 269: athrow
      // 26a: bipush 0
      // 26b: goto 279
      // 26e: ldc2_w -104524478923072289
      // 271: lload 1
      // 272: invokedynamic í (Ljava/lang/Object;JJ)La/Pl; bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 277: athrow
      // 278: bipush 1
      // 279: ldc2_w -104214030412471915
      // 27c: lload 1
      // 27d: invokedynamic í (ZJJ)V bsm=a/HS.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 282: ireturn
      // try (102 -> 113): 114 a/Pl
      // try (112 -> 124): 124 a/Pl
      // try (151 -> 162): 163 a/Pl
      // try (161 -> 173): 173 a/Pl
      // try (186 -> 197): 198 a/Pl
      // try (196 -> 208): 208 a/Pl
      // try (221 -> 232): 233 a/Pl
      // try (231 -> 243): 243 a/Pl
      // try (251 -> 258): 259 a/Pl
      // try (254 -> 265): 265 a/Pl
   }

   @Generated
   @Override
   public String toString() {
      long var1 = c ^ 45300001542559L;
      int var3 = d<"í">(2903275071604532154L, var1);
      String var10000 = Arrays.toString(d<"Æ">(this, 2901464770276147150L, var1));
      String var10001 = Arrays.toString(d<"Æ">(this, 2901607702133478521L, var1));
      String var10002 = Arrays.toString(d<"Æ">(this, 2902267370124191480L, var1));
      String var10003 = String.valueOf(d<"Æ">(this, 2901537889611312279L, var1));
      String var10004 = Arrays.toString(d<"Æ">(this, 2901745344097800124L, var1));
      String var10005 = d<"Æ">(this, 2903465747697112464L, var1);
      int var10006 = d<"Æ">(this, 2901832283383277335L, var1);
      int var10007 = d<"Æ">(this, 2903250561059751039L, var1);
      int var10008 = d<"Æ">(this, 2902426242291626337L, var1);
      String var10009 = String.valueOf(d<"Æ">(this, 2903499445734139748L, var1));
      String var4 = String.valueOf(d<"Æ">(this, 2903347511492860726L, var1));
      String var5 = var10009;
      int var6 = var10008;
      int var7 = var10007;
      int var8 = var10006;
      String var9 = var10005;
      String var10 = var10004;
      String var11 = var10003;
      String var12 = var10002;
      String var13 = var10001;
      String var14 = var10000;

      try {
         var10000 = a<"h">(24563, 9017693565712328460L ^ var1)
            + var14
            + a<"h">(13519, 4928420151855123507L ^ var1)
            + var13
            + a<"h">(32397, 4201569328995616372L ^ var1)
            + var12
            + a<"h">(26612, 4207236416627564292L ^ var1)
            + var11
            + a<"h">(24315, 2149363363849102858L ^ var1)
            + var10
            + a<"h">(2116, 369083374947184830L ^ var1)
            + var9
            + a<"h">(23329, 2737135242428048345L ^ var1)
            + var8
            + a<"h">(4648, 5231419222331599571L ^ var1)
            + var7
            + a<"h">(21302, 8236841326667918280L ^ var1)
            + var6
            + a<"h">(6184, 6706130584263368922L ^ var1)
            + var5
            + a<"h">(25981, 4690056370486435200L ^ var1)
            + var4
            + ")";
         if (d<"í">(2901720438497243472L, var1)) {
            d<"í">(++var3, 2902302237743333877L, var1);
         }

         return var10000;
      } catch (Pl var15) {
         throw d<"í">(var15, 2902174678894496277L, var1);
      }
   }

   public static void w(int var0) {
      p = var0;
   }

   public static int v() {
      return p;
   }

   public static int Q() {
      int var0 = v();
      return var0 == 0 ? 114 : 0;
   }

   static {
      long var20 = c ^ 8781297467965L;
      c();
      d<"í">(0, -295792483678383529L, var20);
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[11];
      int var16 = 0;
      String var15 = "\"\u0001Íé-~S\u0096>1Ïï\r\u009a\u000b®yi\u0094?\u0017e\u001f\u0006Öj\u008c]\u0006üIn MÉ¡]Áa\u0082Þ\u0095¯)\u0012Ñ6\u0099\u0019u`å¨µúÏAa\u008d1F\u0010VJx Ã3KÅ|ÑÎQ©Ú§p'A¾§æB\u0099äßþÚUQñ`\u0090h<TÔ ö©ïè?u\to÷\u0010ð÷\u0089ÎÒ=\u001aÐWdDä-é/\u0084k|[bR=\u0010[\u0081A\u009cáê\u0080»±j6\u0002~T\u001aR \u0081ÔX\u0082\u0096f\u0006\u009f\u0081±B\t¿\"CÎ\r\u009a§OEóà\u0004\u009bÀoDÂ\u0088Y\u0092 ¾÷N1<[\b\u0019Àª§ÙùÌ¬\\v\\âÞ\u009d \u008a)¹&µ\u000b\u0017©i8(C&\u009d\u0019X\u0003Å\u0095ËfvÑÔ9\u0000¨÷\u0093ÍÝÅÒ\u001eBj\u0096\u001cË\\ÕD\u001dÒ¸¬\u009c¾Ø\u0017\u001a\u0018êÏÀ¤°¢=ó3MóìÜ)ßY[\u0087=L\u0093\u0090ª»";
      int var17 = "\"\u0001Íé-~S\u0096>1Ïï\r\u009a\u000b®yi\u0094?\u0017e\u001f\u0006Öj\u008c]\u0006üIn MÉ¡]Áa\u0082Þ\u0095¯)\u0012Ñ6\u0099\u0019u`å¨µúÏAa\u008d1F\u0010VJx Ã3KÅ|ÑÎQ©Ú§p'A¾§æB\u0099äßþÚUQñ`\u0090h<TÔ ö©ïè?u\to÷\u0010ð÷\u0089ÎÒ=\u001aÐWdDä-é/\u0084k|[bR=\u0010[\u0081A\u009cáê\u0080»±j6\u0002~T\u001aR \u0081ÔX\u0082\u0096f\u0006\u009f\u0081±B\t¿\"CÎ\r\u009a§OEóà\u0004\u009bÀoDÂ\u0088Y\u0092 ¾÷N1<[\b\u0019Àª§ÙùÌ¬\\v\\âÞ\u009d \u008a)¹&µ\u000b\u0017©i8(C&\u009d\u0019X\u0003Å\u0095ËfvÑÔ9\u0000¨÷\u0093ÍÝÅÒ\u001eBj\u0096\u001cË\\ÕD\u001dÒ¸¬\u009c¾Ø\u0017\u001a\u0018êÏÀ¤°¢=ó3MóìÜ)ßY[\u0087=L\u0093\u0090ª»"
         .length();
      char var14 = ' ';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var15.substring(++var24, var24 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var36;
                  if ((var24 += var14) >= var17) {
                     e = var18;
                     f = new ConcurrentHashMap();
                     n = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[8];
                     int var3 = 0;
                     String var4 = "\u0018aäG\u001dKÐ\u0097¢âÑÉáo~æì¸\u000fÉÕYc\u001b\u009euKU\u009f¨7\u0099\u008bèO$\röM\u0004ó\rI]\r¬{\b";
                     int var5 = "\u0018aäG\u001dKÐ\u0097¢âÑÉáo~æì¸\u000fÉÕYc\u001b\u009euKU\u009f¨7\u0099\u008bèO$\röM\u0004ó\rI]\r¬{\b".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
                           byte[] var10 = var0.doFinal(
                              new byte[]{
                                 (byte)(var8 >>> 56),
                                 (byte)(var8 >>> 48),
                                 (byte)(var8 >>> 40),
                                 (byte)(var8 >>> 32),
                                 (byte)(var8 >>> 24),
                                 (byte)(var8 >>> 16),
                                 (byte)(var8 >>> 8),
                                 (byte)var8
                              }
                           );
                           long var45 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    k = var6;
                                    l = new ConcurrentHashMap();
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\u0081â\u0002ÜRÁ¤M'éþ\u0082¬Me1";
                                 var5 = "\u0081â\u0002ÜRÁ¤M'éþ\u0082¬Me1".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var36;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label54;
                  }

                  var15 = "\u009cà\u008cØ7¾é\u0014A·kÒØ\u0082jy¾\u0012þ\u0013ºÈª9 ê5\u001a\u0004âäpç\u008ct)\bÆmw$ì\u0081S$ó\u0095Oqk\u0083Çöi±³Á";
                  var17 = "\u009cà\u008cØ7¾é\u0014A·kÒØ\u0082jy¾\u0012þ\u0013ºÈª9 ê5\u001a\u0004âäpç\u008ct)\bÆmw$ì\u0081S$ó\u0095Oqk\u0083Çöi±³Á".length();
                  var14 = 24;
                  var24 = -1;
            }

            var25 = var15.substring(++var24, var24 + var14);
            var10001 = 0;
         }
      }
   }

   private static Pl b(Pl var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 4282;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = f.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])h.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            h.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/HS", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = e[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = f.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/HS" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29230;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = l.get(var14);
      if (var10000 != null) {
         return (Integer)var10000;
      }

      byte[] var4 = new byte[]{
         (byte)(var1 >>> 56),
         (byte)(var1 >>> 48),
         (byte)(var1 >>> 40),
         (byte)(var1 >>> 32),
         (byte)(var1 >>> 24),
         (byte)(var1 >>> 16),
         (byte)(var1 >>> 8),
         (byte)var1
      };
      long var5 = k[var3];
      byte[] var7 = new byte[]{
         (byte)(var5 >>> 56),
         (byte)(var5 >>> 48),
         (byte)(var5 >>> 40),
         (byte)(var5 >>> 32),
         (byte)(var5 >>> 24),
         (byte)(var5 >>> 16),
         (byte)(var5 >>> 8),
         (byte)var5
      };
      Long var8 = Thread.currentThread().threadId();
      Object[] var9 = (Object[])n.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            n.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/HS", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = l.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int a(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/HS" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (v[var4] != null) {
         return var4;
      }

      Object var5 = s[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 12;
         case 1 -> 37;
         case 2 -> 49;
         case 3 -> 3;
         case 4 -> 25;
         case 5 -> 48;
         case 6 -> 22;
         case 7 -> 21;
         case 8 -> 41;
         case 9 -> 27;
         case 10 -> 54;
         case 11 -> 40;
         case 12 -> 2;
         case 13 -> 52;
         case 14 -> 26;
         case 15 -> 33;
         case 16 -> 56;
         case 17 -> 51;
         case 18 -> 15;
         case 19 -> 46;
         case 20 -> 42;
         case 21 -> 38;
         case 22 -> 9;
         case 23 -> 19;
         case 24 -> 30;
         case 25 -> 18;
         case 26 -> 8;
         case 27 -> 0;
         case 28 -> 50;
         case 29 -> 11;
         case 30 -> 20;
         case 31 -> 47;
         case 32 -> 24;
         case 33 -> 23;
         case 34 -> 6;
         case 35 -> 36;
         case 36 -> 53;
         case 37 -> 7;
         case 38 -> 1;
         case 39 -> 45;
         case 40 -> 44;
         case 41 -> 34;
         case 42 -> 63;
         case 43 -> 62;
         case 44 -> 16;
         case 45 -> 29;
         case 46 -> 32;
         case 47 -> 57;
         case 48 -> 28;
         case 49 -> 5;
         case 50 -> 58;
         case 51 -> 61;
         case 52 -> 43;
         case 53 -> 31;
         case 54 -> 14;
         case 55 -> 55;
         case 56 -> 39;
         case 57 -> 4;
         case 58 -> 35;
         case 59 -> 13;
         case 60 -> 17;
         case 61 -> 60;
         case 62 -> 59;
         default -> 10;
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

      v[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      s[0] = "\u0003c\u0004K";
      s[1] = "\u00120U\t";
      s[2] = "3\b%\u001b";
      s[3] = "\u001fAJ\u0001";
      s[4] = int.class;
      v[4] = "java/lang/Integer";
      s[5] = "EhEa";
      s[6] = "M-";
      s[7] = "3;EN>a84T\u0001_o3?P[";
      s[8] = boolean.class;
      v[8] = "java/lang/Boolean";
      s[9] = "\b*Y\\";
      s[10] = "![";
      s[11] = "d\u0000";
      s[12] = "/!";
      s[13] = "-JW3o\u001a.FD|\b\u00004_@<5";
      s[14] = "rBd[oVyMu\u0014\u0012NjJ|]";
      s[15] = void.class;
      v[15] = "java/lang/Void";
      s[16] = ":U\"v";
      s[17] = "\nInu`?]Os\u0007DGMMcj;*CU6\u0007";
      s[18] = "l?VvwDk)A\"\u000eqUsE)eIo#Ov>+";
      s[19] = "`SzGB!gEm\u0013;$Y\u0015rFZ*$Bz\u001dRNcL-\u001b_34Dv\u0013;";
      s[20] = "%9p(s\u0014\"/g|\n:\u001c\u007f`%xEd?av0{";
      s[21] = "Z\u0018ZZ0B]\u000eM\u000eIRc^JW;\u0013\u001b\u001eK\u0004s-\n\u001cX\u0000)F\b\u0018V\u0015I";
      s[22] = "J)N)A|\\ \u001au?f m@5U~^7W/P\u001eI(L+_uK,B>?";
      s[23] = "/|[QJ.(jL\u000530\u0016=\u000b\u0012\\yu9J\u001cTA+eI\u0006S?qrS\u00033";
      s[24] = "\u0017l\u0011a\u0019S\u0010z\u00065`U..\u0003,]VB.\u001e7\u0006<";
      s[25] = "\u0012_<Wj\u001f\u0015I+\u0003\u0013!+\u0013/\bx\u0012\u0011C%W#p";
      s[26] = "3%q-\u000b7%,%qu5Ya\u007f1\u001f5';h+\u001aU";
      s[27] = "\\sGg\u001fV[eP3fTe?T8\r[_o^gV9";
      s[28] = "/}#&\u001cC(k4reC\u0016;3+\u0017\u0012n{2x_,";
      s[29] = "(}\u0014\nJ\r/k\u0003^3\b\u00111\u0007UX\u0000+a\r\n\u0003b";
      s[30] = "tG\u0005`o\u001f#A\u0018\u0012Hgq\u0019\u0006}e\u0004<\u0010\u0002.\u000f";
      s[31] = "QTgZe{VBp\u000e\u001clh\u0012wWn*\u0010Rv\u0004&\u0014";
      s[32] = "02\u000f#=V7$\u0018wDI\tt\u001f.6\u0007q4\u001e}~9";
      s[33] = "V\u0017:\u0019y^Q\u0001-M\u0000OoQ*\u0014r\u000f\u0017\u0011+G:1";
      s[34] = "x7\u000bQVR\u007f!\u001c\u0005/yAz\u0006S@E0:\u000e\u0017^=";
      s[35] = "\u001060l\u00052\u0017 '8|\u0004)p a\u000ecQ0!2F]";
      s[36] = "\u001a\f\u001bIrl\u001d\u001a\f\u001d\u000bq#A\u0016Kd{R\u0001\u001e\u000fz\u0003";
      s[37] = "9\u000b\u000fl9x>\u001d\u00188@K\u0000\u001e\b5qi9M\b?\u007f\u0017";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = s[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(v[var4], false, HS.class.getClassLoader());
            s[var4] = var5;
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
      Object var5 = s[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = v[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            s[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  s[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(518727264343980L, 0L);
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
      Object var5 = s[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = v[var4];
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
            s[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(518727264343980L, 0L);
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
                  s[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(518727264343980L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'O' && var8 != 231 && var8 != 'U' && var8 != 240) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)s[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 198) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 237) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)s[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'O') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 231) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'U') {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/HS" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
