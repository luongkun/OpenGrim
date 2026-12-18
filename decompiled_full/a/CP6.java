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
import java.util.List;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

class CP6 {
   final PC<?> p;
   final Object H;
   final Uj n;
   final long k;
   final CPM[] S;
   final List<CPM> F;
   boolean g;
   boolean R;
   int e;
   final ld this$0;
   private static final long a = odd.qT(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[25];
   private static final String[] d = new String[25];

   CP6(ld var1, PC var2, Object var3, long var4, Uj var6, long var7, char var9) {
      long var10 = (var4 << 16 | (long)var9 << 48 >>> 48) ^ a;
      long var12 = var10 ^ 48053181171508L;
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
      this.p = var2;
      String[] var10000 = a<"M">(8193777047992392750L, var10);
      this.H = var3;
      this.n = var6;
      this.k = var7;
      this.S = new CPM[a<"i">(a<"i">(var2, 8193736507745698925L, var10), 8193548675557265114L, var10).size()];
      this.F = new ArrayList<>(this.S.length);
      Object var15 = a<"i">(var2, 8193272708901177065L, var10).cast(var3);
      int var16 = 0;
      String[] var14 = var10000;

      while (var16 < this.S.length) {
         HQ var17 = a<"i">(var2, var15, var16, 8193238673347840487L, var10);
         this.S[var16] = new CPM(
            var1,
            this,
            var16,
            var12,
            var17,
            a<"i">((CNr)a<"i">(a<"i">(var2, 8193736507745698925L, var10), 8193548675557265114L, var10).get(var16), 8193653386886787569L, var10)
         );
         var16++;
         if (var14 != null) {
            break;
         }
      }
   }

   void s(Object[] param1) {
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
      // 0c: getstatic a/CP6.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 5805827894258826506
      // 15: lload 2
      // 16: invokedynamic M (JJ)[Ljava/lang/String; bsm=a/CP6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: aload 4
      // 20: ifnonnull 4c
      // 23: getfield a/CP6.g Z
      // 26: ifne 5f
      // 29: goto 36
      // 2c: ldc2_w 5805511469859337567
      // 2f: lload 2
      // 30: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/CP6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: getstatic a/CP6.b J
      // 3a: l2i
      // 3b: putfield a/CP6.g Z
      // 3e: aload 0
      // 3f: goto 4c
      // 42: ldc2_w 5805511469859337567
      // 45: lload 2
      // 46: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/CP6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: getfield a/CP6.this$0 La/ld;
      // 4f: ldc2_w 5805416096364893429
      // 52: lload 2
      // 53: invokedynamic f (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/CP6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: aload 0
      // 59: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 5e: pop
      // 5f: return
      // try (16 -> 21): 22 a/Pl
      // try (19 -> 31): 32 a/Pl
   }

   void l(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 110693028584523L;
      this.R = (boolean)((int)b);
      a<"i">(this, new Object[]{var4}, 548830979002669264L, var2);
   }

   static {
      a();
      long var0 = a ^ 79926101986453L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -5016310842497599488L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var7 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      b = var7;
   }

   private static Pl a(Pl var0) {
      return var0;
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
         case 0 -> 7;
         case 1 -> 54;
         case 2 -> 4;
         case 3 -> 63;
         case 4 -> 58;
         case 5 -> 29;
         case 6 -> 6;
         case 7 -> 46;
         case 8 -> 19;
         case 9 -> 56;
         case 10 -> 52;
         case 11 -> 30;
         case 12 -> 33;
         case 13 -> 21;
         case 14 -> 1;
         case 15 -> 44;
         case 16 -> 49;
         case 17 -> 14;
         case 18 -> 25;
         case 19 -> 18;
         case 20 -> 22;
         case 21 -> 28;
         case 22 -> 12;
         case 23 -> 60;
         case 24 -> 61;
         case 25 -> 31;
         case 26 -> 3;
         case 27 -> 39;
         case 28 -> 50;
         case 29 -> 51;
         case 30 -> 2;
         case 31 -> 41;
         case 32 -> 37;
         case 33 -> 10;
         case 34 -> 27;
         case 35 -> 38;
         case 36 -> 34;
         case 37 -> 43;
         case 38 -> 59;
         case 39 -> 13;
         case 40 -> 0;
         case 41 -> 32;
         case 42 -> 16;
         case 43 -> 55;
         case 44 -> 15;
         case 45 -> 47;
         case 46 -> 20;
         case 47 -> 57;
         case 48 -> 8;
         case 49 -> 26;
         case 50 -> 53;
         case 51 -> 11;
         case 52 -> 35;
         case 53 -> 36;
         case 54 -> 62;
         case 55 -> 24;
         case 56 -> 40;
         case 57 -> 48;
         case 58 -> 9;
         case 59 -> 5;
         case 60 -> 23;
         case 61 -> 17;
         case 62 -> 42;
         default -> 45;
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
      c[0] = "N\u000f$0";
      c[1] = "\u000fhC\u001d:7\u0011`YRX+\u0016}";
      c[2] = "V@\u001aea";
      c[3] = "!\b-\n";
      c[4] = ".'\u001d\u000f";
      c[5] = "t*\u007f\u001c";
      c[6] = "w\u0007-\u0014O'\u0002'&\u001b^h\u007f?5\u001cW!\u0017";
      c[7] = "\u001a\"<O\f\u0006\u0011--\u0000m\b\u001a&)Z";
      c[8] = int.class;
      d[8] = "java/lang/Integer";
      c[9] = "T\\BD";
      c[10] = "mf\t]\\\u0003fi\u0018\u00121\u0003ft\f";
      c[11] = "j!\u0010'3";
      c[12] = "Zj,y";
      c[13] = "\r\u0014Wm";
      c[14] = "T|U~^\u0010!\\^qO_@RUzK\u00054";
      c[15] = void.class;
      d[15] = "java/lang/Void";
      c[16] = "\u0019/LDGb^1NE9k#cI\u001cK(B \u001eEU\u0010\u001e,\u0001\u0017Aq\u001fd\u001fY9.B8\u001d\\V}@.\u0014&";
      c[17] = "\u0017<\fh1HP\"\u000eiO@-r\f4%XKsUd+:";
      c[18] = "2I\u0003Z*Ue\u001bWZEh\u0003\u000e\u0001C~J\u007f\u0000\u0002\u001e";
      c[19] = "K\\\u0016B-H\u0004\u0018\u000e\u0012\u0013U{\bJCu\u0016K\u0019K\u001ac.\u0012\u0001\n\u0019wJC\u001b\u001c\u0011\u0013";
      c[20] = "E@kv\u001cD\n\u0004s&\"KuMau_B\b\f`wM\"E\u001664B_\u0004\u00174&\"";
      c[21] = "\u0003Dz\u0018xL\u001c\u001e~b-Og\u0000y\u0003rA\u001b\u000ez^I";
      c[22] = "Q vljwU<|pSr\u0012G)/?n\u0016)~/4kh";
      c[23] = "\u000e\u001f\u0001\u001e@RI\u0001\u0003\u001f>m4\n\u0006\u0018D\u0011]\u0015\\\u001c>";
      c[24] = "h? \u0011H\u0011)8q\u0016).Se=IX\u001e+3!\u0007Wl";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, CP6.class.getClassLoader());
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
            var12 = b(510853840659085L, 0L);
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
            var23 = b(510853840659085L, 0L);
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
            var23 = b(510853840659085L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'f' && var8 != 'H' && var8 != 225 && var8 != 235) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'i') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'M') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'f') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'H') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 225) {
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
         throw new RuntimeException("a/CP6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
