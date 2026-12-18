package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class gm extends gT<gm> {
   private float I;
   private float o;
   private float Y;
   private float z;
   private G4 B;
   private double t;
   private double s;
   private @Nullable RA H;
   private static final long a = odd.QP(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final Object[] c = new Object[33];
   private static final String[] d = new String[33];

   public gm() {
      long var1 = a ^ 29319932922878L;
      super();
      this.B = c<"D">(7662462876062444749L, var1);
      this.s = 1.5;
   }

   public static gm o() {
      return new gm();
   }

   public static gm a(CN7 var0) {
      long var1 = a ^ 44416812071688L;
      Objects.requireNonNull(var0, null);
      return c<"u">(
         c<"Â">(-7303914699811853128L, var1),
         c<"u">(var0, -7303780388378717667L, var1),
         c<"u">(var0, -7304537156470926786L, var1),
         c<"u">(var0, -7304434234458271536L, var1),
         c<"u">(var0, -7304362756978814985L, var1),
         -7304282222100225051L,
         var1
      );
   }

   public static gL G() {
      long var0 = a ^ 21969308870315L;
      long var2 = var0 ^ 78261962207445L;
      return c<"Â">(new Object[]{var2}, 5116607848805261330L, var0);
   }

   public gm g(float var1, float var2, float var3, float var4) {
      long var5 = a ^ 19511610999081L;
      c<"u">(this, 2346098668966478951L, var5);
      this.I = var1;
      this.o = var2;
      this.Y = var3;
      this.z = var4;
      this.B = c<"D">(2342296729272624666L, var5);
      this.t = 0.0;
      this.s = 1.5;
      this.H = null;
      return this;
   }

   public gm y(G4 var1) {
      this.B = Objects.requireNonNull(var1, null);
      return this;
   }

   public gm W(double var1) {
      long var3 = a ^ 77274223612177L;
      this.t = c<"Â">(null, var1, -5712373660229396342L, var3);
      return this;
   }

   public gm a(double var1) {
      long var3 = a ^ 123529055120407L;
      this.s = c<"Â">(null, var1, -8232680769471928948L, var3);
      return this;
   }

   public gm i(@Nullable RA var1) {
      this.H = var1;
      return this;
   }

   @Override
   protected TD p(p3 var1, CN7 var2) {
      long var3 = a ^ 102132884267819L;
      long var5 = var3 ^ 117033977888377L;
      Lr var10002 = c<"u">(this, var1, b, this.I, this.o, c<"u">(this, -4431173491999524304L, var3), -4430697595385814261L, var3);
      float var10003 = this.Y;
      float var10005 = this.z;
      G4 var10006 = this.B;
      double var10007 = this.t;
      double var10008 = this.s;
      Object[] var10011 = new Object[]{null, null, null, null, null, null, this.H};
      var10011[5] = var10008;
      var10011[4] = var10007;
      var10011[3] = var10006;
      var10011[2] = var10005;
      var10011[1] = var5;
      var10011[0] = var10003;
      return new e_(var10002, c<"Â">(var10011, -4431203444275084576L, var3));
   }

   static fI V(Object[] var0) {
      G4 var3 = (G4)var0[3];
      long var9 = (Long)var0[1];
      var9 = a ^ var9;
      return new fI(
         Math.max((Float)var0[0], 0.0F),
         Math.max((Float)var0[2], 0.0F),
         new G4(
            Math.max(c<"u">(var3, -2497507119616463040L, var9), 0.0),
            Math.max(c<"u">(var3, -2497323688208327052L, var9), 0.0),
            Math.max(c<"u">(var3, -2497622858135334589L, var9), 0.0),
            Math.max(c<"u">(var3, -2498304144297692349L, var9), 0.0)
         ),
         Math.max((Double)var0[4], 0.0),
         Math.max((Double)var0[5], 0.0),
         (RA)var0[6]
      );
   }

   static {
      a();
      long var0 = a ^ 31008459440736L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("\u009c§@¦l\u0094Vâ\u001cê\u0000%\u00ad\u0087\u008d<\u0002E#\u0094ëýE\u0082".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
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

   private static int i(long var0, long var2) {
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
         case 0 -> 47;
         case 1 -> 16;
         case 2 -> 46;
         case 3 -> 2;
         case 4 -> 7;
         case 5 -> 48;
         case 6 -> 21;
         case 7 -> 62;
         case 8 -> 3;
         case 9 -> 38;
         case 10 -> 20;
         case 11 -> 18;
         case 12 -> 19;
         case 13 -> 28;
         case 14 -> 57;
         case 15 -> 49;
         case 16 -> 58;
         case 17 -> 10;
         case 18 -> 42;
         case 19 -> 26;
         case 20 -> 55;
         case 21 -> 27;
         case 22 -> 32;
         case 23 -> 59;
         case 24 -> 17;
         case 25 -> 43;
         case 26 -> 5;
         case 27 -> 50;
         case 28 -> 12;
         case 29 -> 60;
         case 30 -> 61;
         case 31 -> 31;
         case 32 -> 6;
         case 33 -> 24;
         case 34 -> 34;
         case 35 -> 13;
         case 36 -> 8;
         case 37 -> 33;
         case 38 -> 44;
         case 39 -> 22;
         case 40 -> 11;
         case 41 -> 30;
         case 42 -> 15;
         case 43 -> 39;
         case 44 -> 41;
         case 45 -> 23;
         case 46 -> 36;
         case 47 -> 56;
         case 48 -> 53;
         case 49 -> 52;
         case 50 -> 45;
         case 51 -> 37;
         case 52 -> 51;
         case 53 -> 0;
         case 54 -> 9;
         case 55 -> 14;
         case 56 -> 29;
         case 57 -> 1;
         case 58 -> 4;
         case 59 -> 54;
         case 60 -> 35;
         case 61 -> 63;
         case 62 -> 25;
         default -> 40;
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
      c[0] = "HRu'";
      c[1] = "Hr0}\u0011";
      c[2] = float.class;
      d[2] = "java/lang/Float";
      c[3] = "m!A\u0011";
      c[4] = "}\u0004Mz\u0013`\b$Fu\u0002/i*M~\u0006u\u001d";
      c[5] = "\u00033<#";
      c[6] = "\f\u0005rA";
      c[7] = "MX\u0000\u0007+NFW\u0011HVVUP\u0018\u0001";
      c[8] = "5Mm{";
      c[9] = "uJ\u0018!";
      c[10] = "]o\u001a#%k(O\u0011,4$IA\u001a'0~=";
      c[11] = "\u0011XX\r";
      c[12] = double.class;
      d[12] = "java/lang/Double";
      c[13] = void.class;
      d[13] = "java/lang/Void";
      c[14] = "3iy\b";
      c[15] = "[MD`-\u0011PBU/L\u001f[IQu";
      c[16] = "9~}\u0019\u0000]1&gb\u001e:g.c\u0012\u0017]==p\u0003f";
      c[17] = "dIO_+El\u0011U$\u0013\"?\u0016[\u001d?\u001c|\u0013X\u001eM\u0019b\u0000[X\"Sl\u0002\u0007$";
      c[18] = "g\u000bX6n\u0003+S@\"\n\u001c\u001c0\u001a.r\u0013gAI&:\fW";
      c[19] = "\\\"Rx~7\t=Ym\u0007\rbgRy>\"\\$Wz=P\\\"Rx~7\t=Ym\u0007";
      c[20] = "d\"=\u0019R\u0014(z%\r6\u000b=\u0019\u007f\u0001N\u0004dh,\t\u0006\u001bT";
      c[21] = "\u00027_i[\b\noE\u0012Zo\u00027_i[\b\noE\u0012";
      c[22] = "Sq{a\u0015a\u001f)cuq~!J9y\tqS;jqAnc";
      c[23] = "f\u0007(e\u007fU$F.?\u0000D_\u0002.)f\u0004\"\u0004lhf:";
      c[24] = "\u000b.bKB\u001bGvz_&\u0004_\u0015 S^\u000b\u000bds[\u0016\u0014;";
      c[25] = "gZ%9\u007f3o\u0002?BfT?\u001b-si6r\u00040=\u0019i;^)r}ez\u001f?B#m~\u0007k?%/?\u0007Ux )e_(~bheao)w$r\u00065:d5\u0003_n#ee|]k{{T";
      c[26] = "u0\u000fNnj9h\u0017Z\nZE;FAw~5w\u001eYc";
      c[27] = "\u001a%P?'NJ$\u000e G@+g\n|;\fOkK=-<\u001b?J#wMH7\u0002<G\fN\"Rs6_FjMC";
      c[28] = "\u000b)'O\u0014\rIh!\u0015k\u00062,!\u0003\r\\O*cB\rb";
      c[29] = "(\u0001\u0005]/]j@\u0003\u0007PY\u0011\u0004\u0003\u00116\fl\u0002AP62";
      c[30] = "\u00172z\u0015l%Us|O\u0013,.7|YutS1>\u0018uJ";
      c[31] = "<TP\u001f;I4\fJd2.bV]\u0002cSd\u0014\u001c\u0002]\u0014a\u0012FZ \u0012#SFdg\u0017%\t\u001e\u0019aUd\t ^dS>Q]X&\u0012>oD_-U>\bL\u00077.";
      c[32] = "\u0015T\u001a\u000fMU\u001d\f\u0000tR2@\bS\u0004SU\u001e\u0011\u0012I+";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, gm.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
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
            var12 = j(1088497855481995L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(1088497855481995L, 0L);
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
            var23 = j(1088497855481995L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'H' && var8 != 203 && var8 != 'D' && var8 != 'b') {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'u') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 194) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'H') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 203) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'D') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/gm" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
