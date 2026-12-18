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
import org.jspecify.annotations.Nullable;

public class CEg {
   private final tO q;
   private static String S;
   private static final long a = odd.kX(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[25];
   private static final String[] c = new String[25];

   public CEg(tO var1) {
      this.q = var1;
   }

   public void j(@Nullable CPg param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CEg.a J
      // 03: ldc2_w 103766321505551
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -7539500254586247933
      // 0b: lload 2
      // 0c: invokedynamic Ý (JJ)Ljava/lang/String; bsm=a/CEg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/CEg.q La/tO;
      // 15: ldc2_w -7540775979547958655
      // 18: lload 2
      // 19: invokedynamic l (Ljava/lang/Object;JJ)I bsm=a/CEg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e: bipush 1
      // 1f: isub
      // 20: istore 5
      // 22: astore 4
      // 24: iload 5
      // 26: iflt be
      // 29: aload 0
      // 2a: getfield a/CEg.q La/tO;
      // 2d: iload 5
      // 2f: ldc2_w -7539407251255400505
      // 32: lload 2
      // 33: invokedynamic l (Ljava/lang/Object;IJJ)La/IA; bsm=a/CEg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: astore 6
      // 3a: aload 4
      // 3c: ifnonnull b9
      // 3f: aload 6
      // 41: ldc2_w -7540037472334739502
      // 44: lload 2
      // 45: invokedynamic l (Ljava/lang/Object;JJ)La/cJ; bsm=a/CEg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ifnull b6
      // 4d: goto 5a
      // 50: ldc2_w -7540853271403562372
      // 53: lload 2
      // 54: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: aload 1
      // 5b: aload 4
      // 5d: ifnonnull 7e
      // 60: goto 6d
      // 63: ldc2_w -7540853271403562372
      // 66: lload 2
      // 67: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: ifnull 95
      // 70: goto 7d
      // 73: ldc2_w -7540853271403562372
      // 76: lload 2
      // 77: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: aload 1
      // 7e: aload 6
      // 80: ldc2_w -7539282848777563185
      // 83: lload 2
      // 84: invokedynamic l (Ljava/lang/Object;JJ)La/OB; bsm=a/CEg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: ldc2_w -7539033367826441120
      // 8c: lload 2
      // 8d: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/CEg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: ifne b6
      // 95: aload 6
      // 97: ldc2_w -7540969255225782144
      // 9a: lload 2
      // 9b: invokedynamic R (Ljava/lang/Object;JJ)La/fL; bsm=a/CEg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: ldc2_w -7539564076399045841
      // a3: lload 2
      // a4: invokedynamic l (Ljava/lang/Object;JJ)V bsm=a/CEg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: goto b6
      // ac: ldc2_w -7540853271403562372
      // af: lload 2
      // b0: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: athrow
      // b6: iinc 5 -1
      // b9: aload 4
      // bb: ifnull 24
      // be: return
      // try (25 -> 32): 33 a/Pl
      // try (27 -> 40): 41 a/Pl
      // try (37 -> 46): 47 a/Pl
      // try (52 -> 67): 68 a/Pl
   }

   public boolean z() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CEg.a J
      // 03: ldc2_w 30183582626663
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 4698966740559246187
      // 0b: lload 1
      // 0c: invokedynamic Ý (JJ)Ljava/lang/String; bsm=a/CEg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 3
      // 13: aload 0
      // 14: ldc2_w 4699115025292270205
      // 17: lload 1
      // 18: invokedynamic l (Ljava/lang/Object;JJ)La/IA; bsm=a/CEg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: astore 4
      // 1f: ifnonnull 54
      // 22: aload 4
      // 24: ifnonnull 40
      // 27: goto 34
      // 2a: ldc2_w 4697752263784279060
      // 2d: lload 1
      // 2e: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: bipush 0
      // 35: ireturn
      // 36: ldc2_w 4697752263784279060
      // 39: lload 1
      // 3a: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: aload 4
      // 42: ldc2_w 4697638445229786856
      // 45: lload 1
      // 46: invokedynamic R (Ljava/lang/Object;JJ)La/fL; bsm=a/CEg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: ldc2_w 4699034827426596167
      // 4e: lload 1
      // 4f: invokedynamic l (Ljava/lang/Object;JJ)V bsm=a/CEg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: bipush 1
      // 55: ireturn
      // try (14 -> 17): 18 a/Pl
      // try (15 -> 24): 24 a/Pl
   }

