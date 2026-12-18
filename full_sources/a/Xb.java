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

public class Xb extends PC<Qx> {
   public static final Xb g;
   private static final long a = odd.sK(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[26];
   private static final String[] h = new String[26];

   private Xb(long var1) {
      var1 = a ^ var1;
      super(
         new ma(
            a<"c">(14212, 7632406537656881999L ^ var1),
            List.of(
               new CNr(a<"c">(12731, 5623285787347965298L ^ var1), new lR(b<"ø">(3431850932408931397L, var1), null, false), true),
               new CNr(a<"c">(32743, 3825371070786542383L ^ var1), new lR(b<"ø">(3431804614614515383L, var1), null, false), true),
               new CNr(a<"c">(6059, 5034134167661376359L ^ var1), new lR(b<"ø">(3431850932408931397L, var1), null, false), true),
               new CNr(
                  a<"c">(27642, 8146402898190110516L ^ var1),
                  new lR(b<"ø">(3433677052328581535L, var1), a<"c">(22103, 609816081384616602L ^ var1), false),
                  false
               )
            ),
            List.of(
               new Fn(
                  a<"c">(23250, 9462932301561368L ^ var1),
                  List.of(new lR(b<"ø">(3433177911789296638L, var1), a<"c">(22103, 609816081384616602L ^ var1), false))
               ),
               new Fn(a<"c">(10700, 2673247889666559235L ^ var1), List.of())
            ),
            List.of()
         ),
         Qx.class
      );
   }

   @Override
   public List<_A<?>> s() {
      long var1 = a ^ 124507334345944L;
      return List.of(b<"ø">(8393699692002412695L, var1));
   }

   public HQ p(Qx var1, int var2) {
      long var3 = a ^ 88627999441154L;

      try {
         switch (var2) {
            case 0:
               return var1.h;
            case 1:
               return var1.e;
            case 2:
               return var1.y;
            case 3:
               return var1.t;
            default:
               throw b<"Ê">(this, var2, 8189630428387158111L, var3);
         }
      } catch (Pl var5) {
         throw b<"Ø">(var5, 8188026147126008950L, var3);
      }
   }

   public void u(Qx param1, int param2, DA param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Xb.a J
      // 03: ldc2_w 33234075154935
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 59157613623005
      // 0f: lxor
      // 10: lstore 6
      // 12: pop2
      // 13: ldc2_w -8551007754497255830
      // 16: lload 4
      // 18: invokedynamic Ø (JJ)[Ljava/lang/String; bsm=a/Xb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: astore 8
      // 1f: iload 2
      // 20: lookupswitch 113 2 0 28 1 75
      // 3c: aload 1
      // 3d: aload 3
      // 3e: bipush 0
      // 3f: ldc2_w -8551605638766719689
      // 42: lload 4
      // 44: invokedynamic Ê (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=a/Xb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: checkcast a/sd
      // 4c: bipush 1
      // 4d: anewarray 162
      // 50: dup_x1
      // 51: swap
      // 52: bipush 0
      // 53: swap
      // 54: aastore
      // 55: invokevirtual a/Qx.W ([Ljava/lang/Object;)V
      // 58: aload 8
      // 5a: ifnull a9
      // 5d: goto 6b
      // 60: ldc2_w -8550936268847143805
      // 63: lload 4
      // 65: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: aload 1
      // 6c: lload 6
      // 6e: bipush 1
      // 6f: anewarray 162
      // 72: dup_x2
      // 73: dup_x2
      // 74: pop
      // 75: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 78: bipush 0
      // 79: swap
      // 7a: aastore
      // 7b: invokevirtual a/Qx.Z ([Ljava/lang/Object;)V
      // 7e: aload 8
      // 80: ifnull a9
      // 83: goto 91
      // 86: ldc2_w -8550936268847143805
      // 89: lload 4
      // 8b: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: athrow
      // 91: aload 0
      // 92: iload 2
      // 93: ldc2_w -8551342833419098747
      // 96: lload 4
      // 98: invokedynamic Ê (Ljava/lang/Object;IJJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/Xb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: athrow
      // 9e: ldc2_w -8550936268847143805
      // a1: lload 4
      // a3: invokedynamic Ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: athrow
      // a9: return
      // try (14 -> 33): 34 a/Pl
      // try (16 -> 52): 53 a/Pl
      // try (38 -> 63): 63 a/Pl
   }

   public Object l(Qx var1, int var2) {
      long var3 = a ^ 63390266861288L;
      throw b<"Ê">(this, var2, 6218465299523495772L, var3);
   }

   static {
      long var9 = a ^ 60018758119914L;
      long var11 = var9 ^ 120509189447241L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[8];
      int var5 = 0;
      String var4 = "\u0017ÌÁ\bAÞc'ZÍ\u0017î\u0012ª\u0096~(\u000e\u0098\u00048ºêÎ¢\u0013Èp\u000e\u009a\u009b\u0018U\u00932ù\u0086\u000eä×hÕmPljJ\u0083Xù\u0098×v¨ ¥ä\u0010\u0019Ëê\u0091r8dï`.k¡ô¬\u0085]\u0010<ür\f\u0098ªFXÔ¸N~eÏõâ\u0010%¾\u0013s¤\u0001\u0094\u0096olÜ^óøY¶\u0018ÛÎÚ\u001f¬Öü\u0004Ø{\r\u0084n\u000eQ÷\u0002JZy\u0091°Jk";
      int var6 = "\u0017ÌÁ\bAÞc'ZÍ\u0017î\u0012ª\u0096~(\u000e\u0098\u00048ºêÎ¢\u0013Èp\u000e\u009a\u009b\u0018U\u00932ù\u0086\u000eä×hÕmPljJ\u0083Xù\u0098×v¨ ¥ä\u0010\u0019Ëê\u0091r8dï`.k¡ô¬\u0085]\u0010<ür\f\u0098ªFXÔ¸N~eÏõâ\u0010%¾\u0013s¤\u0001\u0094\u0096olÜ^óøY¶\u0018ÛÎÚ\u001f¬Öü\u0004Ø{\r\u0084n\u000eQ÷\u0002JZy\u0091°Jk"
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
                     g = new Xb(var11);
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

                  var4 = "\u0098hT\u0092ø\u0006\u0001÷Íã)4EÒý1 ù·å\u0081Ü_.\u000e)\\uÈObzã\u0010T3tÈ\u009dzÜÁ?\u0012taz\u0015¤";
                  var6 = "\u0098hT\u0092ø\u0006\u0001÷Íã)4EÒý1 ù·å\u0081Ü_.\u000e)\\uÈObzã\u0010T3tÈ\u009dzÜÁ?\u0012taz\u0015¤".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 19305;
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
         throw new RuntimeException("a/Xb", var11);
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
         throw new RuntimeException("a/Xb" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 45;
         case 1 -> 32;
         case 2 -> 61;
         case 3 -> 22;
         case 4 -> 48;
         case 5 -> 46;
         case 6 -> 18;
         case 7 -> 4;
         case 8 -> 2;
         case 9 -> 35;
         case 10 -> 3;
         case 11 -> 29;
         case 12 -> 54;
         case 13 -> 49;
         case 14 -> 21;
         case 15 -> 31;
         case 16 -> 6;
         case 17 -> 36;
         case 18 -> 12;
         case 19 -> 25;
         case 20 -> 28;
         case 21 -> 41;
         case 22 -> 47;
         case 23 -> 7;
         case 24 -> 59;
         case 25 -> 37;
         case 26 -> 63;
         case 27 -> 30;
         case 28 -> 23;
         case 29 -> 17;
         case 30 -> 24;
         case 31 -> 52;
         case 32 -> 20;
         case 33 -> 38;
         case 34 -> 62;
         case 35 -> 11;
         case 36 -> 40;
         case 37 -> 55;
         case 38 -> 51;
         case 39 -> 43;
         case 40 -> 19;
         case 41 -> 8;
         case 42 -> 58;
         case 43 -> 9;
         case 44 -> 16;
         case 45 -> 27;
         case 46 -> 15;
         case 47 -> 1;
         case 48 -> 60;
         case 49 -> 57;
         case 50 -> 42;
         case 51 -> 14;
         case 52 -> 26;
         case 53 -> 33;
         case 54 -> 10;
         case 55 -> 53;
         case 56 -> 39;
         case 57 -> 50;
         case 58 -> 34;
         case 59 -> 56;
         case 60 -> 13;
         case 61 -> 0;
         case 62 -> 44;
         default -> 5;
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
      f[0] = "\u0017\u000f?M";
      f[1] = "R:)}";
      f[2] = int.class;
      h[2] = "java/lang/Integer";
      f[3] = "5)Qj";
      f[4] = void.class;
      h[4] = "java/lang/Void";
      f[5] = "I\u007f\u000e2";
      f[6] = "\b*$\nY[\u0003%5E8U\b.1\u001f";
      f[7] = "\u0018\u001f\t\"";
      f[8] = "p\u0003&\u0004)t{\f7KNv~\u0007(*rlU\u0004\u0012\nrv~\u0011\u0015\u001dd}j\u00169\ni";
      f[9] = "\u000f\u0015[`";
      f[10] = "\b\u007f?f";
      f[11] = "0P@/&\u001dEpK 7R8hX'>\u001bP";
      f[12] = "'gs\r\u0016(tq;\\j\u0004\u00195.S\u0005%hf8\u001bT";
      f[13] = "\u0011>\u0004\u000f\u0013 B(L^o(/lYQ\u0000-^?O\u0019Q";
      f[14] = "\u0016%?XK\u001b\u0018~b8R$Kt`[@K\u0017d}V;\u001b\u0014qfCTG\u0004lk8";
      f[15] = ">{'6s9<,e5\u0001~\u0007w$w}z\u007f's/h\u0000";
      f[16] = "\fGy \u0018%\u0002\u001c$@0\u001aW\u0011!?W \u0003\rs>h$R\u000f) \u0003q\u000b\u001a'@";
      f[17] = "gb\u001c\u0005-9>tI\u0007S+Z4\u001c\u001c!':m\nI#";
      f[18] = "<\u0019}o\rl2B \u000f\u0000Sg\u0014~r\u000fjeC<q}j9J80G>%\u00189\u000fG8gY;u\u0017>gWG5\u00066>Nz4Bo/(";
      f[19] = "A\u0000FyY-O[\u001b\u0019g\u0012\u001aV\u001ef\u0016(NJLg),\u001fH\u0016yByF]\u0018\u0019";
      f[20] = "Q\u0005[\u001b\u0016d_^\u0006{\u001e[\n\bX\u0006\u0014b\b_\u001a\u0005fbTV\u001eD\\6H\u0004\u001f{]+P]\u0011C\u0017+P_a";
      f[21] = "D;ulbSJ`(\fxl\u001fm-s-VKq\u007fr\u0012R\u001as%ly\u0007Cf+\f";
      f[22] = "k\u0019i[2o8\u000f!\nNuUK4\u0005!b$\u0018\"Mp";
      f[23] = "\f}#\u0000w)\\{#\u000e\u000b\u000e6/}\u0013tl\f{aAuS\n'$Mw\"Lrv\u0011\u000b";
      f[24] = "\u001br';\u007f\b\u0015)z[k7@\u007f$&}\u000eB(f%\u000f\u000e\u001e!bd5Z\u0002sc[3\u0006G\u007fa*uS\u0015#\u001d";
      f[25] = "\nM\u001dq\u0016.Y[U j\u00154\u001f@/\u0005#ELVgT";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, Xb.class.getClassLoader());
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
            var12 = f(432110519868149L, 0L);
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(432110519868149L, 0L);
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
            var23 = f(432110519868149L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 203 && var8 != 233 && var8 != 248 && var8 != 250) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 202) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 216) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 203) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 233) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 248) {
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
         throw new RuntimeException("a/Xb" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
