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

public class S2 extends _A<Gs> {
   public static final S2 J;
   public static final long g;
   public static final long q;
   public static final long Q;
   public static final long R;
   public static final long H;
   public static final long G;
   public static final long K;
   public static final long B;
   public static final long p;
   public static final long l;
   public static final long L;
   public static final long x;
   public static final long C;
   public static final long A;
   public static final long U;
   public static final long Z;
   public static final long N;
   public static final long E;
   public static final long r;
   public static final long s;
   public static final long d;
   public static final long D;
   public static final long v;
   private static final long a = odd.xL(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap h;
   private static final Map i;
   private static final Object[] j = new Object[26];
   private static final String[] k = new String[26];

   private S2(long var1) {
      var1 = a ^ var1;
      String var10003 = a<"u">(30147, 3488287818807775833L ^ var1);
      FC[] var10004 = new FC[b<"n">(19472, 1054158231293852341L ^ var1)];
      var10004[0] = new FC(a<"u">(528, 7615034543547245957L ^ var1), new lR(d<"T">(-3642735620294195423L, var1), null, false));
      var10004[1] = new FC(a<"u">(5766, 5589027510834065680L ^ var1), new lR(d<"T">(-3642135465294953104L, var1), null, false));
      var10004[2] = new FC(a<"u">(26654, 4311996163559853977L ^ var1), new lR(d<"T">(-3642135465294953104L, var1), null, false));
      var10004[3] = new FC(a<"u">(23886, 7395835261976001231L ^ var1), new lR(d<"T">(-3642182797876621225L, var1), null, false));
      var10004[4] = new FC(a<"u">(2733, 8097278372546014515L ^ var1), new lR(d<"T">(-3642735620294195423L, var1), null, false));
      var10004[5] = new FC(a<"u">(31298, 1484711294022393298L ^ var1), new lR(d<"T">(-3642135465294953104L, var1), null, false));
      var10004[b<"n">(2403, 6240201093822726082L ^ var1)] = new FC(
         a<"u">(4140, 726436122789476275L ^ var1), new lR(d<"T">(-3642302360809170855L, var1), null, false)
      );
      var10004[b<"n">(16985, 4090649135157376241L ^ var1)] = new FC(
         a<"u">(27871, 6698895769733696347L ^ var1), new lR(d<"T">(-3642735620294195423L, var1), null, false)
      );
      var10004[b<"n">(25456, 3974033899083748820L ^ var1)] = new FC(
         a<"u">(14080, 8851772344959389842L ^ var1), new lR(d<"T">(-3642302360809170855L, var1), null, false)
      );
      var10004[b<"n">(28954, 2244399010315978675L ^ var1)] = new FC(
         a<"u">(17009, 4349663536483509734L ^ var1), new lR(d<"T">(-3642302360809170855L, var1), null, false)
      );
      var10004[b<"n">(13047, 8029677555504972876L ^ var1)] = new FC(
         a<"u">(24335, 8791664180060928140L ^ var1), new lR(d<"T">(-3642735620294195423L, var1), null, false)
      );
      var10004[b<"n">(25101, 1873832187772753058L ^ var1)] = new FC(
         a<"u">(29530, 6725138590634513603L ^ var1), new lR(d<"T">(-3642182797876621225L, var1), null, false)
      );
      var10004[b<"n">(20802, 3847250524025022432L ^ var1)] = new FC(
         a<"u">(5468, 3790469919565148877L ^ var1), new lR(d<"T">(-3642182797876621225L, var1), null, false)
      );
      var10004[b<"n">(6506, 4506182571834486724L ^ var1)] = new FC(
         a<"u">(31730, 2440117680688995439L ^ var1), new lR(d<"T">(-3642182797876621225L, var1), null, false)
      );
      var10004[b<"n">(18492, 6546229334491135633L ^ var1)] = new FC(
         a<"u">(1952, 9214857244988203045L ^ var1), new lR(d<"T">(-3642302360809170855L, var1), null, false)
      );
      var10004[b<"n">(5564, 4016018458968007455L ^ var1)] = new FC(
         a<"u">(17483, 6618950825181094867L ^ var1), new lR(d<"T">(-3642302360809170855L, var1), null, false)
      );
      var10004[b<"n">(29609, 5086539919361328403L ^ var1)] = new FC(
         a<"u">(29600, 1296606196656215092L ^ var1), new lR(d<"T">(-3642735620294195423L, var1), null, false)
      );
      var10004[b<"n">(29780, 7572325810788713204L ^ var1)] = new FC(
         a<"u">(3140, 6543333344027012055L ^ var1), new lR(d<"T">(-3642302360809170855L, var1), null, false)
      );
      var10004[b<"n">(19285, 5971384788777008626L ^ var1)] = new FC(
         a<"u">(25276, 2130745208093213984L ^ var1), new lR(d<"T">(-3642302360809170855L, var1), null, false)
      );
      var10004[b<"n">(30482, 2178407734281552312L ^ var1)] = new FC(
         a<"u">(25569, 5112707240675968097L ^ var1), new lR(d<"T">(-3642182797876621225L, var1), null, false)
      );
      var10004[b<"n">(5765, 7375257698863718441L ^ var1)] = new FC(
         a<"u">(10418, 7134837957622452009L ^ var1), new lR(d<"T">(-3642182797876621225L, var1), null, false)
      );
      var10004[b<"n">(22304, 6325674147628867979L ^ var1)] = new FC(
         a<"u">(2656, 1122051015879716326L ^ var1), new lR(d<"T">(-3642302360809170855L, var1), null, false)
      );
      var10004[b<"n">(30889, 5704457409247628815L ^ var1)] = new FC(
         a<"u">(30006, 1166841388506124980L ^ var1), new lR(d<"T">(-3642735620294195423L, var1), null, false)
      );
      super(new QR(var10003, List.of(var10004), List.of()), Gs.class);
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean n(Gs param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/S2.a J
      // 003: ldc2_w 92383193777436
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 27702368940512
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 121022788438708
      // 014: lxor
      // 015: lstore 7
      // 017: dup2
      // 018: ldc2_w 47885789026106
      // 01b: lxor
      // 01c: lstore 9
      // 01e: dup2
      // 01f: ldc2_w 41391361801997
      // 022: lxor
      // 023: lstore 11
      // 025: pop2
      // 026: ldc2_w 3148211141254870521
      // 029: lload 3
      // 02a: invokedynamic á (JJ)I bsm=a/S2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: istore 13
      // 031: iload 2
      // 032: iload 13
      // 034: ifne 09a
      // 037: lookupswitch 186 6 0 67 4 102 7 124 10 146 16 157 22 164
      // 070: ldc2_w 3148099908478395063
      // 073: lload 3
      // 074: invokedynamic á (Ljava/lang/Object;JJ)La/Pl; bsm=a/S2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: aload 1
      // 07b: lload 5
      // 07d: bipush 1
      // 07e: anewarray 219
      // 081: dup_x2
      // 082: dup_x2
      // 083: pop
      // 084: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 087: bipush 0
      // 088: swap
      // 089: aastore
      // 08a: invokevirtual a/Gs.d ([Ljava/lang/Object;)Z
      // 08d: goto 09a
      // 090: ldc2_w 3148099908478395063
      // 093: lload 3
      // 094: invokedynamic á (Ljava/lang/Object;JJ)La/Pl; bsm=a/S2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: athrow
      // 09a: goto 106
      // 09d: aload 1
      // 09e: lload 7
      // 0a0: bipush 1
      // 0a1: anewarray 219
      // 0a4: dup_x2
      // 0a5: dup_x2
      // 0a6: pop
      // 0a7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0aa: bipush 0
      // 0ab: swap
      // 0ac: aastore
      // 0ad: invokevirtual a/Gs.h ([Ljava/lang/Object;)Z
      // 0b0: goto 106
      // 0b3: aload 1
      // 0b4: lload 11
      // 0b6: bipush 1
      // 0b7: anewarray 219
      // 0ba: dup_x2
      // 0bb: dup_x2
      // 0bc: pop
      // 0bd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c0: bipush 0
      // 0c1: swap
      // 0c2: aastore
      // 0c3: invokevirtual a/Gs.V ([Ljava/lang/Object;)Z
      // 0c6: goto 106
      // 0c9: aload 1
      // 0ca: bipush 0
      // 0cb: anewarray 219
      // 0ce: invokevirtual a/Gs.c ([Ljava/lang/Object;)Z
      // 0d1: goto 106
      // 0d4: aload 1
      // 0d5: invokevirtual a/Gs.O ()Z
      // 0d8: goto 106
      // 0db: aload 1
      // 0dc: lload 9
      // 0de: bipush 1
      // 0df: anewarray 219
      // 0e2: dup_x2
      // 0e3: dup_x2
      // 0e4: pop
      // 0e5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e8: bipush 0
      // 0e9: swap
      // 0ea: aastore
      // 0eb: invokevirtual a/Gs.x ([Ljava/lang/Object;)Z
      // 0ee: goto 106
      // 0f1: aload 0
      // 0f2: iload 2
      // 0f3: ldc2_w 3150106738253898212
      // 0f6: lload 3
      // 0f7: invokedynamic T (JJ)La/f9; bsm=a/S2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: ldc2_w 3150213672341549395
      // 0ff: lload 3
      // 100: invokedynamic v (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: ireturn
      // try (26 -> 30): 30 a/Pl
      // try (29 -> 46): 47 a/Pl
   }

   public int f(Gs param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/S2.a J
      // 03: ldc2_w 69424036886625
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 48765672063707
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: ldc2_w 6254812089689210311
      // 14: lload 3
      // 15: invokedynamic á (JJ)I bsm=a/S2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: istore 7
      // 1c: iload 2
      // 1d: iload 7
      // 1f: ifeq 6e
      // 22: tableswitch 97 1 5 44 79 97 97 90
      // 44: ldc2_w 6254698399949856714
      // 47: lload 3
      // 48: invokedynamic á (Ljava/lang/Object;JJ)La/Pl; bsm=a/S2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 1
      // 4f: lload 5
      // 51: bipush 1
      // 52: anewarray 219
      // 55: dup_x2
      // 56: dup_x2
      // 57: pop
      // 58: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5b: bipush 0
      // 5c: swap
      // 5d: aastore
      // 5e: invokevirtual a/Gs.m ([Ljava/lang/Object;)I
      // 61: goto 6e
      // 64: ldc2_w 6254698399949856714
      // 67: lload 3
      // 68: invokedynamic á (Ljava/lang/Object;JJ)La/Pl; bsm=a/S2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: goto 98
      // 71: aload 1
      // 72: bipush 0
      // 73: anewarray 219
      // 76: invokevirtual a/Gs.Y ([Ljava/lang/Object;)I
      // 79: goto 98
      // 7c: aload 1
      // 7d: invokevirtual a/Gs.l ()I
      // 80: goto 98
      // 83: aload 0
      // 84: iload 2
      // 85: ldc2_w 6254629160757599944
      // 88: lload 3
      // 89: invokedynamic T (JJ)La/f9; bsm=a/S2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: ldc2_w 6253993024582536238
      // 91: lload 3
      // 92: invokedynamic v (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/S2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: athrow
      // 98: ireturn
      // try (14 -> 18): 18 a/Pl
      // try (17 -> 34): 35 a/Pl
   }

   public float w(Gs var1, int var2) {
      long var3 = a ^ 57269876226359L;
      long var5 = var3 ^ 97883746945153L;
      long var7 = var3 ^ 108040295084764L;
      long var9 = var3 ^ 58717710505473L;
      long var11 = var3 ^ 48253719701289L;
      long var13 = var3 ^ 29707535194341L;

      try {
         switch (var2) {
            case 3:
               return var1.n(new Object[]{var7});
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            default:
               throw d<"v">(this, var2, d<"T">(1700729237290830521L, var3), 1701426862249282936L, var3);
            case 11:
               return var1.Q(new Object[]{var9});
            case 12:
               return var1.x(new Object[]{var11});
            case 13:
               return var1.I(new Object[]{var13});
            case 19:
               return d<"v">(var1, new Object[]{var5}, 1701056196727100145L, var3);
            case 20:
         }
      } catch (Pl var15) {
         throw d<"á">(var15, 1701001922478694044L, var3);
      }

      return var1.e();
   }

   public CharSequence m(Gs var1, int var2) {
      long var3 = a ^ 140303284354388L;

      try {
         switch (var2) {
            case 6:
               return var1.n();
            case 7:
            case 10:
            case 11:
            case 12:
            case 13:
            case 16:
            case 19:
            case 20:
            default:
               throw d<"v">(this, var2, d<"T">(6052504678862325460L, var3), 6052808468969113883L, var3);
            case 8:
               return var1.f();
            case 9:
               return var1.c();
            case 14:
               return var1.d();
            case 15:
               return var1.s();
            case 17:
               return var1.i();
            case 18:
               return var1.s();
            case 21:
         }
      } catch (Pl var5) {
         throw d<"á">(var5, 6050700108177414911L, var3);
      }

      return var1.v();
   }

   public Object f(Gs var1, int var2) {
      long var3 = a ^ 137649480138437L;
      throw d<"v">(this, var2, d<"T">(1183134399272053540L, var3), 1184138359271852682L, var3);
   }

   static {
      long var31 = a ^ 128446163144115L;
      long var33 = var31 ^ 83469710950594L;
      b();
      Cipher var22;
      Cipher var10000 = var22 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var23 = 1; var23 < 8; var23++) {
         var10003[var23] = (byte)(var31 << var23 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var29 = new String[24];
      int var27 = 0;
      String var26 = "\u0018òtåÑÅ\u001aº[ü ÌØñW\u001a\u0010: ¼:_$\u0005+4\u0018\u001ds\u0003¡ë\u0002\u0010þy\u0085æ\u007fÎZ'Púõ»ú©ù\r öÅù\u0092kÿtjp\u001e«#ÜH\u0083Ì\u0001\ròó\u0006ÂÔö\u0015â\bÎ\u0011yÊ8\u00107\u0099\u000b7=D{á_)¡\u0091!\u0083<ò\u0010°@°áÕÚI1CÜ\u009d8\u001b x`\u0010gQÂ1\u0081Ú\u0018}$/9è\u0088¡\u0083\u0092\u0010\u0084WÄpNT\u007f\\Û½Ä\u0016ï\u001b¤b\u0010ò±\u0098~\u00adQ«!\u0090\u0005ª1Ó<&±\u0010\u008f\u0002ÈGYS\u0006Åp\u001e\u008bv=\u009eé+ ñmDú¢õ\u0097\u0010äå¼\u0013%\u009dk×bÈÄ\u009fÂ@E\u0097\u0016ü\u0093,&aû\u0082\u0010¡h*^\t4æ\u008fN\u00825e²zQ\u0002 \u00ad%»k¿@QN\u0012ñD\u0019ú1°ÆÛ$$ÉvÂ\nà¹±j\u0011m\u000fu°\u0010q \u0014íÀ\u00985½6w\u0095ôÄ³c+\u0010\u0098àâWp¦\u008be¬ìõ·À >°\u0010¸ëÐå\u0098Êüºµ½OkÅ\u008c\u0015¥ \u009c\u0017aéçê5Q;Å)¤ï£\u0002\\/L³Ùxá\u0088 1[Å\u009fãWµ\u0089\u0010÷âS«\u0081äÇPJ!Cý»ø\u0012\u0089 t\u009c?s\u0092áDÂ\u001a\u008b\u001dx0GcN\u009a\u0098ÿ\u0090\u009f²\u001b\u0096\\ì\u007ffÆ¼]\u0016 \u00adü\"Ñ©\u0092¯\u00110ãa\u0000\u0091G|N¨dS2? \u001f³\u009fT\u00adÐà&UF\u0010\u007f@Í\u0097þÁ$H\u0095Zâ\u0006JÔ\u009aa ¬(v>~Â%\u009dîµ\u0083fZ\u007fB&)fPàg¿b\u001dÿì\u0089\u0014\u0096þ\u0089Ì";
      int var28 = "\u0018òtåÑÅ\u001aº[ü ÌØñW\u001a\u0010: ¼:_$\u0005+4\u0018\u001ds\u0003¡ë\u0002\u0010þy\u0085æ\u007fÎZ'Púõ»ú©ù\r öÅù\u0092kÿtjp\u001e«#ÜH\u0083Ì\u0001\ròó\u0006ÂÔö\u0015â\bÎ\u0011yÊ8\u00107\u0099\u000b7=D{á_)¡\u0091!\u0083<ò\u0010°@°áÕÚI1CÜ\u009d8\u001b x`\u0010gQÂ1\u0081Ú\u0018}$/9è\u0088¡\u0083\u0092\u0010\u0084WÄpNT\u007f\\Û½Ä\u0016ï\u001b¤b\u0010ò±\u0098~\u00adQ«!\u0090\u0005ª1Ó<&±\u0010\u008f\u0002ÈGYS\u0006Åp\u001e\u008bv=\u009eé+ ñmDú¢õ\u0097\u0010äå¼\u0013%\u009dk×bÈÄ\u009fÂ@E\u0097\u0016ü\u0093,&aû\u0082\u0010¡h*^\t4æ\u008fN\u00825e²zQ\u0002 \u00ad%»k¿@QN\u0012ñD\u0019ú1°ÆÛ$$ÉvÂ\nà¹±j\u0011m\u000fu°\u0010q \u0014íÀ\u00985½6w\u0095ôÄ³c+\u0010\u0098àâWp¦\u008be¬ìõ·À >°\u0010¸ëÐå\u0098Êüºµ½OkÅ\u008c\u0015¥ \u009c\u0017aéçê5Q;Å)¤ï£\u0002\\/L³Ùxá\u0088 1[Å\u009fãWµ\u0089\u0010÷âS«\u0081äÇPJ!Cý»ø\u0012\u0089 t\u009c?s\u0092áDÂ\u001a\u008b\u001dx0GcN\u009a\u0098ÿ\u0090\u009f²\u001b\u0096\\ì\u007ffÆ¼]\u0016 \u00adü\"Ñ©\u0092¯\u00110ãa\u0000\u0091G|N¨dS2? \u001f³\u009fT\u00adÐà&UF\u0010\u007f@Í\u0097þÁ$H\u0095Zâ\u0006JÔ\u009aa ¬(v>~Â%\u009dîµ\u0083fZ\u007fB&)fPàg¿b\u001dÿì\u0089\u0014\u0096þ\u0089Ì"
         .length();
      char var25 = 16;
      int var38 = -1;

      label81:
      while (true) {
         String var39 = var26.substring(++var38, var38 + var25);
         int var10001 = -1;

         while (true) {
            byte[] var30 = var22.doFinal(var39.getBytes("ISO-8859-1"));
            String var55 = a(var30).intern();
            switch (var10001) {
               case 0:
                  var29[var27++] = var55;
                  if ((var38 += var25) >= var28) {
                     b = var29;
                     c = new ConcurrentHashMap();
                     i = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var31 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[18];
                     int var14 = 0;
                     String var15 = "Ýç8òÃ{Gå³¡þD3ÂÖ@\u0018íaQl\u001b¶\u0085Á/ä\u0011inú@=\u0006Òxé\u008e\u001f\u0004\u0010\"\u001a\u0099\u0080©\u009b}\u0087±¥\u009bÆ´TÆ\u0086\u0080a:ÎT»3 \n¦+5@\u0083¥\u0093\u0098OàÉàÿê(\u001dü9\u0014ÎÂ5±Ûå\"\fC\bê6kRö\u009b\r\u008cGÉÁG$\u0088-ì\u008e~ÀJ\u0019\u0090\u0086Â3ò°ÓX\u008b\u009f5\u0018";
                     int var16 = "Ýç8òÃ{Gå³¡þD3ÂÖ@\u0018íaQl\u001b¶\u0085Á/ä\u0011inú@=\u0006Òxé\u008e\u001f\u0004\u0010\"\u001a\u0099\u0080©\u009b}\u0087±¥\u009bÆ´TÆ\u0086\u0080a:ÎT»3 \n¦+5@\u0083¥\u0093\u0098OàÉàÿê(\u001dü9\u0014ÎÂ5±Ûå\"\fC\bê6kRö\u009b\r\u008cGÉÁG$\u0088-ì\u008e~ÀJ\u0019\u0090\u0086Â3ò°ÓX\u008b\u009f5\u0018"
                        .length();
                     byte var13 = 0;

                     label63:
                     while (true) {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        long[] var42 = var17;
                        var10001 = var14++;
                        long var59 = (var18[0] & 255L) << 56
                           | (var18[1] & 255L) << 48
                           | (var18[2] & 255L) << 40
                           | (var18[3] & 255L) << 32
                           | (var18[4] & 255L) << 24
                           | (var18[5] & 255L) << 16
                           | (var18[6] & 255L) << 8
                           | var18[7] & 255L;
                        byte var65 = -1;

                        while (true) {
                           long var19 = var59;
                           byte[] var21 = var11.doFinal(
                              new byte[]{
                                 (byte)(var19 >>> 56),
                                 (byte)(var19 >>> 48),
                                 (byte)(var19 >>> 40),
                                 (byte)(var19 >>> 32),
                                 (byte)(var19 >>> 24),
                                 (byte)(var19 >>> 16),
                                 (byte)(var19 >>> 8),
                                 (byte)var19
                              }
                           );
                           long var70 = (var21[0] & 255L) << 56
                              | (var21[1] & 255L) << 48
                              | (var21[2] & 255L) << 40
                              | (var21[3] & 255L) << 32
                              | (var21[4] & 255L) << 24
                              | (var21[5] & 255L) << 16
                              | (var21[6] & 255L) << 8
                              | var21[7] & 255L;
                           switch (var65) {
                              case 0:
                                 var42[var10001] = var70;
                                 if (var13 >= var16) {
                                    f = var17;
                                    h = new ConcurrentHashMap();
                                    Cipher var1;
                                    var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var2 = 1; var2 < 8; var2++) {
                                       var10003[var2] = (byte)(var31 << var2 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long[] var0 = new long[23];
                                    int var4 = 0;
                                    String var5 = "[*)ò\u0087ÀÁ`\u000f\u008a`S^ó½fÏSèå\u0087ºøK)Û5¨MàW\u0080Sº\u0084\u0092\u001a\u0012\u0087¯bQë\u0090±\u00988\u0011\u0018Î\u0013Þ·\u0006ýî\u0010RkÎw%¡²§zJqSÇW¹½\u0004Þ\u0091\u001d_ß\u009c ½\u000eeW\r%4)ÙªGU±:\f®E© Zö\u0096·ð\u0012æ\u0098\u0087¼¢ãr\"ãD²úñß\u008fÿyõ\u0004ÒæS\u008e\u0084W\u009f\u0096¡\u008cÈP\u0006\u001cR_ñó\u0089\u0096m\u001f\u0095ë+ØÍ\u009dH]\u0088g4\u009fÒÃ>=ÙE:Ü°";
                                    int var6 = "[*)ò\u0087ÀÁ`\u000f\u008a`S^ó½fÏSèå\u0087ºøK)Û5¨MàW\u0080Sº\u0084\u0092\u001a\u0012\u0087¯bQë\u0090±\u00988\u0011\u0018Î\u0013Þ·\u0006ýî\u0010RkÎw%¡²§zJqSÇW¹½\u0004Þ\u0091\u001d_ß\u009c ½\u000eeW\r%4)ÙªGU±:\f®E© Zö\u0096·ð\u0012æ\u0098\u0087¼¢ãr\"ãD²úñß\u008fÿyõ\u0004ÒæS\u008e\u0084W\u009f\u0096¡\u008cÈP\u0006\u001cR_ñó\u0089\u0096m\u001f\u0095ë+ØÍ\u009dH]\u0088g4\u009fÒÃ>=ÙE:Ü°"
                                       .length();
                                    byte var3 = 0;

                                    label47:
                                    while (true) {
                                       int var51 = var3;
                                       var3 += 8;
                                       byte[] var7 = var5.substring(var51, var3).getBytes("ISO-8859-1");
                                       long[] var44 = var0;
                                       var51 = var4++;
                                       long var62 = (var7[0] & 255L) << 56
                                          | (var7[1] & 255L) << 48
                                          | (var7[2] & 255L) << 40
                                          | (var7[3] & 255L) << 32
                                          | (var7[4] & 255L) << 24
                                          | (var7[5] & 255L) << 16
                                          | (var7[6] & 255L) << 8
                                          | var7[7] & 255L;
                                       byte var68 = -1;

                                       while (true) {
                                          long var8 = var62;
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
                                          var70 = (var10[0] & 255L) << 56
                                             | (var10[1] & 255L) << 48
                                             | (var10[2] & 255L) << 40
                                             | (var10[3] & 255L) << 32
                                             | (var10[4] & 255L) << 24
                                             | (var10[5] & 255L) << 16
                                             | (var10[6] & 255L) << 8
                                             | var10[7] & 255L;
                                          switch (var68) {
                                             case 0:
                                                var44[var51] = var70;
                                                if (var3 >= var6) {
                                                   C = var0[13];
                                                   B = var0[11];
                                                   L = var0[2];
                                                   R = var0[17];
                                                   Z = var0[14];
                                                   G = var0[16];
                                                   x = var0[3];
                                                   K = var0[18];
                                                   g = var0[8];
                                                   D = var0[22];
                                                   U = var0[21];
                                                   v = var0[7];
                                                   Q = var0[1];
                                                   d = var0[5];
                                                   q = var0[4];
                                                   l = var0[0];
                                                   p = var0[20];
                                                   N = var0[12];
                                                   H = var0[6];
                                                   s = var0[9];
                                                   r = var0[15];
                                                   A = var0[10];
                                                   E = var0[19];
                                                   J = new S2(var33);
                                                   return;
                                                }
                                                break;
                                             default:
                                                var44[var51] = var70;
                                                if (var3 < var6) {
                                                   continue label47;
                                                }

                                                var5 = "§æ¾»8Õõ\u000eÍÚ4\u008eÌ\u009e\u000e\u001d";
                                                var6 = "§æ¾»8Õõ\u000eÍÚ4\u008eÌ\u009e\u000e\u001d".length();
                                                var3 = 0;
                                          }

                                          byte var53 = var3;
                                          var3 += 8;
                                          var7 = var5.substring(var53, var3).getBytes("ISO-8859-1");
                                          var44 = var0;
                                          var51 = var4++;
                                          var62 = (var7[0] & 255L) << 56
                                             | (var7[1] & 255L) << 48
                                             | (var7[2] & 255L) << 40
                                             | (var7[3] & 255L) << 32
                                             | (var7[4] & 255L) << 24
                                             | (var7[5] & 255L) << 16
                                             | (var7[6] & 255L) << 8
                                             | var7[7] & 255L;
                                          var68 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var42[var10001] = var70;
                                 if (var13 < var16) {
                                    continue label63;
                                 }

                                 var15 = "\u007f\u0012\u0019\u0087z¹ R8\u0013\u0095\u0097Yc\u0011\u008c";
                                 var16 = "\u007f\u0012\u0019\u0087z¹ R8\u0013\u0095\u0097Yc\u0011\u008c".length();
                                 var13 = 0;
                           }

                           byte var50 = var13;
                           var13 += 8;
                           var18 = var15.substring(var50, var13).getBytes("ISO-8859-1");
                           var42 = var17;
                           var10001 = var14++;
                           var59 = (var18[0] & 255L) << 56
                              | (var18[1] & 255L) << 48
                              | (var18[2] & 255L) << 40
                              | (var18[3] & 255L) << 32
                              | (var18[4] & 255L) << 24
                              | (var18[5] & 255L) << 16
                              | (var18[6] & 255L) << 8
                              | var18[7] & 255L;
                           var65 = 0;
                        }
                     }
                  }

                  var25 = var26.charAt(var38);
                  break;
               default:
                  var29[var27++] = var55;
                  if ((var38 += var25) < var28) {
                     var25 = var26.charAt(var38);
                     continue label81;
                  }

                  var26 = "\tRí§¬âÿVs9\u0090HB¥G\u008e\u0010\u0005|ç$\u0010\u000b)\u008fwv\u001c\u0085ÅÍ\u00ad4";
                  var28 = "\tRí§¬âÿVs9\u0090HB¥G\u008e\u0010\u0005|ç$\u0010\u000b)\u008fwv\u001c\u0085ÅÍ\u00ad4".length();
                  var25 = 16;
                  var38 = -1;
            }

            var39 = var26.substring(++var38, var38 + var25);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 10983;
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
         throw new RuntimeException("a/S2", var11);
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
         throw new RuntimeException("a/S2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31706;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = h.get(var14);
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
      Object[] var9 = (Object[])i.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            i.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/S2", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = h.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/S2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 12;
         case 1 -> 15;
         case 2 -> 41;
         case 3 -> 39;
         case 4 -> 59;
         case 5 -> 3;
         case 6 -> 19;
         case 7 -> 13;
         case 8 -> 50;
         case 9 -> 23;
         case 10 -> 49;
         case 11 -> 38;
         case 12 -> 62;
         case 13 -> 51;
         case 14 -> 60;
         case 15 -> 2;
         case 16 -> 16;
         case 17 -> 40;
         case 18 -> 56;
         case 19 -> 34;
         case 20 -> 24;
         case 21 -> 33;
         case 22 -> 27;
         case 23 -> 47;
         case 24 -> 28;
         case 25 -> 31;
         case 26 -> 21;
         case 27 -> 14;
         case 28 -> 36;
         case 29 -> 54;
         case 30 -> 17;
         case 31 -> 20;
         case 32 -> 57;
         case 33 -> 58;
         case 34 -> 63;
         case 35 -> 1;
         case 36 -> 43;
         case 37 -> 37;
         case 38 -> 30;
         case 39 -> 44;
         case 40 -> 22;
         case 41 -> 10;
         case 42 -> 4;
         case 43 -> 0;
         case 44 -> 9;
         case 45 -> 53;
         case 46 -> 55;
         case 47 -> 32;
         case 48 -> 29;
         case 49 -> 42;
         case 50 -> 8;
         case 51 -> 46;
         case 52 -> 61;
         case 53 -> 18;
         case 54 -> 35;
         case 55 -> 52;
         case 56 -> 5;
         case 57 -> 45;
         case 58 -> 7;
         case 59 -> 25;
         case 60 -> 48;
         case 61 -> 26;
         case 62 -> 11;
         default -> 6;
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
      j[0] = "1</4";
      j[1] = "Ca\u0001y";
      j[2] = int.class;
      k[2] = "java/lang/Integer";
      j[3] = float.class;
      k[3] = "java/lang/Float";
      j[4] = "\u007f\u0011\n\\h\u001dt\u001e\u001b\u0013\u0005\u0019t\u0002/X7\u0004p\u001e\u001fX";
      j[5] = "DCOi";
      j[6] = ")Up\fPg\"ZaC,~-@o\u0000\u001bN;Wc\u001d\nb,Z";
      j[7] = "b9t-";
      j[8] = boolean.class;
      k[8] = "java/lang/Boolean";
      j[9] = "ilF\"\u0018-bcWmy#ihS7";
      j[10] = "R\u0019N\u0017.1'9E\u0018?~F7N\u0013;$2";
      j[11] = "\u0013p~i\u001d\u0017Bn+(t/()#*\b\u001bMx=\u007fI";
      j[12] = "\u0002\u0016]=bTZTUB32\u0002\u001aR 1U_WC+]\u000b[MT$`O\u0002\u0013\u000fBcQ\u0003SX3gNQI3";
      j[13] = "G\u0005Q\t\u0018X\u0016\u001b\u0004HqD|\\\fJ\rT\u0019\r\u0012\u001fL";
      j[14] = "?n\u001fe8pg,\u0017\u001aa\u0016?b\u0010xkqb/\u0001s\u0007/f5\u0016|:k?kM\u001a9,j4\r|8k}cq";
      j[15] = "]S^n\u001d2\u0005\u0011V\u0011AT]\u000fWvDi\u0019V\t-\"o\u0006PLxG>\u0018\u0005\r\u0011\u001e1X\u0003H I>U\u00150";
      j[16] = "XV\u00196\u0005*\u0005\u001b\b=i\raYBd\u0013&P_IlPM[\u0004\u0018/\u00027\u000b\u0007\u001cni";
      j[17] = "$\u0005W\u00136\u001c|G_l`z!FA\u0012h\u001d|V]\u0000\tFbAG\rn\u001br]Ul";
      j[18] = "\u007fY0Ef|\"\u0014!N\nPFP1@m}{\u0014h\u001e6\u001b";
      j[19] = "}\u0016@y}> [Qr\u0011\u001bD\u001fA|v?y[\u0018\"-Y";
      j[20] = "LS_55X\u0014\u0011WJd>L_P(fY\u0011\u0012A#\n\u0007\u0015\bV,7CLV\rJ3^\u0012\bWww\u0007LS1";
      j[21] = "9dSE\u007fghz\u0006\u0004\u0016m\u0002=\u000e\u0006jkgl\u0010S+";
      j[22] = "#W\u0017\u000e:!rIBOS\u0007\u0018\u000eJM/-}_T\u0018n";
      j[23] = "(&o#\u0012\u0010pdg\\Hv(*`>A\u0011ugq5-Oq}f:\u0010\u000b(#=\\\u0016F.j>0C\n|c\u0001";
      j[24] = "=P#(\u0006ee\u0012+WF\u0003=\\,5Ud`\u0011=>9:d\u000b*1\u0004~=UqW\u0003ad\u0017&-Sb`VM";
      j[25] = " >W7_|q \u0002v6S\u001bg\ntJp~6\u0014!\u000b";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, S2.class.getClassLoader());
            j[var4] = var5;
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
      Object var5 = j[var4];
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
            j[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  j[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(665839317332720L, 0L);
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
      Object var5 = j[var4];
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
            j[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(665839317332720L, 0L);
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
                  j[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(665839317332720L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'u' && var8 != 'w' && var8 != 'T' && var8 != 242) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)j[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'v') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 225) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)j[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'u') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'w') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'T') {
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
         throw new RuntimeException("a/S2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
