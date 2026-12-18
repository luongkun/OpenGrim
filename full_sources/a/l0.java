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

class l0 extends lN {
   private final N3<?> x;
   private final long G;
   private final WA W;
   private final Object r;
   private final I8 J;
   private long N;
   private double A;
   private double p;
   private double y;
   private boolean X;
   private LH h;
   private Uj j;
   private final CFF c;
   private static final long a = odd.KT(MethodHandles.lookup().lookupClass());
   private static final long D;
   private static final Object[] H = new Object[28];
   private static final String[] ab = new String[28];

   l0(R5 var1, N3 var2, long var3, Uj var5, WA var6, WA var7, long var8, Object var10, I8 var11) {
      var8 = a ^ var8;
      long var12 = var8 ^ 33651842944614L;
      Objects.requireNonNull(var1);
      super(var5, var7, d<"e">(var1, 4533179544986896760L, var8), var2.e(new Object[0]), var12, null);
      this.X = (boolean)((int)D);
      this.c = new CFF();
      this.x = var2;
      this.G = var3;
      this.W = var6;
      this.r = var10;
      this.J = var11;
      this.j = d<"ä">(var5, 4533758722673809556L, var8);
   }

   void i(Object[] param1) {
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
      // 0c: getstatic a/l0.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 100001501260208
      // 17: lxor
      // 18: lstore 4
      // 1a: dup2
      // 1b: ldc2_w 13959498869101
      // 1e: lxor
      // 1f: lstore 6
      // 21: pop2
      // 22: ldc2_w -7578858505696504081
      // 25: lload 2
      // 26: invokedynamic û (JJ)[Ljava/lang/String; bsm=a/l0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: astore 8
      // 2d: aload 0
      // 2e: aload 8
      // 30: ifnonnull 8d
      // 33: ldc2_w -7578766604089898749
      // 36: lload 2
      // 37: invokedynamic e (Ljava/lang/Object;JJ)La/WA; bsm=a/l0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: bipush 0
      // 3d: anewarray 59
      // 40: ldc2_w -7579382514200728840
      // 43: lload 2
      // 44: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/l0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: ifne 8c
      // 4c: goto 59
      // 4f: ldc2_w -7579233680509822920
      // 52: lload 2
      // 53: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/l0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: aload 0
      // 5a: getfield a/l0.W La/WA;
      // 5d: bipush 0
      // 5e: lload 4
      // 60: bipush 2
      // 61: anewarray 59
      // 64: dup_x2
      // 65: dup_x2
      // 66: pop
      // 67: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6a: bipush 1
      // 6b: swap
      // 6c: aastore
      // 6d: dup_x1
      // 6e: swap
      // 6f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 72: bipush 0
      // 73: swap
      // 74: aastore
      // 75: ldc2_w -7579446832048277269
      // 78: lload 2
      // 79: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)La/WA; bsm=a/l0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: pop
      // 7f: goto 8c
      // 82: ldc2_w -7579233680509822920
      // 85: lload 2
      // 86: invokedynamic û (Ljava/lang/Object;JJ)La/Pl; bsm=a/l0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: athrow
      // 8c: aload 0
      // 8d: lload 6
      // 8f: bipush 1
      // 90: anewarray 59
      // 93: dup_x2
      // 94: dup_x2
      // 95: pop
      // 96: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 99: bipush 0
      // 9a: swap
      // 9b: aastore
      // 9c: ldc2_w -7578832017230566166
      // 9f: lload 2
      // a0: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/l0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: return
      // try (26 -> 38): 39 a/Pl
      // try (29 -> 66): 67 a/Pl
   }

   void O(Object[] var1) {
      long var2 = (Long)var1[0];
      gM var4 = (gM)var1[1];
      var2 = a ^ var2;
      long var10001 = var2 ^ 33127688352549L;
      int var5 = (int)((var2 ^ 33127688352549L) >>> 48);
      int var6 = (int)((var2 ^ 33127688352549L) << 16 >>> 32);
      int var7 = (int)(var10001 << 48 >>> 48);
      long var8 = var2 ^ 115682267357044L;
      d<"ä">(this.j, 7377579136683366393L, var2);
      d<"ä">(d<"e">(this, 7377433319392754096L, var2), new Object[]{var8}, 7377688978537956906L, var2);
      this.j = d<"ä">(d<"e">(this, 7377616705814330705L, var2), 7377179635738886174L, var2);
      this.h = new LH((short)var5, var4, var6, this.J, this.j, var7, d<"e">(this, 7377433319392754096L, var2), this.c, this.r);
   }

   @Override
   void D(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 134457527951134L;
      d<"ä">(this.x, new Object[]{var4, this}, 2472734132740698169L, var2);
   }

