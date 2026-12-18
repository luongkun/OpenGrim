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

class sD implements CharSequence {
   final f4 this$0;
   private static final long a = odd.NS(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[21];
   private static final String[] c = new String[21];

   private sD(f4 var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
   }

   @Override
   public int length() {
      long var1 = a ^ 135807103538451L;
      Wj var3 = a<"ð">(this.this$0, 6609586399776066085L, var1);

      try {
         if (var3 == null) {
            return a<"ð">(this.this$0, 6611194855323865995L, var1);
         }
      } catch (Pl var4) {
         throw a<"Ñ">(var4, 6611230824877371978L, var1);
      }

      return a<"ð">(this.this$0, 6611194855323865995L, var1) + a<"þ">(var3, 6609225910864449363L, var1).length();
   }

   @Override
   public char charAt(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/sD.a J
      // 03: ldc2_w 92502313991064
      // 06: lxor
      // 07: lstore 2
      // 08: iload 1
      // 09: aload 0
      // 0a: ldc2_w -5389615779967708750
      // 0d: lload 2
      // 0e: invokedynamic þ (Ljava/lang/Object;JJ)I bsm=a/sD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: invokestatic java/util/Objects.checkIndex (II)I
      // 16: pop
      // 17: ldc2_w -5389581676310606195
      // 1a: lload 2
      // 1b: invokedynamic Ñ (JJ)Ljava/lang/String; bsm=a/sD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: aload 0
      // 21: getfield a/sD.this$0 La/f4;
      // 24: ldc2_w -5390007850215070546
      // 27: lload 2
      // 28: invokedynamic ð (Ljava/lang/Object;JJ)La/Wj; bsm=a/sD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: astore 5
      // 2f: astore 4
      // 31: aload 5
      // 33: ifnull 66
      // 36: iload 1
      // 37: aload 4
      // 39: ifnull 8f
      // 3c: goto 49
      // 3f: ldc2_w -5389435682490458943
      // 42: lload 2
      // 43: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: aload 0
      // 4a: getfield a/sD.this$0 La/f4;
      // 4d: ldc2_w -5389687644760889347
      // 50: lload 2
      // 51: invokedynamic ð (Ljava/lang/Object;JJ)I bsm=a/sD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: if_icmpge 81
      // 59: goto 66
      // 5c: ldc2_w -5389435682490458943
      // 5f: lload 2
      // 60: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: aload 0
      // 67: getfield a/sD.this$0 La/f4;
      // 6a: ldc2_w -5389871862794309219
      // 6d: lload 2
      // 6e: invokedynamic ð (Ljava/lang/Object;JJ)[I bsm=a/sD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: iload 1
      // 74: iaload
      // 75: i2c
      // 76: ireturn
      // 77: ldc2_w -5389435682490458943
      // 7a: lload 2
      // 7b: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: aload 5
      // 83: ldc2_w -5389823214914838056
      // 86: lload 2
      // 87: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/sD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: invokevirtual java/lang/String.length ()I
      // 8f: istore 6
      // 91: iload 1
      // 92: aload 4
      // 94: ifnull f3
      // 97: aload 0
      // 98: getfield a/sD.this$0 La/f4;
      // 9b: ldc2_w -5389687644760889347
      // 9e: lload 2
      // 9f: invokedynamic ð (Ljava/lang/Object;JJ)I bsm=a/sD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: iload 6
      // a6: iadd
      // a7: if_icmpge e1
      // aa: goto b7
      // ad: ldc2_w -5389435682490458943
      // b0: lload 2
      // b1: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6: athrow
      // b7: aload 5
      // b9: ldc2_w -5389823214914838056
      // bc: lload 2
      // bd: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/sD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2: iload 1
      // c3: aload 0
      // c4: getfield a/sD.this$0 La/f4;
      // c7: ldc2_w -5389687644760889347
      // ca: lload 2
      // cb: invokedynamic ð (Ljava/lang/Object;JJ)I bsm=a/sD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d0: isub
      // d1: invokevirtual java/lang/String.charAt (I)C
      // d4: goto f4
      // d7: ldc2_w -5389435682490458943
      // da: lload 2
      // db: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e0: athrow
      // e1: aload 0
      // e2: getfield a/sD.this$0 La/f4;
      // e5: ldc2_w -5389871862794309219
      // e8: lload 2
      // e9: invokedynamic ð (Ljava/lang/Object;JJ)[I bsm=a/sD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ee: iload 1
      // ef: iload 6
      // f1: isub
      // f2: iaload
      // f3: i2c
      // f4: ireturn
      // try (21 -> 26): 27 a/Pl
      // try (23 -> 37): 38 a/Pl
      // try (31 -> 51): 51 a/Pl
      // try (61 -> 72): 73 a/Pl
      // try (64 -> 90): 90 a/Pl
   }

   @Override
   public CharSequence subSequence(int var1, int var2) {
      long var3 = a ^ 64433348032566L;
      Objects.checkFromToIndex(var1, var2, a<"þ">(this, 8546235308573561372L, var3));
      String var10000 = a<"Ñ">(8546199034896813347L, var3);
      StringBuilder var6 = new StringBuilder(var2 - var1);
      String var5 = var10000;
      int var7 = var1;

      while (true) {
         if (var7 < var2) {
            try {
               var9 = var6;
               if (var5 == null) {
                  break;
               }

               var6.append(a<"þ">(this, var7, 8546537842820699247L, var3));
               var7++;
               if (var5 != null) {
                  continue;
               }
            } catch (Pl var8) {
               throw a<"Ñ">(var8, 8546299881622708079L, var3);
            }
         }

         var9 = var6;
         break;
      }

      return var9.toString();
   }

   @Override
   public String toString() {
      long var1 = a ^ 18627963990L;
      return a<"þ">(this, 0, a<"þ">(this, 7132128571537983100L, var1), 7132957451880959901L, var1).toString();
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
         case 0 -> 33;
         case 1 -> 24;
         case 2 -> 1;
         case 3 -> 45;
         case 4 -> 39;
         case 5 -> 28;
         case 6 -> 16;
         case 7 -> 12;
         case 8 -> 30;
         case 9 -> 9;
         case 10 -> 49;
         case 11 -> 23;
         case 12 -> 31;
         case 13 -> 38;
         case 14 -> 55;
         case 15 -> 26;
         case 16 -> 37;
         case 17 -> 43;
         case 18 -> 25;
         case 19 -> 10;
         case 20 -> 20;
         case 21 -> 19;
         case 22 -> 22;
         case 23 -> 61;
         case 24 -> 40;
         case 25 -> 50;
         case 26 -> 60;
         case 27 -> 54;
         case 28 -> 21;
         case 29 -> 62;
         case 30 -> 6;
         case 31 -> 57;
         case 32 -> 56;
         case 33 -> 18;
         case 34 -> 15;
         case 35 -> 13;
         case 36 -> 44;
         case 37 -> 17;
         case 38 -> 11;
         case 39 -> 47;
         case 40 -> 5;
         case 41 -> 63;
         case 42 -> 27;
         case 43 -> 34;
         case 44 -> 3;
         case 45 -> 7;
         case 46 -> 52;
         case 47 -> 59;
         case 48 -> 46;
         case 49 -> 32;
         case 50 -> 4;
         case 51 -> 2;
         case 52 -> 58;
         case 53 -> 51;
         case 54 -> 35;
         case 55 -> 42;
         case 56 -> 14;
         case 57 -> 41;
         case 58 -> 36;
         case 59 -> 53;
         case 60 -> 8;
         case 61 -> 0;
         case 62 -> 29;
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
      b[0] = ".`\u000e%";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = "EEn\u0003";
      b[3] = "<2\u00141";
      b[4] = "G\u0001p0";
      b[5] = ") %\"N^\"/4m3F1(=$";
      b[6] = "1Q";
      b[7] = "-$\u0002H";
      b[8] = char.class;
      c[8] = "java/lang/Character";
      b[9] = "1P]\r\u0004k:_LBio:Cx\t[r>_H\t";
      b[10] = "!\u0012shB2*\u001db'#<!\u0016f}";
      b[11] = "ChH@L\u0016\u0015fCy\u0011}\u00161\u0015\bM\u0007\u0017tB\u0010";
      b[12] = "92\u0002kM00oZ`37}8<wJ1m4\fw31po\u001ftZ3}cggCqx<\u000eeN}\u0000lW{\n}p;\u000ep\u000bL";
      b[13] = "b<K\r{\u001242@4\u001ey0:LW:\u0019}=\u001dW";
      b[14] = "=\bC+Y_<M\u00143fKJ5B \u0000\u0018j_\u001e*\u0005K\u0006";
      b[15] = "qFx#3N'Hs\u001a]%bR\"bcL`_.";
      b[16] = "s\u0004\u001fK^\u0015zYG@ \r'\u0002\u0015F@i7\u0014GBN\u00005\u0019K:";
      b[17] = ".\u001a\fP7l.B\u001dFGY\u0013\u001c\u001c]zqy@\u0016X)\u001d";
      b[18] = "@jf\u001bc\u0016\u0016dm\"\u0004}S~<Z3\u0014Qs0";
      b[19] = "\u0001@{p_3\b\u001d#{!&8\u001ag<K4CPc?CO\u0002Y#kZ4H] c!";
      b[20] = "\u0013\u001b\r1i?\u001aFU:\u0017(J\u0012\u0012\tkCW\u000bU8y*U\u0006Y@*%Z\u0010Y:}|K\u0015h";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, sD.class.getClassLoader());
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
            var12 = b(751176425997305L, 0L);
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
            var23 = b(751176425997305L, 0L);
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
            var23 = b(751176425997305L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 240 && var8 != 'p' && var8 != 214 && var8 != 'V') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 254) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 209) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 240) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'p') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 214) {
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
         throw new RuntimeException("a/sD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
