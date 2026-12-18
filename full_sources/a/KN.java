package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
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

public interface KN {
   float o = 1.5F;
   long b = odd.DS(MethodHandles.lookup().lookupClass());
   long[] c;
   ConcurrentMap d;
   Map e = new HashMap(13);
   Object[] i = new Object[10];
   String[] j = new String[10];

   void R();

   default void h(float var1) {
      long var2 = b ^ 96855381059359L;
      c<"L">(this, var1, 0.0F, -3815359660806456190L, var2);
   }

   void l(float var1, float var2);

   void p();

   void R(float var1, float var2, float var3, float var4, G4 var5, float var6);

   void j(float var1, float var2);

   void V(float var1, float var2);

   void Y(float var1);

   void v(float var1, float var2, float var3, float var4);

   void u(float var1, float var2, float var3, float var4, G4 var5);

   void J(float var1, float var2, float var3, float var4, Is var5);

   void R(float var1, float var2, float var3, float var4, G4 var5, Is var6);

   void P(float[] var1, float var2, Is var3);

   static void p(float[] param0, float param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/KN.b J
      // 003: ldc2_w 39988474211446
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 29221048004257722
      // 00b: lload 2
      // 00c: invokedynamic Ø (JJ)Ljava/lang/String; bsm=a/KN.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: aload 4
      // 016: ifnull 04e
      // 019: arraylength
      // 01a: sipush 4056
      // 01d: ldc2_w 8447967093102520210
      // 020: lload 2
      // 021: lxor
      // 022: invokedynamic y (IJ)I bsm=a/KN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: if_icmpeq 04d
      // 02a: goto 037
      // 02d: ldc2_w 28202303612271554
      // 030: lload 2
      // 031: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/KN.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: athrow
      // 037: new java/lang/IllegalArgumentException
      // 03a: dup
      // 03b: aload 0
      // 03c: arraylength
      // 03d: pop
      // 03e: aconst_null
      // 03f: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 042: athrow
      // 043: ldc2_w 28202303612271554
      // 046: lload 2
      // 047: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/KN.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: athrow
      // 04d: aload 0
      // 04e: astore 5
      // 050: aload 5
      // 052: arraylength
      // 053: istore 6
      // 055: bipush 0
      // 056: istore 7
      // 058: iload 7
      // 05a: iload 6
      // 05c: if_icmpge 0a3
      // 05f: aload 5
      // 061: iload 7
      // 063: faload
      // 064: aload 4
      // 066: ifnull 0a4
      // 069: fstore 8
      // 06b: aload 4
      // 06d: ifnull 09e
      // 070: fload 8
      // 072: invokestatic java/lang/Float.isFinite (F)Z
      // 075: ifne 09b
      // 078: goto 085
      // 07b: ldc2_w 28202303612271554
      // 07e: lload 2
      // 07f: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/KN.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: athrow
      // 085: new java/lang/IllegalArgumentException
      // 088: dup
      // 089: fload 8
      // 08b: pop
      // 08c: aconst_null
      // 08d: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 090: athrow
      // 091: ldc2_w 28202303612271554
      // 094: lload 2
      // 095: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/KN.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: athrow
      // 09b: iinc 7 1
      // 09e: aload 4
      // 0a0: ifnonnull 058
      // 0a3: fload 1
      // 0a4: fconst_0
      // 0a5: fcmpl
      // 0a6: dup
      // 0a7: istore 9
      // 0a9: aload 4
      // 0ab: ifnull 0f2
      // 0ae: iflt 0d5
      // 0b1: goto 0be
      // 0b4: ldc2_w 28202303612271554
      // 0b7: lload 2
      // 0b8: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/KN.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: athrow
      // 0be: iload 9
      // 0c0: sipush 659
      // 0c3: ldc2_w 278870403501796062
      // 0c6: lload 2
      // 0c7: lxor
      // 0c8: invokedynamic y (IJ)I bsm=a/KN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: ixor
      // 0ce: istore 10
      // 0d0: aload 4
      // 0d2: ifnonnull 15c
      // 0d5: iload 9
      // 0d7: sipush 27927
      // 0da: ldc2_w 1627742193644127583
      // 0dd: lload 2
      // 0de: lxor
      // 0df: invokedynamic y (IJ)I bsm=a/KN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: ixor
      // 0e5: goto 0f2
      // 0e8: ldc2_w 28202303612271554
      // 0eb: lload 2
      // 0ec: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/KN.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: athrow
      // 0f2: istore 10
      // 0f4: aload 4
      // 0f6: ifnonnull 15c
      // 0f9: fload 1
      // 0fa: ldc Infinity
      // 0fc: fcmpg
      // 0fd: dup
      // 0fe: aload 4
      // 100: ifnull 148
      // 103: goto 110
      // 106: ldc2_w 28202303612271554
      // 109: lload 2
      // 10a: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/KN.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: istore 9
      // 112: iflt 12c
      // 115: iload 9
      // 117: sipush 16083
      // 11a: ldc2_w 5477542255796852378
      // 11d: lload 2
      // 11e: lxor
      // 11f: invokedynamic y (IJ)I bsm=a/KN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: ixor
      // 125: istore 10
      // 127: aload 4
      // 129: ifnonnull 15c
      // 12c: iload 9
      // 12e: sipush 2697
      // 131: ldc2_w 8327001459612951234
      // 134: lload 2
      // 135: lxor
      // 136: invokedynamic y (IJ)I bsm=a/KN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: goto 148
      // 13e: ldc2_w 28202303612271554
      // 141: lload 2
      // 142: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/KN.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: athrow
      // 148: ixor
      // 149: istore 10
      // 14b: aload 4
      // 14d: ifnonnull 15c
      // 150: new java/lang/IllegalArgumentException
      // 153: dup
      // 154: fload 1
      // 155: pop
      // 156: aconst_null
      // 157: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 15a: athrow
      // 15b: return
      // 15c: iload 10
      // 15e: iload 9
      // 160: ixor
      // 161: sipush 27927
      // 164: ldc2_w 1627742193644127583
      // 167: lload 2
      // 168: lxor
      // 169: invokedynamic y (IJ)I bsm=a/KN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: ixor
      // 16f: tableswitch 29 0 3 -31 -118 -31 -20
      // 18c: aconst_null
      // 18d: athrow
      // try (8 -> 18): 19 java/lang/IllegalArgumentException
      // try (11 -> 31): 31 java/lang/IllegalArgumentException
      // try (51 -> 56): 57 java/lang/IllegalArgumentException
      // try (53 -> 68): 68 java/lang/IllegalArgumentException
      // try (80 -> 83): 84 java/lang/IllegalArgumentException
      // try (96 -> 105): 106 java/lang/IllegalArgumentException
      // try (111 -> 119): 120 java/lang/IllegalArgumentException
      // try (134 -> 142): 143 java/lang/IllegalArgumentException
   }

