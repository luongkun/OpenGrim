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

public class XI extends PC<nz> {
   public static final XI l;
   private static final long a = odd.PI(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[25];
   private static final String[] g = new String[25];

   private XI(long var1) {
      var1 = a ^ var1;
      super(
         new ma(
            a<"l">(26654, 8004254250472369185L ^ var1),
            List.of(
               new CNr(a<"l">(15169, 5705083884128583536L ^ var1), new lR(b<"ª">(2778675564531504085L, var1), null, false), true),
               new CNr(a<"l">(5290, 5430577613840814227L ^ var1), new lR(b<"ª">(2776821444723227731L, var1), null, false), true),
               new CNr(a<"l">(9935, 378942473755665151L ^ var1), new lR(b<"ª">(2778675564531504085L, var1), null, false), true),
               new CNr(a<"l">(26829, 3807857126568586490L ^ var1), new lR(b<"ª">(2778518191979716372L, var1), null, false), true),
               new CNr(a<"l">(5647, 3557860579308278329L ^ var1), new lR(b<"ª">(2778675564531504085L, var1), null, false), true),
               new CNr(a<"l">(21373, 2214965269766264649L ^ var1), new lR(b<"ª">(2778518191979716372L, var1), null, false), true),
               new CNr(
                  a<"l">(17770, 702345031933346137L ^ var1), new lR(b<"ª">(2777096613076618340L, var1), a<"l">(31047, 2599107664454286709L ^ var1), true), true
               ),
               new CNr(
                  a<"l">(11055, 6751419604392554257L ^ var1),
                  new lR(b<"ª">(2777096613076618340L, var1), a<"l">(31047, 2599107664454286709L ^ var1), true),
                  true
               ),
               new CNr(a<"l">(22181, 3081836334968394397L ^ var1), new lR(b<"ª">(2778518191979716372L, var1), null, false), true),
               new CNr(a<"l">(32702, 7201273026576808843L ^ var1), new lR(b<"ª">(2778675564531504085L, var1), null, false), true)
            ),
            List.of(new Fn(a<"l">(3803, 6392761064513899233L ^ var1), List.of()), new Fn(a<"l">(13852, 3485464365469184551L ^ var1), List.of())),
            List.of()
         ),
         nz.class
      );
   }

   @Override
   public List<_A<?>> s() {
      long var1 = a ^ 120034139476180L;
      return List.of(b<"ª">(8393369169711455986L, var1));
   }

   public HQ j(nz var1, int var2) {
      long var3 = a ^ 40996847956514L;

      try {
         switch (var2) {
            case 0:
               return var1.D;
            case 1:
               return var1.I;
            case 2:
               return var1.k;
            case 3:
               return var1.e;
            case 4:
               return var1.t;
            case 5:
               return var1.B;
            case 6:
               return var1.S;
            case 7:
               return var1.G;
            case 8:
               return var1.T;
            case 9:
               return var1.F;
            default:
               throw b<"á">(this, var2, -2986462155558451430L, var3);
         }
      } catch (Pl var5) {
         throw b<"ï">(var5, -2987425849489010139L, var3);
      }
   }

   public void g(nz param1, int param2, DA param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/XI.a J
      // 03: ldc2_w 89499242150693
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 62046797619751
      // 0f: lxor
      // 10: lstore 6
      // 12: pop2
      // 13: ldc2_w -2338092249652876147
      // 16: lload 4
      // 18: invokedynamic ï (JJ)Z bsm=a/XI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: istore 8
      // 1f: iload 2
      // 20: lookupswitch 89 2 0 28 1 51
      // 3c: aload 1
      // 3d: invokevirtual a/nz.I ()V
      // 40: iload 8
      // 42: ifne 91
      // 45: goto 53
      // 48: ldc2_w -2337935366156887262
      // 4b: lload 4
      // 4d: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/XI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: aload 1
      // 54: lload 6
      // 56: bipush 1
      // 57: anewarray 191
      // 5a: dup_x2
      // 5b: dup_x2
      // 5c: pop
      // 5d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 60: bipush 0
      // 61: swap
      // 62: aastore
      // 63: invokevirtual a/nz.B ([Ljava/lang/Object;)V
      // 66: iload 8
      // 68: ifne 91
      // 6b: goto 79
      // 6e: ldc2_w -2337935366156887262
      // 71: lload 4
      // 73: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/XI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: aload 0
      // 7a: iload 2
      // 7b: ldc2_w -2338325669007064209
      // 7e: lload 4
      // 80: invokedynamic á (Ljava/lang/Object;IJJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/XI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: ldc2_w -2337935366156887262
      // 89: lload 4
      // 8b: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/XI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: athrow
      // 91: return
      // try (14 -> 20): 21 a/Pl
      // try (16 -> 39): 40 a/Pl
      // try (25 -> 50): 50 a/Pl
   }

   public Object z(nz var1, int var2) {
      long var3 = a ^ 119174178259443L;
      throw b<"á">(this, var2, 2691493768577875340L, var3);
   }

   static {
      long var9 = a ^ 41761839857350L;
      long var11 = var9 ^ 38186625210442L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[14];
      int var5 = 0;
      String var4 = "7%?\u001eùæ\bu\u0096È\u0003ëLn\u0014\b ö¤\u008eH\u0011è\u0087\u00994Ù¡´¦/]Mïôc\u0083\u0010\u008e\u009d\u0007Ê\u0095W\u000561\u001d. ¢iDCfm7ÍÙõõº\u008fêC\u0002w\u0002S·+\u0018j:º¾\u0002q=U\u009c\u0097\u0010ÚÎÞ#ºvi\u008a2<û\u001c\u001cõuë\u0010Íb\u009fáÍP.\u0094båëÆ¢\u008b\u0090\b\u0010S;»I¿*Ê6\u001a\u001b\u0095F¶\u0083DÈ\u0010½YFM´l÷\u009a<\u0002]§ZÝ\u001f\u0002\u0010}§Ñ\u0085¥\u001bI\"¤ÊónûxüD\u0010UúZù.\u0081Û\u0018q\u0085N{ñ\u0013\u0081¯\u0010Ö\u0090îÔD¨@É}±@kV\u00ad\u00123\u0010\u009e¼I\u000b7ý6gâ\u0004\u0088\u0085É\u008d\u0087t\u0010\u0081\u0014\u0011î%ª\u0016ú¸\"\u0006\u0000=¶\u0091²";
      int var6 = "7%?\u001eùæ\bu\u0096È\u0003ëLn\u0014\b ö¤\u008eH\u0011è\u0087\u00994Ù¡´¦/]Mïôc\u0083\u0010\u008e\u009d\u0007Ê\u0095W\u000561\u001d. ¢iDCfm7ÍÙõõº\u008fêC\u0002w\u0002S·+\u0018j:º¾\u0002q=U\u009c\u0097\u0010ÚÎÞ#ºvi\u008a2<û\u001c\u001cõuë\u0010Íb\u009fáÍP.\u0094båëÆ¢\u008b\u0090\b\u0010S;»I¿*Ê6\u001a\u001b\u0095F¶\u0083DÈ\u0010½YFM´l÷\u009a<\u0002]§ZÝ\u001f\u0002\u0010}§Ñ\u0085¥\u001bI\"¤ÊónûxüD\u0010UúZù.\u0081Û\u0018q\u0085N{ñ\u0013\u0081¯\u0010Ö\u0090îÔD¨@É}±@kV\u00ad\u00123\u0010\u009e¼I\u000b7ý6gâ\u0004\u0088\u0085É\u008d\u0087t\u0010\u0081\u0014\u0011î%ª\u0016ú¸\"\u0006\u0000=¶\u0091²"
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
                     l = new XI(var11);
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

                  var4 = "1c\u000bW1Yº6åeo=¸-\u0091Á Q¬\u0005®\u008b\u0090\u0000ãß\u009cÁ\u0005¢\u0090Î\u0099\u000boã³\u009a¿Î\nñyw\\5<\u009da";
                  var6 = "1c\u000bW1Yº6åeo=¸-\u0091Á Q¬\u0005®\u008b\u0090\u0000ãß\u009cÁ\u0005¢\u0090Î\u0099\u000boã³\u009a¿Î\nñyw\\5<\u009da".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 8894;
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
         throw new RuntimeException("a/XI", var11);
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
         throw new RuntimeException("a/XI" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 1;
         case 1 -> 44;
         case 2 -> 22;
         case 3 -> 25;
         case 4 -> 62;
         case 5 -> 19;
         case 6 -> 20;
         case 7 -> 51;
         case 8 -> 55;
         case 9 -> 23;
         case 10 -> 42;
         case 11 -> 59;
         case 12 -> 58;
         case 13 -> 14;
         case 14 -> 5;
         case 15 -> 52;
         case 16 -> 0;
         case 17 -> 48;
         case 18 -> 36;
         case 19 -> 54;
         case 20 -> 39;
         case 21 -> 6;
         case 22 -> 43;
         case 23 -> 10;
         case 24 -> 47;
         case 25 -> 53;
         case 26 -> 8;
         case 27 -> 4;
         case 28 -> 34;
         case 29 -> 37;
         case 30 -> 46;
         case 31 -> 40;
         case 32 -> 56;
         case 33 -> 28;
         case 34 -> 21;
         case 35 -> 45;
         case 36 -> 13;
         case 37 -> 61;
         case 38 -> 57;
         case 39 -> 3;
         case 40 -> 32;
         case 41 -> 35;
         case 42 -> 16;
         case 43 -> 50;
         case 44 -> 18;
         case 45 -> 12;
         case 46 -> 26;
         case 47 -> 63;
         case 48 -> 11;
         case 49 -> 31;
         case 50 -> 41;
         case 51 -> 30;
         case 52 -> 27;
         case 53 -> 7;
         case 54 -> 17;
         case 55 -> 49;
         case 56 -> 60;
         case 57 -> 29;
         case 58 -> 38;
         case 59 -> 33;
         case 60 -> 9;
         case 61 -> 15;
         case 62 -> 2;
         default -> 24;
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
      f[0] = "w\u0005\u0006A";
      f[1] = int.class;
      g[1] = "java/lang/Integer";
      f[2] = "\u00110av\u0001=\u001a?p9f?\u001f4oXZ%47UxZ?\u001f\"RoL4\u000b%~xA";
      f[3] = "\u0000\u0001\u000e\u001a";
      f[4] = "C\u00103O";
      f[5] = void.class;
      g[5] = "java/lang/Void";
      f[6] = "&)F]";
      f[7] = boolean.class;
      g[7] = "java/lang/Boolean";
      f[8] = "@y,E";
      f[9] = "9W3g";
      f[10] = "\u0003R5+";
      f[11] = "8\u0015T\u000be_3\u001aED\u0004Q8\u0011A\u001e";
      f[12] = "v.5f&<r3;qXgHk)z#syo4t4";
      f[13] = "-\u0006ax\u0004`h\u000327{M\u0012\u0001;'FobD>t\t";
      f[14] = "rL3\na\u000b*Adokr=Ch\u0002dM1\u00111o8\u0010w\u0014k\u0005xM'GT";
      f[15] = "\u0014\u001aR\u00178FQ\u001f\u0001XGO+\u001d\bHzI[X\r\u001b5";
      f[16] = "n7G|9W6:\u0010\u00196.k7\u001a)7V:t\u0010eY^o:M|fR=c \"4\u0014!xQybIh\u0006\u001bk(S+x@%>MQ";
      f[17] = "Fs&s\u0006\u000e\u00170,?h*|\u007f\">\u0016\u0013\u0007 m#\fv";
      f[18] = "`K;iXA8Fl\fZ8eKf<V@4\blp8HaF1i\u0007D3\u001f\\0AH!\u00042}BWcz";
      f[19] = "\u00061kj\u0002}^<<\u000f\u000b\u0004\u0004fgn^iK|c`b9_km3\u000fvEoc\u000f";
      f[20] = "[\u000b(\u001d\u0016Q\u0003\u0006\u007fx.(\u0014\u0004s\u0015\u0013\u0017\u0018V*xOJ^Sp\u0012\u000f\u0017\u000e\u0000O";
      f[21] = "\u0003\"\r%rWF'^j\rd<%Wz0XL`R)\u007f";
      f[22] = "dV\"\u001eq7<[u{_N+Yy\u0016tq'\u000b {(,a\u000ez\u0011hq1]E";
      f[23] = "kP\u0000?=H3]WZ/1nP]j3I?\u0013W&]Aj]\n?bM8\u0004ge!@l\u0006\f<-\n5a";
      f[24] = "?t\bTVLzq[\u001b)v\u0000sR\u000b\u0014Cp6WX[";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, XI.class.getClassLoader());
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
            var12 = f(795397738033998L, 0L);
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
            var23 = f(795397738033998L, 0L);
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
            var23 = f(795397738033998L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'o' && var8 != 164 && var8 != 170 && var8 != 'z') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 225) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 239) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'o') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 164) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 170) {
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
         throw new RuntimeException("a/XI" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
