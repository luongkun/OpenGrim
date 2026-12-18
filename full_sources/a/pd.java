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
import lombok.Generated;

public class pd implements K8, Qt {
   private static final CFM r;
   private static final TW e;
   public static final pd H;
   public static final pd t;
   public static final pd n;
   public static final pd M;
   public static final pd I;
   public static final pd Z;
   public static final pd l;
   private int[] X;
   private HR P;
   private TW g;
   private CFM R;
   private static final long a = odd.Rw(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map f = new HashMap(13);
   private static final Object[] m = new Object[37];
   private static final String[] o = new String[37];

   public pd(int[] var1, HR var2, TW var3, CFM var4) {
      this.X = var1;
      this.P = var2;
      this.g = var3;
      this.R = var4;
   }

   public pD W() {
      long var1 = a ^ 16074059788917L;
      return d<"T">(this.P, -8034294841379146304L, var1);
   }

   public pD P() {
      long var1 = a ^ 28949975917525L;
      return d<"T">(this.P, -4527005399819466855L, var1);
   }

   public pD O() {
      long var1 = a ^ 108093435928208L;
      return d<"T">(this.P, -259344438514891946L, var1);
   }

   public pD h() {
      long var1 = a ^ 33699929253402L;
      return d<"T">(this.P, -4256714835495478528L, var1);
   }

   public pD z() {
      long var1 = a ^ 46809150361394L;
      return d<"T">(this.P, -5923516997896145571L, var1);
   }

   @Override
   public int[] K() {
      return Pb.g(this.X);
   }

   public boolean q() {
      return false;
   }

   @Override
   public void f(C0E param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/pd.a J
      // 03: ldc2_w 28733541541443
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 4950661285209131176
      // 0b: lload 2
      // 0c: invokedynamic Ç (JJ)[La/AY; bsm=a/pd.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 4
      // 15: aload 0
      // 16: aload 1
      // 17: sipush 16203
      // 1a: ldc2_w 7716533849729254031
      // 1d: lload 2
      // 1e: lxor
      // 1f: invokedynamic i (IJ)Ljava/lang/String; bsm=a/pd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: invokestatic a/kd.C (La/C0E;Ljava/lang/String;)[I
      // 27: putfield a/pd.X [I
      // 2a: ifnonnull b3
      // 2d: aload 0
      // 2e: aload 0
      // 2f: aload 1
      // 30: sipush 11546
      // 33: ldc2_w 282718384415199453
      // 36: lload 2
      // 37: lxor
      // 38: invokedynamic i (IJ)Ljava/lang/String; bsm=a/pd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: invokedynamic get ()Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/HR.<init> ()V, ()La/HR; ]
      // 42: invokevirtual a/pd.k (La/C0E;Ljava/lang/String;Ljava/util/function/Supplier;)La/K8;
      // 45: checkcast a/HR
      // 48: putfield a/pd.P La/HR;
      // 4b: aload 0
      // 4c: getfield a/pd.P La/HR;
      // 4f: ifnonnull 77
      // 52: goto 5f
      // 55: ldc2_w 4950807054135620318
      // 58: lload 2
      // 59: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/pd.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: aload 0
      // 60: new a/HR
      // 63: dup
      // 64: invokespecial a/HR.<init> ()V
      // 67: putfield a/pd.P La/HR;
      // 6a: goto 77
      // 6d: ldc2_w 4950807054135620318
      // 70: lload 2
      // 71: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/pd.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: aload 0
      // 78: aload 0
      // 79: aload 1
      // 7a: sipush 1369
      // 7d: ldc2_w 2886320234445207708
      // 80: lload 2
      // 81: lxor
      // 82: invokedynamic i (IJ)Ljava/lang/String; bsm=a/pd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: invokedynamic get ()Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/TW.<init> ()V, ()La/TW; ]
      // 8c: invokevirtual a/pd.k (La/C0E;Ljava/lang/String;Ljava/util/function/Supplier;)La/K8;
      // 8f: checkcast a/TW
      // 92: putfield a/pd.g La/TW;
      // 95: aload 0
      // 96: aload 0
      // 97: aload 1
      // 98: sipush 3332
      // 9b: ldc2_w 7948442168579911874
      // 9e: lload 2
      // 9f: lxor
      // a0: invokedynamic i (IJ)Ljava/lang/String; bsm=a/pd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: invokedynamic get ()Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/CFM.<init> ()V, ()La/CFM; ]
      // aa: invokevirtual a/pd.k (La/C0E;Ljava/lang/String;Ljava/util/function/Supplier;)La/K8;
      // ad: checkcast a/CFM
      // b0: putfield a/pd.R La/CFM;
      // b3: aload 4
      // b5: ifnull e9
      // b8: ldc2_w 4950918782272534633
      // bb: lload 2
      // bc: invokedynamic Ç (JJ)Z bsm=a/pd.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1: ifeq df
      // c4: goto d1
      // c7: ldc2_w 4950807054135620318
      // ca: lload 2
      // cb: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/pd.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d0: athrow
      // d1: bipush 0
      // d2: goto e0
      // d5: ldc2_w 4950807054135620318
      // d8: lload 2
      // d9: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/pd.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // de: athrow
      // df: bipush 1
      // e0: ldc2_w 4951451585131611007
      // e3: lload 2
      // e4: invokedynamic Ç (ZJJ)V bsm=a/pd.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e9: return
      // try (8 -> 34): 35 a/Pl
      // try (19 -> 44): 45 a/Pl
      // try (73 -> 79): 80 a/Pl
      // try (75 -> 86): 86 a/Pl
   }

   @Override
   public C0E Z() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/pd.a J
      // 003: ldc2_w 32660061051547
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 8677398146821944432
      // 00b: lload 1
      // 00c: invokedynamic Ç (JJ)[La/AY; bsm=a/pd.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: new a/C0E
      // 014: dup
      // 015: invokespecial a/C0E.<init> ()V
      // 018: astore 4
      // 01a: astore 3
      // 01b: aload 0
      // 01c: aload 3
      // 01d: ifnonnull 05b
      // 020: getfield a/pd.X [I
      // 023: ifnull 05a
      // 026: goto 033
      // 029: ldc2_w 8677534192170388998
      // 02c: lload 1
      // 02d: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/pd.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: athrow
      // 033: aload 4
      // 035: sipush 16203
      // 038: ldc2_w 7716536642722135639
      // 03b: lload 1
      // 03c: lxor
      // 03d: invokedynamic i (IJ)Ljava/lang/String; bsm=a/pd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: aload 0
      // 043: aload 0
      // 044: getfield a/pd.X [I
      // 047: invokevirtual a/pd.p ([I)La/CJG;
      // 04a: invokevirtual a/C0E.w (Ljava/lang/String;La/CJQ;)V
      // 04d: goto 05a
      // 050: ldc2_w 8677534192170388998
      // 053: lload 1
      // 054: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/pd.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: aload 0
      // 05b: aload 3
      // 05c: ifnonnull 09f
      // 05f: getfield a/pd.P La/HR;
      // 062: ifnull 09e
      // 065: goto 072
      // 068: ldc2_w 8677534192170388998
      // 06b: lload 1
      // 06c: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/pd.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: aload 4
      // 074: sipush 11546
      // 077: ldc2_w 282721037543894021
      // 07a: lload 1
      // 07b: lxor
      // 07c: invokedynamic i (IJ)Ljava/lang/String; bsm=a/pd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: aload 0
      // 082: getfield a/pd.P La/HR;
      // 085: ldc2_w 8678396129972463858
      // 088: lload 1
      // 089: invokedynamic T (Ljava/lang/Object;JJ)La/C0E; bsm=a/pd.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: invokevirtual a/C0E.w (Ljava/lang/String;La/CJQ;)V
      // 091: goto 09e
      // 094: ldc2_w 8677534192170388998
      // 097: lload 1
      // 098: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/pd.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: aload 0
      // 09f: aload 3
      // 0a0: ifnonnull 0e3
      // 0a3: getfield a/pd.g La/TW;
      // 0a6: ifnull 0e2
      // 0a9: goto 0b6
      // 0ac: ldc2_w 8677534192170388998
      // 0af: lload 1
      // 0b0: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/pd.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: athrow
      // 0b6: aload 4
      // 0b8: sipush 1369
      // 0bb: ldc2_w 2886318506725327940
      // 0be: lload 1
      // 0bf: lxor
      // 0c0: invokedynamic i (IJ)Ljava/lang/String; bsm=a/pd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: aload 0
      // 0c6: getfield a/pd.g La/TW;
      // 0c9: ldc2_w 8678049599122632012
      // 0cc: lload 1
      // 0cd: invokedynamic T (Ljava/lang/Object;JJ)La/C0E; bsm=a/pd.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: invokevirtual a/C0E.w (Ljava/lang/String;La/CJQ;)V
      // 0d5: goto 0e2
      // 0d8: ldc2_w 8677534192170388998
      // 0db: lload 1
      // 0dc: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/pd.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: athrow
      // 0e2: aload 0
      // 0e3: getfield a/pd.R La/CFM;
      // 0e6: ifnull 115
      // 0e9: aload 4
      // 0eb: sipush 3332
      // 0ee: ldc2_w 7948446095257881626
      // 0f1: lload 1
      // 0f2: lxor
      // 0f3: invokedynamic i (IJ)Ljava/lang/String; bsm=a/pd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: aload 0
      // 0f9: getfield a/pd.R La/CFM;
      // 0fc: ldc2_w 8677694582518629936
      // 0ff: lload 1
      // 100: invokedynamic T (Ljava/lang/Object;JJ)La/C0E; bsm=a/pd.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: invokevirtual a/C0E.w (Ljava/lang/String;La/CJQ;)V
      // 108: goto 115
      // 10b: ldc2_w 8677534192170388998
      // 10e: lload 1
      // 10f: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/pd.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: aload 4
      // 117: ldc2_w 8677651364319773873
      // 11a: lload 1
      // 11b: invokedynamic Ç (JJ)Z bsm=a/pd.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: ifne 13d
      // 123: bipush 5
      // 124: anewarray 224
      // 127: ldc2_w 8674495931932434877
      // 12a: lload 1
      // 12b: invokedynamic Ç (Ljava/lang/Object;JJ)V bsm=a/pd.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: goto 13d
      // 133: ldc2_w 8677534192170388998
      // 136: lload 1
      // 137: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/pd.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: athrow
      // 13d: areturn
      // try (12 -> 17): 18 a/Pl
      // try (15 -> 33): 34 a/Pl
      // try (39 -> 43): 44 a/Pl
      // try (41 -> 60): 61 a/Pl
      // try (66 -> 70): 71 a/Pl
      // try (68 -> 87): 88 a/Pl
      // try (93 -> 107): 108 a/Pl
      // try (112 -> 122): 123 a/Pl
   }