   static {
      c();
      long var0 = a ^ 73224487265195L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 4294971390162471310L;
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
      D = var7;
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (ab[var4] != null) {
         return var4;
      }

      Object var5 = H[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 21;
         case 1 -> 20;
         case 2 -> 41;
         case 3 -> 5;
         case 4 -> 53;
         case 5 -> 63;
         case 6 -> 11;
         case 7 -> 50;
         case 8 -> 36;
         case 9 -> 12;
         case 10 -> 19;
         case 11 -> 38;
         case 12 -> 27;
         case 13 -> 37;
         case 14 -> 34;
         case 15 -> 46;
         case 16 -> 57;
         case 17 -> 62;
         case 18 -> 2;
         case 19 -> 54;
         case 20 -> 9;
         case 21 -> 43;
         case 22 -> 30;
         case 23 -> 24;
         case 24 -> 31;
         case 25 -> 52;
         case 26 -> 56;
         case 27 -> 22;
         case 28 -> 25;
         case 29 -> 18;
         case 30 -> 15;
         case 31 -> 10;
         case 32 -> 28;
         case 33 -> 35;
         case 34 -> 42;
         case 35 -> 61;
         case 36 -> 4;
         case 37 -> 29;
         case 38 -> 33;
         case 39 -> 16;
         case 40 -> 48;
         case 41 -> 39;
         case 42 -> 47;
         case 43 -> 23;
         case 44 -> 32;
         case 45 -> 6;
         case 46 -> 0;
         case 47 -> 13;
         case 48 -> 45;
         case 49 -> 55;
         case 50 -> 60;
         case 51 -> 8;
         case 52 -> 51;
         case 53 -> 44;
         case 54 -> 26;
         case 55 -> 59;
         case 56 -> 58;
         case 57 -> 7;
         case 58 -> 14;
         case 59 -> 40;
         case 60 -> 49;
         case 61 -> 3;
         case 62 -> 17;
         default -> 1;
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

      ab[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      H[0] = "\u001a+D[";
      H[1] = void.class;
      ab[1] = "java/lang/Void";
      H[2] = "\u0011*\u0015c";
      H[3] = "K#&;DB>\u0003-4U\r_\r&?QW+";
      H[4] = "KVx\u0006";
      H[5] = "1TJ\u0003I\u001bDtA\fXT%zJ\u0007\\\u000eQ";
      H[6] = boolean.class;
      ab[6] = "java/lang/Boolean";
      H[7] = "z;@\u0005";
      H[8] = "\f\\Q\u0010";
      H[9] = "oz\u007f$rf\u001aZt+c)gBg,j`\u000f";
      H[10] = "~X\u007f,\u000bm\u000bxt#\u001a\"jv\u007f(\u001ex\u001e";
      H[11] = "T3\u000b7=\u0003!\u0013\u00008,L@\u001d\u000b3(\u00164";
      H[12] = "\u0000sr\u0017O";
      H[13] = "o\fYw";
      H[14] = "pdCU>\u000f\u0005DHZ/@dJCQ+\u001a\u0010";
      H[15] = "$\u0016\u0007<\u0000}/\u0019\u0016sas$\u0012\u0012)";
      H[16] = "H5qVLf\u0013np\u001c\"@r=9M]b\u0011a&C@\u0005H5qVLf\u0013np\u001c\"";
      H[17] = "\u00168Zl!L\u0010~\f`Q\u0015+q\u0000j.\u001cR/Zea";
      H[18] = "F.&#\u001f%M*`rr,w%..\r,\u0014y1 \u0010K\u000fd>\"\u0002+\u0013h0N";
      H[19] = "G/`\u0010\u0017N\u001ctaZyk}'(\u000b\u0006J\u001e{7\u0005\u001b-Azb\u000fBL\u0003f<\u0002y";
      H[20] = "_$\u000ey~a]~\t\u00011\u000bBj\u000fm0k^f\u0001\u0001";
      H[21] = "})\u0005Drl\u007f=\u0007K\r5Gn\u0016]b\"!7\u0006Ab\\{#\u001cIs:\"3\u0000I\r";
      H[22] = "9y\u001f6e{b\"\u001e|\u000bw\u0003qW-t\u007f`-H#i\u0018{0G!{xg<IM";
      H[23] = "\u007f8-)t;},/&\u000bmE&q(s5/$+/";
      H[24] = "O,(;\u0014\u0014Ij~7dmrks \tVB)*6\u0015/";
      H[25] = "U,\u0002t\u0002\u0003Wv\u0005\fyiU,\u0002t\u0002\u0003Wv\u0005\f";
      H[26] = "A J1NiC4H>14{a\u0011iJ7\u0018:Jh\u0000";
      H[27] = "S!]\u0005;.Q5_\nD@ikM\u0007;y\n7R\t&\u001e\u0011*]\u000b4~\r&Sg";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = H[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(ab[var4], false, l0.class.getClassLoader());
            H[var4] = var5;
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
      Object var5 = H[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = ab[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            H[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  H[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(1071714586417945L, 0L);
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
      Object var5 = H[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = ab[var4];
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
            H[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(1071714586417945L, 0L);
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
                  H[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(1071714586417945L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'e' && var8 != 201 && var8 != 233 && var8 != 204) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)H[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 228) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 251) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)H[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'e') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 201) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 233) {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/l0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
