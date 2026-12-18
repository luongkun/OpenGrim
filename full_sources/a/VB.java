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

class VB extends Vb {
   final OG this$0;
   private static final long a = odd.oG(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   private VB(OG var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
   }

   @Override
   protected boolean Z() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/VB.a J
      // 03: ldc2_w 95617142820334
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 4967484007720912511
      // 0b: lload 1
      // 0c: invokedynamic Ä (JJ)Z bsm=a/VB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifne 8f
      // 17: getfield a/VB.this$0 La/OG;
      // 1a: invokevirtual a/OG.q ()La/f;
      // 1d: ifnull 81
      // 20: goto 2d
      // 23: ldc2_w 4967737312928946720
      // 26: lload 1
      // 27: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/VB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: aload 0
      // 2e: iload 3
      // 2f: ifne 8f
      // 32: goto 3f
      // 35: ldc2_w 4967737312928946720
      // 38: lload 1
      // 39: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/VB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: getfield a/VB.this$0 La/OG;
      // 42: getfield a/OG.Z_ [La/Le;
      // 45: bipush 0
      // 46: aaload
      // 47: ifnull 81
      // 4a: goto 57
      // 4d: ldc2_w 4967737312928946720
      // 50: lload 1
      // 51: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/VB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: aload 0
      // 58: getfield a/VB.this$0 La/OG;
      // 5b: getfield a/OG.Z_ [La/Le;
      // 5e: bipush 1
      // 5f: iload 3
      // 60: ifne a7
      // 63: goto 70
      // 66: ldc2_w 4967737312928946720
      // 69: lload 1
      // 6a: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/VB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: aaload
      // 71: ifnonnull 98
      // 74: goto 81
      // 77: ldc2_w 4967737312928946720
      // 7a: lload 1
      // 7b: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/VB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: aload 0
      // 82: goto 8f
      // 85: ldc2_w 4967737312928946720
      // 88: lload 1
      // 89: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/VB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: athrow
      // 8f: getfield a/VB.this$0 La/OG;
      // 92: aconst_null
      // 93: putfield a/OG.Z2 La/f;
      // 96: bipush 0
      // 97: ireturn
      // 98: aload 0
      // 99: getfield a/VB.this$0 La/OG;
      // 9c: invokestatic a/OG.R (La/OG;)V
      // 9f: aload 0
      // a0: getfield a/VB.this$0 La/OG;
      // a3: getfield a/OG.Z_ [La/Le;
      // a6: bipush 0
      // a7: aaload
      // a8: invokevirtual a/Le.K ()Z
      // ab: iload 3
      // ac: ifne ed
      // af: ifne ec
      // b2: goto bf
      // b5: ldc2_w 4967737312928946720
      // b8: lload 1
      // b9: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/VB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: athrow
      // bf: aload 0
      // c0: getfield a/VB.this$0 La/OG;
      // c3: getfield a/OG.Z_ [La/Le;
      // c6: bipush 1
      // c7: aaload
      // c8: invokevirtual a/Le.K ()Z
      // cb: iload 3
      // cc: ifne ed
      // cf: goto dc
      // d2: ldc2_w 4967737312928946720
      // d5: lload 1
      // d6: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/VB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // db: athrow
      // dc: ifeq f0
      // df: goto ec
      // e2: ldc2_w 4967737312928946720
      // e5: lload 1
      // e6: invokedynamic Ä (Ljava/lang/Object;JJ)La/Pl; bsm=a/VB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // eb: athrow
      // ec: bipush 1
      // ed: goto f1
      // f0: bipush 0
      // f1: ireturn
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 22): 23 a/Pl
      // try (19 -> 32): 33 a/Pl
      // try (27 -> 43): 44 a/Pl
      // try (37 -> 50): 51 a/Pl
      // try (48 -> 56): 57 a/Pl
      // try (73 -> 78): 79 a/Pl
      // try (77 -> 91): 92 a/Pl
      // try (83 -> 97): 98 a/Pl
   }

   static {
      b();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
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
         case 0 -> 35;
         case 1 -> 24;
         case 2 -> 58;
         case 3 -> 11;
         case 4 -> 3;
         case 5 -> 21;
         case 6 -> 40;
         case 7 -> 46;
         case 8 -> 0;
         case 9 -> 34;
         case 10 -> 41;
         case 11 -> 32;
         case 12 -> 33;
         case 13 -> 27;
         case 14 -> 19;
         case 15 -> 50;
         case 16 -> 26;
         case 17 -> 29;
         case 18 -> 43;
         case 19 -> 14;
         case 20 -> 13;
         case 21 -> 39;
         case 22 -> 9;
         case 23 -> 17;
         case 24 -> 42;
         case 25 -> 62;
         case 26 -> 63;
         case 27 -> 48;
         case 28 -> 16;
         case 29 -> 28;
         case 30 -> 56;
         case 31 -> 53;
         case 32 -> 15;
         case 33 -> 51;
         case 34 -> 31;
         case 35 -> 37;
         case 36 -> 2;
         case 37 -> 45;
         case 38 -> 6;
         case 39 -> 23;
         case 40 -> 57;
         case 41 -> 49;
         case 42 -> 61;
         case 43 -> 25;
         case 44 -> 5;
         case 45 -> 30;
         case 46 -> 4;
         case 47 -> 8;
         case 48 -> 59;
         case 49 -> 54;
         case 50 -> 12;
         case 51 -> 22;
         case 52 -> 52;
         case 53 -> 7;
         case 54 -> 20;
         case 55 -> 18;
         case 56 -> 55;
         case 57 -> 36;
         case 58 -> 38;
         case 59 -> 10;
         case 60 -> 47;
         case 61 -> 60;
         case 62 -> 1;
         default -> 44;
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

   private static void b() {
      b[0] = "SMw\u0005$";
      b[1] = boolean.class;
      c[1] = "java/lang/Boolean";
      b[2] = "&\u0000\u001bA";
      b[3] = "^sb.";
      b[4] = "67\u0003T|R=8\u0012\u001b\u001d\\63\u0016A";
      b[5] = "\u001a\u00062QZAQ^}+<zS\u00012\u0015\\A\u0012\u00012+";
      b[6] = "z;/$-Tz.2!\u0016SCx&3pK9\"# i:y'=+g@#\".2\u0016";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, VB.class.getClassLoader());
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(291031379330680L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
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
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(291031379330680L, 0L);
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
            var23 = f(291031379330680L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'o' && var8 != 'd' && var8 != 249 && var8 != 230) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'v') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 196) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'o') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'd') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 249) {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/VB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
