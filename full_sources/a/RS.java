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

public class RS {
   private static final int I;
   private static final double R = 1024.0;
   private final Map<zZ, nT> p;
   private static String[] g;
   private static final long a = odd.ts(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[13];
   private static final String[] f = new String[13];

   public RS() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/RS.a J
      // 03: ldc2_w 19597917168137
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 82387917503724
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w 5616247592187535923
      // 13: lload 1
      // 14: invokedynamic ¢ (JJ)[Ljava/lang/String; bsm=a/RS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: aload 0
      // 1a: invokespecial java/lang/Object.<init> ()V
      // 1d: astore 5
      // 1f: aload 0
      // 20: new a/vo
      // 23: dup
      // 24: aload 0
      // 25: sipush 8469
      // 28: ldc2_w 6308714705121669709
      // 2b: lload 1
      // 2c: lxor
      // 2d: invokedynamic p (IJ)I bsm=a/RS.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: lload 3
      // 33: ldc 0.75
      // 35: bipush 1
      // 36: invokespecial a/vo.<init> (La/RS;IJFZ)V
      // 39: putfield a/RS.p Ljava/util/Map;
      // 3c: aload 5
      // 3e: ifnull 72
      // 41: ldc2_w 5616019960951084215
      // 44: lload 1
      // 45: invokedynamic ¢ (JJ)Z bsm=a/RS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ifeq 68
      // 4d: goto 5a
      // 50: ldc2_w 5616124002009642809
      // 53: lload 1
      // 54: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/RS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: bipush 0
      // 5b: goto 69
      // 5e: ldc2_w 5616124002009642809
      // 61: lload 1
      // 62: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/RS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: bipush 1
      // 69: ldc2_w 5616153079883948378
      // 6c: lload 1
      // 6d: invokedynamic ¢ (ZJJ)V bsm=a/RS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: return
      // try (16 -> 36): 37 a/Pl
      // try (32 -> 43): 43 a/Pl
   }

   public void u(List<ij> param1, boolean param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/RS.a J
      // 03: ldc2_w 57178271572411
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 6098962296198
      // 0f: lxor
      // 10: lstore 6
      // 12: dup2
      // 13: ldc2_w 58919586194779
      // 16: lxor
      // 17: lstore 8
      // 19: pop2
      // 1a: ldc2_w -8195761048191508095
      // 1d: lload 4
      // 1f: invokedynamic ¢ (JJ)[Ljava/lang/String; bsm=a/RS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: astore 10
      // 26: iload 2
      // 27: ifeq 5f
      // 2a: aload 0
      // 2b: aload 1
      // 2c: lload 6
      // 2e: iload 3
      // 2f: bipush 3
      // 30: anewarray 4
      // 33: dup_x1
      // 34: swap
      // 35: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 38: bipush 2
      // 39: swap
      // 3a: aastore
      // 3b: dup_x2
      // 3c: dup_x2
      // 3d: pop
      // 3e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 41: bipush 1
      // 42: swap
      // 43: aastore
      // 44: dup_x1
      // 45: swap
      // 46: bipush 0
      // 47: swap
      // 48: aastore
      // 49: invokevirtual a/RS.n ([Ljava/lang/Object;)V
      // 4c: aload 10
      // 4e: ifnull 8f
      // 51: goto 5f
      // 54: ldc2_w -8195884106729343861
      // 57: lload 4
      // 59: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/RS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: aload 0
      // 60: aload 1
      // 61: iload 3
      // 62: lload 8
      // 64: bipush 3
      // 65: anewarray 4
      // 68: dup_x2
      // 69: dup_x2
      // 6a: pop
      // 6b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6e: bipush 2
      // 6f: swap
      // 70: aastore
      // 71: dup_x1
      // 72: swap
      // 73: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 76: bipush 1
      // 77: swap
      // 78: aastore
      // 79: dup_x1
      // 7a: swap
      // 7b: bipush 0
      // 7c: swap
      // 7d: aastore
      // 7e: invokevirtual a/RS.e ([Ljava/lang/Object;)V
      // 81: goto 8f
      // 84: ldc2_w -8195884106729343861
      // 87: lload 4
      // 89: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/RS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: athrow
      // 8f: return
      // try (18 -> 47): 48 a/Pl
      // try (20 -> 77): 78 a/Pl
   }

