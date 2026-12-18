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
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import lombok.Generated;

public class A4 extends AC {
   private final bZ E;
   private final ri Y;
   private final ri a;
   private final ri C;
   private final bA s;
   private boolean j;
   private boolean H;
   private static final long c = odd.ID(MethodHandles.lookup().lookupClass());
   private static final long[] w;
   private static final ConcurrentMap A;
   private static final Map D = new HashMap(13);
   private static final Object[] N = new Object[7];
   private static final String[] U = new String[7];

   public A4(xr var1) {
      long var2 = c ^ 133127141405154L;
      int[] var10002 = new int[c<"e">(8662, 6725021647951715826L ^ var2)];
      var10002[0] = c<"e">(32093, 2504515248739615101L ^ var2);
      var10002[1] = c<"e">(26187, 1252023956489804394L ^ var2);
      var10002[2] = c<"e">(28442, 5108640858982650663L ^ var2);
      var10002[3] = c<"e">(16308, 2407395809908900758L ^ var2);
      var10002[4] = c<"e">(745, 6012465896489549533L ^ var2);
      var10002[5] = c<"e">(26259, 2630107302067640998L ^ var2);
      var10002[c<"e">(3092, 7661377706403754031L ^ var2)] = c<"e">(2849, 3302019559093040910L ^ var2);
      var10002[c<"e">(21294, 6506592137265196805L ^ var2)] = c<"e">(16308, 2407395809908900758L ^ var2);
      var10002[c<"e">(11956, 802329873671475858L ^ var2)] = c<"e">(5077, 397382194563280888L ^ var2);
      var10002[c<"e">(8050, 6506774885477704538L ^ var2)] = c<"e">(15846, 6658790080553828801L ^ var2);
      super(var1, N9.N(var10002), false, false);
      int[] var10004 = new int[c<"e">(4747, 5897050146505027237L ^ var2)];
      var10004[0] = c<"e">(32106, 3231955520930054485L ^ var2);
      var10004[1] = c<"e">(2691, 2124400904094906031L ^ var2);
      var10004[2] = c<"e">(2849, 3302019559093040910L ^ var2);
      var10004[3] = c<"e">(2691, 2124400904094906031L ^ var2);
      var10004[4] = c<"e">(5077, 397382194563280888L ^ var2);
      var10004[5] = c<"e">(28442, 5108640858982650663L ^ var2);
      var10004[c<"e">(3092, 7661377706403754031L ^ var2)] = c<"e">(745, 6012465896489549533L ^ var2);
      var10004[c<"e">(21294, 6506592137265196805L ^ var2)] = c<"e">(26259, 2630107302067640998L ^ var2);
      var10004[c<"e">(11956, 802329873671475858L ^ var2)] = c<"e">(2849, 3302019559093040910L ^ var2);
      var10004[c<"e">(8050, 6506774885477704538L ^ var2)] = c<"e">(16308, 2407395809908900758L ^ var2);
      var10004[c<"e">(8662, 6725021647951715826L ^ var2)] = c<"e">(5077, 397382194563280888L ^ var2);
      var10004[c<"e">(8110, 2497552387333088153L ^ var2)] = c<"e">(15846, 6658790080553828801L ^ var2);
      var10004[c<"e">(26514, 266267097500523441L ^ var2)] = c<"e">(29758, 2101576414189881348L ^ var2);
      this.E = new bZ(var1, N9.N(var10004));
      this.Y = new ri(this.E, N9.N(new int[]{c<"e">(1387, 4055239070573230425L ^ var2), c<"e">(16308, 2407395809908900758L ^ var2)}));
      bZ var10003 = this.E;
      var10004 = new int[c<"e">(26514, 266267097500523441L ^ var2)];
      var10004[0] = c<"e">(24523, 5102687252094821345L ^ var2);
      var10004[1] = c<"e">(4727, 3864688371662581326L ^ var2);
      var10004[2] = c<"e">(745, 6012465896489549533L ^ var2);
      var10004[3] = c<"e">(16893, 3461193445846334915L ^ var2);
      var10004[4] = c<"e">(2691, 2124400904094906031L ^ var2);
      var10004[5] = c<"e">(3664, 5880297116464706165L ^ var2);
      var10004[c<"e">(3092, 7661377706403754031L ^ var2)] = c<"e">(2849, 3302019559093040910L ^ var2);
      var10004[c<"e">(21294, 6506592137265196805L ^ var2)] = c<"e">(2691, 2124400904094906031L ^ var2);
      var10004[c<"e">(11956, 802329873671475858L ^ var2)] = c<"e">(28442, 5108640858982650663L ^ var2);
      var10004[c<"e">(8050, 6506774885477704538L ^ var2)] = c<"e">(10790, 80782022777591319L ^ var2);
      var10004[c<"e">(8662, 6725021647951715826L ^ var2)] = c<"e">(16308, 2407395809908900758L ^ var2);
      var10004[c<"e">(8110, 2497552387333088153L ^ var2)] = c<"e">(4727, 3864688371662581326L ^ var2);
      this.a = new ri(var10003, N9.N(var10004));
      var10003 = this.E;
      var10004 = new int[c<"e">(3092, 7661377706403754031L ^ var2)];
      var10004[0] = c<"e">(32093, 2504515248739615101L ^ var2);
      var10004[1] = c<"e">(2849, 3302019559093040910L ^ var2);
      var10004[2] = c<"e">(30525, 1611499289369971470L ^ var2);
      var10004[3] = c<"e">(31075, 3434188407414883675L ^ var2);
      var10004[4] = c<"e">(15582, 8093353000448409826L ^ var2);
      var10004[5] = c<"e">(29758, 2101576414189881348L ^ var2);
      this.C = new ri(var10003, N9.N(var10004));
      var10004 = new int[c<"e">(2652, 1917120795556902506L ^ var2)];
      var10004[0] = c<"e">(32093, 2504515248739615101L ^ var2);
      var10004[1] = c<"e">(2849, 3302019559093040910L ^ var2);
      var10004[2] = c<"e">(2849, 3302019559093040910L ^ var2);
      var10004[3] = c<"e">(16308, 2407395809908900758L ^ var2);
      var10004[4] = c<"e">(30525, 1611499289369971470L ^ var2);
      var10004[5] = c<"e">(2691, 2124400904094906031L ^ var2);
      var10004[c<"e">(3092, 7661377706403754031L ^ var2)] = c<"e">(9614, 5388749311301245374L ^ var2);
      var10004[c<"e">(21294, 6506592137265196805L ^ var2)] = c<"e">(745, 6012465896489549533L ^ var2);
      var10004[c<"e">(11956, 802329873671475858L ^ var2)] = c<"e">(26259, 2630107302067640998L ^ var2);
      var10004[c<"e">(8050, 6506774885477704538L ^ var2)] = c<"e">(2849, 3302019559093040910L ^ var2);
      var10004[c<"e">(8662, 6725021647951715826L ^ var2)] = c<"e">(16308, 2407395809908900758L ^ var2);
      var10004[c<"e">(8110, 2497552387333088153L ^ var2)] = c<"e">(5077, 397382194563280888L ^ var2);
      var10004[c<"e">(26514, 266267097500523441L ^ var2)] = c<"e">(15846, 6658790080553828801L ^ var2);
      var10004[c<"e">(4747, 5897050146505027237L ^ var2)] = c<"e">(29758, 2101576414189881348L ^ var2);
      bA var10001 = new bA(var1, N9.N(var10004)).d(CFi.X);
      CNH[] var4 = new CNH[c<"e">(8110, 2497552387333088153L ^ var2)];
      var4[0] = ia.N().w().z(iY.rD);
      var4[1] = ia.N().w().z(iY.OA);
      var4[2] = ia.N().w().z(iY.Q);
      var4[3] = ia.N().w().z(iY.LI);
      var4[4] = ia.N().w().z(iY.LF);
      var4[5] = ia.N().w().z(iY.Ly);
      var4[c<"e">(3092, 7661377706403754031L ^ var2)] = ia.N().w().z(iY.V);
      var4[c<"e">(21294, 6506592137265196805L ^ var2)] = ia.N().w().z(iY.rT);
      var4[c<"e">(11956, 802329873671475858L ^ var2)] = ia.N().w().z(iY.LK);
      var4[c<"e">(8050, 6506774885477704538L ^ var2)] = ia.N().w().z(iY.r2);
      var4[c<"e">(8662, 6725021647951715826L ^ var2)] = ia.N().w().z(iY.r0);
      this.s = var10001.L(jW.k(var4));
      this.s.d(Bf.K);
   }

