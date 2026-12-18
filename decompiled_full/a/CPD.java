package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.AbstractMap.SimpleImmutableEntry;

public record CPD(ls yF, od uc, List<TD> fQ) {
   private static final long a = odd.WR(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[23];
   private static final String[] c = new String[23];

   public CPD(ls yF, od uc, List<TD> fQ) {
      long var4 = a ^ 41300397722425L;
      super();
      Objects.requireNonNull(yF, null);
      Objects.requireNonNull(uc, null);
      fQ = a<"a">(null, fQ, 7031082930301381803L, var4);
      HashMap var6 = new HashMap();
      ArrayList var7 = new ArrayList();

      for (TD var9 : fQ) {
         a<"a">(var9, var6, var7, 7031360231874315910L, var4);
      }

      for (int var11 = 0; var11 < var7.size(); var11++) {
         AW var12 = (AW)var7.get(var11);
         if (!var6.containsKey(a<"¢">(var12, 7031107204432951034L, var4))) {
            a<"¢">(var12, 7031107204432951034L, var4);
            throw new IllegalArgumentException((String)null);
         }
      }

      if (!var7.isEmpty()) {
         a<"a">(var6, 7031726996377253193L, var4);
      }

      this.yF = yF;
      this.uc = uc;
      this.fQ = fQ;
   }

   private static void A(TD var0, Map<String, TD> var1, List<AW> var2) {
      long var3 = a ^ 106558546170613L;
      String var5 = a<"¢">(a<"¢">(var0, -5161263272752345238L, var3), -5163015363343817416L, var3);
      if (var1.putIfAbsent(var5, var0) != null) {
         Object var10002 = null;
         throw new IllegalArgumentException((String)null);
      }

      if (a<"¢">(a<"¢">(a<"¢">(var0, -5161263272752345238L, var3), -5163036307483073848L, var3), -5163299493700136710L, var3) instanceof AW var6) {
         var2.add(var6);
      }

      List var8 = a<"¢">(var0, -5163101967721014891L, var3);

      for (int var9 = 0; var9 < var8.size(); var9++) {
         a<"a">((TD)var8.get(var9), var1, var2, -5163326921723961526L, var3);
      }
   }

   private static void H(Map<String, TD> var0) {
      long var1 = a ^ 36507696569021L;
      HashSet var3 = new HashSet();
      HashSet var4 = new HashSet();

      for (String var6 : var0.keySet()) {
         a<"a">(var6, var0, var3, var4, 8075228578254266477L, var1);
      }
   }

   private static void O(String var0, Map<String, TD> var1, Set<String> var2, Set<String> var3) {
      long var4 = a ^ 77930500243572L;
      if (!var2.contains(var0)) {
         if (!var3.add(var0)) {
            Object var10002 = null;
            throw new IllegalArgumentException((String)null);
         }

         TD var6 = (TD)var1.get(var0);

         for (TD var8 : a<"¢">(var6, -6135631025547752684L, var4)) {
            a<"a">(a<"¢">(a<"¢">(var8, -6134284855970521621L, var4), -6136032535596763207L, var4), var1, var2, var3, -6135698955152098652L, var4);
         }

         if (a<"¢">(a<"¢">(a<"¢">(var6, -6134284855970521621L, var4), -6136132640278515639L, var4), -6135766927285517701L, var4) instanceof AW var9) {
            a<"a">(a<"¢">(var9, -6134217498990756425L, var4), var1, var2, var3, -6135698955152098652L, var4);
         }

         var3.remove(var0);
         var2.add(var0);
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
         case 0 -> 47;
         case 1 -> 37;
         case 2 -> 5;
         case 3 -> 9;
         case 4 -> 6;
         case 5 -> 45;
         case 6 -> 38;
         case 7 -> 36;
         case 8 -> 21;
         case 9 -> 39;
         case 10 -> 14;
         case 11 -> 2;
         case 12 -> 46;
         case 13 -> 29;
         case 14 -> 42;
         case 15 -> 53;
         case 16 -> 59;
         case 17 -> 62;
         case 18 -> 17;
         case 19 -> 23;
         case 20 -> 58;
         case 21 -> 15;
         case 22 -> 54;
         case 23 -> 33;
         case 24 -> 51;
         case 25 -> 55;
         case 26 -> 61;
         case 27 -> 41;
         case 28 -> 4;
         case 29 -> 22;
         case 30 -> 48;
         case 31 -> 11;
         case 32 -> 52;
         case 33 -> 16;
         case 34 -> 28;
         case 35 -> 20;
         case 36 -> 40;
         case 37 -> 43;
         case 38 -> 7;
         case 39 -> 57;
         case 40 -> 0;
         case 41 -> 30;
         case 42 -> 19;
         case 43 -> 31;
         case 44 -> 3;
         case 45 -> 32;
         case 46 -> 25;
         case 47 -> 18;
         case 48 -> 24;
         case 49 -> 35;
         case 50 -> 27;
         case 51 -> 8;
         case 52 -> 12;
         case 53 -> 49;
         case 54 -> 60;
         case 55 -> 34;
         case 56 -> 50;
         case 57 -> 26;
         case 58 -> 44;
         case 59 -> 56;
         case 60 -> 10;
         case 61 -> 1;
         case 62 -> 13;
         default -> 63;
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
      b[0] = "\nJ6Z";
      b[1] = "|7+/";
      b[2] = "1 \u0019\u00188";
      b[3] = "\u0013\u0014ao";
      b[4] = "pCU\u001a1'nKOUR3j";
      b[5] = "[r7G?.Ez-\b]2Bg";
      b[6] = void.class;
      c[6] = "java/lang/Void";
      b[7] = "v\u0015c3";
      b[8] = "ses@5Dxjb\u000fH\\kmkF";
      b[9] = "B'N\u001d";
      b[10] = "^HV)";
      b[11] = "\txXt]>\u0017pB; .\u0017";
      b[12] = "m`Dj5\u001cfoU%T\u0012mdQ\u007f";
      b[13] = "=\b\"\u0016(MbSu\u0014U3\u0003\u0007}\u0010'\u001ddU8I4v8H5V2\u001c<\u0006'\u0014UMrH:O?I<Zx(";
      b[14] = "Bq\u0015Xy7\ru\u0019T\u0016\u001f\u0019\u0015W\u0001. \u0016r\u0005Dw3}";
      b[15] = "\u0017Ov%>lS\u0010's^nW\u00162u$jL\u001c1\u0018bgF@%~0z\u0015\tJ";
      b[16] = "x\u0001Q\u001dAy+\u0002+Ig\tb\u0007\u0013@Obj^H'";
      b[17] = ")\u000b\u0017\u0007B\u000fr\u0015EZ-,\u0010ND\u0007\u0010\u0005j\n\u001bVFe*\u000f\u001d\u0005\u0010\u0017u\u0017JK-^a\u0005\u0004\\GZ/\u0017F;\u0011[)\u0014\u0005BW_p\u000ez";
      b[18] = "+'I3BBox\u0018e\"]\u0011\"\u0004\u007f\\_{&Jm\u001e8";
      b[19] = "]i/ft\u000e\u0006w};\u001b#d({bi\u000f\u0003z>;zd^m%d&\u0016\u0001ur*\u001bTUu$e~\b\u0003n!Z+U\u0007p}?w\u0003\u001cuBf%]\u0004i; !\u0004\u001e\u0016";
      b[20] = "\\\u0013(eR1\u000e\u000e{,==\u001cb}m\u0005%\u000b\u0005/(\\6`";
      b[21] = "\u0001iY^x\u0010St\n\u0017\u0017+`\u0018X\u0000mLXh\u000b\u0003\u0017";
      b[22] = "!v\u0012\u0006A4zh@[.\u001e\u00183\u0004]\u0010cjl\u001c\n^^$7FZQ'b3\u001f@.";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, CPD.class.getClassLoader());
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
            var12 = b(912471924680741L, 0L);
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
            var23 = b(912471924680741L, 0L);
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
            var23 = b(912471924680741L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 207 && var8 != 'k' && var8 != 229 && var8 != 221) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 162) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'a') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 207) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'k') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 229) {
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
         throw new RuntimeException("a/CPD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
