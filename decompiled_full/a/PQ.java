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

public class PQ extends PC<cp> {
   public static final PQ r;
   private static final long a = odd.oF(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map h;
   private static final Object[] i = new Object[7];
   private static final String[] k = new String[7];

   private PQ(long var1) {
      var1 = a ^ var1;
      String var10003 = a<"f">(9468, 4070400532787938079L ^ var1);
      CNr[] var10004 = new CNr[b<"s">(22359, 656856751730584942L ^ var1)];
      var10004[0] = new CNr(a<"f">(28267, 8194540988652226973L ^ var1), new lR(f9.g, null, false), true);
      var10004[1] = new CNr(a<"f">(14919, 7614207792817036706L ^ var1), new lR(f9.B, a<"f">(27661, 6967653255415466981L ^ var1), false), true);
      var10004[2] = new CNr(a<"f">(30048, 8442625983616062112L ^ var1), new lR(f9.q, null, false), true);
      var10004[3] = new CNr(a<"f">(16988, 8718500938644858291L ^ var1), new lR(f9.g, null, false), true);
      var10004[4] = new CNr(a<"f">(26981, 3972204847383744157L ^ var1), new lR(f9.q, null, false), true);
      var10004[5] = new CNr(a<"f">(27719, 5084906033361423271L ^ var1), new lR(f9.q, null, false), true);
      var10004[b<"s">(17273, 4815611331454794053L ^ var1)] = new CNr(a<"f">(29749, 7671143807315710918L ^ var1), new lR(f9.K, null, false), true);
      var10004[b<"s">(16419, 995378098167282204L ^ var1)] = new CNr(a<"f">(17898, 7260345604053836288L ^ var1), new lR(f9.q, null, false), true);
      var10004[b<"s">(7895, 1301016955766645999L ^ var1)] = new CNr(a<"f">(3627, 723108639852980672L ^ var1), new lR(f9.K, null, false), true);
      var10004[b<"s">(29497, 8915520662995650820L ^ var1)] = new CNr(a<"f">(7268, 467421824012581786L ^ var1), new lR(f9.q, null, false), true);
      var10004[b<"s">(25550, 1026358402524830196L ^ var1)] = new CNr(a<"f">(5624, 520124490390336025L ^ var1), new lR(f9.g, null, false), true);
      var10004[b<"s">(7631, 4359438048766240756L ^ var1)] = new CNr(
         a<"f">(25802, 1676531146159817511L ^ var1), new lR(f9.B, a<"f">(3104, 2761969983667170277L ^ var1), false), true
      );
      var10004[b<"s">(10900, 4177948222030811306L ^ var1)] = new CNr(a<"f">(7635, 934137657981565463L ^ var1), new lR(f9.q, null, false), true);
      var10004[b<"s">(14510, 7681102931170525852L ^ var1)] = new CNr(a<"f">(32494, 4005039239316248841L ^ var1), new lR(f9.U, null, false), true);
      List var4 = List.of(var10004);
      List var10005 = List.of(new Fn(a<"f">(8342, 1955060408560011111L ^ var1), List.of()));
      eg[] var10006 = new eg[b<"s">(10900, 4177948222030811306L ^ var1)];
      var10006[0] = new eg(a<"f">(13244, 6224585643551151186L ^ var1), a<"f">(32636, 2869586500720171147L ^ var1));
      var10006[1] = new eg(a<"f">(29692, 650448073164985370L ^ var1), a<"f">(32636, 2869586500720171147L ^ var1));
      var10006[2] = new eg(a<"f">(2011, 8349453329245364262L ^ var1), a<"f">(32636, 2869586500720171147L ^ var1));
      var10006[3] = new eg(a<"f">(13578, 11263686387356401L ^ var1), a<"f">(31974, 2866889141834423062L ^ var1));
      var10006[4] = new eg(a<"f">(9263, 4155343790404748243L ^ var1), a<"f">(22158, 4684912778817515874L ^ var1));
      var10006[5] = new eg(a<"f">(6126, 1729092846525378600L ^ var1), a<"f">(31974, 2866889141834423062L ^ var1));
      var10006[b<"s">(17273, 4815611331454794053L ^ var1)] = new eg(a<"f">(2306, 6391821993573347069L ^ var1), a<"f">(12758, 2377221177690510869L ^ var1));
      var10006[b<"s">(16419, 995378098167282204L ^ var1)] = new eg(a<"f">(20441, 1729427795413903395L ^ var1), a<"f">(10482, 5449596770681507635L ^ var1));
      var10006[b<"s">(7895, 1301016955766645999L ^ var1)] = new eg(a<"f">(15253, 6492486814197701729L ^ var1), a<"f">(12338, 3351276860590806983L ^ var1));
      var10006[b<"s">(29497, 8915520662995650820L ^ var1)] = new eg(a<"f">(6051, 3351011869790072913L ^ var1), a<"f">(10096, 3793885416776876185L ^ var1));
      var10006[b<"s">(25550, 1026358402524830196L ^ var1)] = new eg(a<"f">(5193, 1992970058340332427L ^ var1), a<"f">(5566, 1184738982225998407L ^ var1));
      var10006[b<"s">(7631, 4359438048766240756L ^ var1)] = new eg(a<"f">(7366, 6522578442934876962L ^ var1), a<"f">(26219, 8221975398108496265L ^ var1));
      super(new ma(var10003, var4, var10005, List.of(var10006)), cp.class);
   }

   @Override
   public List<_A<?>> s() {
      return List.of(SX.v, _Y.X);
   }

   public HQ U(cp var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.h;
            case 1:
               return var1.o;
            case 2:
               return var1.D;
            case 3:
               return var1.Q;
            case 4:
               return var1.L;
            case 5:
               return var1.t;
            case 6:
               return var1.H;
            case 7:
               return var1.O;
            case 8:
               return var1.f;
            case 9:
               return var1.Y;
            case 10:
               return var1.w;
            case 11:
               return var1.F;
            case 12:
               return var1.x;
            case 13:
               return var1.A;
            default:
               throw this.b(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public void A(cp param1, int param2, DA param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/PQ.a J
      // 03: ldc2_w 79096958061822
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 3442039105077080324
      // 0c: lload 4
      // 0e: invokedynamic S (JJ)[I bsm=a/PQ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: iload 2
      // 16: lookupswitch 41 1 0 18
      // 28: aload 1
      // 29: invokevirtual a/cp.w ()V
      // 2c: aload 6
      // 2e: ifnull 50
      // 31: goto 3f
      // 34: ldc2_w 3442011423236078988
      // 37: lload 4
      // 39: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/PQ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 0
      // 40: iload 2
      // 41: invokevirtual a/PQ.F (I)Ljava/lang/IndexOutOfBoundsException;
      // 44: athrow
      // 45: ldc2_w 3442011423236078988
      // 48: lload 4
      // 4a: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/PQ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: return
      // try (8 -> 14): 15 a/Pl
      // try (10 -> 23): 23 a/Pl
   }

   public Object V(cp var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.e;
            case 1:
               return var1.X;
            case 2:
               return var1.P;
            case 3:
               return var1.B;
            case 4:
               return var1.U;
            case 5:
               return var1.n;
            case 6:
               return var1.I;
            case 7:
               return var1.v;
            case 8:
               return var1.a;
            case 9:
               return var1.s;
            case 10:
               return var1.u;
            case 11:
               return var1.r;
            default:
               throw this.P(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   static {
      long var20 = a ^ 103641578273774L;
      long var22 = var20 ^ 127052628641995L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[39];
      int var16 = 0;
      String var15 = "ó/¢|\u008c\u0086\u0006'$±¹3î¹¼\u007fT3\u009b=Wb\u009dîâ ÒÁ;æw:\u0010 \u008b9\u001d³IÄ\u009eÁf\u0088ò\u0005³^L\u0018ó&Õ\u0005\u009bVy\u0001ý\u0004\u008bÊ\u0082¾ì\u0005J¼¡w¹Æ©\u008c\u0010Ý7èÏwÓ/H-á\u0080ç\u0096N\u0086\u0091\u0010ÜCE\u0007ÇÐ!ö\u008c@ÿ5\u0016\u000bG\u0090\u0010qÐlmW\rÐ/\u008e=Ðµ\u0098\u007f}J\u0010õ\u0012$hD\u0097°îñ¨\n®ÌY\u0007\u009a\u0010üm\u0012~Þ\u0016Y¥\u0018\u00ad\u0003uk\u00adö×\u0010alu@1.¥@\u0087ë³cÝ\u0004\bA\u0018&\u0098®ë*x$·µ+Y\u001eþ~ýz\u0087> d\u00ad#\u0092o\u0010\u0098R¢°À\u009f\u0007Û&\u009eV¡»gA0\u0010K\u0084iôºo\u001ch+\u0091Oî\u0002JÄæ &`\u00161¥ ûë\bP[\u008b \u0080j^½V\u0091 W,U\u0098]\u0002\u00051\u0012Íár\u0010ßé\u001e];ÓMå\u0088ÓUþj§\u0091/ \u00834YL\u008cRnØ\u009e¸Í\u001f:\u0082\u009a\u0087Ã÷bÈz¹ ç)è¾¦~â!j\u0010\u001c\u0003\u0010ÝÁÉ¬É\u0003Ü\u008b$\u0004¢ í(\u009awÛÌúÐ3u\u0084H\u0090\\)/\u0081´E³\f \u0017=sçÎQ\u00891²[\u008e\u0080YÞT*ìp9µ\u0010ï¦\u0092\u0015\u0011©Ám·¶:ûi\u0004{þ\u0010Òf\u001d\u009d\u0099Ñª\u0088\u0098ý\u001cºi\u0000\u007fÎ\u0010»È\u009eÜq½\u0083lô\u0080³>8.PM\u0010>¹ø\u001arL»\u009a7¤\u0000Jõrß\u0088\u0018ã\\\u0098\u0019\u009fÅr:\u0004ÔÓ\u0093\u0086Z\rOë¥\t\u0003_\u0005.\u0091\u0010 â9Ô\b]Ã.\u008cfR%©±®3 ãvÉ¶)»_ó\u0097)´®Î\u000b\u001dyùKvÌH`²½ÜÛËs^\u0019÷) ^\r§éÌw\u001eÎ+Ç\u0017¢Mý¹¸\u0095«Y\u0082\u000f\u00173*g´B À°sî(£FÓuÈéxF<O²úÜ¤\u0090_M\u0091ú\u0089µ\u001a\u0014\u009d¿ø×mõM\u0080¥\u0007\u0094Ë\u008cð¯÷ª\u00107÷Á«ÿ²\u0088\u0096*Ãts¸Çá¤\u0010ß?Þ0\u008bt\u001aGÞ\u008f/½ÒS\u009a®\u0010_ß\u009aua\u0012ûÝk^@\u0090Ò\u0080\u0095^\u0010=\u0093ä÷\u0084bHm\u008cÕ]\u0005âQHÎ\u0010¤\u0013èlyÞ}\u009fó²|I%\u0095Ù\u0098\u00105\u0095©\u0087\u0012_\u0088\u001bØÚãýä@\u0083Y i>\u0091F²Q6i\u000058¥½ µ¤µ9@¨\u0096\u007fIæÎªK\u0086\u0011Ê\u009f\u008f\u0018\u008dgÿ¨õõ\u008e^n\u0091\u009eÛ$úÒ\u0015s¯\u0081Ù\u0092Û$õ\u0018\u0099Tàé°\u00001\u0019Ibäw\u0001\u0004KÿÚÛÚ×\u0005`\u0088\u001c N\"\u008cr\u008cª÷ÒÈ£}\t\u0098|_ü9Òâ¹4¢\u0000¶ú8X\u0095. \u001cÖ\u0010sëZ\u0083ÁïÄ\\\u0014\u000f<qi²\u0096\u0001";
      int var17 = "ó/¢|\u008c\u0086\u0006'$±¹3î¹¼\u007fT3\u009b=Wb\u009dîâ ÒÁ;æw:\u0010 \u008b9\u001d³IÄ\u009eÁf\u0088ò\u0005³^L\u0018ó&Õ\u0005\u009bVy\u0001ý\u0004\u008bÊ\u0082¾ì\u0005J¼¡w¹Æ©\u008c\u0010Ý7èÏwÓ/H-á\u0080ç\u0096N\u0086\u0091\u0010ÜCE\u0007ÇÐ!ö\u008c@ÿ5\u0016\u000bG\u0090\u0010qÐlmW\rÐ/\u008e=Ðµ\u0098\u007f}J\u0010õ\u0012$hD\u0097°îñ¨\n®ÌY\u0007\u009a\u0010üm\u0012~Þ\u0016Y¥\u0018\u00ad\u0003uk\u00adö×\u0010alu@1.¥@\u0087ë³cÝ\u0004\bA\u0018&\u0098®ë*x$·µ+Y\u001eþ~ýz\u0087> d\u00ad#\u0092o\u0010\u0098R¢°À\u009f\u0007Û&\u009eV¡»gA0\u0010K\u0084iôºo\u001ch+\u0091Oî\u0002JÄæ &`\u00161¥ ûë\bP[\u008b \u0080j^½V\u0091 W,U\u0098]\u0002\u00051\u0012Íár\u0010ßé\u001e];ÓMå\u0088ÓUþj§\u0091/ \u00834YL\u008cRnØ\u009e¸Í\u001f:\u0082\u009a\u0087Ã÷bÈz¹ ç)è¾¦~â!j\u0010\u001c\u0003\u0010ÝÁÉ¬É\u0003Ü\u008b$\u0004¢ í(\u009awÛÌúÐ3u\u0084H\u0090\\)/\u0081´E³\f \u0017=sçÎQ\u00891²[\u008e\u0080YÞT*ìp9µ\u0010ï¦\u0092\u0015\u0011©Ám·¶:ûi\u0004{þ\u0010Òf\u001d\u009d\u0099Ñª\u0088\u0098ý\u001cºi\u0000\u007fÎ\u0010»È\u009eÜq½\u0083lô\u0080³>8.PM\u0010>¹ø\u001arL»\u009a7¤\u0000Jõrß\u0088\u0018ã\\\u0098\u0019\u009fÅr:\u0004ÔÓ\u0093\u0086Z\rOë¥\t\u0003_\u0005.\u0091\u0010 â9Ô\b]Ã.\u008cfR%©±®3 ãvÉ¶)»_ó\u0097)´®Î\u000b\u001dyùKvÌH`²½ÜÛËs^\u0019÷) ^\r§éÌw\u001eÎ+Ç\u0017¢Mý¹¸\u0095«Y\u0082\u000f\u00173*g´B À°sî(£FÓuÈéxF<O²úÜ¤\u0090_M\u0091ú\u0089µ\u001a\u0014\u009d¿ø×mõM\u0080¥\u0007\u0094Ë\u008cð¯÷ª\u00107÷Á«ÿ²\u0088\u0096*Ãts¸Çá¤\u0010ß?Þ0\u008bt\u001aGÞ\u008f/½ÒS\u009a®\u0010_ß\u009aua\u0012ûÝk^@\u0090Ò\u0080\u0095^\u0010=\u0093ä÷\u0084bHm\u008cÕ]\u0005âQHÎ\u0010¤\u0013èlyÞ}\u009fó²|I%\u0095Ù\u0098\u00105\u0095©\u0087\u0012_\u0088\u001bØÚãýä@\u0083Y i>\u0091F²Q6i\u000058¥½ µ¤µ9@¨\u0096\u007fIæÎªK\u0086\u0011Ê\u009f\u008f\u0018\u008dgÿ¨õõ\u008e^n\u0091\u009eÛ$úÒ\u0015s¯\u0081Ù\u0092Û$õ\u0018\u0099Tàé°\u00001\u0019Ibäw\u0001\u0004KÿÚÛÚ×\u0005`\u0088\u001c N\"\u008cr\u008cª÷ÒÈ£}\t\u0098|_ü9Òâ¹4¢\u0000¶ú8X\u0095. \u001cÖ\u0010sëZ\u0083ÁïÄ\\\u0014\u000f<qi²\u0096\u0001"
         .length();
      char var14 = ' ';
      int var26 = -1;

      label54:
      while (true) {
         String var27 = var15.substring(++var26, var26 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var27.getBytes("ISO-8859-1"));
            String var38 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var38;
                  if ((var26 += var14) >= var17) {
                     b = var18;
                     c = new ConcurrentHashMap();
                     h = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[9];
                     int var3 = 0;
                     String var4 = "\"\bª¸»ñ\u0098®ïû\u000bÕº>\u0089ò\u001b¾ß\u0086gç#\u001cWªî\t!wøôhà0'º\u008fU;\t#\u0094´¦TÍ¢µ³c½p)Ét";
                     int var5 = "\"\bª¸»ñ\u0098®ïû\u000bÕº>\u0089ò\u001b¾ß\u0086gç#\u001cWªî\t!wøôhà0'º\u008fU;\t#\u0094´¦TÍ¢µ³c½p)Ét".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var30 = var6;
                        var10001 = var3++;
                        long var42 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var45 = -1;

                        while (true) {
                           long var8 = var42;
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
                           long var47 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var45) {
                              case 0:
                                 var30[var10001] = var47;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new ConcurrentHashMap();
                                    r = new PQ(var22);
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "{zÀO\u001cxð\n¤aA\u00017\u008f{\u0097";
                                 var5 = "{zÀO\u001cxð\n¤aA\u00017\u008f{\u0097".length();
                                 var2 = 0;
                           }

                           byte var36 = var2;
                           var2 += 8;
                           var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                           var30 = var6;
                           var10001 = var3++;
                           var42 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var45 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var26);
                  break;
               default:
                  var18[var16++] = var38;
                  if ((var26 += var14) < var17) {
                     var14 = var15.charAt(var26);
                     continue label54;
                  }

                  var15 = "¥\u0012\u0099À\u0001þ2bóñ\u0080Û:>õOµ\u001b\u0080>\u0001í\u0084Ms;½Ûé|¥¯ L-ÑÎ\u0084Ò\u008b/\u001e¥÷3»»XMÇ4×Q/åÉ/\u0084å\u0005>\u0002Ü*v";
                  var17 = "¥\u0012\u0099À\u0001þ2bóñ\u0080Û:>õOµ\u001b\u0080>\u0001í\u0084Ms;½Ûé|¥¯ L-ÑÎ\u0084Ò\u008b/\u001e¥÷3»»XMÇ4×Q/åÉ/\u0084å\u0005>\u0002Ü*v"
                     .length();
                  var14 = ' ';
                  var26 = -1;
            }

            var27 = var15.substring(++var26, var26 + var14);
            var10001 = 0;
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 21701;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])e.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/PQ", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = c.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/PQ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2335;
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
      Object[] var9 = (Object[])h.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            h.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/PQ", var15);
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
         throw new RuntimeException("a/PQ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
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
         case 0 -> 3;
         case 1 -> 25;
         case 2 -> 9;
         case 3 -> 8;
         case 4 -> 2;
         case 5 -> 0;
         case 6 -> 57;
         case 7 -> 18;
         case 8 -> 15;
         case 9 -> 45;
         case 10 -> 38;
         case 11 -> 40;
         case 12 -> 36;
         case 13 -> 6;
         case 14 -> 31;
         case 15 -> 16;
         case 16 -> 63;
         case 17 -> 54;
         case 18 -> 62;
         case 19 -> 23;
         case 20 -> 26;
         case 21 -> 50;
         case 22 -> 48;
         case 23 -> 34;
         case 24 -> 51;
         case 25 -> 13;
         case 26 -> 44;
         case 27 -> 53;
         case 28 -> 4;
         case 29 -> 32;
         case 30 -> 35;
         case 31 -> 29;
         case 32 -> 49;
         case 33 -> 61;
         case 34 -> 55;
         case 35 -> 24;
         case 36 -> 33;
         case 37 -> 19;
         case 38 -> 46;
         case 39 -> 21;
         case 40 -> 60;
         case 41 -> 10;
         case 42 -> 39;
         case 43 -> 20;
         case 44 -> 14;
         case 45 -> 43;
         case 46 -> 58;
         case 47 -> 30;
         case 48 -> 37;
         case 49 -> 17;
         case 50 -> 22;
         case 51 -> 47;
         case 52 -> 1;
         case 53 -> 59;
         case 54 -> 41;
         case 55 -> 52;
         case 56 -> 7;
         case 57 -> 11;
         case 58 -> 12;
         case 59 -> 28;
         case 60 -> 42;
         case 61 -> 27;
         case 62 -> 5;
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
      i[0] = "b\u0014\u0018(";
      i[1] = "bY\u007fa";
      i[2] = "R)V\u0019\u0017";
      i[3] = "lY";
      i[4] = "$vdALz/yu\u000e-t$rqT";
      i[5] = ">,\u001bx`\\7|\u001c\u0017l:*j\u0006xyJ>r\u0003\u0017~G.x\u0005gj_+\u0017";
      i[6] = "S,;3n1\u0014! -\tsjw0}l=\u0011q-.y\r";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, PQ.class.getClassLoader());
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            i[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(301822695223832L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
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
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(301822695223832L, 0L);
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
            var23 = f(301822695223832L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'x' && var8 != 240 && var8 != 227 && var8 != 198) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 254) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'S') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'x') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 240) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 227) {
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
         throw new RuntimeException("a/PQ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
