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

public class kU extends Z2<I0> {
   public static final kU A;
   private static final long a = odd.fX(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[28];
   private static final String[] g = new String[28];

   private kU(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"g">(3983, 1121467296180399016L ^ var1),
            List.of(new rr(a<"g">(12157, 5265266274199620447L ^ var1), new lR(b<"Ë">(1797181497417101703L, var1), null, false), false)),
            List.of(
               new Bn(a<"g">(13756, 314955860581994905L ^ var1), null),
               new Bn(a<"g">(24775, 7950452665326306535L ^ var1), null),
               new Bn(a<"g">(6430, 3170537414026362170L ^ var1), null),
               new Bn(a<"g">(30098, 7953914202392269235L ^ var1), null),
               new Bn(a<"g">(9435, 3791545491740082424L ^ var1), null),
               new Bn(a<"g">(23270, 6891826760757165760L ^ var1), null),
               new Bn(a<"g">(18102, 3126167476891886237L ^ var1), null),
               new Bn(a<"g">(18324, 8341401030486467518L ^ var1), null)
            )
         ),
         I0.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My g(I0 var1, int var2) {
      long var3 = a ^ 117036370343014L;

      try {
         switch (var2) {
            case 0:
               return b<"Q">(var1, -839693536967766419L, var3);
         }
      } catch (Pl var5) {
         throw b<"Å">(var5, -839041387999575167L, var3);
      }

      throw b<"ò">(this, var2, -839715841827211957L, var3);
   }

   public f3 P(I0 var1, int var2) {
      long var3 = a ^ 94299329242418L;

      try {
         switch (var2) {
            case 0:
               return b<"Q">(var1, -1942815873183460712L, var3);
            case 1:
               return b<"Q">(var1, -1942124731979695380L, var3);
            case 2:
               return b<"Q">(var1, -1942973487354192359L, var3);
            case 3:
               return b<"Q">(var1, -1941130478760546486L, var3);
            case 4:
               return b<"Q">(var1, -1941242285509703737L, var3);
            case 5:
               return b<"Q">(var1, -1942039372842829277L, var3);
            case 6:
               return b<"Q">(var1, -1941571620104211450L, var3);
            case 7:
               return b<"Q">(var1, -1941468600373271086L, var3);
            default:
               throw b<"ò">(this, var2, -1941347964730507830L, var3);
         }
      } catch (Pl var5) {
         throw b<"Å">(var5, -1941297730182884651L, var3);
      }
   }

   public I0 j() {
      return new I0();
   }

   static {
      long var9 = a ^ 72258274684442L;
      long var11 = var9 ^ 35334061979369L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[10];
      int var5 = 0;
      String var4 = "3;ý \u0005db©î\u009bBÒDß\bogMA~0ø¹u\u009csþu±ñé\u008a \u0086à\u0002\"?õèùgf\u0003©ï8 ì;óò¬jR\u0005µ,(Ç£]\\«:\u0018Ñ£\n\u009bwõ\u001eéù\u001eA\u008a-\u0004\u001b,uâÌj\u0085\u0015\n\u009c 1ã\f\u009c¨¼GÇ\u008e#T§¬¨÷¨J\f\u0011wÌ\u0089<ï¾R©ÍC6¶]\u0018(W\u0095\u0018Ò\u0019h×LåÅ1Ué\r]ýô¤oÿþ\u001dw\u0010éä\u001158.b¹üdë\u008dZ\\\u00956 T\u0080Q¿~Õ[\u0090ò§)Üú|f\u0082í\u00010\u008cùòjÉ\u0080¦fT©^ÀU\u0010«|è1å½ñ\u0004\u0016ë5\\\u0019\u0086\u0087k";
      int var6 = "3;ý \u0005db©î\u009bBÒDß\bogMA~0ø¹u\u009csþu±ñé\u008a \u0086à\u0002\"?õèùgf\u0003©ï8 ì;óò¬jR\u0005µ,(Ç£]\\«:\u0018Ñ£\n\u009bwõ\u001eéù\u001eA\u008a-\u0004\u001b,uâÌj\u0085\u0015\n\u009c 1ã\f\u009c¨¼GÇ\u008e#T§¬¨÷¨J\f\u0011wÌ\u0089<ï¾R©ÍC6¶]\u0018(W\u0095\u0018Ò\u0019h×LåÅ1Ué\r]ýô¤oÿþ\u001dw\u0010éä\u001158.b¹üdë\u008dZ\\\u00956 T\u0080Q¿~Õ[\u0090ò§)Üú|f\u0082í\u00010\u008cùòjÉ\u0080¦fT©^ÀU\u0010«|è1å½ñ\u0004\u0016ë5\\\u0019\u0086\u0087k"
         .length();
      char var3 = ' ';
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
                     c = var7;
                     d = new ConcurrentHashMap();
                     A = new kU(var11);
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

                  var4 = "O\u0006hÍgÜ\u009fo\u009dYyEvV\\\u0019 Ì¿?]7í\u0018(\u001a\"¾\u0097¹vd\u0094ËU7Ëú+1f\u008duè'\u0096J÷f";
                  var6 = "O\u0006hÍgÜ\u009fo\u009dYyEvV\\\u0019 Ì¿?]7í\u0018(\u001a\"¾\u0097¹vd\u0094ËU7Ëú+1f\u008duè'\u0096J÷f".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 31953;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = d.get(var10);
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
         throw new RuntimeException("a/kU", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = c[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = d.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/kU" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 18;
         case 1 -> 52;
         case 2 -> 9;
         case 3 -> 12;
         case 4 -> 20;
         case 5 -> 5;
         case 6 -> 46;
         case 7 -> 15;
         case 8 -> 59;
         case 9 -> 35;
         case 10 -> 21;
         case 11 -> 40;
         case 12 -> 17;
         case 13 -> 56;
         case 14 -> 25;
         case 15 -> 2;
         case 16 -> 60;
         case 17 -> 29;
         case 18 -> 44;
         case 19 -> 51;
         case 20 -> 3;
         case 21 -> 62;
         case 22 -> 0;
         case 23 -> 31;
         case 24 -> 28;
         case 25 -> 27;
         case 26 -> 8;
         case 27 -> 33;
         case 28 -> 4;
         case 29 -> 49;
         case 30 -> 14;
         case 31 -> 34;
         case 32 -> 6;
         case 33 -> 50;
         case 34 -> 10;
         case 35 -> 42;
         case 36 -> 7;
         case 37 -> 30;
         case 38 -> 39;
         case 39 -> 55;
         case 40 -> 37;
         case 41 -> 63;
         case 42 -> 53;
         case 43 -> 16;
         case 44 -> 58;
         case 45 -> 23;
         case 46 -> 45;
         case 47 -> 22;
         case 48 -> 26;
         case 49 -> 57;
         case 50 -> 48;
         case 51 -> 36;
         case 52 -> 61;
         case 53 -> 24;
         case 54 -> 38;
         case 55 -> 19;
         case 56 -> 54;
         case 57 -> 13;
         case 58 -> 43;
         case 59 -> 1;
         case 60 -> 47;
         case 61 -> 41;
         case 62 -> 32;
         default -> 11;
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

   private static void a() {
      f[0] = "Pv{\u0007";
      f[1] = "\u0004*eU";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "_\u001b@l";
      f[4] = "sSe0";
      f[5] = "};\u000b!";
      f[6] = "=\u0005\u007fo";
      f[7] = "\u0004/8\t";
      f[8] = ".e;Ho.%j*\u0007\b, a5f46\u000bb\u000fF4, w\bQ\"'4p$F/";
      f[9] = "0>u@";
      f[10] = "\u001bJ\u001d}";
      f[11] = "FJg`z\"MEv/\u001b,FNru";
      f[12] = "W{>V\u000b\t\fi-fb4T:#X@]\fy!\r:\r\u0014yn\u0006]\u000f\u000ef.f\u0000E\r;1\u001c\u0006D\u000b|Q";
      f[13] = "s*\u0010v;L\",Cl_\"Oq\\}1Gr$Pl'";
      f[14] = "\u000eat\u0016\u000f&OgjY4/5;gY\tmEzaGF";
      f[15] = "{9V\u0011'V*?\u0005\u000bC\u001fGb\u001a\u001a-]z7\u0016\u000b;";
      f[16] = "\u0014v\u001fh\u0007mOd\fXYP\u00177\u0002fL9Ot\u000036iWtO8QkMk\u000fX\f:IlI\"\b0G7p";
      f[17] = "pT-\u001es1!R~\u0004\u0017AL\u000fa\u0015y:qZm\u0004o";
      f[18] = "\u0012\u0019\"PF;I\u000b1`\u0016\u0006\u0011\u001b4_\u0017a\u0013\u0001+\u001fw;P]|\u001a\n8X[4`";
      f[19] = "m[\u0015\u0015>\u0011<]F\u000fZa.<\u0015\u001c(Oj\u0001@\u00109Y";
      f[20] = "\u0007\u007fA]N\u0012Vy\u0012G*Z;$\rVD\u0019\u0006q\u0001GR";
      f[21] = "ne72^b5w$\u0002\u0006_jff8\u0015.3n<9oa, bx\u001e8$zc\u0002";
      f[22] = "5C/f\u007f\u0019nQ<V,$6\u00022h4MnA0=N";
      f[23] = "@a\u0017\u0016\u001c$\u0011gD\fx{|:[\u001d\u0016/AoW\f\u0000";
      f[24] = "\u001f,AhY\u0018N*\u0012r=y#w\rcS\u0013\u001e\"\u0001rE";
      f[25] = "T\u0007\u00033S^\u0005\u0001P)7\u000fh\\O8YUU\tC)O";
      f[26] = "b\u000f\u007fm.93\t,wJN^W#dtufV3}-";
      f[27] = "0+?\u001djSk9,-\u0004n3))\u0012;\t136R[SroaW&Pzi)-";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, kU.class.getClassLoader());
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
            var12 = f(807023893885921L, 0L);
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
            var23 = f(807023893885921L, 0L);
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
            var23 = f(807023893885921L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Q' && var8 != 'C' && var8 != 203 && var8 != 234) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 242) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 197) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Q') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'C') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 203) {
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
         throw new RuntimeException("a/kU" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