   private void n(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Boolean
      // 007: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 00a: istore 3
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 4
      // 016: pop
      // 017: getstatic a/RS.a J
      // 01a: lload 4
      // 01c: lxor
      // 01d: lstore 4
      // 01f: ldc2_w -3729084073175112708
      // 022: lload 4
      // 024: invokedynamic ¢ (JJ)[Ljava/lang/String; bsm=a/RS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: invokestatic a/Rc.I ()La/C0D;
      // 02c: astore 7
      // 02e: aload 1
      // 02f: bipush 0
      // 030: aaload
      // 031: checkcast java/util/List
      // 034: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 039: astore 8
      // 03b: astore 6
      // 03d: aload 8
      // 03f: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 044: ifeq 122
      // 047: aload 8
      // 049: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 04e: checkcast a/ij
      // 051: astore 9
      // 053: aload 6
      // 055: aload 9
      // 057: invokevirtual a/ij.AF ()La/W5;
      // 05a: invokestatic a/a2.e (La/W5;)La/Cut;
      // 05d: astore 10
      // 05f: lconst_1
      // 060: lload 4
      // 062: lcmp
      // 063: ifgt 06b
      // 066: ifnonnull 12e
      // 069: aload 6
      // 06b: lconst_1
      // 06c: lload 4
      // 06e: lcmp
      // 06f: ifgt 11f
      // 072: ifnonnull 11d
      // 075: goto 083
      // 078: ldc2_w -3729207399073188106
      // 07b: lload 4
      // 07d: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/RS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: iload 3
      // 084: ifeq 0de
      // 087: goto 095
      // 08a: ldc2_w -3729207399073188106
      // 08d: lload 4
      // 08f: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/RS.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: aload 9
      // 097: invokevirtual a/ij.pr ()La/pD;
      // 09a: invokedynamic apply ()Ljava/util/function/UnaryOperator; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/RS.lambda$renderBoxes$0 (La/od;)La/od;, (La/od;)La/od; ]
      // 09f: invokeinterface a/pD.y (Ljava/util/function/UnaryOperator;)La/pD; 2
      // 0a4: astore 11
      // 0a6: aload 7
      // 0a8: getstatic a/a2.s La/CPq;
      // 0ab: aload 11
      // 0ad: bipush 3
      // 0ae: anewarray 4
      // 0b1: dup_x1
      // 0b2: swap
      // 0b3: bipush 2
      // 0b4: swap
      // 0b5: aastore
      // 0b6: dup_x1
      // 0b7: swap
      // 0b8: bipush 1
      // 0b9: swap
      // 0ba: aastore
      // 0bb: dup_x1
      // 0bc: swap
      // 0bd: bipush 0
      // 0be: swap
      // 0bf: aastore
      // 0c0: invokestatic a/RS.u ([Ljava/lang/Object;)La/bT;
      // 0c3: aload 10
      // 0c5: aload 9
      // 0c7: invokevirtual a/ij.Nn ()F
      // 0ca: f2d
      // 0cb: bipush 1
      // 0cc: anewarray 4
      // 0cf: dup_x2
      // 0d0: dup_x2
      // 0d1: pop
      // 0d2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0d5: bipush 0
      // 0d6: swap
      // 0d7: aastore
      // 0d8: invokestatic a/RS.u ([Ljava/lang/Object;)La/od;
      // 0db: invokevirtual a/bT.r (La/Cut;La/od;)V
      // 0de: aload 7
      // 0e0: getstatic a/a2.j La/CPq;
      // 0e3: aload 9
      // 0e5: invokevirtual a/ij.pr ()La/pD;
      // 0e8: bipush 3
      // 0e9: anewarray 4
      // 0ec: dup_x1
      // 0ed: swap
      // 0ee: bipush 2
      // 0ef: swap
      // 0f0: aastore
      // 0f1: dup_x1
      // 0f2: swap
      // 0f3: bipush 1
      // 0f4: swap
      // 0f5: aastore
      // 0f6: dup_x1
      // 0f7: swap
      // 0f8: bipush 0
      // 0f9: swap
      // 0fa: aastore
      // 0fb: invokestatic a/RS.u ([Ljava/lang/Object;)La/bT;
      // 0fe: aload 10
      // 100: aload 9
      // 102: invokevirtual a/ij.Nn ()F
      // 105: f2d
      // 106: ldc2_w 0.5
      // 109: dmul
      // 10a: bipush 1
      // 10b: anewarray 4
      // 10e: dup_x2
      // 10f: dup_x2
      // 110: pop
      // 111: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 114: bipush 0
      // 115: swap
      // 116: aastore
      // 117: invokestatic a/RS.u ([Ljava/lang/Object;)La/od;
      // 11a: invokevirtual a/bT.r (La/Cut;La/od;)V
      // 11d: aload 6
      // 11f: ifnull 03d
      // 122: aload 7
      // 124: lload 4
      // 126: lconst_0
      // 127: lcmp
      // 128: ifle 04e
      // 12b: invokestatic a/Rc.e (La/C0D;)V
      // 12e: return
      // try (46 -> 53): 54 a/Pl
      // try (47 -> 60): 61 a/Pl
   }

