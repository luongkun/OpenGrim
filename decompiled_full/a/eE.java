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

class eE implements C_ {
   private long I;
   private NG m;
   final xC val$owner;
   final jW val$item;
   final C0c val$target;
   final aZ val$reactionTimer;
   final long val$timeoutMs;
   final Ab this$0;
   private static final long a = odd.RD(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[7];
   private static final String[] d = new String[7];

   eE(long var1, Ab var3, xC var4, jW var5, C0c var6, aZ var7, long var8) {
      var1 = a ^ var1;
      this.val$owner = var4;
      this.val$item = var5;
      this.val$target = var6;
      this.val$reactionTimer = var7;
      this.val$timeoutMs = var8;
      Objects.requireNonNull(var3);
      this.this$0 = var3;
      super();
      this.I = b;
   }

   @Override
   public cL w(mN param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/eE.a J
      // 003: ldc2_w 11948945928948
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 78835351013168
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w 6622952020203878058
      // 014: lload 2
      // 015: invokedynamic Ñ (JJ)[La/AY; bsm=a/eE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: astore 6
      // 01c: aload 0
      // 01d: aload 6
      // 01f: ifnonnull 08b
      // 022: getfield a/eE.I J
      // 025: lconst_0
      // 026: lcmp
      // 027: ifge 08a
      // 02a: goto 037
      // 02d: ldc2_w 6623026116439944921
      // 030: lload 2
      // 031: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/eE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: athrow
      // 037: aload 0
      // 038: aload 1
      // 039: invokevirtual a/mN.P8 ()J
      // 03c: putfield a/eE.I J
      // 03f: aload 0
      // 040: aload 0
      // 041: getfield a/eE.this$0 La/Ab;
      // 044: aload 0
      // 045: getfield a/eE.val$owner La/xC;
      // 048: aload 0
      // 049: getfield a/eE.val$item La/jW;
      // 04c: aload 0
      // 04d: getfield a/eE.val$target La/C0c;
      // 050: aload 0
      // 051: getfield a/eE.val$reactionTimer La/aZ;
      // 054: lload 4
      // 056: bipush 5
      // 057: anewarray 4
      // 05a: dup_x2
      // 05b: dup_x2
      // 05c: pop
      // 05d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 060: bipush 4
      // 061: swap
      // 062: aastore
      // 063: dup_x1
      // 064: swap
      // 065: bipush 3
      // 066: swap
      // 067: aastore
      // 068: dup_x1
      // 069: swap
      // 06a: bipush 2
      // 06b: swap
      // 06c: aastore
      // 06d: dup_x1
      // 06e: swap
      // 06f: bipush 1
      // 070: swap
      // 071: aastore
      // 072: dup_x1
      // 073: swap
      // 074: bipush 0
      // 075: swap
      // 076: aastore
      // 077: invokevirtual a/Ab.U ([Ljava/lang/Object;)La/NG;
      // 07a: putfield a/eE.m La/NG;
      // 07d: goto 08a
      // 080: ldc2_w 6623026116439944921
      // 083: lload 2
      // 084: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/eE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: aload 0
      // 08b: aload 6
      // 08d: ifnonnull 0ec
      // 090: getfield a/eE.m La/NG;
      // 093: invokevirtual a/NG.i ()Z
      // 096: ifne 0eb
      // 099: goto 0a6
      // 09c: ldc2_w 6623026116439944921
      // 09f: lload 2
      // 0a0: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/eE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: aload 1
      // 0a7: invokevirtual a/mN.P8 ()J
      // 0aa: aload 0
      // 0ab: getfield a/eE.I J
      // 0ae: lsub
      // 0af: aload 0
      // 0b0: getfield a/eE.val$timeoutMs J
      // 0b3: lcmp
      // 0b4: aload 6
      // 0b6: ifnonnull 104
      // 0b9: goto 0c6
      // 0bc: ldc2_w 6623026116439944921
      // 0bf: lload 2
      // 0c0: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/eE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: ifle 0eb
      // 0c9: goto 0d6
      // 0cc: ldc2_w 6623026116439944921
      // 0cf: lload 2
      // 0d0: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/eE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: athrow
      // 0d6: aload 0
      // 0d7: getfield a/eE.m La/NG;
      // 0da: invokevirtual a/NG.O ()V
      // 0dd: getstatic a/cL.O La/cL;
      // 0e0: areturn
      // 0e1: ldc2_w 6623026116439944921
      // 0e4: lload 2
      // 0e5: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/eE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: aload 0
      // 0ec: getfield a/eE.m La/NG;
      // 0ef: aload 6
      // 0f1: ifnonnull 119
      // 0f4: invokevirtual a/NG.i ()Z
      // 0f7: goto 104
      // 0fa: ldc2_w 6623026116439944921
      // 0fd: lload 2
      // 0fe: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/eE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: athrow
      // 104: ifne 115
      // 107: getstatic a/cL.n La/cL;
      // 10a: areturn
      // 10b: ldc2_w 6623026116439944921
      // 10e: lload 2
      // 10f: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/eE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: aload 0
      // 116: getfield a/eE.m La/NG;
      // 119: invokevirtual a/NG.O ()Z
      // 11c: ifeq 12f
      // 11f: getstatic a/cL.T La/cL;
      // 122: goto 132
      // 125: ldc2_w 6623026116439944921
      // 128: lload 2
      // 129: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/eE.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: athrow
      // 12f: getstatic a/cL.O La/cL;
      // 132: areturn
      // try (14 -> 21): 22 a/Pl
      // try (17 -> 73): 74 a/Pl
      // try (79 -> 84): 85 a/Pl
      // try (81 -> 99): 100 a/Pl
      // try (89 -> 105): 106 a/Pl
      // try (104 -> 115): 115 a/Pl
      // try (120 -> 124): 125 a/Pl
      // try (129 -> 132): 132 a/Pl
      // try (138 -> 142): 142 a/Pl
   }

   static {
      a();
      long var0 = a ^ 13662290212088L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 2491344659919116402L;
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
         case 0 -> 38;
         case 1 -> 47;
         case 2 -> 28;
         case 3 -> 57;
         case 4 -> 37;
         case 5 -> 54;
         case 6 -> 59;
         case 7 -> 43;
         case 8 -> 21;
         case 9 -> 7;
         case 10 -> 8;
         case 11 -> 14;
         case 12 -> 40;
         case 13 -> 12;
         case 14 -> 48;
         case 15 -> 46;
         case 16 -> 55;
         case 17 -> 29;
         case 18 -> 23;
         case 19 -> 6;
         case 20 -> 52;
         case 21 -> 20;
         case 22 -> 26;
         case 23 -> 15;
         case 24 -> 56;
         case 25 -> 22;
         case 26 -> 24;
         case 27 -> 32;
         case 28 -> 2;
         case 29 -> 18;
         case 30 -> 60;
         case 31 -> 10;
         case 32 -> 39;
         case 33 -> 62;
         case 34 -> 9;
         case 35 -> 41;
         case 36 -> 42;
         case 37 -> 3;
         case 38 -> 61;
         case 39 -> 17;
         case 40 -> 30;
         case 41 -> 5;
         case 42 -> 1;
         case 43 -> 25;
         case 44 -> 44;
         case 45 -> 35;
         case 46 -> 31;
         case 47 -> 63;
         case 48 -> 58;
         case 49 -> 4;
         case 50 -> 53;
         case 51 -> 0;
         case 52 -> 33;
         case 53 -> 51;
         case 54 -> 36;
         case 55 -> 50;
         case 56 -> 27;
         case 57 -> 49;
         case 58 -> 19;
         case 59 -> 45;
         case 60 -> 13;
         case 61 -> 34;
         case 62 -> 16;
         default -> 11;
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
      c[0] = "\u001f8\u007f ";
      c[1] = "nxo\u001b";
      c[2] = " \u0002/(";
      c[3] = "0[\u0016\u007fnUP";
      c[4] = "Y9\u001dt8GR6\f;YIY=\ba";
      c[5] = "~\u000b\u001bH/&<\f\u000f\nP\u0003GJZ^=8$A\u0007\u000f5H";
      c[6] = "\u001b-tr*}\u001fw~\u0018&\u0006\u0018)\u007fsuh\u0018h#&O?\u0019!$\"!?X}q\u0018";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, eE.class.getClassLoader());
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
            var12 = b(346451447210843L, 0L);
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
            var23 = b(346451447210843L, 0L);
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
            var23 = b(346451447210843L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 245 && var8 != 'V' && var8 != 'b' && var8 != 'E') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'n') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 209) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 245) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'V') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'b') {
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
         throw new RuntimeException("a/eE" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
