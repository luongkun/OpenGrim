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
import java.util.Collection;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.function.IntPredicate;
import java.util.function.LongFunction;
import org.jspecify.annotations.Nullable;

public class j4<V> extends jb {
   @Nullable Object[] q;
   private static String[] Z;
   private static final long b = odd.Bc(MethodHandles.lookup().lookupClass());
   private static final Object[] n = new Object[13];
   private static final String[] o = new String[13];

   public j4() {
      long var1 = b ^ 103206283146625L;
      long var3 = var1 ^ 68666612875565L;
      super(var3);
      this.q = new Object[this.J(new Object[0]) + 1];
   }

   public j4(int var1) {
      long var2 = b ^ 130062848155567L;
      long var10001 = var2 ^ 88622335315177L;
      int var4 = (int)((var2 ^ 88622335315177L) >>> 48);
      int var5 = (int)((var2 ^ 88622335315177L) << 16 >>> 48);
      int var6 = (int)(var10001 << 32 >>> 32);
      super(var1, (char)var4, (char)var5, var6);
      this.q = new Object[this.J(new Object[0]) + 1];
   }

   public @Nullable V o(long var1) {
      long var3 = b ^ 35272202064519L;
      long var5 = var3 ^ 26281632997251L;
      Object[] var10004 = new Object[]{null, var5};
      var10004[0] = var1;
      int var7 = this.W(var10004);

      try {
         if (var7 < 0) {
            return null;
         }
      } catch (Pl var8) {
         throw d<"v">(var8, 4642709886622896615L, var3);
      }

      return (V)this.w(new Object[]{var7});
   }

   public boolean N(long var1) {
      long var3 = b ^ 22928018506720L;
      long var5 = var3 ^ 38659001880292L;
      int var7 = d<"v">(5839036533328743909L, var3);

      try {
         Object[] var10004 = new Object[]{null, var5};
         var10004[0] = var1;
         int var10000 = this.W(var10004);
         if (var7 == 0) {
            return (boolean)var10000;
         }

         if (var10000 >= 0) {
            return true;
         }
      } catch (Pl var8) {
         throw d<"v">(var8, 5839212432516382848L, var3);
      }

      return false;
   }

   public @Nullable V F(long var1, V var3) {
      long var4 = b ^ 31952010133043L;
      long var6 = var4 ^ 72267179396812L;
      long var8 = var4 ^ 47262629868343L;
      long var10 = var4 ^ 60549513508414L;
      int var10000 = d<"v">(-1379344472311917989L, var4);
      Objects.requireNonNull(var3, (String)null);
      int var12 = var10000;
      Object[] var10004 = new Object[]{null, var8};
      var10004[0] = var1;
      int var13 = this.W(var10004);

      label27: {
         try {
            if (var12 != 0) {
               return null;
            }

            if (var13 >= 0) {
               break label27;
            }
         } catch (Pl var15) {
            throw d<"v">(var15, -1379784768878559917L, var4);
         }

         var13 = ~var13;
         Object[] var10005 = new Object[]{null, null, var1};
         var10005[1] = var13;
         var10005[0] = var6;
         this.P(var10005);
         this.q[var13] = var3;
         this.S(new Object[]{var10});
         return null;
      }

      Object var14 = this.w(new Object[]{var13});
      this.q[var13] = var3;
      return (V)var14;
   }

   public V O(long var1, LongFunction<? extends V> var3) {
      long var4 = b ^ 45714345772457L;
      long var6 = var4 ^ 128809708778838L;
      long var8 = var4 ^ 33401610586285L;
      long var10 = var4 ^ 3904450301348L;
      Object[] var10004 = new Object[]{null, var8};
      var10004[0] = var1;
      int var12 = this.W(var10004);

      try {
         if (var12 >= 0) {
            return (V)this.w(new Object[]{var12});
         }
      } catch (Pl var14) {
         throw d<"v">(var14, 1675393542825854665L, var4);
      }

      Object var13 = Objects.requireNonNull(var3.apply(var1), (String)null);
      var12 = ~var12;
      Object[] var10005 = new Object[]{null, null, var1};
      var10005[1] = var12;
      var10005[0] = var6;
      this.P(var10005);
      this.q[var12] = var13;
      this.S(new Object[]{var10});
      return (V)var13;
   }

