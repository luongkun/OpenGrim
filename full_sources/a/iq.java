package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public enum iq {
   b,
   w,
   M,
   D,
   o,
   Y;

   private static final iq[] t;
   private static final iq[] U;
   private final int Z;
   private final aC I;
   private final CU s;
   private final wq p;
   private static final long a = odd.xb(MethodHandles.lookup().lookupClass());
   private static final long c;
   private static final Object[] d = new Object[7];
   private static final String[] e = new String[7];

   iq(int var3, aC var4, CU var5, wq var6) {
      this.Z = var3;
      this.I = var4;
      this.s = var5;
      this.p = var6;
   }

   public aC V() {
      return this.I;
   }

   public CU Q() {
      return this.s;
   }

   public iq D() {
      return t[this.Z];
   }

   public iq L() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/iq.a J
      // 03: ldc2_w 61676400756583
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5820759654202611624
      // 0b: lload 1
      // 0c: invokedynamic Ä (JJ)[La/AY; bsm=a/iq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 52
      // 17: invokevirtual a/iq.ordinal ()I
      // 1a: tableswitch 77 2 5 40 59 65 71
      // 38: ldc2_w 5820780626334935392
      // 3b: lload 1
      // 3c: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/iq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: getstatic a/iq.Y La/iq;
      // 45: goto 52
      // 48: ldc2_w 5820780626334935392
      // 4b: lload 1
      // 4c: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/iq.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: goto 75
      // 55: getstatic a/iq.o La/iq;
      // 58: goto 75
      // 5b: getstatic a/iq.M La/iq;
      // 5e: goto 75
      // 61: getstatic a/iq.D La/iq;
      // 64: goto 75
      // 67: new java/lang/IllegalStateException
      // 6a: dup
      // 6b: aload 0
      // 6c: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 6f: pop
      // 70: aconst_null
      // 71: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 74: athrow
      // 75: areturn
      // try (8 -> 13): 13 java/lang/IllegalStateException
      // try (11 -> 18): 19 java/lang/IllegalStateException
   }

   public int K() {
      return this.p.W();
   }

   public int s() {
      return this.p.O();
   }

   public int V() {
      return this.p.S();
   }

   public wq f() {
      return this.p;
   }

   public int f() {
      long var1 = a ^ 56824635771360L;
      AY[] var3 = a<"Ä">(-2431814441002362577L, var1);

      try {
         int var10000 = this.ordinal();
         if (var3 != null) {
            return var10000;
         }

         switch (var10000) {
            case 2:
               return 2;
            case 3:
               return 0;
            case 4:
               return 1;
            case 5:
               return 3;
         }
      } catch (IllegalStateException var4) {
         throw a<"Ä">(var4, -2431773832161990681L, var1);
      }

      return -1;
   }

   public static iq l(double var0) {
      return U[(int)Math.floor(var0 / 90.0 + 0.5) & 3];
   }

   public static iq i(CU var0, aC var1) {
      label70: {
         label71: {
            try {
               switch (var0) {
                  case h:
                     break;
                  case G:
                     break label71;
                  case V:
                     break label70;
                  default:
                     throw new MatchException(null, null);
               }
            } catch (IllegalStateException var5) {
               throw a(var5);
            }

            try {
               if (var1 == aC.T) {
                  return Y;
               }
            } catch (IllegalStateException var4) {
               throw a(var4);
            }

            return o;
         }

         try {
            if (var1 == aC.T) {
               return w;
            }
         } catch (IllegalStateException var3) {
            throw a(var3);
         }

         return b;
      }

      try {
         if (var1 == aC.T) {
            return D;
         }
      } catch (IllegalStateException var2) {
         throw a(var2);
      }

      return M;
   }

   public static iq C(double var0, double var2, double var4) {
      long var6 = a ^ 36916000039159L;
      float var9 = (float)var0;
      AY[] var10000 = a<"Ä">(-5235602122664775624L, var6);
      float var10 = (float)var2;
      AY[] var8 = var10000;
      float var11 = (float)var4;
      iq var12 = M;
      float var13 = Float.MIN_VALUE;
      iq[] var14 = t;
      int var15 = var14.length;
      int var16 = 0;

      while (true) {
         if (var16 < var15) {
            var20 = var14[var16];
            if (var8 != null) {
               break;
            }

            iq var17 = var20;
            var10000 = var8;
            float var18 = var9 * var17.p.W() + var10 * var17.p.O() + var11 * var17.p.S();

            label30: {
               label29: {
                  try {
                     if (var10000 != null) {
                        break label30;
                     }

                     if (!(var18 > var13)) {
                        break label29;
                     }
                  } catch (IllegalStateException var19) {
                     throw a<"Ä">(var19, -5235565783323537680L, var6);
                  }

                  var13 = var18;
                  var12 = var17;
               }

               var16++;
            }

            if (var8 == null) {
               continue;
            }
         }

         var20 = var12;
         break;
      }

      return var20;
   }

   @Override
   public String toString() {
      return this.name().toLowerCase(Locale.ROOT);
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var14 = a ^ 42205555906150L;
      long var16 = var14 ^ 113593526413722L;
      a();
      Cipher var6;
      Cipher var10000 = var6 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var7 = 1; var7 < 8; var7++) {
         var10003[var7] = (byte)(var14 << var7 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var5 = new String[6];
      int var11 = 0;
      String var10 = "íf}8J\u0012D\f\b¿b'èð(^-\b(+\u009e\u0004È\r\u00ady\bú±pq(å«\u009a";
      int var12 = "íf}8J\u0012D\f\b¿b'èð(^-\b(+\u009e\u0004È\r\u00ady\bú±pq(å«\u009a".length();
      char var9 = '\b';
      int var19 = -1;

      label37:
      while (true) {
         String var20 = var10.substring(++var19, var19 + var9);
         byte var10001 = -1;

         while (true) {
            byte[] var13 = var6.doFinal(var20.getBytes("ISO-8859-1"));
            String var28 = a(var13).intern();
            switch (var10001) {
               case 0:
                  var5[var11++] = var28;
                  if ((var19 += var9) >= var12) {
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 4483590109134639907L;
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
                     long var32 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     var10001 = -1;
                     c = var32;
                     b = new iq(1, aC.V, CU.G, new wq(0, -1, 0));
                     w = new iq(0, aC.T, CU.G, new wq(0, 1, 0));
                     M = new iq(3, aC.V, CU.V, new wq(0, 0, -1));
                     D = new iq(2, aC.T, CU.V, new wq(0, 0, 1));
                     o = new iq(5, aC.V, CU.h, new wq(-1, 0, 0));
                     Y = new iq(4, aC.T, CU.h, new wq(1, 0, 0));
                     t = values();
                     U = new iq[]{D, o, M, Y};
                     return;
                  }

                  var9 = var10.charAt(var19);
                  break;
               default:
                  var5[var11++] = var28;
                  if ((var19 += var9) < var12) {
                     var9 = var10.charAt(var19);
                     continue label37;
                  }

                  var10 = "\u0012t\u009b\u0084fÈ÷Á\b\u000eÍ\u009a\u0092\u0002_ÍÝ";
                  var12 = "\u0012t\u009b\u0084fÈ÷Á\b\u000eÍ\u009a\u0092\u0002_ÍÝ".length();
                  var9 = '\b';
                  var19 = -1;
            }

            var20 = var10.substring(++var19, var19 + var9);
            var10001 = 0;
         }
      }
   }

   private static IllegalStateException a(IllegalStateException var0) {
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

      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 54;
         case 1 -> 37;
         case 2 -> 24;
         case 3 -> 2;
         case 4 -> 9;
         case 5 -> 56;
         case 6 -> 30;
         case 7 -> 18;
         case 8 -> 45;
         case 9 -> 62;
         case 10 -> 23;
         case 11 -> 47;
         case 12 -> 0;
         case 13 -> 16;
         case 14 -> 8;
         case 15 -> 12;
         case 16 -> 57;
         case 17 -> 11;
         case 18 -> 4;
         case 19 -> 25;
         case 20 -> 49;
         case 21 -> 35;
         case 22 -> 50;
         case 23 -> 48;
         case 24 -> 32;
         case 25 -> 44;
         case 26 -> 58;
         case 27 -> 20;
         case 28 -> 38;
         case 29 -> 19;
         case 30 -> 43;
         case 31 -> 63;
         case 32 -> 41;
         case 33 -> 15;
         case 34 -> 21;
         case 35 -> 5;
         case 36 -> 26;
         case 37 -> 46;
         case 38 -> 60;
         case 39 -> 33;
         case 40 -> 31;
         case 41 -> 17;
         case 42 -> 27;
         case 43 -> 55;
         case 44 -> 6;
         case 45 -> 59;
         case 46 -> 29;
         case 47 -> 10;
         case 48 -> 36;
         case 49 -> 34;
         case 50 -> 40;
         case 51 -> 52;
         case 52 -> 7;
         case 53 -> 13;
         case 54 -> 51;
         case 55 -> 3;
         case 56 -> 39;
         case 57 -> 14;
         case 58 -> 1;
         case 59 -> 42;
         case 60 -> 53;
         case 61 -> 61;
         case 62 -> 28;
         default -> 22;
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
      d[0] = "\u0016x\u0006\u0018";
      d[1] = "K-7\b\"K+";
      d[2] = "H:\u001f\u0006";
      d[3] = ";\u00000\nn\u00140\u000f!E\t\u0014=\u0004!\n,+%\u00002\u000e\u0005\u00002\u00046\u001f)\u0017?";
      d[4] = "\u0011\u001c3>o\u001e\u001a\u0013\"q\u000e\u0010\u0011\u0018&+";
      d[5] = "`O\u0014c\fxlD\u0010\u001f\u001e@:\u001eBf\u0018$b\\Jp`";
      d[6] = "\u0007GCK0rZL\u0016\u000eZd>\r\u0014J1o@ZE\u001e<\r\u0004^@\u001c8sS\u000f\u0014\u0011Z";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, iq.class.getClassLoader());
            d[var4] = var5;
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
      Object var5 = d[var4];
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
            d[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  d[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(305232045538474L, 0L);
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
      Object var5 = d[var4];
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
            d[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(305232045538474L, 0L);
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
                  d[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(305232045538474L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 195 && var8 != 253 && var8 != 218 && var8 != 232) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 209) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 196) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 195) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 253) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 218) {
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
         throw new RuntimeException("a/iq" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
