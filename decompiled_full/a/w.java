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
import org.jspecify.annotations.Nullable;

public class w {
   public static final int z;
   public final LA Y;
   public final LA a;
   public final LA d;
   public final LA C;
   public final LA u;
   public final LA r;
   public final Lu O;
   public final LM<Ep> h;
   public final LA e;
   public final HO S;
   private boolean T;
   private @Nullable CFj l;
   private double U;
   private int P;
   private static final long b = odd.iC(MethodHandles.lookup().lookupClass());
   private static final String c;
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map i;
   private static final Object[] j = new Object[7];
   private static final String[] k = new String[7];

   public w(Uj var1) {
      long var2 = b ^ 50394419797338L;
      super();
      this.P = a<"i">(13267, 7843431836038094459L ^ var2);
      this.Y = var1.O(a<"i">(1647, 2767734824603773892L ^ var2));
      this.a = var1.O(a<"i">(25558, 5570258708607766139L ^ var2));
      this.d = var1.O(a<"i">(10892, 3212041016163125024L ^ var2));
      this.C = var1.O(a<"i">(10892, 3212041016163125024L ^ var2));
      this.u = var1.O(2);
      this.r = var1.O(a<"i">(31127, 9171431263793747006L ^ var2));
      this.O = var1.d(1);
      this.h = var1.c(3);
      this.e = var1.O(a<"i">(31127, 9171431263793747006L ^ var2));
      this.S = var1.u(false);
   }

