package a;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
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

public class KI {
   final CE4 Q;
   final PC<?>[] Y;
   final Z2<?>[] z;
   final C0k[] E;
   final _A<?>[] G;
   final long T;
   private static final long a = odd.tT(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[36];
   private static final String[] d = new String[36];

   private KI(long var1, CE4 var3) {
      var1 = a ^ var1;
      long var4 = var1 ^ 22425098793308L;
      long var6 = var1 ^ 81680791281812L;
      long var8 = var1 ^ 86056305087640L;
      super();
      this.Q = var3;
      String[] var10000 = a<"T">(5877007832707612123L, var1);
      this.Y = a<"º">(var3, 5876565360379921349L, var1).stream().sorted().map(var3::Q).toArray(PC[]::new);
      this.z = a<"º">(var3, 5876745903166743059L, var1).stream().sorted().map(var3::O).toArray(Z2[]::new);
      this.E = a<"º">(var3, 5876646155944465822L, var1).stream().sorted().map(var3::q).toArray(C0k[]::new);
      this.G = a<"º">(var3, 5876852553048816442L, var1).stream().sorted().map(var3::W).toArray(_A[]::new);
      byte[] var11 = a<"T">(new Object[]{var6, var3}, 5877142640239191797L, var1);
      Arena var12 = Arena.ofConfined();
      String[] var10 = var10000;

      try {
         eQ var13 = new eQ(var12, var8);
         MemorySegment var14 = var12.allocateFrom(ValueLayout.JAVA_BYTE, var11);

         try {
            a<"º">(var13, new Object[]{(int)b}, 5876800888265465233L, var1);
            Object[] var10004 = new Object[]{null, var14.address()};
            var10004[0] = 1;
            a<"º">(var13, var10004, 5877120749928282605L, var1);
            var10004 = new Object[]{null, (long)var11.length};
            var10004[0] = 2;
            a<"º">(var13, var10004, 5877120749928282605L, var1);
            this.T = a<"º">(var13, new Object[0], 5872799845801684031L, var1);
            if (this.T == 0L) {
               a<"º">(var13, new Object[]{var4}, 5872958372297850796L, var1);
               throw new IllegalArgumentException((String)null);
            }
         } catch (Throwable var16) {
            throw a<"T">(var16, 5876919799887653119L, var1);
         }
      } catch (Throwable var18) {
         try {
            if (var10 != null || var12 == null) {
               throw var18;
            }
         } catch (Throwable var17) {
            throw a<"T">(var17, 5876919799887653119L, var1);
         }

         try {
            var12.close();
         } catch (Throwable var15) {
            var18.addSuppressed(var15);
         }

         throw var18;
      }

      label52: {
         label51: {
            try {
               var21 = var12;
               if (var10 != null) {
                  break label51;
               }

               if (var12 == null) {
                  break label52;
               }
            } catch (Throwable var19) {
               throw a<"T">(var19, 5876919799887653119L, var1);
            }

            var21 = var12;
         }

         var21.close();
      }

      a<"v">(5872707459783151699L, var1).register(this, new Aq(this.T));
   }

   public static KI D(CE4 var0) {
      long var1 = a ^ 15334938594333L;
      long var3 = var1 ^ 9413412068757L;
      return new KI(var3, Objects.requireNonNull(var0, null));
   }

   static byte[] z(Object[] var0) {
      long var2 = (Long)var0[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 17382898038376L;
      long var6 = var2 ^ 43246612253169L;
      return a<"º">(new ae(var4, (CE4)var0[1]), new Object[]{var6}, 6597767800600949534L, var2);
   }

   static {
      a();
      long var0 = a ^ 34449872750071L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 7671633083885548364L;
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
      long var7 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      b = var7;
   }

   private static Throwable a(Throwable var0) {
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
         case 0 -> 50;
         case 1 -> 40;
         case 2 -> 46;
         case 3 -> 58;
         case 4 -> 53;
         case 5 -> 2;
         case 6 -> 4;
         case 7 -> 14;
         case 8 -> 17;
         case 9 -> 16;
         case 10 -> 1;
         case 11 -> 52;
         case 12 -> 59;
         case 13 -> 30;
         case 14 -> 49;
         case 15 -> 9;
         case 16 -> 48;
         case 17 -> 28;
         case 18 -> 20;
         case 19 -> 25;
         case 20 -> 51;
         case 21 -> 54;
         case 22 -> 55;
         case 23 -> 36;
         case 24 -> 24;
         case 25 -> 3;
         case 26 -> 47;
         case 27 -> 57;
         case 28 -> 63;
         case 29 -> 7;
         case 30 -> 19;
         case 31 -> 18;
         case 32 -> 43;
         case 33 -> 37;
         case 34 -> 35;
         case 35 -> 32;
         case 36 -> 41;
         case 37 -> 62;
         case 38 -> 61;
         case 39 -> 31;
         case 40 -> 10;
         case 41 -> 38;
         case 42 -> 56;
         case 43 -> 22;
         case 44 -> 33;
         case 45 -> 0;
         case 46 -> 27;
         case 47 -> 12;
         case 48 -> 29;
         case 49 -> 34;
         case 50 -> 21;
         case 51 -> 23;
         case 52 -> 8;
         case 53 -> 13;
         case 54 -> 5;
         case 55 -> 39;
         case 56 -> 6;
         case 57 -> 42;
         case 58 -> 60;
         case 59 -> 26;
         case 60 -> 44;
         case 61 -> 15;
         case 62 -> 45;
         default -> 11;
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
      c[0] = "]\\WI";
      c[1] = "CWi&Vl6wb)G#Wyi\"Cy#";
      c[2] = "^7";
      c[3] = "I]p\nn";
      c[4] = "EAQ$\u001e\f[IKkc\u001c[";
      c[5] = "Vu\u0000b";
      c[6] = "X\u00188\u001aB\u0005-83\u0015SJL68\u001eW\u00108";
      c[7] = "\u0007jP?\u0013A\feAp[B\u001fnO9S\u0003 nK1OT>nA3XC\u0019";
      c[8] = "\u0005l6=";
      c[9] = "\u0000Lr\u0003uB\u000bCcL\u000fF\u0018Bs\u00039B\u000f";
      c[10] = "\u007f*i_";
      c[11] = "2\u000e`\u0019c\u001dG.k\u0016rR:6x\u0011{\u001bR";
      c[12] = "gN\u0004F!{\u0012n\u000fI04s`\u0004B4n\u0007";
      c[13] = void.class;
      d[13] = "java/lang/Void";
      c[14] = "3=[K<2F\u001dPD-}'\u0013[O)'S";
      c[15] = "~[";
      c[16] = "Y\u0002<\\";
      c[17] = "\u0013mp#E3\u0018bal\u0019:\u001f\"E.\u000e>\u0017it";
      c[18] = "G\u00148o#1243`2~S:8k6$'";
      c[19] = long.class;
      d[19] = "java/lang/Long";
      c[20] = "=9kP\u0011PH\u0019`_\u0000\u001f)\u0017kT\u0004E]";
      c[21] = "\u000eA#%D,\u0005N2j94\u0016I;#";
      c[22] = "#\u0002,K&\u001e(\r=\u0004G\u0010#\u00069^";
      c[23] = "^1?ulA\u000ep5f\nfd5%hgC^3baf#";
      c[24] = "v\u0004`_ 6&EjLF\u0010L\u0000zB+4v\u0006=K*T";
      c[25] = "]ah0!i\r b#Giger-*k]c5$+\u000b";
      c[26] = "*QN\u0016\u0003\u0002(ZMDg\u001d\u0016\u0007J\u0010\r\u0014iZG\u001c\u0003x*\u001a[B[\u001a{\u0014J\ng";
      c[27] = "xn2CV\u007f(/8P0}Bj(^]}xloW\\\u001d";
      c[28] = ",\u0007k\u001a2:n\rgMB.\u0012\t#F9')\u000e`\u0018 G,N`\u0007\"|+\r>\u001eB";
      c[29] = "=Qa)L)lWfu*W\u0002Rds[er\u001f3/[\u0015";
      c[30] = "j\u0013k}(+h\u0018h/L.VEo{&=)\u0018bw(QgFya%!kDhvL";
      c[31] = "n3\\j!\u001d,9P=Q\u0012Pn\u0006g;\f/3\u000bk5`:;\u001fl<_6}\u0015fQ";
      c[32] = "\u0015zg``W\u0014p21]B\u007fq#s/\u001e\u000e{;gf";
      c[33] = "\u0015h\u001f\u0010\u0014F\u0017c\u001cBp_)>\u001b\u0016\u001aPVc\u0016\u001a\u0014<E9A\u001d\fVXm\u0010Bp";
      c[34] = "OS% \u0018\u0000]^.OcxMS\"%L\u0007\u0010^.+ \u0012\u0018J)\"\u001f\u001e^@#O";
      c[35] = "\u0004Gw\u0007!g\u0006LtUEM8\u0011s\u0001/qGL~\r!\u001dU\u001bu\u0004!w\u0004\u0000gVE";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, KI.class.getClassLoader());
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
            var12 = b(1599787775299336L, 0L);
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
            var23 = b(1599787775299336L, 0L);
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
            var23 = b(1599787775299336L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 226 && var8 != 'O' && var8 != 'v' && var8 != 201) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 186) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'T') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 226) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'O') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'v') {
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
         throw new RuntimeException("a/KI" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