   public boolean V(Pg param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/A4.c J
      // 03: ldc2_w 76970805238207
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -7432251773971502197
      // 0b: lload 2
      // 0c: invokedynamic å (JJ)[La/AY; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 4
      // 16: ifnonnull 3d
      // 19: getfield a/A4.a La/ri;
      // 1c: invokevirtual a/ri.P ()Z
      // 1f: ifeq 90
      // 22: goto 2f
      // 25: ldc2_w -7432137396503443894
      // 28: lload 2
      // 29: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: aload 0
      // 30: goto 3d
      // 33: ldc2_w -7432137396503443894
      // 36: lload 2
      // 37: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 1
      // 3e: invokevirtual a/A4.c (La/Pg;)Z
      // 41: aload 4
      // 43: ifnonnull 69
      // 46: ifeq 90
      // 49: goto 56
      // 4c: ldc2_w -7432137396503443894
      // 4f: lload 2
      // 50: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: aload 1
      // 57: invokeinterface a/Pg.s ()I 1
      // 5c: goto 69
      // 5f: ldc2_w -7432137396503443894
      // 62: lload 2
      // 63: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: aload 4
      // 6b: ifnonnull 8d
      // 6e: bipush 1
      // 6f: if_icmpne 90
      // 72: goto 7f
      // 75: ldc2_w -7432137396503443894
      // 78: lload 2
      // 79: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: bipush 1
      // 80: goto 8d
      // 83: ldc2_w -7432137396503443894
      // 86: lload 2
      // 87: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: goto 91
      // 90: bipush 0
      // 91: ireturn
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 20): 21 a/Pl
      // try (25 -> 30): 31 a/Pl
      // try (29 -> 37): 38 a/Pl
      // try (42 -> 46): 47 a/Pl
      // try (44 -> 52): 53 a/Pl
   }

   public boolean c(Pg param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/A4.c J
      // 03: ldc2_w 85515313042555
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -3089647860003428785
      // 0b: lload 2
      // 0c: invokedynamic å (JJ)[La/AY; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: aload 4
      // 16: ifnonnull 3c
      // 19: ifnull af
      // 1c: goto 29
      // 1f: ldc2_w -3089551062506517618
      // 22: lload 2
      // 23: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: aload 1
      // 2a: aload 4
      // 2c: ifnonnull 52
      // 2f: goto 3c
      // 32: ldc2_w -3089551062506517618
      // 35: lload 2
      // 36: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: invokeinterface a/Pg.W ()Z 1
      // 41: ifne af
      // 44: aload 1
      // 45: goto 52
      // 48: ldc2_w -3089551062506517618
      // 4b: lload 2
      // 4c: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: getstatic a/E5.x La/E5;
      // 55: invokeinterface a/Pg.k (La/E5;)Z 2
      // 5a: aload 4
      // 5c: ifnonnull 96
      // 5f: ifeq af
      // 62: goto 6f
      // 65: ldc2_w -3089551062506517618
      // 68: lload 2
      // 69: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: aload 0
      // 70: getfield a/A4.s La/bA;
      // 73: invokestatic a/ia.N ()La/ia;
      // 76: invokeinterface a/ia.A ()La/mE; 1
      // 7b: aload 1
      // 7c: invokeinterface a/Pg.Q ()La/CNH; 1
      // 81: invokeinterface a/mE.u (La/CNH;)La/CNM; 2
      // 86: invokevirtual a/bA.M (La/CNM;)Z
      // 89: goto 96
      // 8c: ldc2_w -3089551062506517618
      // 8f: lload 2
      // 90: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: athrow
      // 96: aload 4
      // 98: ifnonnull ac
      // 9b: ifeq af
      // 9e: goto ab
      // a1: ldc2_w -3089551062506517618
      // a4: lload 2
      // a5: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: athrow
      // ab: bipush 1
      // ac: goto b0
      // af: bipush 0
      // b0: ireturn
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 20): 21 a/Pl
      // try (25 -> 28): 29 a/Pl
      // try (33 -> 38): 39 a/Pl
      // try (37 -> 51): 52 a/Pl
      // try (56 -> 59): 60 a/Pl
   }

   public boolean i() {
      return this.R(var0 -> true);
   }

   public boolean R(Predicate<Pg> var1) {
      long var2 = c ^ 42007797059704L;
      long var10001 = var2 ^ 51860156359952L;
      int var4 = (int)((var2 ^ 51860156359952L) >>> 32);
      int var5 = (int)((var2 ^ 51860156359952L) << 32 >>> 40);
      int var6 = (int)(var10001 << 56 >>> 56);
      byte var10004 = (byte)var6;
      Object[] var10007 = new Object[]{null, null, null, null, false};
      var10007[3] = Integer.valueOf(var10004);
      var10007[2] = var5;
      var10007[1] = var4;
      var10007[0] = var1;
      return this.m(var10007);
   }

   public boolean G(Predicate<Pg> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/A4.c J
      // 03: ldc2_w 50050597989232
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 132746962499829
      // 0d: lxor
      // 0e: lstore 4
      // 10: dup2
      // 11: ldc2_w 78855175975288
      // 14: lxor
      // 15: lstore 6
      // 17: pop2
      // 18: ldc2_w -6191255521845749436
      // 1b: lload 2
      // 1c: invokedynamic å (JJ)[La/AY; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: astore 8
      // 23: getstatic a/an.L La/mx;
      // 26: invokeinterface a/mx.B ()La/z1; 1
      // 2b: ifnull c4
      // 2e: aload 0
      // 2f: getstatic a/an.L La/mx;
      // 32: invokeinterface a/mx.B ()La/z1; 1
      // 37: invokeinterface a/z1.s ()La/Pg; 1
      // 3c: lload 6
      // 3e: dup2_x1
      // 3f: pop2
      // 40: aload 1
      // 41: bipush 3
      // 42: anewarray 317
      // 45: dup_x1
      // 46: swap
      // 47: bipush 2
      // 48: swap
      // 49: aastore
      // 4a: dup_x1
      // 4b: swap
      // 4c: bipush 1
      // 4d: swap
      // 4e: aastore
      // 4f: dup_x2
      // 50: dup_x2
      // 51: pop
      // 52: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 55: bipush 0
      // 56: swap
      // 57: aastore
      // 58: invokevirtual a/A4.r ([Ljava/lang/Object;)Z
      // 5b: aload 8
      // 5d: ifnonnull c1
      // 60: goto 6d
      // 63: ldc2_w -6191088368372665211
      // 66: lload 2
      // 67: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: ifne b3
      // 70: goto 7d
      // 73: ldc2_w -6191088368372665211
      // 76: lload 2
      // 77: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: aload 0
      // 7e: getfield a/A4.Y La/ri;
      // 81: invokevirtual a/ri.P ()Z
      // 84: ifne c4
      // 87: goto 94
      // 8a: ldc2_w -6191088368372665211
      // 8d: lload 2
      // 8e: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: athrow
      // 94: invokestatic a/zP.o ()La/Nt;
      // 97: aload 0
      // 98: lload 4
      // 9a: aload 1
      // 9b: invokedynamic test (La/A4;JLjava/util/function/Predicate;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/A4.lambda$hasBlock$0 (JLjava/util/function/Predicate;La/Pg;)Z, (La/Pg;)Z ]
      // a0: invokevirtual a/Nt.F (Ljava/util/function/Predicate;)La/C0c;
      // a3: ifnull c4
      // a6: goto b3
      // a9: ldc2_w -6191088368372665211
      // ac: lload 2
      // ad: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: athrow
      // b3: bipush 1
      // b4: goto c1
      // b7: ldc2_w -6191088368372665211
      // ba: lload 2
      // bb: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0: athrow
      // c1: goto c5
      // c4: bipush 0
      // c5: ireturn
      // try (18 -> 51): 52 a/Pl
      // try (21 -> 57): 58 a/Pl
      // try (56 -> 66): 67 a/Pl
      // try (62 -> 78): 79 a/Pl
      // try (71 -> 84): 85 a/Pl
   }

   private boolean m(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 4
      // 00d: aaload
      // 00e: checkcast java/lang/Boolean
      // 011: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 014: istore 3
      // 015: dup
      // 016: bipush 0
      // 017: aaload
      // 018: checkcast java/util/function/Predicate
      // 01b: astore 6
      // 01d: dup
      // 01e: bipush 2
      // 01f: aaload
      // 020: checkcast java/lang/Integer
      // 023: invokevirtual java/lang/Integer.intValue ()I
      // 026: istore 5
      // 028: dup
      // 029: bipush 3
      // 02a: aaload
      // 02b: checkcast java/lang/Integer
      // 02e: invokevirtual java/lang/Integer.intValue ()I
      // 031: istore 4
      // 033: pop
      // 034: iload 2
      // 035: i2l
      // 036: bipush 32
      // 038: lshl
      // 039: iload 5
      // 03b: i2l
      // 03c: bipush 40
      // 03e: lshl
      // 03f: bipush 32
      // 041: lushr
      // 042: lor
      // 043: iload 4
      // 045: i2l
      // 046: bipush 56
      // 048: lshl
      // 049: bipush 56
      // 04b: lushr
      // 04c: lor
      // 04d: getstatic a/A4.c J
      // 050: lxor
      // 051: lstore 7
      // 053: lload 7
      // 055: dup2
      // 056: ldc2_w 60340554886661
      // 059: lxor
      // 05a: lstore 9
      // 05c: dup2
      // 05d: ldc2_w 127403168385222
      // 060: lxor
      // 061: lstore 11
      // 063: pop2
      // 064: ldc2_w -762994338415049159
      // 067: lload 7
      // 069: invokedynamic å (JJ)[La/AY; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: astore 13
      // 070: getstatic a/an.L La/mx;
      // 073: invokeinterface a/mx.B ()La/z1; 1
      // 078: ifnonnull 08d
      // 07b: aload 0
      // 07c: invokevirtual a/A4.r ()Z
      // 07f: pop
      // 080: bipush 0
      // 081: ireturn
      // 082: ldc2_w -762897549508056072
      // 085: lload 7
      // 087: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: aload 0
      // 08e: getstatic a/an.L La/mx;
      // 091: invokeinterface a/mx.B ()La/z1; 1
      // 096: invokeinterface a/z1.s ()La/Pg; 1
      // 09b: lload 9
      // 09d: dup2_x1
      // 09e: pop2
      // 09f: aload 6
      // 0a1: bipush 3
      // 0a2: anewarray 317
      // 0a5: dup_x1
      // 0a6: swap
      // 0a7: bipush 2
      // 0a8: swap
      // 0a9: aastore
      // 0aa: dup_x1
      // 0ab: swap
      // 0ac: bipush 1
      // 0ad: swap
      // 0ae: aastore
      // 0af: dup_x2
      // 0b0: dup_x2
      // 0b1: pop
      // 0b2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b5: bipush 0
      // 0b6: swap
      // 0b7: aastore
      // 0b8: invokevirtual a/A4.r ([Ljava/lang/Object;)Z
      // 0bb: aload 13
      // 0bd: ifnonnull 0d2
      // 0c0: ifeq 0d3
      // 0c3: goto 0d1
      // 0c6: ldc2_w -762897549508056072
      // 0c9: lload 7
      // 0cb: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: athrow
      // 0d1: bipush 1
      // 0d2: ireturn
      // 0d3: invokestatic a/zP.o ()La/Nt;
      // 0d6: aload 0
      // 0d7: lload 11
      // 0d9: aload 6
      // 0db: invokedynamic test (La/A4;JLjava/util/function/Predicate;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/A4.lambda$selectBlock$1 (JLjava/util/function/Predicate;La/Pg;)Z, (La/Pg;)Z ]
      // 0e0: invokevirtual a/Nt.F (Ljava/util/function/Predicate;)La/C0c;
      // 0e3: checkcast a/C01
      // 0e6: astore 14
      // 0e8: iload 3
      // 0e9: aload 13
      // 0eb: ifnonnull 113
      // 0ee: ifeq 116
      // 0f1: goto 0ff
      // 0f4: ldc2_w -762897549508056072
      // 0f7: lload 7
      // 0f9: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: aload 0
      // 100: aload 14
      // 102: invokevirtual a/A4.c (La/C01;)Z
      // 105: goto 113
      // 108: ldc2_w -762897549508056072
      // 10b: lload 7
      // 10d: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: athrow
      // 113: goto 11c
      // 116: aload 0
      // 117: aload 14
      // 119: invokevirtual a/A4.X (La/C01;)Z
      // 11c: ireturn
      // try (66 -> 74): 74 a/Pl
      // try (78 -> 109): 110 a/Pl
      // try (124 -> 128): 129 a/Pl
      // try (127 -> 136): 137 a/Pl
   }

   public void L() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/A4.c J
      // 003: ldc2_w 139547132065483
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 131893225620387
      // 00d: lxor
      // 00e: dup2
      // 00f: bipush 32
      // 011: lushr
      // 012: l2i
      // 013: istore 3
      // 014: dup2
      // 015: bipush 32
      // 017: lshl
      // 018: bipush 40
      // 01a: lushr
      // 01b: l2i
      // 01c: istore 4
      // 01e: dup2
      // 01f: bipush 56
      // 021: lshl
      // 022: bipush 56
      // 024: lushr
      // 025: l2i
      // 026: istore 5
      // 028: pop2
      // 029: dup2
      // 02a: ldc2_w 36305314035444
      // 02d: lxor
      // 02e: lstore 6
      // 030: pop2
      // 031: ldc2_w -599138693485951745
      // 034: lload 1
      // 035: invokedynamic å (JJ)[La/AY; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: astore 8
      // 03c: aload 0
      // 03d: aload 8
      // 03f: ifnonnull 092
      // 042: getfield a/A4.C La/ri;
      // 045: invokevirtual a/ri.P ()Z
      // 048: ifne 091
      // 04b: goto 058
      // 04e: ldc2_w -599112333331437250
      // 051: lload 1
      // 052: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: athrow
      // 058: aload 0
      // 059: aload 8
      // 05b: ifnonnull 08c
      // 05e: goto 06b
      // 061: ldc2_w -599112333331437250
      // 064: lload 1
      // 065: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: athrow
      // 06b: invokevirtual a/A4.m ()Z
      // 06e: ifeq 090
      // 071: goto 07e
      // 074: ldc2_w -599112333331437250
      // 077: lload 1
      // 078: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: athrow
      // 07e: aload 0
      // 07f: goto 08c
      // 082: ldc2_w -599112333331437250
      // 085: lload 1
      // 086: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: athrow
      // 08c: invokevirtual a/A4.r ()Z
      // 08f: pop
      // 090: return
      // 091: aload 0
      // 092: aload 8
      // 094: ifnonnull 0c7
      // 097: lload 6
      // 099: bipush 1
      // 09a: anewarray 317
      // 09d: dup_x2
      // 09e: dup_x2
      // 09f: pop
      // 0a0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a3: bipush 0
      // 0a4: swap
      // 0a5: aastore
      // 0a6: invokevirtual a/A4.V ([Ljava/lang/Object;)Z
      // 0a9: ifne 100
      // 0ac: goto 0b9
      // 0af: ldc2_w -599112333331437250
      // 0b2: lload 1
      // 0b3: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: aload 0
      // 0ba: goto 0c7
      // 0bd: ldc2_w -599112333331437250
      // 0c0: lload 1
      // 0c1: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/A4.lambda$tick$0 (La/Pg;)Z, (La/Pg;)Z ]
      // 0cc: iload 3
      // 0cd: iload 4
      // 0cf: iload 5
      // 0d1: i2b
      // 0d2: bipush 1
      // 0d3: bipush 5
      // 0d4: anewarray 317
      // 0d7: dup_x1
      // 0d8: swap
      // 0d9: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0dc: bipush 4
      // 0dd: swap
      // 0de: aastore
      // 0df: dup_x1
      // 0e0: swap
      // 0e1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e4: bipush 3
      // 0e5: swap
      // 0e6: aastore
      // 0e7: dup_x1
      // 0e8: swap
      // 0e9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ec: bipush 2
      // 0ed: swap
      // 0ee: aastore
      // 0ef: dup_x1
      // 0f0: swap
      // 0f1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f4: bipush 1
      // 0f5: swap
      // 0f6: aastore
      // 0f7: dup_x1
      // 0f8: swap
      // 0f9: bipush 0
      // 0fa: swap
      // 0fb: aastore
      // 0fc: invokevirtual a/A4.m ([Ljava/lang/Object;)Z
      // 0ff: pop
      // 100: return
      // try (37 -> 43): 44 a/Pl
      // try (40 -> 51): 52 a/Pl
      // try (48 -> 58): 59 a/Pl
      // try (56 -> 64): 65 a/Pl
      // try (73 -> 87): 88 a/Pl
      // try (75 -> 93): 94 a/Pl
   }

   public void l(YZ param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/A4.c J
      // 03: ldc2_w 20974499882937
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1811287691213073011
      // 0b: lload 2
      // 0c: invokedynamic å (JJ)[La/AY; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 1
      // 12: invokevirtual a/YZ.C ()La/HN;
      // 15: astore 5
      // 17: astore 4
      // 19: aload 5
      // 1b: aload 4
      // 1d: ifnonnull 42
      // 20: ifnonnull 40
      // 23: goto 30
      // 26: ldc2_w -1811032571961116596
      // 29: lload 2
      // 2a: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: getstatic a/Pg.q La/Pg;
      // 33: goto 45
      // 36: ldc2_w -1811032571961116596
      // 39: lload 2
      // 3a: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: aload 5
      // 42: invokevirtual a/HN.N ()La/Pg;
      // 45: astore 6
      // 47: aload 0
      // 48: aload 5
      // 4a: aload 4
      // 4c: ifnonnull 61
      // 4f: ifnull 9b
      // 52: goto 5f
      // 55: ldc2_w -1811032571961116596
      // 58: lload 2
      // 59: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: aload 5
      // 61: invokevirtual a/HN.lJ ()La/CEs;
      // 64: getstatic a/an.L La/mx;
      // 67: invokeinterface a/mx.B ()La/z1; 1
      // 6c: if_acmpne 9b
      // 6f: aload 0
      // 70: aload 6
      // 72: invokevirtual a/A4.c (La/Pg;)Z
      // 75: aload 4
      // 77: ifnonnull 98
      // 7a: goto 87
      // 7d: ldc2_w -1811032571961116596
      // 80: lload 2
      // 81: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: ifeq 9b
      // 8a: goto 97
      // 8d: ldc2_w -1811032571961116596
      // 90: lload 2
      // 91: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: athrow
      // 97: bipush 1
      // 98: goto 9c
      // 9b: bipush 0
      // 9c: putfield a/A4.j Z
      // 9f: aload 0
      // a0: aload 0
      // a1: aload 4
      // a3: ifnonnull c7
      // a6: getfield a/A4.j Z
      // a9: ifeq e5
      // ac: goto b9
      // af: ldc2_w -1811032571961116596
      // b2: lload 2
      // b3: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8: athrow
      // b9: aload 0
      // ba: goto c7
      // bd: ldc2_w -1811032571961116596
      // c0: lload 2
      // c1: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c6: athrow
      // c7: aload 6
      // c9: invokevirtual a/A4.V (La/Pg;)Z
      // cc: aload 4
      // ce: ifnonnull e2
      // d1: ifeq e5
      // d4: goto e1
      // d7: ldc2_w -1811032571961116596
      // da: lload 2
      // db: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e0: athrow
      // e1: bipush 1
      // e2: goto e6
      // e5: bipush 0
      // e6: putfield a/A4.H Z
      // e9: return
      // try (11 -> 15): 16 a/Pl
      // try (14 -> 22): 22 a/Pl
      // try (29 -> 34): 35 a/Pl
      // try (40 -> 49): 50 a/Pl
      // try (44 -> 55): 56 a/Pl
      // try (63 -> 70): 71 a/Pl
      // try (68 -> 76): 77 a/Pl
      // try (81 -> 86): 87 a/Pl
   }

   public boolean V(YM param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/A4.c J
      // 003: ldc2_w 17435110955824
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 72184747775261
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w -2714509791955244796
      // 014: lload 2
      // 015: invokedynamic å (JJ)[La/AY; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: aload 1
      // 01b: invokevirtual a/YM.C ()La/HN;
      // 01e: astore 7
      // 020: astore 6
      // 022: aload 0
      // 023: getfield a/A4.j Z
      // 026: ifeq 068
      // 029: aload 7
      // 02b: ifnull 068
      // 02e: goto 03b
      // 031: ldc2_w -2714272338037357371
      // 034: lload 2
      // 035: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: athrow
      // 03b: aload 1
      // 03c: invokevirtual a/YM.R ()La/FP;
      // 03f: invokevirtual a/FP.O ()Z
      // 042: aload 6
      // 044: ifnonnull 065
      // 047: goto 054
      // 04a: ldc2_w -2714272338037357371
      // 04d: lload 2
      // 04e: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: athrow
      // 054: ifeq 068
      // 057: goto 064
      // 05a: ldc2_w -2714272338037357371
      // 05d: lload 2
      // 05e: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: athrow
      // 064: bipush 1
      // 065: goto 069
      // 068: bipush 0
      // 069: istore 8
      // 06b: iload 8
      // 06d: aload 6
      // 06f: ifnonnull 093
      // 072: ifeq 0d8
      // 075: goto 082
      // 078: ldc2_w -2714272338037357371
      // 07b: lload 2
      // 07c: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: aload 0
      // 083: getfield a/A4.H Z
      // 086: goto 093
      // 089: ldc2_w -2714272338037357371
      // 08c: lload 2
      // 08d: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: aload 6
      // 095: ifnonnull 0bf
      // 098: ifeq 0d8
      // 09b: goto 0a8
      // 09e: ldc2_w -2714272338037357371
      // 0a1: lload 2
      // 0a2: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: aload 7
      // 0aa: invokevirtual a/HN.N ()La/Pg;
      // 0ad: invokeinterface a/Pg.W ()Z 1
      // 0b2: goto 0bf
      // 0b5: ldc2_w -2714272338037357371
      // 0b8: lload 2
      // 0b9: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: aload 6
      // 0c1: ifnonnull 0d5
      // 0c4: ifeq 0d8
      // 0c7: goto 0d4
      // 0ca: ldc2_w -2714272338037357371
      // 0cd: lload 2
      // 0ce: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: bipush 1
      // 0d5: goto 0d9
      // 0d8: bipush 0
      // 0d9: istore 9
      // 0db: aload 0
      // 0dc: lload 4
      // 0de: bipush 1
      // 0df: anewarray 317
      // 0e2: dup_x2
      // 0e3: dup_x2
      // 0e4: pop
      // 0e5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e8: bipush 0
      // 0e9: swap
      // 0ea: aastore
      // 0eb: invokevirtual a/A4.v ([Ljava/lang/Object;)V
      // 0ee: iload 9
      // 0f0: aload 6
      // 0f2: ifnonnull 119
      // 0f5: ifeq 117
      // 0f8: goto 105
      // 0fb: ldc2_w -2714272338037357371
      // 0fe: lload 2
      // 0ff: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: aload 0
      // 106: invokevirtual a/A4.i ()Z
      // 109: pop
      // 10a: goto 117
      // 10d: ldc2_w -2714272338037357371
      // 110: lload 2
      // 111: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: athrow
      // 117: iload 8
      // 119: ireturn
      // try (17 -> 22): 23 a/Pl
      // try (20 -> 32): 33 a/Pl
      // try (27 -> 38): 39 a/Pl
      // try (47 -> 51): 52 a/Pl
      // try (50 -> 58): 59 a/Pl
      // try (63 -> 66): 67 a/Pl
      // try (65 -> 74): 75 a/Pl
      // try (79 -> 82): 83 a/Pl
      // try (91 -> 107): 108 a/Pl
      // try (106 -> 115): 116 a/Pl
   }

   @Override
   public boolean X(C01 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/A4.c J
      // 03: ldc2_w 16494277446823
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 85889176822262
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -3620015165998350701
      // 14: lload 2
      // 15: invokedynamic å (JJ)[La/AY; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 6
      // 1c: aload 0
      // 1d: aload 6
      // 1f: ifnonnull 5c
      // 22: lload 4
      // 24: aload 1
      // 25: bipush 2
      // 26: anewarray 317
      // 29: dup_x1
      // 2a: swap
      // 2b: bipush 1
      // 2c: swap
      // 2d: aastore
      // 2e: dup_x2
      // 2f: dup_x2
      // 30: pop
      // 31: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 34: bipush 0
      // 35: swap
      // 36: aastore
      // 37: invokevirtual a/A4.E ([Ljava/lang/Object;)Z
      // 3a: ifne 5b
      // 3d: goto 4a
      // 40: ldc2_w -3619777635308448942
      // 43: lload 2
      // 44: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: aload 0
      // 4b: invokevirtual a/A4.r ()Z
      // 4e: pop
      // 4f: bipush 0
      // 50: ireturn
      // 51: ldc2_w -3619777635308448942
      // 54: lload 2
      // 55: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: aload 0
      // 5c: aload 1
      // 5d: invokespecial a/AC.X (La/C01;)Z
      // 60: ireturn
      // try (14 -> 35): 36 a/Pl
      // try (17 -> 45): 45 a/Pl
   }

   @Override
   public boolean c(C01 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/A4.c J
      // 03: ldc2_w 11887671253418
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 83366091142395
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -7435976603021841506
      // 14: lload 2
      // 15: invokedynamic å (JJ)[La/AY; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 6
      // 1c: aload 0
      // 1d: aload 1
      // 1e: aload 6
      // 20: ifnonnull 5f
      // 23: lload 4
      // 25: dup2_x1
      // 26: pop2
      // 27: bipush 2
      // 28: anewarray 317
      // 2b: dup_x1
      // 2c: swap
      // 2d: bipush 1
      // 2e: swap
      // 2f: aastore
      // 30: dup_x2
      // 31: dup_x2
      // 32: pop
      // 33: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 36: bipush 0
      // 37: swap
      // 38: aastore
      // 39: invokevirtual a/A4.E ([Ljava/lang/Object;)Z
      // 3c: ifne 5d
      // 3f: goto 4c
      // 42: ldc2_w -7435739145224780193
      // 45: lload 2
      // 46: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: aload 0
      // 4d: invokevirtual a/A4.r ()Z
      // 50: pop
      // 51: bipush 0
      // 52: ireturn
      // 53: ldc2_w -7435739145224780193
      // 56: lload 2
      // 57: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: aload 0
      // 5e: aload 1
      // 5f: invokespecial a/AC.c (La/C01;)Z
      // 62: ireturn
      // try (14 -> 37): 38 a/Pl
      // try (18 -> 47): 47 a/Pl
   }

   @Override
   public boolean r() {
      long var1 = c ^ 127811443511018L;
      long var3 = var1 ^ 64062995546311L;
      this.v(new Object[]{var3});
      return super.r();
   }

   private boolean E(Object[] param1) {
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
      // 04: checkcast a/C01
      // 07: astore 2
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: getstatic a/A4.c J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: ldc2_w -5958257140256711168
      // 1c: lload 3
      // 1d: invokedynamic å (JJ)[La/AY; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 5
      // 24: aload 0
      // 25: getfield a/A4.Y La/ri;
      // 28: invokevirtual a/ri.P ()Z
      // 2b: ifne 6d
      // 2e: aload 2
      // 2f: ifnull 6d
      // 32: goto 3f
      // 35: ldc2_w -5958002017258622015
      // 38: lload 3
      // 39: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 0
      // 40: aload 2
      // 41: invokevirtual a/C01.m ()La/Pg;
      // 44: invokevirtual a/A4.c (La/Pg;)Z
      // 47: aload 5
      // 49: ifnonnull 6a
      // 4c: goto 59
      // 4f: ldc2_w -5958002017258622015
      // 52: lload 3
      // 53: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: ifeq 6d
      // 5c: goto 69
      // 5f: ldc2_w -5958002017258622015
      // 62: lload 3
      // 63: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: bipush 1
      // 6a: goto 6e
      // 6d: bipush 0
      // 6e: ireturn
      // try (21 -> 27): 28 a/Pl
      // try (25 -> 38): 39 a/Pl
      // try (32 -> 44): 45 a/Pl
   }

   private boolean V(Object[] param1) {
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
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/A4.c J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 105626480073554
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: ldc2_w -4594205702848302226
      // 1e: lload 2
      // 1f: invokedynamic å (JJ)[La/AY; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: invokestatic a/_P.P ()La/jE;
      // 27: invokevirtual a/jE.r ()I
      // 2a: istore 7
      // 2c: astore 6
      // 2e: getstatic a/an.L La/mx;
      // 31: invokeinterface a/mx.B ()La/z1; 1
      // 36: ifnull e2
      // 39: aload 0
      // 3a: invokevirtual a/A4.m ()Z
      // 3d: lconst_1
      // 3e: lload 2
      // 3f: lcmp
      // 40: ifgt 67
      // 43: aload 6
      // 45: ifnonnull 67
      // 48: goto 55
      // 4b: ldc2_w -4593968175799181649
      // 4e: lload 2
      // 4f: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: ifeq e2
      // 58: goto 65
      // 5b: ldc2_w -4593968175799181649
      // 5e: lload 2
      // 5f: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: iload 7
      // 67: aload 6
      // 69: lload 2
      // 6a: ldc2_w -2618220139759339898
      // 6d: lcmp
      // 6e: ifle cb
      // 71: ifnonnull c9
      // 74: iflt e2
      // 77: goto 84
      // 7a: ldc2_w -4593968175799181649
      // 7d: lload 2
      // 7e: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: aload 0
      // 85: getstatic a/an.L La/mx;
      // 88: invokeinterface a/mx.B ()La/z1; 1
      // 8d: invokeinterface a/z1.j ()La/CJT; 1
      // 92: iload 7
      // 94: invokeinterface a/CJT.s (I)La/Pg; 2
      // 99: lload 4
      // 9b: dup2_x1
      // 9c: pop2
      // 9d: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/A4.lambda$holdingBlock$0 (La/Pg;)Z, (La/Pg;)Z ]
      // a2: bipush 3
      // a3: anewarray 317
      // a6: dup_x1
      // a7: swap
      // a8: bipush 2
      // a9: swap
      // aa: aastore
      // ab: dup_x1
      // ac: swap
      // ad: bipush 1
      // ae: swap
      // af: aastore
      // b0: dup_x2
      // b1: dup_x2
      // b2: pop
      // b3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b6: bipush 0
      // b7: swap
      // b8: aastore
      // b9: invokevirtual a/A4.r ([Ljava/lang/Object;)Z
      // bc: goto c9
      // bf: ldc2_w -4593968175799181649
      // c2: lload 2
      // c3: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c8: athrow
      // c9: aload 6
      // cb: ifnonnull df
      // ce: ifeq e2
      // d1: goto de
      // d4: ldc2_w -4593968175799181649
      // d7: lload 2
      // d8: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dd: athrow
      // de: bipush 1
      // df: goto e3
      // e2: bipush 0
      // e3: ireturn
      // try (25 -> 36): 37 a/Pl
      // try (28 -> 42): 43 a/Pl
      // try (48 -> 55): 56 a/Pl
      // try (54 -> 90): 91 a/Pl
      // try (95 -> 98): 99 a/Pl
   }

   private boolean r(Object[] param1) {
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
      // 04: checkcast a/Pg
      // 07: astore 5
      // 09: dup
      // 0a: bipush 0
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: pop
      // 14: getstatic a/A4.c J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: ldc2_w -7347288962733545127
      // 1d: lload 2
      // 1e: invokedynamic å (JJ)[La/AY; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: astore 6
      // 25: aload 0
      // 26: aload 5
      // 28: invokevirtual a/A4.c (La/Pg;)Z
      // 2b: aload 6
      // 2d: ifnonnull 5a
      // 30: ifeq 73
      // 33: goto 40
      // 36: ldc2_w -7347121877959900008
      // 39: lload 2
      // 3a: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: aload 1
      // 41: bipush 2
      // 42: aaload
      // 43: checkcast java/util/function/Predicate
      // 46: aload 5
      // 48: invokeinterface java/util/function/Predicate.test (Ljava/lang/Object;)Z 2
      // 4d: goto 5a
      // 50: ldc2_w -7347121877959900008
      // 53: lload 2
      // 54: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: aload 6
      // 5c: ifnonnull 70
      // 5f: ifeq 73
      // 62: goto 6f
      // 65: ldc2_w -7347121877959900008
      // 68: lload 2
      // 69: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/A4.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: bipush 1
      // 70: goto 74
      // 73: bipush 0
      // 74: ireturn
      // try (21 -> 27): 28 a/Pl
      // try (26 -> 38): 39 a/Pl
      // try (43 -> 46): 47 a/Pl
   }

   private void v(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = c ^ var2;
      this.j = (boolean)c<"e">(2209, 761587979859380770L ^ var2);
      this.H = (boolean)c<"e">(2209, 761587979859380770L ^ var2);
   }

   @Generated
   public bZ a() {
      return this.E;
   }

   @Generated
   public ri H() {
      return this.Y;
   }

   @Generated
   public ri N() {
      return this.a;
   }

   @Generated
   public ri z() {
      return this.C;
   }

   @Generated
   public bA w() {
      return this.s;
   }

   @Generated
   public boolean l() {
      return this.j;
   }

   @Generated
   public boolean d() {
      return this.H;
   }

   static {
      o();
      long var0 = c ^ 136179698465584L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[32];
      int var5 = 0;
      String var6 = "\u008dOInÆ\u0081\u0017e°ä\rv! |<\u0098\u0087£C¹\u0007,G«\u0005üZI+Øºº=`ºJs°Ì\u000b\u009a¥\u0018\u0019\u008eÂª¢}\\âé\u009a\u0090\u0090qÙg\u000f0\u0098\u0017\u009cÆ\u0018\u0012\u0004¯&\t-)\u0014Ø)\u001f\u008b\u008aãÆ¤\u008açÙ\u001bñÏqØ\u008dWôÆ¥>ù\u0006\u0099.DÀ\u0091Þó²;w\u001cG\u0002Ë²\u0001añ·\u008fu\u008bÊ¢ï\u0005Zò\u008d}[H\u001a\u0016\u0002lT«<§J6-\u0087 \u001b\u000bgÓ~Y7æCFÅÆ\u0011\u00ad%\u0088\u0007ýwzøÝÌa\u0018§zoÀ.(¾y\u009eGâC\u009e\u0095C`\u0097\u0019\u0081u\u0087\u0013\u0010Ì¦Ù¸N\u000e\u000fè¤a¡Ï\u001d\u0007.@Ùë^ãÌßéW0]çóBÏ\u000eÎkå#ýæ¹º\"Ùj\u009cÜ¹Z´Þà";
      int var7 = "\u008dOInÆ\u0081\u0017e°ä\rv! |<\u0098\u0087£C¹\u0007,G«\u0005üZI+Øºº=`ºJs°Ì\u000b\u009a¥\u0018\u0019\u008eÂª¢}\\âé\u009a\u0090\u0090qÙg\u000f0\u0098\u0017\u009cÆ\u0018\u0012\u0004¯&\t-)\u0014Ø)\u001f\u008b\u008aãÆ¤\u008açÙ\u001bñÏqØ\u008dWôÆ¥>ù\u0006\u0099.DÀ\u0091Þó²;w\u001cG\u0002Ë²\u0001añ·\u008fu\u008bÊ¢ï\u0005Zò\u008d}[H\u001a\u0016\u0002lT«<§J6-\u0087 \u001b\u000bgÓ~Y7æCFÅÆ\u0011\u00ad%\u0088\u0007ýwzøÝÌa\u0018§zoÀ.(¾y\u009eGâC\u009e\u0095C`\u0097\u0019\u0081u\u0087\u0013\u0010Ì¦Ù¸N\u000e\u000fè¤a¡Ï\u001d\u0007.@Ùë^ãÌßéW0]çóBÏ\u000eÎkå#ýæ¹º\"Ùj\u009cÜ¹Z´Þà"
         .length();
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
                     w = var8;
                     A = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "MdÄ\u0087÷B®[ªh\u0096øÇ\u0006_\u0010";
                  var7 = "MdÄ\u0087÷B®[ªh\u0096øÇ\u0006_\u0010".length();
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

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 19645;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = A.get(var14);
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
      long var5 = w[var3];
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
      Object[] var9 = (Object[])D.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            D.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/A4", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = A.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int b(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = c(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/A4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (U[var4] != null) {
         return var4;
      }

      Object var5 = N[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 42;
         case 1 -> 47;
         case 2 -> 1;
         case 3 -> 2;
         case 4 -> 54;
         case 5 -> 16;
         case 6 -> 33;
         case 7 -> 25;
         case 8 -> 4;
         case 9 -> 53;
         case 10 -> 21;
         case 11 -> 8;
         case 12 -> 60;
         case 13 -> 52;
         case 14 -> 63;
         case 15 -> 31;
         case 16 -> 23;
         case 17 -> 14;
         case 18 -> 10;
         case 19 -> 39;
         case 20 -> 28;
         case 21 -> 57;
         case 22 -> 55;
         case 23 -> 51;
         case 24 -> 32;
         case 25 -> 17;
         case 26 -> 61;
         case 27 -> 49;
         case 28 -> 27;
         case 29 -> 3;
         case 30 -> 0;
         case 31 -> 50;
         case 32 -> 11;
         case 33 -> 35;
         case 34 -> 12;
         case 35 -> 59;
         case 36 -> 20;
         case 37 -> 34;
         case 38 -> 30;
         case 39 -> 9;
         case 40 -> 24;
         case 41 -> 44;
         case 42 -> 41;
         case 43 -> 37;
         case 44 -> 29;
         case 45 -> 48;
         case 46 -> 6;
         case 47 -> 15;
         case 48 -> 40;
         case 49 -> 7;
         case 50 -> 13;
         case 51 -> 58;
         case 52 -> 62;
         case 53 -> 22;
         case 54 -> 45;
         case 55 -> 56;
         case 56 -> 38;
         case 57 -> 19;
         case 58 -> 43;
         case 59 -> 36;
         case 60 -> 18;
         case 61 -> 46;
         case 62 -> 26;
         default -> 5;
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

      U[var4] = new String(var13);
      return var4;
   }

   private static void o() {
      N[0] = "i\u000b\u007fU";
      N[1] = "T^\\!s~4";
      N[2] = "\u0017rP\u0011";
      N[3] = "2\u0007\u0004{";
      N[4] = "hH\u0007\u0006[DcG\u0016I:JhL\u0012\u0013";
      N[5] = "JU*qa9NP\u0010BPrCVrx r\u0017\u000f)\t";
      N[6] = "=ufq}\b}(2|\u0010\n\u0007v=#aYz+<}jc='hl*\u001e`&6g\u0010";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = N[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(U[var4], false, A4.class.getClassLoader());
            N[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = h(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = N[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = U[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = g(var12, var10, var11);
         if (var13 != null) {
            N[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = h(var14[var15], var10, var11);
               if (var13 != null) {
                  N[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = n(294818340830122L, 0L);
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = h(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = N[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = U[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = g(var23, var10, var15, var13, var14);
         if (var26 != null) {
            N[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = n(294818340830122L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = h(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  N[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = n(294818340830122L, 0L);
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'g' && var8 != 'K' && var8 != 'C' && var8 != 201) {
            var11 = p(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)N[m(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'L') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 229) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)N[m(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'g') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'K') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'C') {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite g(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/A4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
