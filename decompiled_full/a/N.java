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
import java.util.function.UnaryOperator;

public sealed interface N extends pD permits sz, MU, Bc {
   long b = odd.tR(MethodHandles.lookup().lookupClass());
   Object[] h = new Object[32];
   String[] k = new String[32];

   static N H(pD param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/N.b J
      // 03: ldc2_w 72807267123350
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1144564279784923726
      // 0b: lload 1
      // 0c: invokedynamic h (JJ)[Ljava/lang/String; bsm=a/N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 38
      // 17: instanceof a/N
      // 1a: ifeq 40
      // 1d: goto 2a
      // 20: ldc2_w 1144482039525017510
      // 23: lload 1
      // 24: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: goto 38
      // 2e: ldc2_w 1144482039525017510
      // 31: lload 1
      // 32: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: checkcast a/N
      // 3b: astore 4
      // 3d: aload 4
      // 3f: areturn
      // 40: new java/lang/IllegalArgumentException
      // 43: dup
      // 44: aload 0
      // 45: invokeinterface a/pD.getClass ()Ljava/lang/Class; 1
      // 4a: invokevirtual java/lang/Class.getSimpleName ()Ljava/lang/String;
      // 4d: pop
      // 4e: aconst_null
      // 4f: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 52: athrow
      // try (8 -> 13): 14 java/lang/IllegalArgumentException
      // try (11 -> 19): 20 java/lang/IllegalArgumentException
   }