   private static bT u(Object[] var0) {
      return ((C0D)var0[0]).x((CPq)var0[1], a2.O((pD)var0[2], true), i3.Z);
   }

   private static od u(Object[] var0) {
      return od.T.k((Double)var0[0]);
   }

   private void e(Object[] var1) {
      long var2 = (Long)var1[2];
      boolean var4 = (Boolean)var1[1];
      var2 = a ^ var2;
      long var6 = var2 ^ 48406474421733L;
      C0D var9 = Rc.I();
      String[] var10000 = b<"¢">(-8871367987795399903L, var2);
      Iterator var10 = ((List)var1[0]).iterator();
      String[] var8 = var10000;

      label37:
      while (var10.hasNext()) {
         ij var11 = (ij)var10.next();

         do {
            Object[] var19 = var8;
            W5 var12 = var11.AF();
            Object[] var10006 = new Object[]{null, var12, var4};
            var10006[0] = var6;
            nT var13 = this.p(var10006);
            Cut var14 = Cut.m(new cI(var12.Z, var12.p, var12.c));
            od var15 = u(new Object[]{(double)var11.Nn()});
            pD var16 = var11.pr().y(var0 -> var0.m(170.0));

            try {
               C0D var10001 = var9;
               CPq var10002 = var13.NA();
               Object[] var10005 = new Object[]{null, null, var11.pr()};
               Object[] var20 = var10005;
               var10005[1] = var10002;
               if (1000829236268355456L >= var2) {
                  var10005[0] = var9;
                  u(var10005).r(var14, var15);
                  if (var19 != null) {
                     return;
                  }

                  Object[] var10004 = new Object[]{null, var13.N0(), var16};
                  var20 = var10004;
                  var10001 = var9;
                  var19 = var10004;
               }

               var20[0] = var10001;
               u(var19).r(var14, var15);
               if (var8 == null) {
                  continue label37;
               }
            } catch (Pl var17) {
               throw b<"¢">(var17, -8871526414453457365L, var2);
            }
         } while (var2 <= 1L);
         break;
      }

      Rc.e(var9);
   }

   private nT p(Object[] var1) {
      W5 var5 = (W5)var1[1];
      long var3 = (Long)var1[0];
      var3 = a ^ var3;
      long var6 = var3 ^ 75222034594883L;
      zZ var8 = new zZ(n(new Object[]{var5.U - var5.Z}), n(new Object[]{var5.I - var5.p}), n(new Object[]{var5.D - var5.c}), (Boolean)var1[2]);
      return this.p.computeIfAbsent(var8, this::o);
   }

