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

public class Ar {
   private static String[] b;
   private static final long a = odd.zE(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[25];
   private static final String[] d = new String[25];

   public static boolean w() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Ar.a J
      // 03: ldc2_w 25541074499642
      // 06: lxor
      // 07: lstore 0
      // 08: lload 0
      // 09: dup2
      // 0a: ldc2_w 32984772286195
      // 0d: lxor
      // 0e: lstore 2
      // 0f: pop2
      // 10: ldc2_w 5119528362606002722
      // 13: lload 0
      // 14: invokedynamic l (JJ)[Ljava/lang/String; bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: ldc2_w 5118674707917531002
      // 1c: lload 0
      // 1d: invokedynamic l (JJ)La/ia; bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: ldc2_w 5118776112682929763
      // 25: lload 0
      // 26: invokedynamic ì (Ljava/lang/Object;JJ)La/eq; bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: astore 5
      // 2d: astore 4
      // 2f: aload 5
      // 31: ldc2_w 5120531593771779373
      // 34: lload 0
      // 35: invokedynamic ì (Ljava/lang/Object;JJ)Z bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: aload 4
      // 3c: ifnull 9b
      // 3f: ifne 9a
      // 42: goto 4f
      // 45: ldc2_w 5118747998498413589
      // 48: lload 0
      // 49: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 5
      // 51: ldc2_w 5120462019369310184
      // 54: lload 0
      // 55: invokedynamic ì (Ljava/lang/Object;JJ)La/CT; bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: lload 2
      // 5b: dup2_x1
      // 5c: pop2
      // 5d: bipush 2
      // 5e: anewarray 4
      // 61: dup_x1
      // 62: swap
      // 63: bipush 1
      // 64: swap
      // 65: aastore
      // 66: dup_x2
      // 67: dup_x2
      // 68: pop
      // 69: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6c: bipush 0
      // 6d: swap
      // 6e: aastore
      // 6f: ldc2_w 5120433282977730634
      // 72: lload 0
      // 73: invokedynamic l (Ljava/lang/Object;JJ)Z bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: aload 4
      // 7a: ifnull 9b
      // 7d: goto 8a
      // 80: ldc2_w 5118747998498413589
      // 83: lload 0
      // 84: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: ifeq 9e
      // 8d: goto 9a
      // 90: ldc2_w 5118747998498413589
      // 93: lload 0
      // 94: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: athrow
      // 9a: bipush 1
      // 9b: goto 9f
      // 9e: bipush 0
      // 9f: ireturn
      // try (21 -> 28): 29 a/Pl
      // try (27 -> 59): 60 a/Pl
      // try (33 -> 65): 66 a/Pl
   }

   public static boolean K(fS param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Ar.a J
      // 03: ldc2_w 109615935593137
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 115949385135224
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w 7315890201746743465
      // 13: lload 1
      // 14: invokedynamic l (JJ)[Ljava/lang/String; bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: ldc2_w 7314508859055818225
      // 1c: lload 1
      // 1d: invokedynamic l (JJ)La/ia; bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: ldc2_w 7314689439260978408
      // 25: lload 1
      // 26: invokedynamic ì (Ljava/lang/Object;JJ)La/eq; bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: astore 6
      // 2d: astore 5
      // 2f: aload 6
      // 31: aload 5
      // 33: ifnull 7b
      // 36: ldc2_w 7315250526351275363
      // 39: lload 1
      // 3a: invokedynamic ì (Ljava/lang/Object;JJ)La/CT; bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: lload 3
      // 40: dup2_x1
      // 41: pop2
      // 42: bipush 2
      // 43: anewarray 4
      // 46: dup_x1
      // 47: swap
      // 48: bipush 1
      // 49: swap
      // 4a: aastore
      // 4b: dup_x2
      // 4c: dup_x2
      // 4d: pop
      // 4e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 51: bipush 0
      // 52: swap
      // 53: aastore
      // 54: ldc2_w 7315000807180645057
      // 57: lload 1
      // 58: invokedynamic l (Ljava/lang/Object;JJ)Z bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: ifeq 79
      // 60: goto 6d
      // 63: ldc2_w 7314416048352427678
      // 66: lload 1
      // 67: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: bipush 1
      // 6e: ireturn
      // 6f: ldc2_w 7314416048352427678
      // 72: lload 1
      // 73: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: aload 6
      // 7b: ldc2_w 7315179303269148582
      // 7e: lload 1
      // 7f: invokedynamic ì (Ljava/lang/Object;JJ)Z bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: aload 5
      // 86: ifnull b3
      // 89: ifeq cc
      // 8c: goto 99
      // 8f: ldc2_w 7314416048352427678
      // 92: lload 1
      // 93: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: athrow
      // 99: ldc2_w 7315429740686603103
      // 9c: lload 1
      // 9d: invokedynamic l (JJ)La/UY; bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: aload 0
      // a3: invokevirtual a/UY.W (La/fS;)Z
      // a6: goto b3
      // a9: ldc2_w 7314416048352427678
      // ac: lload 1
      // ad: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: athrow
      // b3: aload 5
      // b5: ifnull c9
      // b8: ifne cc
      // bb: goto c8
      // be: ldc2_w 7314416048352427678
      // c1: lload 1
      // c2: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c7: athrow
      // c8: bipush 1
      // c9: goto cd
      // cc: bipush 0
      // cd: ireturn
      // try (21 -> 48): 49 a/Pl
      // try (24 -> 55): 55 a/Pl
      // try (60 -> 66): 67 a/Pl
      // try (65 -> 76): 77 a/Pl
      // try (81 -> 84): 85 a/Pl
   }

