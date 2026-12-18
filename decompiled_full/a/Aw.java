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

public class Aw extends AU {
   private final bZ M;
   private final ri J;
   private final ri R;
   private final ri H;
   private final bA I;
   private static final long a = odd.JD(MethodHandles.lookup().lookupClass());
   private static final long[] d;
   private static final ConcurrentMap i;
   private static final Map q = new HashMap(13);
   private static final Object[] s = new Object[7];
   private static final String[] t = new String[7];

   public Aw(xr var1) {
      long var2 = a ^ 54887211489582L;
      int[] var10002 = new int[c<"q">(9614, 4098600093492272395L ^ var2)];
      var10002[0] = c<"q">(5297, 2909243822499687473L ^ var2);
      var10002[1] = c<"q">(22109, 1849897415557066441L ^ var2);
      var10002[2] = c<"q">(15242, 7367635982707606274L ^ var2);
      var10002[3] = c<"q">(24045, 1369989084425921919L ^ var2);
      var10002[4] = c<"q">(26755, 6847245762625933355L ^ var2);
      var10002[5] = c<"q">(21560, 1580784442035055783L ^ var2);
      var10002[c<"q">(26680, 613309662493610152L ^ var2)] = c<"q">(15552, 4541840025602344017L ^ var2);
      var10002[c<"q">(28027, 6317767638509786597L ^ var2)] = c<"q">(20585, 2488579274411124991L ^ var2);
      var10002[c<"q">(26656, 569702421811925166L ^ var2)] = c<"q">(15242, 7367635982707606274L ^ var2);
      var10002[c<"q">(25545, 4831414103732198223L ^ var2)] = c<"q">(15552, 4541840025602344017L ^ var2);
      var10002[c<"q">(8046, 7615307078283323379L ^ var2)] = c<"q">(30144, 7543317769455832391L ^ var2);
      var10002[c<"q">(29693, 8623006919546637175L ^ var2)] = c<"q">(17841, 5124447761272913210L ^ var2);
      var10002[c<"q">(15139, 7465522203320566703L ^ var2)] = c<"q">(26755, 6847245762625933355L ^ var2);
      super(var1, N9.N(var10002));
      this.M = new bZ(
         N9.N(
            new int[]{
               c<"q">(19765, 5511996559402251682L ^ var2),
               c<"q">(2111, 6613434717866160293L ^ var2),
               c<"q">(5083, 1886369308726455111L ^ var2),
               c<"q">(26755, 6847245762625933355L ^ var2)
            }
         )
      );
      bZ var10003 = this.M;
      int[] var10004 = new int[c<"q">(25545, 4831414103732198223L ^ var2)];
      var10004[0] = c<"q">(6810, 2048309792599138846L ^ var2);
      var10004[1] = c<"q">(21560, 1580784442035055783L ^ var2);
      var10004[2] = c<"q">(21560, 1580784442035055783L ^ var2);
      var10004[3] = c<"q">(15552, 4541840025602344017L ^ var2);
      var10004[4] = c<"q">(32495, 6790001353973204602L ^ var2);
      var10004[5] = c<"q">(20089, 4556612757087565536L ^ var2);
      var10004[c<"q">(26680, 613309662493610152L ^ var2)] = c<"q">(26755, 6847245762625933355L ^ var2);
      var10004[c<"q">(28027, 6317767638509786597L ^ var2)] = c<"q">(29707, 7892961160463223952L ^ var2);
      var10004[c<"q">(26656, 569702421811925166L ^ var2)] = c<"q">(17841, 5124447761272913210L ^ var2);
      this.J = new ri(var10003, N9.N(var10004));
      var10003 = this.M;
      var10004 = new int[c<"q">(23809, 7899738572864562585L ^ var2)];
      var10004[0] = c<"q">(6810, 2048309792599138846L ^ var2);
      var10004[1] = c<"q">(21560, 1580784442035055783L ^ var2);
      var10004[2] = c<"q">(21560, 1580784442035055783L ^ var2);
      var10004[3] = c<"q">(2111, 6613434717866160293L ^ var2);
      var10004[4] = c<"q">(10689, 5247029559675179342L ^ var2);
      var10004[5] = c<"q">(15552, 4541840025602344017L ^ var2);
      var10004[c<"q">(26680, 613309662493610152L ^ var2)] = c<"q">(25393, 6928551273446677400L ^ var2);
      var10004[c<"q">(28027, 6317767638509786597L ^ var2)] = c<"q">(29275, 1628044517349460680L ^ var2);
      var10004[c<"q">(26656, 569702421811925166L ^ var2)] = c<"q">(31595, 6996929052775449574L ^ var2);
      var10004[c<"q">(25545, 4831414103732198223L ^ var2)] = c<"q">(26755, 6847245762625933355L ^ var2);
      var10004[c<"q">(8046, 7615307078283323379L ^ var2)] = c<"q">(21560, 1580784442035055783L ^ var2);
      var10004[c<"q">(29693, 8623006919546637175L ^ var2)] = c<"q">(5083, 1886369308726455111L ^ var2);
      var10004[c<"q">(15139, 7465522203320566703L ^ var2)] = c<"q">(31595, 6996929052775449574L ^ var2);
      var10004[c<"q">(9614, 4098600093492272395L ^ var2)] = c<"q">(15242, 7367635982707606274L ^ var2);
      var10004[c<"q">(15961, 3777299236699490011L ^ var2)] = c<"q">(3620, 1392615479862359717L ^ var2);
      this.R = new ri(var10003, N9.N(var10004));
      var10003 = this.M;
      var10004 = new int[c<"q">(15961, 3777299236699490011L ^ var2)];
      var10004[0] = c<"q">(25393, 6928551273446677400L ^ var2);
      var10004[1] = c<"q">(12570, 8087896735420533139L ^ var2);
      var10004[2] = c<"q">(26755, 6847245762625933355L ^ var2);
      var10004[3] = c<"q">(24045, 1369989084425921919L ^ var2);
      var10004[4] = c<"q">(31595, 6996929052775449574L ^ var2);
      var10004[5] = c<"q">(16954, 8818962120738388665L ^ var2);
      var10004[c<"q">(26680, 613309662493610152L ^ var2)] = c<"q">(31595, 6996929052775449574L ^ var2);
      var10004[c<"q">(28027, 6317767638509786597L ^ var2)] = c<"q">(24045, 1369989084425921919L ^ var2);
      var10004[c<"q">(26656, 569702421811925166L ^ var2)] = c<"q">(15552, 4541840025602344017L ^ var2);
      var10004[c<"q">(25545, 4831414103732198223L ^ var2)] = c<"q">(32495, 6790001353973204602L ^ var2);
      var10004[c<"q">(8046, 7615307078283323379L ^ var2)] = c<"q">(20089, 4556612757087565536L ^ var2);
      var10004[c<"q">(29693, 8623006919546637175L ^ var2)] = c<"q">(26755, 6847245762625933355L ^ var2);
      var10004[c<"q">(15139, 7465522203320566703L ^ var2)] = c<"q">(29707, 7892961160463223952L ^ var2);
      var10004[c<"q">(9614, 4098600093492272395L ^ var2)] = c<"q">(17841, 5124447761272913210L ^ var2);
      this.H = new ri(var10003, N9.N(var10004));
      this.I = new bA(
            N9.N(
               new int[]{
                  c<"q">(32495, 6790001353973204602L ^ var2),
                  c<"q">(20089, 4556612757087565536L ^ var2),
                  c<"q">(26755, 6847245762625933355L ^ var2),
                  c<"q">(29707, 7892961160463223952L ^ var2),
                  c<"q">(17841, 5124447761272913210L ^ var2)
               }
            )
         )
         .d(CFi.Z);
      this.P(true);
      this.I.P(this.H::P);
      this.u(this.M, this.I);
   }

