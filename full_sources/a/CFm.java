package a;

import java.lang.foreign.MemorySegment;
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

class CFm implements wh {
   private final byte[] g;
   private static final long a = odd.eT(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[20];
   private static final String[] c = new String[20];

   CFm(byte[] var1) {
      this.g = Objects.requireNonNull(var1, null);
   }

   @Override
   public long z(long param1, MemorySegment param3, MemorySegment param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CFm.a J
      // 003: ldc2_w 109461447487272
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 10804377840577
      // 00f: lxor
      // 010: lstore 7
      // 012: dup2
      // 013: ldc2_w 92300397547013
      // 016: lxor
      // 017: lstore 9
      // 019: pop2
      // 01a: ldc2_w 797620490938781818
      // 01d: lload 5
      // 01f: invokedynamic W (JJ)[Ljava/lang/String; bsm=a/CFm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: invokestatic java/lang/foreign/Arena.ofConfined ()Ljava/lang/foreign/Arena;
      // 027: astore 12
      // 029: astore 11
      // 02b: new a/eQ
      // 02e: dup
      // 02f: aload 12
      // 031: lload 9
      // 033: invokespecial a/eQ.<init> (Ljava/lang/foreign/Arena;J)V
      // 036: astore 13
      // 038: aload 12
      // 03a: getstatic java/lang/foreign/ValueLayout.JAVA_BYTE Ljava/lang/foreign/ValueLayout$OfByte;
      // 03d: aload 0
      // 03e: getfield a/CFm.g [B
      // 041: invokeinterface java/lang/foreign/Arena.allocateFrom (Ljava/lang/foreign/ValueLayout$OfByte;[B)Ljava/lang/foreign/MemorySegment; 3
      // 046: astore 14
      // 048: aload 13
      // 04a: bipush 0
      // 04b: bipush 1
      // 04c: anewarray 4
      // 04f: dup_x1
      // 050: swap
      // 051: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 054: bipush 0
      // 055: swap
      // 056: aastore
      // 057: ldc2_w 799077977999886880
      // 05a: lload 5
      // 05c: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/foreign/MemorySegment; bsm=a/CFm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: pop
      // 062: aload 13
      // 064: bipush 1
      // 065: lload 1
      // 066: bipush 2
      // 067: anewarray 4
      // 06a: dup_x2
      // 06b: dup_x2
      // 06c: pop
      // 06d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 070: bipush 1
      // 071: swap
      // 072: aastore
      // 073: dup_x1
      // 074: swap
      // 075: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 078: bipush 0
      // 079: swap
      // 07a: aastore
      // 07b: ldc2_w 799015833710154289
      // 07e: lload 5
      // 080: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CFm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: aload 13
      // 087: bipush 2
      // 088: aload 14
      // 08a: invokeinterface java/lang/foreign/MemorySegment.address ()J 1
      // 08f: bipush 2
      // 090: anewarray 4
      // 093: dup_x2
      // 094: dup_x2
      // 095: pop
      // 096: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 099: bipush 1
      // 09a: swap
      // 09b: aastore
      // 09c: dup_x1
      // 09d: swap
      // 09e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a1: bipush 0
      // 0a2: swap
      // 0a3: aastore
      // 0a4: ldc2_w 799015833710154289
      // 0a7: lload 5
      // 0a9: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CFm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: aload 13
      // 0b0: bipush 3
      // 0b1: aload 0
      // 0b2: getfield a/CFm.g [B
      // 0b5: arraylength
      // 0b6: i2l
      // 0b7: bipush 2
      // 0b8: anewarray 4
      // 0bb: dup_x2
      // 0bc: dup_x2
      // 0bd: pop
      // 0be: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c1: bipush 1
      // 0c2: swap
      // 0c3: aastore
      // 0c4: dup_x1
      // 0c5: swap
      // 0c6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c9: bipush 0
      // 0ca: swap
      // 0cb: aastore
      // 0cc: ldc2_w 799015833710154289
      // 0cf: lload 5
      // 0d1: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CFm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: aload 13
      // 0d8: bipush 4
      // 0d9: aload 3
      // 0da: invokeinterface java/lang/foreign/MemorySegment.address ()J 1
      // 0df: bipush 2
      // 0e0: anewarray 4
      // 0e3: dup_x2
      // 0e4: dup_x2
      // 0e5: pop
      // 0e6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e9: bipush 1
      // 0ea: swap
      // 0eb: aastore
      // 0ec: dup_x1
      // 0ed: swap
      // 0ee: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f1: bipush 0
      // 0f2: swap
      // 0f3: aastore
      // 0f4: ldc2_w 799015833710154289
      // 0f7: lload 5
      // 0f9: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CFm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: aload 13
      // 100: bipush 5
      // 101: aload 4
      // 103: invokeinterface java/lang/foreign/MemorySegment.address ()J 1
      // 108: bipush 2
      // 109: anewarray 4
      // 10c: dup_x2
      // 10d: dup_x2
      // 10e: pop
      // 10f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 112: bipush 1
      // 113: swap
      // 114: aastore
      // 115: dup_x1
      // 116: swap
      // 117: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 11a: bipush 0
      // 11b: swap
      // 11c: aastore
      // 11d: ldc2_w 799015833710154289
      // 120: lload 5
      // 122: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CFm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: aload 13
      // 129: bipush 0
      // 12a: anewarray 4
      // 12d: ldc2_w 797525224471053505
      // 130: lload 5
      // 132: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/CFm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: lstore 15
      // 139: lload 15
      // 13b: aload 11
      // 13d: ifnonnull 183
      // 140: lconst_0
      // 141: lcmp
      // 142: ifne 181
      // 145: goto 153
      // 148: ldc2_w 797467179874072981
      // 14b: lload 5
      // 14d: invokedynamic W (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CFm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: athrow
      // 153: new java/lang/IllegalArgumentException
      // 156: dup
      // 157: aload 13
      // 159: lload 7
      // 15b: bipush 1
      // 15c: anewarray 4
      // 15f: dup_x2
      // 160: dup_x2
      // 161: pop
      // 162: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 165: bipush 0
      // 166: swap
      // 167: aastore
      // 168: ldc2_w 797633347665471198
      // 16b: lload 5
      // 16d: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/CFm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 175: athrow
      // 176: ldc2_w 797467179874072981
      // 179: lload 5
      // 17b: invokedynamic W (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CFm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: athrow
      // 181: lload 15
      // 183: lstore 17
      // 185: aload 12
      // 187: aload 11
      // 189: ifnonnull 19f
      // 18c: ifnull 1a4
      // 18f: goto 19d
      // 192: ldc2_w 797467179874072981
      // 195: lload 5
      // 197: invokedynamic W (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CFm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: athrow
      // 19d: aload 12
      // 19f: invokeinterface java/lang/foreign/Arena.close ()V 1
      // 1a4: lload 17
      // 1a6: lreturn
      // 1a7: astore 13
      // 1a9: aload 11
      // 1ab: ifnonnull 1c8
      // 1ae: aload 12
      // 1b0: ifnull 1d4
      // 1b3: goto 1c1
      // 1b6: ldc2_w 797467179874072981
      // 1b9: lload 5
      // 1bb: invokedynamic W (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CFm.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: athrow
      // 1c1: aload 12
      // 1c3: invokeinterface java/lang/foreign/Arena.close ()V 1
      // 1c8: goto 1d4
      // 1cb: astore 14
      // 1cd: aload 13
      // 1cf: aload 14
      // 1d1: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 1d4: aload 13
      // 1d6: athrow
      // try (167 -> 193): 193 java/lang/Throwable
      // try (164 -> 170): 171 java/lang/Throwable
      // try (20 -> 199): 212 java/lang/Throwable
      // try (213 -> 217): 218 java/lang/Throwable
      // try (199 -> 203): 204 java/lang/Throwable
      // try (222 -> 224): 225 java/lang/Throwable
   }

   static {
      a();
   }

   private static Throwable a(Throwable var0) {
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
         case 0 -> 3;
         case 1 -> 62;
         case 2 -> 63;
         case 3 -> 42;
         case 4 -> 58;
         case 5 -> 11;
         case 6 -> 19;
         case 7 -> 24;
         case 8 -> 46;
         case 9 -> 43;
         case 10 -> 45;
         case 11 -> 28;
         case 12 -> 50;
         case 13 -> 16;
         case 14 -> 57;
         case 15 -> 23;
         case 16 -> 26;
         case 17 -> 39;
         case 18 -> 1;
         case 19 -> 37;
         case 20 -> 21;
         case 21 -> 41;
         case 22 -> 13;
         case 23 -> 33;
         case 24 -> 7;
         case 25 -> 17;
         case 26 -> 40;
         case 27 -> 20;
         case 28 -> 53;
         case 29 -> 14;
         case 30 -> 32;
         case 31 -> 59;
         case 32 -> 31;
         case 33 -> 8;
         case 34 -> 34;
         case 35 -> 4;
         case 36 -> 27;
         case 37 -> 29;
         case 38 -> 22;
         case 39 -> 2;
         case 40 -> 25;
         case 41 -> 10;
         case 42 -> 6;
         case 43 -> 35;
         case 44 -> 0;
         case 45 -> 38;
         case 46 -> 36;
         case 47 -> 5;
         case 48 -> 47;
         case 49 -> 30;
         case 50 -> 54;
         case 51 -> 51;
         case 52 -> 56;
         case 53 -> 49;
         case 54 -> 9;
         case 55 -> 12;
         case 56 -> 55;
         case 57 -> 18;
         case 58 -> 60;
         case 59 -> 48;
         case 60 -> 15;
         case 61 -> 52;
         case 62 -> 61;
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

   private static void a() {
      b[0] = "r\nq%";
      b[1] = " c)^\u0001uUC\"Q\u0010:4M)Z\u0014`@";
      b[2] = "Zkbb\txQds-A{Bo}dI:}oylUmcosnBzD";
      b[3] = "rV&\u007fa";
      b[4] = "8\u001eILv\u00103\u0011X\u0003\f\u0014 \u0010HL:\u00107";
      b[5] = "\u000b\u0003p\u0001";
      b[6] = "Obr\u001a~\u0016:By\u0015oYGZj\u0012f\u0010/";
      b[7] = " N,^>lUn'Q/#4`,Z+y@";
      b[8] = void.class;
      c[8] = "java/lang/Void";
      b[9] = "X6%6$\u007f-\u0016.950L\u0018%21j8";
      b[10] = long.class;
      c[10] = "java/lang/Long";
      b[11] = "MnT7W\u00068N_8FIY@T3B\u0013-";
      b[12] = "O0a/5\rD?p`H\u0015W8y)";
      b[13] = "CCVn`#HLG!\u0001-CGC{";
      b[14] = "\u000b\u0004sLjN\u0010\u001fg}{vQ\u0002|\u001ab\u0013\u0001\u0017d\u0013\u0004HSEyDt\f\b\u0001a}";
      b[15] = "}P(\b09fK<9;\u0001'V'^8dwC?W^;!Z~Fg0(W49";
      b[16] = ">\n(\u0005mI;\u0002o\u0014]\u0011\u0004^/\u001c7I|\fh\u001f;x?]o\u000el\u0000m\u001al\u0002]";
      b[17] = "\nVh\u001a\u0019\u0004\u0011M|+\u0014<PPgL\u0011Y\u0000E\u007fEw\u0003\u000eL9G\u0013^\u0013Rc+";
      b[18] = "t'{\u0014wu=+ \u001a\u001b\u0006Ofq\u0012d~t0t\u0006iD";
      b[19] = "\n\u0013\u001b\"4r\u0011\b\u000f\u0013\nJP\u0015\u0014t</\u0000\u0000\f}Zz\u0000\u001bMa3!W\u0000\u0005\u0013";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, CFm.class.getClassLoader());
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
            var12 = b(965282735124835L, 0L);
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
            var23 = b(965282735124835L, 0L);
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
            var23 = b(965282735124835L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 194 && var8 != 200 && var8 != 'Y' && var8 != 'J') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 206) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'W') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 194) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 200) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Y') {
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
         throw new RuntimeException("a/CFm" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
