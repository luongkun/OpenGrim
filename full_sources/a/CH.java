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
import lombok.Generated;

public class CH {
   private final float H;
   private static String v;
   private static final long a = odd.Gr(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[11];
   private static final String[] c = new String[11];

   public CH(float var1) {
      this.H = var1;
   }

   public boolean s(De var1) {
      long var2 = a ^ 28890367537927L;
      long var4 = var2 ^ 51356346689903L;

      try {
         if (this.L(new Object[]{var1, var4}) != null) {
            return true;
         }
      } catch (Pl var6) {
         throw a<"Ù">(var6, -1962478543905417857L, var2);
      }

      return false;
   }

   public float h(De param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CH.a J
      // 03: ldc2_w 54415416811618
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 6108907567626
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 4009720408791933316
      // 14: lload 2
      // 15: invokedynamic Ù (JJ)Ljava/lang/String; bsm=a/CH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 0
      // 1b: aload 1
      // 1c: lload 4
      // 1e: bipush 2
      // 1f: anewarray 4
      // 22: dup_x2
      // 23: dup_x2
      // 24: pop
      // 25: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 28: bipush 1
      // 29: swap
      // 2a: aastore
      // 2b: dup_x1
      // 2c: swap
      // 2d: bipush 0
      // 2e: swap
      // 2f: aastore
      // 30: invokevirtual a/CH.L ([Ljava/lang/Object;)La/OW;
      // 33: astore 7
      // 35: astore 6
      // 37: aload 7
      // 39: aload 6
      // 3b: ifnonnull 5e
      // 3e: ifnonnull 5c
      // 41: goto 4e
      // 44: ldc2_w 4010115798348580378
      // 47: lload 2
      // 48: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/CH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: fconst_0
      // 4f: goto 66
      // 52: ldc2_w 4010115798348580378
      // 55: lload 2
      // 56: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/CH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 7
      // 5e: invokevirtual a/OW.y ()F
      // 61: aload 0
      // 62: getfield a/CH.H F
      // 65: fmul
      // 66: freturn
      // try (33 -> 37): 38 a/Pl
      // try (36 -> 44): 44 a/Pl
   }

   public float c(De param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CH.a J
      // 03: ldc2_w 6100539115214
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 54424225619110
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 5839294626263729960
      // 14: lload 2
      // 15: invokedynamic Ù (JJ)Ljava/lang/String; bsm=a/CH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 0
      // 1b: aload 1
      // 1c: lload 4
      // 1e: bipush 2
      // 1f: anewarray 4
      // 22: dup_x2
      // 23: dup_x2
      // 24: pop
      // 25: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 28: bipush 1
      // 29: swap
      // 2a: aastore
      // 2b: dup_x1
      // 2c: swap
      // 2d: bipush 0
      // 2e: swap
      // 2f: aastore
      // 30: invokevirtual a/CH.L ([Ljava/lang/Object;)La/OW;
      // 33: astore 7
      // 35: astore 6
      // 37: aload 7
      // 39: aload 6
      // 3b: ifnonnull 5e
      // 3e: ifnonnull 5c
      // 41: goto 4e
      // 44: ldc2_w 5839761219465945270
      // 47: lload 2
      // 48: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/CH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: fconst_0
      // 4f: goto 66
      // 52: ldc2_w 5839761219465945270
      // 55: lload 2
      // 56: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/CH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 7
      // 5e: invokevirtual a/OW.r ()F
      // 61: aload 0
      // 62: getfield a/CH.H F
      // 65: fmul
      // 66: freturn
      // try (33 -> 37): 38 a/Pl
      // try (36 -> 44): 44 a/Pl
   }

   public float q(De param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CH.a J
      // 03: ldc2_w 128926547292344
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 72231851436752
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 7457722699083034974
      // 14: lload 2
      // 15: invokedynamic Ù (JJ)Ljava/lang/String; bsm=a/CH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 0
      // 1b: aload 1
      // 1c: lload 4
      // 1e: bipush 2
      // 1f: anewarray 4
      // 22: dup_x2
      // 23: dup_x2
      // 24: pop
      // 25: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 28: bipush 1
      // 29: swap
      // 2a: aastore
      // 2b: dup_x1
      // 2c: swap
      // 2d: bipush 0
      // 2e: swap
      // 2f: aastore
      // 30: invokevirtual a/CH.L ([Ljava/lang/Object;)La/OW;
      // 33: astore 7
      // 35: astore 6
      // 37: aload 7
      // 39: aload 6
      // 3b: ifnonnull 5e
      // 3e: ifnonnull 5c
      // 41: goto 4e
      // 44: ldc2_w 7456992510383265472
      // 47: lload 2
      // 48: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/CH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: fconst_0
      // 4f: goto 66
      // 52: ldc2_w 7456992510383265472
      // 55: lload 2
      // 56: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/CH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 7
      // 5e: invokevirtual a/OW.Q ()F
      // 61: aload 0
      // 62: getfield a/CH.H F
      // 65: fmul
      // 66: freturn
      // try (33 -> 37): 38 a/Pl
      // try (36 -> 44): 44 a/Pl
   }

   public float b(De param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CH.a J
      // 03: ldc2_w 29508555041838
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 50739571717702
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 4317061828812959176
      // 14: lload 2
      // 15: invokedynamic Ù (JJ)Ljava/lang/String; bsm=a/CH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 0
      // 1b: aload 1
      // 1c: lload 4
      // 1e: bipush 2
      // 1f: anewarray 4
      // 22: dup_x2
      // 23: dup_x2
      // 24: pop
      // 25: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 28: bipush 1
      // 29: swap
      // 2a: aastore
      // 2b: dup_x1
      // 2c: swap
      // 2d: bipush 0
      // 2e: swap
      // 2f: aastore
      // 30: invokevirtual a/CH.L ([Ljava/lang/Object;)La/OW;
      // 33: astore 7
      // 35: astore 6
      // 37: aload 7
      // 39: aload 6
      // 3b: ifnonnull 5e
      // 3e: ifnonnull 5c
      // 41: goto 4e
      // 44: ldc2_w 4317510280542800470
      // 47: lload 2
      // 48: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/CH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: fconst_0
      // 4f: goto 66
      // 52: ldc2_w 4317510280542800470
      // 55: lload 2
      // 56: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/CH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 7
      // 5e: invokevirtual a/OW.w ()F
      // 61: aload 0
      // 62: getfield a/CH.H F
      // 65: fmul
      // 66: ldc2_w 4317187168955765802
      // 69: lload 2
      // 6a: invokedynamic Ù (JJ)Z bsm=a/CH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: ifeq 8a
      // 72: ldc "HxX6g"
      // 74: ldc2_w 4317006635956708719
      // 77: lload 2
      // 78: invokedynamic Ù (Ljava/lang/Object;JJ)V bsm=a/CH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: goto 8a
      // 80: ldc2_w 4317510280542800470
      // 83: lload 2
      // 84: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/CH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: freturn
      // try (33 -> 37): 38 a/Pl
      // try (36 -> 44): 44 a/Pl
      // try (53 -> 61): 62 a/Pl
   }

   public float j() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CH.a J
      // 03: ldc2_w 113380561445168
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 3960692758606078166
      // 0b: lload 1
      // 0c: invokedynamic Ù (JJ)Ljava/lang/String; bsm=a/CH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: getstatic a/Gp.J La/FZ;
      // 14: astore 4
      // 16: astore 3
      // 17: aload 4
      // 19: aload 3
      // 1a: ifnonnull 3d
      // 1d: ifnonnull 3b
      // 20: goto 2d
      // 23: ldc2_w 3959963083694131016
      // 26: lload 1
      // 27: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/CH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: fconst_0
      // 2e: goto 44
      // 31: ldc2_w 3959963083694131016
      // 34: lload 1
      // 35: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/CH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: aload 4
      // 3d: aload 0
      // 3e: getfield a/CH.H F
      // 41: invokevirtual a/FZ.G (F)F
      // 44: freturn
      // try (10 -> 14): 15 a/Pl
      // try (13 -> 21): 21 a/Pl
   }

