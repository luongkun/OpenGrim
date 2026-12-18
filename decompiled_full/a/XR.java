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

public class XR extends PC<jP> {
   public static final XR Y;
   private static final long a = odd.MJ(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[25];
   private static final String[] g = new String[25];

   private XR(long var1) {
      var1 = a ^ var1;
      super(
         new ma(
            a<"p">(2303, 1086996952658063934L ^ var1),
            List.of(
               new CNr(a<"p">(22273, 5208380950746328517L ^ var1), new lR(b<"c">(-1490895011599076281L, var1), null, false), true),
               new CNr(
                  a<"p">(12826, 6375149818566740189L ^ var1),
                  new lR(b<"c">(-1492495586367407132L, var1), a<"p">(23947, 7065131503512282958L ^ var1), false),
                  true
               )
            ),
            List.of(
               new Fn(a<"p">(26443, 4900945449459375499L ^ var1), List.of(new lR(b<"c">(-1492387595338189770L, var1), null, false))),
               new Fn(a<"p">(18451, 8050083841829368533L ^ var1), List.of(new lR(b<"c">(-1492387595338189770L, var1), null, false)))
            ),
            List.of()
         ),
         jP.class
      );
   }

   @Override
   public List<_A<?>> s() {
      long var1 = a ^ 27943751008817L;
      return List.of(b<"c">(8393817541148014304L, var1));
   }

   public HQ b(jP var1, int var2) {
      long var3 = a ^ 105502173251080L;

      try {
         switch (var2) {
            case 0:
               return var1.Y;
            case 1:
               return var1.d;
            default:
               throw b<"Ö">(this, var2, 8089067794550720387L, var3);
         }
      } catch (Pl var5) {
         throw b<"Î">(var5, 8090117646614453249L, var3);
      }
   }

   public void Z(jP param1, int param2, DA param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/XR.a J
      // 03: ldc2_w 139294698520267
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 614568315187922100
      // 0c: lload 4
      // 0e: invokedynamic Î (JJ)[Ljava/lang/String; bsm=a/XR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: iload 2
      // 16: lookupswitch 120 2 0 26 1 73
      // 30: aload 1
      // 31: aload 3
      // 32: bipush 0
      // 33: ldc2_w 614236498265218280
      // 36: lload 4
      // 38: invokedynamic Ö (Ljava/lang/Object;IJJ)I bsm=a/XR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: bipush 1
      // 3e: anewarray 142
      // 41: dup_x1
      // 42: swap
      // 43: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 46: bipush 0
      // 47: swap
      // 48: aastore
      // 49: invokevirtual a/jP.g ([Ljava/lang/Object;)V
      // 4c: aload 6
      // 4e: ifnull a6
      // 51: goto 5f
      // 54: ldc2_w 614458116798129346
      // 57: lload 4
      // 59: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/XR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: aload 1
      // 60: aload 3
      // 61: bipush 0
      // 62: ldc2_w 614236498265218280
      // 65: lload 4
      // 67: invokedynamic Ö (Ljava/lang/Object;IJJ)I bsm=a/XR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: bipush 1
      // 6d: anewarray 142
      // 70: dup_x1
      // 71: swap
      // 72: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 75: bipush 0
      // 76: swap
      // 77: aastore
      // 78: invokevirtual a/jP.f ([Ljava/lang/Object;)V
      // 7b: aload 6
      // 7d: ifnull a6
      // 80: goto 8e
      // 83: ldc2_w 614458116798129346
      // 86: lload 4
      // 88: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/XR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: aload 0
      // 8f: iload 2
      // 90: ldc2_w 613733041104577912
      // 93: lload 4
      // 95: invokedynamic Ö (Ljava/lang/Object;IJJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/XR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: athrow
      // 9b: ldc2_w 614458116798129346
      // 9e: lload 4
      // a0: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/XR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: athrow
      // a6: return
      // try (8 -> 27): 28 a/Pl
      // try (10 -> 49): 50 a/Pl
      // try (32 -> 60): 60 a/Pl
   }

   public Object Z(jP var1, int var2) {
      long var3 = a ^ 31654551404556L;
      throw b<"Ö">(this, var2, -702466975123424187L, var3);
   }

   static {
      long var9 = a ^ 28225643714414L;
      long var11 = var9 ^ 79777373060130L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[6];
      int var5 = 0;
      String var4 = "Ì»7|\u009f%'r?¼I&¬\t¾Q V¯9\b\u0093k\u0093\u0095\u001b\u0089Oý×D\rs{\u0082æ Íw#MT\u0080¦W3ºkû\u0010é\"óüâ\u009f\u009dÑÐ\u009dD\u00ad\u0015\u0016\u0001¶\u0010\u0006'E\u0084=\u0017\u001a\u0097vhI\u008cèA3Z";
      int var6 = "Ì»7|\u009f%'r?¼I&¬\t¾Q V¯9\b\u0093k\u0093\u0095\u001b\u0089Oý×D\rs{\u0082æ Íw#MT\u0080¦W3ºkû\u0010é\"óüâ\u009f\u009dÑÐ\u009dD\u00ad\u0015\u0016\u0001¶\u0010\u0006'E\u0084=\u0017\u001a\u0097vhI\u008cèA3Z"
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
                     Y = new XR(var11);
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

                  var4 = "3\"¸\u0080ø\u0081\u009brS\u0082â\u008fô@Lõ §\u008dÞdÌÇÌë\u001fõÿ&Ôw\u0002:M\r¯¤×zM\u0014=\u0014¥FÜ\u0080ÉL";
                  var6 = "3\"¸\u0080ø\u0081\u009brS\u0082â\u008fô@Lõ §\u008dÞdÌÇÌë\u001fõÿ&Ôw\u0002:M\r¯¤×zM\u0014=\u0014¥FÜ\u0080ÉL".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20872;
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
         throw new RuntimeException("a/XR", var11);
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
         throw new RuntimeException("a/XR" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 63;
         case 1 -> 45;
         case 2 -> 50;
         case 3 -> 56;
         case 4 -> 9;
         case 5 -> 46;
         case 6 -> 7;
         case 7 -> 59;
         case 8 -> 58;
         case 9 -> 47;
         case 10 -> 27;
         case 11 -> 10;
         case 12 -> 35;
         case 13 -> 52;
         case 14 -> 18;
         case 15 -> 60;
         case 16 -> 51;
         case 17 -> 55;
         case 18 -> 28;
         case 19 -> 37;
         case 20 -> 26;
         case 21 -> 54;
         case 22 -> 57;
         case 23 -> 38;
         case 24 -> 40;
         case 25 -> 20;
         case 26 -> 0;
         case 27 -> 8;
         case 28 -> 48;
         case 29 -> 13;
         case 30 -> 21;
         case 31 -> 39;
         case 32 -> 29;
         case 33 -> 53;
         case 34 -> 62;
         case 35 -> 12;
         case 36 -> 5;
         case 37 -> 1;
         case 38 -> 14;
         case 39 -> 3;
         case 40 -> 36;
         case 41 -> 4;
         case 42 -> 30;
         case 43 -> 11;
         case 44 -> 42;
         case 45 -> 43;
         case 46 -> 25;
         case 47 -> 23;
         case 48 -> 16;
         case 49 -> 6;
         case 50 -> 19;
         case 51 -> 44;
         case 52 -> 34;
         case 53 -> 31;
         case 54 -> 15;
         case 55 -> 32;
         case 56 -> 61;
         case 57 -> 24;
         case 58 -> 33;
         case 59 -> 2;
         case 60 -> 41;
         case 61 -> 22;
         case 62 -> 49;
         default -> 17;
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
      f[0] = "[\u001bH*";
      f[1] = "Vr\u000e2";
      f[2] = "\u0017B\u0017\u0002";
      f[3] = int.class;
      g[3] = "java/lang/Integer";
      f[4] = "#\u0019q::f(\u0016`u[h#\u001dd/";
      f[5] = "(rt#&G#}elAE&vz\r}_\ru@-}E&`G:kN2gk-f";
      f[6] = "\f\u0013$;";
      f[7] = "~g'D";
      f[8] = void.class;
      g[8] = "java/lang/Void";
      f[9] = "\u0007>\f\u0004";
      f[10] = "J\u00000-ce? ;\"r*B8(%{c*";
      f[11] = "\u007f\u0006\u0014\u0016";
      f[12] = "+\u007f\u0000'&j)\"\r\u001daU+\u007f\u0000'&j)\"\r";
      f[13] = "Ci(R7LJ%;^SLzmgI/MJ(7\u00012&A20X.\u0017\u001bh:PS";
      f[14] = "W\u001dqvIY^Qbz-an\u001aoy\u0011O\u0003F2`L3T\u0012}cF\u0003\u0011B5~-\u000f\u0010\u001dwyF\u000bPQ~\u001f\u0013\u000b\fHh _P\u001e@\u000f";
      f[15] = "N\u0013\u0018u#sG_\u000byGsw\u0014\u0006z{e\u001aH[c&\u0019M\u001c\u0014`,)\bL\\}G)HD\u000fd#f\u001aI\b\u001c";
      f[16] = "?\u0011.:\u0014\t6]=6p1\u0006\u001605L\u001fkJm,\u0011c<\u001e\"/\u001bSyNj2pX:F;-\u0016\r9K/S";
      f[17] = "3-\u001e\u0004\u001cW7mR\rzU\u000fi\u0011\u000e\u0006W?,AF\u001b<5bR\u0000\u0011\fp2\u001a\u001dz";
      f[18] = "Y:z\u000e9_Pvi\u0002]\\`8k\u0006'\u000e\u0004n:V05\\ke\u001dfQ\n:5\n]";
      f[19] = "\u001aR$p\u000b@Z\u0019>{k9$\\o{\u001b\u001e\u001a\u001c$a\u0010";
      f[20] = "\u0005M/\u001b-\u0012Y\u00106FQ\u0002<\u0012&Y>\u001a\u0000\u001d2] \u007f";
      f[21] = "C\u001dgL2(JQt@V\u001az\u0019(W*)J\\x\u001f7BAF\u007fF+s\u001b\u001cuNV";
      f[22] = "\u000b{4H\u0016k\t&9rkT\u000b{4H\u0016k\t&9";
      f[23] = "ZQ\u0014j-\u0015X\f\u0019PY*ZQ\u0014j-\u0015X\f\u0019";
      f[24] = "v-`vE*\u007fasz!\u000eO)/m]+\u007fl\u007f%@@tvx|\\q.,rt!";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, XR.class.getClassLoader());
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
            var12 = f(316775986456388L, 0L);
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
            var23 = f(316775986456388L, 0L);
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
            var23 = f(316775986456388L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 226 && var8 != 'P' && var8 != 'c' && var8 != 203) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 214) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 206) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 226) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'P') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'c') {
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
         throw new RuntimeException("a/XR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