   public void v(CFj param1, mz param2, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/w.b J
      // 003: ldc2_w 90935835712212
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 17483358998445
      // 00f: lxor
      // 010: lstore 7
      // 012: pop2
      // 013: ldc2_w -2717794915341705630
      // 016: lload 5
      // 018: invokedynamic Å (JJ)Ljava/lang/String; bsm=a/w.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: aload 0
      // 01e: getfield a/w.S La/HO;
      // 021: aload 0
      // 022: getfield a/w.T Z
      // 025: invokevirtual a/HO.B (Z)V
      // 028: astore 9
      // 02a: aload 0
      // 02b: aload 9
      // 02d: ifnonnull 0de
      // 030: sipush 6296
      // 033: ldc2_w 5460887479924863673
      // 036: lload 5
      // 038: lxor
      // 039: invokedynamic i (IJ)I bsm=a/w.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: putfield a/w.T Z
      // 041: aload 1
      // 042: aload 0
      // 043: getfield a/w.l La/CFj;
      // 046: if_acmpne 081
      // 049: goto 057
      // 04c: ldc2_w -2717750014723841616
      // 04f: lload 5
      // 051: invokedynamic Å (Ljava/lang/Object;JJ)La/Pl; bsm=a/w.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: athrow
      // 057: dload 3
      // 058: aload 0
      // 059: getfield a/w.U D
      // 05c: dcmpl
      // 05d: aload 9
      // 05f: ifnonnull 0fb
      // 062: goto 070
      // 065: ldc2_w -2717750014723841616
      // 068: lload 5
      // 06a: invokedynamic Å (Ljava/lang/Object;JJ)La/Pl; bsm=a/w.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: athrow
      // 070: ifeq 0f6
      // 073: goto 081
      // 076: ldc2_w -2717750014723841616
      // 079: lload 5
      // 07b: invokedynamic Å (Ljava/lang/Object;JJ)La/Pl; bsm=a/w.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: athrow
      // 081: aload 0
      // 082: aload 1
      // 083: putfield a/w.l La/CFj;
      // 086: aload 0
      // 087: dload 3
      // 088: putfield a/w.U D
      // 08b: aload 0
      // 08c: getfield a/w.Y La/LA;
      // 08f: aload 1
      // 090: invokevirtual a/CFj.l ()Ljava/lang/String;
      // 093: invokevirtual a/LA.M (Ljava/lang/CharSequence;)V
      // 096: aload 0
      // 097: getfield a/w.a La/LA;
      // 09a: aload 1
      // 09b: invokevirtual a/CFj.v ()Ljava/lang/String;
      // 09e: invokevirtual a/LA.M (Ljava/lang/CharSequence;)V
      // 0a1: aload 0
      // 0a2: getfield a/w.d La/LA;
      // 0a5: aload 1
      // 0a6: invokevirtual a/CFj.V ()D
      // 0a9: invokestatic java/lang/Math.round (D)J
      // 0ac: invokestatic java/lang/String.valueOf (J)Ljava/lang/String;
      // 0af: invokevirtual a/LA.M (Ljava/lang/CharSequence;)V
      // 0b2: aload 0
      // 0b3: getfield a/w.r La/LA;
      // 0b6: aload 1
      // 0b7: invokevirtual a/CFj.O ()Ljava/lang/String;
      // 0ba: invokevirtual a/LA.M (Ljava/lang/CharSequence;)V
      // 0bd: aload 0
      // 0be: getfield a/w.O La/Lu;
      // 0c1: aload 1
      // 0c2: invokevirtual a/CFj.V ()D
      // 0c5: dload 3
      // 0c6: invokestatic a/Gk.z (DD)La/Gk;
      // 0c9: invokevirtual a/Gk.H ()I
      // 0cc: invokevirtual a/Lu.r (I)V
      // 0cf: aload 0
      // 0d0: goto 0de
      // 0d3: ldc2_w -2717750014723841616
      // 0d6: lload 5
      // 0d8: invokedynamic Å (Ljava/lang/Object;JJ)La/Pl; bsm=a/w.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: aload 1
      // 0df: lload 7
      // 0e1: bipush 2
      // 0e2: anewarray 4
      // 0e5: dup_x2
      // 0e6: dup_x2
      // 0e7: pop
      // 0e8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0eb: bipush 1
      // 0ec: swap
      // 0ed: aastore
      // 0ee: dup_x1
      // 0ef: swap
      // 0f0: bipush 0
      // 0f1: swap
      // 0f2: aastore
      // 0f3: invokevirtual a/w.a ([Ljava/lang/Object;)V
      // 0f6: aload 1
      // 0f7: aload 2
      // 0f8: invokevirtual a/CFj.L (La/mz;)I
      // 0fb: istore 10
      // 0fd: aload 9
      // 0ff: ifnonnull 145
      // 102: iload 10
      // 104: aload 0
      // 105: getfield a/w.P I
      // 108: if_icmpeq 139
      // 10b: goto 119
      // 10e: ldc2_w -2717750014723841616
      // 111: lload 5
      // 113: invokedynamic Å (Ljava/lang/Object;JJ)La/Pl; bsm=a/w.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: athrow
      // 119: aload 0
      // 11a: iload 10
      // 11c: putfield a/w.P I
      // 11f: aload 0
      // 120: getfield a/w.C La/LA;
      // 123: iload 10
      // 125: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 128: invokevirtual a/LA.M (Ljava/lang/CharSequence;)V
      // 12b: goto 139
      // 12e: ldc2_w -2717750014723841616
      // 131: lload 5
      // 133: invokedynamic Å (Ljava/lang/Object;JJ)La/Pl; bsm=a/w.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: athrow
      // 139: aload 0
      // 13a: getfield a/w.u La/LA;
      // 13d: aload 1
      // 13e: aload 2
      // 13f: invokevirtual a/CFj.A (La/mz;)Ljava/lang/String;
      // 142: invokevirtual a/LA.M (Ljava/lang/CharSequence;)V
      // 145: return
      // try (19 -> 32): 33 a/Pl
      // try (22 -> 43): 44 a/Pl
      // try (37 -> 49): 50 a/Pl
      // try (48 -> 91): 92 a/Pl
      // try (117 -> 123): 124 a/Pl
      // try (119 -> 136): 137 a/Pl
   }