   private OW L(Object[] param1) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/CH.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 1903418222176324683
      // 15: lload 2
      // 16: invokedynamic Ù (JJ)Ljava/lang/String; bsm=a/CH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: getstatic a/Gp.J La/FZ;
      // 1e: astore 6
      // 20: astore 5
      // 22: aload 6
      // 24: aload 5
      // 26: ifnonnull 49
      // 29: ifnonnull 47
      // 2c: goto 39
      // 2f: ldc2_w 1903303745425501141
      // 32: lload 2
      // 33: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/CH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: aconst_null
      // 3a: goto 55
      // 3d: ldc2_w 1903303745425501141
      // 40: lload 2
      // 41: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/CH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: aload 6
      // 49: aload 1
      // 4a: bipush 0
      // 4b: aaload
      // 4c: checkcast a/De
      // 4f: invokevirtual a/De.G ()I
      // 52: invokevirtual a/FZ.H (I)La/OW;
      // 55: areturn
      // try (18 -> 22): 23 a/Pl
      // try (21 -> 29): 29 a/Pl
   }

   @Generated
   public float B() {
      return this.H;
   }

   public static void E(String var0) {
      v = var0;
   }

   public static String u() {
      return v;
   }

   static {
      long var0 = a ^ 74314813647627L;
      a();
      if (a<"Ù">(8992581921710680813L, var0) != null) {
         a<"Ù">("WucVKc", 8992650418363654730L, var0);
      }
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
         case 0 -> 31;
         case 1 -> 12;
         case 2 -> 14;
         case 3 -> 32;
         case 4 -> 33;
         case 5 -> 15;
         case 6 -> 55;
         case 7 -> 7;
         case 8 -> 54;
         case 9 -> 5;
         case 10 -> 46;
         case 11 -> 22;
         case 12 -> 36;
         case 13 -> 62;
         case 14 -> 63;
         case 15 -> 41;
         case 16 -> 26;
         case 17 -> 40;
         case 18 -> 2;
         case 19 -> 16;
         case 20 -> 10;
         case 21 -> 35;
         case 22 -> 34;
         case 23 -> 58;
         case 24 -> 9;
         case 25 -> 44;
         case 26 -> 6;
         case 27 -> 59;
         case 28 -> 29;
         case 29 -> 21;
         case 30 -> 51;
         case 31 -> 4;
         case 32 -> 49;
         case 33 -> 52;
         case 34 -> 17;
         case 35 -> 42;
         case 36 -> 50;
         case 37 -> 27;
         case 38 -> 8;
         case 39 -> 37;
         case 40 -> 48;
         case 41 -> 11;
         case 42 -> 56;
         case 43 -> 1;
         case 44 -> 23;
         case 45 -> 13;
         case 46 -> 60;
         case 47 -> 38;
         case 48 -> 39;
         case 49 -> 20;
         case 50 -> 45;
         case 51 -> 61;
         case 52 -> 57;
         case 53 -> 30;
         case 54 -> 0;
         case 55 -> 28;
         case 56 -> 53;
         case 57 -> 43;
         case 58 -> 19;
         case 59 -> 47;
         case 60 -> 25;
         case 61 -> 24;
         case 62 -> 18;
         default -> 3;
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
      b[0] = "&\u0018$X";
      b[1] = "^s|e";
      b[2] = "kI\u0013\u0019~K`F\u0002V\u0003SsA\u000b\u001f";
      b[3] = void.class;
      c[3] = "java/lang/Void";
      b[4] = "WUBm";
      b[5] = boolean.class;
      c[5] = "java/lang/Boolean";
      b[6] = "\u0014- Ayq\u001f\"1\u000e\u0018\u007f\u0014)5T";
      b[7] = "026lM3&\"=\u0012K\fcqkiZ1=3cv\"5g |j\u001fk%(c\u0012";
      b[8] = "&\f\u0013)_H0\u001c\u0018W}wu\u0014I,T\u000e!\rR=0M.\u0010^hRJp\u0003\u001dW";
      b[9] = "6\u001b\u001c\u0010\u001eG \u000b\u0017n\fxe\u0003F\u0015\u0015\u00011\u001a]\u0004q";
      b[10] = "\u0005rc%xSU5czFX>s}1}V['}%#8";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, CH.class.getClassLoader());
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
            var12 = b(459010685010893L, 0L);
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
            var23 = b(459010685010893L, 0L);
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
            var23 = b(459010685010893L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'W' && var8 != 249 && var8 != 192 && var8 != 196) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 228) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 217) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'W') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 249) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 192) {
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
         throw new RuntimeException("a/CH" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
