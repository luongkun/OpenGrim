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
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class vZ {
   private final ka q;
   private final List<sy> e = new ArrayList<>();
   private boolean f;
   private static final long a = odd.zN(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map g;
   private static final Object[] h = new Object[10];
   private static final String[] i = new String[10];

   public vZ(ka var1) {
      this.q = Objects.requireNonNull(var1, null);
   }

   public void L() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/vZ.a J
      // 003: ldc2_w 115020038290694
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 7664010342710902322
      // 00b: lload 1
      // 00c: invokedynamic Ï (JJ)Z bsm=a/vZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 3
      // 012: aload 0
      // 013: iload 3
      // 014: ifeq 047
      // 017: getfield a/vZ.f Z
      // 01a: ifeq 035
      // 01d: goto 02a
      // 020: ldc2_w 7665089584977701720
      // 023: lload 1
      // 024: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/vZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: athrow
      // 02a: return
      // 02b: ldc2_w 7665089584977701720
      // 02e: lload 1
      // 02f: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/vZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: athrow
      // 035: aload 0
      // 036: sipush 5352
      // 039: ldc2_w 6708634805295586239
      // 03c: lload 1
      // 03d: lxor
      // 03e: invokedynamic e (IJ)I bsm=a/vZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: putfield a/vZ.f Z
      // 046: aload 0
      // 047: getfield a/vZ.e Ljava/util/List;
      // 04a: invokeinterface java/util/List.size ()I 1
      // 04f: bipush 1
      // 050: isub
      // 051: istore 4
      // 053: iload 4
      // 055: iflt 076
      // 058: aload 0
      // 059: getfield a/vZ.e Ljava/util/List;
      // 05c: iload 4
      // 05e: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 063: checkcast a/sy
      // 066: ldc2_w 7664093429810369274
      // 069: lload 1
      // 06a: invokedynamic t (Ljava/lang/Object;JJ)V bsm=a/vZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: iload 3
      // 070: iinc 4 -1
      // 073: ifne 053
      // 076: getstatic a/vZ.M Z
      // 079: dup
      // 07a: istore 5
      // 07c: iload 3
      // 07d: ifeq 0c3
      // 080: ifne 0a6
      // 083: goto 090
      // 086: ldc2_w 7665089584977701720
      // 089: lload 1
      // 08a: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/vZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: athrow
      // 090: iload 5
      // 092: sipush 19135
      // 095: ldc2_w 6857521967755249129
      // 098: lload 1
      // 099: lxor
      // 09a: invokedynamic e (IJ)I bsm=a/vZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: ixor
      // 0a0: istore 6
      // 0a2: iload 3
      // 0a3: ifne 146
      // 0a6: iload 5
      // 0a8: sipush 23458
      // 0ab: ldc2_w 9043474234685871350
      // 0ae: lload 1
      // 0af: lxor
      // 0b0: invokedynamic e (IJ)I bsm=a/vZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: ixor
      // 0b6: goto 0c3
      // 0b9: ldc2_w 7665089584977701720
      // 0bc: lload 1
      // 0bd: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/vZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: istore 6
      // 0c5: iload 3
      // 0c6: ifne 146
      // 0c9: aload 0
      // 0ca: getfield a/vZ.e Ljava/util/List;
      // 0cd: invokeinterface java/util/List.isEmpty ()Z 1
      // 0d2: iload 3
      // 0d3: ifeq 11c
      // 0d6: goto 0e3
      // 0d9: ldc2_w 7665089584977701720
      // 0dc: lload 1
      // 0dd: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/vZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: dup
      // 0e4: istore 5
      // 0e6: ifne 0ff
      // 0e9: iload 5
      // 0eb: sipush 13357
      // 0ee: ldc2_w 3096133103540484989
      // 0f1: lload 1
      // 0f2: lxor
      // 0f3: invokedynamic e (IJ)I bsm=a/vZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: ixor
      // 0f9: istore 6
      // 0fb: iload 3
      // 0fc: ifne 146
      // 0ff: iload 5
      // 101: sipush 12397
      // 104: ldc2_w 7007834803134742328
      // 107: lload 1
      // 108: lxor
      // 109: invokedynamic e (IJ)I bsm=a/vZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: ixor
      // 10f: goto 11c
      // 112: ldc2_w 7665089584977701720
      // 115: lload 1
      // 116: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/vZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: istore 6
      // 11e: iload 3
      // 11f: ifne 146
      // 122: new java/lang/AssertionError
      // 125: dup
      // 126: aload 0
      // 127: getfield a/vZ.e Ljava/util/List;
      // 12a: invokeinterface java/util/List.size ()I 1
      // 12f: getstatic a/vZ.b Ljava/lang/String;
      // 132: invokedynamic makeConcatWithConstants (ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 137: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 13a: athrow
      // 13b: ldc2_w 7665089584977701720
      // 13e: lload 1
      // 13f: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/vZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: athrow
      // 145: return
      // 146: iload 6
      // 148: iload 5
      // 14a: ixor
      // 14b: sipush 13357
      // 14e: ldc2_w 3096133103540484989
      // 151: lload 1
      // 152: lxor
      // 153: invokedynamic e (IJ)I bsm=a/vZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: ixor
      // 159: tableswitch 31 0 3 -55 -20 -144 -20
      // 178: aconst_null
      // 179: athrow
      // try (8 -> 13): 14 java/lang/IllegalStateException
      // try (11 -> 19): 19 java/lang/IllegalStateException
      // try (52 -> 55): 56 java/lang/IllegalStateException
      // try (68 -> 77): 78 java/lang/IllegalStateException
      // try (83 -> 90): 91 java/lang/IllegalStateException
      // try (106 -> 115): 116 java/lang/IllegalStateException
      // try (121 -> 132): 132 java/lang/IllegalStateException
   }

   public boolean q() {
      return this.f;
   }

   public ka l() {
      return this.q;
   }

   public void t(sy var1) {
      try {
         if (this.f) {
            throw new IllegalStateException((String)null);
         }
      } catch (IllegalStateException var2) {
         throw a(var2);
      }

      this.e.add(var1);
   }

   public void h(sy param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield a/vZ.e Ljava/util/List;
      // 04: invokeinterface java/util/List.size ()I 1
      // 09: bipush 1
      // 0a: isub
      // 0b: istore 2
      // 0c: iload 2
      // 0d: iflt 51
      // 10: aload 0
      // 11: getfield a/vZ.e Ljava/util/List;
      // 14: iload 2
      // 15: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 1a: aload 1
      // 1b: if_acmpne 4b
      // 1e: goto 25
      // 21: invokestatic a/vZ.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 24: athrow
      // 25: aload 0
      // 26: getfield a/vZ.e Ljava/util/List;
      // 29: iload 2
      // 2a: aload 0
      // 2b: getfield a/vZ.e Ljava/util/List;
      // 2e: invokeinterface java/util/List.getLast ()Ljava/lang/Object; 1
      // 33: checkcast a/sy
      // 36: invokeinterface java/util/List.set (ILjava/lang/Object;)Ljava/lang/Object; 3
      // 3b: pop
      // 3c: aload 0
      // 3d: getfield a/vZ.e Ljava/util/List;
      // 40: invokeinterface java/util/List.removeLast ()Ljava/lang/Object; 1
      // 45: pop
      // 46: return
      // 47: invokestatic a/vZ.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 4a: athrow
      // 4b: iinc 2 -1
      // 4e: goto 0c
      // 51: return
      // try (6 -> 14): 15 java/lang/IllegalStateException
      // try (8 -> 31): 31 java/lang/IllegalStateException
   }

   static {
      a();
      long var11 = a ^ 22326475972696L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("SÞë\u0083b8d\\0ì/\u0004\u00adCï\u0094\u007fì\u0018b\u0087¯öruð\u0003ýÝòÒKW\u0096\u009a¹»éCµ".getBytes("ISO-8859-1"));
      String var24 = a(var15).intern();
      int var10001 = -1;
      b = var24;
      g = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[5];
      int var3 = 0;
      String var4 = "Þm\u008b\u0097<\u0090K]Ä\u0082¾@Ú«¢\u0016\u0092y\u0084]\u0095yÈ´";
      int var5 = "Þm\u008b\u0097<\u0090K]Ä\u0082¾@Ú«¢\u0016\u0092y\u0084]\u0095yÈ´".length();
      byte var2 = 0;

      label44:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var19 = var6;
         var10001 = var3++;
         long var26 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var29 = -1;

         while (true) {
            long var8 = var26;
            byte[] var10 = var0.doFinal(
               new byte[]{
                  (byte)(var8 >>> 56),
                  (byte)(var8 >>> 48),
                  (byte)(var8 >>> 40),
                  (byte)(var8 >>> 32),
                  (byte)(var8 >>> 24),
                  (byte)(var8 >>> 16),
                  (byte)(var8 >>> 8),
                  (byte)var8
               }
            );
            long var31 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var29) {
               case 0:
                  var19[var10001] = var31;
                  if (var2 >= var5) {
                     c = var6;
                     d = new ConcurrentHashMap();

                     label33: {
                        try {
                           if (!vZ.class.desiredAssertionStatus()) {
                              var20 = true;
                              break label33;
                           }
                        } catch (IllegalStateException var16) {
                           throw a(var16);
                        }

                        var20 = false;
                     }

                     M = var20;
                     return;
                  }
                  break;
               default:
                  var19[var10001] = var31;
                  if (var2 < var5) {
                     continue label44;
                  }

                  var4 = "Ì|\u009f\\\u0001\u000f|vf\u001c\u0082\u008bÉ\u009a´Z";
                  var5 = "Ì|\u009f\\\u0001\u000f|vf\u001c\u0082\u008bÉ\u009a´Z".length();
                  var2 = 0;
            }

            byte var23 = var2;
            var2 += 8;
            var7 = var4.substring(var23, var2).getBytes("ISO-8859-1");
            var19 = var6;
            var10001 = var3++;
            var26 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var29 = 0;
         }
      }
   }

   private static IllegalStateException a(IllegalStateException var0) {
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25866;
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
      Object[] var9 = (Object[])g.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            g.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/vZ", var15);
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
         throw new RuntimeException("a/vZ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 49;
         case 1 -> 10;
         case 2 -> 52;
         case 3 -> 23;
         case 4 -> 40;
         case 5 -> 37;
         case 6 -> 50;
         case 7 -> 32;
         case 8 -> 63;
         case 9 -> 48;
         case 10 -> 3;
         case 11 -> 12;
         case 12 -> 57;
         case 13 -> 56;
         case 14 -> 62;
         case 15 -> 59;
         case 16 -> 27;
         case 17 -> 43;
         case 18 -> 25;
         case 19 -> 15;
         case 20 -> 55;
         case 21 -> 1;
         case 22 -> 8;
         case 23 -> 19;
         case 24 -> 11;
         case 25 -> 28;
         case 26 -> 13;
         case 27 -> 58;
         case 28 -> 44;
         case 29 -> 24;
         case 30 -> 41;
         case 31 -> 29;
         case 32 -> 45;
         case 33 -> 2;
         case 34 -> 35;
         case 35 -> 33;
         case 36 -> 38;
         case 37 -> 31;
         case 38 -> 6;
         case 39 -> 17;
         case 40 -> 54;
         case 41 -> 22;
         case 42 -> 42;
         case 43 -> 46;
         case 44 -> 4;
         case 45 -> 26;
         case 46 -> 18;
         case 47 -> 5;
         case 48 -> 0;
         case 49 -> 51;
         case 50 -> 60;
         case 51 -> 21;
         case 52 -> 47;
         case 53 -> 20;
         case 54 -> 34;
         case 55 -> 7;
         case 56 -> 61;
         case 57 -> 36;
         case 58 -> 14;
         case 59 -> 30;
         case 60 -> 39;
         case 61 -> 9;
         case 62 -> 53;
         default -> 16;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      h[0] = "\u00045\u0012l";
      h[1] = "M*dGx\u0019F%u\b\u001f\u0019K.uG:&S*fC\u0013\rD.bR?\u001aI";
      h[2] = "Cc]~";
      h[3] = boolean.class;
      i[3] = "java/lang/Boolean";
      h[4] = "Pxr^";
      h[5] = void.class;
      i[5] = "java/lang/Void";
      h[6] = "W\u0010S+`\u0003\\\u001fBd\u0001\rW\u0014F>";
      h[7] = "y:\u0018ds'#=P[$A</\u000f!+|1#P[2+$?\u000ef?'{E";
      h[8] = "\u00130wu\t\r\u0013;!&xd*zsb\b\\\u0015/3e\u0014<";
      h[9] = "\b\u001aJDQ!\u000bLE\u0013lv3\u001b@\u0012\f/C\\SB\u0013\u001f";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, vZ.class.getClassLoader());
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            h[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  h[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(447368232859278L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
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
            h[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(447368232859278L, 0L);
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
                  h[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(447368232859278L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'I' && var8 != 'h' && var8 != 'd' && var8 != 'O') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 't') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 207) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'I') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'h') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'd') {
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
         throw new RuntimeException("a/vZ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