   private static boolean p(Object[] param0) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast a/CT
      // 11: astore 3
      // 12: pop
      // 13: getstatic a/Ar.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: ldc2_w -5850413067291399199
      // 1c: lload 1
      // 1d: invokedynamic l (JJ)[Ljava/lang/String; bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 4
      // 24: aload 3
      // 25: ldc2_w -5851282858991567031
      // 28: lload 1
      // 29: invokedynamic ì (Ljava/lang/Object;JJ)Z bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: aload 4
      // 30: ifnull c9
      // 33: ifne bb
      // 36: goto 43
      // 39: ldc2_w -5851744321889585706
      // 3c: lload 1
      // 3d: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: aload 3
      // 44: lload 1
      // 45: lconst_1
      // 46: lcmp
      // 47: iflt 83
      // 4a: aload 4
      // 4c: ifnull 83
      // 4f: goto 5c
      // 52: ldc2_w -5851744321889585706
      // 55: lload 1
      // 56: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: ldc2_w -5850866096343641647
      // 5f: lload 1
      // 60: invokedynamic j (JJ)La/CT; bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: if_acmpeq bb
      // 68: goto 75
      // 6b: ldc2_w -5851744321889585706
      // 6e: lload 1
      // 6f: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: athrow
      // 75: aload 3
      // 76: goto 83
      // 79: ldc2_w -5851744321889585706
      // 7c: lload 1
      // 7d: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: aload 4
      // 85: ifnull af
      // 88: ldc2_w -5850926935327137273
      // 8b: lload 1
      // 8c: invokedynamic j (JJ)La/CT; bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: if_acmpeq bb
      // 94: goto a1
      // 97: ldc2_w -5851744321889585706
      // 9a: lload 1
      // 9b: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: athrow
      // a1: aload 3
      // a2: goto af
      // a5: ldc2_w -5851744321889585706
      // a8: lload 1
      // a9: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: athrow
      // af: ldc2_w -5851640722411224537
      // b2: lload 1
      // b3: invokedynamic j (JJ)La/CT; bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8: if_acmpne cc
      // bb: bipush 1
      // bc: goto c9
      // bf: ldc2_w -5851744321889585706
      // c2: lload 1
      // c3: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ar.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c8: athrow
      // c9: goto cd
      // cc: bipush 0
      // cd: ireturn
      // try (21 -> 28): 29 a/Pl
      // try (27 -> 40): 41 a/Pl
      // try (33 -> 49): 50 a/Pl
      // try (45 -> 55): 56 a/Pl
      // try (60 -> 66): 67 a/Pl
      // try (62 -> 72): 73 a/Pl
      // try (77 -> 82): 83 a/Pl
   }

   public static void h(String[] var0) {
      b = var0;
   }

   public static String[] z() {
      return b;
   }

   static {
      long var0 = a ^ 720086318660L;
      a();
      if (a<"l">(4715867454352000092L, var0) == null) {
         a<"l">(new String[4], 4715334786737211269L, var0);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 58;
         case 1 -> 0;
         case 2 -> 9;
         case 3 -> 11;
         case 4 -> 3;
         case 5 -> 41;
         case 6 -> 39;
         case 7 -> 63;
         case 8 -> 38;
         case 9 -> 33;
         case 10 -> 28;
         case 11 -> 27;
         case 12 -> 32;
         case 13 -> 23;
         case 14 -> 62;
         case 15 -> 7;
         case 16 -> 21;
         case 17 -> 44;
         case 18 -> 26;
         case 19 -> 61;
         case 20 -> 51;
         case 21 -> 46;
         case 22 -> 37;
         case 23 -> 5;
         case 24 -> 49;
         case 25 -> 13;
         case 26 -> 24;
         case 27 -> 35;
         case 28 -> 52;
         case 29 -> 60;
         case 30 -> 53;
         case 31 -> 18;
         case 32 -> 45;
         case 33 -> 36;
         case 34 -> 47;
         case 35 -> 59;
         case 36 -> 15;
         case 37 -> 54;
         case 38 -> 55;
         case 39 -> 20;
         case 40 -> 56;
         case 41 -> 10;
         case 42 -> 14;
         case 43 -> 17;
         case 44 -> 50;
         case 45 -> 19;
         case 46 -> 4;
         case 47 -> 8;
         case 48 -> 1;
         case 49 -> 40;
         case 50 -> 48;
         case 51 -> 30;
         case 52 -> 43;
         case 53 -> 57;
         case 54 -> 6;
         case 55 -> 29;
         case 56 -> 31;
         case 57 -> 12;
         case 58 -> 2;
         case 59 -> 16;
         case 60 -> 42;
         case 61 -> 25;
         case 62 -> 34;
         default -> 22;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "W@Rf";
      c[1] = "ZY\",rH/y)#c\u0007Ra:$jN:";
      c[2] = void.class;
      d[2] = "java/lang/Void";
      c[3] = "Ob\u0001\u00071\u0019:B\n\b VGZ\u0019\u000f)\u001f/";
      c[4] = "G\u000f\u00172";
      c[5] = "rty\n";
      c[6] = "YT0\f";
      c[7] = "\f]i~\u0006My}bq\u0017\u0002\u0018siz\u0013Xl";
      c[8] = boolean.class;
      d[8] = "java/lang/Boolean";
      c[9] = "Jq\u0006s";
      c[10] = "\teOF";
      c[11] = ">r \u000f<\u00035}1@]\r>v5\u001a";
      c[12] = ",DEZ4\u0001u\u000f\u001fK\n|\u0016\u000fU[j\u0004-V\u001e\u0001{:";
      c[13] = "=1)\u0003\u001c#0o|3H\u001ao.0YSvmm}P!!+,'AM#ha.3";
      c[14] = "r\b\u0017#Hf+CM2v2HE\u000e%\u0006?4\u0012Oz\u0015]";
      c[15] = ")z623\u0005'z6oP\u001c\u0017%+-3\u0006w++-n";
      c[16] = "9$\u000eH3[4z[xnbj)\u0001\u0019kZa+W\b\u000e[ 9\u0005\u001e?R3*\u000ex";
      c[17] = "w\u000e\u001f\u0014\u007f!y\u000e\u001fI\u001c\u000fIQ\u0002\u000b\u007f\")_\u0002\u000b\"";
      c[18] = "\u001b^h\u000b1\u001c\u0015^hVR\u0017%\u0001u\u00141\u001fE\u000fu\u0014l";
      c[19] = "\u0019gQ5K0H;\b7$1&e\b1D:C4ThFU";
      c[20] = "n\u000f8^\u00171`\u000f8\u0003t5PS'V\u001a<i_;\u0006\u001bQ";
      c[21] = "\\8\u0003\u001eL:QfV.\t\u0003\bb\u0003I\u0015mZb\u001eRq>V3\tCH2Jc\b.";
      c[22] = "Ne:eg:\u0019$ev\u0005\u001er#=if%\u0012-=i;F";
      c[23] = ">kI\u0012\r~i*\u0016\u0001oe\u0002.L\t\u0001o;\"PY\u0000\u0002";
      c[24] = "JjdSQ3G41c\u001e\n\u0019gk\u0002\t2\u0012e=\u0013l";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, Ar.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(816945668460411L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(816945668460411L, 0L);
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
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(816945668460411L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'K' && var8 != 163 && var8 != 'j' && var8 != 'D') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 236) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'l') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'K') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 163) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'j') {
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
         throw new RuntimeException("a/Ar" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