   void U(float var1, float var2, float var3, int var4, float var5, Is var6);

   static void T(float param0, int param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/KN.b J
      // 03: ldc2_w 134491004976112
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 6332499146642911292
      // 0b: lload 3
      // 0c: invokedynamic Ø (JJ)Ljava/lang/String; bsm=a/KN.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: iload 1
      // 14: aload 5
      // 16: ifnull 54
      // 19: bipush 3
      // 1a: if_icmpge 3f
      // 1d: goto 2a
      // 20: ldc2_w 6332746998113332292
      // 23: lload 3
      // 24: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/KN.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: new java/lang/IllegalArgumentException
      // 2d: dup
      // 2e: iload 1
      // 2f: pop
      // 30: aconst_null
      // 31: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 34: athrow
      // 35: ldc2_w 6332746998113332292
      // 38: lload 3
      // 39: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/KN.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: fload 0
      // 40: fconst_0
      // 41: aload 5
      // 43: ifnull 67
      // 46: fcmpl
      // 47: goto 54
      // 4a: ldc2_w 6332746998113332292
      // 4d: lload 3
      // 4e: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/KN.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: iflt b6
      // 57: fload 0
      // 58: ldc Infinity
      // 5a: goto 67
      // 5d: ldc2_w 6332746998113332292
      // 60: lload 3
      // 61: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/KN.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: aload 5
      // 69: ifnull 9e
      // 6c: fcmpg
      // 6d: ifge b6
      // 70: goto 7d
      // 73: ldc2_w 6332746998113332292
      // 76: lload 3
      // 77: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/KN.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: fload 2
      // 7e: aload 5
      // 80: ifnull b0
      // 83: goto 90
      // 86: ldc2_w 6332746998113332292
      // 89: lload 3
      // 8a: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/KN.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: fconst_0
      // 91: goto 9e
      // 94: ldc2_w 6332746998113332292
      // 97: lload 3
      // 98: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/KN.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: athrow
      // 9e: fcmpl
      // 9f: iflt b6
      // a2: fload 2
      // a3: goto b0
      // a6: ldc2_w 6332746998113332292
      // a9: lload 3
      // aa: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/KN.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: athrow
      // b0: ldc Infinity
      // b2: fcmpg
      // b3: iflt cd
      // b6: new java/lang/IllegalArgumentException
      // b9: dup
      // ba: fload 0
      // bb: fload 2
      // bc: pop
      // bd: pop
      // be: aconst_null
      // bf: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // c2: athrow
      // c3: ldc2_w 6332746998113332292
      // c6: lload 3
      // c7: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/KN.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cc: athrow
      // cd: return
      // try (8 -> 13): 14 java/lang/IllegalArgumentException
      // try (11 -> 25): 25 java/lang/IllegalArgumentException
      // try (29 -> 34): 35 java/lang/IllegalArgumentException
      // try (39 -> 42): 43 java/lang/IllegalArgumentException
      // try (47 -> 51): 52 java/lang/IllegalArgumentException
      // try (49 -> 59): 60 java/lang/IllegalArgumentException
      // try (56 -> 65): 66 java/lang/IllegalArgumentException
      // try (70 -> 73): 74 java/lang/IllegalArgumentException
      // try (78 -> 90): 90 java/lang/IllegalArgumentException
   }

