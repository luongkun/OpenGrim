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

public class PW {
   private final O9 l;
   private final A9 g;
   private br F = br.P();
   private @Nullable EY t;
   private static final long a = odd.Bs(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[8];
   private static final String[] c = new String[8];

   public PW(xC var1, O9 var2, boolean var3) {
      this.l = var2;
      this.g = new A9(var1);
      this.g.P(var3);
   }

   public PW Q(@Nullable br var1) {
      long var2 = a ^ 62136972899481L;
      int var4 = a<"n">(3624827173262055164L, var2);

      PW var10000;
      br var10001;
      label22: {
         label21: {
            try {
               var10000 = this;
               var10001 = var1;
               if (var4 == 0) {
                  break label22;
               }

               if (var1 == null) {
                  break label21;
               }
            } catch (Pl var5) {
               throw a<"n">(var5, 3624705064673667410L, var2);
            }

            var10001 = var1;
            break label22;
         }

         var10001 = br.P();
      }

      var10000.F = var10001;
      return this;
   }

   public boolean j() {
      return this.g.F();
   }

   public void e(mz var1, CEs var2) {
      long var3 = a ^ 68177258035384L;
      long var5 = var3 ^ 52885181392663L;
      this.S(new Object[]{var5}).R(var1, var2);
   }

   public void w(mz var1, CEs var2) {
      long var3 = a ^ 97887602706106L;
      long var5 = var3 ^ 95793617164565L;
      this.S(new Object[]{var5}).m(var1, var2);
   }

   public void D(float param1, CEs param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/PW.a J
      // 03: ldc2_w 133529846921038
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 131294404798689
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: ldc2_w -1037386474523036883
      // 14: lload 3
      // 15: invokedynamic n (JJ)I bsm=a/PW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: istore 7
      // 1c: aload 0
      // 1d: iload 7
      // 1f: ifne 52
      // 22: aload 0
      // 23: getfield a/PW.g La/A9;
      // 26: aload 0
      // 27: getfield a/PW.F La/br;
      // 2a: invokevirtual a/A9.k (La/br;)La/br;
      // 2d: putfield a/PW.F La/br;
      // 30: aload 0
      // 31: invokevirtual a/PW.j ()Z
      // 34: ifeq 74
      // 37: goto 44
      // 3a: ldc2_w -1037292464046921083
      // 3d: lload 3
      // 3e: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/PW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: aload 0
      // 45: goto 52
      // 48: ldc2_w -1037292464046921083
      // 4b: lload 3
      // 4c: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/PW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: lload 5
      // 54: bipush 1
      // 55: anewarray 4
      // 58: dup_x2
      // 59: dup_x2
      // 5a: pop
      // 5b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5e: bipush 0
      // 5f: swap
      // 60: aastore
      // 61: invokevirtual a/PW.S ([Ljava/lang/Object;)La/EY;
      // 64: aload 0
      // 65: getfield a/PW.F La/br;
      // 68: invokeinterface a/EY.A (La/br;)La/EY; 2
      // 6d: fload 1
      // 6e: aload 2
      // 6f: invokeinterface a/EY.m (FLa/CEs;)V 3
      // 74: return
      // try (14 -> 26): 27 a/Pl
      // try (17 -> 32): 33 a/Pl
   }

   private EY S(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/PW.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 6894593380837079839
      // 15: lload 2
      // 16: invokedynamic n (JJ)I bsm=a/PW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: aload 0
      // 1e: iload 4
      // 20: ifeq 59
      // 23: getfield a/PW.t La/EY;
      // 26: ifnonnull 58
      // 29: goto 36
      // 2c: ldc2_w 6894719865997001905
      // 2f: lload 2
      // 30: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/PW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: invokestatic a/ia.N ()La/ia;
      // 3a: invokeinterface a/ia.i ()La/Ky; 1
      // 3f: aload 0
      // 40: getfield a/PW.l La/O9;
      // 43: invokeinterface a/Ky.X (La/O9;)La/EY; 2
      // 48: putfield a/PW.t La/EY;
      // 4b: goto 58
      // 4e: ldc2_w 6894719865997001905
      // 51: lload 2
      // 52: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/PW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: aload 0
      // 59: getfield a/PW.t La/EY;
      // 5c: areturn
      // try (16 -> 21): 22 a/Pl
      // try (19 -> 33): 34 a/Pl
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
         case 0 -> 52;
         case 1 -> 22;
         case 2 -> 3;
         case 3 -> 47;
         case 4 -> 59;
         case 5 -> 10;
         case 6 -> 56;
         case 7 -> 62;
         case 8 -> 42;
         case 9 -> 36;
         case 10 -> 53;
         case 11 -> 7;
         case 12 -> 12;
         case 13 -> 21;
         case 14 -> 18;
         case 15 -> 40;
         case 16 -> 2;
         case 17 -> 46;
         case 18 -> 35;
         case 19 -> 17;
         case 20 -> 6;
         case 21 -> 0;
         case 22 -> 54;
         case 23 -> 63;
         case 24 -> 20;
         case 25 -> 13;
         case 26 -> 5;
         case 27 -> 31;
         case 28 -> 27;
         case 29 -> 19;
         case 30 -> 14;
         case 31 -> 44;
         case 32 -> 34;
         case 33 -> 55;
         case 34 -> 49;
         case 35 -> 60;
         case 36 -> 37;
         case 37 -> 43;
         case 38 -> 57;
         case 39 -> 29;
         case 40 -> 25;
         case 41 -> 8;
         case 42 -> 16;
         case 43 -> 58;
         case 44 -> 45;
         case 45 -> 24;
         case 46 -> 51;
         case 47 -> 23;
         case 48 -> 38;
         case 49 -> 50;
         case 50 -> 4;
         case 51 -> 15;
         case 52 -> 39;
         case 53 -> 9;
         case 54 -> 30;
         case 55 -> 28;
         case 56 -> 41;
         case 57 -> 61;
         case 58 -> 33;
         case 59 -> 11;
         case 60 -> 32;
         case 61 -> 1;
         case 62 -> 26;
         default -> 48;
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
      b[0] = "\u0013b{S";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = "\u00060aG";
      b[3] = "\u0004\u0013\\\u0011";
      b[4] = "~f\u0007-\u0001yui\u0016b`w~b\u00128";
      b[5] = "\u000e9gb9<\r9l\u0010\u0019\u0000\u00178>}!=Smr\u0010";
      b[6] = "\u007f]Z,vK|]Q^^wf\\\u00033nJ\"\tO^";
      b[7] = ":\u0014dzd~b\u001c#'\u0014e\u0003C<(\u007fob\u001c \"z\f9\u00195*wmf\u0005?/\u0014";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, PW.class.getClassLoader());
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
            var12 = b(344360016650407L, 0L);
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
            var23 = b(344360016650407L, 0L);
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
            var23 = b(344360016650407L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'c' && var8 != '$' && var8 != 's' && var8 != 211) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'y') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'n') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'c') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == '$') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 's') {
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
         throw new RuntimeException("a/PW" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
