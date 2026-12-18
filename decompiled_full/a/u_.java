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

public class u_ extends xC {
   private final bu n;
   private final rR X;
   private final rR u;
   private final rR l;
   private final rR I;
   private final rR d;
   private final rR J;
   private final rR r;
   private final rR A;
   private final rR h;
   private final bN f;
   private static final long a = odd.BB(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final long[] c;
   private static final ConcurrentMap g;
   private static final Map j;
   private static final Object[] k = new Object[7];
   private static final String[] o = new String[7];

   public u_() {
      long var1 = a ^ 119547549072491L;
      super(eu.B(a<"b">(16826, 6932894379354731936L ^ var1), false, zO.Z));
      int[] var10004 = new int[a<"b">(15508, 7962166186733390003L ^ var1)];
      var10004[0] = a<"b">(20845, 2206287264916874561L ^ var1);
      var10004[1] = a<"b">(5562, 7330545458797404601L ^ var1);
      var10004[2] = a<"b">(23820, 4540749901816080645L ^ var1);
      var10004[3] = a<"b">(2083, 2412344752460463138L ^ var1);
      var10004[4] = a<"b">(20258, 8844882955960236863L ^ var1);
      var10004[5] = a<"b">(23631, 3371393967196874819L ^ var1);
      var10004[a<"b">(22092, 6523413821999653467L ^ var1)] = a<"b">(2788, 6259808611559472887L ^ var1);
      this.n = new bu(this, N9.N(var10004));
      this.X = new rR(
         this.n,
         N9.N(
            new int[]{
               a<"b">(1468, 6127607851196248477L ^ var1),
               a<"b">(5562, 7330545458797404601L ^ var1),
               a<"b">(20421, 4347189085573430224L ^ var1),
               a<"b">(2788, 6259808611559472887L ^ var1)
            }
         )
      );
      bu var10003 = this.n;
      var10004 = new int[a<"b">(9628, 8089052561372762501L ^ var1)];
      var10004[0] = a<"b">(19928, 691096931203725768L ^ var1);
      var10004[1] = a<"b">(17093, 8093191665246484179L ^ var1);
      var10004[2] = a<"b">(9014, 6322991923498571545L ^ var1);
      var10004[3] = a<"b">(126, 2057588806140163189L ^ var1);
      var10004[4] = a<"b">(25450, 3506964351521134456L ^ var1);
      var10004[5] = a<"b">(5562, 7330545458797404601L ^ var1);
      var10004[a<"b">(22092, 6523413821999653467L ^ var1)] = a<"b">(20424, 3536060495504358350L ^ var1);
      var10004[a<"b">(15508, 7962166186733390003L ^ var1)] = a<"b">(22694, 3491143739224599682L ^ var1);
      var10004[a<"b">(3289, 6823752655719889096L ^ var1)] = a<"b">(15326, 4767815647287857144L ^ var1);
      var10004[a<"b">(4298, 8641170660608107754L ^ var1)] = a<"b">(23631, 3371393967196874819L ^ var1);
      var10004[a<"b">(12894, 6900703624782857802L ^ var1)] = a<"b">(17093, 8093191665246484179L ^ var1);
      var10004[a<"b">(4446, 2827517060443759963L ^ var1)] = a<"b">(20421, 4347189085573430224L ^ var1);
      this.u = new rR(var10003, N9.N(var10004));
      var10003 = this.n;
      var10004 = new int[a<"b">(3289, 6823752655719889096L ^ var1)];
      var10004[0] = a<"b">(1468, 6127607851196248477L ^ var1);
      var10004[1] = a<"b">(20421, 4347189085573430224L ^ var1);
      var10004[2] = a<"b">(2788, 6259808611559472887L ^ var1);
      var10004[3] = a<"b">(2788, 6259808611559472887L ^ var1);
      var10004[4] = a<"b">(16849, 7366800617238476233L ^ var1);
      var10004[5] = a<"b">(5562, 7330545458797404601L ^ var1);
      var10004[a<"b">(22092, 6523413821999653467L ^ var1)] = a<"b">(20424, 3536060495504358350L ^ var1);
      var10004[a<"b">(15508, 7962166186733390003L ^ var1)] = a<"b">(32118, 1693535718519769429L ^ var1);
      this.l = new rR(var10003, N9.N(var10004));
      var10003 = this.n;
      var10004 = new int[a<"b">(22092, 6523413821999653467L ^ var1)];
      var10004[0] = a<"b">(1735, 6493491733951345353L ^ var1);
      var10004[1] = a<"b">(2083, 2412344752460463138L ^ var1);
      var10004[2] = a<"b">(17093, 8093191665246484179L ^ var1);
      var10004[3] = a<"b">(23820, 4540749901816080645L ^ var1);
      var10004[4] = a<"b">(2788, 6259808611559472887L ^ var1);
      var10004[5] = a<"b">(2083, 2412344752460463138L ^ var1);
      this.I = new rR(var10003, N9.N(var10004));
      var10003 = this.n;
      var10004 = new int[a<"b">(4298, 8641170660608107754L ^ var1)];
      var10004[0] = a<"b">(15326, 4767815647287857144L ^ var1);
      var10004[1] = a<"b">(23631, 3371393967196874819L ^ var1);
      var10004[2] = a<"b">(5562, 7330545458797404601L ^ var1);
      var10004[3] = a<"b">(20424, 3536060495504358350L ^ var1);
      var10004[4] = a<"b">(16826, 6932894379354731936L ^ var1);
      var10004[5] = a<"b">(20424, 3536060495504358350L ^ var1);
      var10004[a<"b">(22092, 6523413821999653467L ^ var1)] = a<"b">(2788, 6259808611559472887L ^ var1);
      var10004[a<"b">(15508, 7962166186733390003L ^ var1)] = a<"b">(23820, 4540749901816080645L ^ var1);
      var10004[a<"b">(3289, 6823752655719889096L ^ var1)] = a<"b">(23820, 4540749901816080645L ^ var1);
      this.d = new rR(var10003, N9.N(var10004));
      var10003 = this.n;
      var10004 = new int[a<"b">(3289, 6823752655719889096L ^ var1)];
      var10004[0] = a<"b">(20845, 2206287264916874561L ^ var1);
      var10004[1] = a<"b">(2083, 2412344752460463138L ^ var1);
      var10004[2] = a<"b">(20421, 4347189085573430224L ^ var1);
      var10004[3] = a<"b">(25450, 3506964351521134456L ^ var1);
      var10004[4] = a<"b">(20424, 3536060495504358350L ^ var1);
      var10004[5] = a<"b">(2788, 6259808611559472887L ^ var1);
      var10004[a<"b">(22092, 6523413821999653467L ^ var1)] = a<"b">(23820, 4540749901816080645L ^ var1);
      var10004[a<"b">(15508, 7962166186733390003L ^ var1)] = a<"b">(23820, 4540749901816080645L ^ var1);
      this.J = new rR(var10003, N9.N(var10004));
      var10003 = this.n;
      var10004 = new int[a<"b">(11400, 8379183780161444010L ^ var1)];
      var10004[0] = a<"b">(1563, 1674576395176931847L ^ var1);
      var10004[1] = a<"b">(17093, 8093191665246484179L ^ var1);
      var10004[2] = a<"b">(11125, 5282719615243018076L ^ var1);
      var10004[3] = a<"b">(11125, 5282719615243018076L ^ var1);
      var10004[4] = a<"b">(26710, 487613597740211294L ^ var1);
      var10004[5] = a<"b">(26381, 8818309145501700902L ^ var1);
      var10004[a<"b">(22092, 6523413821999653467L ^ var1)] = a<"b">(2083, 2412344752460463138L ^ var1);
      var10004[a<"b">(15508, 7962166186733390003L ^ var1)] = a<"b">(5575, 2233437357935747527L ^ var1);
      var10004[a<"b">(3289, 6823752655719889096L ^ var1)] = a<"b">(5562, 7330545458797404601L ^ var1);
      var10004[a<"b">(4298, 8641170660608107754L ^ var1)] = a<"b">(26710, 487613597740211294L ^ var1);
      var10004[a<"b">(12894, 6900703624782857802L ^ var1)] = a<"b">(20424, 3536060495504358350L ^ var1);
      var10004[a<"b">(4446, 2827517060443759963L ^ var1)] = a<"b">(22694, 3491143739224599682L ^ var1);
      var10004[a<"b">(9628, 8089052561372762501L ^ var1)] = a<"b">(14796, 5762483991174303176L ^ var1);
      var10004[a<"b">(18005, 4753168526058762840L ^ var1)] = a<"b">(14757, 6226462856013303226L ^ var1);
      var10004[a<"b">(21279, 3337583203765692215L ^ var1)] = a<"b">(2788, 6259808611559472887L ^ var1);
      var10004[a<"b">(29944, 5187607338909335779L ^ var1)] = a<"b">(20421, 4347189085573430224L ^ var1);
      var10004[a<"b">(1824, 3974162983072887566L ^ var1)] = a<"b">(23631, 3371393967196874819L ^ var1);
      var10004[a<"b">(5423, 7212676672292577541L ^ var1)] = a<"b">(2083, 2412344752460463138L ^ var1);
      var10004[a<"b">(24451, 7105011765514906542L ^ var1)] = a<"b">(5382, 6029576571879481635L ^ var1);
      this.r = new rR(var10003, N9.N(var10004));
      var10003 = this.n;
      var10004 = new int[a<"b">(18005, 4753168526058762840L ^ var1)];
      var10004[0] = a<"b">(6590, 3792951477412851132L ^ var1);
      var10004[1] = a<"b">(2083, 2412344752460463138L ^ var1);
      var10004[2] = a<"b">(5575, 2233437357935747527L ^ var1);
      var10004[3] = a<"b">(2788, 6259808611559472887L ^ var1);
      var10004[4] = a<"b">(20421, 4347189085573430224L ^ var1);
      var10004[5] = a<"b">(22694, 3491143739224599682L ^ var1);
      var10004[a<"b">(22092, 6523413821999653467L ^ var1)] = a<"b">(14796, 5762483991174303176L ^ var1);
      var10004[a<"b">(15508, 7962166186733390003L ^ var1)] = a<"b">(14757, 6226462856013303226L ^ var1);
      var10004[a<"b">(3289, 6823752655719889096L ^ var1)] = a<"b">(2788, 6259808611559472887L ^ var1);
      var10004[a<"b">(4298, 8641170660608107754L ^ var1)] = a<"b">(20421, 4347189085573430224L ^ var1);
      var10004[a<"b">(12894, 6900703624782857802L ^ var1)] = a<"b">(23631, 3371393967196874819L ^ var1);
      var10004[a<"b">(4446, 2827517060443759963L ^ var1)] = a<"b">(2083, 2412344752460463138L ^ var1);
      var10004[a<"b">(9628, 8089052561372762501L ^ var1)] = a<"b">(5382, 6029576571879481635L ^ var1);
      this.A = new rR(var10003, N9.N(var10004));
      var10003 = this.n;
      var10004 = new int[a<"b">(12894, 6900703624782857802L ^ var1)];
      var10004[0] = a<"b">(18493, 2012273168990485554L ^ var1);
      var10004[1] = a<"b">(26710, 487613597740211294L ^ var1);
      var10004[2] = a<"b">(16826, 6932894379354731936L ^ var1);
      var10004[3] = a<"b">(22694, 3491143739224599682L ^ var1);
      var10004[4] = a<"b">(15326, 4767815647287857144L ^ var1);
      var10004[5] = a<"b">(26710, 487613597740211294L ^ var1);
      var10004[a<"b">(22092, 6523413821999653467L ^ var1)] = a<"b">(20258, 8844882955960236863L ^ var1);
      var10004[a<"b">(15508, 7962166186733390003L ^ var1)] = a<"b">(20258, 8844882955960236863L ^ var1);
      var10004[a<"b">(3289, 6823752655719889096L ^ var1)] = a<"b">(2788, 6259808611559472887L ^ var1);
      var10004[a<"b">(4298, 8641170660608107754L ^ var1)] = a<"b">(20421, 4347189085573430224L ^ var1);
      this.h = new rR(var10003, N9.N(var10004));
      var10004 = new int[a<"b">(12894, 6900703624782857802L ^ var1)];
      var10004[0] = a<"b">(12330, 1076624469890843700L ^ var1);
      var10004[1] = a<"b">(26710, 487613597740211294L ^ var1);
      var10004[2] = a<"b">(28623, 118227520194747336L ^ var1);
      var10004[3] = a<"b">(22694, 3491143739224599682L ^ var1);
      var10004[4] = a<"b">(1563, 1674576395176931847L ^ var1);
      var10004[5] = a<"b">(19865, 3928969738877647251L ^ var1);
      var10004[a<"b">(22092, 6523413821999653467L ^ var1)] = a<"b">(5562, 7330545458797404601L ^ var1);
      var10004[a<"b">(15508, 7962166186733390003L ^ var1)] = a<"b">(2788, 6259808611559472887L ^ var1);
      var10004[a<"b">(3289, 6823752655719889096L ^ var1)] = a<"b">(23631, 3371393967196874819L ^ var1);
      var10004[a<"b">(4298, 8641170660608107754L ^ var1)] = a<"b">(16826, 6932894379354731936L ^ var1);
      this.f = new bN(this, N9.N(var10004)).j(0.0).B(0.7).N(0.01).F(0.0).P(b);
   }

   @EventHandler(priority = Priority.LOW)
   public void z(Y7 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/u_.a J
      // 03: ldc2_w 100906008557029
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -8528521531292331442
      // 0b: lload 2
      // 0c: invokedynamic t (JJ)[Ljava/lang/String; bsm=a/u_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: aload 4
      // 16: ifnonnull 42
      // 19: invokevirtual a/Y7.d ()La/Pg;
      // 1c: getstatic a/LC.Q La/CNH;
      // 1f: invokeinterface a/Pg.G (La/CNH;)Z 2
      // 24: ifeq 54
      // 27: goto 34
      // 2a: ldc2_w -8528604973406655571
      // 2d: lload 2
      // 2e: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/u_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aload 1
      // 35: goto 42
      // 38: ldc2_w -8528604973406655571
      // 3b: lload 2
      // 3c: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/u_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: invokevirtual a/Y7.R ()La/CNB;
      // 45: fconst_0
      // 46: aload 0
      // 47: getfield a/u_.f La/bN;
      // 4a: invokevirtual a/bN.O ()F
      // 4d: fneg
      // 4e: fconst_0
      // 4f: invokeinterface a/CNB.i (FFF)V 4
      // 54: return
      // try (8 -> 15): 16 a/Pl
      // try (11 -> 21): 22 a/Pl
   }

   @Generated
   public bu N() {
      return this.n;
   }

   @Generated
   public rR J() {
      return this.X;
   }

   @Generated
   public rR n() {
      return this.u;
   }

   @Generated
   public rR Q() {
      return this.l;
   }

   @Generated
   public rR A() {
      return this.I;
   }

   @Generated
   public rR z() {
      return this.d;
   }

   @Generated
   public rR N() {
      return this.J;
   }

   @Generated
   public rR E() {
      return this.r;
   }

   @Generated
   public rR T() {
      return this.A;
   }

   @Generated
   public rR P() {
      return this.h;
   }

   @Generated
   public bN F() {
      return this.f;
   }

   static {
      a();
      long var11 = a ^ 136091725115710L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("\u009dn~Äî\u008e{°".getBytes("ISO-8859-1"));
      String var22 = a(var15).intern();
      int var10001 = -1;
      b = var22;
      j = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[48];
      int var3 = 0;
      String var4 = "Þ%9àa\u0093\u009dfÜÉØ§zèñ7óº\u001a\u0094ÛT ×\u0083Þ,åC}éä°Òèk\u001cu\u0017ò³·<\u001câ;QÖÎôÕå\u000fb.³</\u0092\u00868\u0085öÃ¦±=÷ëüïk4µ81X@èÎ«\u009a(7ï÷d\fÿ7÷í½\u001e\u0084Ýy\u008f2ßE`\u0090á\u008bï\u009f÷1AÑä\u00075\u009aÏA\u009fÆ`éÓ\u0014&¥ý\u0090¸t\u0014\u0097P\u0085Õù áú×âkùJ\u0011\u008eÚ\u0097'\u0095\u0092\u0001ïÙ\u001a¬\u0084µ¼\u0099Æ|º¼\u0084\u0000Ýr9a\u0007XE+T¼SÖ¼\b/ÞP!3¾£\u008a\u00ad&:?®O£¸\u001bé_ìröùKK@Õ\u009a¤Ù«Ão·0p¸a¼\\\u0002[\u009c[\u0097\u0086J\u008eÕ\\E\u001dÞ×vkEW%Ø2æS\u0002\u0081\u0084MãxÝñ!í'o\n&y}&dhK¿\u00115Ë#\u0099·âk/\u0087äzJ±w×z-<\u001aÚK(\u0087ûÐòÏêÁÀ\u008d2ÕÜÃ\u0011\u0011¯\u001cjB¯µddXaQÂ¾\u0012ð§Fa°Ã\nª|(åñI\u0096iý\u001d×û¿\f\u001ek\u0013ðNF\u0099©Kèe¨\b¨Â¿Å~\u0095á~´¡EDI\u009d/÷\u00adþ6";
      int var5 = "Þ%9àa\u0093\u009dfÜÉØ§zèñ7óº\u001a\u0094ÛT ×\u0083Þ,åC}éä°Òèk\u001cu\u0017ò³·<\u001câ;QÖÎôÕå\u000fb.³</\u0092\u00868\u0085öÃ¦±=÷ëüïk4µ81X@èÎ«\u009a(7ï÷d\fÿ7÷í½\u001e\u0084Ýy\u008f2ßE`\u0090á\u008bï\u009f÷1AÑä\u00075\u009aÏA\u009fÆ`éÓ\u0014&¥ý\u0090¸t\u0014\u0097P\u0085Õù áú×âkùJ\u0011\u008eÚ\u0097'\u0095\u0092\u0001ïÙ\u001a¬\u0084µ¼\u0099Æ|º¼\u0084\u0000Ýr9a\u0007XE+T¼SÖ¼\b/ÞP!3¾£\u008a\u00ad&:?®O£¸\u001bé_ìröùKK@Õ\u009a¤Ù«Ão·0p¸a¼\\\u0002[\u009c[\u0097\u0086J\u008eÕ\\E\u001dÞ×vkEW%Ø2æS\u0002\u0081\u0084MãxÝñ!í'o\n&y}&dhK¿\u00115Ë#\u0099·âk/\u0087äzJ±w×z-<\u001aÚK(\u0087ûÐòÏêÁÀ\u008d2ÕÜÃ\u0011\u0011¯\u001cjB¯µddXaQÂ¾\u0012ð§Fa°Ã\nª|(åñI\u0096iý\u001d×û¿\f\u001ek\u0013ðNF\u0099©Kèe¨\b¨Â¿Å~\u0095á~´¡EDI\u009d/÷\u00adþ6"
         .length();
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
                     c = var6;
                     g = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "ã4uãú\u0000ÜÎªa\u00ad\u008fÖÍ\u000f\u000b";
                  var5 = "ã4uãú\u0000ÜÎªa\u00ad\u008fÖÍ\u000f\u000b".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29740;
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
      Object[] var9 = (Object[])j.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            j.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/u_", var15);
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
         throw new RuntimeException("a/u_" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (o[var4] != null) {
         return var4;
      }

      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 56;
         case 1 -> 49;
         case 2 -> 18;
         case 3 -> 53;
         case 4 -> 16;
         case 5 -> 44;
         case 6 -> 4;
         case 7 -> 7;
         case 8 -> 24;
         case 9 -> 21;
         case 10 -> 12;
         case 11 -> 51;
         case 12 -> 42;
         case 13 -> 58;
         case 14 -> 10;
         case 15 -> 54;
         case 16 -> 23;
         case 17 -> 34;
         case 18 -> 1;
         case 19 -> 40;
         case 20 -> 45;
         case 21 -> 47;
         case 22 -> 27;
         case 23 -> 8;
         case 24 -> 29;
         case 25 -> 6;
         case 26 -> 33;
         case 27 -> 28;
         case 28 -> 13;
         case 29 -> 20;
         case 30 -> 9;
         case 31 -> 2;
         case 32 -> 57;
         case 33 -> 26;
         case 34 -> 39;
         case 35 -> 14;
         case 36 -> 0;
         case 37 -> 3;
         case 38 -> 43;
         case 39 -> 31;
         case 40 -> 32;
         case 41 -> 55;
         case 42 -> 61;
         case 43 -> 48;
         case 44 -> 50;
         case 45 -> 37;
         case 46 -> 60;
         case 47 -> 36;
         case 48 -> 30;
         case 49 -> 52;
         case 50 -> 59;
         case 51 -> 25;
         case 52 -> 63;
         case 53 -> 22;
         case 54 -> 17;
         case 55 -> 5;
         case 56 -> 41;
         case 57 -> 15;
         case 58 -> 19;
         case 59 -> 46;
         case 60 -> 11;
         case 61 -> 62;
         case 62 -> 38;
         default -> 35;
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
      k[0] = "^ht\u0003";
      k[1] = "wO+H";
      k[2] = "/\u000e\u0000H";
      k[3] = "Bh\u00045@!7H\u000f:QnJP\u001c=X'\"";
      k[4] = "&WR9 '-XCvA)&SG,";
      k[5] = "\u0007\u0018wv\u001bI\u0000Gw\u001cLyW\u0017bq\u001dE\u0012@tf%@__v$\u0019\u0005\bIa\u001c";
      k[6] = "Deyu\u0004\u001a\u0014bo%<\u0003}:sv\u0006\u0005Fxx'@`";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(o[var4], false, u_.class.getClassLoader());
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

      String var6 = o[var4];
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
            var12 = b(338886001992709L, 0L);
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

      String var6 = o[var4];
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
            var23 = b(338886001992709L, 0L);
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
            var23 = b(338886001992709L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'u' && var8 != 181 && var8 != 226 && var8 != 'd') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'V') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 't') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'u') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 181) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 226) {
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
         throw new RuntimeException("a/u_" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
