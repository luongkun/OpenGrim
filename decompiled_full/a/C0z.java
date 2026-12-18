package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;

public class C0z {
   private static final long a = odd.im(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[12];
   private static final String[] c = new String[12];

   public static List<List<wX>> O(List<oH> param0, vC param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/C0z.a J
      // 003: ldc2_w 108388117886675
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: aconst_null
      // 00a: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 00d: pop
      // 00e: aload 1
      // 00f: aconst_null
      // 010: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 013: pop
      // 014: aload 1
      // 015: invokevirtual a/vC.G ()Ljava/util/List;
      // 018: astore 5
      // 01a: ldc2_w 8240954306620000527
      // 01d: lload 2
      // 01e: invokedynamic É (JJ)[I bsm=a/C0z.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: new java/util/HashMap
      // 026: dup
      // 027: invokespecial java/util/HashMap.<init> ()V
      // 02a: astore 6
      // 02c: aload 5
      // 02e: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 033: astore 7
      // 035: astore 4
      // 037: aload 7
      // 039: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 03e: ifeq 08a
      // 041: aload 7
      // 043: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 048: aload 4
      // 04a: ifnonnull 0a3
      // 04d: checkcast a/CNM
      // 050: astore 8
      // 052: aload 4
      // 054: aload 6
      // 056: aload 8
      // 058: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/C0z.lambda$collect$0 (La/CNM;)Ljava/util/List;, (La/CNM;)Ljava/util/List; ]
      // 05d: invokeinterface java/util/Map.computeIfAbsent (Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object; 3
      // 062: pop
      // 063: ifnull 037
      // 066: ldc2_w 8240838816429346810
      // 069: lload 2
      // 06a: invokedynamic É (JJ)Z bsm=a/C0z.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: ifeq 080
      // 072: bipush 0
      // 073: goto 081
      // 076: ldc2_w 8240751081673248142
      // 079: lload 2
      // 07a: invokedynamic É (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0z.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: bipush 1
      // 081: ldc2_w 8240942134550789068
      // 084: lload 2
      // 085: invokedynamic É (ZJJ)V bsm=a/C0z.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: aload 0
      // 08b: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 090: astore 7
      // 092: aload 7
      // 094: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 099: ifeq 0c0
      // 09c: aload 7
      // 09e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0a3: checkcast a/oH
      // 0a6: astore 8
      // 0a8: aload 4
      // 0aa: aload 8
      // 0ac: aload 6
      // 0ae: invokedynamic test (Ljava/util/Map;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/C0z.lambda$collect$1 (Ljava/util/Map;La/i9;)Z, (La/i9;)Z ]
      // 0b3: aload 6
      // 0b5: invokedynamic T (Ljava/util/Map;)La/C0G; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (IIILa/i9;)V, a/C0z.lambda$collect$2 (Ljava/util/Map;IIILa/i9;)V, (IIILa/i9;)V ]
      // 0ba: invokestatic a/DW.J (La/oH;Ljava/util/function/Predicate;La/C0G;)V
      // 0bd: ifnull 092
      // 0c0: new java/util/ArrayList
      // 0c3: dup
      // 0c4: aload 5
      // 0c6: invokeinterface java/util/List.size ()I 1
      // 0cb: invokespecial java/util/ArrayList.<init> (I)V
      // 0ce: astore 7
      // 0d0: aload 5
      // 0d2: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0d7: astore 8
      // 0d9: aload 8
      // 0db: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0e0: ifeq 11a
      // 0e3: aload 8
      // 0e5: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0ea: checkcast a/CNM
      // 0ed: astore 9
      // 0ef: aload 7
      // 0f1: aload 4
      // 0f3: ifnonnull 11c
      // 0f6: aload 6
      // 0f8: aload 9
      // 0fa: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 0ff: checkcast java/util/List
      // 102: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 107: pop
      // 108: aload 4
      // 10a: ifnull 0d9
      // 10d: goto 11a
      // 110: ldc2_w 8240751081673248142
      // 113: lload 2
      // 114: invokedynamic É (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0z.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: athrow
      // 11a: aload 7
      // 11c: areturn
      // try (42 -> 48): 48 a/Pl
      // try (90 -> 101): 102 a/Pl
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
         case 0 -> 39;
         case 1 -> 59;
         case 2 -> 42;
         case 3 -> 58;
         case 4 -> 5;
         case 5 -> 28;
         case 6 -> 61;
         case 7 -> 46;
         case 8 -> 18;
         case 9 -> 56;
         case 10 -> 31;
         case 11 -> 38;
         case 12 -> 40;
         case 13 -> 32;
         case 14 -> 35;
         case 15 -> 63;
         case 16 -> 19;
         case 17 -> 16;
         case 18 -> 52;
         case 19 -> 4;
         case 20 -> 33;
         case 21 -> 43;
         case 22 -> 21;
         case 23 -> 44;
         case 24 -> 55;
         case 25 -> 49;
         case 26 -> 3;
         case 27 -> 2;
         case 28 -> 47;
         case 29 -> 60;
         case 30 -> 54;
         case 31 -> 26;
         case 32 -> 45;
         case 33 -> 0;
         case 34 -> 41;
         case 35 -> 9;
         case 36 -> 7;
         case 37 -> 1;
         case 38 -> 10;
         case 39 -> 22;
         case 40 -> 51;
         case 41 -> 25;
         case 42 -> 13;
         case 43 -> 14;
         case 44 -> 29;
         case 45 -> 23;
         case 46 -> 20;
         case 47 -> 30;
         case 48 -> 36;
         case 49 -> 24;
         case 50 -> 53;
         case 51 -> 11;
         case 52 -> 34;
         case 53 -> 57;
         case 54 -> 48;
         case 55 -> 62;
         case 56 -> 17;
         case 57 -> 37;
         case 58 -> 27;
         case 59 -> 6;
         case 60 -> 8;
         case 61 -> 12;
         case 62 -> 50;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "c}|8";
      b[1] = boolean.class;
      c[1] = "java/lang/Boolean";
      b[2] = void.class;
      c[2] = "java/lang/Void";
      b[3] = "\u000f\b\f9%";
      b[4] = "\\^r|";
      b[5] = "~$\u001a\u0003";
      b[6] = "]+";
      b[7] = ")F')S\u0000\"I6f2\u000e)B2<";
      b[8] = "R#\r^bAPh\u0014]YBhc\u0005X!WV0MX +R(\b\\%\u0015\u0001`\b]Y";
      b[9] = "d5m\u001f\u000fG41?s6)2a*LG@gll\u001e\u007f";
      b[10] = "_1dp}c\u000f56\u001cu\r\te##5d\\heq\r4Ql;&ksO32\u001c";
      b[11] = "\fMGK.Z\bM\u0002HNM0K\u001dS0JJ\u000f\u0012B4(";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, C0z.class.getClassLoader());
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
            var12 = b(530667038721917L, 0L);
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
            var23 = b(530667038721917L, 0L);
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
            var23 = b(530667038721917L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 164 && var8 != 233 && var8 != 255 && var8 != 200) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 165) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 201) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 164) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 233) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 255) {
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
         throw new RuntimeException("a/C0z" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