   private nT o(long var1, zZ var3) {
      var1 = a ^ var1;
      long var4 = var1 ^ 92266479211642L;
      W5 var6 = new W5(0.0, 0.0, 0.0, var3.G5(), var3.Gk(), var3.Gw());
      CJb var7 = new CJb();
      this.o(new Object[]{var7, var6, 1.0F});
      CJb var8 = new CJb();
      boolean var10004 = var3.mO();
      Object[] var10007 = new Object[]{null, null, null, null, var4};
      var10007[3] = var10004;
      var10007[2] = 1.0F;
      var10007[1] = var6;
      var10007[0] = var8;
      this.x(var10007);
      return new nT(var7.L(), var8.L());
   }

   private static double n(Object[] var0) {
      double var1 = (Double)var0[0];
      return Math.round(var1 * 1024.0) / 1024.0;
   }

   private void o(Object[] var1) {
      CJb var3 = (CJb)var1[0];
      W5 var4 = (W5)var1[1];
      float var2 = (Float)var1[2];
      double var5 = var4.Z;
      double var7 = var4.p;
      double var9 = var4.c;
      double var11 = var4.U;
      double var13 = var4.I;
      double var15 = var4.D;
      this.b(new Object[]{var3, new cI(var5, var7, var9), new cI(var11, var7, var9), new cI(var11, var13, var9), new cI(var5, var13, var9), cI.Z, var2});
      this.b(new Object[]{var3, new cI(var11, var7, var15), new cI(var5, var7, var15), new cI(var5, var13, var15), new cI(var11, var13, var15), cI.n, var2});
      this.b(new Object[]{var3, new cI(var5, var7, var15), new cI(var5, var7, var9), new cI(var5, var13, var9), new cI(var5, var13, var15), cI.A, var2});
      this.b(new Object[]{var3, new cI(var11, var7, var9), new cI(var11, var7, var15), new cI(var11, var13, var15), new cI(var11, var13, var9), cI.S, var2});
   }

   private void b(Object[] var1) {
      cI var6 = (cI)var1[4];
      cI var7 = (cI)var1[2];
      cI var3 = (cI)var1[3];
      cI var4 = (cI)var1[5];
      CJb var8 = (CJb)var1[0];
      cI var5 = (cI)var1[1];
      float var2 = (Float)var1[6];
      Object[] var10008 = new Object[]{null, null, null, null, null, var2};
      var10008[4] = 1.0;
      var10008[3] = 0.0;
      var10008[2] = var4;
      var10008[1] = var5;
      var10008[0] = var8;
      int var9 = this.R(var10008);
      var10008 = new Object[]{null, null, null, null, null, var2};
      var10008[4] = 1.0;
      var10008[3] = 1.0;
      var10008[2] = var4;
      var10008[1] = var7;
      var10008[0] = var8;
      int var10 = this.R(var10008);
      var10008 = new Object[]{null, null, null, null, null, 0.0F};
      var10008[4] = 0.0;
      var10008[3] = 1.0;
      var10008[2] = var4;
      var10008[1] = var3;
      var10008[0] = var8;
      int var11 = this.R(var10008);
      var10008 = new Object[]{null, null, null, null, null, 0.0F};
      var10008[4] = 0.0;
      var10008[3] = 0.0;
      var10008[2] = var4;
      var10008[1] = var6;
      var10008[0] = var8;
      int var12 = this.R(var10008);
      var8.Q(var9, var10, var11, var12);
   }

