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
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

class Wu extends WF {
   final qr this$0;
   private static final long a = odd.yM(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[27];
   private static final String[] f = new String[27];

   private Wu(qr var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
   }

   @Override
   public void U(jI param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Wu.a J
      // 03: ldc2_w 97634032632774
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -7099808102629384845
      // 0c: lload 4
      // 0e: invokedynamic á (JJ)[I bsm=a/Wu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: aload 6
      // 17: aload 0
      // 18: getfield a/Wu.this$0 La/qr;
      // 1b: ldc2_w -7099634553061701593
      // 1e: lload 4
      // 20: invokedynamic ð (Ljava/lang/Object;JJ)F bsm=a/Wu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: fstore 7
      // 27: ifnull ae
      // 2a: fload 7
      // 2c: fconst_0
      // 2d: fcmpg
      // 2e: ifgt 4b
      // 31: goto 3f
      // 34: ldc2_w -7099449697895972372
      // 37: lload 4
      // 39: invokedynamic á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: return
      // 40: ldc2_w -7099449697895972372
      // 43: lload 4
      // 45: invokedynamic á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: ldc2_w -7099728593044805788
      // 4e: lload 4
      // 50: invokedynamic á (JJ)La/ia; bsm=a/Wu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w -7099131107092897904
      // 58: lload 4
      // 5a: invokedynamic ð (Ljava/lang/Object;JJ)La/Lb; bsm=a/Wu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: aload 1
      // 60: iload 2
      // 61: iload 3
      // 62: iload 2
      // 63: i2f
      // 64: fload 7
      // 66: fdiv
      // 67: aload 0
      // 68: getfield a/Wu.this$0 La/qr;
      // 6b: ldc2_w -7099247280643843086
      // 6e: lload 4
      // 70: invokedynamic û (Ljava/lang/Object;JJ)La/Mk; bsm=a/Wu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: ldc2_w -7099316020700895856
      // 78: lload 4
      // 7a: invokedynamic ð (Ljava/lang/Object;JJ)F bsm=a/Wu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: aload 0
      // 80: getfield a/Wu.this$0 La/qr;
      // 83: ldc2_w -7099680897936036671
      // 86: lload 4
      // 88: invokedynamic û (Ljava/lang/Object;JJ)La/MW; bsm=a/Wu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: ldc2_w -7099368948303401516
      // 90: lload 4
      // 92: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/Wu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: checkcast a/S4
      // 9a: ldc2_w -7099874313044992671
      // 9d: lload 4
      // 9f: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/Wu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: ldc2_w -7099506938245509701
      // a7: lload 4
      // a9: invokedynamic ð (Ljava/lang/Object;Ljava/lang/Object;IIFFLjava/lang/Object;JJ)V bsm=a/Wu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: return
      // try (15 -> 20): 21 a/Pl
      // try (16 -> 26): 26 a/Pl
   }

   @Override
   public String toString() {
      long var1 = a ^ 89125283856187L;
      return a<"y">(8153, 4162862578486009680L ^ var1)
         + b<"ð">((S4)b<"ð">(b<"û">(this.this$0, -6807802071235801028L, var1), -6808052522841222871L, var1), -6807995477481528932L, var1).size()
         + a<"y">(11004, 666123031959071348L ^ var1);
   }

   static {
      a();
      long var0 = a ^ 85542616457390L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "\u0015cMFuØ\u001f~\u0013ÛoòÉû½\u0089ÅTb*ú#\u0080\u0003Ïc!\u0093OÝ\u009e\u0017\u00109ÄÞåx\f\u0091tïc\u0014E³\\Ö\u008a";
      int var8 = "\u0015cMFuØ\u001f~\u0013ÛoòÉû½\u0089ÅTb*ú#\u0080\u0003Ïc!\u0093OÝ\u009e\u0017\u00109ÄÞåx\f\u0091tïc\u0014E³\\Ö\u008a".length();
      char var5 = ' ';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new ConcurrentHashMap();
            return;
         }

         var5 = var6.charAt(var4);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 24840;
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
         throw new RuntimeException("a/Wu", var11);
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
         throw new RuntimeException("a/Wu" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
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
         case 0 -> 33;
         case 1 -> 45;
         case 2 -> 55;
         case 3 -> 9;
         case 4 -> 30;
         case 5 -> 47;
         case 6 -> 10;
         case 7 -> 34;
         case 8 -> 18;
         case 9 -> 3;
         case 10 -> 46;
         case 11 -> 32;
         case 12 -> 5;
         case 13 -> 25;
         case 14 -> 8;
         case 15 -> 48;
         case 16 -> 59;
         case 17 -> 24;
         case 18 -> 50;
         case 19 -> 61;
         case 20 -> 1;
         case 21 -> 63;
         case 22 -> 14;
         case 23 -> 22;
         case 24 -> 26;
         case 25 -> 37;
         case 26 -> 11;
         case 27 -> 29;
         case 28 -> 7;
         case 29 -> 35;
         case 30 -> 17;
         case 31 -> 19;
         case 32 -> 40;
         case 33 -> 13;
         case 34 -> 62;
         case 35 -> 4;
         case 36 -> 2;
         case 37 -> 12;
         case 38 -> 27;
         case 39 -> 6;
         case 40 -> 38;
         case 41 -> 16;
         case 42 -> 36;
         case 43 -> 42;
         case 44 -> 49;
         case 45 -> 39;
         case 46 -> 15;
         case 47 -> 23;
         case 48 -> 60;
         case 49 -> 51;
         case 50 -> 31;
         case 51 -> 57;
         case 52 -> 58;
         case 53 -> 20;
         case 54 -> 54;
         case 55 -> 53;
         case 56 -> 56;
         case 57 -> 28;
         case 58 -> 43;
         case 59 -> 41;
         case 60 -> 52;
         case 61 -> 21;
         case 62 -> 44;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "\u0014\u001e\u0018X";
      e[1] = "\u001b\u0010c\u0012g#\u0005\u0018y]\u0005?\u0002\u0005";
      e[2] = "F1h;";
      e[3] = "\u001e4\u0000y";
      e[4] = "z\u0005df;^q\nu)ZPz\u0001qs";
      e[5] = "\u000fu\u001aK";
      e[6] = "qw&&";
      e[7] = "\u0001>\u001b7";
      e[8] = "&{g\u0001";
      e[9] = "\u000e3-\u001d";
      e[10] = "j\u001a21";
      e[11] = "f<";
      e[12] = "-)\u0003e";
      e[13] = int.class;
      f[13] = "java/lang/Integer";
      e[14] = float.class;
      f[14] = "java/lang/Float";
      e[15] = void.class;
      f[15] = "java/lang/Void";
      e[16] = "=\u0014n\u00010\u001c}L|ZV\u001c\u0002Jz^+\bp\u000ffS=e";
      e[17] = "\u007f2oTFcskke\u0013|O;(T\u001bg2~r\t\u0014\u0007";
      e[18] = "\u001fo\u0004J^h\u0016q\u000fA7^A\r\u0005MExC1NCFi";
      e[19] = "@\u001cy]8\u0012\u0000P(YI+{[lM0\u001c\u0004\u001b \u001c4m";
      e[20] = "\u0004\u00106c\u0012aYS>`bW:[!gSuG\u00017(\u001f\u0018\u000b\u0001:e\u000f&V\u0010++b)P\u0001l4\\tA\u0010\"YSj_\u00055#\u0002uARPh\u0010}T\u000e*9\u000fc\u0003kigSyZ\u0016,=\u000ev:\u00020`X\u007fV\u00101a\u000f\u0018";
      e[21] = "!`Q\u000eB%(~Z\u0005+\u0004\u00183\u0018\u0002E9bb\u0007\u001c\u0012\\";
      e[22] = "gD5\u00000\u0010,J6\u0011UE]\u0011~\u00068BaG'\u0007:,";
      e[23] = "\f/>-miUj=0\u000e<0j(~qnWme70U\f$k052\u000bi\"q\u000e";
      e[24] = "}nm\u0016\n\u001dtpf\u001dc+\u0005\fk\u0007\\\u0006/pg\u0018\u001d\u0004";
      e[25] = "}M\"V8\"qRcTS\u0000@\u0004oQ=;:UpOj^";
      e[26] = "pnk.\f+0\":*}\u0017K,y1G$2q:9DT";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, Wu.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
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
            var12 = b(308786195877820L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(308786195877820L, 0L);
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
            var23 = b(308786195877820L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 251 && var8 != 211 && var8 != 253 && var8 != 'I') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 240) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 225) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 251) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 211) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 253) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Wu" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
