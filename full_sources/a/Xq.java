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

public class Xq extends PC<dN> {
   public static final Xq B;
   private static final long a = odd.pH(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[7];
   private static final String[] g = new String[7];

   private Xq(int var1, int var2) {
      long var3 = ((long)var1 << 32 | (long)var2 << 32 >>> 32) ^ a;
      super(
         new ma(
            a<"j">(15595, 8189824464741331089L ^ var3),
            List.of(
               new CNr(a<"j">(131, 8340909933692210429L ^ var3), new lR(f9.g, null, false), true),
               new CNr(a<"j">(25069, 3745149997504671126L ^ var3), new lR(f9.c, a<"j">(20578, 9066901780202363931L ^ var3), false), false),
               new CNr(a<"j">(18603, 6802528236567200984L ^ var3), new lR(f9.g, null, false), true),
               new CNr(a<"j">(2917, 7475708861473769240L ^ var3), new lR(f9.g, null, false), true),
               new CNr(a<"j">(32303, 7022526248534061648L ^ var3), new lR(f9.K, null, false), true),
               new CNr(a<"j">(2973, 2699056934268422127L ^ var3), new lR(f9.q, null, false), true),
               new CNr(a<"j">(32754, 2470414726563246978L ^ var3), new lR(f9.g, null, false), true),
               new CNr(a<"j">(27457, 900133823473559353L ^ var3), new lR(f9.q, null, false), true)
            ),
            List.of(new Fn(a<"j">(5072, 3321156872862228396L ^ var3), List.of(new lR(f9.K, null, false)))),
            List.of()
         ),
         dN.class
      );
   }

   @Override
   public List<_A<?>> s() {
      return List.of(_n.j);
   }

   public HQ V(dN var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.h;
            case 1:
               return var1.m;
            case 2:
               return var1.Q;
            case 3:
               return var1.X;
            case 4:
               return var1.H;
            case 5:
               return var1.O;
            case 6:
               return var1.w;
            case 7:
               return var1.x;
            default:
               throw this.b(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public void N(dN param1, int param2, DA param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Xq.a J
      // 03: ldc2_w 93371122471653
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -5072082933035817612
      // 0c: lload 4
      // 0e: invokedynamic Ä (JJ)[La/AY; bsm=a/Xq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: iload 2
      // 16: lookupswitch 60 1 0 18
      // 28: aload 1
      // 29: aload 3
      // 2a: bipush 0
      // 2b: invokeinterface a/DA.a (I)I 2
      // 30: bipush 1
      // 31: anewarray 171
      // 34: dup_x1
      // 35: swap
      // 36: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 39: bipush 0
      // 3a: swap
      // 3b: aastore
      // 3c: invokevirtual a/dN.I ([Ljava/lang/Object;)V
      // 3f: aload 6
      // 41: ifnull 63
      // 44: goto 52
      // 47: ldc2_w -5072025160686899071
      // 4a: lload 4
      // 4c: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: aload 0
      // 53: iload 2
      // 54: invokevirtual a/Xq.F (I)Ljava/lang/IndexOutOfBoundsException;
      // 57: athrow
      // 58: ldc2_w -5072025160686899071
      // 5b: lload 4
      // 5d: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: return
      // try (8 -> 25): 26 a/Pl
      // try (10 -> 34): 34 a/Pl
   }

   public Object L(dN var1, int var2) {
      throw this.P(var2);
   }

   static {
      long var9 = a ^ 13407448126015L;
      int var11 = (int)((var9 ^ 65358059375798L) >>> 32);
      int var12 = (int)((var9 ^ 65358059375798L) << 32 >>> 32);
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[11];
      int var5 = 0;
      String var4 = "\u0095·0!öne\u0017SL¤ [#\u0093\u001b\u0013ä¥ô\u001c\u0000?4\u0010\u000eiP_\u0098kY±°`LdV®ä¾\u00107²Ê\u0086Tª{6ÄÓ\u0003©YÈ°ß \u008aYÝ6Ü\u0084>\u008cn<®ü\t\u0019\u001f\u000f52¥\u0001Ë\u0082®¶-\u007f?H\u008aVàA\u0010ÜÔ·i\u001bbP{\u0003ë\u008e+G÷2\u009e\u0010ç_¦`caBÿ\u008d\u001f\u0006ü± \n\u001f\u0010~\u0003g\u001b\u0086\u0090ÐÐ\u0085\u0081\u007f§Ï\u008d\u0083³\u0010t7V{?\u0082íÎ7\u00199ñ£Upì\u0010\u0089ª\u0001ØÞ>F2a hU\u0014.þ3";
      int var6 = "\u0095·0!öne\u0017SL¤ [#\u0093\u001b\u0013ä¥ô\u001c\u0000?4\u0010\u000eiP_\u0098kY±°`LdV®ä¾\u00107²Ê\u0086Tª{6ÄÓ\u0003©YÈ°ß \u008aYÝ6Ü\u0084>\u008cn<®ü\t\u0019\u001f\u000f52¥\u0001Ë\u0082®¶-\u007f?H\u008aVàA\u0010ÜÔ·i\u001bbP{\u0003ë\u008e+G÷2\u009e\u0010ç_¦`caBÿ\u008d\u001f\u0006ü± \n\u001f\u0010~\u0003g\u001b\u0086\u0090ÐÐ\u0085\u0081\u007f§Ï\u008d\u0083³\u0010t7V{?\u0082íÎ7\u00199ñ£Upì\u0010\u0089ª\u0001ØÞ>F2a hU\u0014.þ3"
         .length();
      char var3 = 24;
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
                     B = new Xq(var11, var12);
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

                  var4 = "úw}}/m\r\u0085Ô\u000f£¥í\u0095l^\u0010ªV(\u009d\u0011\u00ad\u0007p{³WBÈßÁ\u00ad";
                  var6 = "úw}}/m\r\u0085Ô\u000f£¥í\u0095l^\u0010ªV(\u009d\u0011\u00ad\u0007p{³WBÈßÁ\u00ad".length();
                  var3 = 16;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 4851;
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
         throw new RuntimeException("a/Xq", var11);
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
         throw new RuntimeException("a/Xq" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 4;
         case 1 -> 26;
         case 2 -> 25;
         case 3 -> 52;
         case 4 -> 1;
         case 5 -> 3;
         case 6 -> 42;
         case 7 -> 36;
         case 8 -> 27;
         case 9 -> 19;
         case 10 -> 44;
         case 11 -> 20;
         case 12 -> 43;
         case 13 -> 28;
         case 14 -> 14;
         case 15 -> 9;
         case 16 -> 54;
         case 17 -> 6;
         case 18 -> 45;
         case 19 -> 24;
         case 20 -> 50;
         case 21 -> 51;
         case 22 -> 18;
         case 23 -> 40;
         case 24 -> 13;
         case 25 -> 0;
         case 26 -> 62;
         case 27 -> 35;
         case 28 -> 17;
         case 29 -> 5;
         case 30 -> 59;
         case 31 -> 60;
         case 32 -> 48;
         case 33 -> 8;
         case 34 -> 16;
         case 35 -> 30;
         case 36 -> 7;
         case 37 -> 39;
         case 38 -> 41;
         case 39 -> 53;
         case 40 -> 38;
         case 41 -> 61;
         case 42 -> 34;
         case 43 -> 29;
         case 44 -> 32;
         case 45 -> 55;
         case 46 -> 37;
         case 47 -> 63;
         case 48 -> 10;
         case 49 -> 46;
         case 50 -> 15;
         case 51 -> 12;
         case 52 -> 22;
         case 53 -> 11;
         case 54 -> 33;
         case 55 -> 23;
         case 56 -> 56;
         case 57 -> 21;
         case 58 -> 57;
         case 59 -> 31;
         case 60 -> 49;
         case 61 -> 58;
         case 62 -> 47;
         default -> 2;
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
      f[0] = "86a\u000b";
      f[1] = "+#\u0018s&nK";
      f[2] = "Y7V7";
      f[3] = "\u0005SvM";
      f[4] = "9\u0010dJ502\u001fu\u0005T>9\u0014q_";
      f[5] = "\u0002MA\u0006\nYCO\u0005h)#KO\u0006\u0014\nGF\f^h";
      f[6] = "\u0018b9T/\u000e\u001d>nDS\u0004!?k\u0004mV\u001bj6@)m\u001b9i\u0004hWNd-@S";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Xq.class.getClassLoader());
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
            var12 = f(312165598061190L, 0L);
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
            var23 = f(312165598061190L, 0L);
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
            var23 = f(312165598061190L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'c' && var8 != 232 && var8 != 'K' && var8 != 'B') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 192) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 196) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'c') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 232) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'K') {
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
         throw new RuntimeException("a/Xq" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