   private void x(Object[] var1) {
      float var5 = (Float)var1[2];
      W5 var7 = (W5)var1[1];
      boolean var6 = (Boolean)var1[3];
      CJb var4 = (CJb)var1[0];
      long var2 = (Long)var1[4];
      var2 = a ^ var2;
      double var8 = var7.U - var7.Z;
      double var10 = var7.D - var7.c;

      try {
         double var10003 = var7.Z;
         double var10004 = var7.c;
         double var10005 = var7.U;
         double var10006 = var7.D;
         Object[] var10009 = new Object[]{null, null, null, null, null, null, var5 * 0.35F};
         var10009[5] = var10006;
         var10009[4] = var10005;
         var10009[3] = var10004;
         var10009[2] = var10003;
         var10009[1] = var7;
         var10009[0] = var4;
         this.F(var10009);
         if (!var6) {
            return;
         }
      } catch (Pl var14) {
         throw b<"¢">(var14, -665036552769450996L, var2);
      }

      double var12 = Math.min(0.04, Math.min(var8, var10) * 0.5);
      double var16 = var7.Z;
      double var20 = var7.c;
      double var24 = var7.U;
      double var28 = var7.c + var12;
      Object[] var32 = new Object[]{null, null, null, null, null, null, var5};
      var32[5] = var28;
      var32[4] = var24;
      var32[3] = var20;
      var32[2] = var16;
      var32[1] = var7;
      var32[0] = var4;
      this.F(var32);
      var16 = var7.Z;
      var20 = var7.D - var12;
      var24 = var7.U;
      var28 = var7.D;
      var32 = new Object[]{null, null, null, null, null, null, var5};
      var32[5] = var28;
      var32[4] = var24;
      var32[3] = var20;
      var32[2] = var16;
      var32[1] = var7;
      var32[0] = var4;
      this.F(var32);
      var16 = var7.Z;
      var20 = var7.c + var12;
      var24 = var7.Z + var12;
      var28 = var7.D - var12;
      var32 = new Object[]{null, null, null, null, null, null, var5};
      var32[5] = var28;
      var32[4] = var24;
      var32[3] = var20;
      var32[2] = var16;
      var32[1] = var7;
      var32[0] = var4;
      this.F(var32);
      var16 = var7.U - var12;
      var20 = var7.c + var12;
      var24 = var7.U;
      var28 = var7.D - var12;
      var32 = new Object[]{null, null, null, null, null, null, var5};
      var32[5] = var28;
      var32[4] = var24;
      var32[3] = var20;
      var32[2] = var16;
      var32[1] = var7;
      var32[0] = var4;
      this.F(var32);
   }

   private void F(Object[] var1) {
      double var7 = (Double)var1[3];
      double var9 = (Double)var1[4];
      double var5 = (Double)var1[2];
      float var2 = (Float)var1[6];
      CJb var3 = (CJb)var1[0];
      double var11 = (Double)var1[5];
      W5 var4 = (W5)var1[1];
      double var13 = var4.U - var4.Z;
      double var15 = var4.D - var4.c;
      double var17 = (var5 - var4.Z) / var13;
      double var19 = (var9 - var4.Z) / var13;
      double var21 = (var7 - var4.c) / var15;
      double var23 = (var11 - var4.c) / var15;
      cI var25 = cI.p;
      cI var10002 = new cI(var5, var4.p, var7);
      Object[] var10008 = new Object[]{null, null, null, null, null, var2};
      var10008[4] = var21;
      var10008[3] = var17;
      var10008[2] = var25;
      var10008[1] = var10002;
      var10008[0] = var3;
      int var26 = this.R(var10008);
      var10002 = new cI(var9, var4.p, var7);
      var10008 = new Object[]{null, null, null, null, null, var2};
      var10008[4] = var21;
      var10008[3] = var19;
      var10008[2] = var25;
      var10008[1] = var10002;
      var10008[0] = var3;
      int var27 = this.R(var10008);
      var10002 = new cI(var9, var4.p, var11);
      var10008 = new Object[]{null, null, null, null, null, var2};
      var10008[4] = var23;
      var10008[3] = var19;
      var10008[2] = var25;
      var10008[1] = var10002;
      var10008[0] = var3;
      int var28 = this.R(var10008);
      var10002 = new cI(var5, var4.p, var11);
      var10008 = new Object[]{null, null, null, null, null, var2};
      var10008[4] = var23;
      var10008[3] = var17;
      var10008[2] = var25;
      var10008[1] = var10002;
      var10008[0] = var3;
      int var29 = this.R(var10008);
      var3.Q(var26, var27, var28, var29);
   }

   private int R(Object[] var1) {
      cI var8 = (cI)var1[1];
      float var9 = (Float)var1[5];
      CJb var6 = (CJb)var1[0];
      double var4 = (Double)var1[4];
      cI var7 = (cI)var1[2];
      double var2 = (Double)var1[3];
      return var6.J(var8, var7, var2, var4, new od(1.0, 1.0, 1.0, var9));
   }

