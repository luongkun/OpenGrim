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
import java.util.HashMap;
import java.util.Iterator;
import java.util.AbstractMap.SimpleImmutableEntry;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;

public class yi {
   private static final long a = odd.Io(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[8];
   private static final String[] c = new String[8];

   public static sG f(CompoundTag var0) {
      long var1 = a ^ 32148051851584L;
      long var3 = var1 ^ 34252451738208L;
      int var10000 = a<"o">(-6075680660208614401L, var1);
      HashMap var6 = new HashMap(var0.size());
      int var5 = var10000;
      Iterator var7 = var0.keySet().iterator();

      while (true) {
         if (var7.hasNext()) {
            String var8 = (String)var7.next();

            try {
               var10 = var6;
               if (var5 != 0) {
                  break;
               }

               var6.put(var8, v(new Object[]{var3, var0.get(var8)}));
               if (var5 == 0) {
                  continue;
               }
            } catch (IllegalArgumentException var9) {
               throw a<"o">(var9, -6075772948727200003L, var1);
            }
         }

         var10 = var6;
         break;
      }

      return sG.u(var10);
   }

   private static CuJ C(Object[] var0) {
      ListTag var3 = (ListTag)var0[1];
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      long var4 = var1 ^ 93810915316278L;
      int var10000 = a<"o">(-3749195209589308009L, var1);
      ArrayList var7 = new ArrayList(var3.size());
      int var8 = 0;
      int var6 = var10000;

      while (var8 < var3.size()) {
         do {
            try {
               if (var6 == 0) {
                  return CuJ.U(var7);
               }

               var7.add(v(new Object[]{var4, var3.get(var8)}));
               var8++;
               if (var6 != 0) {
                  break;
               }
            } catch (IllegalArgumentException var9) {
               throw a<"o">(var9, -3749019345686141269L, var1);
            }
         } while (0L >= var1);
         break;
      }

      return CuJ.U(var7);
   }

   private static Object v(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 1
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast net/minecraft/nbt/Tag
      // 011: astore 3
      // 012: pop
      // 013: getstatic a/yi.a J
      // 016: lload 1
      // 017: lxor
      // 018: lstore 1
      // 019: lload 1
      // 01a: dup2
      // 01b: ldc2_w 93810915316278
      // 01e: lxor
      // 01f: lstore 4
      // 021: pop2
      // 022: ldc2_w 802155058020524912
      // 025: lload 1
      // 026: invokedynamic o (JJ)I bsm=a/yi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: aload 3
      // 02c: dup
      // 02d: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 030: pop
      // 031: astore 7
      // 033: istore 6
      // 035: bipush 0
      // 036: istore 8
      // 038: aload 7
      // 03a: iload 6
      // 03c: ifne 09d
      // 03f: iload 8
      // 041: invokedynamic typeSwitch (Lnet/minecraft/nbt/Tag;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ net/minecraft/nbt/ByteTag, net/minecraft/nbt/ShortTag, net/minecraft/nbt/IntTag, net/minecraft/nbt/LongTag, net/minecraft/nbt/FloatTag, net/minecraft/nbt/DoubleTag, net/minecraft/nbt/StringTag, net/minecraft/nbt/ByteArrayTag, net/minecraft/nbt/IntArrayTag, net/minecraft/nbt/LongArrayTag, net/minecraft/nbt/ListTag, net/minecraft/nbt/CompoundTag ]
      // 046: tableswitch 321 0 11 72 103 121 139 157 175 193 208 229 250 271 306
      // 084: ldc2_w 802080361703450226
      // 087: lload 1
      // 088: invokedynamic o (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/yi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: aload 7
      // 090: goto 09d
      // 093: ldc2_w 802080361703450226
      // 096: lload 1
      // 097: invokedynamic o (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/yi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: checkcast net/minecraft/nbt/ByteTag
      // 0a0: astore 9
      // 0a2: aload 9
      // 0a4: invokevirtual net/minecraft/nbt/ByteTag.byteValue ()B
      // 0a7: invokestatic java/lang/Byte.valueOf (B)Ljava/lang/Byte;
      // 0aa: goto 19a
      // 0ad: aload 7
      // 0af: checkcast net/minecraft/nbt/ShortTag
      // 0b2: astore 10
      // 0b4: aload 10
      // 0b6: invokevirtual net/minecraft/nbt/ShortTag.shortValue ()S
      // 0b9: invokestatic java/lang/Short.valueOf (S)Ljava/lang/Short;
      // 0bc: goto 19a
      // 0bf: aload 7
      // 0c1: checkcast net/minecraft/nbt/IntTag
      // 0c4: astore 11
      // 0c6: aload 11
      // 0c8: invokevirtual net/minecraft/nbt/IntTag.intValue ()I
      // 0cb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ce: goto 19a
      // 0d1: aload 7
      // 0d3: checkcast net/minecraft/nbt/LongTag
      // 0d6: astore 12
      // 0d8: aload 12
      // 0da: invokevirtual net/minecraft/nbt/LongTag.longValue ()J
      // 0dd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e0: goto 19a
      // 0e3: aload 7
      // 0e5: checkcast net/minecraft/nbt/FloatTag
      // 0e8: astore 13
      // 0ea: aload 13
      // 0ec: invokevirtual net/minecraft/nbt/FloatTag.floatValue ()F
      // 0ef: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0f2: goto 19a
      // 0f5: aload 7
      // 0f7: checkcast net/minecraft/nbt/DoubleTag
      // 0fa: astore 14
      // 0fc: aload 14
      // 0fe: invokevirtual net/minecraft/nbt/DoubleTag.doubleValue ()D
      // 101: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 104: goto 19a
      // 107: aload 7
      // 109: checkcast net/minecraft/nbt/StringTag
      // 10c: astore 15
      // 10e: aload 15
      // 110: invokevirtual net/minecraft/nbt/StringTag.value ()Ljava/lang/String;
      // 113: goto 19a
      // 116: aload 7
      // 118: checkcast net/minecraft/nbt/ByteArrayTag
      // 11b: astore 16
      // 11d: aload 16
      // 11f: invokevirtual net/minecraft/nbt/ByteArrayTag.getAsByteArray ()[B
      // 122: invokevirtual [B.clone ()Ljava/lang/Object;
      // 125: checkcast [B
      // 128: goto 19a
      // 12b: aload 7
      // 12d: checkcast net/minecraft/nbt/IntArrayTag
      // 130: astore 17
      // 132: aload 17
      // 134: invokevirtual net/minecraft/nbt/IntArrayTag.getAsIntArray ()[I
      // 137: invokevirtual [I.clone ()Ljava/lang/Object;
      // 13a: checkcast [I
      // 13d: goto 19a
      // 140: aload 7
      // 142: checkcast net/minecraft/nbt/LongArrayTag
      // 145: astore 18
      // 147: aload 18
      // 149: invokevirtual net/minecraft/nbt/LongArrayTag.getAsLongArray ()[J
      // 14c: invokevirtual [J.clone ()Ljava/lang/Object;
      // 14f: checkcast [J
      // 152: goto 19a
      // 155: aload 7
      // 157: checkcast net/minecraft/nbt/ListTag
      // 15a: astore 19
      // 15c: lload 4
      // 15e: aload 19
      // 160: bipush 2
      // 161: anewarray 4
      // 164: dup_x1
      // 165: swap
      // 166: bipush 1
      // 167: swap
      // 168: aastore
      // 169: dup_x2
      // 16a: dup_x2
      // 16b: pop
      // 16c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 16f: bipush 0
      // 170: swap
      // 171: aastore
      // 172: invokestatic a/yi.C ([Ljava/lang/Object;)La/CuJ;
      // 175: goto 19a
      // 178: aload 7
      // 17a: checkcast net/minecraft/nbt/CompoundTag
      // 17d: astore 20
      // 17f: aload 20
      // 181: invokestatic a/yi.f (Lnet/minecraft/nbt/CompoundTag;)La/sG;
      // 184: goto 19a
      // 187: new java/lang/IllegalArgumentException
      // 18a: dup
      // 18b: aload 3
      // 18c: invokeinterface net/minecraft/nbt/Tag.getClass ()Ljava/lang/Class; 1
      // 191: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
      // 194: pop
      // 195: aconst_null
      // 196: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 199: athrow
      // 19a: areturn
      // try (34 -> 40): 40 java/lang/IllegalArgumentException
      // try (37 -> 45): 46 java/lang/IllegalArgumentException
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
         case 0 -> 11;
         case 1 -> 53;
         case 2 -> 28;
         case 3 -> 36;
         case 4 -> 55;
         case 5 -> 26;
         case 6 -> 21;
         case 7 -> 50;
         case 8 -> 14;
         case 9 -> 44;
         case 10 -> 48;
         case 11 -> 16;
         case 12 -> 6;
         case 13 -> 24;
         case 14 -> 62;
         case 15 -> 60;
         case 16 -> 0;
         case 17 -> 13;
         case 18 -> 29;
         case 19 -> 8;
         case 20 -> 40;
         case 21 -> 9;
         case 22 -> 30;
         case 23 -> 7;
         case 24 -> 54;
         case 25 -> 38;
         case 26 -> 41;
         case 27 -> 58;
         case 28 -> 63;
         case 29 -> 2;
         case 30 -> 57;
         case 31 -> 37;
         case 32 -> 61;
         case 33 -> 1;
         case 34 -> 23;
         case 35 -> 31;
         case 36 -> 49;
         case 37 -> 22;
         case 38 -> 15;
         case 39 -> 5;
         case 40 -> 33;
         case 41 -> 45;
         case 42 -> 32;
         case 43 -> 18;
         case 44 -> 59;
         case 45 -> 12;
         case 46 -> 35;
         case 47 -> 4;
         case 48 -> 17;
         case 49 -> 10;
         case 50 -> 52;
         case 51 -> 27;
         case 52 -> 3;
         case 53 -> 47;
         case 54 -> 51;
         case 55 -> 19;
         case 56 -> 20;
         case 57 -> 25;
         case 58 -> 34;
         case 59 -> 46;
         case 60 -> 56;
         case 61 -> 42;
         case 62 -> 43;
         default -> 39;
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
      b[0] = "\u007fMA ";
      b[1] = "8k@TVm3dQ\u001b1m>oQT\u0014@ mCX\u001do&ONV\u001dq&cY[";
      b[2] = "wY\u0001\u0007";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = "q\u000f_\r1Cz\u0000NBPMq\u000bJ\u0018";
      b[5] = "3][-V\u0006c\u0006Ttje\t^V.Z\u0007i\u0005Yr\u0018<";
      b[6] = "(DJ\u001eQ\u0007kZV{Z;+NQ\u0001\n[tN\u001f\u001e3\u0002{XTBS]{\u0016K{";
      b[7] = "\nu\u0011\ny\u007fZ.\u001eSE50v\u001c\tu~P-\u0013U7E";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, yi.class.getClassLoader());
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
            var12 = b(331364901525439L, 0L);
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
            var23 = b(331364901525439L, 0L);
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
            var23 = b(331364901525439L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 208 && var8 != 240 && var8 != 249 && var8 != 197) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 226) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'o') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 208) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 240) {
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
         throw new RuntimeException("a/yi" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