   void L(float var1, float var2, float var3, float var4, float var5, float var6, Is var7);

   void S(float var1, float var2, float var3, float var4, G4 var5, float var6, Is var7);

   void K(float var1, float var2, float var3, float var4, float var5, float var6, Is var7);

   void T(gP var1, float var2, float var3, Is var4);

   void Y(gP var1, int var2, int var3, float var4, float var5, Is var6);

   void d(gP var1, float var2, float var3, Is var4, float var5, float var6);

   void z(Bs var1, float var2, float var3, float var4, float var5, G4 var6);

   void L(wD var1, float var2, float var3, float var4, float var5, G4 var6);

   void l(CJr var1, float var2, float var3, float var4, float var5, G4 var6);

   void k(float var1);

   void Z(float var1);

   static {
      a();
      long var0 = b ^ 59213904820892L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[5];
      int var5 = 0;
      String var6 = "ÄØ7±FÏI>E\u009fÍ¢ÕÜÅ\u0080UPÕÈ{Ø\u0019\u0082";
      int var7 = "ÄØ7±FÏI>E\u009fÍ¢ÕÜÅ\u0080UPÕÈ{Ø\u0019\u0082".length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
               new byte[]{
                  (byte)(var10 >>> 56),
                  (byte)(var10 >>> 48),
                  (byte)(var10 >>> 40),
                  (byte)(var10 >>> 32),
                  (byte)(var10 >>> 24),
                  (byte)(var10 >>> 16),
                  (byte)(var10 >>> 8),
                  (byte)var10
               }
            );
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     c = var8;
                     d = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "U\u0098\u0080Ú½\u0082¼Z\u009cÂ\f>]þXh";
                  var7 = "U\u0098\u0080Ú½\u0082¼Z\u009cÂ\f>]þXh".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10287;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = d.get(var14);
      if (var10000 != null) {
         return (Integer)var10000;
      }