   public boolean a(CNH param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Aw.a J
      // 03: ldc2_w 86647289740872
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -2056340350302584616
      // 0b: lload 2
      // 0c: invokedynamic Á (JJ)[La/AY; bsm=a/Aw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 4
      // 16: ifnonnull 39
      // 19: invokevirtual a/Aw.F ()Z
      // 1c: ifne 38
      // 1f: goto 2c
      // 22: ldc2_w -2056301362314190965
      // 25: lload 2
      // 26: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Aw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: bipush 0
      // 2d: ireturn
      // 2e: ldc2_w -2056301362314190965
      // 31: lload 2
      // 32: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Aw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: aload 0
      // 39: getfield a/Aw.J La/ri;
      // 3c: aload 4
      // 3e: ifnonnull 76
      // 41: invokevirtual a/ri.P ()Z
      // 44: ifeq 60
      // 47: goto 54
      // 4a: ldc2_w -2056301362314190965
      // 4d: lload 2
      // 4e: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Aw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: bipush 1
      // 55: ireturn
      // 56: ldc2_w -2056301362314190965
      // 59: lload 2
      // 5a: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Aw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: aload 0
      // 61: aload 4
      // 63: ifnonnull a1
      // 66: getfield a/Aw.R La/ri;
      // 69: goto 76
      // 6c: ldc2_w -2056301362314190965
      // 6f: lload 2
      // 70: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Aw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: invokevirtual a/ri.P ()Z
      // 79: ifeq a0
      // 7c: aload 1
      // 7d: getstatic a/LC.Q La/CNH;
      // 80: if_acmpeq 9e
      // 83: goto 90
      // 86: ldc2_w -2056301362314190965
      // 89: lload 2
      // 8a: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Aw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: bipush 1
      // 91: goto 9f
      // 94: ldc2_w -2056301362314190965
      // 97: lload 2
      // 98: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Aw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: athrow
      // 9e: bipush 0
      // 9f: ireturn
      // a0: aload 0
      // a1: aload 4
      // a3: ifnonnull ca
      // a6: getfield a/Aw.H La/ri;
      // a9: invokevirtual a/ri.P ()Z
      // ac: ifeq ea
      // af: goto bc
      // b2: ldc2_w -2056301362314190965
      // b5: lload 2
      // b6: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Aw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: athrow
      // bc: aload 0
      // bd: goto ca
      // c0: ldc2_w -2056301362314190965
      // c3: lload 2
      // c4: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Aw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: athrow
      // ca: getfield a/Aw.I La/bA;
      // cd: aload 1
      // ce: invokevirtual a/bA.Q (La/CNH;)Z
      // d1: aload 4
      // d3: ifnonnull e7
      // d6: ifeq ea
      // d9: goto e6
      // dc: ldc2_w -2056301362314190965
      // df: lload 2
      // e0: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Aw.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e5: athrow
      // e6: bipush 1
      // e7: goto eb
      // ea: bipush 0
      // eb: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 20): 20 a/Pl
      // try (25 -> 30): 31 a/Pl
      // try (28 -> 37): 37 a/Pl
      // try (41 -> 45): 46 a/Pl
      // try (50 -> 55): 56 a/Pl
      // try (52 -> 62): 62 a/Pl
      // try (69 -> 74): 75 a/Pl
      // try (71 -> 80): 81 a/Pl
      // try (85 -> 91): 92 a/Pl
   }

