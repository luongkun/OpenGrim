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

public class XE extends PC<CN9> {
   public static final XE e;
   private static final long a = odd.KF(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map f = new HashMap(13);
   private static final Object[] g = new Object[7];
   private static final String[] h = new String[7];

   private XE(long var1) {
      var1 = a ^ var1;
      super(
         new ma(
            a<"o">(6422, 4472050817331447051L ^ var1),
            List.of(
               new CNr(a<"o">(27148, 3252652851009304094L ^ var1), new lR(f9.B, a<"o">(15671, 8848036859723768110L ^ var1), true), true),
               new CNr(a<"o">(18552, 4563502766036456548L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"o">(13640, 2006943345987774806L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"o">(29982, 3974902413019752710L ^ var1), new lR(f9.q, null, false), true),
               new CNr(a<"o">(25033, 2218505775118237146L ^ var1), new lR(f9.B, a<"o">(30271, 143552351408466478L ^ var1), false), true),
               new CNr(a<"o">(17225, 5060761289702514515L ^ var1), new lR(f9.q, null, false), true)
            ),
            List.of(new Fn(a<"o">(24695, 2124104234026712168L ^ var1), List.of()), new Fn(a<"o">(676, 2335075039882796735L ^ var1), List.of())),
            List.of()
         ),
         CN9.class
      );
   }

   @Override
   public List<_A<?>> s() {
      return List.of(_D.v, _Y.X);
   }

   public HQ K(CN9 var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.D;
            case 1:
               return var1.F;
            case 2:
               return var1.p;
            case 3:
               return var1.L;
            case 4:
               return var1.V;
            case 5:
               return var1.G;
            default:
               throw this.b(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public void x(CN9 param1, int param2, DA param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/XE.a J
      // 03: ldc2_w 89929373926793
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -183910208643310588
      // 0c: lload 4
      // 0e: invokedynamic â (JJ)[La/AY; bsm=a/XE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: iload 2
      // 16: lookupswitch 72 2 0 26 1 49
      // 30: aload 1
      // 31: invokevirtual a/CN9.Y ()V
      // 34: aload 6
      // 36: ifnonnull 6f
      // 39: goto 47
      // 3c: ldc2_w -183952039273279114
      // 3f: lload 4
      // 41: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/XE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: aload 1
      // 48: invokevirtual a/CN9.N ()V
      // 4b: aload 6
      // 4d: ifnonnull 6f
      // 50: goto 5e
      // 53: ldc2_w -183952039273279114
      // 56: lload 4
      // 58: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/XE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: aload 0
      // 5f: iload 2
      // 60: invokevirtual a/XE.F (I)Ljava/lang/IndexOutOfBoundsException;
      // 63: athrow
      // 64: ldc2_w -183952039273279114
      // 67: lload 4
      // 69: invokedynamic â (Ljava/lang/Object;JJ)La/Pl; bsm=a/XE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: return
      // try (8 -> 14): 15 a/Pl
      // try (10 -> 23): 24 a/Pl
      // try (19 -> 32): 32 a/Pl
   }

   public Object T(CN9 var1, int var2) {
      throw this.P(var2);
   }

   static {
      long var9 = a ^ 85520960513798L;
      long var11 = var9 ^ 21335890239814L;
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
      String var4 = "\u0098A\u0014Í`Òl\u0012rb\u0084\u0088¢8\u008f,\u0010\u0018öIjc%×XÿÄà6\u001cÐú\u0091\u0018)\u0094\\T`#ì,g\u0088\u001d\u008a\u008fZ£ê\u0012w«\u001cuç?é ¶T¥n¨\u0090T;(\u008bU¶=\bÙÝR)°\u0086\u001fN.\u0007\u009d³3S\u009a\u001eY\u009b\u0010pØ\u009aÂ\u0092\u0010ºo\u009a5.\u0007 \r¶\u0090 \u0003Óóø´¤f²«\n&F\u009a·\b,L\u0018¯RpO\nâÎÖ3p\u0001È\u001dF m\u0005²\u0093\t\u0013\u0016³V¯ê\u001f2\u0092ïö\u0080î\u0094g\u008f½x\"dºUÃ2R+/ \u0083_åvin¤²\b&Î\u001fnª\u0091\u0095ÞO¡~\u009dO6\\N9\u0017ý\u008dæÁÄ\u0010²¸×=Å\u0014\u008edö[K[¤\u0094±´";
      int var6 = "\u0098A\u0014Í`Òl\u0012rb\u0084\u0088¢8\u008f,\u0010\u0018öIjc%×XÿÄà6\u001cÐú\u0091\u0018)\u0094\\T`#ì,g\u0088\u001d\u008a\u008fZ£ê\u0012w«\u001cuç?é ¶T¥n¨\u0090T;(\u008bU¶=\bÙÝR)°\u0086\u001fN.\u0007\u009d³3S\u009a\u001eY\u009b\u0010pØ\u009aÂ\u0092\u0010ºo\u009a5.\u0007 \r¶\u0090 \u0003Óóø´¤f²«\n&F\u009a·\b,L\u0018¯RpO\nâÎÖ3p\u0001È\u001dF m\u0005²\u0093\t\u0013\u0016³V¯ê\u001f2\u0092ïö\u0080î\u0094g\u008f½x\"dºUÃ2R+/ \u0083_åvin¤²\b&Î\u001fnª\u0091\u0095ÞO¡~\u009dO6\\N9\u0017ý\u008dæÁÄ\u0010²¸×=Å\u0014\u008edö[K[¤\u0094±´"
         .length();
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
                     e = new XE(var11);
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

                  var4 = "¡N\u008bKA?Ø.\u0089kgÕóÅ\u0081\u0018 ,\u001a@¿%WEu\u0018iòMa-Mu/ø\u0019\r$\u009d\u001c*¨ðüB{\u0092*µ";
                  var6 = "¡N\u008bKA?Ø.\u0089kgÕóÅ\u0081\u0018 ,\u001a@¿%WEu\u0018iòMa-Mu/ø\u0019\r$\u009d\u001c*¨ðüB{\u0092*µ".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 6747;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])f.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/XE", var11);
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
         throw new RuntimeException("a/XE" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 18;
         case 1 -> 5;
         case 2 -> 55;
         case 3 -> 12;
         case 4 -> 62;
         case 5 -> 16;
         case 6 -> 56;
         case 7 -> 28;
         case 8 -> 3;
         case 9 -> 1;
         case 10 -> 47;
         case 11 -> 29;
         case 12 -> 52;
         case 13 -> 36;
         case 14 -> 45;
         case 15 -> 63;
         case 16 -> 46;
         case 17 -> 2;
         case 18 -> 30;
         case 19 -> 10;
         case 20 -> 11;
         case 21 -> 35;
         case 22 -> 14;
         case 23 -> 33;
         case 24 -> 42;
         case 25 -> 25;
         case 26 -> 57;
         case 27 -> 39;
         case 28 -> 21;
         case 29 -> 43;
         case 30 -> 58;
         case 31 -> 7;
         case 32 -> 27;
         case 33 -> 50;
         case 34 -> 54;
         case 35 -> 34;
         case 36 -> 22;
         case 37 -> 38;
         case 38 -> 26;
         case 39 -> 37;
         case 40 -> 31;
         case 41 -> 4;
         case 42 -> 8;
         case 43 -> 17;
         case 44 -> 59;
         case 45 -> 49;
         case 46 -> 40;
         case 47 -> 23;
         case 48 -> 53;
         case 49 -> 15;
         case 50 -> 60;
         case 51 -> 61;
         case 52 -> 24;
         case 53 -> 9;
         case 54 -> 6;
         case 55 -> 13;
         case 56 -> 44;
         case 57 -> 51;
         case 58 -> 20;
         case 59 -> 19;
         case 60 -> 48;
         case 61 -> 32;
         case 62 -> 41;
         default -> 0;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      g[0] = "7F\u0000j";
      g[1] = "%;{Q";
      g[2] = "uB9\u0012,";
      g[3] = "s\b.&\u0016g\u0013";
      g[4] = "{iiyP\u0005pfx61\u000b{m|l";
      g[5] = "jWJ7C.<WX\fK_}\u000fX6\\oj\u0004J\f^nm\u0004J<Ie\u007f>";
      g[6] = "]=|[]DZn%\u001a6\u001ade}\u001fMJ\u0006;\"\bO{";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, XE.class.getClassLoader());
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            g[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  g[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(282684650326139L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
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
            g[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(282684650326139L, 0L);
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
                  g[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(282684650326139L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 237 && var8 != 'H' && var8 != 'g' && var8 != 216) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 219) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 226) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 237) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'H') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'g') {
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
         throw new RuntimeException("a/XE" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
