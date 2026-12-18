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

public class ZE {
   private static final MH r;
   private static final MH T;
   private static final MH G;
   private static final MH Z;
   private final A1 U;
   private final vZ k;
   private static final long a = odd.ic(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[32];
   private static final String[] d = new String[32];

   public ZE() {
      this(_P.f());
   }

   public ZE(Tz var1) {
      this(Objects.requireNonNull(var1, null).I());
   }

   public ZE(A1 var1) {
      long var2 = a ^ 116871657645093L;
      super();
      this.k = new vZ(a<"æ">(5947618399185904086L, var2));
      this.U = Objects.requireNonNull(var1, null);
   }

   public Le s(float var1) {
      long var2 = a ^ 10358946445670L;
      return a<"â">(this, var1, a<"æ">(-8085252489095418618L, var2), -8085726819866014533L, var2);
   }

   public Le e(float var1) {
      long var2 = a ^ 33964235309814L;
      return a<"â">(this, var1, a<"æ">(8384250176320249014L, var2), 8383923238995326763L, var2);
   }

   public Le v(float var1) {
      long var2 = a ^ 20249076676548L;
      return a<"â">(this, var1, r, -9121019266523561447L, var2);
   }

   public Le X(float var1) {
      long var2 = a ^ 125691790113622L;
      return a<"â">(this, var1, T, 1007048708956294795L, var2);
   }

   public Le g(float var1) {
      long var2 = a ^ 123166181595812L;
      return a<"â">(this, var1, G, -6049527118766035079L, var2);
   }

   public LR u(double var1, double var3, double var5) {
      long var7 = a ^ 124302468412464L;
      return a<"Ë">(this.U, var1, var3, var5, Z, this.k, 4800328032141108686L, var7);
   }

   public Le m(float var1, MH var2) {
      long var3 = a ^ 96250130588913L;
      return a<"Ë">(this.U, var1, var2, this.k, -3288571512728957509L, var3);
   }

   public Ln S(int var1) {
      long var2 = a ^ 113496639810759L;
      return a<"Ë">(this.U, var1, this.k, 1903323767495370421L, var2);
   }

   public CFd y(pD var1) {
      long var2 = a ^ 113953746368123L;
      return a<"Ë">(this.U, var1, this.k, -9163620223145949749L, var2);
   }

   public long h() {
      long var1 = a ^ 140192093485089L;
      return a<"â">(this.U, -8174636348352600276L, var1);
   }

   public double l(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ZE.a J
      // 03: ldc2_w 2806739031377
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -2017889204730353765
      // 0b: lload 3
      // 0c: invokedynamic Ë (JJ)Z bsm=a/ZE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: lload 1
      // 14: iload 5
      // 16: ifeq 45
      // 19: lconst_0
      // 1a: lcmp
      // 1b: ifgt 40
      // 1e: goto 2b
      // 21: ldc2_w -2018704067853136536
      // 24: lload 3
      // 25: invokedynamic Ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ZE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: athrow
      // 2b: new java/lang/IllegalArgumentException
      // 2e: dup
      // 2f: lload 1
      // 30: pop2
      // 31: aconst_null
      // 32: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 35: athrow
      // 36: ldc2_w -2018704067853136536
      // 39: lload 3
      // 3a: invokedynamic Ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ZE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: lload 1
      // 41: getstatic a/ZE.b J
      // 44: lmul
      // 45: lstore 6
      // 47: aload 0
      // 48: ldc2_w -2017636730576409043
      // 4b: lload 3
      // 4c: invokedynamic â (Ljava/lang/Object;JJ)J bsm=a/ZE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: lload 6
      // 53: lrem
      // 54: l2d
      // 55: lload 6
      // 57: l2d
      // 58: ddiv
      // 59: dreturn
      // try (8 -> 14): 15 java/lang/IllegalArgumentException
      // try (11 -> 26): 26 java/lang/IllegalArgumentException
   }

   public void n() {
      long var1 = a ^ 43504760301803L;
      a<"â">(this.k, -7041780184758215794L, var1);
   }

   static {
      long var5 = a ^ 2840068140873L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 1465326410368184669L;
      byte[] var4 = var0.doFinal(
         new byte[]{
            (byte)(var2 >>> 56),
            (byte)(var2 >>> 48),
            (byte)(var2 >>> 40),
            (byte)(var2 >>> 32),
            (byte)(var2 >>> 24),
            (byte)(var2 >>> 16),
            (byte)(var2 >>> 8),
            (byte)var2
         }
      );
      long var7 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      byte var10001 = -1;
      b = var7;
      r = a<"Ë">(0.001, 0.01, 200.0, -7356961662577191404L, var5);
      T = a<"Ë">(0.01, 0.1, 100000.0, -7356961662577191404L, var5);
      G = a<"Ë">(0.01, 0.1, 7200.0, -7356961662577191404L, var5);
      Z = a<"Ë">(0.001, 0.01, 1000.0, -7356961662577191404L, var5);
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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
         case 0 -> 20;
         case 1 -> 13;
         case 2 -> 63;
         case 3 -> 39;
         case 4 -> 36;
         case 5 -> 3;
         case 6 -> 18;
         case 7 -> 12;
         case 8 -> 59;
         case 9 -> 51;
         case 10 -> 9;
         case 11 -> 19;
         case 12 -> 17;
         case 13 -> 45;
         case 14 -> 8;
         case 15 -> 58;
         case 16 -> 0;
         case 17 -> 33;
         case 18 -> 41;
         case 19 -> 44;
         case 20 -> 42;
         case 21 -> 22;
         case 22 -> 5;
         case 23 -> 15;
         case 24 -> 31;
         case 25 -> 37;
         case 26 -> 16;
         case 27 -> 23;
         case 28 -> 61;
         case 29 -> 11;
         case 30 -> 4;
         case 31 -> 27;
         case 32 -> 10;
         case 33 -> 21;
         case 34 -> 46;
         case 35 -> 32;
         case 36 -> 29;
         case 37 -> 24;
         case 38 -> 50;
         case 39 -> 35;
         case 40 -> 28;
         case 41 -> 26;
         case 42 -> 57;
         case 43 -> 43;
         case 44 -> 7;
         case 45 -> 60;
         case 46 -> 2;
         case 47 -> 34;
         case 48 -> 54;
         case 49 -> 38;
         case 50 -> 14;
         case 51 -> 47;
         case 52 -> 48;
         case 53 -> 40;
         case 54 -> 6;
         case 55 -> 62;
         case 56 -> 30;
         case 57 -> 25;
         case 58 -> 52;
         case 59 -> 49;
         case 60 -> 53;
         case 61 -> 1;
         case 62 -> 55;
         default -> 56;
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
      c[0] = "\u0011j;B";
      c[1] = "\u001a|>[";
      c[2] = float.class;
      d[2] = "java/lang/Float";
      c[3] = "}s\bB";
      c[4] = "IE%]";
      c[5] = "3@\u0006e";
      c[6] = long.class;
      d[6] = "java/lang/Long";
      c[7] = "T~\u0011p";
      c[8] = double.class;
      d[8] = "java/lang/Double";
      c[9] = "c3P9l";
      c[10] = "<\u0017\u0003=";
      c[11] = void.class;
      d[11] = "java/lang/Void";
      c[12] = "\u0006<\u00041\u001d\u0012\r3\u0015~z\u0012\u00008\u00151_?\u001e:\u0007=V\u0010\u0018\u0018\n3V\u000e\u00184\u001d>";
      c[13] = boolean.class;
      d[13] = "java/lang/Boolean";
      c[14] = "T5v5";
      c[15] = int.class;
      d[15] = "java/lang/Integer";
      c[16] = "1d@S";
      c[17] = "\u0012Zl`\u0011\u0015\u0019U}/p\u001b\u0012^yu";
      c[18] = "<\u007fcL\u000ebmta^1\u001f\u0006'lHXg<vgJJ";
      c[19] = "\u0010*n|%\\\u0005=o\u0004YfU#.mm\u0002\u0006>:y\u0014";
      c[20] = "z}Z*<<+vX8\u0003J@%U.j9zt^,x";
      c[21] = "\u0010uPT/~BdFUUp+%W\u0015ekO,TU;\u0019\u001bkVZ'}\u0012h\u0016\u0004U";
      c[22] = "_`tI#UXg}s@?@p2\u000b-\u0005Ug3s%YYaq\u0016-S\u0000&\fI~RP 6\u0018uPB\u001f7\u001f&B\u0005\u007fqIrS9ys\u000b&\u0000S~t\u0002\u001c";
      c[23] = "KHS3cq\r\u001e\u0007\"_Up\u001b\u0014,`aIT\u0007*4\u0011";
      c[24] = "{\u0006\u001c\u0016(#`\u0019H\u0010J\u000f\u0011\u0006K\u00142s+\u0013\\\u0015J|+\u0013N\u0014r;w\u0000_*tx}\u0015\u001a\u00123$n\u0004$\u0014p.{A\u001cS,=j\u007f\u001eH'+.EOC%9\u0011DH\u00107~q\u0002\u001eD&B{\u0006\u001c\u0016(#`\u0019H\u0010J";
      c[25] = "w)Arti4\"\u001a1\u000b\u000bIs\u0011vw-,r\u0012xhU";
      c[26] = "}l: -w/},!WpF0%`>i\"c8t*\u0010";
      c[27] = "\u0012/P@\"X\n|\u001dEBl{h\u0002\u0015:\u0012A}\u0015\u0014BJ\u0016n\u000eU{G\u001e.\u001f+yOAlQK?\u0019\u0015}mB|\u001e\u0010q\u0016Z/S\u0015\u0011";
      c[28] = "\u001e\u0015]\u001ea SQ\\\u0016\\\"#\u0010\u0004\u00103|B]@\u0011;";
      c[29] = "NwS\u001c\u0018I\r|\b_g\u0017pe\u0001\u0018\u001fDJp\u0016\u0019gJ\u0011$\tO\nK\u0010n\u0016&\\\u0019JaRF\u001aO\u001epn\u0018\fHJcR[\u0007\u0013\t\u001c";
      c[30] = "R\u0010\u0003\u001eHg\u0003\u001b\u0001\fw6hLT\u001b\u001dcP\u000b\b\b\f]VH\u0002\u001dIe\u0011\u0014\u0011\fwcR\u001e\u0004IO$\u000e\r\u0015wM?\u0005\u001bQM\u001c4\u0007\tn";
      c[31] = "\u007fdA\u001d'+-uW\u001c])D=^C#1!5T\u001adL~fUJbv/mWX]*;|\u0002\u001c7-<u8";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, ZE.class.getClassLoader());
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
            var12 = b(1236873404592670L, 0L);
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
            var23 = b(1236873404592670L, 0L);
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
            var23 = b(1236873404592670L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'L' && var8 != 'W' && var8 != 230 && var8 != 'P') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 226) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 203) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'L') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'W') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 230) {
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
         throw new RuntimeException("a/ZE" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
