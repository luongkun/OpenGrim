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

public class in {
   private static final long a = odd.xX(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[20];
   private static final String[] c = new String[20];

   public static void J(CPg param0, float param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/in.a J
      // 003: ldc2_w 48397291381193
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 7424633221074481506
      // 00b: lload 3
      // 00c: invokedynamic u (JJ)I bsm=a/in.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: fload 1
      // 012: fstore 6
      // 014: fload 2
      // 015: fstore 7
      // 017: istore 5
      // 019: bipush 0
      // 01a: istore 8
      // 01c: iload 8
      // 01e: aload 0
      // 01f: ldc2_w 7426093790990334810
      // 022: lload 3
      // 023: invokedynamic Ø (Ljava/lang/Object;JJ)I bsm=a/in.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: if_icmpge 109
      // 02b: fload 6
      // 02d: fconst_0
      // 02e: iload 5
      // 030: ifne 054
      // 033: fcmpl
      // 034: ifne 058
      // 037: goto 044
      // 03a: ldc2_w 7425901555532682366
      // 03d: lload 3
      // 03e: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/in.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: athrow
      // 044: fload 7
      // 046: fconst_0
      // 047: goto 054
      // 04a: ldc2_w 7425901555532682366
      // 04d: lload 3
      // 04e: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/in.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: athrow
      // 054: fcmpl
      // 055: ifeq 109
      // 058: aload 0
      // 059: iload 8
      // 05b: ldc2_w 7424465470866144176
      // 05e: lload 3
      // 05f: invokedynamic Ø (Ljava/lang/Object;IJJ)La/OB; bsm=a/in.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: astore 9
      // 066: aload 9
      // 068: iload 5
      // 06a: ifne 0ea
      // 06d: instanceof a/Il
      // 070: ifeq 0e8
      // 073: goto 080
      // 076: ldc2_w 7425901555532682366
      // 079: lload 3
      // 07a: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/in.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: aload 9
      // 082: checkcast a/Il
      // 085: astore 10
      // 087: iload 5
      // 089: aload 10
      // 08b: aload 10
      // 08d: ldc2_w 7425984173974405638
      // 090: lload 3
      // 091: invokedynamic Ø (Ljava/lang/Object;JJ)La/tA; bsm=a/in.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: fload 6
      // 098: fload 7
      // 09a: ldc2_w 7424594005873550331
      // 09d: lload 3
      // 09e: invokedynamic Ø (Ljava/lang/Object;FFJJ)F bsm=a/in.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: ldc2_w 7424734707479741188
      // 0a6: lload 3
      // 0a7: invokedynamic Ø (Ljava/lang/Object;FJJ)F bsm=a/in.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: fstore 11
      // 0ae: ifne 0dc
      // 0b1: aload 10
      // 0b3: ldc2_w 7425984173974405638
      // 0b6: lload 3
      // 0b7: invokedynamic Ø (Ljava/lang/Object;JJ)La/tA; bsm=a/in.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: ldc2_w 7426081559668139467
      // 0bf: lload 3
      // 0c0: invokedynamic ü (JJ)La/tA; bsm=a/in.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: if_acmpne 0e1
      // 0c8: goto 0d5
      // 0cb: ldc2_w 7425901555532682366
      // 0ce: lload 3
      // 0cf: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/in.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: fload 6
      // 0d7: fload 11
      // 0d9: fsub
      // 0da: fstore 6
      // 0dc: iload 5
      // 0de: ifeq 0e8
      // 0e1: fload 7
      // 0e3: fload 11
      // 0e5: fsub
      // 0e6: fstore 7
      // 0e8: aload 9
      // 0ea: ldc2_w 7424364313604361731
      // 0ed: lload 3
      // 0ee: invokedynamic Ø (Ljava/lang/Object;JJ)Z bsm=a/in.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: ifeq 101
      // 0f6: return
      // 0f7: ldc2_w 7425901555532682366
      // 0fa: lload 3
      // 0fb: invokedynamic u (Ljava/lang/Object;JJ)La/Pl; bsm=a/in.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: iinc 8 1
      // 104: iload 5
      // 106: ifeq 01c
      // 109: return
      // try (20 -> 26): 27 a/Pl
      // try (24 -> 33): 34 a/Pl
      // try (46 -> 51): 52 a/Pl
      // try (74 -> 83): 84 a/Pl
      // try (99 -> 104): 104 a/Pl
   }

   static {
      a();
   }

   private static Pl a(Pl var0) {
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
         case 0 -> 20;
         case 1 -> 55;
         case 2 -> 10;
         case 3 -> 11;
         case 4 -> 47;
         case 5 -> 46;
         case 6 -> 51;
         case 7 -> 34;
         case 8 -> 27;
         case 9 -> 2;
         case 10 -> 62;
         case 11 -> 5;
         case 12 -> 39;
         case 13 -> 29;
         case 14 -> 35;
         case 15 -> 0;
         case 16 -> 9;
         case 17 -> 13;
         case 18 -> 40;
         case 19 -> 37;
         case 20 -> 60;
         case 21 -> 3;
         case 22 -> 56;
         case 23 -> 14;
         case 24 -> 44;
         case 25 -> 7;
         case 26 -> 42;
         case 27 -> 53;
         case 28 -> 23;
         case 29 -> 45;
         case 30 -> 18;
         case 31 -> 31;
         case 32 -> 1;
         case 33 -> 15;
         case 34 -> 8;
         case 35 -> 43;
         case 36 -> 61;
         case 37 -> 33;
         case 38 -> 24;
         case 39 -> 19;
         case 40 -> 58;
         case 41 -> 63;
         case 42 -> 38;
         case 43 -> 41;
         case 44 -> 48;
         case 45 -> 52;
         case 46 -> 54;
         case 47 -> 26;
         case 48 -> 49;
         case 49 -> 16;
         case 50 -> 6;
         case 51 -> 36;
         case 52 -> 17;
         case 53 -> 28;
         case 54 -> 22;
         case 55 -> 12;
         case 56 -> 32;
         case 57 -> 57;
         case 58 -> 59;
         case 59 -> 4;
         case 60 -> 30;
         case 61 -> 25;
         case 62 -> 21;
         default -> 50;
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
      b[0] = "\u001f\u0006C\u0003";
      b[1] = boolean.class;
      c[1] = "java/lang/Boolean";
      b[2] = "\n<\u000e,";
      b[3] = float.class;
      c[3] = "java/lang/Float";
      b[4] = "K#Nce";
      b[5] = int.class;
      c[5] = "java/lang/Integer";
      b[6] = ":G6x";
      b[7] = "\r\u0018YC";
      b[8] = "^C\n\u000b";
      b[9] = "\u0005uf&";
      b[10] = "\u0017\nbpv\r\u001c\u0005s?\u0017\u0003\u0017\u000ewe";
      b[11] = "d\u0004:Q1Mg\u000b{;2u:OoC#\ff\u0016oIN";
      b[12] = "MG-A\r\u0017\u0016\u0006!\u0013v\u0010wD'\u0003\u0007\u0014IC|\r\u0011nM\u001f8\f\fPJD6\u001avT\u0016\u00007\u0007HSM\u000e!}";
      b[13] = "7hx{DCa.*%/|\r-})_C<kx/W jf*)P\u0018iikC";
      b[14] = "T\u0002H:-\u0019\u0016DK|\u00159hBQxd\u0011VE\nvrkR\u0019NwoUUB@a\u0015";
      b[15] = "PhW\u0005c%P~^\r\u0004?m:W\u000et#\\|R\b|@";
      b[16] = ")jld\u0018\u0010k,o\" \u001a\u0015*-3\u001c\u0019lql?Nb";
      b[17] = "\u001d6q8Y\u007f\u0019~t}2) yq+\byX$a&\n@\u001e+tx\u000b8C;yz2";
      b[18] = "k`J`kK=&\u0018>\u0000XQ%O2pK`cJ4x(";
      b[19] = "/\u0001N\u0019\u0006@t@BK}x\u0015\u0002\u001cNABlY]B\u0013";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, in.class.getClassLoader());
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
            var12 = b(748875183685383L, 0L);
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
            var23 = b(748875183685383L, 0L);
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
            var23 = b(748875183685383L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 225 && var8 != 'd' && var8 != 252 && var8 != 221) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 216) {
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
            if (var8 == 225) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'd') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 252) {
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
         throw new RuntimeException("a/in" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
