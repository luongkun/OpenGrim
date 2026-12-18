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

public class jO {
   public static final float v = 1.2F;
   private float f;
   private pD H;
   private xJ T;
   private float i;
   private float K;
   private boolean Q;
   private boolean S;
   private int Y;
   private static int[] N;
   private static final long a = odd.Zs(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[13];
   private static final String[] d = new String[13];

   public jO() {
      long var1 = a ^ 117306552311608L;
      super();
      this.T = xJ.m;
      this.K = 1.2F;
      this.Y = (int)b;
   }

   public jO w(int var1) {
      this.Y = Math.max(var1, 1);
      return this;
   }

   public jO c() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/jO.a J
      // 03: ldc2_w 62142677458798
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 7419938846430004579
      // 0b: lload 1
      // 0c: invokedynamic k (JJ)[I bsm=a/jO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: new a/jO
      // 15: dup
      // 16: invokespecial a/jO.<init> ()V
      // 19: aload 0
      // 1a: getfield a/jO.f F
      // 1d: invokevirtual a/jO.r (F)La/jO;
      // 20: aload 0
      // 21: getfield a/jO.H La/pD;
      // 24: invokevirtual a/jO.I (La/pD;)La/jO;
      // 27: aload 0
      // 28: getfield a/jO.T La/xJ;
      // 2b: invokevirtual a/jO.i (La/xJ;)La/jO;
      // 2e: aload 0
      // 2f: getfield a/jO.i F
      // 32: invokevirtual a/jO.k (F)La/jO;
      // 35: aload 0
      // 36: getfield a/jO.K F
      // 39: invokevirtual a/jO.x (F)La/jO;
      // 3c: aload 0
      // 3d: getfield a/jO.Q Z
      // 40: invokevirtual a/jO.v (Z)La/jO;
      // 43: aload 0
      // 44: getfield a/jO.S Z
      // 47: invokevirtual a/jO.y (Z)La/jO;
      // 4a: aload 0
      // 4b: getfield a/jO.Y I
      // 4e: invokevirtual a/jO.w (I)La/jO;
      // 51: aload 3
      // 52: ifnull 86
      // 55: ldc2_w 7420049035170415959
      // 58: lload 1
      // 59: invokedynamic k (JJ)Z bsm=a/jO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: ifeq 7c
      // 61: goto 6e
      // 64: ldc2_w 7419780084676247044
      // 67: lload 1
      // 68: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/jO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: bipush 0
      // 6f: goto 7d
      // 72: ldc2_w 7419780084676247044
      // 75: lload 1
      // 76: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/jO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: bipush 1
      // 7d: ldc2_w 7419730159498744124
      // 80: lload 1
      // 81: invokedynamic k (ZJJ)V bsm=a/jO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: areturn
      // try (8 -> 41): 42 a/Pl
      // try (37 -> 48): 48 a/Pl
   }

   @Generated
   public float e() {
      return this.f;
   }

   @Generated
   public pD t() {
      return this.H;
   }

   @Generated
   public xJ z() {
      return this.T;
   }

   @Generated
   public float W() {
      return this.i;
   }

   @Generated
   public float D() {
      return this.K;
   }

   @Generated
   public boolean K() {
      return this.Q;
   }

   @Generated
   public boolean Q() {
      return this.S;
   }

   @Generated
   public int m() {
      return this.Y;
   }

   @Generated
   public jO r(float var1) {
      this.f = var1;
      return this;
   }

   @Generated
   public jO I(pD var1) {
      this.H = var1;
      return this;
   }

   @Generated
   public jO i(xJ var1) {
      this.T = var1;
      return this;
   }

   @Generated
   public jO k(float var1) {
      this.i = var1;
      return this;
   }

   @Generated
   public jO x(float var1) {
      this.K = var1;
      return this;
   }

   @Generated
   public jO v(boolean var1) {
      this.Q = var1;
      return this;
   }

   @Generated
   public jO y(boolean var1) {
      this.S = var1;
      return this;
   }

   public static void l(int[] var0) {
      N = var0;
   }

   public static int[] b() {
      return N;
   }

   static {
      long var5 = a ^ 32997127553600L;
      a();
      if (a<"k">(8923545762163529805L, var5) != null) {
         a<"k">(new int[4], 8923502290338503378L, var5);
      }

      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 6561407930597234764L;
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
         case 0 -> 42;
         case 1 -> 54;
         case 2 -> 58;
         case 3 -> 26;
         case 4 -> 3;
         case 5 -> 47;
         case 6 -> 35;
         case 7 -> 15;
         case 8 -> 21;
         case 9 -> 10;
         case 10 -> 36;
         case 11 -> 45;
         case 12 -> 51;
         case 13 -> 24;
         case 14 -> 32;
         case 15 -> 20;
         case 16 -> 19;
         case 17 -> 12;
         case 18 -> 52;
         case 19 -> 31;
         case 20 -> 53;
         case 21 -> 38;
         case 22 -> 62;
         case 23 -> 11;
         case 24 -> 61;
         case 25 -> 34;
         case 26 -> 49;
         case 27 -> 22;
         case 28 -> 8;
         case 29 -> 23;
         case 30 -> 44;
         case 31 -> 14;
         case 32 -> 57;
         case 33 -> 63;
         case 34 -> 43;
         case 35 -> 5;
         case 36 -> 6;
         case 37 -> 40;
         case 38 -> 28;
         case 39 -> 30;
         case 40 -> 39;
         case 41 -> 56;
         case 42 -> 9;
         case 43 -> 7;
         case 44 -> 37;
         case 45 -> 13;
         case 46 -> 50;
         case 47 -> 29;
         case 48 -> 59;
         case 49 -> 48;
         case 50 -> 0;
         case 51 -> 46;
         case 52 -> 17;
         case 53 -> 41;
         case 54 -> 27;
         case 55 -> 33;
         case 56 -> 55;
         case 57 -> 18;
         case 58 -> 4;
         case 59 -> 1;
         case 60 -> 16;
         case 61 -> 2;
         case 62 -> 25;
         default -> 60;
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
      c[0] = "J|\u001cU";
      c[1] = "ez";
      c[2] = "pE";
      c[3] = void.class;
      d[3] = "java/lang/Void";
      c[4] = "N\u0002X=";
      c[5] = "T')(";
      c[6] = boolean.class;
      d[6] = "java/lang/Boolean";
      c[7] = "NN\u0004>\u0000\u0004EA\u0015qa\nNJ\u0011+";
      c[8] = "nxEFmZ.sX%|bo1N^*]4gO\\\u0015YdmY\u001a*\u00022l[%";
      c[9] = "j\u0004_\u0003Xj:\n\u0007B3bQ_\rFU\u007f8\u0007\u0012\n\n\u001ak]\u001e]B#n\n\u0017C3";
      c[10] = "pN%\u00172$0E8t \u001csM.Nrz#\r>\u0014J";
      c[11] = "\u0010*'_@DP!:<\\|\u0013),\u0006\u0000\u001aCi<\\8F\u0014#'M\u0001CC*9<";
      c[12] = "\u001bT$@@qKZ|\u0001+a \u000fv\u0005MdIWiI\u0012\u0001";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, jO.class.getClassLoader());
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
            var12 = b(537950003190124L, 0L);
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
            var23 = b(537950003190124L, 0L);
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
            var23 = b(537950003190124L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'z' && var8 != 'Z' && var8 != 'M' && var8 != 230) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 242) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'k') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Z') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'M') {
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
         throw new RuntimeException("a/jO" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
