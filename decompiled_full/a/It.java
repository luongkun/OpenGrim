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

public class It<T> extends IF {
   private final _E<T> kS;
   private final fb<T> kh = new fb<>();
   private static final long ab = odd.RV(MethodHandles.lookup().lookupClass());
   private static final String[] db;
   private static final ConcurrentMap eb;
   private static final Map gb = new HashMap(13);
   private static final Object[] ib = new Object[17];
   private static final String[] kb = new String[17];

   public It(_E<T> var1) {
      this.kS = Objects.requireNonNull(var1, null);
   }

   public fb<T> x() {
      return this.kh;
   }

   @Override
   public boolean Q(iF var1) {
      long var2 = ab ^ 91804763627419L;

      try {
         if (d<"ß">(var1, this.kS, 2133154710397776547L, var2) != null) {
            return true;
         }
      } catch (Pl var4) {
         throw d<"Ú">(var4, 2134137164317122495L, var2);
      }

      return false;
   }

   @Override
   public void X(iF param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/It.ab J
      // 03: ldc2_w 75341480931745
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 3722003063734667803
      // 0b: lload 2
      // 0c: invokedynamic Ú (JJ)[La/AY; bsm=a/It.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 4
      // 15: aload 1
      // 16: aload 0
      // 17: getfield a/It.kS La/_E;
      // 1a: ldc2_w 3720091021629185177
      // 1d: lload 2
      // 1e: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/It.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: astore 5
      // 25: ifnonnull b9
      // 28: getstatic a/It.ku Z
      // 2b: ifne aa
      // 2e: goto 3b
      // 31: ldc2_w 3722204796782047621
      // 34: lload 2
      // 35: invokedynamic Ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/It.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: aload 5
      // 3d: ifnonnull aa
      // 40: goto 4d
      // 43: ldc2_w 3722204796782047621
      // 46: lload 2
      // 47: invokedynamic Ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/It.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: new java/lang/AssertionError
      // 50: dup
      // 51: aload 1
      // 52: ldc2_w 3722123134787645343
      // 55: lload 2
      // 56: invokedynamic ß (Ljava/lang/Object;JJ)La/y3; bsm=a/It.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: ldc2_w 3721929476009672360
      // 5e: lload 2
      // 5f: invokedynamic ß (Ljava/lang/Object;JJ)La/_E; bsm=a/It.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: ldc2_w 3722055235220180096
      // 67: lload 2
      // 68: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/It.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: aload 0
      // 6e: getfield a/It.kS La/_E;
      // 71: ldc2_w 3722055235220180096
      // 74: lload 2
      // 75: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/It.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: sipush 31100
      // 7d: ldc2_w 4203554646067306899
      // 80: lload 2
      // 81: lxor
      // 82: invokedynamic r (IJ)Ljava/lang/String; bsm=a/It.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: dup_x2
      // 88: pop
      // 89: sipush 22431
      // 8c: ldc2_w 4110722326455701361
      // 8f: lload 2
      // 90: lxor
      // 91: invokedynamic r (IJ)Ljava/lang/String; bsm=a/It.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: swap
      // 97: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001" ]
      // 9c: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 9f: athrow
      // a0: ldc2_w 3722204796782047621
      // a3: lload 2
      // a4: invokedynamic Ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/It.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: athrow
      // aa: aload 0
      // ab: getfield a/It.kh La/fb;
      // ae: aload 5
      // b0: ldc2_w 3721828048212364466
      // b3: lload 2
      // b4: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/It.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: return
      // try (16 -> 19): 20 a/Pl
      // try (17 -> 26): 27 a/Pl
      // try (24 -> 64): 64 a/Pl
   }

