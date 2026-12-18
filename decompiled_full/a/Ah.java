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

public class Ah extends AI {
   private final AG U;
   private final bZ j;
   private final ri w;
   private final ri z;
   private final ri o;
   private final ri v;
   private final bN K;
   private final AQ I;
   private static final long a = odd.OD(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[7];
   private static final String[] k = new String[7];

   public Ah(xr var1, od var2) {
      long var3 = a ^ 6161381539360L;
      int[] var10002 = new int[b<"s">(28522, 2701236102078221224L ^ var3)];
      var10002[0] = b<"s">(28315, 5470046438928140884L ^ var3);
      var10002[1] = b<"s">(7053, 4840814030459387736L ^ var3);
      var10002[2] = b<"s">(31562, 1525582046500478875L ^ var3);
      var10002[3] = b<"s">(26363, 1634071612563472928L ^ var3);
      var10002[4] = b<"s">(17637, 936176918556958764L ^ var3);
      var10002[5] = b<"s">(16260, 894468634267130707L ^ var3);
      var10002[b<"s">(2382, 8009813095539486102L ^ var3)] = b<"s">(9650, 3995897996337545585L ^ var3);
      super(var1, N9.N(var10002));
      this.U = new AG(
            N9.N(
               new int[]{
                  b<"s">(23953, 4339031611110455647L ^ var3),
                  b<"s">(25382, 8139881798986188792L ^ var3),
                  b<"s">(17637, 936176918556958764L ^ var3),
                  b<"s">(25382, 8139881798986188792L ^ var3),
                  b<"s">(26363, 1634071612563472928L ^ var3)
               }
            )
         )
         .<AG>w(var2)
         .F(false);
      int[] var10003 = new int[b<"s">(2382, 8009813095539486102L ^ var3)];
      var10003[0] = b<"s">(21814, 5458129873666994665L ^ var3);
      var10003[1] = b<"s">(31562, 1525582046500478875L ^ var3);
      var10003[2] = b<"s">(7854, 486236609280817770L ^ var3);
      var10003[3] = b<"s">(19722, 1591461487381440986L ^ var3);
      var10003[4] = b<"s">(11227, 7434128828461354780L ^ var3);
      var10003[5] = b<"s">(14897, 6371868570807705338L ^ var3);
      this.j = new bZ(N9.N(var10003));
      bZ var5 = this.j;
      int[] var10004 = new int[b<"s">(24091, 8412569829325306568L ^ var3)];
      var10004[0] = b<"s">(22217, 8359766050593206811L ^ var3);
      var10004[1] = b<"s">(17637, 936176918556958764L ^ var3);
      var10004[2] = b<"s">(16260, 894468634267130707L ^ var3);
      var10004[3] = b<"s">(9650, 3995897996337545585L ^ var3);
      var10004[4] = b<"s">(31562, 1525582046500478875L ^ var3);
      var10004[5] = b<"s">(26363, 1634071612563472928L ^ var3);
      var10004[b<"s">(2382, 8009813095539486102L ^ var3)] = b<"s">(31057, 3834296146160835981L ^ var3);
      var10004[b<"s">(28522, 2701236102078221224L ^ var3)] = b<"s">(30139, 8075362749596258685L ^ var3);
      var10004[b<"s">(26460, 524283883068539793L ^ var3)] = b<"s">(31562, 1525582046500478875L ^ var3);
      var10004[b<"s">(10304, 5078975300772138132L ^ var3)] = b<"s">(7053, 4840814030459387736L ^ var3);
      var10004[b<"s">(4566, 1143252341188310287L ^ var3)] = b<"s">(31562, 1525582046500478875L ^ var3);
      var10004[b<"s">(16077, 6404858818485393933L ^ var3)] = b<"s">(17637, 936176918556958764L ^ var3);
      this.z = new ri(var5, N9.N(var10004));
      bZ var6 = this.j;
      var10004 = new int[b<"s">(10304, 5078975300772138132L ^ var3)];
      var10004[0] = b<"s">(26170, 8425473707331568370L ^ var3);
      var10004[1] = b<"s">(31562, 1525582046500478875L ^ var3);
      var10004[2] = b<"s">(16260, 894468634267130707L ^ var3);
      var10004[3] = b<"s">(31057, 3834296146160835981L ^ var3);
      var10004[4] = b<"s">(30139, 8075362749596258685L ^ var3);
      var10004[5] = b<"s">(31562, 1525582046500478875L ^ var3);
      var10004[b<"s">(2382, 8009813095539486102L ^ var3)] = b<"s">(7053, 4840814030459387736L ^ var3);
      var10004[b<"s">(28522, 2701236102078221224L ^ var3)] = b<"s">(31562, 1525582046500478875L ^ var3);
      var10004[b<"s">(26460, 524283883068539793L ^ var3)] = b<"s">(17637, 936176918556958764L ^ var3);
      this.o = new ri(var6, N9.N(var10004));
      bZ var7 = this.j;
      var10004 = new int[b<"s">(2382, 8009813095539486102L ^ var3)];
      var10004[0] = b<"s">(23953, 4339031611110455647L ^ var3);
      var10004[1] = b<"s">(25414, 2725094385167419292L ^ var3);
      var10004[2] = b<"s">(7460, 2861659958667688430L ^ var3);
      var10004[3] = b<"s">(14897, 6371868570807705338L ^ var3);
      var10004[4] = b<"s">(25382, 8139881798986188792L ^ var3);
      var10004[5] = b<"s">(24652, 5346729401553437841L ^ var3);
      this.v = new ri(var7, N9.N(var10004));
      bZ var8 = this.j;
      var10004 = new int[b<"s">(2382, 8009813095539486102L ^ var3)];
      var10004[0] = b<"s">(21243, 6695652074915624510L ^ var3);
      var10004[1] = b<"s">(26363, 1634071612563472928L ^ var3);
      var10004[2] = b<"s">(25382, 8139881798986188792L ^ var3);
      var10004[3] = b<"s">(25414, 2725094385167419292L ^ var3);
      var10004[4] = b<"s">(15545, 3009932358159177839L ^ var3);
      var10004[5] = b<"s">(22350, 1553875007532823439L ^ var3);
      this.w = new ri(var8, N9.N(var10004)).a();
      var10003 = new int[b<"s">(32452, 6648262964982340104L ^ var3)];
      var10003[0] = b<"s">(23953, 4339031611110455647L ^ var3);
      var10003[1] = b<"s">(25414, 2725094385167419292L ^ var3);
      var10003[2] = b<"s">(7460, 2861659958667688430L ^ var3);
      var10003[3] = b<"s">(14897, 6371868570807705338L ^ var3);
      var10003[4] = b<"s">(25382, 8139881798986188792L ^ var3);
      var10003[5] = b<"s">(24652, 5346729401553437841L ^ var3);
      var10003[b<"s">(2382, 8009813095539486102L ^ var3)] = b<"s">(31057, 3834296146160835981L ^ var3);
      var10003[b<"s">(28522, 2701236102078221224L ^ var3)] = b<"s">(21814, 5458129873666994665L ^ var3);
      var10003[b<"s">(26460, 524283883068539793L ^ var3)] = b<"s">(31562, 1525582046500478875L ^ var3);
      var10003[b<"s">(10304, 5078975300772138132L ^ var3)] = b<"s">(7854, 486236609280817770L ^ var3);
      var10003[b<"s">(4566, 1143252341188310287L ^ var3)] = b<"s">(19722, 1591461487381440986L ^ var3);
      var10003[b<"s">(16077, 6404858818485393933L ^ var3)] = b<"s">(11227, 7434128828461354780L ^ var3);
      var10003[b<"s">(24091, 8412569829325306568L ^ var3)] = b<"s">(14897, 6371868570807705338L ^ var3);
      this.K = new bN(N9.N(var10003)).N(1.0).j(-64.0).B(320.0).F(64.0).P(this.v::P);
      var10003 = new int[b<"s">(28522, 2701236102078221224L ^ var3)];
      var10003[0] = b<"s">(28315, 5470046438928140884L ^ var3);
      var10003[1] = b<"s">(25414, 2725094385167419292L ^ var3);
      var10003[2] = b<"s">(14897, 6371868570807705338L ^ var3);
      var10003[3] = b<"s">(17637, 936176918556958764L ^ var3);
      var10003[4] = b<"s">(7854, 486236609280817770L ^ var3);
      var10003[5] = b<"s">(15545, 3009932358159177839L ^ var3);
      var10003[b<"s">(2382, 8009813095539486102L ^ var3)] = b<"s">(31562, 1525582046500478875L ^ var3);
      this.I = new AQ(N9.N(var10003)).A(true);
      this.u(this.U, this.j, this.K, this.I);
   }

   public double S(double param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Ah.a J
      // 03: ldc2_w 6354907471171
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w 8127728201232808772
      // 0c: lload 5
      // 0e: invokedynamic Ð (JJ)[La/AY; bsm=a/Ah.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 7
      // 15: aload 0
      // 16: getfield a/Ah.w La/ri;
      // 19: aload 7
      // 1b: ifnonnull 56
      // 1e: invokevirtual a/ri.P ()Z
      // 21: ifeq 3f
      // 24: goto 32
      // 27: ldc2_w 8127731318707329215
      // 2a: lload 5
      // 2c: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ah.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: dload 3
      // 33: dreturn
      // 34: ldc2_w 8127731318707329215
      // 37: lload 5
      // 39: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ah.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 0
      // 40: aload 7
      // 42: ifnonnull 6c
      // 45: getfield a/Ah.o La/ri;
      // 48: goto 56
      // 4b: ldc2_w 8127731318707329215
      // 4e: lload 5
      // 50: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ah.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: invokevirtual a/ri.P ()Z
      // 59: ifeq 6b
      // 5c: ldc2_w 63.0
      // 5f: dreturn
      // 60: ldc2_w 8127731318707329215
      // 63: lload 5
      // 65: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ah.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: aload 0
      // 6c: aload 7
      // 6e: ifnonnull 9d
      // 71: getfield a/Ah.v La/ri;
      // 74: invokevirtual a/ri.P ()Z
      // 77: ifeq a4
      // 7a: goto 88
      // 7d: ldc2_w 8127731318707329215
      // 80: lload 5
      // 82: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ah.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: athrow
      // 88: aload 0
      // 89: getfield a/Ah.K La/bN;
      // 8c: invokevirtual a/bN.f ()Ljava/lang/Object;
      // 8f: goto 9d
      // 92: ldc2_w 8127731318707329215
      // 95: lload 5
      // 97: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ah.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: athrow
      // 9d: checkcast java/lang/Double
      // a0: invokevirtual java/lang/Double.doubleValue ()D
      // a3: dreturn
      // a4: dload 1
      // a5: invokestatic java/lang/Math.floor (D)D
      // a8: dreturn
      // try (8 -> 14): 15 a/Pl
      // try (12 -> 21): 21 a/Pl
      // try (25 -> 29): 30 a/Pl
      // try (34 -> 38): 38 a/Pl
      // try (43 -> 48): 49 a/Pl
      // try (45 -> 56): 57 a/Pl
   }

   @Generated
   public AG Z() {
      return this.U;
   }

   @Generated
   public bZ q() {
      return this.j;
   }

   @Generated
   public ri m() {
      return this.w;
   }

   @Generated
   public ri C() {
      return this.z;
   }

   @Generated
   public ri h() {
      return this.o;
   }

   @Generated
   public ri a() {
      return this.v;
   }

   @Generated
   public bN u() {
      return this.K;
   }

   @Generated
   public AQ g() {
      return this.I;
   }

   static {
      b();
      long var0 = a ^ 99248395506844L;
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
      String var6 = "vm\u0097\u0088Ø<É\u000fc×Â³4BÙ\u009a\u0007y±ì°Îª÷::BC\u0094Âýäq\u007f\u0014µªaX\u008cCÄ¦µó<\u0015À\u001cÅ\u001ccèÚ\u0082AÌ-éQ'oø!¹ég\u0090U\u008dûóÂ\u0086Ý\u0011f\u0014\u0099¢8©:I:\\Õ\u0017îi\u008cº\u001f&µ\u0093ÞÉáìï\u000fÛê=k&ùTÐ>;\u0094f\u0095Ó:g÷\u0001\t¨,\u0084Ò~\u0084g3ÒÐj[aBHÓ@¾úË p\u001f5ê\u000fS¿íE£4\bh/l®Vhqw\u009bÉvÓÐ»1ä\u0081§*?ªK+4Ù¬\u001cúdø£«¶\u0081º;\u001a¹èæ\u001a@m·ó\u008dlo\u0087\u009d;\u0086+\u0087\u0014¤nÖ\u0007¬¿\u0000}»\u0089\u00831³\r\u0019(Ö\u008d^q\u0097ÂììÐÂ0µA<\u0005";
      int var7 = "vm\u0097\u0088Ø<É\u000fc×Â³4BÙ\u009a\u0007y±ì°Îª÷::BC\u0094Âýäq\u007f\u0014µªaX\u008cCÄ¦µó<\u0015À\u001cÅ\u001ccèÚ\u0082AÌ-éQ'oø!¹ég\u0090U\u008dûóÂ\u0086Ý\u0011f\u0014\u0099¢8©:I:\\Õ\u0017îi\u008cº\u001f&µ\u0093ÞÉáìï\u000fÛê=k&ùTÐ>;\u0094f\u0095Ó:g÷\u0001\t¨,\u0084Ò~\u0084g3ÒÐj[aBHÓ@¾úË p\u001f5ê\u000fS¿íE£4\bh/l®Vhqw\u009bÉvÓÐ»1ä\u0081§*?ªK+4Ù¬\u001cúdø£«¶\u0081º;\u001a¹èæ\u001a@m·ó\u008dlo\u0087\u009d;\u0086+\u0087\u0014¤nÖ\u0007¬¿\u0000}»\u0089\u00831³\r\u0019(Ö\u008d^q\u0097ÂììÐÂ0µA<\u0005"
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

                  var6 = "í \u0016\u009c6\u0002Àt\\&\u0097l.9Ñs";
                  var7 = "í \u0016\u009c6\u0002Àt\\&\u0097l.9Ñs".length();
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

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 30577;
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
         throw new RuntimeException("a/Ah", var15);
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

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Ah" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 48;
         case 1 -> 41;
         case 2 -> 58;
         case 3 -> 35;
         case 4 -> 3;
         case 5 -> 47;
         case 6 -> 8;
         case 7 -> 13;
         case 8 -> 61;
         case 9 -> 17;
         case 10 -> 32;
         case 11 -> 10;
         case 12 -> 33;
         case 13 -> 2;
         case 14 -> 29;
         case 15 -> 50;
         case 16 -> 57;
         case 17 -> 42;
         case 18 -> 24;
         case 19 -> 22;
         case 20 -> 39;
         case 21 -> 63;
         case 22 -> 12;
         case 23 -> 0;
         case 24 -> 54;
         case 25 -> 25;
         case 26 -> 37;
         case 27 -> 53;
         case 28 -> 26;
         case 29 -> 40;
         case 30 -> 11;
         case 31 -> 23;
         case 32 -> 49;
         case 33 -> 59;
         case 34 -> 16;
         case 35 -> 60;
         case 36 -> 34;
         case 37 -> 38;
         case 38 -> 43;
         case 39 -> 9;
         case 40 -> 19;
         case 41 -> 51;
         case 42 -> 5;
         case 43 -> 36;
         case 44 -> 14;
         case 45 -> 7;
         case 46 -> 45;
         case 47 -> 44;
         case 48 -> 18;
         case 49 -> 52;
         case 50 -> 31;
         case 51 -> 4;
         case 52 -> 55;
         case 53 -> 15;
         case 54 -> 27;
         case 55 -> 30;
         case 56 -> 62;
         case 57 -> 28;
         case 58 -> 6;
         case 59 -> 20;
         case 60 -> 46;
         case 61 -> 1;
         case 62 -> 21;
         default -> 56;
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

   private static void b() {
      i[0] = "\u0007P9r";
      i[1] = "%\u001d\u0000?";
      i[2] = "L\n\u001e?";
      i[3] = "\u0002`\u0004*z=b";
      i[4] = "z\u001d=j7gq\u0012,%Viz\u0019(\u007f";
      i[5] = "]h#[K\u0006\rbiKz*d6zR\bY\u001esiZ\u0003a";
      i[6] = "hO7aP7?\u0018#\u001bKGyR/yPz8N\u007f\u001b]<oK4&\u001c ?)";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, Ah.class.getClassLoader());
            i[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            i[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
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
            var12 = j(349726028293565L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(349726028293565L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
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
            var23 = j(349726028293565L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'R' && var8 != 'p' && var8 != 250 && var8 != 203) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'W') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 208) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'R') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'p') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 250) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Ah" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