   private void a(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic a/w.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: new java/util/ArrayList
      // 015: dup
      // 016: aload 1
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast a/CFj
      // 01c: invokevirtual a/CFj.JU ()Ljava/util/List;
      // 01f: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
      // 022: astore 6
      // 024: ldc2_w 6158683847834161490
      // 027: lload 2
      // 028: invokedynamic Å (JJ)Ljava/lang/String; bsm=a/w.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: aload 6
      // 02f: invokedynamic applyAsDouble ()Ljava/util/function/ToDoubleFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)D, a/C0x.eT ()D, (La/C0x;)D ]
      // 034: invokestatic java/util/Comparator.comparingDouble (Ljava/util/function/ToDoubleFunction;)Ljava/util/Comparator;
      // 037: invokeinterface java/util/Comparator.reversed ()Ljava/util/Comparator; 1
      // 03c: invokeinterface java/util/List.sort (Ljava/util/Comparator;)V 2
      // 041: new java/util/ArrayList
      // 044: dup
      // 045: aload 6
      // 047: invokeinterface java/util/List.size ()I 1
      // 04c: bipush 3
      // 04d: invokestatic java/lang/Math.min (II)I
      // 050: invokespecial java/util/ArrayList.<init> (I)V
      // 053: astore 7
      // 055: astore 5
      // 057: bipush 0
      // 058: istore 8
      // 05a: iload 8
      // 05c: aload 6
      // 05e: invokeinterface java/util/List.size ()I 1
      // 063: if_icmpge 0d2
      // 066: iload 8
      // 068: aload 5
      // 06a: ldc2_w -8533709072246366012
      // 06d: lload 2
      // 06e: lcmp
      // 06f: ifgt 077
      // 072: ifnonnull 0ef
      // 075: aload 5
      // 077: ifnonnull 0ef
      // 07a: goto 087
      // 07d: ldc2_w 6158924802992385664
      // 080: lload 2
      // 081: invokedynamic Å (Ljava/lang/Object;JJ)La/Pl; bsm=a/w.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: athrow
      // 087: bipush 3
      // 088: ldc2_w 7431551324442648656
      // 08b: lload 2
      // 08c: lcmp
      // 08d: ifle 0ee
      // 090: if_icmpge 0d2
      // 093: goto 0a0
      // 096: ldc2_w 6158924802992385664
      // 099: lload 2
      // 09a: invokedynamic Å (Ljava/lang/Object;JJ)La/Pl; bsm=a/w.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: athrow
      // 0a0: aload 7
      // 0a2: aload 6
      // 0a4: iload 8
      // 0a6: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0ab: checkcast a/C0x
      // 0ae: invokestatic a/Ep.C (La/C0x;)La/Ep;
      // 0b1: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0b6: pop
      // 0b7: aload 5
      // 0b9: iinc 8 1
      // 0bc: ifnull 05a
      // 0bf: lconst_0
      // 0c0: lload 2
      // 0c1: lcmp
      // 0c2: ifgt 0f1
      // 0c5: goto 0d2
      // 0c8: ldc2_w 6158924802992385664
      // 0cb: lload 2
      // 0cc: invokedynamic Å (Ljava/lang/Object;JJ)La/Pl; bsm=a/w.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: aload 0
      // 0d3: getfield a/w.h La/LM;
      // 0d6: aload 7
      // 0d8: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/Ep.fn ()Ljava/lang/String;, (La/Ep;)Ljava/lang/Object; ]
      // 0dd: invokevirtual a/LM.c (Ljava/util/List;Ljava/util/function/Function;)V
      // 0e0: aload 6
      // 0e2: invokeinterface java/util/List.size ()I 1
      // 0e7: aload 7
      // 0e9: invokeinterface java/util/List.size ()I 1
      // 0ee: isub
      // 0ef: istore 8
      // 0f1: aload 0
      // 0f2: getfield a/w.e La/LA;
      // 0f5: iload 8
      // 0f7: aload 5
      // 0f9: lconst_1
      // 0fa: lload 2
      // 0fb: lcmp
      // 0fc: ifgt 117
      // 0ff: ifnonnull 114
      // 102: ifle 123
      // 105: goto 112
      // 108: ldc2_w 6158924802992385664
      // 10b: lload 2
      // 10c: invokedynamic Å (Ljava/lang/Object;JJ)La/Pl; bsm=a/w.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: athrow
      // 112: iload 8
      // 114: ldc_w "+"
      // 117: swap
      // 118: getstatic a/w.c Ljava/lang/String;
      // 11b: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 120: goto 126
      // 123: ldc_w ""
      // 126: invokevirtual a/LA.M (Ljava/lang/CharSequence;)V
      // 129: return
      // try (44 -> 53): 54 a/Pl
      // try (51 -> 64): 65 a/Pl
      // try (58 -> 80): 85 a/Pl
      // try (100 -> 110): 111 a/Pl
   }

