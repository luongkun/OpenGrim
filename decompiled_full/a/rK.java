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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import lombok.Generated;

public abstract class rK<O extends bP<?, ?, ?>> {
   private static final vQ J;
   protected final O r;
   protected final int[] P;
   protected boolean G;
   protected final ZE I;
   private final Le Q;
   private final Le H;
   private static final long b = odd.mD(MethodHandles.lookup().lookupClass());
   private static final long n;
   private static final Object[] w = new Object[13];
   private static final String[] y = new String[13];

   protected rK(O var1, N9 var2) {
      long var3 = b ^ 132665653137525L;
      super();
      this.G = (boolean)((int)n);
      this.I = new ZE();
      this.Q = this.I.s(0.0F);
      this.H = this.I.s(0.0F);
      this.r = (O)var1;
      this.P = var2.k();
      var1.x(new Object[]{this});
   }

   public <T extends rK<O>> T I(boolean var1) {
      this.G = var1;
      return (T)this;
   }

   public abstract boolean P();

   public float W(boolean var1) {
      long var2 = b ^ 85263110425097L;
      int var4 = d<"Î">(6491736669608153086L, var2);

      Le var10000;
      float var10001;
      label25: {
         try {
            var10000 = this.Q;
            if (var1) {
               var10001 = 1.0F;
               break label25;
            }
         } catch (Pl var6) {
            throw d<"Î">(var6, 6491890442395476658L, var2);
         }

         var10001 = 0.0F;
      }

      try {
         var10000.s(var10001, J);
         float var8 = this.Q.D();
         if (d<"Î">(6491438259522287578L, var2)) {
            d<"Î">(++var4, 6491674826219321623L, var2);
         }

         return var8;
      } catch (Pl var5) {
         throw d<"Î">(var5, 6491890442395476658L, var2);
      }
   }

