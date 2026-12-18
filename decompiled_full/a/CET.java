package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class CET {
   private static final Map<ef, ArrayDeque<jI>> Z;
   private final WR<String, jI> Q = new WR<>();
   private final List<jI> F = new ArrayList<>();
   private final List<ef> S = new ArrayList<>();
   private TB U;
   private rq a;
   private static final long b = odd.lq(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[7];
   private static final String[] g = new String[7];

   void L(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 5
      // 16: pop
      // 17: lload 5
      // 19: bipush 16
      // 1b: lshl
      // 1c: iload 2
      // 1d: i2l
      // 1e: bipush 48
      // 20: lshl
      // 21: bipush 48
      // 23: lushr
      // 24: lor
      // 25: getstatic a/CET.b J
      // 28: lxor
      // 29: lstore 7
      // 2b: ldc2_w -6290168658400032103
      // 2e: lload 7
      // 30: invokedynamic Y (JJ)[I bsm=a/CET.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: astore 9
      // 37: getstatic a/CET.h Z
      // 3a: aload 9
      // 3c: ifnonnull 81
      // 3f: ifne c2
      // 42: goto 50
      // 45: ldc2_w -6290351395262440388
      // 48: lload 7
      // 4a: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CET.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 0
      // 51: aload 9
      // 53: lload 5
      // 55: lconst_1
      // 56: lcmp
      // 57: ifle d0
      // 5a: ifnonnull cd
      // 5d: goto 6b
      // 60: ldc2_w -6290351395262440388
      // 63: lload 7
      // 65: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CET.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: getfield a/CET.F Ljava/util/List;
      // 6e: invokeinterface java/util/List.isEmpty ()Z 1
      // 73: goto 81
      // 76: ldc2_w -6290351395262440388
      // 79: lload 7
      // 7b: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CET.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: ifne c2
      // 84: new java/lang/AssertionError
      // 87: dup
      // 88: aload 0
      // 89: getfield a/CET.F Ljava/util/List;
      // 8c: invokeinterface java/util/List.size ()I 1
      // 91: sipush 20056
      // 94: ldc2_w 6861331043287914179
      // 97: lload 7
      // 99: lxor
      // 9a: invokedynamic l (IJ)Ljava/lang/String; bsm=a/CET.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: swap
      // a0: sipush 2247
      // a3: ldc2_w 2021299603469766749
      // a6: lload 7
      // a8: lxor
      // a9: invokedynamic l (IJ)Ljava/lang/String; bsm=a/CET.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // b3: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // b6: athrow
      // b7: ldc2_w -6290351395262440388
      // ba: lload 7
      // bc: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CET.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1: athrow
      // c2: aload 0
      // c3: aload 1
      // c4: bipush 2
      // c5: aaload
      // c6: checkcast a/TB
      // c9: putfield a/CET.U La/TB;
      // cc: aload 0
      // cd: aload 1
      // ce: bipush 3
      // cf: aaload
      // d0: checkcast a/rq
      // d3: putfield a/CET.a La/rq;
      // d6: return
      // try (31 -> 35): 36 java/lang/IllegalArgumentException
      // try (34 -> 47): 48 java/lang/IllegalArgumentException
      // try (40 -> 54): 55 java/lang/IllegalArgumentException
      // try (59 -> 79): 79 java/lang/IllegalArgumentException
   }

   rq p(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/String
      // 11: astore 2
      // 12: pop
      // 13: getstatic a/CET.b J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: lload 3
      // 1a: dup2
      // 1b: ldc2_w 45910379041460
      // 1e: lxor
      // 1f: lstore 5
      // 21: pop2
      // 22: ldc2_w 650959110071184165
      // 25: lload 3
      // 26: invokedynamic Y (JJ)[I bsm=a/CET.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: aload 0
      // 2c: getfield a/CET.Q La/WR;
      // 2f: aload 2
      // 30: invokevirtual a/WR.C (Ljava/lang/Object;)Ljava/lang/Object;
      // 33: checkcast a/jI
      // 36: astore 8
      // 38: astore 7
      // 3a: aload 8
      // 3c: aload 7
      // 3e: ifnonnull 53
      // 41: ifnull 54
      // 44: goto 51
      // 47: ldc2_w 650859798516104576
      // 4a: lload 3
      // 4b: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CET.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: aload 8
      // 53: areturn
      // 54: aload 0
      // 55: getfield a/CET.U La/TB;
      // 58: aload 2
      // 59: invokevirtual a/TB.r (Ljava/lang/String;)La/N1;
      // 5c: astore 9
      // 5e: lload 3
      // 5f: lconst_0
      // 60: lcmp
      // 61: iflt 69
      // 64: aload 7
      // 66: ifnonnull ec
      // 69: aload 9
      // 6b: lload 3
      // 6c: lconst_1
      // 6d: lcmp
      // 6e: ifle d0
      // 71: ifnonnull 96
      // 74: goto 81
      // 77: ldc2_w 650859798516104576
      // 7a: lload 3
      // 7b: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CET.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: new java/lang/IllegalArgumentException
      // 84: dup
      // 85: aconst_null
      // 86: pop
      // 87: aconst_null
      // 88: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 8b: athrow
      // 8c: ldc2_w 650859798516104576
      // 8f: lload 3
      // 90: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CET.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: athrow
      // 96: aload 9
      // 98: invokevirtual a/N1.qm ()La/ef;
      // 9b: lload 5
      // 9d: bipush 2
      // 9e: anewarray 4
      // a1: dup_x2
      // a2: dup_x2
      // a3: pop
      // a4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a7: bipush 1
      // a8: swap
      // a9: aastore
      // aa: dup_x1
      // ab: swap
      // ac: bipush 0
      // ad: swap
      // ae: aastore
      // af: invokestatic a/CET.A ([Ljava/lang/Object;)La/jI;
      // b2: astore 8
      // b4: aload 8
      // b6: aload 0
      // b7: getfield a/CET.a La/rq;
      // ba: invokeinterface a/jI.f (La/rq;)V 2
      // bf: aload 8
      // c1: invokeinterface a/jI.r ()V 1
      // c6: aload 0
      // c7: getfield a/CET.Q La/WR;
      // ca: aload 2
      // cb: aload 8
      // cd: invokevirtual a/WR.X (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // d0: pop
      // d1: aload 0
      // d2: getfield a/CET.F Ljava/util/List;
      // d5: aload 8
      // d7: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // dc: pop
      // dd: aload 0
      // de: getfield a/CET.S Ljava/util/List;
      // e1: aload 9
      // e3: invokevirtual a/N1.qm ()La/ef;
      // e6: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // eb: pop
      // ec: aload 8
      // ee: areturn
      // try (33 -> 37): 38 java/lang/IllegalArgumentException
      // try (53 -> 61): 62 java/lang/IllegalArgumentException
      // try (55 -> 73): 73 java/lang/IllegalArgumentException
   }

   ls p(Object[] param1) {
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
      // 0a: lstore 3
      // 0b: pop
      // 0c: getstatic a/CET.b J
      // 0f: lload 3
      // 10: lxor
      // 11: lstore 3
      // 12: ldc2_w 5911987226637021222
      // 15: lload 3
      // 16: invokedynamic Y (JJ)[I bsm=a/CET.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: getfield a/CET.U La/TB;
      // 1f: aload 1
      // 20: bipush 1
      // 21: aaload
      // 22: checkcast java/lang/String
      // 25: invokevirtual a/TB.r (Ljava/lang/String;)La/N1;
      // 28: astore 6
      // 2a: astore 5
      // 2c: aload 6
      // 2e: aload 5
      // 30: ifnonnull 51
      // 33: ifnonnull 4f
      // 36: goto 43
      // 39: ldc2_w 5911928174159210115
      // 3c: lload 3
      // 3d: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CET.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: aconst_null
      // 44: areturn
      // 45: ldc2_w 5911928174159210115
      // 48: lload 3
      // 49: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CET.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 6
      // 51: invokevirtual a/N1.eX ()La/b7;
      // 54: astore 7
      // 56: new a/ls
      // 59: dup
      // 5a: aload 7
      // 5c: invokevirtual a/b7.xQ ()D
      // 5f: aload 7
      // 61: invokevirtual a/b7.xT ()D
      // 64: aload 7
      // 66: invokevirtual a/b7.xQ ()D
      // 69: aload 7
      // 6b: invokevirtual a/b7.xf ()D
      // 6e: dadd
      // 6f: aload 7
      // 71: invokevirtual a/b7.xT ()D
      // 74: aload 7
      // 76: invokevirtual a/b7.xA ()D
      // 79: dadd
      // 7a: invokespecial a/ls.<init> (DDDD)V
      // 7d: areturn
      // try (24 -> 28): 29 java/lang/IllegalArgumentException
      // try (27 -> 35): 35 java/lang/IllegalArgumentException
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   void n(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      int[] var10000 = b<"Y">(3716825089616368057L, var2);
      int var5 = 0;
      int[] var4 = var10000;

      label36:
      while (var5 < this.F.size()) {
         try {
            Z.computeIfAbsent(this.S.get(var5), var0 -> new ArrayDeque<>()).addLast(this.F.get(var5));
         } catch (IllegalArgumentException var6) {
            throw b<"Y">(var6, 3716642788556490524L, var2);
         }

         do {
            try {
               if (var2 >= 1L) {
                  if (var4 != null) {
                     return;
                  }

                  var5++;
               }

               if (var4 == null) {
                  continue label36;
               }
            } catch (IllegalArgumentException var7) {
               throw b<"Y">(var7, 3716642788556490524L, var2);
            }
         } while (1L >= var2);
         break;
      }

      this.Q.y();
      this.F.clear();
      this.S.clear();
   }

   public static void g() {
      long var0 = b ^ 87053348287527L;
      int[] var10000 = b<"Y">(-126439211133559789L, var0);
      Iterator var3 = Z.values().iterator();
      int[] var2 = var10000;

      while (var3.hasNext()) {
         Object var7 = var3.next();

         ArrayDeque var4;
         label28:
         while (true) {
            var4 = (ArrayDeque)var7;
            if (var2 != null) {
               return;
            }

            Iterator var5 = var4.iterator();

            while (true) {
               if (!var5.hasNext()) {
                  break label28;
               }

               var7 = var5.next();
               if (var2 != null) {
                  break;
               }

               jI var6 = (jI)var7;
               var6.Q();
               if (var2 != null) {
                  break label28;
               }
            }
         }

         var4.clear();
         if (var2 != null) {
            break;
         }
      }

      Z.clear();
   }

   private static jI A(Object[] var0) {
      long var1 = (Long)var0[1];
      ef var3 = (ef)var0[0];
      var1 = b ^ var1;
      int[] var10000 = b<"Y">(-3340382232318102647L, var1);
      ArrayDeque var5 = Z.computeIfAbsent(var3, var0x -> new ArrayDeque<>());
      jI var6 = (jI)var5.pollFirst();
      int[] var4 = var10000;

      try {
         if (var4 != null) {
            return var6;
         }

         if (var6 != null) {
            return var6;
         }
      } catch (IllegalArgumentException var7) {
         throw b<"Y">(var7, -3340423684155398868L, var1);
      }

      return ia.N().K().A(var3, false);
   }

   static {
      a();
      long var0 = b ^ 119292339772475L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "ÚOÞ\u007fU½`æ?{æ½F*_JÃý\u008c¢cº©&\u008e¿1<:[jÊåàP13§Z± \u0011Ø\u0004\u0016æ¡?®c\u00903¾ø¾ê×¼Z£$\u0002á\u009a\u001d&W\u0017¿V1Ð\u0003";
      int var8 = "ÚOÞ\u007fU½`æ?{æ½F*_JÃý\u008c¢cº©&\u008e¿1<:[jÊåàP13§Z± \u0011Ø\u0004\u0016æ¡?®c\u00903¾ø¾ê×¼Z£$\u0002á\u009a\u001d&W\u0017¿V1Ð\u0003"
         .length();
      char var5 = '(';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var15 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var15;
         if ((var4 += var5) >= var8) {
            c = var9;
            d = new ConcurrentHashMap();

            label25: {
               try {
                  if (!CET.class.desiredAssertionStatus()) {
                     var13 = true;
                     break label25;
                  }
               } catch (IllegalArgumentException var11) {
                  throw a(var11);
               }

               var13 = false;
            }

            h = var13;
            Z = new EnumMap<>(ef.class);
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 12335;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = d.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])e.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/CET", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = c[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = d.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String a(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/CET" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 8;
         case 1 -> 52;
         case 2 -> 56;
         case 3 -> 49;
         case 4 -> 19;
         case 5 -> 59;
         case 6 -> 7;
         case 7 -> 0;
         case 8 -> 20;
         case 9 -> 27;
         case 10 -> 28;
         case 11 -> 58;
         case 12 -> 22;
         case 13 -> 54;
         case 14 -> 61;
         case 15 -> 55;
         case 16 -> 40;
         case 17 -> 63;
         case 18 -> 4;
         case 19 -> 53;
         case 20 -> 5;
         case 21 -> 38;
         case 22 -> 37;
         case 23 -> 10;
         case 24 -> 31;
         case 25 -> 11;
         case 26 -> 46;
         case 27 -> 57;
         case 28 -> 36;
         case 29 -> 6;
         case 30 -> 9;
         case 31 -> 1;
         case 32 -> 60;
         case 33 -> 44;
         case 34 -> 42;
         case 35 -> 13;
         case 36 -> 26;
         case 37 -> 3;
         case 38 -> 18;
         case 39 -> 41;
         case 40 -> 34;
         case 41 -> 51;
         case 42 -> 2;
         case 43 -> 39;
         case 44 -> 30;
         case 45 -> 33;
         case 46 -> 23;
         case 47 -> 14;
         case 48 -> 16;
         case 49 -> 50;
         case 50 -> 15;
         case 51 -> 29;
         case 52 -> 47;
         case 53 -> 48;
         case 54 -> 35;
         case 55 -> 43;
         case 56 -> 32;
         case 57 -> 21;
         case 58 -> 45;
         case 59 -> 25;
         case 60 -> 62;
         case 61 -> 12;
         case 62 -> 17;
         default -> 24;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "\u0019QDnB";
      f[1] = "\u0013$s_t=\u0018+b\u0010\u0013=\u0015 b_6\u0010\u000b\"pS??\r\u0000}]?!\r,jP";
      f[2] = "Hh^\u0019";
      f[3] = "\u0002K";
      f[4] = "8q\u0019\u0004\u0005?3~\bKd18u\f\u0011";
      f[5] = "T3l5Y(Xs)XQXGp'7S5_>mXEfJ!<5](\u0000N";
      f[6] = "/B\u001eY4\u0010o\u001c\u0016RIn\u0016\u001aOW#Sp]\u0017\u0011 !";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, CET.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(330285755921037L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(330285755921037L, 0L);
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
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(330285755921037L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 213 && var8 != 'f' && var8 != 'k' && var8 != 'B') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'g') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'Y') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 213) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'f') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'k') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/CET" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
