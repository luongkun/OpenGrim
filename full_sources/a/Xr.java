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

public class Xr extends PC<si> {
   public static final Xr c;
   private static final long a = odd.XH(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap e;
   private static final Map f = new HashMap(13);
   private static final Object[] g = new Object[22];
   private static final String[] h = new String[22];

   private Xr(int var1, char var2, char var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      super(
         new ma(
            a<"t">(3013, 5618802637609360455L ^ var4),
            List.of(
               new CNr(a<"t">(14284, 2628154760284561485L ^ var4), new lR(b<"¢">(-8713824455406810321L, var4), null, false), true),
               new CNr(a<"t">(12293, 732815259850073990L ^ var4), new lR(b<"¢">(-8713628667033398014L, var4), null, false), true),
               new CNr(a<"t">(31216, 2460445144012664432L ^ var4), new lR(b<"¢">(-8713824455406810321L, var4), null, false), true)
            ),
            List.of(new Fn(a<"t">(8022, 8098642432515655888L ^ var4), List.of())),
            List.of()
         ),
         si.class
      );
   }

   @Override
   public List<_A<?>> s() {
      return List.of();
   }

   public HQ T(si var1, int var2) {
      long var3 = a ^ 110312566481336L;

      try {
         switch (var2) {
            case 0:
               return var1.a;
            case 1:
               return var1.e;
            case 2:
               return var1.g;
            default:
               throw b<"ñ">(this, var2, 1168066179143115490L, var3);
         }
      } catch (Pl var5) {
         throw b<"Ö">(var5, 1167673871313471413L, var3);
      }
   }

   public void G(si param1, int param2, DA param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Xr.a J
      // 03: ldc2_w 49065119569870
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 117782581218732
      // 0f: lxor
      // 10: lstore 6
      // 12: pop2
      // 13: ldc2_w 2757288625045832806
      // 16: lload 4
      // 18: invokedynamic Ö (JJ)[I bsm=a/Xr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: astore 8
      // 1f: iload 2
      // 20: lookupswitch 58 1 0 20
      // 34: aload 1
      // 35: lload 6
      // 37: bipush 1
      // 38: anewarray 131
      // 3b: dup_x2
      // 3c: dup_x2
      // 3d: pop
      // 3e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 41: bipush 0
      // 42: swap
      // 43: aastore
      // 44: invokevirtual a/si.m ([Ljava/lang/Object;)V
      // 47: aload 8
      // 49: ifnull 72
      // 4c: goto 5a
      // 4f: ldc2_w 2756803274990825923
      // 52: lload 4
      // 54: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: aload 0
      // 5b: iload 2
      // 5c: ldc2_w 2757077996339927493
      // 5f: lload 4
      // 61: invokedynamic ñ (Ljava/lang/Object;IJJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/Xr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: ldc2_w 2756803274990825923
      // 6a: lload 4
      // 6c: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: return
      // try (14 -> 30): 31 a/Pl
      // try (16 -> 41): 41 a/Pl
   }

   public Object S(si var1, int var2) {
      long var3 = a ^ 100303236139050L;
      throw b<"ñ">(this, var2, 8765741614229621136L, var3);
   }

   static {
      long var9 = a ^ 59077993707912L;
      long var10001 = var9 ^ 67890986991257L;
      int var11 = (int)((var9 ^ 67890986991257L) >>> 32);
      int var12 = (int)((var9 ^ 67890986991257L) << 32 >>> 48);
      int var13 = (int)(var10001 << 48 >>> 48);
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
      String var4 = "pn\u0092C©g\u0092½P\u008d²áß\u0083³\u0085À.thõ<\u001e+¬¾\trkD¯3\u0010íÆ5;æ\u009ezN\"\u00971fDºx6\u0010\u0097!HýþÜ¿,\\rEÛÝ\u0011p÷";
      int var6 = "pn\u0092C©g\u0092½P\u008d²áß\u0083³\u0085À.thõ<\u001e+¬¾\trkD¯3\u0010íÆ5;æ\u009ezN\"\u00971fDºx6\u0010\u0097!HýþÜ¿,\\rEÛÝ\u0011p÷".length();
      char var3 = ' ';
      int var15 = -1;

      label27:
      while (true) {
         String var16 = var4.substring(++var15, var15 + var3);
         byte var18 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var16.getBytes("ISO-8859-1"));
            String var23 = a(var8).intern();
            switch (var18) {
               case 0:
                  var7[var5++] = var23;
                  if ((var15 += var3) >= var6) {
                     b = var7;
                     e = new ConcurrentHashMap();
                     c = new Xr(var11, (char)var12, (char)var13);
                     return;
                  }

                  var3 = var4.charAt(var15);
                  break;
               default:
                  var7[var5++] = var23;
                  if ((var15 += var3) < var6) {
                     var3 = var4.charAt(var15);
                     continue label27;
                  }

                  var4 = "BÜ\u008b¼*\n\u0000\u00adÑ»\u0089\u0017\u0091Xy\u0005*¡Ô!\u0001*f\u0094\u0010\u0084`kýØgf ¬é&6\u000eMkx";
                  var6 = "BÜ\u008b¼*\n\u0000\u00adÑ»\u0089\u0017\u0091Xy\u0005*¡Ô!\u0001*f\u0094\u0010\u0084`kýØgf ¬é&6\u000eMkx".length();
                  var3 = 24;
                  var15 = -1;
            }

            var16 = var4.substring(++var15, var15 + var3);
            var18 = 0;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20627;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = e.get(var10);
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
         throw new RuntimeException("a/Xr", var11);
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
      var10000 = e.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/Xr" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 6;
         case 1 -> 50;
         case 2 -> 59;
         case 3 -> 27;
         case 4 -> 37;
         case 5 -> 15;
         case 6 -> 19;
         case 7 -> 45;
         case 8 -> 3;
         case 9 -> 18;
         case 10 -> 33;
         case 11 -> 42;
         case 12 -> 8;
         case 13 -> 22;
         case 14 -> 14;
         case 15 -> 60;
         case 16 -> 52;
         case 17 -> 61;
         case 18 -> 36;
         case 19 -> 9;
         case 20 -> 20;
         case 21 -> 29;
         case 22 -> 23;
         case 23 -> 38;
         case 24 -> 48;
         case 25 -> 26;
         case 26 -> 2;
         case 27 -> 39;
         case 28 -> 54;
         case 29 -> 1;
         case 30 -> 63;
         case 31 -> 4;
         case 32 -> 17;
         case 33 -> 11;
         case 34 -> 62;
         case 35 -> 21;
         case 36 -> 43;
         case 37 -> 30;
         case 38 -> 16;
         case 39 -> 31;
         case 40 -> 55;
         case 41 -> 13;
         case 42 -> 10;
         case 43 -> 35;
         case 44 -> 25;
         case 45 -> 56;
         case 46 -> 34;
         case 47 -> 51;
         case 48 -> 41;
         case 49 -> 58;
         case 50 -> 5;
         case 51 -> 28;
         case 52 -> 46;
         case 53 -> 44;
         case 54 -> 7;
         case 55 -> 40;
         case 56 -> 57;
         case 57 -> 0;
         case 58 -> 53;
         case 59 -> 24;
         case 60 -> 12;
         case 61 -> 32;
         case 62 -> 47;
         default -> 49;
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
      g[0] = "\u007f\u0017v3";
      g[1] = "8,\u0007\u0005";
      g[2] = int.class;
      h[2] = "java/lang/Integer";
      g[3] = "|p76+rw\u007f&yJ||t\"#";
      g[4] = "\u0018/_\u0001";
      g[5] = void.class;
      h[5] = "java/lang/Void";
      g[6] = "\u0016B@\b";
      g[7] = "F-{=";
      g[8] = ".~=\u000f;@%q,@\\B z3!`X\u000by\t\u0001`B l\u000e\u0016vI4k\"\u0001{";
      g[9] = "}R\u0003h";
      g[10] = "L\u0015\u0001U";
      g[11] = ";\b";
      g[12] = "\u0017\u0006\u001e\u001a\u0002\u0015\u0014\u0004\u0013!/$W]DDHVQCD!J\\S\u0004\u001b[\u001eZK\by\u001cC\u0015\u0011K\u001f@\u0010\u001fI9";
      g[13] = "e\u0003h\u001a{M&\u0019/A\u0007`YY2CbA)\u001a(\u00049";
      g[14] = "\u000f\u001a%6KC\f\u0018(\rurOA\u007fh\u0001\u0000I_\u007f\r\u0003\nK\u0018 wW\fS\u0014B6\u0003CBN80S\r\u000f%yo]\u001b]_zs\u0007\u00173";
      g[15] = "$o!Fl\u007fguf\u001d\u0010v\u00185{\u001fushvaX.";
      g[16] = "YH$\u0011\u0010UZJ)*/d\\\u000f;\u0017\u0003\u001e\b\t#\u001baZY\u0007{H\u000b\n^\u001c2*";
      g[17] = "\u001cH\u001f#'\u0010\u001fJ\u0012\u0018\r!\\\u0013E}mSZ\rE\u0018oYXJ\u001ab;_@Fx\"=COFHgg^Dw";
      g[18] = "\"iV!\"p!k[\u001a9A'.I'1;s(Q+S\u007f\"&\tx9/%=@\u001a";
      g[19] = "B\u0004b8K1L\u00029-,U}^g,\u0017t@\u000f%#M\t";
      g[20] = "\u001fu\u0005bmP\u001cw\bYua\u001d,\\={\u0013]/\t4\u001c_Et\u0006>n\u001fF!\u000fY";
      g[21] = "r\u0016\r0SDq\u0014\u0000\u000bzuwQ\u00126@\u000f#W\n:\"KrYRiH\u001buB\u001b\u000b";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, Xr.class.getClassLoader());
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
            var12 = f(238497538999845L, 0L);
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
            var23 = f(238497538999845L, 0L);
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
            var23 = f(238497538999845L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 192 && var8 != 'h' && var8 != 162 && var8 != 'b') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 241) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 214) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 192) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'h') {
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
         throw new RuntimeException("a/Xr" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
