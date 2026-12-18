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

public enum e6 {
   private static final long a = odd.TR(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[21];
   private static final String[] c = new String[21];

   public static double m(double var0, double var2, double var4, double var6, Gu var8) {
      long var9 = a ^ 12410984268891L;
      String[] var11 = a<"è">(-8762652466944930516L, var9);

      double var10000;
      label36: {
         label35: {
            label34: {
               try {
                  switch (a<"q">(-8763097587994076913L, var9)[var8.ordinal()]) {
                     case 1:
                        break label35;
                     case 2:
                        break label34;
                     case 3:
                        break;
                     default:
                        throw new MatchException(null, null);
                  }
               } catch (MatchException var15) {
                  throw a<"è">(var15, -8763014978486679221L, var9);
               }

               var10000 = var0 * 0.2126 + var2 * 0.7152 + var4 * 0.0722;
               break label36;
            }

            var10000 = var0;
            break label36;
         }

         var10000 = var6;
      }

      double var12 = var10000;

      try {
         var10000 = Math.clamp(var12, 0.0, 1.0);
         if (!a<"è">(-8762668643087874979L, var9)) {
            a<"è">(new String[3], -8762888906683678465L, var9);
         }

         return var10000;
      } catch (MatchException var14) {
         throw a<"è">(var14, -8763014978486679221L, var9);
      }
   }

   public static double j(double param0, double param2, boolean param4, boolean param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/e6.a J
      // 03: ldc2_w 27660637447411
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -6427520247859040892
      // 0c: lload 6
      // 0e: invokedynamic è (JJ)[Ljava/lang/String; bsm=a/e6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: dload 0
      // 14: dload 2
      // 15: dmul
      // 16: dconst_0
      // 17: dconst_1
      // 18: invokestatic java/lang/Math.clamp (DDD)D
      // 1b: dstore 9
      // 1d: astore 8
      // 1f: iload 4
      // 21: aload 8
      // 23: ifnull 78
      // 26: ifeq 76
      // 29: goto 37
      // 2c: ldc2_w -6427878911783671325
      // 2f: lload 6
      // 31: invokedynamic è (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/e6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: dload 9
      // 39: aload 8
      // 3b: ifnull 70
      // 3e: goto 4c
      // 41: ldc2_w -6427878911783671325
      // 44: lload 6
      // 46: invokedynamic è (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/e6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: ldc2_w 0.5
      // 4f: dcmpl
      // 50: iflt 73
      // 53: goto 61
      // 56: ldc2_w -6427878911783671325
      // 59: lload 6
      // 5b: invokedynamic è (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/e6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: dconst_1
      // 62: goto 70
      // 65: ldc2_w -6427878911783671325
      // 68: lload 6
      // 6a: invokedynamic è (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/e6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: goto 74
      // 73: dconst_0
      // 74: dstore 9
      // 76: iload 5
      // 78: ifeq 8d
      // 7b: dconst_1
      // 7c: dload 9
      // 7e: dsub
      // 7f: goto 8f
      // 82: ldc2_w -6427878911783671325
      // 85: lload 6
      // 87: invokedynamic è (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/e6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: dload 9
      // 8f: aload 8
      // 91: ifnonnull c9
      // 94: ldc2_w -6428199007848597243
      // 97: lload 6
      // 99: invokedynamic è (JJ)Z bsm=a/e6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: ifeq be
      // a1: goto af
      // a4: ldc2_w -6427878911783671325
      // a7: lload 6
      // a9: invokedynamic è (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/e6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: athrow
      // af: bipush 0
      // b0: goto bf
      // b3: ldc2_w -6427878911783671325
      // b6: lload 6
      // b8: invokedynamic è (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/e6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: athrow
      // be: bipush 1
      // bf: ldc2_w -6427949177882213340
      // c2: lload 6
      // c4: invokedynamic è (ZJJ)V bsm=a/e6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: dreturn
      // try (15 -> 19): 20 java/lang/MatchException
      // try (18 -> 27): 28 java/lang/MatchException
      // try (24 -> 35): 36 java/lang/MatchException
      // try (32 -> 41): 42 java/lang/MatchException
      // try (50 -> 55): 55 java/lang/MatchException
      // try (60 -> 66): 67 java/lang/MatchException
      // try (62 -> 73): 73 java/lang/MatchException
   }

   static {
      long var0 = a ^ 65077164430593L;
      a();
   }

   private static MatchException a(MatchException var0) {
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
         case 0 -> 49;
         case 1 -> 21;
         case 2 -> 22;
         case 3 -> 53;
         case 4 -> 55;
         case 5 -> 29;
         case 6 -> 31;
         case 7 -> 61;
         case 8 -> 37;
         case 9 -> 6;
         case 10 -> 14;
         case 11 -> 2;
         case 12 -> 16;
         case 13 -> 20;
         case 14 -> 52;
         case 15 -> 27;
         case 16 -> 54;
         case 17 -> 39;
         case 18 -> 18;
         case 19 -> 30;
         case 20 -> 50;
         case 21 -> 42;
         case 22 -> 47;
         case 23 -> 28;
         case 24 -> 59;
         case 25 -> 13;
         case 26 -> 43;
         case 27 -> 33;
         case 28 -> 38;
         case 29 -> 57;
         case 30 -> 8;
         case 31 -> 34;
         case 32 -> 19;
         case 33 -> 25;
         case 34 -> 48;
         case 35 -> 45;
         case 36 -> 3;
         case 37 -> 41;
         case 38 -> 4;
         case 39 -> 15;
         case 40 -> 12;
         case 41 -> 1;
         case 42 -> 24;
         case 43 -> 56;
         case 44 -> 60;
         case 45 -> 62;
         case 46 -> 11;
         case 47 -> 36;
         case 48 -> 23;
         case 49 -> 5;
         case 50 -> 63;
         case 51 -> 44;
         case 52 -> 17;
         case 53 -> 10;
         case 54 -> 0;
         case 55 -> 32;
         case 56 -> 51;
         case 57 -> 35;
         case 58 -> 9;
         case 59 -> 40;
         case 60 -> 7;
         case 61 -> 58;
         case 62 -> 26;
         default -> 46;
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
      b[0] = "%\u001e\u0015}";
      b[1] = ",nO!\nnYND.\u001b!8@O%\u001f{L";
      b[2] = "Wr5,&f7";
      b[3] = "\u000b\u0014b8";
      b[4] = "v\u001do\u00196}\u0003=d\u0016'2~%w\u0011.{\u0016";
      b[5] = "QN{r";
      b[6] = boolean.class;
      c[6] = "java/lang/Boolean";
      b[7] = "\u0010\u0004@B";
      b[8] = "\u0011\u0019";
      b[9] = "3[\u0019k`yF{\u0012dq6;c\u0001cx\u007fS";
      b[10] = void.class;
      c[10] = "java/lang/Void";
      b[11] = ")'\u007f\u0015u\u001e\"(nZ\u0016\u00137%a1#\u0011&6}\u001d4\u001c";
      b[12] = "\u007fL#q,=tC2>M3\u007fH6d";
      b[13] = "[_\u001a\u0002\u007f3\u001d\b\f{|\u000b\\\t\u0006C\u007fm\u000e\u001c\u001dJ\u001d2\u0015\u0002\r\u001c|`\u0007\r\u001b{";
      b[14] = "UD4*0\f\u0015\u001d r\u000bhoE&sm_\u0011\u00100!i0";
      b[15] = "\u007f`\u0004\bO\u0006!x\u001e\\urD\"\u001f\u000e\u0011@4{T\r\u0016;";
      b[16] = "\u001bGHS\u001d`E_R\u0007'% \u0005SUC&P\\\u0018VD]\u001fW@\u000eVcGGQ\u0019'";
      b[17] = "RS\u001dLlJ\u0014I\u000bK\r\u007fn\u001e\u0001Kt\u001e^\u001f\u0003Kt";
      b[18] = "kc% 19+:1x\n[Qb7ylj/7!+h\u0005n27/{;6\"&8\n";
      b[19] = "B3K#5]\u0004d]Z>eL?Z;9\u0006\u001a4\r!WUMeP44\u0003F2JZ";
      b[20] = "&01*\u000f}x(+~5 \u001dr*,Q;m+a/V@";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, e6.class.getClassLoader());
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
            var12 = b(860188019088262L, 0L);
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
            var23 = b(860188019088262L, 0L);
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
            var23 = b(860188019088262L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 197 && var8 != 200 && var8 != 'q' && var8 != 'g') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'K') {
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
            if (var8 == 197) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 200) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'q') {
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
         throw new RuntimeException("a/e6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
