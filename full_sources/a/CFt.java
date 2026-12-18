package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Set;
import java.util.AbstractMap.SimpleImmutableEntry;

public class CFt {
   private final Map<String, Ce> S;
   private final Set<String> T;
   private static String[] P;
   private static final long a = odd.jR(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[21];
   private static final String[] c = new String[21];

   CFt(Map<String, Ce> var1, Set<String> var2) {
      this.S = var1;
      this.T = var2;
   }

   public static CFt N(CPD var0) {
      long var1 = a ^ 13187263733135L;
      long var3 = var1 ^ 115800148819844L;
      return a<"m">(a<"ú">(new Object[]{var3, var0}, -7098576250601509970L, var1), new Object[0], -7098608812583451422L, var1);
   }

   public TD c(String var1) {
      long var2 = a ^ 107515048897046L;
      long var4 = var2 ^ 128121528877998L;
      return a<"m">(a<"m">(this, new Object[]{var1, var4}, 3090154706139499554L, var2), 3090262170375001398L, var2);
   }

   public Gz U(String var1) {
      long var2 = a ^ 54128306728582L;
      long var4 = var2 ^ 40084527449918L;
      return a<"m">(a<"m">(this, new Object[]{var1, var4}, -5876564575960119118L, var2), -5876402947667630269L, var2);
   }

   public boolean z(String var1) {
      return this.T.contains(var1);
   }

   private Ce Z(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 3
      // 0b: pop
      // 0c: getstatic a/CFt.a J
      // 0f: lload 3
      // 10: lxor
      // 11: lstore 3
      // 12: ldc2_w -6216037737281126713
      // 15: lload 3
      // 16: invokedynamic ú (JJ)[Ljava/lang/String; bsm=a/CFt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: getfield a/CFt.S Ljava/util/Map;
      // 1f: aload 1
      // 20: bipush 0
      // 21: aaload
      // 22: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 27: checkcast a/Ce
      // 2a: astore 6
      // 2c: astore 5
      // 2e: aload 6
      // 30: aload 5
      // 32: ifnull 5c
      // 35: ifnonnull 5a
      // 38: goto 45
      // 3b: ldc2_w -6216014058766954444
      // 3e: lload 3
      // 3f: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: new java/lang/IllegalArgumentException
      // 48: dup
      // 49: aconst_null
      // 4a: pop
      // 4b: aconst_null
      // 4c: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 4f: athrow
      // 50: ldc2_w -6216014058766954444
      // 53: lload 3
      // 54: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CFt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: aload 6
      // 5c: areturn
      // try (24 -> 28): 29 java/lang/IllegalArgumentException
      // try (27 -> 40): 40 java/lang/IllegalArgumentException
   }

   public static void r(String[] var0) {
      P = var0;
   }

   public static String[] e() {
      return P;
   }

   static {
      long var0 = a ^ 47516861477169L;
      a();
      if (a<"ú">(3585561936135055033L, var0) == null) {
         a<"ú">(new String[4], 3585790842599989263L, var0);
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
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
         case 0 -> 37;
         case 1 -> 59;
         case 2 -> 39;
         case 3 -> 47;
         case 4 -> 53;
         case 5 -> 23;
         case 6 -> 25;
         case 7 -> 28;
         case 8 -> 45;
         case 9 -> 54;
         case 10 -> 31;
         case 11 -> 58;
         case 12 -> 40;
         case 13 -> 27;
         case 14 -> 62;
         case 15 -> 6;
         case 16 -> 17;
         case 17 -> 2;
         case 18 -> 48;
         case 19 -> 52;
         case 20 -> 34;
         case 21 -> 41;
         case 22 -> 51;
         case 23 -> 15;
         case 24 -> 11;
         case 25 -> 22;
         case 26 -> 63;
         case 27 -> 14;
         case 28 -> 44;
         case 29 -> 19;
         case 30 -> 29;
         case 31 -> 46;
         case 32 -> 10;
         case 33 -> 4;
         case 34 -> 7;
         case 35 -> 61;
         case 36 -> 60;
         case 37 -> 33;
         case 38 -> 50;
         case 39 -> 30;
         case 40 -> 18;
         case 41 -> 42;
         case 42 -> 24;
         case 43 -> 43;
         case 44 -> 12;
         case 45 -> 20;
         case 46 -> 13;
         case 47 -> 9;
         case 48 -> 8;
         case 49 -> 38;
         case 50 -> 1;
         case 51 -> 57;
         case 52 -> 3;
         case 53 -> 0;
         case 54 -> 56;
         case 55 -> 5;
         case 56 -> 16;
         case 57 -> 36;
         case 58 -> 32;
         case 59 -> 26;
         case 60 -> 35;
         case 61 -> 49;
         case 62 -> 55;
         default -> 21;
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
      b[0] = "Dk')<";
      b[1] = "\u001c!LPB5i\u0001G_Sz\b\u000fLTW |";
      b[2] = "p\b\u0005-";
      b[3] = "O[Z3";
      b[4] = "#F\u0013>";
      b[5] = "\u0007xj\u0007";
      b[6] = "\n+\tI\u001a}\u007f\u000b\u0002F\u000b2\u001e\u0005\tM\u000fhj";
      b[7] = "rk\u0011T\b2\u0007K\u001a[\u0019}fE\u0011P\u001d'\u0012";
      b[8] = "T5iU.q!\u0015bZ?>\\\rq]6w4";
      b[9] = "s\u000fdj\u0016ax\u0000u%qau\u000bujTLk\tgf]cm+jh]}m\u0007}e";
      b[10] = "|\u0006D\"TY\t&O-E\u0016t>\\*L_\u001c";
      b[11] = void.class;
      c[11] = "java/lang/Void";
      b[12] = "\u0005H\u001fL;8\u000eG\u000e\u0003Z6\u0005L\nY";
      b[13] = "\u000eC\u000fE\u0000U\u0003ZA j.U]\u0004\u0019\tJ\u0011W\u0014[8\u0017\u0011G\u0011]\tW\u0007M\u0010 ";
      b[14] = "\r^$\u0019\u0004(MH.\u0018y\u007fh'e\tG)\rB!\u0017\u0003s4";
      b[15] = ">\nY\u000b,\b~\u001cS\nQrDs\u0018\t=[u\u0010B\u0014<I\u0007";
      b[16] = "*\u000e\u0017pH:'\u0017Y\u0015\u001dAs\u001e\u001ch\u001e11\t_zp";
      b[17] = "pX\u001b`T\u000e}AU\u0005\u0005u(E\u0015f\u0003\u000b,MQ=lKtX\tj\u0012O|\u001cR\u0005";
      b[18] = "^Gz)(%\u0004C}2Q3e\u0019 )h{\u0001]*9*J^Gz)(%\u0004C}2Q";
      b[19] = "y]GcAp#Y@x8OB\u0003\u001dc\u0001.&G\u0017sC\u001f$A\r|\u0000d)XC\u0019";
      b[20] = "7xqw<A:a?\u0012~:nhzojJ,\u007f9}\u0004\u0005*`8y:Q,fj\u0012";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, CFt.class.getClassLoader());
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
            var12 = b(875607746566384L, 0L);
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
            var23 = b(875607746566384L, 0L);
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
            var23 = b(875607746566384L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'f' && var8 != 228 && var8 != 237 && var8 != 'W') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'm') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 250) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'f') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 228) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 237) {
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
         throw new RuntimeException("a/CFt" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