   @Generated
   public bZ o() {
      return this.M;
   }

   @Generated
   public ri T() {
      return this.J;
   }

   @Generated
   public ri Q() {
      return this.R;
   }

   @Generated
   public ri l() {
      return this.H;
   }

   @Generated
   public bA B() {
      return this.I;
   }

   static {
      a();
      long var0 = a ^ 72690378042674L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[34];
      int var5 = 0;
      String var6 = "¯~8[é/be\u0004\u0018¥ô\u0093äý\u0095[ø\u0003\u0005ùÌ&ø®\u001cDZ\u001a9ãá\"¾ZSrl\u0015ü\u0013ÙÔ´\u0006uU\u0098Çmìh{\u0082\\~\u0091v\r\u009e[\u0007\u008eX©\u001b«Ö³ëÛÓ)\u000f{¾\u009aÚ~\u0018\bG`²}H4?\u0081Éð¸Hìú\u009cÊ\u0083\u0085&%\u001d0\u0000É\u0014<~T!\u0089º¹!´\u000b7ÏKDÂ\u0097®9ú\u007fÏ¾Ï'utj\u001dÕ\u001c\u008a3·õ¶\u0001ÆVõ\u0081\u0088*\u0016p\u009aí~Ô\u00ad\u0091\u001bÒ\t\u009a\u0000\\ï¾\nõM>¡\u0098RÎ\u0083\u0019\u009eÙ¸\u0080>Ûè{5\u0015/à].\u001dè¥Æ2\u001b-ö`\u009fTÓ\u009b²ÂtÒA=>R\u0094¢Ê³ÃÛ\u0017Ò\u009a^\u001a´ \u0086u÷´¶\u00adì¶Ó¹Ä¹\u008c|7Ê|Pá\u0014\u0003\u001b®\u0097ÃÆ¼í©á×q¦â";
      int var7 = "¯~8[é/be\u0004\u0018¥ô\u0093äý\u0095[ø\u0003\u0005ùÌ&ø®\u001cDZ\u001a9ãá\"¾ZSrl\u0015ü\u0013ÙÔ´\u0006uU\u0098Çmìh{\u0082\\~\u0091v\r\u009e[\u0007\u008eX©\u001b«Ö³ëÛÓ)\u000f{¾\u009aÚ~\u0018\bG`²}H4?\u0081Éð¸Hìú\u009cÊ\u0083\u0085&%\u001d0\u0000É\u0014<~T!\u0089º¹!´\u000b7ÏKDÂ\u0097®9ú\u007fÏ¾Ï'utj\u001dÕ\u001c\u008a3·õ¶\u0001ÆVõ\u0081\u0088*\u0016p\u009aí~Ô\u00ad\u0091\u001bÒ\t\u009a\u0000\\ï¾\nõM>¡\u0098RÎ\u0083\u0019\u009eÙ¸\u0080>Ûè{5\u0015/à].\u001dè¥Æ2\u001b-ö`\u009fTÓ\u009b²ÂtÒA=>R\u0094¢Ê³ÃÛ\u0017Ò\u009a^\u001a´ \u0086u÷´¶\u00adì¶Ó¹Ä¹\u008c|7Ê|Pá\u0014\u0003\u001b®\u0097ÃÆ¼í©á×q¦â"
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
                     d = var8;
                     i = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "Uü³\u0089¯u\u009aÎ£\u0002*\u0011åª{Ø";
                  var7 = "Uü³\u0089¯u\u009aÎ£\u0002*\u0011åª{Ø".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15513;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = i.get(var14);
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
      Object[] var9 = (Object[])q.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            q.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Aw", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = i.putIfAbsent(var14, var17);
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

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = c(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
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
         throw new RuntimeException("a/Aw" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (t[var4] != null) {
         return var4;
      }

      Object var5 = s[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 45;
         case 1 -> 31;
         case 2 -> 20;
         case 3 -> 3;
         case 4 -> 15;
         case 5 -> 37;
         case 6 -> 48;
         case 7 -> 55;
         case 8 -> 7;
         case 9 -> 58;
         case 10 -> 30;
         case 11 -> 2;
         case 12 -> 17;
         case 13 -> 19;
         case 14 -> 41;
         case 15 -> 27;
         case 16 -> 5;
         case 17 -> 39;
         case 18 -> 56;
         case 19 -> 6;
         case 20 -> 42;
         case 21 -> 24;
         case 22 -> 21;
         case 23 -> 44;
         case 24 -> 43;
         case 25 -> 38;
         case 26 -> 4;
         case 27 -> 9;
         case 28 -> 46;
         case 29 -> 57;
         case 30 -> 16;
         case 31 -> 22;
         case 32 -> 14;
         case 33 -> 54;
         case 34 -> 23;
         case 35 -> 11;
         case 36 -> 13;
         case 37 -> 50;
         case 38 -> 60;
         case 39 -> 52;
         case 40 -> 35;
         case 41 -> 51;
         case 42 -> 10;
         case 43 -> 18;
         case 44 -> 12;
         case 45 -> 49;
         case 46 -> 63;
         case 47 -> 8;
         case 48 -> 0;
         case 49 -> 32;
         case 50 -> 34;
         case 51 -> 33;
         case 52 -> 1;
         case 53 -> 40;
         case 54 -> 62;
         case 55 -> 29;
         case 56 -> 61;
         case 57 -> 36;
         case 58 -> 26;
         case 59 -> 59;
         case 60 -> 47;
         case 61 -> 28;
         case 62 -> 53;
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

      t[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      s[0] = "TXUy";
      s[1] = "|by\u001b\u0001\u0011\u001c";
      s[2] = "u\"\u000fY";
      s[3] = "!,\u0006p";
      s[4] = "T\u0010_V/d_\u001fN\u0019NjT\u0014JC";
      s[5] = "Juy\u0007'\u001b\u001fp;9\u0000#\u0002j)B,E@4#9";
      s[6] = "\b4a-\t\u001a[d %f\u00101ot VI\u000b:`9\u0004y\u000b0noVC^$w=f";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = s[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(t[var4], false, Aw.class.getClassLoader());
            s[var4] = var5;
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
      Object var5 = s[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = t[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = g(var12, var10, var11);
         if (var13 != null) {
            s[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = h(var14[var15], var10, var11);
               if (var13 != null) {
                  s[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = n(289072926265383L, 0L);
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
      Object var5 = s[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = t[var4];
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
            s[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = n(289072926265383L, 0L);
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
                  s[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = n(289072926265383L, 0L);
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 223 && var8 != 'P' && var8 != 's' && var8 != 245) {
            var11 = p(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)s[m(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'B') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 193) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)s[m(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 223) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'P') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 's') {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Aw" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