      byte[] var4 = new byte[]{
         (byte)(var1 >>> 56),
         (byte)(var1 >>> 48),
         (byte)(var1 >>> 40),
         (byte)(var1 >>> 32),
         (byte)(var1 >>> 24),
         (byte)(var1 >>> 16),
         (byte)(var1 >>> 8),
         (byte)var1
      };
      long var5 = c[var3];
      byte[] var7 = new byte[]{
         (byte)(var5 >>> 56),
         (byte)(var5 >>> 48),
         (byte)(var5 >>> 40),
         (byte)(var5 >>> 32),
         (byte)(var5 >>> 24),
         (byte)(var5 >>> 16),
         (byte)(var5 >>> 8),
         (byte)var5
      };
      Long var8 = Thread.currentThread().threadId();
      Object[] var9 = (Object[])e.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/KN", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = d.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int a(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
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
         throw new RuntimeException("a/KN" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 33;
         case 1 -> 3;
         case 2 -> 17;
         case 3 -> 25;
         case 4 -> 41;
         case 5 -> 0;
         case 6 -> 21;
         case 7 -> 42;
         case 8 -> 37;
         case 9 -> 16;
         case 10 -> 29;
         case 11 -> 49;
         case 12 -> 13;
         case 13 -> 53;
         case 14 -> 61;
         case 15 -> 10;
         case 16 -> 12;
         case 17 -> 56;
         case 18 -> 40;
         case 19 -> 62;
         case 20 -> 24;
         case 21 -> 52;
         case 22 -> 54;
         case 23 -> 50;
         case 24 -> 19;
         case 25 -> 4;
         case 26 -> 11;
         case 27 -> 55;
         case 28 -> 26;
         case 29 -> 47;
         case 30 -> 27;
         case 31 -> 18;
         case 32 -> 31;
         case 33 -> 60;
         case 34 -> 5;
         case 35 -> 30;
         case 36 -> 23;
         case 37 -> 14;
         case 38 -> 48;
         case 39 -> 9;
         case 40 -> 43;
         case 41 -> 51;
         case 42 -> 57;
         case 43 -> 44;
         case 44 -> 22;
         case 45 -> 45;
         case 46 -> 59;
         case 47 -> 6;
         case 48 -> 32;
         case 49 -> 28;
         case 50 -> 58;
         case 51 -> 38;
         case 52 -> 15;
         case 53 -> 8;
         case 54 -> 34;
         case 55 -> 63;
         case 56 -> 46;
         case 57 -> 2;
         case 58 -> 7;
         case 59 -> 20;
         case 60 -> 1;
         case 61 -> 35;
         case 62 -> 36;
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

      j[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      i[0] = "\u0003u\u0005i";
      i[1] = "G=9oT{L2( )c_5!i";
      i[2] = "w\u0016r(";
      i[3] = "m\u0000\u00054}6f\u000f\u0014{\u001a6k\u0004\u00144?\u001bu\u0006\u0006864s$\u000b66*s\b\u001c;";
      i[4] = float.class;
      j[4] = "java/lang/Float";
      i[5] = void.class;
      j[5] = "java/lang/Void";
      i[6] = "?\\\\2q@4SM}\u0010N?XI'";
      i[7] = "f`3((<>srA'E?`q=+){171H";
      i[8] = ",H\u001a[\u0000g|D\u0012\u0019bv\u0015\u0012O\u0012\u0018$jY\u0011S^\u001f/\u0016\b\u0011Y`dHIWb";
      i[9] = "\t\u001a+\"6\nY\u0016#`T\u00160@;pm\u0019\u0001\u0013!-+r\n\u0001\"+?CY\u001b\u007fmTI@G1\u007fn\u0019J\u0010*\u0012";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, KN.class.getClassLoader());
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            i[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  i[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(462100021479775L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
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
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(462100021479775L, 0L);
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
                  i[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(462100021479775L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 243 && var8 != 225 && var8 != 'x' && var8 != 'r') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'L') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 216) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 243) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 225) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'x') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/KN" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