   public @Nullable IA n() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CEg.a J
      // 03: ldc2_w 10717503945237
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4016076625760011751
      // 0b: lload 1
      // 0c: invokedynamic Ý (JJ)Ljava/lang/String; bsm=a/CEg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/CEg.q La/tO;
      // 15: ldc2_w -4016190711152591461
      // 18: lload 1
      // 19: invokedynamic l (Ljava/lang/Object;JJ)I bsm=a/CEg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e: bipush 1
      // 1f: isub
      // 20: istore 4
      // 22: astore 3
      // 23: iload 4
      // 25: iflt a4
      // 28: aload 0
      // 29: getfield a/CEg.q La/tO;
      // 2c: iload 4
      // 2e: ldc2_w -4015817871000946467
      // 31: lload 1
      // 32: invokedynamic l (Ljava/lang/Object;IJJ)La/IA; bsm=a/CEg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: astore 5
      // 39: aload 3
      // 3a: ifnonnull a0
      // 3d: aload 5
      // 3f: ldc2_w -4015468972695430968
      // 42: lload 1
      // 43: invokedynamic l (Ljava/lang/Object;JJ)La/cJ; bsm=a/CEg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: ifnull 9d
      // 4b: goto 58
      // 4e: ldc2_w -4016131114025507482
      // 51: lload 1
      // 52: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: aload 5
      // 5a: aload 3
      // 5b: ifnonnull 9c
      // 5e: goto 6b
      // 61: ldc2_w -4016131114025507482
      // 64: lload 1
      // 65: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: ldc2_w -4016278987761758310
      // 6e: lload 1
      // 6f: invokedynamic R (Ljava/lang/Object;JJ)La/fL; bsm=a/CEg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: ldc2_w -4015797400257034549
      // 77: lload 1
      // 78: invokedynamic l (Ljava/lang/Object;JJ)Z bsm=a/CEg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: ifeq 9d
      // 80: goto 8d
      // 83: ldc2_w -4016131114025507482
      // 86: lload 1
      // 87: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: aload 5
      // 8f: goto 9c
      // 92: ldc2_w -4016131114025507482
      // 95: lload 1
      // 96: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEg.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: athrow
      // 9c: areturn
      // 9d: iinc 4 -1
      // a0: aload 3
      // a1: ifnull 23
      // a4: aconst_null
      // a5: areturn
      // try (25 -> 32): 33 a/Pl
      // try (27 -> 40): 41 a/Pl
      // try (37 -> 52): 53 a/Pl
      // try (45 -> 58): 59 a/Pl
   }

   public static void H(String var0) {
      S = var0;
   }

   public static String x() {
      return S;
   }

   static {
      long var0 = a ^ 33458125564171L;
      a();
      if (a<"Ý">(6582591702691784967L, var0) != null) {
         a<"Ý">("vqewO", 6583133756503390607L, var0);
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
         case 1 -> 17;
         case 2 -> 13;
         case 3 -> 44;
         case 4 -> 22;
         case 5 -> 27;
         case 6 -> 7;
         case 7 -> 18;
         case 8 -> 58;
         case 9 -> 2;
         case 10 -> 3;
         case 11 -> 25;
         case 12 -> 57;
         case 13 -> 15;
         case 14 -> 62;
         case 15 -> 54;
         case 16 -> 8;
         case 17 -> 46;
         case 18 -> 33;
         case 19 -> 14;
         case 20 -> 0;
         case 21 -> 43;
         case 22 -> 34;
         case 23 -> 5;
         case 24 -> 48;
         case 25 -> 12;
         case 26 -> 42;
         case 27 -> 37;
         case 28 -> 11;
         case 29 -> 52;
         case 30 -> 23;
         case 31 -> 32;
         case 32 -> 55;
         case 33 -> 49;
         case 34 -> 4;
         case 35 -> 6;
         case 36 -> 38;
         case 37 -> 39;
         case 38 -> 63;
         case 39 -> 21;
         case 40 -> 19;
         case 41 -> 41;
         case 42 -> 36;
         case 43 -> 56;
         case 44 -> 9;
         case 45 -> 61;
         case 46 -> 16;
         case 47 -> 53;
         case 48 -> 50;
         case 49 -> 24;
         case 50 -> 35;
         case 51 -> 40;
         case 52 -> 26;
         case 53 -> 29;
         case 54 -> 1;
         case 55 -> 59;
         case 56 -> 51;
         case 57 -> 20;
         case 58 -> 28;
         case 59 -> 45;
         case 60 -> 30;
         case 61 -> 10;
         case 62 -> 60;
         default -> 47;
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
      b[0] = "~<kGd";
      b[1] = "w\f( yE|\u00039o\u0004]o\u00040&";
      b[2] = void.class;
      c[2] = "java/lang/Void";
      b[3] = "\u0019rC\r";
      b[4] = int.class;
      c[4] = "java/lang/Integer";
      b[5] = "\u007fz`-";
      b[6] = "92K0";
      b[7] = "\u001a]7s";
      b[8] = "|]uX";
      b[9] = "\u000067\u00067";
      b[10] = boolean.class;
      c[10] = "java/lang/Boolean";
      b[11] = "]6k\u0001";
      b[12] = "\u007fVpWv\u000btYa\u0018\u0017\u0005\u007fReB";
      b[13] = "/;\u000e4\u0014V#8\nifhkQU3\fJ}i\u0014mZH";
      b[14] = "J\u0015) C-\bB~*$~p\u0010.\u007fK}\u0010W=\u007fV\u0014";
      b[15] = "A<x(6a\u0003f,G!\u0004F;v5.u\u000bn!'H9Afc!9t\u00141qG";
      b[16] = "\u0012(/S3WPr{<=2\u0011|y\u0003}@GnyLM";
      b[17] = "}]1b<w<\u0003g`R-F\u0002$r(2%K0d>O";
      b[18] = "<Q2nD&~\u000bf\u0001\\C:\u0006;`H$6\u0005?=:";
      b[19] = "4$n-8\"vs9'_a\u000e!ir0rnfzr-\u001b2pg\"-|>sc\u007f_";
      b[20] = "n?%;\u0018\\/as9v\u0016Uf+\u007fH\b>!&y\u001ad";
      b[21] = "}xwM!\bq{s\u0010S6A,.G.\u0004$uvPco";
      b[22] = "X\bo8Cf\r\u0001h%z{f\u0007,,\u0007u\u0003^t;J\u001eY]*y\u0016u\u001eP,+z";
      b[23] = "@VvtnI\u0002\f\"\u001bP,C\u0002 $ ^\u0015\u0010 k\u0010\u0015\u0005\u0000efs\\\u0011\u0016s\u001b";
      b[24] = "\u000fC=lh\u0016\u0003@91\u001a63\u0019bl!\u0018]\u0019l7&q";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, CEg.class.getClassLoader());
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
            var12 = b(850148023465208L, 0L);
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
            var23 = b(850148023465208L, 0L);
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
            var23 = b(850148023465208L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'R' && var8 != 220 && var8 != 'D' && var8 != 209) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'l') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 221) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'R') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 220) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'D') {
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
         throw new RuntimeException("a/CEg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
