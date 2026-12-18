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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class ih {
   private final gF k;
   private final Fv B;
   private final IF M;
   private @Nullable Pe h;
   private @Nullable BV e;
   private static final long a = odd.QM(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final Object[] c = new Object[12];
   private static final String[] d = new String[12];

   public ih(gF var1, Fv var2) {
      long var3 = a ^ 129977538858436L;
      super();
      this.M = new IF();
      this.k = Objects.requireNonNull(var1, null);
      this.B = Objects.requireNonNull(var2, null);
      this.M.V(i2.U(b));
   }

   public Pe L() {
      long var1 = a ^ 99564418208509L;
      String[] var10000 = a<"Ð">(8431452867214724233L, var1);
      Pe var4 = this.h;
      String[] var3 = var10000;

      try {
         if (var3 == null) {
            return var4;
         }

         if (var4 != null) {
            return var4;
         }
      } catch (Pl var6) {
         throw a<"Ð">(var6, 8431397356464281333L, var1);
      }

      var4 = this.k.h().e(ka.k);
      BV var5 = new BV(this.k.a(), var4);
      var5.o(Q.R, new cJ(this.M));
      this.h = var4;
      this.e = var5;
      return var4;
   }

   public void O(String param1, Object param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ih.a J
      // 03: ldc2_w 67834482231792
      // 06: lxor
      // 07: lstore 3
      // 08: new a/IF
      // 0b: dup
      // 0c: invokespecial a/IF.<init> ()V
      // 0f: astore 6
      // 11: aload 6
      // 13: getstatic a/ih.b Ljava/lang/String;
      // 16: invokestatic a/i2.U (Ljava/lang/String;)La/i2;
      // 19: invokevirtual a/IF.V (La/i2;)V
      // 1c: ldc2_w 7930819746725386116
      // 1f: lload 3
      // 20: invokedynamic Ð (JJ)[Ljava/lang/String; bsm=a/ih.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: aload 0
      // 26: getfield a/ih.M La/IF;
      // 29: aload 6
      // 2b: invokevirtual a/IF.m (La/OB;)V
      // 2e: astore 5
      // 30: aload 0
      // 31: getfield a/ih.B La/Fv;
      // 34: aload 0
      // 35: invokevirtual a/ih.L ()La/Pe;
      // 38: aload 1
      // 39: aload 6
      // 3b: aload 2
      // 3c: invokevirtual a/Fv.t (La/Pe;Ljava/lang/String;La/OB;Ljava/lang/Object;)La/O;
      // 3f: pop
      // 40: aload 5
      // 42: ifnonnull 76
      // 45: ldc2_w 7930686976865829798
      // 48: lload 3
      // 49: invokedynamic Ð (JJ)Z bsm=a/ih.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: ifeq 6c
      // 51: goto 5e
      // 54: ldc2_w 7930610267925810680
      // 57: lload 3
      // 58: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/ih.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: bipush 0
      // 5f: goto 6d
      // 62: ldc2_w 7930610267925810680
      // 65: lload 3
      // 66: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/ih.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: bipush 1
      // 6d: ldc2_w 7930731587207839349
      // 70: lload 3
      // 71: invokedynamic Ð (ZJJ)V bsm=a/ih.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: return
      // try (20 -> 35): 36 a/Pl
      // try (31 -> 42): 42 a/Pl
   }

   public void q(_F param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield a/ih.e La/BV;
      // 04: astore 2
      // 05: aload 2
      // 06: ifnull 1a
      // 09: aload 0
      // 0a: getfield a/ih.M La/IF;
      // 0d: invokevirtual a/IF.x ()I
      // 10: ifne 1f
      // 13: goto 1a
      // 16: invokestatic a/ih.a (La/Pl;)La/Pl;
      // 19: athrow
      // 1a: return
      // 1b: invokestatic a/ih.a (La/Pl;)La/Pl;
      // 1e: athrow
      // 1f: invokestatic a/G6.y ()La/nW;
      // 22: astore 3
      // 23: aload 2
      // 24: aload 3
      // 25: invokevirtual a/nW.sY ()F
      // 28: aload 3
      // 29: invokevirtual a/nW.s8 ()F
      // 2c: invokevirtual a/BV.J (FF)V
      // 2f: aload 0
      // 30: getfield a/ih.k La/gF;
      // 33: invokevirtual a/gF.S ()La/cg;
      // 36: aload 1
      // 37: aload 2
      // 38: getstatic a/LB.m La/LB;
      // 3b: invokevirtual a/cg.T (La/_F;La/BV;La/LB;)V
      // 3e: return
      // try (3 -> 9): 10 a/Pl
      // try (5 -> 13): 13 a/Pl
   }

   static {
      a();
      long var0 = a ^ 47381918140689L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("G\u008bä\u009d1½)ù\u0019ñ¨ÚÕ\u0096ðÜ".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 54;
         case 1 -> 28;
         case 2 -> 12;
         case 3 -> 32;
         case 4 -> 20;
         case 5 -> 39;
         case 6 -> 41;
         case 7 -> 36;
         case 8 -> 57;
         case 9 -> 26;
         case 10 -> 52;
         case 11 -> 4;
         case 12 -> 42;
         case 13 -> 10;
         case 14 -> 30;
         case 15 -> 19;
         case 16 -> 13;
         case 17 -> 3;
         case 18 -> 27;
         case 19 -> 37;
         case 20 -> 43;
         case 21 -> 58;
         case 22 -> 53;
         case 23 -> 46;
         case 24 -> 8;
         case 25 -> 34;
         case 26 -> 44;
         case 27 -> 14;
         case 28 -> 62;
         case 29 -> 40;
         case 30 -> 55;
         case 31 -> 2;
         case 32 -> 47;
         case 33 -> 9;
         case 34 -> 5;
         case 35 -> 48;
         case 36 -> 51;
         case 37 -> 22;
         case 38 -> 25;
         case 39 -> 21;
         case 40 -> 6;
         case 41 -> 50;
         case 42 -> 35;
         case 43 -> 16;
         case 44 -> 60;
         case 45 -> 29;
         case 46 -> 61;
         case 47 -> 49;
         case 48 -> 18;
         case 49 -> 45;
         case 50 -> 33;
         case 51 -> 11;
         case 52 -> 38;
         case 53 -> 59;
         case 54 -> 1;
         case 55 -> 0;
         case 56 -> 24;
         case 57 -> 63;
         case 58 -> 23;
         case 59 -> 15;
         case 60 -> 56;
         case 61 -> 17;
         case 62 -> 7;
         default -> 31;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "1%wd";
      c[1] = "D\u000b.\u0002";
      c[2] = "8vun";
      c[3] = "=ON\u0007YYHoE\bH\u00165wV\u000fA_]";
      c[4] = "\u000f\u0012\u0007\u0007";
      c[5] = boolean.class;
      d[5] = "java/lang/Boolean";
      c[6] = void.class;
      d[6] = "java/lang/Void";
      c[7] = "R\u0019a|m.Y\u0016p3\f R\u001dti";
      c[8] = ".\u007f; \"\u0007uhj_\"y1ng.+\u0018/~y_0\u0004*bg>.\u00144\u0013";
      c[9] = "`I\b]V\u001e>N\t\u0002'>[\u001cDXA\f%\u0017V\fGw";
      c[10] = "m8I4\b(3?Hky9Vm\u00051\u001f:(f\u0017e\u0019Aj,\u0014&\b./$\u001a;y";
      c[11] = "n@9\u0005Ih;\u0005m\u001a3\u001cW\u0003`\u0017J+9G;\u0011TY";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, ih.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(543401221761361L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(543401221761361L, 0L);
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
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(543401221761361L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 234 && var8 != 'S' && var8 != 227 && var8 != 233) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 218) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 208) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 234) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'S') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 227) {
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
         throw new RuntimeException("a/ih" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
