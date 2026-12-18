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
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;

public abstract class gT<B extends gT<B>> extends gR {
   private static final VM P;
   private final List<LG> C = new ArrayList<>(1);
   private final List<KT> J = new ArrayList<>(1);
   private VM y;
   private static final long h = odd.RP(MethodHandles.lookup().lookupClass());
   private static final Object[] m = new Object[19];
   private static final String[] L = new String[19];

   public gT() {
      this.y = P;
   }

   protected final VM L() {
      return this.y;
   }

   protected final void q() {
      this.y = P;
      this.C.clear();
      this.J.clear();
   }

   public final B C(VM var1) {
      long var2 = h ^ 113542789962670L;
      this.y = Objects.requireNonNull(var1, null);
      return (B)b<"t">(this, new Object[0], -5008123366131174141L, var2);
   }

   public final B I(LG var1) {
      long var2 = h ^ 29788057684258L;
      this.C.clear();
      this.C.add(Objects.requireNonNull(var1, null));
      return (B)b<"t">(this, new Object[0], -1660722125794990193L, var2);
   }

   public final B O(LG... var1) {
      long var2 = h ^ 20791874063318L;
      this.C.clear();
      Collections.addAll(this.C, var1);
      return (B)b<"t">(this, new Object[0], -6194727701840403077L, var2);
   }

   public final B a(KT var1) {
      long var2 = h ^ 68721345254640L;
      this.J.clear();
      this.J.add(Objects.requireNonNull(var1, null));
      return (B)b<"t">(this, new Object[0], 8440251002323221085L, var2);
   }

   public final B R(KT... var1) {
      long var2 = h ^ 12548755369384L;
      this.J.clear();
      Collections.addAll(this.J, var1);
      return (B)b<"t">(this, new Object[0], 899029394869732101L, var2);
   }

   public final void k(p3 var1) {
      long var2 = h ^ 62379378780589L;
      long var4 = var2 ^ 131135956323121L;
      b<"t">(this, var1, b<"t">(this, new Object[]{var1, null, var4}, -8612225749345748190L, var2), -8611942659062719171L, var2);
   }

   protected final oI p() {
      long var1 = h ^ 8160852658830L;
      return b<"t">(this, this.y, 7735134667597552097L, var1);
   }

   protected final oI k(VM var1) {
      long var2 = h ^ 128910633442957L;
      return b<"Ñ">(var1, this.C, this.J, -4658059902151139874L, var2);
   }

   private gT G(Object[] var1) {
      return this;
   }

   static {
      long var0 = h ^ 20703535644405L;
      c();
      P = b<"Ñ">(b<"û">(2244045383167976294L, var0), 2244095735933616126L, var0);
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (L[var4] != null) {
         return var4;
      }

      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 8;
         case 1 -> 5;
         case 2 -> 12;
         case 3 -> 53;
         case 4 -> 4;
         case 5 -> 50;
         case 6 -> 37;
         case 7 -> 6;
         case 8 -> 22;
         case 9 -> 41;
         case 10 -> 47;
         case 11 -> 59;
         case 12 -> 55;
         case 13 -> 56;
         case 14 -> 2;
         case 15 -> 44;
         case 16 -> 54;
         case 17 -> 3;
         case 18 -> 29;
         case 19 -> 40;
         case 20 -> 46;
         case 21 -> 10;
         case 22 -> 14;
         case 23 -> 26;
         case 24 -> 15;
         case 25 -> 25;
         case 26 -> 33;
         case 27 -> 20;
         case 28 -> 31;
         case 29 -> 36;
         case 30 -> 51;
         case 31 -> 13;
         case 32 -> 45;
         case 33 -> 43;
         case 34 -> 48;
         case 35 -> 24;
         case 36 -> 42;
         case 37 -> 1;
         case 38 -> 57;
         case 39 -> 11;
         case 40 -> 28;
         case 41 -> 35;
         case 42 -> 27;
         case 43 -> 16;
         case 44 -> 0;
         case 45 -> 7;
         case 46 -> 23;
         case 47 -> 30;
         case 48 -> 17;
         case 49 -> 38;
         case 50 -> 49;
         case 51 -> 52;
         case 52 -> 58;
         case 53 -> 62;
         case 54 -> 63;
         case 55 -> 32;
         case 56 -> 39;
         case 57 -> 19;
         case 58 -> 18;
         case 59 -> 34;
         case 60 -> 9;
         case 61 -> 61;
         case 62 -> 21;
         default -> 60;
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

      L[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      m[0] = "\u001eb0\\";
      m[1] = "\u00124yT";
      m[2] = "\u001cQ,M";
      m[3] = void.class;
      L[3] = "java/lang/Void";
      m[4] = "7EBpxnBeI\u007fi!#kBtm{W";
      m[5] = "1\u0010SH";
      m[6] = "7rU+";
      m[7] = "pYaj\u0007,\u0005yje\u0016cdwan\u00129\u0010";
      m[8] = "P\u0018\u0016Q";
      m[9] = "8L\u0019M";
      m[10] = "\u007fr\u0014Wu'az\u000e\u0018\u0017;fg";
      m[11] = "(\u0002yI[P#\rh\u0006:^(\u0006l\\";
      m[12] = "E\u001aS\r\u0014^E\u0016\u00063U5WYV\f\u0011\u000fU\u0016C3\u0014LJ\u001aSTO\fO\u00128\tCH\u0011QWCHDUh";
      m[13] = "a\u0017T6f\u001a8K\u0007=W|_\u0019^u.\u0011e@\u0002&%";
      m[14] = "\u0001\u007fenP1Ku{&2%:12%Kk\u0000hnv@Z\u0001\u007fenP1Ku{&2";
      m[15] = ":]b\u001a$\u0015:Q7$R~nM8\u001f'\u00001\u0013v\u0015\u001d\u0017!D7\u001dv\u0017-\u0011\t";
      m[16] = "r\u001c\u0011CP;r\u0010D}\u0002P&\fKFS.yR\u0005Liib\b\b\u0016\u000e2\"\r\u0000}";
      m[17] = "i\"@\u001dn:l(\u001e\u0011\u0015\u0001Ws\u000e\u0018d3<9\u0004\u0006,Qh!\u001f\u0014xk0x\u0019\u0012\u0015n>)\u0015\u0012/6g/\u0013\u007f);04\u0007O|i1/~";
      m[18] = ",u$HoU,yqv5>~w(\u00074U4}6OV\u0002/`3\u000ffW}a(v";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = m[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(L[var4], false, gT.class.getClassLoader());
            m[var4] = var5;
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
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = L[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            m[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  m[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(825872117566430L, 0L);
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
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = L[var4];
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
            m[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(825872117566430L, 0L);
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
                  m[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(825872117566430L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 228 && var8 != 248 && var8 != 251 && var8 != 213) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)m[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 't') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 209) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)m[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 228) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 248) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 251) {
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
         throw new RuntimeException("a/gT" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