   public @Nullable V s(long var1) {
      long var3 = b ^ 119031002418326L;
      long var5 = var3 ^ 100816990552466L;
      long var7 = var3 ^ 107863025432517L;
      Object[] var10004 = new Object[]{null, var5};
      var10004[0] = var1;
      int var9 = this.W(var10004);

      try {
         if (var9 < 0) {
            return null;
         }
      } catch (Pl var11) {
         throw d<"v">(var11, -7025768949537779722L, var3);
      }

      Object var10 = this.w(new Object[]{var9});
      var10004 = new Object[]{null, var9};
      var10004[0] = var7;
      this.w(var10004);
      return (V)var10;
   }

   public void o(mk<? super V> var1) {
      long var2 = b ^ 26395798705436L;
      long var10001 = var2 ^ 66805896688426L;
      int var4 = (int)((var2 ^ 66805896688426L) >>> 48);
      int var5 = (int)((var2 ^ 66805896688426L) << 16 >>> 32);
      int var6 = (int)(var10001 << 48 >>> 48);
      long var7 = var2 ^ 59043813583605L;
      this.c(new Object[]{(IntPredicate)var5x -> {
         long var6x = ((long)var2x << 48 | (long)var5 << 32 >>> 16 | (long)var6 << 48 >>> 48) ^ b;
         long var8 = var6x ^ 69642478978055L;
         Object[] var10005 = new Object[]{null, var5x};
         var10005[0] = var8;
         return var1.H(this.b(var10005), this.w(new Object[]{var5x}));
      }, var7});
   }

   public void V(er<? super V> var1) {
      long var2 = b ^ 112926736099427L;
      long var4 = var2 ^ 1311591673274L;
      long var6 = var2 ^ 99188470470492L;
      long var8 = var2 ^ 90357418318008L;
      int var10000 = d<"v">(-393186849351457178L, var2);
      int var11 = this.T(new Object[]{var6});
      int var10 = var10000;

      while (var11 >= 0) {
         Object[] var10005 = new Object[]{null, var11};
         var10005[0] = var8;
         var1.T(this.b(var10005), this.w(new Object[]{var11}));
         var10005 = new Object[]{null, var11};
         var10005[0] = var4;
         var11 = this.x(var10005);
         if (var10 == 0) {
            break;
         }
      }
   }

   public Collection<V> a() {
      return new cv(this);
   }

   public void E() {
      long var1 = b ^ 121051762037226L;
      long var3 = var1 ^ 1676025906179L;
      Arrays.fill(this.q, null);
      this.a(new Object[]{var3});
   }

   int T(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 18121962087673L;
      Object[] var10004 = new Object[]{null, var4};
      var10004[0] = -1;
      return this.o(var10004);
   }

   int x(Object[] var1) {
      long var3 = (Long)var1[0];
      int var2 = (Integer)var1[1];
      long var5 = var3 ^ 82996558568991L;
      Object[] var10004 = new Object[]{null, var5};
      var10004[0] = var2;
      return this.o(var10004);
   }

   final Object w(Object[] var1) {
      int var2 = (Integer)var1[0];
      return this.q[var2];
   }

   @Override
   void x(Object[] var1) {
      int var3 = (Integer)var1[0];
      int var2 = (Integer)var1[1];
      this.q[var2] = this.q[var3];
   }

   @Override
   void s(Object[] var1) {
      int var2 = (Integer)var1[0];
      this.q[var2] = null;
   }

