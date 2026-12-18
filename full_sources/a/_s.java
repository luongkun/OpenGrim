package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class _s extends _A<CFV> {
   public static final _s T;
   public static final long w;
   private static final long a = odd.CJ(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[24];
   private static final String[] f = new String[24];

   private _s(long var1) {
      var1 = a ^ var1;
      super(
         new QR(
            a<"x">(22858, 3567008838807376425L ^ var1),
            List.of(new FC(a<"x">(15029, 230823493047693783L ^ var1), new lR(b<"é">(-384413038080982806L, var1), null, false))),
            List.of()
         ),
         CFV.class
      );
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean a(CFV var1, int var2) {
      long var3 = a ^ 64718271904741L;
      throw b<"Õ">(this, var2, b<"é">(-2039291371366163267L, var3), -2038918249413165422L, var3);
   }

   public int d(CFV param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_s.a J
      // 03: ldc2_w 716673539062
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -4350154455249699199
      // 0b: lload 3
      // 0c: invokedynamic Ö (JJ)Z bsm=a/_s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: iload 2
      // 14: iload 5
      // 16: ifne 47
      // 19: lookupswitch 49 1 0 29
      // 2c: ldc2_w -4348362878498273170
      // 2f: lload 3
      // 30: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/_s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: invokevirtual a/CFV.LN ()I
      // 3a: goto 47
      // 3d: ldc2_w -4348362878498273170
      // 40: lload 3
      // 41: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/_s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: goto 5f
      // 4a: aload 0
      // 4b: iload 2
      // 4c: ldc2_w -4348734968243701274
      // 4f: lload 3
      // 50: invokedynamic é (JJ)La/f9; bsm=a/_s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w -4348378422244565375
      // 58: lload 3
      // 59: invokedynamic Õ (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public float e(CFV var1, int var2) {
      long var3 = a ^ 77848541233838L;
      throw b<"Õ">(this, var2, b<"é">(1945179286483735537L, var3), 1945329322429794265L, var3);
   }

   public CharSequence R(CFV var1, int var2) {
      long var3 = a ^ 65217965892600L;
      throw b<"Õ">(this, var2, b<"é">(4300577307111851285L, var3), 4299054367442560655L, var3);
   }

   public Object Q(CFV var1, int var2) {
      long var3 = a ^ 130218566908302L;
      throw b<"Õ">(this, var2, b<"é">(-2170840856713574800L, var3), -2171014205692592903L, var3);
   }

   static {
      long var16 = a ^ 103349578695283L;
      long var18 = var16 ^ 97880776243421L;
      b();
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var16 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[2];
      int var12 = 0;
      String var11 = "¯\t\u001cåÅß\u0002¨UÛHU\u0005\u000f\rÙß\u0092\"`]Î\u008f¢5\u0019Û¿\u0001-+ö\u0010\u0019\u0006´«py\u0099Þ\u0098kjD@\r\u0098V";
      int var13 = "¯\t\u001cåÅß\u0002¨UÛHU\u0005\u000f\rÙß\u0092\"`]Î\u008f¢5\u0019Û¿\u0001-+ö\u0010\u0019\u0006´«py\u0099Þ\u0098kjD@\r\u0098V".length();
      char var10 = ' ';
      int var9 = -1;

      while (true) {
         byte[] var15 = var7.doFinal(var11.substring(++var9, var9 + var10).getBytes("ISO-8859-1"));
         String var24 = a(var15).intern();
         byte var10001 = -1;
         var14[var12++] = var24;
         if ((var9 += var10) >= var13) {
            b = var14;
            c = new ConcurrentHashMap();
            Cipher var2;
            var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var3 = 1; var3 < 8; var3++) {
               var10003[var3] = (byte)(var16 << var3 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var4 = -8436078085193139706L;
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
            long var27 = (var6[0] & 255L) << 56
               | (var6[1] & 255L) << 48
               | (var6[2] & 255L) << 40
               | (var6[3] & 255L) << 32
               | (var6[4] & 255L) << 24
               | (var6[5] & 255L) << 16
               | (var6[6] & 255L) << 8
               | var6[7] & 255L;
            var10001 = -1;
            long var0 = var27;
            w = var0;
            T = new _s(var18);
            return;
         }

         var10 = var11.charAt(var9);
      }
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 29133;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/_s", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = c.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String a(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/_s" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 48;
         case 1 -> 28;
         case 2 -> 37;
         case 3 -> 63;
         case 4 -> 23;
         case 5 -> 38;
         case 6 -> 20;
         case 7 -> 24;
         case 8 -> 11;
         case 9 -> 47;
         case 10 -> 54;
         case 11 -> 41;
         case 12 -> 5;
         case 13 -> 12;
         case 14 -> 13;
         case 15 -> 29;
         case 16 -> 44;
         case 17 -> 51;
         case 18 -> 26;
         case 19 -> 57;
         case 20 -> 2;
         case 21 -> 50;
         case 22 -> 15;
         case 23 -> 45;
         case 24 -> 19;
         case 25 -> 27;
         case 26 -> 46;
         case 27 -> 18;
         case 28 -> 55;
         case 29 -> 17;
         case 30 -> 36;
         case 31 -> 40;
         case 32 -> 32;
         case 33 -> 62;
         case 34 -> 25;
         case 35 -> 10;
         case 36 -> 31;
         case 37 -> 7;
         case 38 -> 14;
         case 39 -> 60;
         case 40 -> 35;
         case 41 -> 33;
         case 42 -> 16;
         case 43 -> 56;
         case 44 -> 49;
         case 45 -> 3;
         case 46 -> 1;
         case 47 -> 22;
         case 48 -> 53;
         case 49 -> 58;
         case 50 -> 39;
         case 51 -> 21;
         case 52 -> 6;
         case 53 -> 59;
         case 54 -> 30;
         case 55 -> 43;
         case 56 -> 9;
         case 57 -> 4;
         case 58 -> 34;
         case 59 -> 52;
         case 60 -> 61;
         case 61 -> 0;
         case 62 -> 42;
         default -> 8;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      e[0] = "(e!E";
      e[1] = "5G5\u0015~";
      e[2] = int.class;
      f[2] = "java/lang/Integer";
      e[3] = boolean.class;
      f[3] = "java/lang/Boolean";
      e[4] = "LB\u0017\nN4GM\u0006E#0GQ2\u000e\u0011-CM\u0002\u000e";
      e[5] = "F*\r(";
      e[6] = " pJg@$+\u007f[(<=$eUk\u000b\r2rYv\u001a!%\u007f";
      e[7] = float.class;
      f[7] = "java/lang/Float";
      e[8] = "oH!\u001c\u0018IdG0SyGoL4\t";
      e[9] = "lG&bo";
      e[10] = "s3F5";
      e[11] = "\u001c%\u0012X\u0006[Y=HZ}d'e\u000fF\u0005BE \u0017\u001c\u0007";
      e[12] = "cv|\u0014uI2a<jw0f0`WcH16l\u000e\u001a\t?in\u0013qIgorj'_#}{\te\u000e2o\u0003";
      e[13] = "R\b\u0014\u001a\u000e-\u0006\u0005\u0004\u001fcel_UX^w\u000f\u0000\u000e\u001f\u0018\u001c";
      e[14] = "b\u007f\f4\u001b\u001c'gV6`\u0007Y?\u0011*\u0018\u0005;z\tp\u001a";
      e[15] = "X\u001e[\u0011,\u0000\t\t\u001bo*y]XGR:\u0001\n^K\u000bC@\u0004\u0001I\u0016(\u0000\\\u0007UoyH\u0018YO\f&\u0013_\u001f$";
      e[16] = "\u000b@f<c\u0001ZW&BUx\u000e\u0006z\u007fu\u0000Y\u0000v&\fAW_t;g\u0001\u000fYhB1\u001cV^}yw\u0017X\u0003\u0019";
      e[17] = ")qFtHali\u001cv3@\u00121[jKxptC0I";
      e[18] = "\u0016,5C\u0000\u0006S4oA{\u000b-l(]\u0003\u001fO)0\u0007\u0001";
      e[19] = "LY0< \u0015\u001dNpB\u0015lI\u001f,\u007f6\u0014\u001e\u0019 &OU\u0010F\";$\u0015H@>Bu\u001c\u0017]/&#\u0000\b\u0018O";
      e[20] = "\u0001\u001bxnr\u000fP\f8\u0010~v\u0004\u0001b}d\u001dDYda\u001dMF\u0007\u007fk\u007f\b^]}\u0010!\u000eC\u000e\u007f !F]\u0005\u0007";
      e[21] = "r%\u001dFt\u001c#2]8wewc\u0001\u0005b\u001d e\r\\\u001b\\.:\u000fAp\u001cv<\u00138\"\u0005+2\u001bSb]-.b";
      e[22] = "[Kb\u0019;I\u001eS8\u001b@a`\u000b\u007f\u00078P\u0002Ng]:";
      e[23] = "-'FKh5|0\u00065nL.d\u0003GyuwaXI\u0007s(gKK>*-<E5";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, _s.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(568500634937665L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(568500634937665L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(568500634937665L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 163 && var8 != 235 && var8 != 233 && var8 != 222) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 213) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 214) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 163) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 235) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 233) {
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
         throw new RuntimeException("a/_s" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
