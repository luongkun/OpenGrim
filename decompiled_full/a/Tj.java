package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

class Tj extends Tf {
   private final Ra e;
   final qM this$0;
   private static final long a = odd.KI(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final Object[] f = new Object[27];
   private static final String[] g = new String[27];

   private Tj(qM var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
      this.e = new Ra(0.0F, 0.0F, 0.0F, 0.0F);
   }

   @Override
   public void F(_F param1, float param2, float param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Tj.a J
      // 003: ldc2_w 25446528935987
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w 6016922878906861123
      // 00c: lload 4
      // 00e: invokedynamic ú (JJ)[I bsm=a/Tj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: aload 0
      // 014: getfield a/Tj.this$0 La/qM;
      // 017: ldc2_w 6016846942164315239
      // 01a: lload 4
      // 01c: invokedynamic ó (Ljava/lang/Object;JJ)La/MW; bsm=a/Tj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ldc2_w 6017709851692886059
      // 024: lload 4
      // 026: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/Tj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: checkcast a/nB
      // 02e: astore 7
      // 030: astore 6
      // 032: aload 7
      // 034: aload 6
      // 036: ifnull 04d
      // 039: ifnonnull 04b
      // 03c: goto 04a
      // 03f: ldc2_w 6017545800463500285
      // 042: lload 4
      // 044: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: athrow
      // 04a: return
      // 04b: aload 7
      // 04d: bipush 0
      // 04e: anewarray 77
      // 051: invokevirtual a/nB.S ([Ljava/lang/Object;)La/x5;
      // 054: astore 8
      // 056: aload 0
      // 057: getfield a/Tj.e La/Ra;
      // 05a: fconst_0
      // 05b: fconst_0
      // 05c: fload 2
      // 05d: fload 3
      // 05e: ldc2_w 6017916686370584718
      // 061: lload 4
      // 063: invokedynamic ì (Ljava/lang/Object;FFFFJJ)V bsm=a/Tj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: aload 8
      // 06a: ldc2_w 6017755152541829852
      // 06d: lload 4
      // 06f: invokedynamic ì (Ljava/lang/Object;JJ)F bsm=a/Tj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: pop
      // 075: aload 8
      // 077: aload 6
      // 079: ifnull 0bf
      // 07c: instanceof a/R0
      // 07f: ifeq 0af
      // 082: goto 090
      // 085: ldc2_w 6017545800463500285
      // 088: lload 4
      // 08a: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: athrow
      // 090: aload 8
      // 092: checkcast a/R0
      // 095: astore 9
      // 097: aload 6
      // 099: aload 9
      // 09b: aload 1
      // 09c: aload 0
      // 09d: getfield a/Tj.e La/Ra;
      // 0a0: aconst_null
      // 0a1: bipush 1
      // 0a2: ldc2_w 6017600240424271704
      // 0a5: lload 4
      // 0a7: invokedynamic ì (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/Tj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: ifnonnull 164
      // 0af: aload 8
      // 0b1: goto 0bf
      // 0b4: ldc2_w 6017545800463500285
      // 0b7: lload 4
      // 0b9: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: aload 6
      // 0c1: ifnull 115
      // 0c4: instanceof a/C1
      // 0c7: ifeq 105
      // 0ca: goto 0d8
      // 0cd: ldc2_w 6017545800463500285
      // 0d0: lload 4
      // 0d2: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: aload 8
      // 0da: checkcast a/C1
      // 0dd: astore 10
      // 0df: aload 6
      // 0e1: aload 10
      // 0e3: aload 1
      // 0e4: aload 0
      // 0e5: getfield a/Tj.e La/Ra;
      // 0e8: aload 0
      // 0e9: getfield a/Tj.this$0 La/qM;
      // 0ec: ldc2_w 6017847109237951533
      // 0ef: lload 4
      // 0f1: invokedynamic ó (Ljava/lang/Object;JJ)La/Ra; bsm=a/Tj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: aconst_null
      // 0f7: bipush 1
      // 0f8: ldc2_w 6017386374428833045
      // 0fb: lload 4
      // 0fd: invokedynamic ì (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/Tj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: ifnonnull 164
      // 105: aload 8
      // 107: goto 115
      // 10a: ldc2_w 6017545800463500285
      // 10d: lload 4
      // 10f: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: aload 6
      // 117: ifnull 13e
      // 11a: instanceof a/eV
      // 11d: ifeq 164
      // 120: goto 12e
      // 123: ldc2_w 6017545800463500285
      // 126: lload 4
      // 128: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: aload 8
      // 130: goto 13e
      // 133: ldc2_w 6017545800463500285
      // 136: lload 4
      // 138: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/Tj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: athrow
      // 13e: checkcast a/eV
      // 141: astore 11
      // 143: aload 11
      // 145: aload 1
      // 146: aload 0
      // 147: getfield a/Tj.e La/Ra;
      // 14a: aload 0
      // 14b: getfield a/Tj.this$0 La/qM;
      // 14e: ldc2_w 6017847109237951533
      // 151: lload 4
      // 153: invokedynamic ó (Ljava/lang/Object;JJ)La/Ra; bsm=a/Tj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: aconst_null
      // 159: bipush 1
      // 15a: ldc2_w 6017079563906715654
      // 15d: lload 4
      // 15f: invokedynamic ì (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/Tj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: return
      // try (18 -> 22): 23 a/Pl
      // try (33 -> 52): 53 a/Pl
      // try (60 -> 72): 73 a/Pl
      // try (77 -> 81): 82 a/Pl
      // try (89 -> 106): 107 a/Pl
      // try (111 -> 115): 116 a/Pl
      // try (113 -> 121): 122 a/Pl
   }

   @Override
   public String toString() {
      long var1 = a ^ 108273795195957L;
      return b;
   }

   static {
      b();
      long var0 = a ^ 139489865583589L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("¥£öùmé\u0083\u00ad\u0007EÂX\u0011»Á\u0099".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
   }

   private static Pl a(Pl var0) {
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

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 44;
         case 1 -> 60;
         case 2 -> 41;
         case 3 -> 10;
         case 4 -> 58;
         case 5 -> 59;
         case 6 -> 40;
         case 7 -> 56;
         case 8 -> 20;
         case 9 -> 8;
         case 10 -> 63;
         case 11 -> 53;
         case 12 -> 62;
         case 13 -> 54;
         case 14 -> 36;
         case 15 -> 23;
         case 16 -> 55;
         case 17 -> 47;
         case 18 -> 45;
         case 19 -> 52;
         case 20 -> 4;
         case 21 -> 16;
         case 22 -> 0;
         case 23 -> 26;
         case 24 -> 1;
         case 25 -> 6;
         case 26 -> 11;
         case 27 -> 32;
         case 28 -> 38;
         case 29 -> 34;
         case 30 -> 43;
         case 31 -> 49;
         case 32 -> 61;
         case 33 -> 33;
         case 34 -> 39;
         case 35 -> 13;
         case 36 -> 24;
         case 37 -> 3;
         case 38 -> 37;
         case 39 -> 29;
         case 40 -> 31;
         case 41 -> 18;
         case 42 -> 30;
         case 43 -> 17;
         case 44 -> 7;
         case 45 -> 19;
         case 46 -> 25;
         case 47 -> 28;
         case 48 -> 51;
         case 49 -> 2;
         case 50 -> 22;
         case 51 -> 27;
         case 52 -> 48;
         case 53 -> 50;
         case 54 -> 42;
         case 55 -> 14;
         case 56 -> 9;
         case 57 -> 46;
         case 58 -> 12;
         case 59 -> 5;
         case 60 -> 57;
         case 61 -> 15;
         case 62 -> 21;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      f[0] = "<\u0019!\u001c";
      f[1] = float.class;
      g[1] = "java/lang/Float";
      f[2] = void.class;
      g[2] = "java/lang/Void";
      f[3] = "\u001f\u0003\u000e\u0007";
      f[4] = "E@";
      f[5] = "C`NO";
      f[6] = "o?\u000fK";
      f[7] = "TvDC";
      f[8] = "^?H*";
      f[9] = "J\u0018\nm";
      f[10] = boolean.class;
      g[10] = "java/lang/Boolean";
      f[11] = "Lds\r";
      f[12] = "\u0003o\u001aU";
      f[13] = "\u0002|[Z";
      f[14] = "\u000514q";
      f[15] = "TeT>";
      f[16] = "+2;\u0019^( =*V?&+6.\f";
      f[17] = "\u001aBBM;=I\f\u0015\nAN%\u000e\n\fpzKN\u0019\n \u0007E_\u001f\u0004/x\u001fR\u00195!k@\u0002\u0014J{fF3DR8yK\u0003\u0016Q8?%\f\u0010G.bHACX \u0007\u001cS\u0003Z1=GY\u0006WA";
      f[18] = "pKDZu<'Y\u001aQI\u0007@\u001bPXx3.[C^(N JEP'1zGCaw)9XNQ%*9\u001e ^#</CM\u0013p#!&\u0019\u00010!0\u001cB\u000b5,@";
      f[19] = "'3\u0018t\u0001;n'\r}e)\u0016n\u0011h\t%df\rv\u0003@''\fa\u00002/;\u0012ke";
      f[20] = "\u0011\u0006cRa\u0017\u0004\u0002m\u0005\u000e^x\u00155Wa\\\u0017\u00052\u000b\u000e";
      f[21] = "b;gv0l8a}`_l^6fu9` clo?\u0005";
      f[22] = "\u001cB*%)vFO,\u00148\t\u0000\u0015p{=f\u0010\u0012,\u0014;2CA5{+5\u001f.3/xf\u0006A#($\t\u0000\u0015p{=f\u0010\u0012,\u0014~i\u0005A?.%c\u0000LO";
      f[23] = "8S\n#OOdP\\62^:+V7W\u001fmT\f:Q";
      f[24] = "h4:\u00070V0#n\u0004\u000fgRi7\u0014p\u0016n;5\u0015b)";
      f[25] = "\u00180\rg;YD3[rFH^H\rx#\\L!W\"9J";
      f[26] = "%~?H\\\nw~s\u000ea\u0018\u0018~sNP\u0017v>`H\u0000jx/fF\u000f\u0015\"\"`w\u0001\u0006}rm\b[\u000b{C=\u0010\u0018\u0014vso\u0013\u0018R\u0018|i\u0005\u000e\u000fu1:\u001a\u0000j!#z\u0018\u0011Pz)\u007f\u0015a";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Tj.class.getClassLoader());
            f[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(1178335020012281L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(1178335020012281L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(1178335020012281L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 243 && var8 != 181 && var8 != 'n' && var8 != 212) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 236) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 250) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 243) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 181) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'n') {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Tj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