   @Override
   void C(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 2
      // 0b: dup
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast [I
      // 11: astore 5
      // 13: dup
      // 14: bipush 0
      // 15: aaload
      // 16: checkcast java/lang/Long
      // 19: invokevirtual java/lang/Long.longValue ()J
      // 1c: lstore 3
      // 1d: pop
      // 1e: aload 0
      // 1f: getfield a/j4.q [Ljava/lang/Object;
      // 22: astore 7
      // 24: ldc2_w -8931167559645570845
      // 27: lload 3
      // 28: invokedynamic v (JJ)I bsm=a/j4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: aload 0
      // 2e: iload 2
      // 2f: bipush 1
      // 30: iadd
      // 31: anewarray 40
      // 34: putfield a/j4.q [Ljava/lang/Object;
      // 37: bipush 0
      // 38: istore 8
      // 3a: istore 6
      // 3c: iload 8
      // 3e: aload 7
      // 40: arraylength
      // 41: if_icmpge 76
      // 44: aload 5
      // 46: iload 8
      // 48: iaload
      // 49: lconst_0
      // 4a: lload 3
      // 4b: lcmp
      // 4c: ifgt 73
      // 4f: iflt 6e
      // 52: aload 0
      // 53: getfield a/j4.q [Ljava/lang/Object;
      // 56: aload 5
      // 58: iload 8
      // 5a: iaload
      // 5b: aload 7
      // 5d: iload 8
      // 5f: aaload
      // 60: aastore
      // 61: goto 6e
      // 64: ldc2_w -8930780569056520826
      // 67: lload 3
      // 68: invokedynamic v (Ljava/lang/Object;JJ)La/Pl; bsm=a/j4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: iinc 8 1
      // 71: iload 6
      // 73: ifne 3c
      // 76: lload 3
      // 77: lconst_0
      // 78: lcmp
      // 79: ifle 44
      // 7c: return
      // try (38 -> 55): 56 a/Pl
   }

   public static void f(String[] var0) {
      Z = var0;
   }

   public static String[] Q() {
      return Z;
   }

   static {
      long var0 = b ^ 52565517579621L;
      c();
      if (d<"v">(-1761751146056011132L, var0) == null) {
         d<"v">(new String[3], -1761536312153913310L, var0);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (o[var4] != null) {
         return var4;
      }

      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 59;
         case 1 -> 23;
         case 2 -> 15;
         case 3 -> 56;
         case 4 -> 34;
         case 5 -> 55;
         case 6 -> 33;
         case 7 -> 17;
         case 8 -> 36;
         case 9 -> 35;
         case 10 -> 29;
         case 11 -> 45;
         case 12 -> 20;
         case 13 -> 21;
         case 14 -> 48;
         case 15 -> 39;
         case 16 -> 8;
         case 17 -> 18;
         case 18 -> 47;
         case 19 -> 32;
         case 20 -> 13;
         case 21 -> 10;
         case 22 -> 1;
         case 23 -> 58;
         case 24 -> 42;
         case 25 -> 63;
         case 26 -> 16;
         case 27 -> 52;
         case 28 -> 27;
         case 29 -> 2;
         case 30 -> 5;
         case 31 -> 41;
         case 32 -> 30;
         case 33 -> 22;
         case 34 -> 4;
         case 35 -> 50;
         case 36 -> 25;
         case 37 -> 57;
         case 38 -> 6;
         case 39 -> 61;
         case 40 -> 19;
         case 41 -> 62;
         case 42 -> 0;
         case 43 -> 46;
         case 44 -> 7;
         case 45 -> 9;
         case 46 -> 26;
         case 47 -> 31;
         case 48 -> 12;
         case 49 -> 38;
         case 50 -> 28;
         case 51 -> 40;
         case 52 -> 11;
         case 53 -> 43;
         case 54 -> 37;
         case 55 -> 60;
         case 56 -> 49;
         case 57 -> 44;
         case 58 -> 24;
         case 59 -> 53;
         case 60 -> 14;
         case 61 -> 3;
         case 62 -> 54;
         default -> 51;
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

      o[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      n[0] = "\r`PZ";
      n[1] = int.class;
      o[1] = "java/lang/Integer";
      n[2] = "=y+1";
      n[3] = "\u001bL z";
      n[4] = "m\u0013Gx8u\u00183Lw):e+_p s\r";
      n[5] = "\u000e\b(*\u001d({(#%\fg\u000600\"\u0005.n";
      n[6] = void.class;
      o[6] = "java/lang/Void";
      n[7] = "\u0002LZ\fe7\tCKC\u00049\u0002HO\u0019";
      n[8] = "c5\rwZ>a#M4g\u0001ZvNm\nf8t\u000b3\u0019X";
      n[9] = "?Lk^]\u000b:[o9Bmh\u0005eZDW!Mh\u0003'";
      n[10] = "T-^^M*Q:Z9JL\u0003dPZTvJ,]\u00037";
      n[11] = "BlM\u001d\fi@z\r^1a{/\u000e\u0007\\1\u0019-KYO\u000fGr\u001f\u001d\t~K-\u0010\u001d1";
      n[12] = "|m\u0012=;\u001b~{R~\u0006\u0014E/Cz}\u0005{|\u0018+w}\u007f\u007f\u0013;~C,$B1\u0006";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = n[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(o[var4], false, j4.class.getClassLoader());
            n[var4] = var5;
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
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = o[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            n[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  n[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(519438346795008L, 0L);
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
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = o[var4];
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
            n[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(519438346795008L, 0L);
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
                  n[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(519438346795008L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 196 && var8 != 186 && var8 != 162 && var8 != 165) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)n[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 233) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'v') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)n[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 196) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 186) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 162) {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/j4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
