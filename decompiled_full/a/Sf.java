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

class Sf extends Ss {
   private String i;
   final qq this$0;
   private static final long a = odd.UL(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final Object[] c = new Object[25];
   private static final String[] d = new String[25];

   private Sf(qq var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
      this.i = "";
   }

   @Override
   protected boolean F(_F param1, ME param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Sf.a J
      // 03: ldc2_w 56011274704913
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 34266939073013
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: ldc2_w 8357076037224620906
      // 14: lload 3
      // 15: invokedynamic é (JJ)[I bsm=a/Sf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 0
      // 1b: getfield a/Sf.this$0 La/qq;
      // 1e: ldc2_w 8357330630866200354
      // 21: lload 3
      // 22: invokedynamic l (Ljava/lang/Object;JJ)La/MY; bsm=a/Sf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: ldc2_w 8357389147492760413
      // 2a: lload 3
      // 2b: invokedynamic ø (Ljava/lang/Object;JJ)Ljava/lang/CharSequence; bsm=a/Sf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: astore 8
      // 32: astore 7
      // 34: aload 0
      // 35: getfield a/Sf.i Ljava/lang/String;
      // 38: aload 7
      // 3a: ifnull 6e
      // 3d: aload 8
      // 3f: invokevirtual java/lang/String.contentEquals (Ljava/lang/CharSequence;)Z
      // 42: ifne 6a
      // 45: goto 52
      // 48: ldc2_w 8356996143036539963
      // 4b: lload 3
      // 4c: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: aload 0
      // 53: aload 8
      // 55: invokeinterface java/lang/CharSequence.toString ()Ljava/lang/String; 1
      // 5a: putfield a/Sf.i Ljava/lang/String;
      // 5d: goto 6a
      // 60: ldc2_w 8356996143036539963
      // 63: lload 3
      // 64: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: aload 0
      // 6b: getfield a/Sf.i Ljava/lang/String;
      // 6e: invokevirtual java/lang/String.isEmpty ()Z
      // 71: ifeq 82
      // 74: aconst_null
      // 75: goto a1
      // 78: ldc2_w 8356996143036539963
      // 7b: lload 3
      // 7c: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: ldc2_w 8357500775712482174
      // 85: lload 3
      // 86: invokedynamic é (JJ)La/ia; bsm=a/Sf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: ldc2_w 8356836066467969919
      // 8e: lload 3
      // 8f: invokedynamic ø (Ljava/lang/Object;JJ)La/pX; bsm=a/Sf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: aload 0
      // 95: getfield a/Sf.i Ljava/lang/String;
      // 98: ldc2_w 8357192474969474495
      // 9b: lload 3
      // 9c: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)La/yZ; bsm=a/Sf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: astore 9
      // a3: aload 7
      // a5: ifnull f3
      // a8: aload 9
      // aa: ifnonnull c6
      // ad: goto ba
      // b0: ldc2_w 8356996143036539963
      // b3: lload 3
      // b4: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: athrow
      // ba: bipush 0
      // bb: ireturn
      // bc: ldc2_w 8356996143036539963
      // bf: lload 3
      // c0: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5: athrow
      // c6: aload 2
      // c7: aload 9
      // c9: fconst_0
      // ca: fconst_0
      // cb: fconst_1
      // cc: fconst_1
      // cd: aload 0
      // ce: getfield a/Sf.this$0 La/qq;
      // d1: lload 5
      // d3: bipush 1
      // d4: anewarray 109
      // d7: dup_x2
      // d8: dup_x2
      // d9: pop
      // da: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // dd: bipush 0
      // de: swap
      // df: aastore
      // e0: ldc2_w 8357243570377062748
      // e3: lload 3
      // e4: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/Sf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e9: ldc2_w 8357438913147595307
      // ec: lload 3
      // ed: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;FFFFIJJ)La/ME; bsm=a/Sf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f2: pop
      // f3: bipush 1
      // f4: ireturn
      // try (23 -> 30): 31 a/Pl
      // try (27 -> 39): 40 a/Pl
      // try (46 -> 50): 50 a/Pl
      // try (66 -> 70): 71 a/Pl
      // try (68 -> 77): 77 a/Pl
   }

   @Override
   public String toString() {
      long var1 = a ^ 69201877029708L;
      return b + this.i;
   }

   static {
      b();
      long var0 = a ^ 56463257658564L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("\u00862ßÛ*\tùú".getBytes("ISO-8859-1"));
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
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 50;
         case 1 -> 21;
         case 2 -> 44;
         case 3 -> 48;
         case 4 -> 11;
         case 5 -> 36;
         case 6 -> 49;
         case 7 -> 39;
         case 8 -> 46;
         case 9 -> 31;
         case 10 -> 7;
         case 11 -> 59;
         case 12 -> 23;
         case 13 -> 61;
         case 14 -> 9;
         case 15 -> 45;
         case 16 -> 54;
         case 17 -> 5;
         case 18 -> 27;
         case 19 -> 28;
         case 20 -> 34;
         case 21 -> 37;
         case 22 -> 40;
         case 23 -> 25;
         case 24 -> 22;
         case 25 -> 42;
         case 26 -> 19;
         case 27 -> 33;
         case 28 -> 14;
         case 29 -> 30;
         case 30 -> 2;
         case 31 -> 47;
         case 32 -> 15;
         case 33 -> 26;
         case 34 -> 58;
         case 35 -> 35;
         case 36 -> 29;
         case 37 -> 63;
         case 38 -> 38;
         case 39 -> 55;
         case 40 -> 8;
         case 41 -> 12;
         case 42 -> 24;
         case 43 -> 4;
         case 44 -> 17;
         case 45 -> 16;
         case 46 -> 13;
         case 47 -> 6;
         case 48 -> 53;
         case 49 -> 1;
         case 50 -> 43;
         case 51 -> 3;
         case 52 -> 62;
         case 53 -> 18;
         case 54 -> 0;
         case 55 -> 51;
         case 56 -> 32;
         case 57 -> 20;
         case 58 -> 52;
         case 59 -> 57;
         case 60 -> 10;
         case 61 -> 56;
         case 62 -> 60;
         default -> 41;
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

   private static void b() {
      c[0] = ">  D";
      c[1] = "[6HH";
      c[2] = "us8\u001b";
      c[3] = float.class;
      d[3] = "java/lang/Float";
      c[4] = int.class;
      d[4] = "java/lang/Integer";
      c[5] = "\t;e\u0007";
      c[6] = "`qrf,\u001bk~c)Q\u0003xyj`";
      c[7] = "\u0003\u0017\ru";
      c[8] = "*,FQp&!#W\u001e\u001d\"!?cU/?%#SU";
      c[9] = ":\u0016}\u0014";
      c[10] = "id_|";
      c[11] = "=s";
      c[12] = "PxE\u007f";
      c[13] = "\u0013\tYB";
      c[14] = "\u000bx\u00015+Q~X\n::\u001e\u001fV\u00011>Dk";
      c[15] = "oH\u000eya]dG\u001f6\u0000SoL\u001bl";
      c[16] = ">U\u0013]hhq\n\u001a\u0018\u0002^\u0003QEVy\"o]\u0013]o\u0013";
      c[17] = "\u000b3\tt\u007f6H,\u0004u\u0013\u0002kV_/#>_-\u0010p*{";
      c[18] = "+\u0015-`\u0015hwBv\u000f0V+\u0015-`\u0015hwBv\u000f";
      c[19] = "Xh\u0000\u0005B+\u0001g\u0012\u0001)\u0013a;P\nKq\u001f}\u0006\u0003\u0018J[o\u0012\u0003Bu\nq\u0013\u0015)p\u000fz\u0004\u0005\u0016!\u0011{\u0012n\u0013$\u001al\u0002QB:\u001bziTG1\fjV\u0005Y0\u001a\u0001R\u0000J'\u0003c\u0003TJ.a8\u0000\u0007B!\u0000a\u000f\u0015FJ";
      c[20] = "=f\\.\u001cVe<\u000bsy?\u0002g\u001c%\u0010\u0014\u007f%\u0006?\u0000m";
      c[21] = "2N\u000e6Oto\u001f\u0010pqo\u0002\u0014WdK`x\u001d\t}\u0003\u00063\u001e\u00057\u0017|:@\u001c\u007fq";
      c[22] = "#\u0007@(mn`\u0018M)\u0001z\u001d\u000bB,`b~ZQ'f\u001f&\fH'c}wXH.\u0001";
      c[23] = "u*ukW|..v9<fNq|cGxp=(lP\u0000ttve\u0007~2\"\u007f6<";
      c[24] = "0D\u0005L\u0011_l\u0013^#1ah\u001e\tO\u0019\u001d3\u001a\n\u001dr";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, Sf.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(1065999146220892L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(1065999146220892L, 0L);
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
            var23 = f(1065999146220892L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'l' && var8 != 244 && var8 != 194 && var8 != 't') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 248) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 233) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'l') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 244) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 194) {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Sf" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