   static {
      a();
      long var11 = b ^ 138939047393591L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("Q\u0002(÷Y\u00110°".getBytes("ISO-8859-1"));
      String var22 = a(var15).intern();
      int var10001 = -1;
      c = var22;
      i = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[7];
      int var3 = 0;
      String var4 = "Ò÷\u0018°\u0086:òÍ\u0012®\u0018È\u00adöÚ¢E)âÑ\u001e¿¡ý\u0085ì\u008c%=îE\u001eþ\u009fH«õ\u00ad\u009e\u0000";
      int var5 = "Ò÷\u0018°\u0086:òÍ\u0012®\u0018È\u00adöÚ¢E)âÑ\u001e¿¡ý\u0085ì\u008c%=îE\u001eþ\u009fH«õ\u00ad\u009e\u0000".length();
      byte var2 = 0;

      label29:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var18 = var6;
         var10001 = var3++;
         long var24 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var27 = -1;

         while (true) {
            long var8 = var24;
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
            long var29 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var27) {
               case 0:
                  var18[var10001] = var29;
                  if (var2 >= var5) {
                     f = var6;
                     g = new ConcurrentHashMap();
                     z = a<"i">(2506, var11 ^ 4709598198135439373L);
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = ":,Të=Ì\u001ft'ßÿ>Ö¸¬X";
                  var5 = ":,Të=Ì\u001ft'ßÿ>Ö¸¬X".length();
                  var2 = 0;
            }

            byte var21 = var2;
            var2 += 8;
            var7 = var4.substring(var21, var2).getBytes("ISO-8859-1");
            var18 = var6;
            var10001 = var3++;
            var24 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var27 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 28782;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = g.get(var14);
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
      long var5 = f[var3];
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
      Object[] var9 = (Object[])i.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            i.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/w", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = g.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/w" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 23;
         case 1 -> 61;
         case 2 -> 22;
         case 3 -> 6;
         case 4 -> 9;
         case 5 -> 33;
         case 6 -> 46;
         case 7 -> 49;
         case 8 -> 12;
         case 9 -> 62;
         case 10 -> 35;
         case 11 -> 25;
         case 12 -> 18;
         case 13 -> 56;
         case 14 -> 20;
         case 15 -> 57;
         case 16 -> 2;
         case 17 -> 58;
         case 18 -> 3;
         case 19 -> 7;
         case 20 -> 47;
         case 21 -> 36;
         case 22 -> 44;
         case 23 -> 32;
         case 24 -> 0;
         case 25 -> 11;
         case 26 -> 60;
         case 27 -> 8;
         case 28 -> 21;
         case 29 -> 55;
         case 30 -> 48;
         case 31 -> 51;
         case 32 -> 38;
         case 33 -> 27;
         case 34 -> 29;
         case 35 -> 10;
         case 36 -> 34;
         case 37 -> 30;
         case 38 -> 17;
         case 39 -> 59;
         case 40 -> 16;
         case 41 -> 50;
         case 42 -> 39;
         case 43 -> 42;
         case 44 -> 1;
         case 45 -> 53;
         case 46 -> 28;
         case 47 -> 31;
         case 48 -> 26;
         case 49 -> 52;
         case 50 -> 43;
         case 51 -> 14;
         case 52 -> 45;
         case 53 -> 15;
         case 54 -> 41;
         case 55 -> 19;
         case 56 -> 54;
         case 57 -> 37;
         case 58 -> 13;
         case 59 -> 5;
         case 60 -> 24;
         case 61 -> 4;
         case 62 -> 40;
         default -> 63;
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

      k[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      j[0] = "`{b";
      j[1] = "\u007f,/k";
      j[2] = "G\u000b\"I";
      j[3] = "l\u0015O~\u0004wg\u001a^1yot\u001dWx";
      j[4] = "$YZ2\u0002#/VK}c-$]O'";
      j[5] = "\r;?*Wt\u000e$h*ln4sai\u0007w[7c)]\u000f";
      j[6] = "\u0006VA!#-\u0004\u0007\u0012]:UXPN#6;X\\F#Sl\\\bU8=lP\u0000U]";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, w.class.getClassLoader());
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            j[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  j[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(302074020960984L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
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
            j[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(302074020960984L, 0L);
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
                  j[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(302074020960984L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'n' && var8 != 216 && var8 != 217 && var8 != 'K') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)j[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 218) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 197) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)j[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'n') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 216) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 217) {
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
         throw new RuntimeException("a/w" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
