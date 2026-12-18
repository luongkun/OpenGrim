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
import java.util.TreeMap;
import java.util.AbstractMap.SimpleImmutableEntry;

public record CPH(List<ww> Te) {
   public static final String y = "META-INF/grim-ui/schema";
   private static final String N = "grim-ui schema 1";
   private static final String l = "module";
   private static final long a = odd.kY(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[63];
   private static final String[] c = new String[63];

   public CPH(List<ww> Te) {
      long var2 = a ^ 58096081062240L;
      long var4 = var2 ^ 12729594188236L;
      super();
      Te = a<"è">(new Object[]{Te, ww::LB, var4, "the build"}, 2824263026873995454L, var2);
      HashMap var6 = new HashMap();
      HashMap var7 = new HashMap();
      HashMap var8 = new HashMap();
      HashMap var9 = new HashMap();
      HashMap var10 = new HashMap();

      for (ww var12 : Te) {
         for (QR var14 : a<"s">(var12, 2824851279730447615L, var2)) {
            a<"è">(var6, a<"s">(var14, 2827886996095694452L, var2), a<"s">(var12, 2824638354611508531L, var2), "value type", 2825395883261367738L, var2);

            for (String var16 : a<"s">(var14, 2825120818037409174L, var2)) {
               a<"è">(var10, var16, a<"s">(var12, 2824638354611508531L, var2), "drag kind", 2825395883261367738L, var2);
            }
         }

         for (ma var24 : a<"s">(var12, 2823828400900459405L, var2)) {
            a<"è">(var7, a<"s">(var24, 2827931667454436394L, var2), a<"s">(var12, 2824638354611508531L, var2), "model", 2825395883261367738L, var2);
         }

         for (C7 var25 : a<"s">(var12, 2827389084781487434L, var2)) {
            a<"è">(var8, a<"s">(var25, 2825041397330869854L, var2), a<"s">(var12, 2824638354611508531L, var2), "element", 2825395883261367738L, var2);
         }

         for (ti var26 : a<"s">(var12, 2824584252368137583L, var2)) {
            a<"è">(var9, a<"s">(var26, 2824133834148188344L, var2), a<"s">(var12, 2824638354611508531L, var2), "helper", 2825395883261367738L, var2);
         }
      }

      for (ww var19 : Te) {
         a<"è">(var19, var6, 2825945974152026038L, var2);

         for (ma var27 : a<"s">(var19, 2823828400900459405L, var2)) {
            for (eg var29 : a<"s">(var27, 2824933944929739172L, var2)) {
               if (!var7.containsKey(a<"s">(var29, 2824400554250597669L, var2))) {
                  a<"s">(var29, 2825374591431467986L, var2);
                  a<"s">(var27, 2827931667454436394L, var2);
                  a<"s">(var29, 2824400554250597669L, var2);
                  throw new IllegalArgumentException((String)null);
               }
            }
         }
      }

      this.Te = Te;
   }

   public String j() {
      long var1 = a ^ 136752076064721L;
      long var3 = var1 ^ 113020713580461L;
      return a<"è">(new Object[]{a<"s">(this, -1620682069268538542L, var1), var3}, -1619110043475501781L, var1);
   }

   public String g() {
      long var1 = a ^ 67918484069335L;
      long var3 = var1 ^ 77750864320093L;
      return a<"è">(new Object[]{var3, a<"s">(this, -5367042143526320300L, var1)}, -5365697784550235321L, var1);
   }

   public static String F(Map<String, String> var0) {
      long var1 = a ^ 113916846316343L;
      long var3 = var1 ^ 31783237408445L;
      return a<"è">(new Object[]{var3, a<"è">(new TreeMap(var0), -763049484654491614L, var1)}, -762959820117695577L, var1);
   }

   private String E() {
      long var1 = a ^ 92345308439111L;
      TreeMap var3 = new TreeMap();

      for (ww var5 : this.Te) {
         var3.put(a<"s">(var5, 870398368719322644L, var1), a<"s">(var5, 870558340302151881L, var1));
      }

      return a<"è">(var3, 871779606325702994L, var1);
   }

   private static String i(Map<String, String> var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("grim-ui schema 1").append('\n');
      var0.forEach((var1x, var2) -> var1.append("module").append(' ').append(var1x).append(' ').append(var2).append('\n'));
      return var1.toString();
   }

   private static void E(ww var0, Map<String, String> var1) {
      long var2 = a ^ 93269556601933L;

      for (QR var5 : a<"s">(var0, 5340850549630204370L, var2)) {
         for (FC var7 : a<"s">(var5, 5339703187485208910L, var2)) {
            a<"è">(
               var1,
               a<"s">(var7, 5340693962546337674L, var2),
               "field " + a<"s">(var7, 5339143768220444170L, var2) + " of " + a<"s">(var5, 5337834558441560921L, var2),
               5339082427642299218L,
               var2
            );
         }
      }

      for (ma var13 : a<"s">(var0, 5340460994077959840L, var2)) {
         for (CNr var21 : a<"s">(var13, 5341082341278615271L, var2)) {
            a<"è">(
               var1,
               a<"s">(var21, 5337592907873811183L, var2),
               "property " + a<"s">(var21, 5340373699272123950L, var2) + " of " + a<"s">(var13, 5337808843994777863L, var2),
               5339082427642299218L,
               var2
            );
         }

         for (Fn var22 : a<"s">(var13, 5340249395122573355L, var2)) {
            for (lR var9 : a<"s">(var22, 5337438893382129203L, var2)) {
               a<"è">(
                  var1,
                  var9,
                  "action " + a<"s">(var22, 5339590073325201280L, var2) + " of " + a<"s">(var13, 5337808843994777863L, var2),
                  5339082427642299218L,
                  var2
               );
            }
         }
      }

      for (C7 var14 : a<"s">(var0, 5337195909706664039L, var2)) {
         for (rr var23 : a<"s">(var14, 5339842069793176327L, var2)) {
            a<"è">(
               var1,
               a<"s">(var23, 5339312776999278848L, var2),
               "prop " + a<"s">(var23, 5340540637347121711L, var2) + " of " + a<"s">(var14, 5339562906824577907L, var2),
               5339082427642299218L,
               var2
            );
         }

         for (Bn var24 : a<"s">(var14, 5340581391615600617L, var2)) {
            if (a<"s">(var24, 5341253486154748724L, var2) != null) {
               a<"è">(
                  var1,
                  a<"s">(var24, 5341253486154748724L, var2),
                  "event " + a<"s">(var24, 5337350936409090761L, var2) + " of " + a<"s">(var14, 5339562906824577907L, var2),
                  5339082427642299218L,
                  var2
               );
            }
         }
      }

      for (ti var15 : a<"s">(var0, 5341146472423145538L, var2)) {
         a<"è">(var1, a<"s">(var15, 5337504145743382968L, var2), "helper " + a<"s">(var15, 5340203459907747221L, var2), 5339082427642299218L, var2);

         for (lR var25 : a<"s">(var15, 5339915458304611552L, var2)) {
            a<"è">(var1, var25, "helper " + a<"s">(var15, 5340203459907747221L, var2), 5339082427642299218L, var2);
         }
      }
   }

   private static void p(Map<String, String> var0, String var1, String var2, String var3) {
      String var4 = var0.putIfAbsent(var1, var2);
      if (var4 != null) {
         Object var10002 = null;
         Object var10003 = null;
         Object var10004 = null;
         Object var10005 = null;
         throw new IllegalArgumentException((String)null);
      }
   }

   private static void f(Map<String, String> var0, lR var1, String var2) {
      long var3 = a ^ 57969753723076L;
      if (a<"s">(var1, 9120384409915879246L, var3) != null && !var0.containsKey(a<"s">(var1, 9120384409915879246L, var3))) {
         Object var10002 = null;
         a<"s">(var1, 9120384409915879246L, var3);
         throw new IllegalArgumentException((String)null);
      }
   }

   static {
      a();
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 14;
         case 1 -> 63;
         case 2 -> 47;
         case 3 -> 58;
         case 4 -> 37;
         case 5 -> 35;
         case 6 -> 2;
         case 7 -> 45;
         case 8 -> 8;
         case 9 -> 11;
         case 10 -> 44;
         case 11 -> 60;
         case 12 -> 21;
         case 13 -> 10;
         case 14 -> 59;
         case 15 -> 5;
         case 16 -> 23;
         case 17 -> 20;
         case 18 -> 9;
         case 19 -> 7;
         case 20 -> 34;
         case 21 -> 43;
         case 22 -> 52;
         case 23 -> 24;
         case 24 -> 38;
         case 25 -> 36;
         case 26 -> 49;
         case 27 -> 53;
         case 28 -> 3;
         case 29 -> 16;
         case 30 -> 1;
         case 31 -> 4;
         case 32 -> 27;
         case 33 -> 42;
         case 34 -> 30;
         case 35 -> 51;
         case 36 -> 54;
         case 37 -> 29;
         case 38 -> 56;
         case 39 -> 55;
         case 40 -> 18;
         case 41 -> 28;
         case 42 -> 17;
         case 43 -> 19;
         case 44 -> 15;
         case 45 -> 62;
         case 46 -> 39;
         case 47 -> 12;
         case 48 -> 0;
         case 49 -> 61;
         case 50 -> 26;
         case 51 -> 31;
         case 52 -> 48;
         case 53 -> 25;
         case 54 -> 33;
         case 55 -> 40;
         case 56 -> 57;
         case 57 -> 22;
         case 58 -> 46;
         case 59 -> 50;
         case 60 -> 6;
         case 61 -> 41;
         case 62 -> 13;
         default -> 32;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = ";U6N";
      b[1] = "KfJ;?q@i[tBiSnR=";
      b[2] = "\u0017x|P";
      b[3] = "\u0017fBmU^\tnX\"7B\u000es";
      b[4] = "+c_\u0001";
      b[5] = "\u001bj7\u00143";
      b[6] = "(YbcRq6Qx,1e2";
      b[7] = void.class;
      c[7] = "java/lang/Void";
      b[8] = "-\rtr";
      b[9] = "mB\u00010";
      b[10] = "/Hg\u0005";
      b[11] = "S;=C";
      b[12] = "\u00151-\u0014jA`\u0011&\u001b{\u000e\u0001\u001f-\u0010\u007fTu";
      b[13] = "|T%\u0006";
      b[14] = "\u007fc\t`";
      b[15] = "_$=Ej *\u00046J{oK\n=A\u007f5?";
      b[16] = "J\u001bd~";
      b[17] = "\u000b4H}";
      b[18] = ">\u001dn\u000bv";
      b[19] = "M'x-";
      b[20] = "*GDe";
      b[21] = ")1dqR/\\\u0011o~C`=\u001fduG:I";
      b[22] = "lZ;D={gU*\u000b\\ul^.Q";
      b[23] = "\u0015\u0019SE$-U\u0001Y\u0019T\u000f\u001ca\u0002Fo,F\u0010G]&',";
      b[24] = "ENN\u0014P\u0012]SOT;[`!KO\u0000EEP\u000eTIN/";
      b[25] = "Fz*XQoNqbM2\u000eT\u0011bM\f8\u0016}rIB^";
      b[26] = "}\u001c\u0000w'\u000e,\u0013@*X\u0004la\u0018|dRo\u0013\u001a:&b";
      b[27] = "-\r^V}[q\u0004NPB-BmR\u0001~Wk\u001fPG<g";
      b[28] = "5b\tp\u000beg#Y;fP\u0004sZ;\u0019}eq\u000b9\u001f\u0002vvXf]nfr\u0016\u0000";
      b[29] = "&|o$\u0014.yuu!\u007f \u001d/u;\u0001zyhc0\u0001Aox!'D-\u007f|oA";
      b[30] = "<\u0015E6b\baPTq\r~PlY%3^9\u0000I!}8";
      b[31] = "<sD#.\u0003a5\u0002~\\0|\t\bqb\u000f:e\u0018u,i";
      b[32] = "@4\u0002Y\u0003f\u001drD\u0004qhAN\u0006\u0000Jc\u0017?C\u001b\u0003h}";
      b[33] = "tVYq\rx(_Iw2\u0006\u000e6Bv\f\"pZRrBD";
      b[34] = "\u0017q9sMxF~y.2M\"\f6(\frG`&,B\u0014";
      b[35] = "H1;\\'/H4~\u0007N<w!<\f1)\u0016#m\u000e7VM/;X$'\b4rSN";
      b[36] = "\u001cq\u001eM\u0005^M8\u001eMcp7A\u0016[]HK-\u0006_\u0013.";
      b[37] = "\u000f#I1 UO;CmPwL[\u00182kT\\*])\"_6";
      b[38] = "M\u0018y-F=L\u0018/i Xf(p(\u001c3YZrn^\u0003";
      b[39] = "o\u0004[\u0006)\u0014/\u0001TYJ'<?\u001c\u0004q\u00034NY\u001f8\b^";
      b[40] = " Cp-\u001an`[zqjDS;i%Tf\"Wy!\u001a\u0000";
      b[41] = "jZGc.%5S]fE\u0007QG\\8#q=WXvE";
      b[42] = "(^W#WKhF]\u007f'a\u0011TW~A\u001e}DS0'";
      b[43] = "\u0016\u001b \u001c>CV\u0003*@Na\u0017cq\u001fuBE\u00124\u0004<I/";
      b[44] = "\u001d#%V%[@ec\u000bWUJY!\u000fl^J(d\u0014%U ";
      b[45] = "5L&zRa0\u0005ux)Ft>8\u007f\u0017w4R({Y\u0011";
      b[46] = "e\u001d\"\u0016J6m\u0016j\u0003)}>v}S\u00157w\u0004\u007f\u0015W\u0007";
      b[47] = "\"D [\u0002Zb\\*\u0007rx`<qXI[qM4C\u0000P\u001b";
      b[48] = "6k17BD7kgs$\u001c\u0010[/b\u001a\u001c`7?fTz";
      b[49] = ",\u0011N\u0017\u000fGs\u0018T\u0012dF\u0017BT\b\u001a\u0013s\u0005B\u0003\u001a(rE\u0002B\u001dZp\u0003@r\u0016C)\u0018\u0005\u001e\u0006Gg~\u0003\u0013\u0016JpOPKZD\u0017";
      b[50] = "/H^k,9*\u0001\riW\u001eS:@ni/.VPj'I";
      b[51] = "wn.\u0003T2(g4\u0006?%L=4\u001cAf(z\"\u0017A]>j`\u0000\u00041.n.fM6rge\n]2<\u0001,\r\u0001;wm<\tO]q`,\u0004Xl\"8`\n?";
      b[52] = "~\u000byq\u0010\u0018#M?,b\u00169q}(Y\u001d)\u000083\u0010\u0016C";
      b[53] = "nS\u0007o\u0015\u0011?\u001a\u0007os\u0018{c\u0018)OQ{\u0011\u001ao\ra";
      b[54] = "-\u0014\u0006DJ&m\u0011\t\u001b)\u000eF/\tM\u00178'C\u0019IY^";
      b[55] = "BI\u0015\bkN\u001f\f\u0004O\u0004>>0A\u0010?\u0011\u0016A\u0004\u000bv\u001a|";
      b[56] = "x$\u0005\u001d\u000bh%a\u0014Zd\u0018\r]Q\u0005_7,,\u0014\u001e\u0016<F";
      b[57] = "x\"N$ZB`?Od14lM\u0003t\u000f\u001c)!\u0013pAz";
      b[58] = "\u001d\u0012/DO%]\u0017 \u001b,\u0016\u0012)hF\u00172FX-]^9,";
      b[59] = "o\u0010\u007f\u001e\"\b0\u0019e\u001bI*TFw\u0010*\u0017:\u0006o\u001avgh\u0015u\u0005r\u0003/\u0003~\u0005IZ5\rm\u001cx\tmAc{";
      b[60] = "\u0014j\u0010[i2\u0016,RkN\u001eq#GUv{\u001d3C\u001b\u0010";
      b[61] = ">TKx;wb][~\u0004(~4\u0018t?$kE]ov/\u0001";
      b[62] = "\u0003=wT?{Q|'\u001fRw2,$\u001f-cS.u\u001d+\u001c@)&BipP-h$";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, CPH.class.getClassLoader());
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1601630542565670L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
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
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1601630542565670L, 0L);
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
                  b[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1601630542565670L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 219 && var8 != 'E' && var8 != 'T' && var8 != 'L') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 's') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 232) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 219) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'E') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'T') {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/CPH" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
