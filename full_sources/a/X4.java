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

public class X4 extends PC<CPY> {
   public static final X4 v;
   private static final long a = odd.MK(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[31];
   private static final String[] g = new String[31];

   private X4(char var1, int var2, char var3) {
      long var4 = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      super(
         new ma(
            a<"l">(4652, 5779229177917121776L ^ var4),
            List.of(
               new CNr(a<"l">(17267, 4645773772674397628L ^ var4), new lR(b<"Þ">(-1849896652196748557L, var4), null, false), true),
               new CNr(
                  a<"l">(29190, 4299387407848522950L ^ var4),
                  new lR(b<"Þ">(-1850120418705640096L, var4), a<"l">(14488, 3916369180568686173L ^ var4), false),
                  false
               ),
               new CNr(a<"l">(12725, 8707071933097019242L ^ var4), new lR(b<"Þ">(-1849896652196748557L, var4), null, false), true),
               new CNr(a<"l">(16240, 2617284974311377337L ^ var4), new lR(b<"Þ">(-1849309804982503942L, var4), null, false), true),
               new CNr(a<"l">(9832, 957932813701910707L ^ var4), new lR(b<"Þ">(-1849896652196748557L, var4), null, false), true),
               new CNr(a<"l">(272, 6361690366273796062L ^ var4), new lR(b<"Þ">(-1849309804982503942L, var4), null, false), true),
               new CNr(
                  a<"l">(29929, 6808417743396028974L ^ var4),
                  new lR(b<"Þ">(-1850120418705640096L, var4), a<"l">(18081, 1241529245088051305L ^ var4), false),
                  false
               ),
               new CNr(a<"l">(23714, 1000914154100386406L ^ var4), new lR(b<"Þ">(-1849954940177966360L, var4), null, false), true)
            ),
            List.of(
               new Fn(a<"l">(20792, 4325013086428325883L ^ var4), List.of()),
               new Fn(a<"l">(21542, 7504595890408547044L ^ var4), List.of(new lR(b<"Þ">(-1849896652196748557L, var4), null, false))),
               new Fn(a<"l">(25216, 3396470348871291980L ^ var4), List.of(new lR(b<"Þ">(-1849309804982503942L, var4), null, false))),
               new Fn(a<"l">(6839, 168466397952617578L ^ var4), List.of(new lR(b<"Þ">(-1849896652196748557L, var4), null, false))),
               new Fn(a<"l">(16073, 6209808680117667844L ^ var4), List.of(new lR(b<"Þ">(-1849896652196748557L, var4), null, false))),
               new Fn(a<"l">(24570, 7979101284123175227L ^ var4), List.of(new lR(b<"Þ">(-1849896652196748557L, var4), null, false)))
            ),
            List.of(
               new eg(a<"l">(2019, 1932476216186417449L ^ var4), a<"l">(10259, 222310872350138072L ^ var4)),
               new eg(a<"l">(6616, 9027593392503435014L ^ var4), a<"l">(6598, 883069467243884288L ^ var4))
            )
         ),
         CPY.class
      );
   }

   @Override
   public List<_A<?>> s() {
      long var1 = a ^ 16208765562294L;
      return List.of(b<"Þ">(8394502454810399847L, var1), b<"Þ">(8393675561238870843L, var1));
   }

   public HQ y(CPY var1, int var2) {
      long var3 = a ^ 24457326259708L;

      try {
         switch (var2) {
            case 0:
               return var1.p;
            case 1:
               return var1.V;
            case 2:
               return var1.J;
            case 3:
               return var1.t;
            case 4:
               return var1.k;
            case 5:
               return var1.j;
            case 6:
               return var1.f;
            case 7:
               return var1.T;
            default:
               throw b<"Ô">(this, var2, -5460991220758915928L, var3);
         }
      } catch (Pl var5) {
         throw b<"b">(var5, -5461639349736373545L, var3);
      }
   }

   public void x(CPY param1, int param2, DA param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/X4.a J
      // 003: ldc2_w 42873959030186
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 378632050068
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 105250028070608
      // 016: lxor
      // 017: lstore 8
      // 019: dup2
      // 01a: ldc2_w 106244500875963
      // 01d: lxor
      // 01e: lstore 10
      // 020: dup2
      // 021: ldc2_w 77287013603874
      // 024: lxor
      // 025: lstore 12
      // 027: dup2
      // 028: ldc2_w 29261352383402
      // 02b: lxor
      // 02c: lstore 14
      // 02e: dup2
      // 02f: ldc2_w 135432334465405
      // 032: lxor
      // 033: lstore 16
      // 035: pop2
      // 036: ldc2_w -4296195429425046740
      // 039: lload 4
      // 03b: invokedynamic b (JJ)[La/AY; bsm=a/X4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: astore 18
      // 042: iload 2
      // 043: tableswitch 364 0 5 37 75 133 188 248 306
      // 068: aload 1
      // 069: lload 14
      // 06b: bipush 1
      // 06c: anewarray 217
      // 06f: dup_x2
      // 070: dup_x2
      // 071: pop
      // 072: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 075: bipush 0
      // 076: swap
      // 077: aastore
      // 078: invokevirtual a/CPY.c ([Ljava/lang/Object;)V
      // 07b: aload 18
      // 07d: ifnonnull 1c7
      // 080: goto 08e
      // 083: ldc2_w -4295753227794877823
      // 086: lload 4
      // 088: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/X4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: aload 1
      // 08f: aload 3
      // 090: bipush 0
      // 091: ldc2_w -4296414566418831141
      // 094: lload 4
      // 096: invokedynamic Ô (Ljava/lang/Object;IJJ)I bsm=a/X4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: lload 12
      // 09d: bipush 2
      // 09e: anewarray 217
      // 0a1: dup_x2
      // 0a2: dup_x2
      // 0a3: pop
      // 0a4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a7: bipush 1
      // 0a8: swap
      // 0a9: aastore
      // 0aa: dup_x1
      // 0ab: swap
      // 0ac: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0af: bipush 0
      // 0b0: swap
      // 0b1: aastore
      // 0b2: invokevirtual a/CPY.m ([Ljava/lang/Object;)V
      // 0b5: aload 18
      // 0b7: ifnonnull 1c7
      // 0ba: goto 0c8
      // 0bd: ldc2_w -4295753227794877823
      // 0c0: lload 4
      // 0c2: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/X4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: aload 1
      // 0c9: aload 3
      // 0ca: bipush 0
      // 0cb: ldc2_w -4295620856210789092
      // 0ce: lload 4
      // 0d0: invokedynamic Ô (Ljava/lang/Object;IJJ)Ljava/lang/CharSequence; bsm=a/X4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: lload 6
      // 0d7: bipush 2
      // 0d8: anewarray 217
      // 0db: dup_x2
      // 0dc: dup_x2
      // 0dd: pop
      // 0de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e1: bipush 1
      // 0e2: swap
      // 0e3: aastore
      // 0e4: dup_x1
      // 0e5: swap
      // 0e6: bipush 0
      // 0e7: swap
      // 0e8: aastore
      // 0e9: invokevirtual a/CPY.X ([Ljava/lang/Object;)V
      // 0ec: aload 18
      // 0ee: ifnonnull 1c7
      // 0f1: goto 0ff
      // 0f4: ldc2_w -4295753227794877823
      // 0f7: lload 4
      // 0f9: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/X4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: aload 1
      // 100: aload 3
      // 101: bipush 0
      // 102: ldc2_w -4296414566418831141
      // 105: lload 4
      // 107: invokedynamic Ô (Ljava/lang/Object;IJJ)I bsm=a/X4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: lload 8
      // 10e: dup2_x1
      // 10f: pop2
      // 110: bipush 2
      // 111: anewarray 217
      // 114: dup_x1
      // 115: swap
      // 116: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 119: bipush 1
      // 11a: swap
      // 11b: aastore
      // 11c: dup_x2
      // 11d: dup_x2
      // 11e: pop
      // 11f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 122: bipush 0
      // 123: swap
      // 124: aastore
      // 125: invokevirtual a/CPY.p ([Ljava/lang/Object;)V
      // 128: aload 18
      // 12a: ifnonnull 1c7
      // 12d: goto 13b
      // 130: ldc2_w -4295753227794877823
      // 133: lload 4
      // 135: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/X4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: athrow
      // 13b: aload 1
      // 13c: aload 3
      // 13d: bipush 0
      // 13e: ldc2_w -4296414566418831141
      // 141: lload 4
      // 143: invokedynamic Ô (Ljava/lang/Object;IJJ)I bsm=a/X4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: lload 16
      // 14a: bipush 2
      // 14b: anewarray 217
      // 14e: dup_x2
      // 14f: dup_x2
      // 150: pop
      // 151: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 154: bipush 1
      // 155: swap
      // 156: aastore
      // 157: dup_x1
      // 158: swap
      // 159: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 15c: bipush 0
      // 15d: swap
      // 15e: aastore
      // 15f: invokevirtual a/CPY.u ([Ljava/lang/Object;)V
      // 162: aload 18
      // 164: ifnonnull 1c7
      // 167: goto 175
      // 16a: ldc2_w -4295753227794877823
      // 16d: lload 4
      // 16f: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/X4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: athrow
      // 175: aload 1
      // 176: aload 3
      // 177: bipush 0
      // 178: ldc2_w -4296414566418831141
      // 17b: lload 4
      // 17d: invokedynamic Ô (Ljava/lang/Object;IJJ)I bsm=a/X4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: lload 10
      // 184: bipush 2
      // 185: anewarray 217
      // 188: dup_x2
      // 189: dup_x2
      // 18a: pop
      // 18b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 18e: bipush 1
      // 18f: swap
      // 190: aastore
      // 191: dup_x1
      // 192: swap
      // 193: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 196: bipush 0
      // 197: swap
      // 198: aastore
      // 199: invokevirtual a/CPY.w ([Ljava/lang/Object;)V
      // 19c: aload 18
      // 19e: ifnonnull 1c7
      // 1a1: goto 1af
      // 1a4: ldc2_w -4295753227794877823
      // 1a7: lload 4
      // 1a9: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/X4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: athrow
      // 1af: aload 0
      // 1b0: iload 2
      // 1b1: ldc2_w -4296055739981198831
      // 1b4: lload 4
      // 1b6: invokedynamic Ô (Ljava/lang/Object;IJJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/X4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: athrow
      // 1bc: ldc2_w -4295753227794877823
      // 1bf: lload 4
      // 1c1: invokedynamic b (Ljava/lang/Object;JJ)La/Pl; bsm=a/X4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: athrow
      // 1c7: return
      // try (34 -> 50): 51 a/Pl
      // try (36 -> 80): 81 a/Pl
      // try (55 -> 109): 110 a/Pl
      // try (85 -> 141): 142 a/Pl
      // try (114 -> 171): 172 a/Pl
      // try (146 -> 201): 202 a/Pl
      // try (176 -> 212): 212 a/Pl
   }

   public Object U(CPY var1, int var2) {
      long var3 = a ^ 28576326517835L;
      long var5 = var3 ^ 120761055491160L;
      long var7 = var3 ^ 58537856211981L;

      try {
         switch (var2) {
            case 0:
               return var1.I(new Object[]{var7});
            case 1:
               return var1.G(new Object[]{var5});
            default:
               throw b<"Ô">(this, var2, 6738373957319228530L, var3);
         }
      } catch (Pl var9) {
         throw b<"b">(var9, 6738322040402471776L, var3);
      }
   }

   static {
      long var9 = a ^ 31918099028904L;
      long var10001 = var9 ^ 9855162039806L;
      int var11 = (int)((var9 ^ 9855162039806L) >>> 48);
      int var12 = (int)((var9 ^ 9855162039806L) << 16 >>> 32);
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
      String[] var7 = new String[21];
      int var5 = 0;
      String var4 = "$¯h#³\u0090\u007f\u009e´Wð\u0004¨\t\u001fã\u0010ùp(\u0091d\u0086\u0010$\u009f!\u001a?Lgu\u0006 '[&ÃMMM\u001fúG²\u001c\tÅÅ÷ÊèíÕ<Ü3ÚaÀ^º|U\u0085B\u0018ìx\u001eù$ó¡þ_ÌP\u0011èM\u0019¥=/Õ\u008d\u0093±0\u0087(ßa\u000f±²^¸¡geb\u009d1@;*#.*¬Ñ®¨#5Ñ\u0081ôìL\u0017ýã\u0092\u008dT{\u000fY\u001c\u0010[\u009bù\nÉØl\nuì\\ajªÈ4\u0010b\u0099ÙØx«6|ûO\\ö¬ïøb «£\u0091³àÝÜ¨û¤Ó\u009b;Ú\u007f\u001d\r×ý\u009cd5\u001bl\u0001\u009c\u0082|·ÉÓ\u0005\u0010îù\u009e\u0010' \u0001s{Óì'7\u009fÝÆ 4q0±ßC\u0094\u0017\u0011\u0088\u008f®b\u0094Ó³¥Jó\u0092õ\u0095±ûs\u0088á¢of\u0084\u0094 Ú\u0091õ1ü¾\n\u001dç9´.¢\u009bØl©\u0080<OÍ\u0015þiì\u0015Nb\u0096\u0005\u0092A\u0010° w\n\u0098 ®\u009dU4iä¯0\u0014X\u0010h\u008aØ4\u001c\u000b¿\tÇ¹ £Ãüà] ìÑ\u009dK^\u0001]ô³\u008ae\u009c\u0096\u000fbÍª!Dn\u009acxh#£À:ïóÈï \u008cCñÆ\u0010èDé\u009eÒ^\u00adñ ZIT]FÑ\u00adÂZ5gu\u0099i\u0019\u009dÜ\u0097\u0010Ý#\u001aU ö\u0092\rPIWQÜ\u0090\u0012Â ¥DãE¸W¸µN\u0007\u0013\u007f-¼óo_%TZÔx'å\u0010>ðvö\u0017È3\u0018Ø×¢\u0094b óé²[&j\u009bQ¡ès»\u008eÆ½}\u009bY \u0016\u008eõâ\u009d\u0093Ëgo\u008e\u001db×Eu\u001a*¹é)\u0014\u008f|·(wwÓ³êj\u0012";
      int var6 = "$¯h#³\u0090\u007f\u009e´Wð\u0004¨\t\u001fã\u0010ùp(\u0091d\u0086\u0010$\u009f!\u001a?Lgu\u0006 '[&ÃMMM\u001fúG²\u001c\tÅÅ÷ÊèíÕ<Ü3ÚaÀ^º|U\u0085B\u0018ìx\u001eù$ó¡þ_ÌP\u0011èM\u0019¥=/Õ\u008d\u0093±0\u0087(ßa\u000f±²^¸¡geb\u009d1@;*#.*¬Ñ®¨#5Ñ\u0081ôìL\u0017ýã\u0092\u008dT{\u000fY\u001c\u0010[\u009bù\nÉØl\nuì\\ajªÈ4\u0010b\u0099ÙØx«6|ûO\\ö¬ïøb «£\u0091³àÝÜ¨û¤Ó\u009b;Ú\u007f\u001d\r×ý\u009cd5\u001bl\u0001\u009c\u0082|·ÉÓ\u0005\u0010îù\u009e\u0010' \u0001s{Óì'7\u009fÝÆ 4q0±ßC\u0094\u0017\u0011\u0088\u008f®b\u0094Ó³¥Jó\u0092õ\u0095±ûs\u0088á¢of\u0084\u0094 Ú\u0091õ1ü¾\n\u001dç9´.¢\u009bØl©\u0080<OÍ\u0015þiì\u0015Nb\u0096\u0005\u0092A\u0010° w\n\u0098 ®\u009dU4iä¯0\u0014X\u0010h\u008aØ4\u001c\u000b¿\tÇ¹ £Ãüà] ìÑ\u009dK^\u0001]ô³\u008ae\u009c\u0096\u000fbÍª!Dn\u009acxh#£À:ïóÈï \u008cCñÆ\u0010èDé\u009eÒ^\u00adñ ZIT]FÑ\u00adÂZ5gu\u0099i\u0019\u009dÜ\u0097\u0010Ý#\u001aU ö\u0092\rPIWQÜ\u0090\u0012Â ¥DãE¸W¸µN\u0007\u0013\u007f-¼óo_%TZÔx'å\u0010>ðvö\u0017È3\u0018Ø×¢\u0094b óé²[&j\u009bQ¡ès»\u008eÆ½}\u009bY \u0016\u008eõâ\u009d\u0093Ëgo\u008e\u001db×Eu\u001a*¹é)\u0014\u008f|·(wwÓ³êj\u0012"
         .length();
      char var3 = 16;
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
                     v = new X4((char)var11, var12, (char)var13);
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

                  var4 = "\u008b~ü\u0085rì9Eî×}>Qÿ. 1ú\u0018\u0084=J\u001f{\u0010V\u008f\u001eÜ\u0087ù\u009dâ\u0002\u000b\u0097\u0087\u0002Hû\u001b";
                  var6 = "\u008b~ü\u0085rì9Eî×}>Qÿ. 1ú\u0018\u0084=J\u001f{\u0010V\u008f\u001eÜ\u0087ù\u009dâ\u0002\u000b\u0097\u0087\u0002Hû\u001b".length();
                  var3 = 24;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20633;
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
         throw new RuntimeException("a/X4", var11);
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
         throw new RuntimeException("a/X4" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 28;
         case 1 -> 1;
         case 2 -> 49;
         case 3 -> 16;
         case 4 -> 60;
         case 5 -> 52;
         case 6 -> 36;
         case 7 -> 48;
         case 8 -> 26;
         case 9 -> 17;
         case 10 -> 63;
         case 11 -> 0;
         case 12 -> 7;
         case 13 -> 3;
         case 14 -> 20;
         case 15 -> 47;
         case 16 -> 2;
         case 17 -> 18;
         case 18 -> 19;
         case 19 -> 43;
         case 20 -> 6;
         case 21 -> 46;
         case 22 -> 23;
         case 23 -> 22;
         case 24 -> 9;
         case 25 -> 51;
         case 26 -> 37;
         case 27 -> 32;
         case 28 -> 11;
         case 29 -> 38;
         case 30 -> 62;
         case 31 -> 35;
         case 32 -> 5;
         case 33 -> 27;
         case 34 -> 12;
         case 35 -> 30;
         case 36 -> 4;
         case 37 -> 59;
         case 38 -> 55;
         case 39 -> 29;
         case 40 -> 58;
         case 41 -> 57;
         case 42 -> 21;
         case 43 -> 8;
         case 44 -> 50;
         case 45 -> 10;
         case 46 -> 34;
         case 47 -> 54;
         case 48 -> 13;
         case 49 -> 41;
         case 50 -> 61;
         case 51 -> 56;
         case 52 -> 45;
         case 53 -> 42;
         case 54 -> 14;
         case 55 -> 44;
         case 56 -> 53;
         case 57 -> 25;
         case 58 -> 39;
         case 59 -> 33;
         case 60 -> 31;
         case 61 -> 40;
         case 62 -> 24;
         default -> 15;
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
      f[0] = "M\u007fg1";
      f[1] = "64\u0007*\u0011";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "\u0000#\u007f0";
      f[4] = "\u0000\"1\t\u001f|\u000b- F~r\u0000&$\u001c";
      f[5] = "yO!a";
      f[6] = ":\u0016qh";
      f[7] = "q\u001b4k";
      f[8] = "-|\u0007\b";
      f[9] = "y8\tK\r\u0002r7\u0018\u0004j\u0000w<\u0007eV\u001a\\?=EV\u0000w*:R@\u000bc-\u0016EM";
      f[10] = "qs.v";
      f[11] = "=<\u0010|";
      f[12] = "0\"\r5L\u0006P";
      f[13] = "fF\u0007IM&mI\u0016\u0006 \"mU\"M\u0012?iI\u0012M";
      f[14] = void.class;
      g[14] = "java/lang/Void";
      f[15] = "e-g\r{a07#\r\u0007A^f.Iz`#34\rz";
      f[16] = "\u0004l@&M'\u0007eU&\"q;m_)D _hF+O\u0018\u00024T$\u001a|\u0007-V/\"";
      f[17] = "0?B\"H~6zK2xg\f\u007f\u000fr\u0019-oyJ{\t";
      f[18] = "8Vd\b\u0006h&P/1U\u0018fVuW\u0007|cOw\\?&oL/X\\h2]a1";
      f[19] = "t>C\u0007/I-b\u001f\n\u001eBD4\u0001\u0007qC!c\u0016\u000f$(";
      f[20] = "@\u00143+vg\u0015\u000ew+\nq{_zowf\u0006\n`+w";
      f[21] = "_&a*G7A *\u00130G\u0001&puF#\u0004?r~~y\b<*z\u001d7U-d\u0013";
      f[22] = "\u000ewbR\u001bA[m&RgS5<+\u0016\u001a@Hi1R\u001a";
      f[23] = "\\\r`E%\u0018\t\u0017$EY&gF)\u0001$\u0019\u001a\u00133E$";
      f[24] = "Ha5yppVg~@8\u0000Sg .;yR82@p`Dgw$uyFlOz/?I>$?/iT\u0001";
      f[25] = "O+0aj+Q-{X:[\u00151!50kW3+?SfR ';c$P*-X";
      f[26] = ":&f%\u000e\u000b$ -\u001co{d&wz\u000f\u001fa?uq7Em<-uT\u000b0-c\u001c";
      f[27] = "Y`\u0011(}wZi\u0004(\u0012\ffa\u000e'tp\u0002d\u0017%\u007fHWe\u000b!*%\u0017:\u001e<\u0012";
      f[28] = "J\u0002\u0017Y\u0002zT\u0004\\`f\nQ\u0004\u0002\u000eIsP[\u0010`\u0002jF\u0004U\u0004\u0007sD\u000fmZJjM[\u0000\u000f\u0000`Bb";
      f[29] = ".=2sAy\u007fx<7&\\\u0012|>{_bn-{u\u001b";
      f[30] = "8Q\u000f;:4&WD\u0002sD#W\u001alq=\"\b\b\u0002:$4WMf?=6\\u=;;;^J>2.;1D\u007ff6%S\u0013m<-_";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, X4.class.getClassLoader());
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
            var12 = f(300406931011276L, 0L);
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
            var23 = f(300406931011276L, 0L);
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
            var23 = f(300406931011276L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 186 && var8 != 't' && var8 != 222 && var8 != 230) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 212) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'b') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 186) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 't') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 222) {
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
         throw new RuntimeException("a/X4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