   default N q(UnaryOperator<od> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/N.b J
      // 003: ldc2_w 1706480418517
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 981069106307
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w -1035532560562807795
      // 014: lload 2
      // 015: invokedynamic h (JJ)[Ljava/lang/String; bsm=a/N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: aload 0
      // 01b: dup
      // 01c: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 01f: pop
      // 020: astore 7
      // 022: astore 6
      // 024: bipush 0
      // 025: istore 8
      // 027: aload 7
      // 029: aload 6
      // 02b: ifnonnull 0fa
      // 02e: iload 8
      // 030: invokedynamic typeSwitch (La/N;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ a/sz, a/MU, a/Bc ]
      // 035: tableswitch 37 0 2 57 111 195
      // 050: ldc2_w -1035467397007935003
      // 053: lload 2
      // 054: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: new java/lang/MatchException
      // 05d: dup
      // 05e: aconst_null
      // 05f: aconst_null
      // 060: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 063: athrow
      // 064: ldc2_w -1035467397007935003
      // 067: lload 2
      // 068: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: aload 7
      // 070: checkcast a/sz
      // 073: astore 9
      // 075: new a/Wi
      // 078: dup
      // 079: aload 0
      // 07a: ldc2_w -1034816329712490073
      // 07d: lload 2
      // 07e: invokedynamic H (Ljava/lang/Object;JJ)La/m; bsm=a/N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: aload 1
      // 084: aload 9
      // 086: ldc2_w -1034846232586342062
      // 089: lload 2
      // 08a: invokedynamic H (Ljava/lang/Object;JJ)La/od; bsm=a/N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: invokeinterface java/util/function/UnaryOperator.apply (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 094: checkcast a/od
      // 097: aconst_null
      // 098: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 09b: checkcast a/od
      // 09e: invokespecial a/Wi.<init> (La/m;La/od;)V
      // 0a1: goto 17d
      // 0a4: aload 7
      // 0a6: checkcast a/MU
      // 0a9: astore 10
      // 0ab: new a/MU
      // 0ae: dup
      // 0af: aload 10
      // 0b1: ldc2_w -1035227425978562720
      // 0b4: lload 2
      // 0b5: invokedynamic H (Ljava/lang/Object;JJ)La/m; bsm=a/N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: aload 10
      // 0bc: ldc2_w -1035687934425543463
      // 0bf: lload 2
      // 0c0: invokedynamic H (Ljava/lang/Object;JJ)La/dK; bsm=a/N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: aload 10
      // 0c7: ldc2_w -1034991845217563094
      // 0ca: lload 2
      // 0cb: invokedynamic H (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 0d5: aload 1
      // 0d6: lload 4
      // 0d8: invokedynamic apply (Ljava/util/function/UnaryOperator;J)Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/N.lambda$mapColors$0 (Ljava/util/function/UnaryOperator;JLa/b5;)La/b5;, (La/b5;)La/b5; ]
      // 0dd: invokeinterface java/util/stream/Stream.map (Ljava/util/function/Function;)Ljava/util/stream/Stream; 2
      // 0e2: invokeinterface java/util/stream/Stream.toList ()Ljava/util/List; 1
      // 0e7: aload 10
      // 0e9: ldc2_w -1035161190020330250
      // 0ec: lload 2
      // 0ed: invokedynamic H (Ljava/lang/Object;JJ)La/Gz; bsm=a/N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: invokespecial a/MU.<init> (La/m;La/dK;Ljava/util/List;La/Gz;)V
      // 0f5: goto 17d
      // 0f8: aload 7
      // 0fa: checkcast a/Bc
      // 0fd: astore 11
      // 0ff: new a/Bc
      // 102: dup
      // 103: aload 11
      // 105: ldc2_w -1035303644125641660
      // 108: lload 2
      // 109: invokedynamic H (Ljava/lang/Object;JJ)La/m; bsm=a/N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: aload 1
      // 10f: aload 11
      // 111: ldc2_w -1034749321995602657
      // 114: lload 2
      // 115: invokedynamic H (Ljava/lang/Object;JJ)La/od; bsm=a/N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: invokeinterface java/util/function/UnaryOperator.apply (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 11f: checkcast a/od
      // 122: aconst_null
      // 123: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 126: checkcast a/od
      // 129: aload 1
      // 12a: aload 11
      // 12c: ldc2_w -1035388199159440328
      // 12f: lload 2
      // 130: invokedynamic H (Ljava/lang/Object;JJ)La/od; bsm=a/N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: invokeinterface java/util/function/UnaryOperator.apply (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 13a: checkcast a/od
      // 13d: aconst_null
      // 13e: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 141: checkcast a/od
      // 144: aload 1
      // 145: aload 11
      // 147: ldc2_w -1034934904788973821
      // 14a: lload 2
      // 14b: invokedynamic H (Ljava/lang/Object;JJ)La/od; bsm=a/N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: invokeinterface java/util/function/UnaryOperator.apply (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 155: checkcast a/od
      // 158: aconst_null
      // 159: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 15c: checkcast a/od
      // 15f: aload 1
      // 160: aload 11
      // 162: ldc2_w -1035685850535731728
      // 165: lload 2
      // 166: invokedynamic H (Ljava/lang/Object;JJ)La/od; bsm=a/N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: invokeinterface java/util/function/UnaryOperator.apply (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 170: checkcast a/od
      // 173: aconst_null
      // 174: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 177: checkcast a/od
      // 17a: invokespecial a/Bc.<init> (La/m;La/od;La/od;La/od;La/od;)V
      // 17d: areturn
      // try (21 -> 27): 27 java/lang/IllegalArgumentException
      // try (24 -> 37): 37 java/lang/IllegalArgumentException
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
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 48;
         case 1 -> 52;
         case 2 -> 37;
         case 3 -> 46;
         case 4 -> 40;
         case 5 -> 59;
         case 6 -> 39;
         case 7 -> 1;
         case 8 -> 18;
         case 9 -> 26;
         case 10 -> 41;
         case 11 -> 3;
         case 12 -> 15;
         case 13 -> 50;
         case 14 -> 49;
         case 15 -> 14;
         case 16 -> 2;
         case 17 -> 51;
         case 18 -> 24;
         case 19 -> 20;
         case 20 -> 47;
         case 21 -> 8;
         case 22 -> 17;
         case 23 -> 54;
         case 24 -> 27;
         case 25 -> 57;
         case 26 -> 25;
         case 27 -> 12;
         case 28 -> 28;
         case 29 -> 45;
         case 30 -> 5;
         case 31 -> 32;
         case 32 -> 6;
         case 33 -> 60;
         case 34 -> 31;
         case 35 -> 58;
         case 36 -> 36;
         case 37 -> 62;
         case 38 -> 38;
         case 39 -> 11;
         case 40 -> 0;
         case 41 -> 9;
         case 42 -> 29;
         case 43 -> 53;
         case 44 -> 34;
         case 45 -> 16;
         case 46 -> 10;
         case 47 -> 4;
         case 48 -> 61;
         case 49 -> 22;
         case 50 -> 56;
         case 51 -> 42;
         case 52 -> 19;
         case 53 -> 55;
         case 54 -> 44;
         case 55 -> 23;
         case 56 -> 21;
         case 57 -> 43;
         case 58 -> 33;
         case 59 -> 63;
         case 60 -> 7;
         case 61 -> 30;
         case 62 -> 13;
         default -> 35;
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

      k[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      h[0] = "L'\\Fk";
      h[1] = "E\u00193EV\u000f098JG@M!+MN\t%";
      h[2] = ".}+";
      h[3] = "OU<DOVDZ-\u000b(VIQ-D\r{WS?H\u0004TQq2F\u0004JQ]%K";
      h[4] = "[#R%";
      h[5] = "\u001f2J1";
      h[6] = " <N";
      h[7] = "CL%*";
      h[8] = "6\u001a\u0006\u000f";
      h[9] = "=\u000eY\u0012";
      h[10] = ":v<\n";
      h[11] = "R\u0011\u001c\u0015$BL\u0019\u0006ZF^K\u0004";
      h[12] = "h\u0011;x";
      h[13] = double.class;
      k[13] = "java/lang/Double";
      h[14] = "pj\u0017.*%nb\rab%th\u0015&k>4^\u000f.v)U{\u0004=e$uy";
      h[15] = "\u001c.4QqH\u0017!%\u001e\u0010F\u001c*!D";
      h[16] = "\u000eGM\u0015>j[\u0007@/\"\u0012F\u0005X\u0013(#X\u0010Q/";
      h[17] = "D\u007fn\u0016\bv\u0019||Mkr}!0\u001eZcLe4\u001aP\u001bG'5\u0016\u0013*\u0003#1\u001ck";
      h[18] = ",&\u0001;a`/9^&_^kI\u00032:x)\"E45w\u0017";
      h[19] = "6qNB\u001a[5n\u0011_$Rwy\u000fB^Vls\f/\u0018Q`|JVENp~w";
      h[20] = "\u001dG&H)f\\Ys\nCM\\\"q\u0010&v\u0013I7\u0016)y-";
      h[21] = "\u0016\u001c~i\rZQ\u0018thn\nur%d\b^K\u0018'h\u0012\r+";
      h[22] = "e~7i\u0000Jfaht>t8\u00115`[R`zsfT]^";
      h[23] = "\\\u00144\"b@\u0001\u0017&y\u0001TeA'(8H\t\u0010gn?-\\\u00144\"b@\u0001\u0017&y\u0001";
      h[24] = "i`\u0012}Z\\j\u007fM`db \u000f\u0010t\u0001DldVr\u000eKR";
      h[25] = "\u0006i1}\u001b\u0015\u0007),ee\t8)+z\fUSo-u\u0003k";
      h[26] = "p\u0000'\u0005x\u0000-\u00035^\u001b\u00153\u0003=Ya\u0011(\t>4'\u0016$\u0006xMz\t4\u0004E";
      h[27] = "%P$=hv&O{ VH@?&43n T`2<a\u001e";
      h[28] = "GhGu./\u0000lMtMm\u0000aYw7i\u001bkZ\u001aqn\u0017d\u001cc,q\u0007f!";
      h[29] = "38Q]\u0005ut<[\\f7aV\bY\u0001=qlEI\u0018%\u000e";
      h[30] = "J\u0000;\u0012\u007f\u0006\u000b\u001enP\u0015!\"efOh\u000f\u0019\u0007+S%\u001az";
      h[31] = "/\u0001R*,eh\u0005X+O:Eo\u0004z7f~_\b~vf\u0012";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, N.class.getClassLoader());
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            h[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  h[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1083120922592720L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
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
            h[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1083120922592720L, 0L);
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
                  h[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1083120922592720L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 211 && var8 != 'p' && var8 != 198 && var8 != 204) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'H') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'h') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 211) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'p') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 198) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/N" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