   public static void m(String[] var0) {
      g = var0;
   }

   public static String[] i() {
      return g;
   }

   static {
      long var11 = a ^ 72873427169281L;
      a();
      b<"¢">(null, 2303928797598961817L, var11);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "¡ù\u0099ýf{Ç<Úrø-I\u0011ÛÉ";
      int var5 = "¡ù\u0099ýf{Ç<Úrø-I\u0011ÛÉ".length();
      byte var2 = 0;

      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         var10001 = var3++;
         long var8 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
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
         long var10004 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         byte var14 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      b = var6;
      c = new ConcurrentHashMap();
      I = a<"p">(16442, var11 ^ 4649627370132291947L);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 7851;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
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
      long var5 = b[var3];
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
      Object[] var9 = (Object[])d.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/RS", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = c.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/RS" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 52;
         case 1 -> 32;
         case 2 -> 18;
         case 3 -> 12;
         case 4 -> 4;
         case 5 -> 21;
         case 6 -> 6;
         case 7 -> 3;
         case 8 -> 36;
         case 9 -> 54;
         case 10 -> 44;
         case 11 -> 49;
         case 12 -> 51;
         case 13 -> 61;
         case 14 -> 63;
         case 15 -> 34;
         case 16 -> 13;
         case 17 -> 50;
         case 18 -> 24;
         case 19 -> 33;
         case 20 -> 11;
         case 21 -> 27;
         case 22 -> 15;
         case 23 -> 8;
         case 24 -> 20;
         case 25 -> 43;
         case 26 -> 7;
         case 27 -> 14;
         case 28 -> 57;
         case 29 -> 47;
         case 30 -> 59;
         case 31 -> 0;
         case 32 -> 9;
         case 33 -> 37;
         case 34 -> 16;
         case 35 -> 55;
         case 36 -> 22;
         case 37 -> 58;
         case 38 -> 41;
         case 39 -> 19;
         case 40 -> 46;
         case 41 -> 39;
         case 42 -> 62;
         case 43 -> 45;
         case 44 -> 38;
         case 45 -> 10;
         case 46 -> 42;
         case 47 -> 60;
         case 48 -> 31;
         case 49 -> 23;
         case 50 -> 35;
         case 51 -> 48;
         case 52 -> 56;
         case 53 -> 28;
         case 54 -> 5;
         case 55 -> 30;
         case 56 -> 26;
         case 57 -> 29;
         case 58 -> 2;
         case 59 -> 17;
         case 60 -> 53;
         case 61 -> 25;
         case 62 -> 40;
         default -> 1;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "b3-p";
      e[1] = "@c7q\u0007w5C<~\u00168H[/y\u001fq ";
      e[2] = void.class;
      f[2] = "java/lang/Void";
      e[3] = "@3]H";
      e[4] = "&7\tHc\bS\u0017\u0002GrG.\u000f\u0011@{\u000eF";
      e[5] = "(s[_";
      e[6] = boolean.class;
      f[6] = "java/lang/Boolean";
      e[7] = "E\u0014@`>.N\u001bQ/_ E\u0010Uu";
      e[8] = "bj}90ab:q\u0004 \u001fc\u007f}~3o4<sbI% cb~9rcm~\u0004";
      e[9] = "\rj\u000fO>\u007fO\"\u001aR\u000f[6.I\\s+Qj\u0013G2\u0012";
      e[10] = "A\u0003&R8]AS*o #@\u001ez^zZC\u0017-VA";
      e[11] = "\ne\u00038qrH-\u0016%@g1!E+<&Ve\u001f0}\u001f\u000b%\u0014\"/b\ff\u00108@";
      e[12] = "C\bF\bi+CXJ5uUB\u0015\u001a\u0004+,A\u001cM\f\u0010o@\n@Zmh\u0003\u000eZ5";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, RS.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(530278036985180L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(530278036985180L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(530278036985180L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 't' && var8 != 220 && var8 != 'x' && var8 != 'G') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 229) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 162) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 't') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 220) {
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
         throw new RuntimeException("a/RS" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