   static {
      f();
      long var0 = ab ^ 138093486356439L;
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
      String var6 = "´%¼´K\u0092ÃW\u0007ÞÏB7\u008bú+\u0086B\u007fpHu\f\u001bÂ\u008atp\u001ai\fX0Xfá\u009e,\u0001\u001aøÛ=¶¢ú\u0002A\u0017\u0094ÎB\u0001ÕÛ\u0094\u0003\\$ïÜ¢åì_\u00adÜYÓAQ?ÍZ\u001f)S\u00186ÿ»";
      int var8 = "´%¼´K\u0092ÃW\u0007ÞÏB7\u008bú+\u0086B\u007fpHu\f\u001bÂ\u008atp\u001ai\fX0Xfá\u009e,\u0001\u001aøÛ=¶¢ú\u0002A\u0017\u0094ÎB\u0001ÕÛ\u0094\u0003\\$ïÜ¢åì_\u00adÜYÓAQ?ÍZ\u001f)S\u00186ÿ»"
         .length();
      char var5 = ' ';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var15 = b(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var15;
         if ((var4 += var5) >= var8) {
            db = var9;
            eb = new ConcurrentHashMap();

            label25: {
               try {
                  if (!It.class.desiredAssertionStatus()) {
                     var13 = true;
                     break label25;
                  }
               } catch (Pl var11) {
                  throw a(var11);
               }

               var13 = false;
            }

            ku = var13;
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 11083;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = eb.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])gb.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            gb.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/It", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = db[var5].getBytes("ISO-8859-1");
      String var13 = b(((Cipher)var4[0]).doFinal(var9));
      var10000 = eb.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String b(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/It" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (kb[var4] != null) {
         return var4;
      }

      Object var5 = ib[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 17;
         case 1 -> 57;
         case 2 -> 39;
         case 3 -> 9;
         case 4 -> 16;
         case 5 -> 48;
         case 6 -> 3;
         case 7 -> 10;
         case 8 -> 11;
         case 9 -> 53;
         case 10 -> 33;
         case 11 -> 21;
         case 12 -> 47;
         case 13 -> 44;
         case 14 -> 35;
         case 15 -> 8;
         case 16 -> 13;
         case 17 -> 56;
         case 18 -> 14;
         case 19 -> 55;
         case 20 -> 12;
         case 21 -> 30;
         case 22 -> 52;
         case 23 -> 29;
         case 24 -> 51;
         case 25 -> 18;
         case 26 -> 38;
         case 27 -> 2;
         case 28 -> 31;
         case 29 -> 60;
         case 30 -> 42;
         case 31 -> 27;
         case 32 -> 28;
         case 33 -> 63;
         case 34 -> 26;
         case 35 -> 19;
         case 36 -> 4;
         case 37 -> 43;
         case 38 -> 0;
         case 39 -> 41;
         case 40 -> 37;
         case 41 -> 1;
         case 42 -> 7;
         case 43 -> 40;
         case 44 -> 46;
         case 45 -> 20;
         case 46 -> 54;
         case 47 -> 49;
         case 48 -> 22;
         case 49 -> 24;
         case 50 -> 6;
         case 51 -> 25;
         case 52 -> 62;
         case 53 -> 58;
         case 54 -> 45;
         case 55 -> 50;
         case 56 -> 15;
         case 57 -> 23;
         case 58 -> 34;
         case 59 -> 61;
         case 60 -> 36;
         case 61 -> 32;
         case 62 -> 5;
         default -> 59;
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

      kb[var4] = new String(var13);
      return var4;
   }

   private static void f() {
      ib[0] = "\u000f\u0002\f]";
      ib[1] = "A}EW";
      ib[2] = "\u0016[\u0013gEe\u001dT\u0002(8}\u000eS\u000ba";
      ib[3] = "JTc!";
      ib[4] = "V7{\u0000";
      ib[5] = "3\u0002a3s\u00128\rp|\u0012\u001c3\u0006t&";
      ib[6] = void.class;
      kb[6] = "java/lang/Void";
      ib[7] = ".5\\0\u0014.N";
      ib[8] = "=vT\u0011";
      ib[9] = "\u001e\u000f\u001dk";
      ib[10] = " 4RC\u001a\u0005u3T}%\u000bIt\u0007\u0013\u0011\u0003$+Q\u0017\u0004o";
      ib[11] = "uC5B\u001f\u001bs\t3Fn\u0018NI,^\u0004\t1\u001b5@_vr\u000fpAS\u0016,\r,Xn";
      ib[12] = "7V\u0001B6\u001dh\u0000\u0005WZ'OlVR;\bw\u0005Q\u001f!\u001f\u000e";
      ib[13] = "\u001c\u0003\u001bi\u0017I\u001dD\u0000ciy&\u0005\u0010:\u000eWIW\u001eyV%";
      ib[14] = "4q|\u001e?\u0001c6u\u0010[\u0011\nqsEd@j*<@'x403Ec\u0018o\u007f6\u0006[";
      ib[15] = "tnM4bsu)V>\u001cyN<Q4\"x$iV2\u001c";
      ib[16] = "\u000f\ftcM~\u000eKoi3s5\u000e+b_~XQ}fJ\u0012\u000eSufLm\\Jk=3";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = ib[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(kb[var4], false, It.class.getClassLoader());
            ib[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = ib[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = kb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            ib[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  ib[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(365594759285301L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = ib[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = kb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            ib[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(365594759285301L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  ib[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(365594759285301L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'y' && var8 != 'o' && var8 != 217 && var8 != 207) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)ib[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 223) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 218) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)ib[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'o') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 217) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/It" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
