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

public class kF extends Z2<qn> {
   public static final kF d;
   private static final long a = odd.XU(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap e;
   private static final Map f = new HashMap(13);
   private static final Object[] g = new Object[36];
   private static final String[] i = new String[36];

   private kF(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"u">(7986, 7584851725154838843L ^ var1),
            List.of(
               new rr(
                  a<"u">(25705, 4310993514587820641L ^ var1),
                  new lR(b<"Â">(2478617297502623179L, var1), a<"u">(20567, 2584745033224136279L ^ var1), false),
                  false
               ),
               new rr(a<"u">(30514, 6054338509229556016L ^ var1), new lR(b<"Â">(2479853215219937614L, var1), null, false), false),
               new rr(a<"u">(19574, 3944428204179077749L ^ var1), new lR(b<"Â">(2479528473728432354L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"u">(20242, 6072793581422360854L ^ var1), null),
               new Bn(a<"u">(20440, 3388974455990106589L ^ var1), null),
               new Bn(a<"u">(10649, 8564346894836948894L ^ var1), null),
               new Bn(a<"u">(22936, 3127975529553932179L ^ var1), null),
               new Bn(a<"u">(14740, 6969817060423815061L ^ var1), null),
               new Bn(a<"u">(17072, 2178989797763790014L ^ var1), null),
               new Bn(a<"u">(26581, 2249181710311657939L ^ var1), null),
               new Bn(a<"u">(6713, 137067590421343283L ^ var1), null)
            )
         ),
         qn.class
      );
   }

   @Override
   public List<_A<?>> d() {
      long var1 = a ^ 103148200611751L;
      return List.of(b<"Â">(8628165370689013407L, var1));
   }

   public My F(qn var1, int var2) {
      long var3 = a ^ 11195040138031L;

      try {
         switch (var2) {
            case 0:
               return b<"Ï">(var1, 4266424519770676980L, var3);
            case 1:
               return b<"Ï">(var1, 4266945146486281659L, var3);
            case 2:
               return b<"Ï">(var1, 4267412078166526974L, var3);
            default:
               throw b<"a">(this, var2, 4266275955832323305L, var3);
         }
      } catch (Pl var5) {
         throw b<"I">(var5, 4266592593569741546L, var3);
      }
   }

   public f3 S(qn var1, int var2) {
      long var3 = a ^ 134607214896127L;

      try {
         switch (var2) {
            case 0:
               return b<"Ï">(var1, 6621508398150923750L, var3);
            case 1:
               return b<"Ï">(var1, 6622643100228301121L, var3);
            case 2:
               return b<"Ï">(var1, 6621326561439693164L, var3);
            case 3:
               return b<"Ï">(var1, 6622145247222032829L, var3);
            case 4:
               return b<"Ï">(var1, 6621997118834339432L, var3);
            case 5:
               return b<"Ï">(var1, 6622493932500655340L, var3);
            case 6:
               return b<"Ï">(var1, 6621960723055079135L, var3);
            case 7:
               return b<"Ï">(var1, 6622072745298425355L, var3);
            default:
               throw b<"a">(this, var2, 6622222487368985867L, var3);
         }
      } catch (Pl var5) {
         throw b<"I">(var5, 6621851770473093690L, var3);
      }
   }

   public qn u() {
      return new qn();
   }

   static {
      long var9 = a ^ 49248239366181L;
      long var11 = var9 ^ 106346446328392L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[13];
      int var5 = 0;
      String var4 = "5\u0090øèGá,S3\u0002#?ÝÂ&ù\u009cÖÇ1\u00151¿® \u007f¼mµå\nIÆ£\u008dÿô\u0095.\u0086\u0095Qwüh+0pèàÀÂF\u0002¦\u0091\\\u0010bX\u0016\n\u0019\u0086\u0097\u0012\u009a<Äsøz\u0012\u008b \u007fÞØ#Û¹ÂêÛ¿ÕÓ\fÈÙC\u0087p43N+\u009aæ,¦2\u0085ùA\u0012Ó\u0018\u0084ÉóîÊô]\u0010»\u009aþ²¸¥Ö¸ß¶PßQÆ6t\u0018 ¶=U%\u0017\u009c\u00036v\u0086\u000eø\u0012ú¬.k\b\nÙyÆ¡\u0010\u0006Ï\u000eè¹²Í\u001a+ÿ´£Þ\u001fA0 \u0000;^\u0086)zl\u0099Îî÷\u0017î^\u0097DX9\u0099K\u0010ø\u0091¿oÂXu<;ý4\u0010\u001b3ÜÞÉ\f\u0083\u0090çü;{Õ³\u0089\u009d n]°g<\u008cQÝ\u008d\u0080¥/'Có\u0088Alþ\u0015<u\u001dÅÿ\u0003\u0010\u000b\nÂð|\u0010\u0086û\u0093°>ðãþ\u0095I®è\u0013aWE";
      int var6 = "5\u0090øèGá,S3\u0002#?ÝÂ&ù\u009cÖÇ1\u00151¿® \u007f¼mµå\nIÆ£\u008dÿô\u0095.\u0086\u0095Qwüh+0pèàÀÂF\u0002¦\u0091\\\u0010bX\u0016\n\u0019\u0086\u0097\u0012\u009a<Äsøz\u0012\u008b \u007fÞØ#Û¹ÂêÛ¿ÕÓ\fÈÙC\u0087p43N+\u009aæ,¦2\u0085ùA\u0012Ó\u0018\u0084ÉóîÊô]\u0010»\u009aþ²¸¥Ö¸ß¶PßQÆ6t\u0018 ¶=U%\u0017\u009c\u00036v\u0086\u000eø\u0012ú¬.k\b\nÙyÆ¡\u0010\u0006Ï\u000eè¹²Í\u001a+ÿ´£Þ\u001fA0 \u0000;^\u0086)zl\u0099Îî÷\u0017î^\u0097DX9\u0099K\u0010ø\u0091¿oÂXu<;ý4\u0010\u001b3ÜÞÉ\f\u0083\u0090çü;{Õ³\u0089\u009d n]°g<\u008cQÝ\u008d\u0080¥/'Có\u0088Alþ\u0015<u\u001dÅÿ\u0003\u0010\u000b\nÂð|\u0010\u0086û\u0093°>ðãþ\u0095I®è\u0013aWE"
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
                     c = var7;
                     e = new ConcurrentHashMap();
                     d = new kF(var11);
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

                  var4 = "¼Ñ|roHMø\u008ejc²*\u0090\u0017\u009b\u0011ìU\u000f\u001eT(WO\u007f\u008d\u0084\u0099i\u0006\u0018\u0018\u0085CÚýµé5Ê \u001c\u009ftP\u0000ÇrVÊÏ\u001e\u008eã\u009c\u0017";
                  var6 = "¼Ñ|roHMø\u008ejc²*\u0090\u0017\u009b\u0011ìU\u000f\u001eT(WO\u007f\u008d\u0084\u0099i\u0006\u0018\u0018\u0085CÚýµé5Ê \u001c\u009ftP\u0000ÇrVÊÏ\u001e\u008eã\u009c\u0017"
                     .length();
                  var3 = ' ';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 21615;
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
         throw new RuntimeException("a/kF", var11);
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
         throw new RuntimeException("a/kF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 32;
         case 1 -> 1;
         case 2 -> 58;
         case 3 -> 9;
         case 4 -> 22;
         case 5 -> 25;
         case 6 -> 60;
         case 7 -> 29;
         case 8 -> 4;
         case 9 -> 43;
         case 10 -> 49;
         case 11 -> 51;
         case 12 -> 42;
         case 13 -> 45;
         case 14 -> 62;
         case 15 -> 11;
         case 16 -> 14;
         case 17 -> 52;
         case 18 -> 19;
         case 19 -> 36;
         case 20 -> 18;
         case 21 -> 13;
         case 22 -> 21;
         case 23 -> 35;
         case 24 -> 31;
         case 25 -> 39;
         case 26 -> 6;
         case 27 -> 48;
         case 28 -> 16;
         case 29 -> 38;
         case 30 -> 34;
         case 31 -> 3;
         case 32 -> 55;
         case 33 -> 61;
         case 34 -> 2;
         case 35 -> 56;
         case 36 -> 40;
         case 37 -> 44;
         case 38 -> 17;
         case 39 -> 46;
         case 40 -> 50;
         case 41 -> 37;
         case 42 -> 63;
         case 43 -> 27;
         case 44 -> 12;
         case 45 -> 23;
         case 46 -> 47;
         case 47 -> 41;
         case 48 -> 28;
         case 49 -> 5;
         case 50 -> 8;
         case 51 -> 15;
         case 52 -> 59;
         case 53 -> 24;
         case 54 -> 33;
         case 55 -> 57;
         case 56 -> 26;
         case 57 -> 53;
         case 58 -> 54;
         case 59 -> 7;
         case 60 -> 20;
         case 61 -> 0;
         case 62 -> 10;
         default -> 30;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      g[0] = "[\r\\}";
      g[1] = "]k\u001aZ";
      g[2] = "d`a\b";
      g[3] = "d 5E";
      g[4] = int.class;
      i[4] = "java/lang/Integer";
      g[5] = "b\\)(8iiS8g_klX'\u0006cqG[\u001d&cklN\u001a1u`xI6&x";
      g[6] = "g&\u00030";
      g[7] = "N<-'";
      g[8] = "A\u0019Hh";
      g[9] = "Pc\u001cS";
      g[10] = "&;YZ";
      g[11] = "\nu\"C";
      g[12] = "\u0016Wb2";
      g[13] = "x:p\u001f";
      g[14] = "5\u0013D;xw>\u001cUt\u0019y5\u0017Q.";
      g[15] = "\u0012\u000f\u0005\u0005EBB\u000b\u0013w\u007fx\u000b\u0011\u0000\u0015\u0019\u001fK\t\u0010";
      g[16] = "\u0011P=8=IAT+J s\bN8(a\u0014HV(";
      g[17] = "v\n@*Pf$\u0004J+/pHK^-Iv'\u0019P'H";
      g[18] = "la\u0019?\n:kc\u001c>k\u000fU;\u001ef\u001188=H<\u0017Ann\u001d8\u0010zleG+k|$fC;P:3x\bY";
      g[19] = "p1T@c'w3QA\u0002\u0003Il\\Cc'rnW\u0019p\\r)_Y}=q-NM\u0002";
      g[20] = "ijd2@F`;.<'\u0002X`/+N\u001bbi~a@";
      g[21] = "V{V59$P-\f3@\t\u0016\u001dVv/p\blRv|/";
      g[22] = "LV?__:\u001cR)-{\u0000UH:O\u0003g\u0015P*";
      g[23] = "=q'\u001e'V:s\"\u001fFD\u0004-y\u0002{O\u007fx~\u001a#->(<E$Vk/$\u001dF";
      g[24] = "\u0003Ff~q\u001fSBp\fUZjMxrw\u001d\r\r`b";
      g[25] = "M-c= [\u001d)uO<aT3f-|\u0006\u0014+v";
      g[26] = "/\u0012\u0015f\b,(\u0010\u0010gi6\u0016O\u001de\b,-M\u0016?\u001bW-\n\u001e\u007f\u00166.\u000e\u000fki";
      g[27] = "9wq^6aisg,=[ itNj<`qd";
      g[28] = "\u0012\f3\u007f(b\u0014ZiyQOvj3`12I\u000bpl.j";
      g[29] = "51\"Esfg?(D\ff\u000bp<Bjvd\"2Hk";
      g[30] = "|(\u0006,\tQ,,\u0010^<ke6\u0003<U\f%.\u0013";
      g[31] = "'J\u0001'q] H\u0004&\u0010}\u001e\u0010\u0006~j_s\u0016P$l&%E\u0005 k\u001d'N_3\u0010\u001bpCZ .\u0017wU\u000fA";
      g[32] = "/w-dDF\u007fs;\u0016A|6i(t\u0018\u001bvq8";
      g[33] = "\u0002/X~*\u0018\u0005-]\u007fK\u001e;u_'1\u001aVs\t}7c";
      g[34] = "ONj}6\u001f\u001d@`|I:q\u000ftz/\u000f\u001e]zp.";
      g[35] = "To\u0004?;v\u0004k\u0012M\u0018L\rn\u0012.0*Tv\u0005|";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, kF.class.getClassLoader());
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

      String var6 = i[var4];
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
            var12 = f(1030187066477274L, 0L);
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

      String var6 = i[var4];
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
            var23 = f(1030187066477274L, 0L);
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
            var23 = f(1030187066477274L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 207 && var8 != 198 && var8 != 194 && var8 != 222) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'a') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'I') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 207) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 198) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 194) {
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
         throw new RuntimeException("a/kF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
