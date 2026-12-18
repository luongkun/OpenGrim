package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import org.jspecify.annotations.Nullable;

public record yG(double jL, double j8, double jw, double jC, lx wf, G4 _w, double j4, double jY, @Nullable RA _z) {
   private static final long a = odd.lR(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[26];
   private static final String[] c = new String[26];

   public yG(double var1, double var3, double var5, double var7, lx var9, G4 var10, double var11, double var13) {
      this(var1, var3, var5, var7, var9, var10, var11, var13, null);
   }

   public yG q(double var1) {
      long var3 = a ^ 7649380205806L;
      double var5 = Math.max(this.jw + var1 * 2.0, 0.0);
      double var7 = Math.max(this.jC + var1 * 2.0, 0.0);
      G4 var9 = a<"È">(
         new G4(
            Math.max(a<"È">(this._w, -1768583852401718031L, var3) + var1, 0.0),
            Math.max(a<"È">(this._w, -1768843662426142702L, var3) + var1, 0.0),
            Math.max(a<"È">(this._w, -1768480483864704054L, var3) + var1, 0.0),
            Math.max(a<"È">(this._w, -1769239319090493720L, var3) + var1, 0.0)
         ),
         var5,
         var7,
         -1768902932906948430L,
         var3
      );
      return new yG(
         this.jL - var1,
         this.j8 - var1,
         var5,
         var7,
         this.wf,
         var9,
         this.j4,
         this.jY,
         this._z == null ? null : a<"È">(this._z, var1, -1769171096870195886L, var3)
      );
   }

   public yG n(double var1, double var3) {
      return new yG(this.jL + var1, this.j8 + var3, this.jw, this.jC, this.wf, this._w, this.j4, this.jY, this._z);
   }

   public double jz() {
      long var1 = a ^ 6298364639429L;
      return this._z == null
         ? 0.0
         : a<"u">(this.jL, this.jw, a<"È">(this._z, -7252991222565771389L, var1), a<"È">(this._z, -7251381801119618177L, var1), -7252518897255244709L, var1);
   }

   public double jn() {
      long var1 = a ^ 82981098814041L;
      return this._z == null
         ? 0.0
         : a<"u">(this.j8, this.jC, a<"È">(this._z, 1856973327049504242L, var1), a<"È">(this._z, 1856094141732063832L, var1), 1857082560805904071L, var1);
   }

   public double jb() {
      long var1 = a ^ 23385131974901L;
      return this._z == null
         ? this.jw
         : a<"u">(this.jw, a<"È">(this, -2058173235774862361L, var1), a<"È">(this._z, -2058714209910451377L, var1), -2058438621512862454L, var1);
   }

   public double j() {
      long var1 = a ^ 74696185680382L;
      return this._z == null
         ? this.jC
         : a<"u">(this.jC, a<"È">(this, -980889767527666119L, var1), a<"È">(this._z, -980338454180634113L, var1), -980198872470592511L, var1);
   }

   public double s() {
      long var1 = a ^ 10061095510885L;
      return a<"u">(this.jL, this.jw, a<"È">(this, -4541306868113292083L, var1), -4541233799187837973L, var1);
   }

   public double jI() {
      long var1 = a ^ 87761056006145L;
      return a<"u">(this.j8, this.jC, a<"È">(this, 7177371014955587931L, var1), 7178189271931480207L, var1);
   }

   public static double l(double var0, double var2, double var4, double var6) {
      return var4 + var6 * 0.5 - (var0 + var2 * 0.5);
   }

   public static double Y(double var0, double var2, double var4) {
      return Math.max(var0, Math.abs(var2) * 2.0 + var4);
   }

   public static double S(double var0, double var2, double var4) {
      return var0 + (var2 - var4) * 0.5;
   }

   public double j7() {
      long var1 = a ^ 54915451660456L;
      return a<"u">(this._w, this.jY, -3804929564068462646L, var1);
   }

   public double t() {
      long var1 = a ^ 10833671794310L;
      return a<"È">(this.wf, this.j4, 5556805793908151127L, var1);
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
         case 0 -> 43;
         case 1 -> 50;
         case 2 -> 17;
         case 3 -> 19;
         case 4 -> 63;
         case 5 -> 5;
         case 6 -> 34;
         case 7 -> 58;
         case 8 -> 52;
         case 9 -> 27;
         case 10 -> 29;
         case 11 -> 32;
         case 12 -> 41;
         case 13 -> 2;
         case 14 -> 33;
         case 15 -> 23;
         case 16 -> 51;
         case 17 -> 18;
         case 18 -> 46;
         case 19 -> 44;
         case 20 -> 57;
         case 21 -> 47;
         case 22 -> 53;
         case 23 -> 61;
         case 24 -> 37;
         case 25 -> 31;
         case 26 -> 1;
         case 27 -> 28;
         case 28 -> 0;
         case 29 -> 8;
         case 30 -> 9;
         case 31 -> 62;
         case 32 -> 21;
         case 33 -> 16;
         case 34 -> 48;
         case 35 -> 35;
         case 36 -> 3;
         case 37 -> 20;
         case 38 -> 15;
         case 39 -> 4;
         case 40 -> 22;
         case 41 -> 24;
         case 42 -> 45;
         case 43 -> 13;
         case 44 -> 30;
         case 45 -> 26;
         case 46 -> 38;
         case 47 -> 10;
         case 48 -> 54;
         case 49 -> 14;
         case 50 -> 6;
         case 51 -> 59;
         case 52 -> 25;
         case 53 -> 56;
         case 54 -> 55;
         case 55 -> 7;
         case 56 -> 42;
         case 57 -> 36;
         case 58 -> 12;
         case 59 -> 39;
         case 60 -> 11;
         case 61 -> 49;
         case 62 -> 60;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "'k\u0012$";
      b[1] = double.class;
      c[1] = "java/lang/Double";
      b[2] = "\u001f/)k";
      b[3] = "fR\u0013\f";
      b[4] = "0^#3";
      b[5] = "\t\u000f@p";
      b[6] = "\\,Pv:LW#A9[B\\(Ec";
      b[7] = "h\nGiNRh\u0015\\S{\u0017UI\u0004l\u001c\u0001o\fM,Ao";
      b[8] = ")3lm'\u0018\u007f6o?@K^\u000b-o\u007f\u0014{1h&?I\u0015";
      b[9] = "PG2\fu%PX)6@im\u0004q\t'vWA8Iz\u0018";
      b[10] = "e^: ^B1Y41.Z_\rlu\u001eTeH%5C:f\u000fhz@\u0000#F('.";
      b[11] = "*kS}\bSv-\u00159sl\u0013/P|CS)j\u0019<\u001e=*-Ts\u001d\u0007od\u0014.s\u0004()[-IAai\u0006CJ\u0006,&\u0005y\u000fOl{k";
      b[12] = "r\u001aob+\u0007&\u001fq{P\u001bI\u001c+bi\u0005uJ.a;bp\u001b,*>X5RlwP[r\u001f#tj\u001e;_~\u001a";
      b[13] = "o\u0018{^Dc3^=\u001a?oV\\x_\u000fcl\u00191\u001fR\r";
      b[14] = "u-hIEm#(k\u001b\"> \u0015)K\u001da'/l\u0002]<I";
      b[15] = "E?5\u0018^\u0001\u0019ys\\%\r\u000eB4\u001d\u001a_\u0012xqTZ\u0002|";
      b[16] = "h\u0014|s/\u001eh\u000bgI\u001a\u001eUW?v}Mo\u0012v6 #";
      b[17] = "\u001e{o\u0012\\3B=)V'?A\u0006n\u0017\u0018mI<+^X0'";
      b[18] = "Eg\u001as@!\u0013b\u0019!'XyfYu\u0017sC#\u00105J\u001d@d]zI'\u0005-\u001d''!A'[-\u001bwD$\tJ";
      b[19] = "iO\u0003\u000b8j?J\u0000Y_9\u0017wB\t`f;M\u0007@ ;U";
      b[20] = "F6B%9\u0018F)Y\u001f\f~{u\u0001 kKA0H`6%";
      b[21] = "o>*\"T#9;)p3p7\u0006k \f/=<.iLrS";
      b[22] = "&JJ|\u0010>&UQF.\u0003\"\u000b\rv\u001c9gBM+r>aH\b$O>~S2";
      b[23] = "\t;r9p\u001aU}4}\u000b\u00100\u007fq8;\u001a\n:8xft\t}u7eNL45j\u000bM\u000byzi1\bB9'\u00072O\u000fv$=w\u0006O+J>0K\u0000(p{y\u000b]F";
      b[24] = "]S\u001cupJ\u0001\u0015Z1\u000bF\u000e.\u001dp4\u0014\n\u0014X9tId";
      b[25] = "B:KI\u0014\u000e\u001e|\r\ro;{~HH_\u000eA;\u0001\b\u0002`B|LG\u0001Z\u00075\f\u001aoY@xC\u0019U\u001c\t8\u001ewV[Dw\u001dM\u0013\u0012\u0004*s";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, yG.class.getClassLoader());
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
            var12 = b(482163632658234L, 0L);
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
            var23 = b(482163632658234L, 0L);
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
            var23 = b(482163632658234L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 165 && var8 != 'b' && var8 != 196 && var8 != 228) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 200) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'u') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 165) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'b') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 196) {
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
         throw new RuntimeException("a/yG" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
