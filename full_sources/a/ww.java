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
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;

public record ww(String LB, List<QR> D0, List<ma> Dr, List<C7> D8, List<ti> Ds) {
   public static final String m = "META-INF/grim-ui/";
   public static final String Z = ".manifest";
   private static final int X = 2;
   private static final String D = "grim-ui manifest 2";
   private static final String M = "module";
   private static final String f = "type";
   private static final String s = "field";
   private static final String L = "drag";
   private static final String n = "model";
   private static final String p = "property";
   private static final String o = "action";
   private static final String t = "submodel";
   private static final String h = "writable";
   private static final String Y = "element";
   private static final String j = "prop";
   private static final String S = "reported";
   private static final String R = "event";
   private static final String a = "helper";
   private static final String J = "?";
   private static final long b = odd.eY(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[60];
   private static final String[] d = new String[60];

   public ww(String LB, List<QR> D0, List<ma> Dr, List<C7> D8, List<ti> Ds) {
      long var6 = b ^ 19660547851501L;
      long var8 = var6 ^ 90737766791687L;
      super();
      a<"U">(LB, -3675341403048461114L, var6);
      D0 = a<"U">(new Object[]{D0, QR::NZ, var8, "module " + LB}, -3676320116829079027L, var6);
      HashMap var10 = new HashMap();

      for (QR var12 : D0) {
         for (String var14 : a<"ï">(var12, -3675126854408632009L, var6)) {
            String var15 = var10.putIfAbsent(var14, a<"ï">(var12, -3677837386933198247L, var6));
            if (var15 != null) {
               Object var10002 = null;
               Object var10003 = null;
               a<"ï">(var12, -3677837386933198247L, var6);
               Object var10005 = null;
               throw new IllegalArgumentException((String)null);
            }
         }
      }

      Dr = a<"U">(new Object[]{Dr, ma::Qu, var8, "module " + LB}, -3676320116829079027L, var6);
      D8 = a<"U">(new Object[]{D8, C7::XR, var8, "module " + LB}, -3676320116829079027L, var6);
      Ds = a<"U">(new Object[]{Ds, ti::JM, var8, "module " + LB}, -3676320116829079027L, var6);
      this.LB = LB;
      this.D0 = D0;
      this.Dr = Dr;
      this.D8 = D8;
      this.Ds = Ds;
   }

   public static String R(String var0) {
      long var1 = b ^ 112232759853191L;
      return "META-INF/grim-ui/" + a<"U">(var0, -3993312407644358484L, var1) + ".manifest";
   }

   public String Lg() {
      long var1 = b ^ 78120154553751L;
      long var3 = var1 ^ 36851768118189L;
      return a<"U">(new Object[]{a<"ï">(this, -7673310156623310782L, var1), var3}, -7672254219066616210L, var1);
   }

   public String L() {
      long var1 = b ^ 33839045463695L;
      long var3 = var1 ^ 28139768390979L;
      return a<"U">(new Object[]{var3, a<"ï">(this, -8747480472326175910L, var1)}, -8748501796278251495L, var1);
   }

   public static ww x(String var0) {
      long var1 = b ^ 77201554140589L;
      long var3 = var1 ^ 119813292761795L;
      return a<"ï">(new e8(Objects.requireNonNull(var0, null)), new Object[]{var3}, -6504849816747832257L, var1);
   }

   private String X() {
      long var1 = b ^ 1117987639629L;
      StringBuilder var3 = new StringBuilder();
      var3.append("grim-ui manifest 2").append('\n');
      var3.append("module").append(' ').append(this.LB).append('\n');

      for (QR var5 : this.D0) {
         var3.append("type").append(' ').append(a<"ï">(var5, -2786142105892079623L, var1)).append('\n');

         for (FC var7 : a<"ï">(var5, -2783232965711245251L, var1)) {
            var3.append("field").append(' ').append(a<"ï">(var7, -2785043909481984124L, var1));
            a<"U">(var3, a<"ï">(var7, -2785378476290817141L, var1), -2784456439487388495L, var1);
            var3.append('\n');
         }

         for (String var23 : a<"ï">(var5, -2783431839925101417L, var1)) {
            var3.append("drag").append(' ').append(var23).append('\n');
         }
      }

      for (ma var13 : this.Dr) {
         var3.append("model").append(' ').append(a<"ï">(var13, -2784701317474974824L, var1)).append('\n');

         for (CNr var24 : a<"ï">(var13, -2785104028998071717L, var1)) {
            var3.append("property").append(' ').append(a<"ï">(var24, -2784764125071302113L, var1));
            a<"U">(var3, a<"ï">(var24, -2786233230782859071L, var1), -2784456439487388495L, var1);
            if (a<"ï">(var24, -2785209532625034349L, var1)) {
               var3.append(' ').append("writable");
            }

            var3.append('\n');
         }

         for (Fn var25 : a<"ï">(var13, -2784884562587804459L, var1)) {
            var3.append("action").append(' ').append(a<"ï">(var25, -2783353920028163063L, var1));

            for (lR var9 : a<"ï">(var25, -2786370434187770228L, var1)) {
               a<"U">(var3, var9, -2784456439487388495L, var1);
            }

            var3.append('\n');
         }

         for (eg var26 : a<"ï">(var13, -2783548272824766996L, var1)) {
            var3.append("submodel")
               .append(' ')
               .append(a<"ï">(var26, -2783678577440149335L, var1))
               .append(' ')
               .append(a<"ï">(var26, -2785193836882822770L, var1))
               .append('\n');
         }
      }

      for (C7 var14 : this.D8) {
         var3.append("element").append(' ').append(a<"ï">(var14, -2783466259322548157L, var1)).append('\n');

         for (rr var27 : a<"ï">(var14, -2784250745918211242L, var1)) {
            var3.append("prop").append(' ').append(a<"ï">(var27, -2784357736220439861L, var1));
            a<"U">(var3, a<"ï">(var27, -2783730687318509921L, var1), -2784456439487388495L, var1);
            if (a<"ï">(var27, -2784188283961916605L, var1)) {
               var3.append(' ').append("reported");
            }

            var3.append('\n');
         }

         for (Bn var28 : a<"ï">(var14, -2785473982886802614L, var1)) {
            var3.append("event").append(' ').append(a<"ï">(var28, -2786414785268469196L, var1));
            if (a<"ï">(var28, -2784944829473891474L, var1) != null) {
               a<"U">(var3, a<"ï">(var28, -2784944829473891474L, var1), -2784456439487388495L, var1);
            }

            var3.append('\n');
         }
      }

      for (ti var15 : this.Ds) {
         var3.append("helper").append(' ').append(a<"ï">(var15, -2784507113819571108L, var1));
         a<"U">(var3, a<"ï">(var15, -2786091735214172301L, var1), -2784456439487388495L, var1);

         for (lR var29 : a<"ï">(var15, -2784284590720829700L, var1)) {
            a<"U">(var3, var29, -2784456439487388495L, var1);
         }

         var3.append('\n');
      }

      return var3.toString();
   }

   private static void Y(StringBuilder var0, lR var1) {
      var0.append(' ').append(var1);
   }

   static {
      a();
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 6;
         case 1 -> 47;
         case 2 -> 25;
         case 3 -> 43;
         case 4 -> 50;
         case 5 -> 0;
         case 6 -> 44;
         case 7 -> 41;
         case 8 -> 35;
         case 9 -> 42;
         case 10 -> 37;
         case 11 -> 9;
         case 12 -> 34;
         case 13 -> 1;
         case 14 -> 21;
         case 15 -> 22;
         case 16 -> 54;
         case 17 -> 49;
         case 18 -> 20;
         case 19 -> 10;
         case 20 -> 16;
         case 21 -> 56;
         case 22 -> 46;
         case 23 -> 38;
         case 24 -> 52;
         case 25 -> 62;
         case 26 -> 19;
         case 27 -> 13;
         case 28 -> 26;
         case 29 -> 4;
         case 30 -> 31;
         case 31 -> 30;
         case 32 -> 24;
         case 33 -> 32;
         case 34 -> 8;
         case 35 -> 14;
         case 36 -> 23;
         case 37 -> 7;
         case 38 -> 33;
         case 39 -> 63;
         case 40 -> 17;
         case 41 -> 11;
         case 42 -> 2;
         case 43 -> 36;
         case 44 -> 18;
         case 45 -> 55;
         case 46 -> 51;
         case 47 -> 3;
         case 48 -> 61;
         case 49 -> 5;
         case 50 -> 58;
         case 51 -> 39;
         case 52 -> 12;
         case 53 -> 29;
         case 54 -> 53;
         case 55 -> 48;
         case 56 -> 28;
         case 57 -> 40;
         case 58 -> 57;
         case 59 -> 45;
         case 60 -> 27;
         case 61 -> 59;
         case 62 -> 60;
         default -> 15;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "@\u0013V.";
      c[1] = "iIGGz|bFV\b\u0007dqA_A";
      c[2] = "q\u0002>0";
      c[3] = "X\u001f6\u0002Q$-?=\r@kL16\u0006D18";
      c[4] = "/A\u0016!F&Za\u001d.Wi;o\u0016%S3O";
      c[5] = "q\u0018\u0004)";
      c[6] = "b['9)?\u0017{,68pvu'=<*\u0002";
      c[7] = "`\u00123e";
      c[8] = "C\u0003}w";
      c[9] = "9})z";
      c[10] = "m\u000b33sS\u0018+8<b\u001cy%37fF\r";
      c[11] = "*D\u0007\u000fE\u00014L\u001d@'\u001d3Q";
      c[12] = "N0[\u0016";
      c[13] = "U6I\r";
      c[14] = "g[\u0001&\u001a";
      c[15] = "\u0011\u0011=\u0015";
      c[16] = ")vPb";
      c[17] = "\u0015U(>";
      c[18] = "]\bdS";
      c[19] = "K\u0000\u0006FF\u0014@\u000f\u0017\t;\fS\b\u001e@*\rH\r\u0014B\u001a";
      c[20] = void.class;
      d[20] = "java/lang/Void";
      c[21] = "\u001fYvY";
      c[22] = "1\u0003I\u0000";
      c[23] = boolean.class;
      d[23] = "java/lang/Boolean";
      c[24] = "Q:\u001e\u001a";
      c[25] = "%S2x\u0006n.\\#7g`%W'm";
      c[26] = "\f\u001ct\u007f\u0018!R[\"h&4sbsp@5L\u001fu8\u001c.<";
      c[27] = " X@&\u0018] ZJ,)iha\u001a \u0017Ds\u001cA0\u0010C\u0011";
      c[28] = "m j/A\u001a\"(n?%\u0013&X`*BM5\"3=D\u001f\\";
      c[29] = "K\u0000Iof\u000fL\u0006Tz\u00071r[\u0005al\n\u0015\u0004\bt\u007fcK\u000e\u0006ne\u001e\u0010\u001e\u0001i\u0007";
      c[30] = "acN&x 15\n\"\u0003R[\u0005\u001c'd b\u007fO0br\u000b";
      c[31] = "wv\u001cWe(zt\u0005\u0013YQ\u0018\u0018@\u0001gj(e\u001b\u0011`mJ";
      c[32] = "zi\tK<k!|\bO[IA'\u0004\u00040l&x\t\u0011#\u0005.w\b\u00181h?s\\v";
      c[33] = "%(GU\u000e\u0007~u\\\u0012p\u0018r\u0017\u0000Y\u0016\f>j\u0006\u0011J\u0017N";
      c[34] = "\u0013&)~UKH{29+i\u0005\u0019hi\u0015M\u001ad3y\u0012Jx";
      c[35] = "\u0015P\u0017qWuZX\u0013a3Cz(M`\rgFU\u0016p\n`$";
      c[36] = "K<Q[78\u001bj\u0015_LBdZSNr}C'\b^uz!";
      c[37] = "r!V\u0001X\u00134>ICa\u0019L~\u001bO\n\u001a+!\u0016Z\u0019ss0@M\u0011\u000eux\u001cVa";
      c[38] = "Ia\u0000libH%\u0007p\u0017Ge\u001fGx)d@b\u001ch.c\"";
      c[39] = "'cC(,S6g\u0017F\u0017>$p\r?wTtpO}FW6kJ/<\u0004!m\u0018F+_:1\u0013&vUrbr";
      c[40] = "|\u0003k$)X#Bj&\u0018gT9~5\u007f\u0004{C-\"yV\u0012";
      c[41] = "'-m_p\u001cq>=\u000b\u0002=+Bc\u001ed\u00069?eV8\u001dI";
      c[42] = "\nz<a1NEr8qUnA\u00020%:\u001cUh<x3X;";
      c[43] = "/j\u000f\u001b4p>n[u\u000e\u001dyo\u0000\b<`\"\u007f\u0007\u000f^";
      c[44] = "D@^/u\u0015\u001f\u001dEh\u000b\nE\u007f\u0019#m\u001e_\u0002\u001fk1\u0005/";
      c[45] = "\u0001UO*\u001fq\bZ\fl/\u001d\u0015(Mx\u00117\fU\u0016h\u00160n";
      c[46] = "e-jYTIe/`SeWd\u0014`K\u0002\u0015=n3\\\u0004GT";
      c[47] = "\u001e728HvAv3:yt;\rw=Go\u0012p,-@hp";
      c[48] = "-(N\u007f\u0019z$'\r9)\u0016\u0004UL-\u0017< (\u0017=\u0010;B";
      c[49] = "QS\u0015U_dP\u0017\u0012I!fC-\u0002UF'SWQB@u:";
      c[50] = "I(.J\u0011O\u0012u5\roPX\u0017iF\tDRjo\u000eU_\"";
      c[51] = "D4*cww\u001f`i&M\\yh{$0s\u00043k#7\u0011@;/g/l\u001b+(`M";
      c[52] = "z\fp+]\u0014w\u000eioak\u0005b*f\u0007[7\u001f,.[@G";
      c[53] = "\u0005\u0015^\u000e ;S\u0006\u000eZR\u00011zVTl,\t\u0007\rDk+k";
      c[54] = "8bp\u0000>P5`iD\u0002/N\f*Md\u001fuq,\u00058\u0004\u0005";
      c[55] = "!X\u0011VHs\u007f\u001fGAvYo&\u0010BHjs[KROm\u0011";
      c[56] = "E7\u0018he=\u0013$H<\u0017\u001c\u0015X\u0016)q'[%\u0010a-<+";
      c[57] = "-\u000e5V8*}XqRCq8h1X%b7\u00157\u0010yyG";
      c[58] = "`k;D\u000f!gm&Qn&Y0wJ\u0005$>oz_\u0016M`etE\f0;usBn";
      c[59] = "1PFLn\u00060\u0014AP\u0010!\u0000.W\r\u007f@4D[Pv\u0004Z";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, ww.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1781478070710330L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1781478070710330L, 0L);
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
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1781478070710330L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 245 && var8 != 199 && var8 != 224 && var8 != 196) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 239) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'U') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 245) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 199) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 224) {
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
         throw new RuntimeException("a/ww" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
