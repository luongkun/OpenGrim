package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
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
import lombok.Generated;

public class RV {
   private final bA N;
   private final Map<String, Integer> S;
   private static final long b = odd.wD(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[12];
   private static final String[] j = new String[12];

   public RV(jW param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/RV.b J
      // 03: ldc2_w 55147322625172
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: invokespecial java/lang/Object.<init> ()V
      // 0c: ldc2_w 7323904563988547402
      // 0f: lload 2
      // 10: invokedynamic ù (JJ)I bsm=a/RV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15: aload 0
      // 16: new java/util/LinkedHashMap
      // 19: dup
      // 1a: invokespecial java/util/LinkedHashMap.<init> ()V
      // 1d: putfield a/RV.S Ljava/util/Map;
      // 20: aload 0
      // 21: new a/bA
      // 24: dup
      // 25: bipush 4
      // 26: newarray 10
      // 28: dup
      // 29: bipush 0
      // 2a: sipush 23724
      // 2d: ldc2_w 574270690279995873
      // 30: lload 2
      // 31: lxor
      // 32: invokedynamic g (IJ)I bsm=a/RV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: iastore
      // 38: dup
      // 39: bipush 1
      // 3a: sipush 11917
      // 3d: ldc2_w 5437372798710926274
      // 40: lload 2
      // 41: lxor
      // 42: invokedynamic g (IJ)I bsm=a/RV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: iastore
      // 48: dup
      // 49: bipush 2
      // 4a: sipush 18292
      // 4d: ldc2_w 1915819934034534968
      // 50: lload 2
      // 51: lxor
      // 52: invokedynamic g (IJ)I bsm=a/RV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: iastore
      // 58: dup
      // 59: bipush 3
      // 5a: sipush 7983
      // 5d: ldc2_w 7080798064597957220
      // 60: lload 2
      // 61: lxor
      // 62: invokedynamic g (IJ)I bsm=a/RV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: iastore
      // 68: invokestatic a/N9.N ([I)La/N9;
      // 6b: invokespecial a/bA.<init> (La/N9;)V
      // 6e: getstatic a/CFi.Z Ljava/util/Set;
      // 71: invokevirtual a/bA.d (Ljava/util/Set;)La/bA;
      // 74: bipush 1
      // 75: anewarray 88
      // 78: dup
      // 79: bipush 0
      // 7a: aload 1
      // 7b: aastore
      // 7c: invokevirtual a/bA.L ([La/jW;)La/bA;
      // 7f: invokevirtual a/bA.i ()La/bA;
      // 82: putfield a/RV.N La/bA;
      // 85: istore 4
      // 87: iload 4
      // 89: ifeq bd
      // 8c: ldc2_w 7323910437201036995
      // 8f: lload 2
      // 90: invokedynamic ù (JJ)Z bsm=a/RV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: ifeq b3
      // 98: goto a5
      // 9b: ldc2_w 7323809574308824982
      // 9e: lload 2
      // 9f: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/RV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: bipush 0
      // a6: goto b4
      // a9: ldc2_w 7323809574308824982
      // ac: lload 2
      // ad: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/RV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: athrow
      // b3: bipush 1
      // b4: ldc2_w 7323739827503460355
      // b7: lload 2
      // b8: invokedynamic ù (ZJJ)V bsm=a/RV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: return
      // try (65 -> 71): 72 a/Pl
      // try (67 -> 78): 78 a/Pl
   }

   public List<AY> U() {
      return List.of(this.N);
   }

   public Map<String, Integer> Z() {
      return Collections.unmodifiableMap(this.S);
   }

   void b(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 3
      // 15: dup
      // 16: bipush 0
      // 17: aaload
      // 18: checkcast java/lang/String
      // 1b: astore 5
      // 1d: pop
      // 1e: getstatic a/RV.b J
      // 21: lload 3
      // 22: lxor
      // 23: lstore 3
      // 24: ldc2_w 6793943131363441825
      // 27: lload 3
      // 28: invokedynamic ù (JJ)I bsm=a/RV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: istore 6
      // 2f: iload 2
      // 30: ifgt 51
      // 33: aload 0
      // 34: getfield a/RV.S Ljava/util/Map;
      // 37: aload 5
      // 39: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 3e: pop
      // 3f: iload 6
      // 41: ifeq 7e
      // 44: goto 51
      // 47: ldc2_w 6793738503788264573
      // 4a: lload 3
      // 4b: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/RV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: aload 0
      // 52: getfield a/RV.S Ljava/util/Map;
      // 55: aload 5
      // 57: sipush 1727
      // 5a: ldc2_w 2411224249980246042
      // 5d: lload 3
      // 5e: lxor
      // 5f: invokedynamic g (IJ)I bsm=a/RV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: iload 2
      // 65: invokestatic java/lang/Math.min (II)I
      // 68: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6b: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 70: pop
      // 71: goto 7e
      // 74: ldc2_w 6793738503788264573
      // 77: lload 3
      // 78: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/RV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: athrow
      // 7e: return
      // try (27 -> 36): 37 a/Pl
      // try (29 -> 54): 55 a/Pl
   }

   public boolean g(Pg param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/RV.b J
      // 03: ldc2_w 71225039419183
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 122120437517471
      // 0d: lxor
      // 0e: dup2
      // 0f: bipush 32
      // 11: lushr
      // 12: l2i
      // 13: istore 4
      // 15: dup2
      // 16: bipush 32
      // 18: lshl
      // 19: bipush 32
      // 1b: lushr
      // 1c: lstore 5
      // 1e: pop2
      // 1f: pop2
      // 20: ldc2_w 6780396309948497137
      // 23: lload 2
      // 24: invokedynamic ù (JJ)I bsm=a/RV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: istore 7
      // 2b: aload 1
      // 2c: invokeinterface a/Pg.W ()Z 1
      // 31: iload 7
      // 33: ifne 71
      // 36: ifne 70
      // 39: goto 46
      // 3c: ldc2_w 6780192197971508269
      // 3f: lload 2
      // 40: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/RV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: aload 0
      // 47: getfield a/RV.N La/bA;
      // 4a: aload 1
      // 4b: invokevirtual a/bA.N (La/Pg;)Z
      // 4e: iload 7
      // 50: ifne 71
      // 53: goto 60
      // 56: ldc2_w 6780192197971508269
      // 59: lload 2
      // 5a: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/RV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: ifne 72
      // 63: goto 70
      // 66: ldc2_w 6780192197971508269
      // 69: lload 2
      // 6a: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/RV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: bipush 0
      // 71: ireturn
      // 72: aload 1
      // 73: invokestatic a/r.F (La/Pg;)Ljava/util/List;
      // 76: astore 8
      // 78: aload 8
      // 7a: iload 7
      // 7c: ifne ab
      // 7f: invokeinterface java/util/List.size ()I 1
      // 84: aload 0
      // 85: getfield a/RV.S Ljava/util/Map;
      // 88: invokeinterface java/util/Map.size ()I 1
      // 8d: if_icmpeq a9
      // 90: goto 9d
      // 93: ldc2_w 6780192197971508269
      // 96: lload 2
      // 97: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/RV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: athrow
      // 9d: bipush 0
      // 9e: ireturn
      // 9f: ldc2_w 6780192197971508269
      // a2: lload 2
      // a3: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/RV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: athrow
      // a9: aload 8
      // ab: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // b0: aload 0
      // b1: iload 4
      // b3: lload 5
      // b5: invokedynamic test (La/RV;IJ)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/RV.lambda$matches$0 (IJLa/bR;)Z, (La/bR;)Z ]
      // ba: invokeinterface java/util/stream/Stream.allMatch (Ljava/util/function/Predicate;)Z 2
      // bf: ireturn
      // try (25 -> 30): 31 a/Pl
      // try (29 -> 41): 42 a/Pl
      // try (35 -> 47): 48 a/Pl
      // try (57 -> 65): 66 a/Pl
      // try (60 -> 72): 72 a/Pl
   }

   public Pg r() {
      return this.N.R().iterator().next().o();
   }

   public String F() {
      return this.r().J().U();
   }

   @Generated
   public bA B() {
      return this.N;
   }

   static {
      a();
      long var0 = b ^ 30722154311385L;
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
      String var6 = "®á&¥÷¸ú]\u007f\u001d\u0000x\u0083`ëø\u009e\u0012Ý\u0014p\u0002>\u0011";
      int var7 = "®á&¥÷¸ú]\u007f\u001d\u0000x\u0083`ëø\u009e\u0012Ý\u0014p\u0002>\u0011".length();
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

                  var6 = ")\u0001Ö3ç!~R)©owÆ\u001e\u0005í";
                  var7 = ")\u0001Ö3ç!~R)©owÆ\u001e\u0005í".length();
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

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 238;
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
         throw new RuntimeException("a/RV", var15);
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
         throw new RuntimeException("a/RV" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 54;
         case 1 -> 8;
         case 2 -> 12;
         case 3 -> 62;
         case 4 -> 23;
         case 5 -> 17;
         case 6 -> 34;
         case 7 -> 40;
         case 8 -> 49;
         case 9 -> 5;
         case 10 -> 29;
         case 11 -> 14;
         case 12 -> 26;
         case 13 -> 38;
         case 14 -> 50;
         case 15 -> 7;
         case 16 -> 55;
         case 17 -> 19;
         case 18 -> 59;
         case 19 -> 63;
         case 20 -> 3;
         case 21 -> 24;
         case 22 -> 58;
         case 23 -> 2;
         case 24 -> 15;
         case 25 -> 27;
         case 26 -> 61;
         case 27 -> 60;
         case 28 -> 9;
         case 29 -> 22;
         case 30 -> 31;
         case 31 -> 41;
         case 32 -> 33;
         case 33 -> 0;
         case 34 -> 48;
         case 35 -> 45;
         case 36 -> 51;
         case 37 -> 6;
         case 38 -> 20;
         case 39 -> 21;
         case 40 -> 44;
         case 41 -> 4;
         case 42 -> 42;
         case 43 -> 1;
         case 44 -> 18;
         case 45 -> 10;
         case 46 -> 36;
         case 47 -> 35;
         case 48 -> 32;
         case 49 -> 37;
         case 50 -> 28;
         case 51 -> 46;
         case 52 -> 13;
         case 53 -> 39;
         case 54 -> 57;
         case 55 -> 16;
         case 56 -> 30;
         case 57 -> 56;
         case 58 -> 11;
         case 59 -> 43;
         case 60 -> 25;
         case 61 -> 53;
         case 62 -> 47;
         default -> 52;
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
      i[0] = "W\u000b\u001ba";
      i[1] = "\u001bvl\f";
      i[2] = "Eo7\u001b";
      i[3] = int.class;
      j[3] = "java/lang/Integer";
      i[4] = "%P\u0013z";
      i[5] = boolean.class;
      j[5] = "java/lang/Boolean";
      i[6] = void.class;
      j[6] = "java/lang/Void";
      i[7] = "I\u0001 h\u0014,B\u000e1'u\"I\u00055}";
      i[8] = "\u0005iK1\u0003\u0003@pJke\u0014? \u0011`\f\rS\u007fJj\u0019l\u0003uM8\b\u0012Dr\u000f4e";
      i[9] = "F.\u0006\u007fg\u001b]y_\u001ddp_d\u001d =N\u001em\u001e\u001dr\u0001^(S#3\b]\u0015";
      i[10] = "\u0014\u007f<U[\u0013M61R73-=4\u0011OVF>f^Km";
      i[11] = "7k28U0rr3b3?\r\"hiZ>a}3cO_";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, RV.class.getClassLoader());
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
            var12 = b(547452065720793L, 0L);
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
            var23 = b(547452065720793L, 0L);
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
            var23 = b(547452065720793L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Z' && var8 != 163 && var8 != 225 && var8 != 'p') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 186) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 249) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 163) {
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
         throw new RuntimeException("a/RV" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
