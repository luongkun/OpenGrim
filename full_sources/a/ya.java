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

public enum ya {
   private static final long a = odd.aS(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[39];
   private static final String[] c = new String[39];

   public static ls V(ls param0, dL param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/ya.a J
      // 003: ldc2_w 85331305124474
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -7715518571324957036
      // 00b: lload 2
      // 00c: invokedynamic ò (JJ)[La/AY; bsm=a/ya.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: ldc2_w -7715363179390890524
      // 016: lload 2
      // 017: invokedynamic ä (JJ)[I bsm=a/ya.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01c: aload 1
      // 01d: ldc2_w -7715469463760172518
      // 020: lload 2
      // 021: invokedynamic ë (Ljava/lang/Object;JJ)La/CEO; bsm=a/ya.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: invokevirtual a/CEO.ordinal ()I
      // 029: iaload
      // 02a: tableswitch 26 1 3 46 50 56
      // 044: new java/lang/MatchException
      // 047: dup
      // 048: aconst_null
      // 049: aconst_null
      // 04a: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 04d: athrow
      // 04e: ldc2_w -7718424378654792176
      // 051: lload 2
      // 052: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/ya.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: athrow
      // 058: dconst_0
      // 059: goto 063
      // 05c: ldc2_w 0.5
      // 05f: goto 063
      // 062: dconst_1
      // 063: dstore 5
      // 065: aload 1
      // 066: ldc2_w -7715263342001519852
      // 069: lload 2
      // 06a: invokedynamic ë (Ljava/lang/Object;JJ)La/CJF; bsm=a/ya.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: astore 7
      // 071: dconst_0
      // 072: dstore 8
      // 074: aload 1
      // 075: ldc2_w -7715145401901143342
      // 078: lload 2
      // 079: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/ya.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: astore 10
      // 080: bipush 0
      // 081: istore 11
      // 083: iload 11
      // 085: aload 10
      // 087: invokeinterface java/util/List.size ()I 1
      // 08c: if_icmpge 0dc
      // 08f: dload 8
      // 091: aload 10
      // 093: iload 11
      // 095: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 09a: checkcast a/nr
      // 09d: ldc2_w -7715057909113863438
      // 0a0: lload 2
      // 0a1: invokedynamic ë (Ljava/lang/Object;JJ)D bsm=a/ya.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: aload 4
      // 0a8: ifnonnull 0e0
      // 0ab: invokestatic java/lang/Math.max (DD)D
      // 0ae: dstore 8
      // 0b0: aload 4
      // 0b2: iinc 11 1
      // 0b5: ifnull 083
      // 0b8: ldc2_w -7715710794607701557
      // 0bb: lload 2
      // 0bc: invokedynamic ò (JJ)Z bsm=a/ya.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: ifeq 0d2
      // 0c4: bipush 0
      // 0c5: goto 0d3
      // 0c8: ldc2_w -7718424378654792176
      // 0cb: lload 2
      // 0cc: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/ya.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: bipush 1
      // 0d3: ldc2_w -7714983317123448304
      // 0d6: lload 2
      // 0d7: invokedynamic ò (ZJJ)V bsm=a/ya.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: dload 8
      // 0de: dload 5
      // 0e0: dmul
      // 0e1: dstore 11
      // 0e3: aload 1
      // 0e4: ldc2_w -7715426392786575130
      // 0e7: lload 2
      // 0e8: invokedynamic ë (Ljava/lang/Object;JJ)La/sE; bsm=a/ya.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: aload 4
      // 0ef: ifnonnull 122
      // 0f2: ldc2_w -7718205046541266347
      // 0f5: lload 2
      // 0f6: invokedynamic ä (JJ)La/sE; bsm=a/ya.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: if_acmpeq 12e
      // 0fe: goto 10b
      // 101: ldc2_w -7718424378654792176
      // 104: lload 2
      // 105: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/ya.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: aload 1
      // 10c: ldc2_w -7715426392786575130
      // 10f: lload 2
      // 110: invokedynamic ë (Ljava/lang/Object;JJ)La/sE; bsm=a/ya.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: goto 122
      // 118: ldc2_w -7718424378654792176
      // 11b: lload 2
      // 11c: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/ya.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: athrow
      // 122: ldc2_w -7715623500680975231
      // 125: lload 2
      // 126: invokedynamic ä (JJ)La/sE; bsm=a/ya.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: if_acmpne 149
      // 12e: aload 7
      // 130: ldc2_w -7718155713285449906
      // 133: lload 2
      // 134: invokedynamic ë (Ljava/lang/Object;JJ)D bsm=a/ya.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: dload 5
      // 13b: dmul
      // 13c: goto 14a
      // 13f: ldc2_w -7718424378654792176
      // 142: lload 2
      // 143: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/ya.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: athrow
      // 149: dconst_0
      // 14a: dstore 13
      // 14c: dload 11
      // 14e: dload 13
      // 150: invokestatic java/lang/Math.max (DD)D
      // 153: dstore 15
      // 155: aload 0
      // 156: aload 7
      // 158: ldc2_w -7718261619368168434
      // 15b: lload 2
      // 15c: invokedynamic ë (Ljava/lang/Object;JJ)D bsm=a/ya.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: dload 5
      // 163: dmul
      // 164: dload 15
      // 166: invokestatic java/lang/Math.max (DD)D
      // 169: aload 7
      // 16b: ldc2_w -7718528533722235198
      // 16e: lload 2
      // 16f: invokedynamic ë (Ljava/lang/Object;JJ)D bsm=a/ya.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: dload 5
      // 176: dmul
      // 177: dload 15
      // 179: invokestatic java/lang/Math.max (DD)D
      // 17c: aload 7
      // 17e: ldc2_w -7718094434806027040
      // 181: lload 2
      // 182: invokedynamic ë (Ljava/lang/Object;JJ)D bsm=a/ya.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: dload 5
      // 189: dmul
      // 18a: dload 15
      // 18c: invokestatic java/lang/Math.max (DD)D
      // 18f: aload 7
      // 191: ldc2_w -7718606420105730806
      // 194: lload 2
      // 195: invokedynamic ë (Ljava/lang/Object;JJ)D bsm=a/ya.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: dload 5
      // 19c: dmul
      // 19d: dload 15
      // 19f: invokestatic java/lang/Math.max (DD)D
      // 1a2: ldc2_w -7715212554086831644
      // 1a5: lload 2
      // 1a6: invokedynamic ë (Ljava/lang/Object;DDDDJJ)La/ls; bsm=a/ya.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: areturn
      // try (8 -> 24): 24 java/lang/MatchException
      // try (67 -> 73): 73 java/lang/MatchException
      // try (85 -> 95): 96 java/lang/MatchException
      // try (91 -> 104): 105 java/lang/MatchException
      // try (109 -> 120): 120 java/lang/MatchException
   }

   static {
      long var0 = a ^ 9729931356014L;
      a();
   }

   private static MatchException a(MatchException var0) {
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
         case 0 -> 45;
         case 1 -> 54;
         case 2 -> 41;
         case 3 -> 59;
         case 4 -> 19;
         case 5 -> 43;
         case 6 -> 57;
         case 7 -> 28;
         case 8 -> 63;
         case 9 -> 17;
         case 10 -> 29;
         case 11 -> 38;
         case 12 -> 13;
         case 13 -> 0;
         case 14 -> 25;
         case 15 -> 31;
         case 16 -> 32;
         case 17 -> 20;
         case 18 -> 52;
         case 19 -> 37;
         case 20 -> 10;
         case 21 -> 51;
         case 22 -> 40;
         case 23 -> 24;
         case 24 -> 61;
         case 25 -> 21;
         case 26 -> 58;
         case 27 -> 18;
         case 28 -> 55;
         case 29 -> 56;
         case 30 -> 46;
         case 31 -> 23;
         case 32 -> 9;
         case 33 -> 33;
         case 34 -> 2;
         case 35 -> 3;
         case 36 -> 7;
         case 37 -> 62;
         case 38 -> 48;
         case 39 -> 47;
         case 40 -> 39;
         case 41 -> 11;
         case 42 -> 49;
         case 43 -> 35;
         case 44 -> 14;
         case 45 -> 5;
         case 46 -> 42;
         case 47 -> 60;
         case 48 -> 27;
         case 49 -> 26;
         case 50 -> 22;
         case 51 -> 6;
         case 52 -> 53;
         case 53 -> 4;
         case 54 -> 1;
         case 55 -> 15;
         case 56 -> 12;
         case 57 -> 30;
         case 58 -> 44;
         case 59 -> 34;
         case 60 -> 8;
         case 61 -> 50;
         case 62 -> 36;
         default -> 16;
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
      b[0] = "]?I2";
      b[1] = "*D*x\u0007\u0000_d!w\u0016O>j*|\u0012\u0015J";
      b[2] = "\u0002\u00013^@,b";
      b[3] = " N-\f";
      b[4] = double.class;
      c[4] = "java/lang/Double";
      b[5] = ";-l\u007f";
      b[6] = "}\u0018DA#Oc\u0010^\u000eASd\r";
      b[7] = "J-=I";
      b[8] = "TT\u0001$";
      b[9] = boolean.class;
      c[9] = "java/lang/Boolean";
      b[10] = void.class;
      c[10] = "java/lang/Void";
      b[11] = "=S\u0013c/";
      b[12] = "Kd\u0016\u0012";
      b[13] = "=\"&W";
      b[14] = "\u0017d";
      b[15] = "\u0007s=\u001c!";
      b[16] = "/~\u001eO";
      b[17] = ";\u000e\ni+\u000e[";
      b[18] = "\u0012 \u001dkVW\u0019/\f$5Z\f\"\u0003O\u0000X\u001d1\u001fc\u0017U";
      b[19] = "%\r4vYc.\u0002%98m%\t!c";
      b[20] = "HP\u001b\u0014t>I[CTI\u0010r\u0004\u001b\u0010 &\u000fYVTq^I\u000e\u0017D1#\u0014CS\u0015IeC\u0002CU48\u000eF\u0012-roOVRP/\"\u000b\u0007*\u0017&oK\u0002J\u0016-7\u000b?";
      b[21] = "\u001d\u000bQ\t5eTB\u0011\u001e\\gErVS#}KK\u0014\r5{&";
      b[22] = "\u0014xz}\u0010wR-c|!woG8=\u001cwQ:epX&)";
      b[23] = "8I9'`\u0017|G9,\u001f\u0015\u0005\u00064=r\fd]j2tm:\u0001o/p\u000fnTi$\u001f";
      b[24] = "B/\u000e\u001aQ\u0010\u000bfN\r8 $V\n\u000e\\\rC1^OD\\y";
      b[25] = "+v\".!\u0011b?b9H(]\u000f)+x\u0007vw):x\u000b\u0010";
      b[26] = "0x`\u007fCx9:(.#e\u00011%(Eykf=\u007fJ";
      b[27] = "$_uU\u001c9m\u00165Bu\u0003|&'Q\u000e&x]>II<\u001f";
      b[28] = "E\u0006g\u0001\u0001\u0001NR|0Ac[\u001d>\u000e\u0005\u001eDS90\u0005\fW\u0012zO\u0004\fY\u0003\u0003";
      b[29] = "b\u0007\u0013E\u0005z&\t\u0013Nz`_H\u001e_\u0017a>\u0013@P\u0011\u0000";
      b[30] = "@\b\u001e)\u0003\u0017@\u0019\u001e%e\u000epXNs\u000f\t\bX_s\u0003";
      b[31] = "AA_!\u00037\u001aGZ&z0+N\u0000&\u0007/QKRq\u000bU";
      b[32] = "'f~ZtL>~9@\u0013k\u0002\u0007>\b.^6zcEj\u000fN";
      b[33] = "h-#E1`h<#IW@X}s\u001f=~ }b\u001f1";
      b[34] = "v:nLkQo\")V\fv\u001f`$\u0012eRb=iV4*";
      b[35] = "\u0019\u001de\u00119\u0002\u0000\u0005\"\u000b^%M|%Cc\u0010\b\u0001x\u000e'Ap";
      b[36] = "Olo;WEVt(!0bo\r/i\rW^pr$I\u0006&";
      b[37] = "Kd\u0018$%lR|_>BKi\u0005Xv\u007f~Zx\u0005;;/\"";
      b[38] = "\u000b]5Bb\u0007\u0000\t.s6e\u0002YiM`\u0004S\u00062O_\u000e\t\u0001oL>_VZms";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, ya.class.getClassLoader());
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
            var12 = b(1385219526545851L, 0L);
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
            var23 = b(1385219526545851L, 0L);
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
            var23 = b(1385219526545851L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Y' && var8 != 246 && var8 != 228 && var8 != 217) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 235) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 242) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 246) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 228) {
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
         throw new RuntimeException("a/ya" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