   public float i() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/rK.b J
      // 03: ldc2_w 23970240692900
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1349409033921578835
      // 0b: lload 1
      // 0c: invokedynamic Î (JJ)I bsm=a/rK.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: getfield a/rK.H La/Le;
      // 16: aload 0
      // 17: invokevirtual a/rK.P ()Z
      // 1a: ifeq 2b
      // 1d: fconst_1
      // 1e: goto 2c
      // 21: ldc2_w 1349544630264932895
      // 24: lload 1
      // 25: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/rK.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: athrow
      // 2b: fconst_0
      // 2c: getstatic a/rK.J La/vQ;
      // 2f: invokevirtual a/Le.s (FLa/t;)V
      // 32: aload 0
      // 33: getfield a/rK.H La/Le;
      // 36: invokevirtual a/Le.D ()F
      // 39: iload 3
      // 3a: ifne 6e
      // 3d: ldc2_w 1349779109734186871
      // 40: lload 1
      // 41: invokedynamic Î (JJ)Z bsm=a/rK.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: ifeq 64
      // 49: goto 56
      // 4c: ldc2_w 1349544630264932895
      // 4f: lload 1
      // 50: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/rK.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: bipush 0
      // 57: goto 65
      // 5a: ldc2_w 1349544630264932895
      // 5d: lload 1
      // 5e: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/rK.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: bipush 1
      // 65: ldc2_w 1349631412910805931
      // 68: lload 1
      // 69: invokedynamic Î (ZJJ)V bsm=a/rK.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: freturn
      // try (8 -> 15): 15 a/Pl
      // try (20 -> 31): 32 a/Pl
      // try (27 -> 38): 38 a/Pl
   }

   @Generated
   public O w() {
      return this.r;
   }

   @Generated
   public int[] S() {
      return this.P;
   }

   @Generated
   public boolean F() {
      return this.G;
   }

   static {
      long var12 = b ^ 120773281488124L;
      b();
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var12 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var12 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var9 = 5314067803664456137L;
      byte[] var11 = var7.doFinal(
         new byte[]{
            (byte)(var9 >>> 56),
            (byte)(var9 >>> 48),
            (byte)(var9 >>> 40),
            (byte)(var9 >>> 32),
            (byte)(var9 >>> 24),
            (byte)(var9 >>> 16),
            (byte)(var9 >>> 8),
            (byte)var9
         }
      );
      long var16 = (var11[0] & 255L) << 56
         | (var11[1] & 255L) << 48
         | (var11[2] & 255L) << 40
         | (var11[3] & 255L) << 32
         | (var11[4] & 255L) << 24
         | (var11[5] & 255L) << 16
         | (var11[6] & 255L) << 8
         | var11[7] & 255L;
      byte var10001 = -1;
      n = var16;
      Cipher var2;
      var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var12 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var12 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 5949572875271353759L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var18 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      var10001 = -1;
      long var0 = var18;
      J = vQ.Q(var0, Lx.w);
   }

   private static Pl c(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (y[var4] != null) {
         return var4;
      }

      Object var5 = w[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 46;
         case 1 -> 24;
         case 2 -> 54;
         case 3 -> 5;
         case 4 -> 3;
         case 5 -> 0;
         case 6 -> 15;
         case 7 -> 34;
         case 8 -> 33;
         case 9 -> 45;
         case 10 -> 14;
         case 11 -> 57;
         case 12 -> 21;
         case 13 -> 44;
         case 14 -> 12;
         case 15 -> 13;
         case 16 -> 51;
         case 17 -> 8;
         case 18 -> 58;
         case 19 -> 10;
         case 20 -> 17;
         case 21 -> 40;
         case 22 -> 50;
         case 23 -> 29;
         case 24 -> 43;
         case 25 -> 11;
         case 26 -> 22;
         case 27 -> 52;
         case 28 -> 9;
         case 29 -> 25;
         case 30 -> 26;
         case 31 -> 31;
         case 32 -> 4;
         case 33 -> 56;
         case 34 -> 61;
         case 35 -> 63;
         case 36 -> 62;
         case 37 -> 16;
         case 38 -> 19;
         case 39 -> 18;
         case 40 -> 53;
         case 41 -> 59;
         case 42 -> 2;
         case 43 -> 35;
         case 44 -> 41;
         case 45 -> 38;
         case 46 -> 28;
         case 47 -> 1;
         case 48 -> 6;
         case 49 -> 7;
         case 50 -> 30;
         case 51 -> 39;
         case 52 -> 42;
         case 53 -> 55;
         case 54 -> 49;
         case 55 -> 27;
         case 56 -> 36;
         case 57 -> 32;
         case 58 -> 48;
         case 59 -> 23;
         case 60 -> 20;
         case 61 -> 47;
         case 62 -> 60;
         default -> 37;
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

      y[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      w[0] = ",+4G";
      w[1] = int.class;
      y[1] = "java/lang/Integer";
      w[2] = void.class;
      y[2] = "java/lang/Void";
      w[3] = "e\u0003\rj";
      w[4] = boolean.class;
      y[4] = "java/lang/Boolean";
      w[5] = "jjY|";
      w[6] = "\u0002o,B";
      w[7] = "\fem\u0005Cb\u0007j|J\"l\fax\u0010";
      w[8] = "H\u0015R_j(\u000f[\u0007<gDN\u0017\n\\!zN\u0014H[\u0018}\u000eW\n]}&\u0011\u0014O<";
      w[9] = "t(Y\u001c[\u00053f\f\u007fpir*\u0001\u001f\u0010Wr)C\u0018)";
      w[10] = "o\u0017X\u001b8\";\u0004\u001cBB+UT[_;*iRQJ?Sl\u0017\\\u001f#67\b\u001fZB";
      w[11] = "J*I2\f\u0002\u000f+U12\u0013qvN<B\u0017\u000f#Rl\u000fxM-H-]\u0006\u00181\u0018`2";
      w[12] = "y=f\u0012<;-.\"KF*C~eV?3\u007fxoC;J";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = w[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(y[var4], false, rK.class.getClassLoader());
            w[var4] = var5;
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
      Object var5 = w[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = y[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            w[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  w[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(510735644068792L, 0L);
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
      Object var5 = w[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = y[var4];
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
            w[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(510735644068792L, 0L);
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
                  w[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(510735644068792L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'A' && var8 != 'f' && var8 != 203 && var8 != 'D') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)w[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 192) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 206) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)w[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'A') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'f') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 203) {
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
         throw new RuntimeException("a/rK" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
