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

public class Xh extends PC<Au> {
   public static final Xh T;
   private static final long a = odd.iK(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[23];
   private static final String[] g = new String[23];

   private Xh(long var1) {
      var1 = a ^ var1;
      super(
         new ma(
            a<"q">(15715, 8513796424035939267L ^ var1),
            List.of(
               new CNr(
                  a<"q">(23179, 951164322388169775L ^ var1), new lR(b<"j">(1715107576583083823L, var1), a<"q">(15750, 373281774032401185L ^ var1), false), true
               ),
               new CNr(a<"q">(29570, 7833934807755488551L ^ var1), new lR(b<"j">(1714595184140825168L, var1), null, false), true)
            ),
            List.of(new Fn(a<"q">(689, 5232341930017197079L ^ var1), List.of())),
            List.of()
         ),
         Au.class
      );
   }

   @Override
   public List<_A<?>> s() {
      long var1 = a ^ 25806465833690L;
      return List.of(b<"j">(8393547928077168203L, var1));
   }

   public HQ q(Au var1, int var2) {
      long var3 = a ^ 95049694533394L;

      try {
         switch (var2) {
            case 0:
               return var1.U;
            case 1:
               return var1.A;
            default:
               throw b<"õ">(this, var2, -5064920349897608081L, var3);
         }
      } catch (Pl var5) {
         throw b<"N">(var5, -5065455096717013633L, var3);
      }
   }

   public void F(Au param1, int param2, DA param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Xh.a J
      // 03: ldc2_w 32741840476052
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -5102015296644808094
      // 0c: lload 4
      // 0e: invokedynamic N (JJ)Ljava/lang/String; bsm=a/Xh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: iload 2
      // 16: lookupswitch 45 1 0 18
      // 28: aload 1
      // 29: bipush 0
      // 2a: anewarray 135
      // 2d: invokevirtual a/Au.F ([Ljava/lang/Object;)V
      // 30: aload 6
      // 32: ifnull 5b
      // 35: goto 43
      // 38: ldc2_w -5100985355767673351
      // 3b: lload 4
      // 3d: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: aload 0
      // 44: iload 2
      // 45: ldc2_w -5101865339968000615
      // 48: lload 4
      // 4a: invokedynamic õ (Ljava/lang/Object;IJJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/Xh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: ldc2_w -5100985355767673351
      // 53: lload 4
      // 55: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xh.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: return
      // try (8 -> 16): 17 a/Pl
      // try (10 -> 27): 27 a/Pl
   }

   public Object H(Au var1, int var2) {
      long var3 = a ^ 54261849747928L;
      throw b<"õ">(this, var2, -6953804410143592508L, var3);
   }

   static {
      long var9 = a ^ 36542246468001L;
      long var11 = var9 ^ 27300529352297L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[5];
      int var5 = 0;
      String var4 = "RÉiÍ\u001a\u0005\u001cÌ5@\u001a=·¬Ó\u007f\u0010\u0085IF*\u0013àÇêdÎ\u001e\u0091Ce\u001a¼\u0010;fA\u0097ai\u009eÎï'd2\u008aº\u0099ã";
      int var6 = "RÉiÍ\u001a\u0005\u001cÌ5@\u001a=·¬Ó\u007f\u0010\u0085IF*\u0013àÇêdÎ\u001e\u0091Ce\u001a¼\u0010;fA\u0097ai\u009eÎï'd2\u008aº\u0099ã".length();
      char var3 = 16;
      int var14 = -1;

      label27:
      while (true) {
         String var15 = var4.substring(++var14, var14 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var15.getBytes("ISO-8859-1"));
            String var21 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var21;
                  if ((var14 += var3) >= var6) {
                     b = var7;
                     c = new ConcurrentHashMap();
                     T = new Xh(var11);
                     return;
                  }

                  var3 = var4.charAt(var14);
                  break;
               default:
                  var7[var5++] = var21;
                  if ((var14 += var3) < var6) {
                     var3 = var4.charAt(var14);
                     continue label27;
                  }

                  var4 = "Ã§7ääÎ^è\u0081µÂ\u008dÀG<ÞqÂ»\u008azü_å Ùj£\u009a\u000f¨ÓÊv³$(f\u008az\fWBjPR\u001d¥¥ñ}%\u000eR`N\u0004";
                  var6 = "Ã§7ääÎ^è\u0081µÂ\u008dÀG<ÞqÂ»\u008azü_å Ùj£\u009a\u000f¨ÓÊv³$(f\u008az\fWBjPR\u001d¥¥ñ}%\u000eR`N\u0004".length();
                  var3 = 24;
                  var14 = -1;
            }

            var15 = var4.substring(++var14, var14 + var3);
            var10001 = 0;
         }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 6508;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])e.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/Xh", var11);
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
         throw new RuntimeException("a/Xh" + " : " + var1 + " : " + var2.toString(), var5);
      }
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
         case 0 -> 9;
         case 1 -> 25;
         case 2 -> 62;
         case 3 -> 22;
         case 4 -> 27;
         case 5 -> 7;
         case 6 -> 50;
         case 7 -> 28;
         case 8 -> 53;
         case 9 -> 10;
         case 10 -> 44;
         case 11 -> 19;
         case 12 -> 55;
         case 13 -> 30;
         case 14 -> 43;
         case 15 -> 60;
         case 16 -> 54;
         case 17 -> 26;
         case 18 -> 21;
         case 19 -> 18;
         case 20 -> 56;
         case 21 -> 39;
         case 22 -> 31;
         case 23 -> 57;
         case 24 -> 14;
         case 25 -> 61;
         case 26 -> 17;
         case 27 -> 45;
         case 28 -> 8;
         case 29 -> 1;
         case 30 -> 63;
         case 31 -> 24;
         case 32 -> 41;
         case 33 -> 16;
         case 34 -> 33;
         case 35 -> 20;
         case 36 -> 23;
         case 37 -> 58;
         case 38 -> 2;
         case 39 -> 29;
         case 40 -> 6;
         case 41 -> 40;
         case 42 -> 49;
         case 43 -> 37;
         case 44 -> 12;
         case 45 -> 4;
         case 46 -> 47;
         case 47 -> 46;
         case 48 -> 13;
         case 49 -> 34;
         case 50 -> 11;
         case 51 -> 3;
         case 52 -> 42;
         case 53 -> 5;
         case 54 -> 38;
         case 55 -> 0;
         case 56 -> 36;
         case 57 -> 35;
         case 58 -> 59;
         case 59 -> 51;
         case 60 -> 48;
         case 61 -> 15;
         case 62 -> 32;
         default -> 52;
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
      f[0] = "g@J<";
      f[1] = "d DM";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "d\u0011\bt";
      f[4] = "\u00165:\u001b";
      f[5] = "9Jp\u007f";
      f[6] = void.class;
      g[6] = "java/lang/Void";
      f[7] = "A\u0002\u001a7";
      f[8] = "L@zqSvGOk>4tBDt_\bniGN\u007f\btBRIh\u001e\u007fVUe\u007f\u0013";
      f[9] = "Hk\u0005]\tICd\u0014\u0012hGHo\u0010H";
      f[10] = "]\u0013o\u000b";
      f[11] = "uiuWa<~fd\u0018\u001c$mamQ";
      f[12] = "\u007fy}9C\u0019!c*Wj`e\u007fo0A\u0012!=wW\u0013\u0002aewjAQ!a\u0013iJ^~=(+\u0014\\g\u0001";
      f[13] = "}J{u\u000b3x\u0018+q1w@\u001a\u007f{V4}\u001f-+R";
      f[14] = "\u0003`\u000b\" V]z\\L /_x\\t\"\u0017\u0018'U1I\u0010\u0000!]'qW_(\u0018L";
      f[15] = "#s+-o5%\u007f*p\u0006F\u001977(al)1;)<";
      f[16] = "\u0003Ik\u0015\u0003DG\u000bsr\u00126EPn\u001dUU\b\u000e'Hh";
      f[17] = "_>@w%]\u0001$\u0017\u0019\u0002$E8R~'V\u0001zJ\u0019uFA\"J$'\u0015\u0001&.\"5\u001e\u0003\u007fOd&DFF\u0012`1NG _k,@<";
      f[18] = "`m~Uxn>w);_\u0017:wm_u*h$-[\u0011)8xzBkqs.t;";
      f[19] = "\u0001}EN\u001fb_g\u0012 \u000f\u001b\u001b{WG\u001di_9O Oy\u001faO\u001d\u001d*_e+\u001a\u000fk_hJFGy\u001a\u0005";
      f[20] = "XU2ZDs\u0006Oe4u\n\u0002O!PI7P\u001caT-4\u0000@6MWlK\u001684";
      f[21] = "8f9$Kj=4i q\u001d\u00056=*\u0016m83oz\u0012";
      f[22] = "Z\u001c)Rf:\u0004\u0006~<eC\u0000\u0006:Xk~RUz\\\u000f}\u0002\t-Eu%I_#<";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Xh.class.getClassLoader());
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
            var12 = f(657830400550732L, 0L);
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
            var23 = f(657830400550732L, 0L);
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
            var23 = f(657830400550732L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'S' && var8 != 239 && var8 != 'j' && var8 != 'n') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 245) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'N') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'S') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 239) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'j') {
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
         throw new RuntimeException("a/Xh" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