   @Generated
   public int[] v() {
      return this.X;
   }

   @Generated
   public HR T() {
      return this.P;
   }

   @Generated
   public TW w() {
      return this.g;
   }

   @Generated
   public CFM G() {
      return this.R;
   }

   @Generated
   public void l(int[] var1) {
      this.X = var1;
   }

   @Generated
   public void G(HR var1) {
      this.P = var1;
   }

   @Generated
   public void r(TW var1) {
      this.g = var1;
   }

   @Generated
   public void F(CFM var1) {
      this.R = var1;
   }

   @Generated
   public pd() {
   }

   static {
      long var20 = a ^ 27131978465410L;
      a();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[4];
      int var16 = 0;
      String var15 = "dè=½²\"\u0083\u0001åL\u008a'\u001e\u008e\u001e¸Ý'1©WX[\u0093ãóÑßAf\u0092aiÇÒa\u009f\"iv d\u0000Xh<\u0000Ðà:àHÑ\f®}$W3n,\rX(Õ\u0088h\rFx\u000få6";
      int var17 = "dè=½²\"\u0083\u0001åL\u008a'\u001e\u008e\u001e¸Ý'1©WX[\u0093ãóÑßAf\u0092aiÇÒa\u009f\"iv d\u0000Xh<\u0000Ðà:àHÑ\f®}$W3n,\rX(Õ\u0088h\rFx\u000få6"
         .length();
      char var14 = '(';
      int var24 = -1;

      label55:
      while (true) {
         String var25 = var15.substring(++var24, var24 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var36;
                  if ((var24 += var14) >= var17) {
                     c = var18;
                     d = new ConcurrentHashMap();
                     Cipher var1;
                     var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var2 = 1; var2 < 8; var2++) {
                        var10003[var2] = (byte)(var20 << var2 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var0 = new long[23];
                     int var4 = 0;
                     String var5 = "I\u0095×\u0014tI\u0097\u0098PRïá\u0090)\u0012¸\u008a#^\nó\u007fÜnöù#\u001e²qÚÌ(°\u0006u\u007fg\u0004c¤\u0089ÔD\u0097Gæ\u001cE\u0080\u008c\u0000\u0084Ê!ÀÒ\u009c·\r\u0003\u0006\u009e\\\\Æß©pÑ\u0000w4\u0089¼p\u0015 ÷á%hO×â!£rT\u0007C\u0004Í¸\u007fëw$8¦\u001ee9\u000e5ÇE×B\u00ad¬Ç\u0010e\"gß\u000eX\u0005M¼$ô\u009b\u000b\u008c\u0003¾\u009b\u000fËD(\u001a^æcWP\u008aiåo¢d\\þ}îY\u0081\u001cç7\u009aê/%\u000eH\u0083\u008dÖ\u0082Á\u008c'";
                     int var6 = "I\u0095×\u0014tI\u0097\u0098PRïá\u0090)\u0012¸\u008a#^\nó\u007fÜnöù#\u001e²qÚÌ(°\u0006u\u007fg\u0004c¤\u0089ÔD\u0097Gæ\u001cE\u0080\u008c\u0000\u0084Ê!ÀÒ\u009c·\r\u0003\u0006\u009e\\\\Æß©pÑ\u0000w4\u0089¼p\u0015 ÷á%hO×â!£rT\u0007C\u0004Í¸\u007fëw$8¦\u001ee9\u000e5ÇE×B\u00ad¬Ç\u0010e\"gß\u000eX\u0005M¼$ô\u009b\u000b\u008c\u0003¾\u009b\u000fËD(\u001a^æcWP\u008aiåo¢d\\þ}îY\u0081\u001cç7\u009aê/%\u000eH\u0083\u008dÖ\u0082Á\u008c'"
                        .length();
                     byte var3 = 0;

                     label37:
                     while (true) {
                        var10001 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
                        long[] var28 = var0;
                        var10001 = var4++;
                        long var40 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var47 = -1;

                        while (true) {
                           long var8 = var40;
                           byte[] var10 = var1.doFinal(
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
                           long var49 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var47) {
                              case 0:
                                 var28[var10001] = var49;
                                 if (var3 >= var6) {
                                    r = d<"Ç">(
                                       100.0F,
                                       200.0F,
                                       100.0F,
                                       0.0F,
                                       0.0F,
                                       d<"S">(7096031764295508216L, var20),
                                       3.0F,
                                       d<"S">(7095198073123643140L, var20),
                                       7094717962758924108L,
                                       var20
                                    );
                                    e = d<"Ç">(20.0F, 1.0F, 7094488333468375463L, var20);
                                    int[] var42 = new int[(int)var0[9]];
                                    var42[0] = (int)var0[22];
                                    var42[1] = (int)var0[4];
                                    var42[2] = (int)var0[12];
                                    var42[3] = (int)var0[21];
                                    var42[4] = (int)var0[14];
                                    var42[5] = (int)var0[5];
                                    var42[(int)var0[19]] = (int)var0[17];
                                    H = new pd(
                                       var42,
                                       d<"Ç">(
                                          d<"S">(7095198073123643140L, var20),
                                          d<"S">(7095198073123643140L, var20),
                                          d<"Ç">(12.0F, 12.0F, 12.0F, 7094949963125437325L, var20),
                                          d<"Ç">(24.0F, 24.0F, 27.0F, 7094949963125437325L, var20),
                                          d<"S">(7095036297837581314L, var20),
                                          7095370327971321205L,
                                          var20
                                       ),
                                       e,
                                       r
                                    );
                                    t = new pd(
                                       new int[]{(int)var0[18], (int)var0[4], (int)var0[13]},
                                       d<"Ç">(
                                          d<"S">(7095198073123643140L, var20),
                                          d<"Ç">(255.0F, 58.0F, 47.0F, 7094949963125437325L, var20),
                                          d<"Ç">(14.0F, 2.0F, 1.0F, 7094949963125437325L, var20),
                                          d<"Ç">(43.0F, 20.0F, 19.0F, 7094949963125437325L, var20),
                                          d<"Ç">(255.0F, 58.0F, 47.0F, 7094949963125437325L, var20),
                                          7095370327971321205L,
                                          var20
                                       ),
                                       e,
                                       r
                                    );
                                    n = new pd(
                                       new int[]{(int)var0[10], (int)var0[8], (int)var0[5], (int)var0[13]},
                                       d<"Ç">(
                                          d<"S">(7095198073123643140L, var20),
                                          d<"Ç">(255.0F, 191.0F, 0.0F, 7094949963125437325L, var20),
                                          d<"Ç">(15.0F, 12.0F, 2.0F, 7094949963125437325L, var20),
                                          d<"Ç">(45.0F, 35.0F, 10.0F, 7094949963125437325L, var20),
                                          d<"Ç">(255.0F, 191.0F, 0.0F, 7094949963125437325L, var20),
                                          7095370327971321205L,
                                          var20
                                       ),
                                       e,
                                       r
                                    );
                                    int[] var43 = new int[(int)var0[9]];
                                    var43[0] = (int)var0[3];
                                    var43[1] = (int)var0[20];
                                    var43[2] = (int)var0[4];
                                    var43[3] = (int)var0[16];
                                    var43[4] = (int)var0[21];
                                    var43[5] = (int)var0[5];
                                    var43[(int)var0[19]] = (int)var0[13];
                                    M = new pd(
                                       var43,
                                       d<"Ç">(
                                          d<"S">(7095198073123643140L, var20),
                                          d<"Ç">(46.0F, 204.0F, 113.0F, 7094949963125437325L, var20),
                                          d<"Ç">(2.0F, 12.0F, 8.0F, 7094949963125437325L, var20),
                                          d<"Ç">(10.0F, 35.0F, 20.0F, 7094949963125437325L, var20),
                                          d<"Ç">(46.0F, 204.0F, 113.0F, 7094949963125437325L, var20),
                                          7095370327971321205L,
                                          var20
                                       ),
                                       e,
                                       r
                                    );
                                    I = new pd(
                                       new int[]{(int)var0[1], (int)var0[5], (int)var0[14], (int)var0[4]},
                                       d<"Ç">(
                                          d<"S">(7095198073123643140L, var20),
                                          d<"Ç">(79.0F, 124.0F, 255.0F, 7094949963125437325L, var20),
                                          d<"Ç">(5.0F, 5.0F, 8.0F, 7094949963125437325L, var20),
                                          d<"Ç">(8.0F, 10.0F, 20.0F, 7094949963125437325L, var20),
                                          d<"Ç">(79.0F, 124.0F, 255.0F, 7094949963125437325L, var20),
                                          7095370327971321205L,
                                          var20
                                       ),
                                       e,
                                       r
                                    );
                                    int[] var44 = new int[(int)var0[2]];
                                    var44[0] = (int)var0[7];
                                    var44[1] = (int)var0[21];
                                    var44[2] = (int)var0[11];
                                    var44[3] = (int)var0[4];
                                    var44[4] = (int)var0[6];
                                    var44[5] = (int)var0[13];
                                    var44[(int)var0[19]] = (int)var0[4];
                                    var44[(int)var0[9]] = (int)var0[16];
                                    Z = new pd(
                                       var44,
                                       d<"Ç">(
                                          d<"S">(7095198073123643140L, var20),
                                          d<"S">(7096447190847395178L, var20),
                                          d<"Ç">(10.0F, 10.0F, 22.0F, 7094949963125437325L, var20),
                                          d<"Ç">(22.0F, 22.0F, 38.0F, 7094949963125437325L, var20),
                                          d<"S">(7096447190847395178L, var20),
                                          7095370327971321205L,
                                          var20
                                       ),
                                       e,
                                       r
                                    );
                                    int[] var45 = new int[(int)var0[19]];
                                    var45[0] = (int)var0[15];
                                    var45[1] = (int)var0[14];
                                    var45[2] = (int)var0[16];
                                    var45[3] = (int)var0[0];
                                    var45[4] = (int)var0[5];
                                    var45[5] = (int)var0[4];
                                    l = new pd(
                                       var45,
                                       d<"Ç">(
                                          d<"S">(7095198073123643140L, var20),
                                          d<"S">(7095036297837581314L, var20),
                                          d<"Ç">(13.0F, 4.0F, 25.0F, 7094949963125437325L, var20),
                                          d<"Ç">(26.0F, 16.0F, 40.0F, 7094949963125437325L, var20),
                                          d<"S">(7095036297837581314L, var20),
                                          7095370327971321205L,
                                          var20
                                       ),
                                       e,
                                       r
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var49;
                                 if (var3 < var6) {
                                    continue label37;
                                 }

                                 var5 = "¸\u001cBým@\u001afË7ïN\u008c¢dÚ";
                                 var6 = "¸\u001cBým@\u001afË7ïN\u008c¢dÚ".length();
                                 var3 = 0;
                           }

                           byte var34 = var3;
                           var3 += 8;
                           var7 = var5.substring(var34, var3).getBytes("ISO-8859-1");
                           var28 = var0;
                           var10001 = var4++;
                           var40 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var47 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var36;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label55;
                  }

                  var15 = "ÊfØÆ`¢à\u0011!¬\u0017-\f\u001a-f\u0018Éý´Gü3ò\u001a\u0001Ê\u00844T\u001a\u0019Ò\u00844MWä)éÙ";
                  var17 = "ÊfØÆ`¢à\u0011!¬\u0017-\f\u001a-f\u0018Éý´Gü3ò\u001a\u0001Ê\u00844T\u001a\u0019Ò\u00844MWä)éÙ".length();
                  var14 = 16;
                  var24 = -1;
            }

            var25 = var15.substring(++var24, var24 + var14);
            var10001 = 0;
         }
      }
   }

   private static Pl b(Pl var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14708;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = d.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])f.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/pd", var11);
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
         throw new RuntimeException("a/pd" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (o[var4] != null) {
         return var4;
      }

      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 32;
         case 1 -> 5;
         case 2 -> 28;
         case 3 -> 6;
         case 4 -> 36;
         case 5 -> 10;
         case 6 -> 29;
         case 7 -> 24;
         case 8 -> 8;
         case 9 -> 4;
         case 10 -> 33;
         case 11 -> 45;
         case 12 -> 3;
         case 13 -> 23;
         case 14 -> 61;
         case 15 -> 56;
         case 16 -> 62;
         case 17 -> 14;
         case 18 -> 42;
         case 19 -> 34;
         case 20 -> 57;
         case 21 -> 26;
         case 22 -> 52;
         case 23 -> 7;
         case 24 -> 20;
         case 25 -> 63;
         case 26 -> 44;
         case 27 -> 41;
         case 28 -> 1;
         case 29 -> 9;
         case 30 -> 21;
         case 31 -> 39;
         case 32 -> 46;
         case 33 -> 59;
         case 34 -> 19;
         case 35 -> 17;
         case 36 -> 60;
         case 37 -> 40;
         case 38 -> 35;
         case 39 -> 15;
         case 40 -> 13;
         case 41 -> 27;
         case 42 -> 49;
         case 43 -> 37;
         case 44 -> 0;
         case 45 -> 22;
         case 46 -> 16;
         case 47 -> 11;
         case 48 -> 58;
         case 49 -> 12;
         case 50 -> 38;
         case 51 -> 55;
         case 52 -> 48;
         case 53 -> 31;
         case 54 -> 30;
         case 55 -> 47;
         case 56 -> 51;
         case 57 -> 53;
         case 58 -> 50;
         case 59 -> 54;
         case 60 -> 43;
         case 61 -> 18;
         case 62 -> 2;
         default -> 25;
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

      o[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      m[0] = "6\u0011\u0011v";
      m[1] = "Wg<5";
      m[2] = "ueX\n";
      m[3] = boolean.class;
      o[3] = "java/lang/Boolean";
      m[4] = void.class;
      o[4] = "java/lang/Void";
      m[5] = "8L\u00188";
      m[6] = "Rm{w\u000b42";
      m[7] = "+umN";
      m[8] = "Ig\u0000w";
      m[9] = "\u0011XCy";
      m[10] = "uA1[M";
      m[11] = "5\u001e\u001f\u0017!";
      m[12] = "B`>Y\u0003n\"";
      m[13] = "\u001d \f7";
      m[14] = float.class;
      o[14] = "java/lang/Float";
      m[15] = "sT\u001b,_&x[\nc>(sP\u000e9";
      m[16] = "!)\u0012x\r\u0016o5\u0004h}&\u0010{\u0015|\u001d\n|5\tj\r";
      m[17] = "E\u0002=FAP\u0011An*A\"LJ:S\u0002\u001b\u0005\u000b3K8";
      m[18] = "El\u0013ye\u001f\u0001hR \n${0\u000f>l\u0014\u001e3\u00068zv";
      m[19] = "`\u0015M;J)4V\u001eWc[i]J.\tb \u001cC63bj\rYm\n++\u0004AW\na:\u001e\u001anC 3\u0006 n\t1)]\u0019'H81g\u0019mY\"j^P,P:PWR:_\"\"\u0003\u0011i3";
      m[20] = "\u001f\u0007a\u001do|O\u0000%\u001f\u00039&Y=\u0003`}C\u001f&\u000e~A\u001c\u001c6D:}JR`\u0013\u0003";
      m[21] = "\u0005R=Uw\u000eKN+E\u0007\r4Xb[~]QS+Rwb]\n7L8\u0007VC>E\u0007\u000b\u000f_ \nb\u0000FV)56\u0001PQ)Yx\u001dFAY";
      m[22] = "|4W\u001bHQ2(A\u000b8\\MfP\u001fXM!(L\tH";
      m[23] = "x3(s\u001a\u0018,p{\u001f1jw#=y\u0001\u000ft*;oc";
      m[24] = "w%\u0007\u0006o0#fTjlB~m\u0000\u0013,{7,\t\u000b\u0016";
      m[25] = "e\bH\u001bbt&\u001a\u0000\u000e\u000bV^A\u0013Otj2\u001e@Me\r";
      m[26] = "\bN/8fU\\\u000e7u\u0002Y8\u0019rk{\b]\u0012;br7QK'|=RZ\u0002.u\u0002^\u0003\u001e0:gUJ\u00179\u0005k\fV\tv``E_\u0000Il9YAO,gpPHpp?hN\u0002I9~aV8\u0019rk{\b]\u0012;br7\t\u0013-er[G\u000f;u\u0002\u0007\u0006\u0016ta`SF\u000e9\u0005";
      m[27] = "oW\u0006*>7)U\u0003x[1S\u0018C&c*7\u0015\u0005i [n[\f/*?c\u001dCl[";
      m[28] = "0v~\u0014=\u000e`q:\u0016Qz\t(\"\n2\u000fln9\u0007,3";
      m[29] = "4!b7<D`azzXt\u0004 fr>Da#ot(&";
      m[30] = "\b\rb]\u000f$L\t#\u0004`66\u0007'\f\u0019rS\fn\u0005\u0010M_Ur\u001b_(T\u001c{\u0012`sU\u0010#\r\t7QQzb";
      m[31] = "Lml\u001d.b\u0018.?q\u0007\u0010E%k\bm)\fdb\u0010W";
      m[32] = "5[\u001a%}1vIR0\u0014\t\u000e\u0012Aqk/bM\u0012szH4]Fr-tb\u0013\u0010%\u0014";
      m[33] = "UnIBAg\u0001-\u001a.u\u0015\\&NW\u0002,\u0015gGO8";
      m[34] = "NF%q>\u0015\u0000Z3aN?\u007f\u0014\"u.\t\u0013Z>c>";
      m[35] = "\u0007\u0017$$*qSTwH6\u0003\u000e_#1i:G\u001e*)S";
      m[36] = "\u0001\u0013yI\u0010\nO\u000foY`\"0A~M\u0000\u0016\\\u000fb[\u0010";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = m[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(o[var4], false, pd.class.getClassLoader());
            m[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = o[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            m[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  m[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(1102116324102652L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = o[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            m[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(1102116324102652L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  m[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(1102116324102652L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 162 && var8 != 253 && var8 != 'S' && var8 != 240) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)m[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'T') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 199) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)m[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 162) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 253) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'S') {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/pd" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
