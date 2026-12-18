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
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class UX extends xC implements F5 {
   private final AB z;
   private final bZ w;
   private final QU h;
   private final AG M;
   private final bN b;
   private final bN j;
   private final CopyOnWriteArrayList<Rm> V;
   private final a9 E;
   private static String[] O;
   private static final long a = odd.qC(MethodHandles.lookup().lookupClass());
   private static final String c;
   private static final long[] d;
   private static final ConcurrentMap f;
   private static final Map g;
   private static final Object[] k = new Object[12];
   private static final String[] l = new String[12];

   public UX() {
      long var1 = a ^ 30000044268925L;
      super(eu.B(a<"y">(8663, 1345062437066463037L ^ var1), false, zO.Z));
      b<"Ù">(8665155683831854833L, var1);
      this.z = new AB(this).U(true).G(true).I(true).p(true);
      this.w = new bZ(
         this,
         N9.N(
            new int[]{
               a<"y">(1296, 5107566992725144554L ^ var1),
               a<"y">(8237, 2007974898479388352L ^ var1),
               a<"y">(24368, 3582530712545470937L ^ var1),
               a<"y">(28696, 6207157061433624311L ^ var1)
            }
         )
      );
      this.h = new QU(this, this.w);
      this.M = new AG(
            this,
            N9.N(
               new int[]{
                  a<"y">(20938, 8943664818667595554L ^ var1),
                  a<"y">(8237, 2007974898479388352L ^ var1),
                  a<"y">(5272, 7934624097727046264L ^ var1),
                  a<"y">(8237, 2007974898479388352L ^ var1),
                  a<"y">(5354, 5573961754688872966L ^ var1)
               }
            )
         )
         .<AG>w(C0b.S(_P.y().e().z()))
         .F(false);

      try {
         int[] var10004 = new int[a<"y">(1734, 3321917209574502432L ^ var1)];
         var10004[0] = a<"y">(28885, 2925398785115719209L ^ var1);
         var10004[1] = a<"y">(17738, 2295013033835901876L ^ var1);
         var10004[2] = a<"y">(3882, 1527459523635509705L ^ var1);
         var10004[3] = a<"y">(28696, 6207157061433624311L ^ var1);
         var10004[4] = a<"y">(21529, 4214114332000658156L ^ var1);
         var10004[5] = a<"y">(28885, 2925398785115719209L ^ var1);
         var10004[a<"y">(4062, 8495207625059694911L ^ var1)] = a<"y">(8237, 2007974898479388352L ^ var1);
         var10004[a<"y">(12602, 2314090590384506836L ^ var1)] = a<"y">(21529, 4214114332000658156L ^ var1);
         var10004[a<"y">(975, 2474261972882191659L ^ var1)] = a<"y">(19761, 7901033937980341192L ^ var1);
         var10004[a<"y">(9447, 7088004729087218200L ^ var1)] = a<"y">(17738, 2295013033835901876L ^ var1);
         var10004[a<"y">(4529, 2252821908088973130L ^ var1)] = a<"y">(10821, 9054152442257333408L ^ var1);
         var10004[a<"y">(13765, 1356259170490106663L ^ var1)] = a<"y">(27433, 7702543730340732372L ^ var1);
         var10004[a<"y">(14978, 92290588287356009L ^ var1)] = a<"y">(8423, 664565000485557760L ^ var1);
         var10004[a<"y">(7726, 227343508736796894L ^ var1)] = a<"y">(8423, 664565000485557760L ^ var1);
         var10004[a<"y">(23131, 8151767522526702762L ^ var1)] = a<"y">(28696, 6207157061433624311L ^ var1);
         var10004[a<"y">(31391, 5047213795838528620L ^ var1)] = a<"y">(27433, 7702543730340732372L ^ var1);
         var10004[a<"y">(1911, 7230799518571131269L ^ var1)] = a<"y">(5354, 5573961754688872966L ^ var1);
         this.b = new bN(this, N9.N(var10004)).N(1.0).j(1.0).B(10.0).F(3.0).P(c);
         var10004 = new int[a<"y">(9447, 7088004729087218200L ^ var1)];
         var10004[0] = a<"y">(26068, 2009344545475695394L ^ var1);
         var10004[1] = a<"y">(5272, 7934624097727046264L ^ var1);
         var10004[2] = a<"y">(28476, 5005891944540510660L ^ var1);
         var10004[3] = a<"y">(21529, 4214114332000658156L ^ var1);
         var10004[4] = a<"y">(20492, 1695169915358390011L ^ var1);
         var10004[5] = a<"y">(8423, 664565000485557760L ^ var1);
         var10004[a<"y">(4062, 8495207625059694911L ^ var1)] = a<"y">(28696, 6207157061433624311L ^ var1);
         var10004[a<"y">(12602, 2314090590384506836L ^ var1)] = a<"y">(28696, 6207157061433624311L ^ var1);
         var10004[a<"y">(975, 2474261972882191659L ^ var1)] = a<"y">(24368, 3582530712545470937L ^ var1);
         this.j = new bN(this, N9.N(var10004)).N(0.01).j(-2.0).B(2.0).F(0.4);
         this.V = new CopyOnWriteArrayList<>();
         this.E = ia.N().z().a();
         this.z.T().A(true);
         if (!b<"Ù">(8665051632367461919L, var1)) {
            b<"Ù">(new String[4], 8664937123110769875L, var1);
         }
      } catch (Pl var4) {
         throw b<"Ù">(var4, 8665100246461887026L, var1);
      }
   }

   @EventHandler
   public void b(Y5 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/UX.a J
      // 03: ldc2_w 99607769745636
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -5919540872956746904
      // 0b: lload 2
      // 0c: invokedynamic Ù (JJ)[Ljava/lang/String; bsm=a/UX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 4
      // 16: ifnull 38
      // 19: invokevirtual a/UX.k ()Z
      // 1c: ifne 37
      // 1f: goto 2c
      // 22: ldc2_w -5919454919995005013
      // 25: lload 2
      // 26: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/UX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: return
      // 2d: ldc2_w -5919454919995005013
      // 30: lload 2
      // 31: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/UX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: aload 0
      // 38: getfield a/UX.V Ljava/util/concurrent/CopyOnWriteArrayList;
      // 3b: aload 0
      // 3c: invokedynamic accept (La/UX;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/UX.lambda$onTick$0 (La/Rm;)V, (La/Rm;)V ]
      // 41: invokevirtual java/util/concurrent/CopyOnWriteArrayList.forEach (Ljava/util/function/Consumer;)V
      // 44: return
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 19 a/Pl
   }

   @Override
   public @Nullable oD f(cC var1) {
      try {
         if (var1 == cC.A) {
            return oD.Q;
         }
      } catch (Pl var2) {
         throw a(var2);
      }

      return null;
   }

   @Override
   public void x(cC var1, J var2, Dw var3) {
      try {
         if (!this.k()) {
            return;
         }
      } catch (Pl var5) {
         throw a(var5);
      }

      float var4 = var2.q();
      ia.N().z().w(this.E, () -> this.z(new Object[]{var4}));
      var3.J(() -> {
         this.h.Z(this.E, true);
         this.V.forEach(var1x -> var1x.G.Z(this.j.f() / 50.0));
      });
   }

   private void z(Object[] var1) {
      float var2 = (Float)var1[0];
      od var3 = C0b.k(this.M.C());
      this.V.forEach(var2x -> var2x.G.G(var3.k((double)var2x.v()), var2));
   }

   @EventHandler
   public void R(Yo param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/UX.a J
      // 03: ldc2_w 116120793233556
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 82864154293832
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -7085952237354364136
      // 14: lload 2
      // 15: invokedynamic Ù (JJ)[Ljava/lang/String; bsm=a/UX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 6
      // 1c: aload 0
      // 1d: invokevirtual a/UX.k ()Z
      // 20: ifne 2e
      // 23: return
      // 24: ldc2_w -7085872954577758245
      // 27: lload 2
      // 28: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/UX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: aload 1
      // 2f: invokevirtual a/Yo.i ()La/Di;
      // 32: astore 8
      // 34: aload 8
      // 36: aload 6
      // 38: ifnull 5d
      // 3b: instanceof a/vx
      // 3e: ifeq e4
      // 41: goto 4e
      // 44: ldc2_w -7085872954577758245
      // 47: lload 2
      // 48: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/UX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 8
      // 50: goto 5d
      // 53: ldc2_w -7085872954577758245
      // 56: lload 2
      // 57: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/UX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: checkcast a/vx
      // 60: astore 7
      // 62: aload 7
      // 64: aload 6
      // 66: ifnull 90
      // 69: invokeinterface a/vx.u ()La/Do; 1
      // 6e: getstatic a/Do.U La/Do;
      // 71: if_acmpne e4
      // 74: goto 81
      // 77: ldc2_w -7085872954577758245
      // 7a: lload 2
      // 7b: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/UX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: aload 7
      // 83: goto 90
      // 86: ldc2_w -7085872954577758245
      // 89: lload 2
      // 8a: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/UX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: getstatic a/an.L La/mx;
      // 93: invokeinterface a/mx.j ()La/CE2; 1
      // 98: invokeinterface a/vx.a (La/il;)La/SI; 2
      // 9d: astore 8
      // 9f: aload 8
      // a1: aload 6
      // a3: ifnull c8
      // a6: instanceof a/CEs
      // a9: ifeq e4
      // ac: goto b9
      // af: ldc2_w -7085872954577758245
      // b2: lload 2
      // b3: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/UX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8: athrow
      // b9: aload 8
      // bb: goto c8
      // be: ldc2_w -7085872954577758245
      // c1: lload 2
      // c2: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/UX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c7: athrow
      // c8: checkcast a/CEs
      // cb: astore 9
      // cd: invokestatic a/ia.N ()La/ia;
      // d0: invokeinterface a/ia.M ()La/jp; 1
      // d5: aload 0
      // d6: lload 4
      // d8: aload 9
      // da: invokedynamic run (La/UX;JLa/CEs;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/UX.lambda$onPacket$0 (JLa/CEs;)V, ()V ]
      // df: invokeinterface a/jp.execute (Ljava/lang/Runnable;)V 2
      // e4: return
      // try (14 -> 18): 18 a/Pl
      // try (25 -> 30): 31 a/Pl
      // try (28 -> 36): 37 a/Pl
      // try (43 -> 49): 50 a/Pl
      // try (46 -> 55): 56 a/Pl
      // try (64 -> 69): 70 a/Pl
      // try (67 -> 75): 76 a/Pl
   }

   private void W(Object[] param1) {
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
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast a/CEs
      // 11: astore 4
      // 13: pop
      // 14: getstatic a/UX.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: ldc2_w 6715642816446665603
      // 1d: lload 2
      // 1e: invokedynamic Ù (JJ)[Ljava/lang/String; bsm=a/UX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: astore 5
      // 25: aload 0
      // 26: aload 5
      // 28: ifnull 4c
      // 2b: invokevirtual a/UX.k ()Z
      // 2e: ifeq 76
      // 31: goto 3e
      // 34: ldc2_w 6715586550475167552
      // 37: lload 2
      // 38: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/UX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 0
      // 3f: goto 4c
      // 42: ldc2_w 6715586550475167552
      // 45: lload 2
      // 46: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/UX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: aload 5
      // 4e: ifnull 82
      // 51: getfield a/UX.z La/AB;
      // 54: new a/O3
      // 57: dup
      // 58: aload 4
      // 5a: invokestatic a/_P.l ()La/dh;
      // 5d: invokevirtual a/dh.N ()La/zr;
      // 60: invokespecial a/O3.<init> (La/SI;La/SI;)V
      // 63: invokevirtual a/AB.f (La/O3;)Z
      // 66: ifne 81
      // 69: goto 76
      // 6c: ldc2_w 6715586550475167552
      // 6f: lload 2
      // 70: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/UX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: return
      // 77: ldc2_w 6715586550475167552
      // 7a: lload 2
      // 7b: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/UX.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: aload 0
      // 82: getfield a/UX.V Ljava/util/concurrent/CopyOnWriteArrayList;
      // 85: new a/Rm
      // 88: dup
      // 89: aload 0
      // 8a: invokestatic a/ia.N ()La/ia;
      // 8d: invokeinterface a/ia.i ()La/Ky; 1
      // 92: aload 4
      // 94: invokeinterface a/Ky.B (La/CEs;)La/mr; 2
      // 99: invokespecial a/Rm.<init> (La/UX;La/mr;)V
      // 9c: invokevirtual java/util/concurrent/CopyOnWriteArrayList.add (Ljava/lang/Object;)Z
      // 9f: pop
      // a0: return
      // try (21 -> 26): 27 a/Pl
      // try (24 -> 32): 33 a/Pl
      // try (37 -> 48): 49 a/Pl
      // try (39 -> 54): 54 a/Pl
   }

   public static void I(String[] var0) {
      O = var0;
   }

   public static String[] N() {
      return O;
   }

   static {
      long var14 = a ^ 88790359136031L;
      a();
      if (b<"Ù">(-999066126171587437L, var14) == null) {
         b<"Ù">(new String[4], -999163675116347727L, var14);
      }

      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var14 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var13 = var11.doFinal("#Å\u009cJAe\u0083þ".getBytes("ISO-8859-1"));
      String var22 = a(var13).intern();
      int var10001 = -1;
      c = var22;
      g = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[31];
      int var3 = 0;
      String var4 = "fF\u008a¦\u0081Yºò÷ü³_ñ³k_\u001a\u009c\u001a<\u0006ÇàsMª¼WyxÍUÏC\u0014ÓN\u0004\u000fÌé\u0006\u009böHp».I7Á4Ý\u008d\u0017úº\u0093\u000b\u0092Nj\u0010®í\u00180Ïhý>R!\u0089ªØÁ©\u0087½\u000fB\u00172\u0099»àÃ\bk£¤-\u0000N\u009bèñÆ\u0006\u00ad\u008c\u0094°âI¹©\u00ad½Îò-ÜgÙ/dÝwøüË!Îøã·uDÂø¿\u0012\u009b2+ª\u0096ºÌó\u0013³ë}D\u0081 \u0092\u0091¶âL\u001d\u001bÕ\u007f\u00adº«\u0006`I|\u008b\u008d\u0018Á\nÃ\"Ð\u000fÕ9vi\u0018W\u0088ÃZ5ål\t\u0093¸/-ô;*ÝòJ&#7?Xç%¹\u0096Ä)þ\u0003\u0013Ý\u0080»ß\u001b³ª÷ÞÛ\u0088ñx\u001c\u008f\"\u0006\u0003Á\u0001\u0019";
      int var5 = "fF\u008a¦\u0081Yºò÷ü³_ñ³k_\u001a\u009c\u001a<\u0006ÇàsMª¼WyxÍUÏC\u0014ÓN\u0004\u000fÌé\u0006\u009böHp».I7Á4Ý\u008d\u0017úº\u0093\u000b\u0092Nj\u0010®í\u00180Ïhý>R!\u0089ªØÁ©\u0087½\u000fB\u00172\u0099»àÃ\bk£¤-\u0000N\u009bèñÆ\u0006\u00ad\u008c\u0094°âI¹©\u00ad½Îò-ÜgÙ/dÝwøüË!Îøã·uDÂø¿\u0012\u009b2+ª\u0096ºÌó\u0013³ë}D\u0081 \u0092\u0091¶âL\u001d\u001bÕ\u007f\u00adº«\u0006`I|\u008b\u008d\u0018Á\nÃ\"Ð\u000fÕ9vi\u0018W\u0088ÃZ5ål\t\u0093¸/-ô;*ÝòJ&#7?Xç%¹\u0096Ä)þ\u0003\u0013Ý\u0080»ß\u001b³ª÷ÞÛ\u0088ñx\u001c\u008f\"\u0006\u0003Á\u0001\u0019"
         .length();
      byte var2 = 0;

      label33:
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
                     d = var6;
                     f = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label33;
                  }

                  var4 = "§i\u001cö\u0090Y^ìR°rÇ\u0001&\u0003ô";
                  var5 = "§i\u001cö\u0090Y^ìR°rÇ\u0001&\u0003ô".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 3753;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = f.get(var14);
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
      long var5 = d[var3];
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
         throw new RuntimeException("a/UX", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = f.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/UX" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      }

      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 57;
         case 1 -> 28;
         case 2 -> 16;
         case 3 -> 17;
         case 4 -> 29;
         case 5 -> 20;
         case 6 -> 9;
         case 7 -> 13;
         case 8 -> 14;
         case 9 -> 22;
         case 10 -> 12;
         case 11 -> 60;
         case 12 -> 26;
         case 13 -> 63;
         case 14 -> 52;
         case 15 -> 30;
         case 16 -> 38;
         case 17 -> 1;
         case 18 -> 40;
         case 19 -> 53;
         case 20 -> 23;
         case 21 -> 58;
         case 22 -> 25;
         case 23 -> 47;
         case 24 -> 50;
         case 25 -> 7;
         case 26 -> 43;
         case 27 -> 3;
         case 28 -> 15;
         case 29 -> 54;
         case 30 -> 2;
         case 31 -> 31;
         case 32 -> 27;
         case 33 -> 45;
         case 34 -> 59;
         case 35 -> 11;
         case 36 -> 34;
         case 37 -> 5;
         case 38 -> 39;
         case 39 -> 37;
         case 40 -> 8;
         case 41 -> 21;
         case 42 -> 48;
         case 43 -> 49;
         case 44 -> 4;
         case 45 -> 36;
         case 46 -> 0;
         case 47 -> 55;
         case 48 -> 51;
         case 49 -> 46;
         case 50 -> 35;
         case 51 -> 32;
         case 52 -> 56;
         case 53 -> 24;
         case 54 -> 61;
         case 55 -> 10;
         case 56 -> 33;
         case 57 -> 44;
         case 58 -> 62;
         case 59 -> 42;
         case 60 -> 6;
         case 61 -> 41;
         case 62 -> 19;
         default -> 18;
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

      l[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      k[0] = "\u001blg\u001b";
      k[1] = "\u0015*Q\u0019r%`\nZ\u0016cj\u001d\u0012I\u0011j#u";
      k[2] = "|k-9";
      k[3] = "5\u0012\u0007R";
      k[4] = boolean.class;
      l[4] = "java/lang/Boolean";
      k[5] = "c\u0018{\u0004!@\u00168p\u000b0\u000fk c\f9F\u0003";
      k[6] = void.class;
      l[6] = "java/lang/Void";
      k[7] = "\u0001?\u000b~7H\n0\u001a1VF\u0001;\u001ek";
      k[8] = ".\u001f>,K$v\u001a!%'\u0011\u0014E1-Xip\u00174)@X";
      k[9] = "\u001cE\nofcY\\K\u0003\u001b\u0002\u0019\u0005\u000f3!k^\u0003UxZ>\u0014B\t<dkG\u0000[\u0003";
      k[10] = "\u0017s(JR\u0015Rji&(t\u00123-\u0016\u0015\u001dU5w]n";
      k[11] = "+\u001a\u0015\u0001:\u0003n\u0003Tmob+\u001fKV{\u000f,\u0018O\t\u0006[j\u0002\u0015\u0010k\\m\u0006Jm";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4], false, UX.class.getClassLoader());
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            k[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  k[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(527415556854190L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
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
            k[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(527415556854190L, 0L);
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
                  k[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(527415556854190L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 221 && var8 != 'T' && var8 != 'z' && var8 != 'O') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 231) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 217) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 221) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'T') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'z') {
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
         throw new RuntimeException("a/UX" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
