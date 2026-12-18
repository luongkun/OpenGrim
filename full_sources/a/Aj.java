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

public class Aj extends As {
   private static final Runnable D = () -> {};
   private Runnable p = D;
   private @Nullable AY V;
   private static final long a = odd.ED(MethodHandles.lookup().lookupClass());
   private static final Object[] i = new Object[14];
   private static final String[] j = new String[14];

   public Aj(N9 var1) {
      super(var1);
   }

   public Aj(xr var1, N9 var2) {
      long var3 = a ^ 52991830288772L;
      c<"ª">(-5167244013577625541L, var3);
      super(var1, var2);
      this.p = D;

      try {
         if (c<"ª">(-5167008659816773221L, var3)) {
            c<"ª">(new String[4], -5167056120374653886L, var3);
         }
      } catch (Pl var6) {
         throw c<"ª">(var6, -5166908405338529714L, var3);
      }
   }

   public Runnable m() {
      return this.p;
   }

   public <T extends Aj> T g(Runnable param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Aj.a J
      // 03: ldc2_w 125964152348992
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1112951713624004353
      // 0b: lload 2
      // 0c: invokedynamic ª (JJ)[Ljava/lang/String; bsm=a/Aj.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: aload 4
      // 17: ifnull 2d
      // 1a: ifnonnull 30
      // 1d: goto 2a
      // 20: ldc2_w -1112610607889684342
      // 23: lload 2
      // 24: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Aj.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: getstatic a/Aj.D Ljava/lang/Runnable;
      // 2d: goto 31
      // 30: aload 1
      // 31: putfield a/Aj.p Ljava/lang/Runnable;
      // 34: aload 0
      // 35: aload 4
      // 37: ifnonnull 6b
      // 3a: ldc2_w -1112571224372330145
      // 3d: lload 2
      // 3e: invokedynamic ª (JJ)Z bsm=a/Aj.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: ifeq 61
      // 46: goto 53
      // 49: ldc2_w -1112610607889684342
      // 4c: lload 2
      // 4d: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Aj.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: bipush 0
      // 54: goto 62
      // 57: ldc2_w -1112610607889684342
      // 5a: lload 2
      // 5b: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Aj.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: bipush 1
      // 62: ldc2_w -1112726877628829512
      // 65: lload 2
      // 66: invokedynamic ª (ZJJ)V bsm=a/Aj.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: areturn
      // try (8 -> 13): 14 a/Pl
      // try (21 -> 29): 30 a/Pl
      // try (25 -> 36): 36 a/Pl
   }

   public @Nullable AY L() {
      return this.V;
   }

   public <T extends Aj> T x(@Nullable AY var1) {
      this.V = var1;
      return (T)this;
   }

   static {
      b();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 34;
         case 1 -> 12;
         case 2 -> 2;
         case 3 -> 43;
         case 4 -> 62;
         case 5 -> 22;
         case 6 -> 50;
         case 7 -> 46;
         case 8 -> 60;
         case 9 -> 28;
         case 10 -> 53;
         case 11 -> 35;
         case 12 -> 36;
         case 13 -> 15;
         case 14 -> 59;
         case 15 -> 27;
         case 16 -> 57;
         case 17 -> 38;
         case 18 -> 18;
         case 19 -> 63;
         case 20 -> 41;
         case 21 -> 33;
         case 22 -> 20;
         case 23 -> 0;
         case 24 -> 24;
         case 25 -> 14;
         case 26 -> 25;
         case 27 -> 23;
         case 28 -> 21;
         case 29 -> 49;
         case 30 -> 26;
         case 31 -> 17;
         case 32 -> 4;
         case 33 -> 58;
         case 34 -> 44;
         case 35 -> 6;
         case 36 -> 32;
         case 37 -> 3;
         case 38 -> 13;
         case 39 -> 61;
         case 40 -> 16;
         case 41 -> 54;
         case 42 -> 52;
         case 43 -> 19;
         case 44 -> 1;
         case 45 -> 37;
         case 46 -> 39;
         case 47 -> 29;
         case 48 -> 31;
         case 49 -> 7;
         case 50 -> 40;
         case 51 -> 42;
         case 52 -> 47;
         case 53 -> 30;
         case 54 -> 48;
         case 55 -> 10;
         case 56 -> 5;
         case 57 -> 45;
         case 58 -> 56;
         case 59 -> 55;
         case 60 -> 11;
         case 61 -> 9;
         case 62 -> 51;
         default -> 8;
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

      j[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      i[0] = "\"U\u0004\u0000";
      i[1] = "$\u0012( \rdQ2#/\u001c+,*0(\u0015bD";
      i[2] = "-FHN";
      i[3] = boolean.class;
      j[3] = "java/lang/Boolean";
      i[4] = void.class;
      j[4] = "java/lang/Void";
      i[5] = "\u0005b\u0019\u0018";
      i[6] = "'W'\u001b";
      i[7] = "5\u001fb\u000b\u000e\u007f@?i\u0004\u001f0='z\u0003\u0016yU";
      i[8] = "\u0006\u0012+SQr\r\u001d:\u001c0|\u0006\u0016>F";
      i[9] = "HAw^G\u000f\b\u0001:=<2KN9Y\u0013YF\u00110Z\u007f";
      i[10] = "/\u0014]\u001c\u001fTm\u0014_\u000br^\u0016JV\t\bW)\n^\u0004\u001f&-MUX\u000fDuO^\\r";
      i[11] = "*,\u001c6\u0001fjlQU_[)#R1U0$|[29`){\u0018([8+p\u001cU";
      i[12] = "uZ1\bT[7Z3\u001f9IL\u0004:\u001dCXsD2\u0010T)";
      i[13] = "\b5i\u0004\u001d,B4i\nw43v2JG!A7?\b\u0013]\u000f,+\u0005\u000b/N!iQw";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, Aj.class.getClassLoader());
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            i[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  i[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(629165180276025L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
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
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(629165180276025L, 0L);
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
                  i[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(629165180276025L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'A' && var8 != 205 && var8 != 246 && var8 != 232) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 214) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 170) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'A') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 205) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 246) {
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
         throw new RuntimeException("a/Aj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
