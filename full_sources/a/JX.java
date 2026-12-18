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
import org.jspecify.annotations.Nullable;

class JX implements GT {
   private int o;
   private @Nullable OB l;
   final OV this$0;
   private static final long a = odd.TX(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[19];
   private static final String[] c = new String[19];

   private JX(OV var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
   }

   @Override
   public void h(CJ2 param1, float param2, float param3, float param4, float param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/JX.a J
      // 003: ldc2_w 58332525939577
      // 006: lxor
      // 007: lstore 6
      // 009: lload 6
      // 00b: dup2
      // 00c: ldc2_w 125322344341491
      // 00f: lxor
      // 010: lstore 8
      // 012: pop2
      // 013: ldc2_w -6057574377654154703
      // 016: lload 6
      // 018: invokedynamic Ì (JJ)I bsm=a/JX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: istore 10
      // 01f: aload 1
      // 020: aconst_null
      // 021: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 024: checkcast a/CJ2
      // 027: ldc2_w -6057529399975606235
      // 02a: lload 6
      // 02c: invokedynamic Á (Ljava/lang/Object;JJ)La/OB; bsm=a/JX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: aload 0
      // 032: getfield a/JX.l La/OB;
      // 035: if_acmpeq 05b
      // 038: new java/lang/IllegalArgumentException
      // 03b: dup
      // 03c: aload 1
      // 03d: ldc2_w -6057529399975606235
      // 040: lload 6
      // 042: invokedynamic Á (Ljava/lang/Object;JJ)La/OB; bsm=a/JX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 04a: pop
      // 04b: aconst_null
      // 04c: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 04f: athrow
      // 050: ldc2_w -6057441788171218984
      // 053: lload 6
      // 055: invokedynamic Ì (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/JX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: athrow
      // 05b: fload 4
      // 05d: iload 10
      // 05f: ifeq 085
      // 062: fconst_0
      // 063: fcmpl
      // 064: iflt 0ef
      // 067: goto 075
      // 06a: ldc2_w -6057441788171218984
      // 06d: lload 6
      // 06f: invokedynamic Ì (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/JX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: fload 4
      // 077: goto 085
      // 07a: ldc2_w -6057441788171218984
      // 07d: lload 6
      // 07f: invokedynamic Ì (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/JX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: athrow
      // 085: ldc Infinity
      // 087: iload 10
      // 089: ifeq 0c2
      // 08c: fcmpg
      // 08d: ifge 0ef
      // 090: goto 09e
      // 093: ldc2_w -6057441788171218984
      // 096: lload 6
      // 098: invokedynamic Ì (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/JX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: fload 5
      // 0a0: iload 10
      // 0a2: ifeq 0d6
      // 0a5: goto 0b3
      // 0a8: ldc2_w -6057441788171218984
      // 0ab: lload 6
      // 0ad: invokedynamic Ì (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/JX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: fconst_0
      // 0b4: goto 0c2
      // 0b7: ldc2_w -6057441788171218984
      // 0ba: lload 6
      // 0bc: invokedynamic Ì (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/JX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: athrow
      // 0c2: fcmpl
      // 0c3: iflt 0ef
      // 0c6: fload 5
      // 0c8: goto 0d6
      // 0cb: ldc2_w -6057441788171218984
      // 0ce: lload 6
      // 0d0: invokedynamic Ì (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/JX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: athrow
      // 0d6: ldc Infinity
      // 0d8: fcmpg
      // 0d9: iload 10
      // 0db: ifeq 141
      // 0de: iflt 109
      // 0e1: goto 0ef
      // 0e4: ldc2_w -6057441788171218984
      // 0e7: lload 6
      // 0e9: invokedynamic Ì (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/JX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: athrow
      // 0ef: new java/lang/IllegalArgumentException
      // 0f2: dup
      // 0f3: fload 4
      // 0f5: fload 5
      // 0f7: pop
      // 0f8: pop
      // 0f9: aconst_null
      // 0fa: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0fd: athrow
      // 0fe: ldc2_w -6057441788171218984
      // 101: lload 6
      // 103: invokedynamic Ì (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/JX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: athrow
      // 109: aload 0
      // 10a: getfield a/JX.this$0 La/OV;
      // 10d: aload 1
      // 10e: aload 0
      // 10f: getfield a/JX.o I
      // 112: bipush 1
      // 113: lload 8
      // 115: bipush 4
      // 116: anewarray 4
      // 119: dup_x2
      // 11a: dup_x2
      // 11b: pop
      // 11c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11f: bipush 3
      // 120: swap
      // 121: aastore
      // 122: dup_x1
      // 123: swap
      // 124: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 127: bipush 2
      // 128: swap
      // 129: aastore
      // 12a: dup_x1
      // 12b: swap
      // 12c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 12f: bipush 1
      // 130: swap
      // 131: aastore
      // 132: dup_x1
      // 133: swap
      // 134: bipush 0
      // 135: swap
      // 136: aastore
      // 137: ldc2_w -6059512228728974289
      // 13a: lload 6
      // 13c: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/JX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: istore 11
      // 143: iload 11
      // 145: bipush 4
      // 146: imul
      // 147: istore 12
      // 149: aload 0
      // 14a: getfield a/JX.this$0 La/OV;
      // 14d: ldc2_w -6057342413747120663
      // 150: lload 6
      // 152: invokedynamic ø (Ljava/lang/Object;JJ)[F bsm=a/JX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: iload 12
      // 159: bipush 0
      // 15a: iadd
      // 15b: fload 2
      // 15c: fastore
      // 15d: aload 0
      // 15e: getfield a/JX.this$0 La/OV;
      // 161: ldc2_w -6057342413747120663
      // 164: lload 6
      // 166: invokedynamic ø (Ljava/lang/Object;JJ)[F bsm=a/JX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: iload 12
      // 16d: bipush 1
      // 16e: iadd
      // 16f: fload 3
      // 170: fastore
      // 171: aload 0
      // 172: getfield a/JX.this$0 La/OV;
      // 175: ldc2_w -6057342413747120663
      // 178: lload 6
      // 17a: invokedynamic ø (Ljava/lang/Object;JJ)[F bsm=a/JX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: iload 12
      // 181: bipush 2
      // 182: iadd
      // 183: fload 4
      // 185: fastore
      // 186: aload 0
      // 187: getfield a/JX.this$0 La/OV;
      // 18a: ldc2_w -6057342413747120663
      // 18d: lload 6
      // 18f: invokedynamic ø (Ljava/lang/Object;JJ)[F bsm=a/JX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: iload 12
      // 196: bipush 3
      // 197: iadd
      // 198: fload 5
      // 19a: fastore
      // 19b: ldc2_w -6059587537767340995
      // 19e: lload 6
      // 1a0: invokedynamic Ì (JJ)Z bsm=a/JX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: ifeq 1c5
      // 1a8: iinc 10 1
      // 1ab: iload 10
      // 1ad: ldc2_w -6059399723237623761
      // 1b0: lload 6
      // 1b2: invokedynamic Ì (IJJ)V bsm=a/JX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: goto 1c5
      // 1ba: ldc2_w -6057441788171218984
      // 1bd: lload 6
      // 1bf: invokedynamic Ì (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/JX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: athrow
      // 1c5: return
      // try (14 -> 35): 35 java/lang/IllegalArgumentException
      // try (39 -> 45): 46 java/lang/IllegalArgumentException
      // try (42 -> 51): 52 java/lang/IllegalArgumentException
      // try (56 -> 61): 62 java/lang/IllegalArgumentException
      // try (59 -> 69): 70 java/lang/IllegalArgumentException
      // try (66 -> 75): 76 java/lang/IllegalArgumentException
      // try (80 -> 83): 84 java/lang/IllegalArgumentException
      // try (88 -> 93): 94 java/lang/IllegalArgumentException
      // try (92 -> 107): 107 java/lang/IllegalArgumentException
      // try (152 -> 201): 202 java/lang/IllegalArgumentException
   }

   static {
      a();
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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
         case 0 -> 13;
         case 1 -> 6;
         case 2 -> 55;
         case 3 -> 54;
         case 4 -> 62;
         case 5 -> 15;
         case 6 -> 21;
         case 7 -> 4;
         case 8 -> 22;
         case 9 -> 11;
         case 10 -> 44;
         case 11 -> 36;
         case 12 -> 50;
         case 13 -> 18;
         case 14 -> 2;
         case 15 -> 63;
         case 16 -> 8;
         case 17 -> 58;
         case 18 -> 26;
         case 19 -> 28;
         case 20 -> 0;
         case 21 -> 39;
         case 22 -> 5;
         case 23 -> 43;
         case 24 -> 38;
         case 25 -> 3;
         case 26 -> 59;
         case 27 -> 42;
         case 28 -> 29;
         case 29 -> 35;
         case 30 -> 1;
         case 31 -> 34;
         case 32 -> 53;
         case 33 -> 46;
         case 34 -> 23;
         case 35 -> 10;
         case 36 -> 32;
         case 37 -> 14;
         case 38 -> 52;
         case 39 -> 7;
         case 40 -> 33;
         case 41 -> 61;
         case 42 -> 41;
         case 43 -> 16;
         case 44 -> 57;
         case 45 -> 40;
         case 46 -> 37;
         case 47 -> 45;
         case 48 -> 25;
         case 49 -> 47;
         case 50 -> 51;
         case 51 -> 19;
         case 52 -> 9;
         case 53 -> 56;
         case 54 -> 24;
         case 55 -> 60;
         case 56 -> 30;
         case 57 -> 27;
         case 58 -> 20;
         case 59 -> 17;
         case 60 -> 48;
         case 61 -> 49;
         case 62 -> 31;
         default -> 12;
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
      b[0] = "m\u0013P\u001d";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = "W\t)9'";
      b[3] = "~0]g";
      b[4] = "e`.?";
      b[5] = "\"QB\u0000G\f)^SO \f$US\u0000\u0005!:WA\f\f\u000e<uL\u0002\f\u0010<Y[\u000f";
      b[6] = "z\u001d";
      b[7] = "v-\u0003\u0014";
      b[8] = boolean.class;
      c[8] = "java/lang/Boolean";
      b[9] = "\u0010\fQu\u0002(e,Zz\u0013g\u0004\"Qq\u0017=p";
      b[10] = void.class;
      c[10] = "java/lang/Void";
      b[11] = "D|AC,(OsP\fM&DxTV";
      b[12] = "\u0002dr\u000b2/@(.1o\u0016Af\u007fLjp\u0003\"~1";
      b[13] = "&;0N5\u007ff%n\u001e\u0005^\u001fo>\u0013?{x/}\u0013z\u0007";
      b[14] = "q\u0002\u0011\u0013UzvI\u0016\u001a(mKH\u0017@JipH\u0017FT\u0004p\tU\u001aE?p\tS\u0004(";
      b[15] = "11V;]Es}\n\u0001#|2<\u0004dR\u0005ma\u0002|";
      b[16] = "s64-| uj>d\u0018*Nicst+#4(,}J";
      b[17] = "wH\u001c\u0000L\u000f5\u0004@:\u000e6v\u0010\u001b_\u001fQ*\t\nXrJw\u0014\r\\\u0014\b3\u0015p";
      b[18] = "e\bOK0\u0013'D\u0013q^*&\nB\fhLdNCq1\u00124\u0005QOqJ0U#";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, JX.class.getClassLoader());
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
            var12 = b(802864040414556L, 0L);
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
            var23 = b(802864040414556L, 0L);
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
            var23 = b(802864040414556L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 248 && var8 != 197 && var8 != 'I' && var8 != 216) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 193) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 204) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 248) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 197) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'I') {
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
         throw new RuntimeException("a/JX" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
