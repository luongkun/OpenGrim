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

public class XC extends PC<iW> {
   public static final XC E;
   private static final long a = odd.KK(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[34];
   private static final String[] g = new String[34];

   private XC(char var1, int var2, int var3) {
      long var4 = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      super(
         new ma(
            a<"s">(21925, 336502957489728874L ^ var4),
            List.of(
               new CNr(a<"s">(19412, 4375969360735449856L ^ var4), new lR(b<"K">(-4277001266641841411L, var4), null, false), true),
               new CNr(a<"s">(11506, 3590032247790851131L ^ var4), new lR(b<"K">(-4276710984227655647L, var4), null, false), true),
               new CNr(
                  a<"s">(6558, 152968869371044168L ^ var4),
                  new lR(b<"K">(-4277213013116262520L, var4), a<"s">(22490, 8632523414117527320L ^ var4), false),
                  false
               ),
               new CNr(a<"s">(20176, 4472968484477285904L ^ var4), new lR(b<"K">(-4277024897782205636L, var4), null, false), true),
               new CNr(a<"s">(22313, 5692093475318738940L ^ var4), new lR(b<"K">(-4277001266641841411L, var4), null, false), true),
               new CNr(a<"s">(6270, 4727916822831521974L ^ var4), new lR(b<"K">(-4277001266641841411L, var4), null, false), true),
               new CNr(a<"s">(21851, 4836292931515166096L ^ var4), new lR(b<"K">(-4277911575823628279L, var4), null, false), true),
               new CNr(a<"s">(3103, 9094309335262754014L ^ var4), new lR(b<"K">(-4277024897782205636L, var4), null, false), true),
               new CNr(a<"s">(25084, 6110365972742281515L ^ var4), new lR(b<"K">(-4276710984227655647L, var4), null, false), true),
               new CNr(a<"s">(8759, 170204471221345012L ^ var4), new lR(b<"K">(-4277024897782205636L, var4), null, false), true)
            ),
            List.of(
               new Fn(a<"s">(15258, 5843766642426331984L ^ var4), List.of()),
               new Fn(a<"s">(8580, 926787005605108042L ^ var4), List.of()),
               new Fn(a<"s">(192, 1895341992799041541L ^ var4), List.of(new lR(b<"K">(-4277001266641841411L, var4), null, false))),
               new Fn(a<"s">(31512, 6545093883666531292L ^ var4), List.of(new lR(b<"K">(-4277001266641841411L, var4), null, false))),
               new Fn(a<"s">(5896, 1790019135600848837L ^ var4), List.of(new lR(b<"K">(-4277911575823628279L, var4), null, false))),
               new Fn(
                  a<"s">(24969, 8801863914202110286L ^ var4),
                  List.of(new lR(b<"K">(-4275475457602279123L, var4), a<"s">(32320, 3248556789674968723L ^ var4), false))
               )
            ),
            List.of(
               new eg(a<"s">(12729, 5841089312025725301L ^ var4), a<"s">(32695, 5370961800588822385L ^ var4)),
               new eg(a<"s">(16305, 5318383866898401123L ^ var4), a<"s">(32695, 5370961800588822385L ^ var4))
            )
         ),
         iW.class
      );
   }

   @Override
   public List<_A<?>> s() {
      long var1 = a ^ 89721651435016L;
      return List.of(b<"K">(8393941986532963762L, var1), b<"K">(8393870859319463949L, var1));
   }

   public HQ y(iW var1, int var2) {
      long var3 = a ^ 133450148972028L;

      try {
         switch (var2) {
            case 0:
               return var1.y;
            case 1:
               return var1.W;
            case 2:
               return var1.N;
            case 3:
               return var1.d;
            case 4:
               return var1.q;
            case 5:
               return var1.P;
            case 6:
               return var1.i;
            case 7:
               return var1.E;
            case 8:
               return var1.D;
            case 9:
               return var1.Q;
            default:
               throw b<"ú">(this, var2, 7460448721037296347L, var3);
         }
      } catch (Pl var5) {
         throw b<"Î">(var5, 7460732909363904805L, var3);
      }
   }

   public void G(iW param1, int param2, DA param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/XC.a J
      // 003: ldc2_w 57144699884644
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 92978225088659
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 55963310584270
      // 016: lxor
      // 017: lstore 8
      // 019: dup2
      // 01a: ldc2_w 2386520184637
      // 01d: lxor
      // 01e: lstore 10
      // 020: dup2
      // 021: ldc2_w 78696382788255
      // 024: lxor
      // 025: lstore 12
      // 027: dup2
      // 028: ldc2_w 7260922924228
      // 02b: lxor
      // 02c: lstore 14
      // 02e: dup2
      // 02f: ldc2_w 92657087268345
      // 032: lxor
      // 033: lstore 16
      // 035: pop2
      // 036: ldc2_w 8507936493752008450
      // 039: lload 4
      // 03b: invokedynamic Î (JJ)[La/AY; bsm=a/XC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: astore 18
      // 042: iload 2
      // 043: tableswitch 333 0 5 37 75 100 158 218 275
      // 068: aload 1
      // 069: lload 14
      // 06b: bipush 1
      // 06c: anewarray 230
      // 06f: dup_x2
      // 070: dup_x2
      // 071: pop
      // 072: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 075: bipush 0
      // 076: swap
      // 077: aastore
      // 078: invokevirtual a/iW.y ([Ljava/lang/Object;)V
      // 07b: aload 18
      // 07d: ifnonnull 1a8
      // 080: goto 08e
      // 083: ldc2_w 8507743534458327229
      // 086: lload 4
      // 088: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/XC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: aload 1
      // 08f: lload 12
      // 091: invokevirtual a/iW.o (J)V
      // 094: aload 18
      // 096: ifnonnull 1a8
      // 099: goto 0a7
      // 09c: ldc2_w 8507743534458327229
      // 09f: lload 4
      // 0a1: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/XC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: athrow
      // 0a7: aload 1
      // 0a8: aload 3
      // 0a9: bipush 0
      // 0aa: ldc2_w 8507338564393097958
      // 0ad: lload 4
      // 0af: invokedynamic ú (Ljava/lang/Object;IJJ)I bsm=a/XC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: lload 8
      // 0b6: bipush 2
      // 0b7: anewarray 230
      // 0ba: dup_x2
      // 0bb: dup_x2
      // 0bc: pop
      // 0bd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c0: bipush 1
      // 0c1: swap
      // 0c2: aastore
      // 0c3: dup_x1
      // 0c4: swap
      // 0c5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c8: bipush 0
      // 0c9: swap
      // 0ca: aastore
      // 0cb: invokevirtual a/iW.W ([Ljava/lang/Object;)V
      // 0ce: aload 18
      // 0d0: ifnonnull 1a8
      // 0d3: goto 0e1
      // 0d6: ldc2_w 8507743534458327229
      // 0d9: lload 4
      // 0db: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/XC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: athrow
      // 0e1: aload 1
      // 0e2: aload 3
      // 0e3: bipush 0
      // 0e4: ldc2_w 8507338564393097958
      // 0e7: lload 4
      // 0e9: invokedynamic ú (Ljava/lang/Object;IJJ)I bsm=a/XC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: lload 10
      // 0f0: dup2_x1
      // 0f1: pop2
      // 0f2: bipush 2
      // 0f3: anewarray 230
      // 0f6: dup_x1
      // 0f7: swap
      // 0f8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0fb: bipush 1
      // 0fc: swap
      // 0fd: aastore
      // 0fe: dup_x2
      // 0ff: dup_x2
      // 100: pop
      // 101: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 104: bipush 0
      // 105: swap
      // 106: aastore
      // 107: invokevirtual a/iW.s ([Ljava/lang/Object;)V
      // 10a: aload 18
      // 10c: ifnonnull 1a8
      // 10f: goto 11d
      // 112: ldc2_w 8507743534458327229
      // 115: lload 4
      // 117: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/XC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: athrow
      // 11d: aload 1
      // 11e: aload 3
      // 11f: bipush 0
      // 120: ldc2_w 8510760388968047876
      // 123: lload 4
      // 125: invokedynamic ú (Ljava/lang/Object;IJJ)Ljava/lang/CharSequence; bsm=a/XC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: lload 6
      // 12c: dup2_x1
      // 12d: pop2
      // 12e: bipush 2
      // 12f: anewarray 230
      // 132: dup_x1
      // 133: swap
      // 134: bipush 1
      // 135: swap
      // 136: aastore
      // 137: dup_x2
      // 138: dup_x2
      // 139: pop
      // 13a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13d: bipush 0
      // 13e: swap
      // 13f: aastore
      // 140: invokevirtual a/iW.P ([Ljava/lang/Object;)V
      // 143: aload 18
      // 145: ifnonnull 1a8
      // 148: goto 156
      // 14b: ldc2_w 8507743534458327229
      // 14e: lload 4
      // 150: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/XC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: athrow
      // 156: aload 1
      // 157: aload 3
      // 158: bipush 0
      // 159: ldc2_w 8508400984712174060
      // 15c: lload 4
      // 15e: invokedynamic ú (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=a/XC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: checkcast a/KU
      // 166: lload 16
      // 168: bipush 2
      // 169: anewarray 230
      // 16c: dup_x2
      // 16d: dup_x2
      // 16e: pop
      // 16f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 172: bipush 1
      // 173: swap
      // 174: aastore
      // 175: dup_x1
      // 176: swap
      // 177: bipush 0
      // 178: swap
      // 179: aastore
      // 17a: invokevirtual a/iW.G ([Ljava/lang/Object;)V
      // 17d: aload 18
      // 17f: ifnonnull 1a8
      // 182: goto 190
      // 185: ldc2_w 8507743534458327229
      // 188: lload 4
      // 18a: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/XC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: athrow
      // 190: aload 0
      // 191: iload 2
      // 192: ldc2_w 8508168522943305207
      // 195: lload 4
      // 197: invokedynamic ú (Ljava/lang/Object;IJJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/XC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: athrow
      // 19d: ldc2_w 8507743534458327229
      // 1a0: lload 4
      // 1a2: invokedynamic Î (Ljava/lang/Object;JJ)La/Pl; bsm=a/XC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: athrow
      // 1a8: return
      // try (34 -> 50): 51 a/Pl
      // try (36 -> 60): 61 a/Pl
      // try (55 -> 90): 91 a/Pl
      // try (65 -> 122): 123 a/Pl
      // try (95 -> 153): 154 a/Pl
      // try (127 -> 183): 184 a/Pl
      // try (158 -> 194): 194 a/Pl
   }

   public Object T(iW var1, int var2) {
      long var3 = a ^ 71909845092699L;

      try {
         switch (var2) {
            case 0:
               return var1.G;
            case 1:
               return var1.R;
            default:
               throw b<"ú">(this, var2, 3111108004445210017L, var3);
         }
      } catch (Pl var5) {
         throw b<"Î">(var5, 3111672010087828866L, var3);
      }
   }

   static {
      long var9 = a ^ 46179606654837L;
      long var10001 = var9 ^ 36369016237015L;
      int var11 = (int)((var9 ^ 36369016237015L) >>> 48);
      int var12 = (int)((var9 ^ 36369016237015L) << 16 >>> 32);
      int var13 = (int)(var10001 << 48 >>> 48);
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[22];
      int var5 = 0;
      String var4 = "'à\u008e\u0098ä\u0091ª\u001b\u0015\u001f\u0083\u001e\u008bÊêf\u0093\u0088\u009d\u0017¢k2\u00805:2\u0083z\u008dó> EAÕÒÔ\u001b\u001a\u0012+#O¾2JÍ\u0013`þHûÅuóÔ=â¥És]z\u009a \"uq;ãiÑE¹\u0082\u00134Å/\u0088lä¾\u0089Ô\u008e\u000em\u0087\u001a»Ú\u0087Bªû\u0006 \u0086²QÏ\u0017a Oê]Ãóª.©ÎCçVçw\u001ak\u001e\u008eï«\u0091°\u009c\u009dø\u0010\u009fB@\u001dû\u0004e¹cÈ\u0006ÌXËú\u0018 Ìü¦\u0001\u0011\u00003·_'ì\u0017]\u001b_á\u0012N\u008eûy\u0013\r\u000e\u0015\u0006h\u0012 ¾ÿ« àc[Amåí¤9x\u0002RE]iØ\u0081O\u009a]Ò1Óy\u0012\u0017³©~CZ\u0001\u0018\u0000à+\u0006Îq³Ó\u0004\u001aý\u008dÞ\u0006ã\u0084\u0016ÊxRå;t¹(ý·Á:\u009eÌöP\u0011OY\u0094Õ\u00002$&ù¡òDÝÒ\u0081Îµq\u0010B²%TüÝ\u0088\u000f\u0010|\u0017Ø ®ÊÏ½NX4t¢^õKÉ\u0086ÐÓØ\u0014v{8¬\u001e')l\u009aUÜ¾\u0005\u0099\u0018ª\u0095 ºâÓÿ\u007fk  °g¢pq\u0012=áJ\u001fr÷,\u0010\u007f\u0007\u0080lý4¹Ú\u0093pfFÉ\u0097\u0010\u0086\u0010&Á\u0006W\u0019òÐSç\u008d*\r\u009fÆs(\u0010\u0092\u0096;ïëÜ\u0093Æq\u0001\u0001êh¯D6\u0010\u0095?Ö\u0014\u009bjÄ\u0092<¼¬¼>;~v\u0010OúÒ<\u001cÐZmª\u0098\u0018Ìi\u001eéÀ\u0018\u0092kÈµèl¯\u001cC°0Ö&Y\u0013ñ\u001b\u000f\u001f·kÉÊK\u0010/)ÞÄ<u\u0086\u0099þÉ\u0092WÑÞé¥\u0018¾Fbkà^ê9\u007fdÈZC\u009eô©\u0016Á*8;oÝÀ\u0010û)ìFìPèM£ç?-\b£;l";
      int var6 = "'à\u008e\u0098ä\u0091ª\u001b\u0015\u001f\u0083\u001e\u008bÊêf\u0093\u0088\u009d\u0017¢k2\u00805:2\u0083z\u008dó> EAÕÒÔ\u001b\u001a\u0012+#O¾2JÍ\u0013`þHûÅuóÔ=â¥És]z\u009a \"uq;ãiÑE¹\u0082\u00134Å/\u0088lä¾\u0089Ô\u008e\u000em\u0087\u001a»Ú\u0087Bªû\u0006 \u0086²QÏ\u0017a Oê]Ãóª.©ÎCçVçw\u001ak\u001e\u008eï«\u0091°\u009c\u009dø\u0010\u009fB@\u001dû\u0004e¹cÈ\u0006ÌXËú\u0018 Ìü¦\u0001\u0011\u00003·_'ì\u0017]\u001b_á\u0012N\u008eûy\u0013\r\u000e\u0015\u0006h\u0012 ¾ÿ« àc[Amåí¤9x\u0002RE]iØ\u0081O\u009a]Ò1Óy\u0012\u0017³©~CZ\u0001\u0018\u0000à+\u0006Îq³Ó\u0004\u001aý\u008dÞ\u0006ã\u0084\u0016ÊxRå;t¹(ý·Á:\u009eÌöP\u0011OY\u0094Õ\u00002$&ù¡òDÝÒ\u0081Îµq\u0010B²%TüÝ\u0088\u000f\u0010|\u0017Ø ®ÊÏ½NX4t¢^õKÉ\u0086ÐÓØ\u0014v{8¬\u001e')l\u009aUÜ¾\u0005\u0099\u0018ª\u0095 ºâÓÿ\u007fk  °g¢pq\u0012=áJ\u001fr÷,\u0010\u007f\u0007\u0080lý4¹Ú\u0093pfFÉ\u0097\u0010\u0086\u0010&Á\u0006W\u0019òÐSç\u008d*\r\u009fÆs(\u0010\u0092\u0096;ïëÜ\u0093Æq\u0001\u0001êh¯D6\u0010\u0095?Ö\u0014\u009bjÄ\u0092<¼¬¼>;~v\u0010OúÒ<\u001cÐZmª\u0098\u0018Ìi\u001eéÀ\u0018\u0092kÈµèl¯\u001cC°0Ö&Y\u0013ñ\u001b\u000f\u001f·kÉÊK\u0010/)ÞÄ<u\u0086\u0099þÉ\u0092WÑÞé¥\u0018¾Fbkà^ê9\u007fdÈZC\u009eô©\u0016Á*8;oÝÀ\u0010û)ìFìPèM£ç?-\b£;l"
         .length();
      char var3 = ' ';
      int var15 = -1;

      label27:
      while (true) {
         String var16 = var4.substring(++var15, var15 + var3);
         byte var18 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var16.getBytes("ISO-8859-1"));
            String var23 = a(var8).intern();
            switch (var18) {
               case 0:
                  var7[var5++] = var23;
                  if ((var15 += var3) >= var6) {
                     b = var7;
                     c = new ConcurrentHashMap();
                     E = new XC((char)var11, var12, var13);
                     return;
                  }

                  var3 = var4.charAt(var15);
                  break;
               default:
                  var7[var5++] = var23;
                  if ((var15 += var3) < var6) {
                     var3 = var4.charAt(var15);
                     continue label27;
                  }

                  var4 = "\u0089âPÞ/\u0006ß4\u0001»ùÕL-r(\u0010ÑûÎ\u0017W\u000eÿà¡r ß\u0093\u0018{í";
                  var6 = "\u0089âPÞ/\u0006ß4\u0001»ùÕL-r(\u0010ÑûÎ\u0017W\u000eÿà¡r ß\u0093\u0018{í".length();
                  var3 = 16;
                  var15 = -1;
            }

            var16 = var4.substring(++var15, var15 + var3);
            var18 = 0;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 15461;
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
         throw new RuntimeException("a/XC", var11);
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
         throw new RuntimeException("a/XC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 48;
         case 1 -> 17;
         case 2 -> 11;
         case 3 -> 18;
         case 4 -> 29;
         case 5 -> 34;
         case 6 -> 46;
         case 7 -> 12;
         case 8 -> 15;
         case 9 -> 36;
         case 10 -> 55;
         case 11 -> 40;
         case 12 -> 53;
         case 13 -> 59;
         case 14 -> 4;
         case 15 -> 43;
         case 16 -> 28;
         case 17 -> 3;
         case 18 -> 16;
         case 19 -> 42;
         case 20 -> 9;
         case 21 -> 14;
         case 22 -> 61;
         case 23 -> 50;
         case 24 -> 63;
         case 25 -> 2;
         case 26 -> 57;
         case 27 -> 58;
         case 28 -> 19;
         case 29 -> 27;
         case 30 -> 56;
         case 31 -> 39;
         case 32 -> 8;
         case 33 -> 54;
         case 34 -> 0;
         case 35 -> 51;
         case 36 -> 26;
         case 37 -> 7;
         case 38 -> 21;
         case 39 -> 38;
         case 40 -> 13;
         case 41 -> 62;
         case 42 -> 31;
         case 43 -> 1;
         case 44 -> 60;
         case 45 -> 45;
         case 46 -> 44;
         case 47 -> 24;
         case 48 -> 32;
         case 49 -> 33;
         case 50 -> 49;
         case 51 -> 22;
         case 52 -> 23;
         case 53 -> 41;
         case 54 -> 20;
         case 55 -> 10;
         case 56 -> 6;
         case 57 -> 35;
         case 58 -> 30;
         case 59 -> 5;
         case 60 -> 52;
         case 61 -> 37;
         case 62 -> 25;
         default -> 47;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      f[0] = "|Omk";
      f[1] = "`\u001cMh";
      f[2] = "v\u000f\u0005#";
      f[3] = int.class;
      g[3] = "java/lang/Integer";
      f[4] = "o0A(";
      f[5] = void.class;
      g[5] = "java/lang/Void";
      f[6] = "h_M.";
      f[7] = "FXP\u000b%\u0010MWADD\u001eF\\E\u001e";
      f[8] = "q\u0018Iw";
      f[9] = "u\u0012\u0004\"V\u0006~\u001d\u0015m1\u0004{\u0016\n\f\r\u001eP\u00150,\r\u0004{\u00007;\u001b\u000fo\u0007\u001b,\u0016";
      f[10] = "Y\u001bXU";
      f[11] = "|\\W\u001eGr\u001c";
      f[12] = "hZF1&^cUW~KZcIc5yGgUS5";
      f[13] = "\u001dF\u0018v";
      f[14] = "l\u001aN)";
      f[15] = "\u0018U\b\u001cK2\u0007\b\u0005u-\u0002\u0018U\b\u001cK2\u0007\b\u0005";
      f[16] = "\u0013/9-\bm\fr4DJ]\u0013/9-\bm\fr4";
      f[17] = "J!\u0018\u0004b\u0017\u000e>\u001bV^\u000ep`G\u00144\u0016\u001d&\u0015\u0004%gJg\u0001\u0005/\n\f5\u0011\u0014^";
      f[18] = "\u0007U`\u000f\u000f7\u0013\u001e;}pPL\f(AS4\u001f\u00163\u001a?jH\u0014;\fR,\u001a\u0004*}\u0005+\u0017\u0004m\rA4\u0014VQF[1\u0012\u001f.DTaMo";
      f[19] = "\u0007eX6\tQ\u0013.\u0003DS6Ob\u0012.H[\t0\u0002?9\b\rb\u0011+V[MoRD";
      f[20] = "w]\u0015\u0019n/,\u0007\u0010\u0018\u0010 F\u0006\u0006\u0019i3$]\\\u001ch";
      f[21] = ")i\u0000I^X+'[Zo\\@<\u0001\u0006\u001d\u0017>>O]\u000e";
      f[22] = ":9\b__I.rS-3.q`@\u0011\u0003J\"z[Jo\u0014uxS\\\u0002R'hB-RE#~]H\u0003O\"g9";
      f[23] = ":enG\u0010k..55I\fvc&S\u001dn.3aJ 2t&9\bBj$a 5";
      f[24] = "f|9*\u0002\u0007(=8of\u0010Yr;k\f\u0003\"\"my\u001az";
      f[25] = "T=\u0007\t\u00196K`\n`I\u0006T=\u0007\t\u00196K`\n";
      f[26] = "3X\u000e\u001bKO'\u0013Ui\n(x\u0001FU\u0017L+\u001b]\u000e{\u0012|\u0019U\u0018\u0016T.\tDiGM1\u0013QTFJ-S?";
      f[27] = "$=IOsW;`D&'g$=IOsW;`D";
      f[28] = "\u0015\u0002 eO\u0017\n_-\f7'\u0015\u0002 eO\u0017\n_-";
      f[29] = "9q\u001fh\f?-:D\u001arXqvUpM57$Ea<f3vVuS5s{\u0015\u001a";
      f[30] = "B\u0011e2\u0018=\u0006\u000ef`$\u0010xP:\"N<\u0015\u0016h2_ME\u0001l$@(\u0014\u000bm=$";
      f[31] = "e.\u000e\u0010\u0000\nqeUbhm-)D\bA\u0000k{T\u00190So)G\r_\u0000/$\u0004b";
      f[32] = "e U)J\u0010!?V{v$_a\n9\u001c\u00112'X)\r`o+\u0007rL\u0002><\u0007'v";
      f[33] = "IoE}\u0007PV2H\u0014v`IoE}\u0007PV2H";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, XC.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(542660083042305L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(542660083042305L, 0L);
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
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(542660083042305L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 226 && var8 != 181 && var8 != 'K' && var8 != 208) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 250) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 206) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 226) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 181) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'K') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/XC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
