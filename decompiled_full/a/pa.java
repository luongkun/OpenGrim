package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

class pa implements Consumer<So> {
   private final @Nullable yZ[] u;
   private final @Nullable FR[] R;
   private final Ee E;
   private final Consumer<RE> V;
   private List<String> k;
   private int L;
   private float d;
   private float B;
   private static final long a = odd.nq(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final Object[] c = new Object[7];
   private static final String[] e = new String[7];

   private pa(int var1, int var2, long var3) {
      long var5 = ((long)var2 << 32 | var3 << 32 >>> 32) ^ a;
      long var10001 = var5 ^ 71777309073108L;
      int var7 = (int)((var5 ^ 71777309073108L) >>> 48);
      int var8 = (int)((var5 ^ 71777309073108L) << 16 >>> 32);
      int var9 = (int)(var10001 << 48 >>> 48);
      super();
      this.E = new Ee();
      this.V = this::P;
      this.k = List.of();
      this.u = new yZ[var1];
      this.R = new FR[var1];
   }

   private void s(@Nullable Object[] var1) {
      nW var2 = (nW)var1[4];
      gf var4 = (gf)var1[3];
      int var5 = (Integer)var1[2];
      System.arraycopy(var1[0], 0, this.u, 0, var5);
      System.arraycopy(var1[1], 0, this.R, 0, var5);
      Arrays.fill(this.u, var5, this.u.length, null);
      Arrays.fill(this.R, var5, this.R.length, null);
      this.L = var5;
      var4.w(new Object[]{this.E});
      this.d = var2.sY();
      this.B = var2.s8();
      this.k = (List<String>)var1[5];
   }

   public void i(So param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/pa.a J
      // 03: ldc2_w 118879353683839
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1530760151476512694
      // 0b: lload 2
      // 0c: invokedynamic Å (JJ)[Ljava/lang/String; bsm=a/pa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 1
      // 12: aload 0
      // 13: getfield a/pa.V Ljava/util/function/Consumer;
      // 16: invokeinterface a/So.H (Ljava/util/function/Consumer;)V 2
      // 1b: bipush 0
      // 1c: istore 5
      // 1e: astore 4
      // 20: iload 5
      // 22: aload 0
      // 23: getfield a/pa.k Ljava/util/List;
      // 26: invokeinterface java/util/List.size ()I 1
      // 2b: if_icmpge d2
      // 2e: aload 0
      // 2f: getfield a/pa.k Ljava/util/List;
      // 32: iload 5
      // 34: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 39: checkcast java/lang/String
      // 3c: astore 6
      // 3e: aload 4
      // 40: ifnonnull 6e
      // 43: iload 5
      // 45: aload 0
      // 46: getfield a/pa.L I
      // 49: if_icmplt 73
      // 4c: goto 59
      // 4f: ldc2_w -1530805988713533119
      // 52: lload 2
      // 53: invokedynamic Å (Ljava/lang/Object;JJ)La/Pl; bsm=a/pa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: aload 1
      // 5a: aload 6
      // 5c: invokeinterface a/So.D (Ljava/lang/String;)V 2
      // 61: goto 6e
      // 64: ldc2_w -1530805988713533119
      // 67: lload 2
      // 68: invokedynamic Å (Ljava/lang/Object;JJ)La/Pl; bsm=a/pa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: aload 4
      // 70: ifnull ca
      // 73: aload 0
      // 74: getfield a/pa.u [La/yZ;
      // 77: iload 5
      // 79: aaload
      // 7a: ifnull ab
      // 7d: goto 8a
      // 80: ldc2_w -1530805988713533119
      // 83: lload 2
      // 84: invokedynamic Å (Ljava/lang/Object;JJ)La/Pl; bsm=a/pa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: aload 1
      // 8b: aload 6
      // 8d: aload 0
      // 8e: getfield a/pa.u [La/yZ;
      // 91: iload 5
      // 93: aaload
      // 94: invokeinterface a/So.X (Ljava/lang/String;La/yZ;)V 3
      // 99: aload 4
      // 9b: ifnull ca
      // 9e: goto ab
      // a1: ldc2_w -1530805988713533119
      // a4: lload 2
      // a5: invokedynamic Å (Ljava/lang/Object;JJ)La/Pl; bsm=a/pa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: athrow
      // ab: aload 1
      // ac: aload 6
      // ae: aload 0
      // af: getfield a/pa.R [La/FR;
      // b2: iload 5
      // b4: aaload
      // b5: getstatic a/CB.Y La/CB;
      // b8: invokeinterface a/So.W (Ljava/lang/String;La/FR;La/CB;)V 4
      // bd: goto ca
      // c0: ldc2_w -1530805988713533119
      // c3: lload 2
      // c4: invokedynamic Å (Ljava/lang/Object;JJ)La/Pl; bsm=a/pa.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: athrow
      // ca: iinc 5 1
      // cd: aload 4
      // cf: ifnull 20
      // d2: return
      // try (25 -> 31): 32 a/Pl
      // try (27 -> 39): 40 a/Pl
      // try (44 -> 51): 52 a/Pl
      // try (46 -> 65): 66 a/Pl
      // try (56 -> 78): 79 a/Pl
   }

   private void P(short var1, int var2, char var3, RE var4) {
      long var5 = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long var7 = var5 ^ 138210292560000L;
      this.E.X(new Object[]{var4, var7});
      var4.l(b, this.d, this.B);
   }

   static {
      a();
      long var0 = a ^ 93938156808030L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("]~\u0087ênR\u008fúwþ\u0000j\u009d\u0017$\u0083".getBytes("ISO-8859-1"));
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

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 52;
         case 1 -> 62;
         case 2 -> 26;
         case 3 -> 61;
         case 4 -> 54;
         case 5 -> 29;
         case 6 -> 53;
         case 7 -> 6;
         case 8 -> 43;
         case 9 -> 11;
         case 10 -> 14;
         case 11 -> 44;
         case 12 -> 60;
         case 13 -> 35;
         case 14 -> 56;
         case 15 -> 7;
         case 16 -> 12;
         case 17 -> 63;
         case 18 -> 10;
         case 19 -> 33;
         case 20 -> 41;
         case 21 -> 20;
         case 22 -> 8;
         case 23 -> 38;
         case 24 -> 51;
         case 25 -> 48;
         case 26 -> 34;
         case 27 -> 42;
         case 28 -> 30;
         case 29 -> 15;
         case 30 -> 58;
         case 31 -> 13;
         case 32 -> 17;
         case 33 -> 22;
         case 34 -> 2;
         case 35 -> 59;
         case 36 -> 37;
         case 37 -> 28;
         case 38 -> 27;
         case 39 -> 19;
         case 40 -> 46;
         case 41 -> 3;
         case 42 -> 18;
         case 43 -> 40;
         case 44 -> 1;
         case 45 -> 5;
         case 46 -> 45;
         case 47 -> 23;
         case 48 -> 31;
         case 49 -> 36;
         case 50 -> 49;
         case 51 -> 50;
         case 52 -> 24;
         case 53 -> 21;
         case 54 -> 55;
         case 55 -> 4;
         case 56 -> 0;
         case 57 -> 16;
         case 58 -> 25;
         case 59 -> 47;
         case 60 -> 9;
         case 61 -> 57;
         case 62 -> 32;
         default -> 39;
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

      e[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "wo{+";
      c[1] = "\u0012j|t";
      c[2] = "h\u001d\u0002q";
      c[3] = "!V\u0014ZU3Tv\u001fUD|)n\fRM5A";
      c[4] = "\u0017;R\u0011\u001dS\u001c4C^|]\u0017?G\u0004";
      c[5] = "\u001dz\u001cPN\u001a\u0006g\u0015jNq\u0001u\u0014\nM\u0001\u0013kBj[\u000f\u0012k\u0011\u001aI\u0011D\u000b";
      c[6] = "\u0007\u0019\r\u001ca\u000eY\u0007\r\u0013\\\u0013>A^\u001dm\u000bX\u0005\u0019\u0017:q";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, pa.class.getClassLoader());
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

      String var6 = e[var4];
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
            var12 = b(325861423161549L, 0L);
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

      String var6 = e[var4];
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
            var23 = b(325861423161549L, 0L);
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
            var23 = b(325861423161549L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'A' && var8 != 'Y' && var8 != 196 && var8 != 206) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'g') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 197) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'A') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Y') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 196) {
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
         throw new RuntimeException("a/pa" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
