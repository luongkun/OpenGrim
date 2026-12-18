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

public class _d extends _A<Cw> {
   public static final _d L;
   public static final long p;
   public static final long r;
   public static final long F;
   public static final long V;
   public static final long K;
   public static final long v;
   public static final long Z;
   public static final long u;
   public static final long j;
   public static final long P;
   public static final long l;
   public static final long z;
   public static final long H;
   public static final long J;
   public static final long c;
   public static final long Q;
   public static final long O;
   public static final long e;
   public static final long M;
   public static final long m;
   public static final long x;
   public static final long k;
   private static final long a = odd.cK(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap d;
   private static final Map f = new HashMap(13);
   private static final long[] g;
   private static final ConcurrentMap h;
   private static final Map i;
   private static final Object[] o = new Object[29];
   private static final String[] q = new String[29];

   private _d(char var1, int var2, int var3) {
      long var4 = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      String var10003 = a<"k">(23902, 5694555227511351881L ^ var4);
      FC[] var10004 = new FC[b<"d">(3266, 7578795080685255576L ^ var4)];
      var10004[0] = new FC(a<"k">(354, 3561832188373350010L ^ var4), new lR(d<"æ">(-7536221819670951859L, var4), null, false));
      var10004[1] = new FC(a<"k">(17162, 2612526271568081924L ^ var4), new lR(d<"æ">(-7536364503561448332L, var4), null, false));
      var10004[2] = new FC(a<"k">(19336, 3550817630458084494L ^ var4), new lR(d<"æ">(-7534795176391901370L, var4), null, false));
      var10004[3] = new FC(a<"k">(3209, 6922537746919308161L ^ var4), new lR(d<"æ">(-7536364503561448332L, var4), null, false));
      var10004[4] = new FC(a<"k">(10377, 8309755064762638219L ^ var4), new lR(d<"æ">(-7536221819670951859L, var4), null, false));
      var10004[5] = new FC(
         a<"k">(26888, 4865137368249392652L ^ var4), new lR(d<"æ">(-7534724904291875535L, var4), a<"k">(9344, 5342511770600575887L ^ var4), false)
      );
      var10004[b<"d">(24500, 2650262734312810721L ^ var4)] = new FC(
         a<"k">(14232, 2706845235424264328L ^ var4), new lR(d<"æ">(-7534724904291875535L, var4), a<"k">(9344, 5342511770600575887L ^ var4), false)
      );
      var10004[b<"d">(23072, 6334891919033576830L ^ var4)] = new FC(
         a<"k">(28343, 7926024449775753661L ^ var4), new lR(d<"æ">(-7534795176391901370L, var4), null, false)
      );
      var10004[b<"d">(16065, 1660370546995120542L ^ var4)] = new FC(
         a<"k">(26656, 5213779432110907173L ^ var4), new lR(d<"æ">(-7536364503561448332L, var4), null, false)
      );
      var10004[b<"d">(1049, 1629900739624203076L ^ var4)] = new FC(
         a<"k">(18578, 3699938115972267923L ^ var4), new lR(d<"æ">(-7535244580908831309L, var4), a<"k">(28507, 722231461946742866L ^ var4), true)
      );
      var10004[b<"d">(12672, 6251938663397115600L ^ var4)] = new FC(
         a<"k">(32037, 8072171385134697009L ^ var4), new lR(d<"æ">(-7536364503561448332L, var4), null, false)
      );
      var10004[b<"d">(7307, 8472829315892145107L ^ var4)] = new FC(
         a<"k">(18428, 8439926364738810095L ^ var4), new lR(d<"æ">(-7536221819670951859L, var4), null, false)
      );
      var10004[b<"d">(12767, 8239003126454699657L ^ var4)] = new FC(
         a<"k">(9893, 7743455319917695411L ^ var4), new lR(d<"æ">(-7536221819670951859L, var4), null, false)
      );
      var10004[b<"d">(15783, 4593268878667795195L ^ var4)] = new FC(
         a<"k">(12690, 2960602609952032401L ^ var4), new lR(d<"æ">(-7536364503561448332L, var4), null, false)
      );
      var10004[b<"d">(565, 6786476867681645921L ^ var4)] = new FC(
         a<"k">(6492, 3659669085493603913L ^ var4), new lR(d<"æ">(-7536221819670951859L, var4), null, false)
      );
      var10004[b<"d">(2061, 4563351146757357385L ^ var4)] = new FC(
         a<"k">(20464, 1301516178822101217L ^ var4), new lR(d<"æ">(-7536221819670951859L, var4), null, false)
      );
      var10004[b<"d">(10252, 2910101952335404894L ^ var4)] = new FC(
         a<"k">(6255, 5407720270391521122L ^ var4), new lR(d<"æ">(-7536221819670951859L, var4), null, false)
      );
      var10004[b<"d">(8054, 4147389520161368111L ^ var4)] = new FC(
         a<"k">(18474, 4823231054971895590L ^ var4), new lR(d<"æ">(-7534724904291875535L, var4), a<"k">(9344, 5342511770600575887L ^ var4), false)
      );
      var10004[b<"d">(20853, 2732313480369514020L ^ var4)] = new FC(
         a<"k">(18784, 5093394014405820011L ^ var4), new lR(d<"æ">(-7536221819670951859L, var4), null, false)
      );
      var10004[b<"d">(5403, 1253880350880031308L ^ var4)] = new FC(
         a<"k">(3626, 1076262541124188458L ^ var4), new lR(d<"æ">(-7536221819670951859L, var4), null, false)
      );
      var10004[b<"d">(31360, 1893956667728924115L ^ var4)] = new FC(
         a<"k">(32750, 4469153244075280636L ^ var4), new lR(d<"æ">(-7536364503561448332L, var4), null, false)
      );
      var10004[b<"d">(9557, 2019277590593098254L ^ var4)] = new FC(
         a<"k">(28946, 3375120251091895829L ^ var4), new lR(d<"æ">(-7536364503561448332L, var4), null, false)
      );
      super(new QR(var10003, List.of(var10004), List.of()), Cw.class);
   }

   @Override
   public List<_A<?>> y() {
      long var1 = a ^ 83573190201757L;
      return List.of(d<"æ">(-3014564543176071100L, var1), d<"æ">(-3014355898212339365L, var1));
   }

   public boolean z(Cw param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_d.a J
      // 03: ldc2_w 56040387461869
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 385881249313522310
      // 0b: lload 3
      // 0c: invokedynamic n (JJ)I bsm=a/_d.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: iload 2
      // 14: iload 5
      // 16: ifeq 93
      // 19: tableswitch 181 0 19 105 181 181 181 125 181 181 181 181 181 181 132 139 181 146 153 160 181 167 174
      // 78: ldc2_w 385317938044630053
      // 7b: lload 3
      // 7c: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/_d.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: aload 1
      // 83: invokevirtual a/Cw.h ()Z
      // 86: goto 93
      // 89: ldc2_w 385317938044630053
      // 8c: lload 3
      // 8d: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/_d.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: athrow
      // 93: goto e3
      // 96: aload 1
      // 97: invokevirtual a/Cw.P ()Z
      // 9a: goto e3
      // 9d: aload 1
      // 9e: invokevirtual a/Cw.C ()Z
      // a1: goto e3
      // a4: aload 1
      // a5: invokevirtual a/Cw.V ()Z
      // a8: goto e3
      // ab: aload 1
      // ac: invokevirtual a/Cw.o ()Z
      // af: goto e3
      // b2: aload 1
      // b3: invokevirtual a/Cw.i ()Z
      // b6: goto e3
      // b9: aload 1
      // ba: invokevirtual a/Cw.w ()Z
      // bd: goto e3
      // c0: aload 1
      // c1: invokevirtual a/Cw.Q ()Z
      // c4: goto e3
      // c7: aload 1
      // c8: invokevirtual a/Cw.D ()Z
      // cb: goto e3
      // ce: aload 0
      // cf: iload 2
      // d0: ldc2_w 386699710371306105
      // d3: lload 3
      // d4: invokedynamic æ (JJ)La/f9; bsm=a/_d.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d9: ldc2_w 385236840728063948
      // dc: lload 3
      // dd: invokedynamic ÿ (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_d.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e2: athrow
      // e3: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public int W(Cw param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_d.a J
      // 03: ldc2_w 101557835847051
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -7909472392855634623
      // 0b: lload 3
      // 0c: invokedynamic n (JJ)I bsm=a/_d.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: iload 2
      // 14: iload 5
      // 16: ifne 4f
      // 19: lookupswitch 64 2 2 37 7 57
      // 34: ldc2_w -7908740728595553469
      // 37: lload 3
      // 38: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/_d.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 1
      // 3f: invokevirtual a/Cw.y ()I
      // 42: goto 4f
      // 45: ldc2_w -7908740728595553469
      // 48: lload 3
      // 49: invokedynamic n (Ljava/lang/Object;JJ)La/Pl; bsm=a/_d.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: goto 6e
      // 52: aload 1
      // 53: invokevirtual a/Cw.f ()I
      // 56: goto 6e
      // 59: aload 0
      // 5a: iload 2
      // 5b: ldc2_w -7909083568165979628
      // 5e: lload 3
      // 5f: invokedynamic æ (JJ)La/f9; bsm=a/_d.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: ldc2_w -7908659081053407062
      // 67: lload 3
      // 68: invokedynamic ÿ (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/_d.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 18): 19 a/Pl
   }

   public float I(Cw var1, int var2) {
      long var3 = a ^ 98886989647872L;
      throw d<"ÿ">(this, var2, d<"æ">(6320425939519431018L, var3), 6320179502537915681L, var3);
   }

   public CharSequence i(Cw var1, int var2) {
      long var3 = a ^ 98248318408275L;

      try {
         switch (var2) {
            case 1:
               return var1.b();
            case 2:
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            default:
               throw d<"ÿ">(this, var2, d<"æ">(1288940698501698302L, var3), 1289939831639538546L, var3);
            case 3:
               return var1.c();
            case 8:
               return var1.Z();
            case 10:
               return var1.I();
            case 13:
               return var1.i();
            case 20:
               return var1.E();
            case 21:
         }
      } catch (Pl var5) {
         throw d<"n">(var5, 1289866997840044187L, var3);
      }

      return var1.h();
   }

   public Object N(Cw var1, int var2) {
      long var3 = a ^ 100737587766433L;

      try {
         switch (var2) {
            case 5:
               return var1.V();
            case 6:
               return var1.r();
            case 9:
               return var1.z();
            case 17:
               return var1.I();
            default:
               throw d<"ÿ">(this, var2, d<"æ">(2527967355207047627L, var3), 2527869267814926720L, var3);
         }
      } catch (Pl var5) {
         throw d<"n">(var5, 2527792585187873385L, var3);
      }
   }

   static {
      long var31 = a ^ 77001858482605L;
      long var10001 = var31 ^ 38922373600967L;
      int var33 = (int)((var31 ^ 38922373600967L) >>> 48);
      int var34 = (int)((var31 ^ 38922373600967L) << 16 >>> 32);
      int var35 = (int)(var10001 << 48 >>> 48);
      b();
      Cipher var22;
      Cipher var10000 = var22 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var23 = 1; var23 < 8; var23++) {
         var10003[var23] = (byte)(var31 << var23 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var29 = new String[25];
      int var27 = 0;
      String var26 = "·£m\u0003\u0084_²vÆ7¡ßÃ\u00920·*\u009f_ä}Ð\bö\u0010GBåÎÍM«Ðx8\u000b\u0013p\nB¶\u0018Ç\u008ajö'#\u0082püàK¦1\\\u009c\u0088Y\u0092qz,gB4\u00102\u0011X'®tP\u0006\u0082\u009bßé«¦¾Õ\u0018z*\u0081T©¬nþ\u0088×JZ¤\u0012íÁY\u008bß\u008c\u001dê;]\u0010¤sÞÎ\u0000ìë¡nÌ³\u0091q\u0099}\u0090\u0018\u00079wfp]Z·\u009c@\u009dF\u008a]\nî/Åû×èþëÏ\u0010\u0084bVNSY!\u0018X\u009a\u0017t#h¯\u007f\u0010²8\u0082\u000b¯ÝÉ\u0094o¹Iß(Ñ>W Ì³\bö;¡½ðºÒBÙ\u0094B\u0091#\u0094åwÐ&gSY\u008bö\u0088\u0093hßS\u0080\u0010éÐÕ \u0087\u0095\u008ek\u007f5\u0094\u0093·\u0086i¶(Ríè\u001bºlÎ\u0017b\u0001¥\u0084¹}Æ\u008b\u007f+0Pm\u0097¯¥B(/ý85¢\u0018Bò\u0012m\u001f\u001d£h\u0010¯øÁp\u0090\u0099`\u0007\u009e¥\u009bØÐ /¢\u0010âyd\u0004]1¦\u0099\u0087¥\u0086?\u008e\u009e\u0084<\u0010o\u0086ãRi[}\u0006$8¸#\u0082\u008f\u001a= _Ò\u0081upVøà\u0093Ñ\u008d\u009f\u0095ð\u008ae§] ñ\u0091\u0002\u000eØ\u009aXUöùH\u0087¥\u0018Á£d \u000fùÛû;\u0016Éõ\u0094\u0082JlöÕtò9Çh& ¿V\u001f3`Ó\u0084øéø3%ÿ° \tÑ\u009bm\u0087L½Ù¨\u0002/\u001b\u0005|ec,\u0010rî\u0011(\u009d\b\\0ÄE\u001aæ:\u0086H'\u0018\u0005\u0086¤VÉr2Ûõ\u0083¼!\n\u009aÓ'\u0005(í¦Ù\u008c÷¨\u0010\u008a~Ä\u0005í¹LÎ>LT!\u0091ÓîÊ\u0018\u0016\u008b\u0090\u0081,\u0012z\u007f[\u0098£\f0d\u0015\u0086Q#}ûY6$\u000e ¸®\u001e&Me¤\u008a\u0086ðÉ»Ãyu\u0091t)d\u001f\u0018  Ï©û\\ZSê\u0098 ";
      int var28 = "·£m\u0003\u0084_²vÆ7¡ßÃ\u00920·*\u009f_ä}Ð\bö\u0010GBåÎÍM«Ðx8\u000b\u0013p\nB¶\u0018Ç\u008ajö'#\u0082püàK¦1\\\u009c\u0088Y\u0092qz,gB4\u00102\u0011X'®tP\u0006\u0082\u009bßé«¦¾Õ\u0018z*\u0081T©¬nþ\u0088×JZ¤\u0012íÁY\u008bß\u008c\u001dê;]\u0010¤sÞÎ\u0000ìë¡nÌ³\u0091q\u0099}\u0090\u0018\u00079wfp]Z·\u009c@\u009dF\u008a]\nî/Åû×èþëÏ\u0010\u0084bVNSY!\u0018X\u009a\u0017t#h¯\u007f\u0010²8\u0082\u000b¯ÝÉ\u0094o¹Iß(Ñ>W Ì³\bö;¡½ðºÒBÙ\u0094B\u0091#\u0094åwÐ&gSY\u008bö\u0088\u0093hßS\u0080\u0010éÐÕ \u0087\u0095\u008ek\u007f5\u0094\u0093·\u0086i¶(Ríè\u001bºlÎ\u0017b\u0001¥\u0084¹}Æ\u008b\u007f+0Pm\u0097¯¥B(/ý85¢\u0018Bò\u0012m\u001f\u001d£h\u0010¯øÁp\u0090\u0099`\u0007\u009e¥\u009bØÐ /¢\u0010âyd\u0004]1¦\u0099\u0087¥\u0086?\u008e\u009e\u0084<\u0010o\u0086ãRi[}\u0006$8¸#\u0082\u008f\u001a= _Ò\u0081upVøà\u0093Ñ\u008d\u009f\u0095ð\u008ae§] ñ\u0091\u0002\u000eØ\u009aXUöùH\u0087¥\u0018Á£d \u000fùÛû;\u0016Éõ\u0094\u0082JlöÕtò9Çh& ¿V\u001f3`Ó\u0084øéø3%ÿ° \tÑ\u009bm\u0087L½Ù¨\u0002/\u001b\u0005|ec,\u0010rî\u0011(\u009d\b\\0ÄE\u001aæ:\u0086H'\u0018\u0005\u0086¤VÉr2Ûõ\u0083¼!\n\u009aÓ'\u0005(í¦Ù\u008c÷¨\u0010\u008a~Ä\u0005í¹LÎ>LT!\u0091ÓîÊ\u0018\u0016\u008b\u0090\u0081,\u0012z\u007f[\u0098£\f0d\u0015\u0086Q#}ûY6$\u000e ¸®\u001e&Me¤\u008a\u0086ðÉ»Ãyu\u0091t)d\u001f\u0018  Ï©û\\ZSê\u0098 "
         .length();
      char var25 = 24;
      int var39 = -1;

      label81:
      while (true) {
         String var40 = var26.substring(++var39, var39 + var25);
         byte var46 = -1;

         while (true) {
            byte[] var30 = var22.doFinal(var40.getBytes("ISO-8859-1"));
            String var57 = a(var30).intern();
            switch (var46) {
               case 0:
                  var29[var27++] = var57;
                  if ((var39 += var25) >= var28) {
                     b = var29;
                     d = new ConcurrentHashMap();
                     i = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var31 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[17];
                     int var14 = 0;
                     String var15 = "\u0086\bz¯`+FÞs\u0017Ì\tuÎµ/^fµå V\u00107IBÙø|J/êÆ`{]\u0012ØY\u007fqJªî/ÄÐ¾Üäúó\u0014Ï)\u009e¢¨èX\u000bÍQ[±7äXÂ\u008b_¸¢\u009bª=þ±ÌZ\u00062E%\u0010¥ù±\n\u0092#(2-¢·\u001c\u0019\u0094t9'\u0007\"FvâL@\u001e\u0006¼±Þ§\u009a\u008d±«\u009c";
                     int var16 = "\u0086\bz¯`+FÞs\u0017Ì\tuÎµ/^fµå V\u00107IBÙø|J/êÆ`{]\u0012ØY\u007fqJªî/ÄÐ¾Üäúó\u0014Ï)\u009e¢¨èX\u000bÍQ[±7äXÂ\u008b_¸¢\u009bª=þ±ÌZ\u00062E%\u0010¥ù±\n\u0092#(2-¢·\u001c\u0019\u0094t9'\u0007\"FvâL@\u001e\u0006¼±Þ§\u009a\u008d±«\u009c"
                        .length();
                     byte var13 = 0;

                     label63:
                     while (true) {
                        byte var50 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var50, var13).getBytes("ISO-8859-1");
                        long[] var43 = var17;
                        int var51 = var14++;
                        long var61 = (var18[0] & 255L) << 56
                           | (var18[1] & 255L) << 48
                           | (var18[2] & 255L) << 40
                           | (var18[3] & 255L) << 32
                           | (var18[4] & 255L) << 24
                           | (var18[5] & 255L) << 16
                           | (var18[6] & 255L) << 8
                           | var18[7] & 255L;
                        byte var67 = -1;

                        while (true) {
                           long var19 = var61;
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
                           long var72 = (var21[0] & 255L) << 56
                              | (var21[1] & 255L) << 48
                              | (var21[2] & 255L) << 40
                              | (var21[3] & 255L) << 32
                              | (var21[4] & 255L) << 24
                              | (var21[5] & 255L) << 16
                              | (var21[6] & 255L) << 8
                              | var21[7] & 255L;
                           switch (var67) {
                              case 0:
                                 var43[var51] = var72;
                                 if (var13 >= var16) {
                                    g = var17;
                                    h = new ConcurrentHashMap();
                                    Cipher var1;
                                    var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var2 = 1; var2 < 8; var2++) {
                                       var10003[var2] = (byte)(var31 << var2 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long[] var0 = new long[22];
                                    int var4 = 0;
                                    String var5 = "\u008d\u009bÀ%þ³vy\u0013Äÿ\u009c\u0015qÂE(\u009cå\"e\u0084\u000eÉ\u001f©Ä\u001eÕçºÄëÚ\n>Ì\u0019[\u0011\u008fXÂ\u00858\u0018yñT\"\u009c\u0007X\u008a\u009b\u009a×Êâf´\u0086âÚÑ>Ëk\u0003ÏM\u0080\u007f\u009e&\tÏ\u000fµ6ÅØÑ\bêMs¬â\u0086\t\n\u008b2\u0082\u0094\u0010]ªÝéøcÒÑ¹-\u0087M±¸v\u001b\u009bW=\u0014\"'ÿ|j &¢¤\u0007`\u000b\u001bxþG\u0082L\u008c\u0017*í_RCûì¶»\u001f«\u0013\\ñÝ\u00154\u0098EoL¢\u00ad";
                                    int var6 = "\u008d\u009bÀ%þ³vy\u0013Äÿ\u009c\u0015qÂE(\u009cå\"e\u0084\u000eÉ\u001f©Ä\u001eÕçºÄëÚ\n>Ì\u0019[\u0011\u008fXÂ\u00858\u0018yñT\"\u009c\u0007X\u008a\u009b\u009a×Êâf´\u0086âÚÑ>Ëk\u0003ÏM\u0080\u007f\u009e&\tÏ\u000fµ6ÅØÑ\bêMs¬â\u0086\t\n\u008b2\u0082\u0094\u0010]ªÝéøcÒÑ¹-\u0087M±¸v\u001b\u009bW=\u0014\"'ÿ|j &¢¤\u0007`\u000b\u001bxþG\u0082L\u008c\u0017*í_RCûì¶»\u001f«\u0013\\ñÝ\u00154\u0098EoL¢\u00ad"
                                       .length();
                                    byte var3 = 0;

                                    label47:
                                    while (true) {
                                       byte var53 = var3;
                                       var3 += 8;
                                       byte[] var7 = var5.substring(var53, var3).getBytes("ISO-8859-1");
                                       long[] var45 = var0;
                                       int var54 = var4++;
                                       long var64 = (var7[0] & 255L) << 56
                                          | (var7[1] & 255L) << 48
                                          | (var7[2] & 255L) << 40
                                          | (var7[3] & 255L) << 32
                                          | (var7[4] & 255L) << 24
                                          | (var7[5] & 255L) << 16
                                          | (var7[6] & 255L) << 8
                                          | var7[7] & 255L;
                                       byte var70 = -1;

                                       while (true) {
                                          long var8 = var64;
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
                                          var72 = (var10[0] & 255L) << 56
                                             | (var10[1] & 255L) << 48
                                             | (var10[2] & 255L) << 40
                                             | (var10[3] & 255L) << 32
                                             | (var10[4] & 255L) << 24
                                             | (var10[5] & 255L) << 16
                                             | (var10[6] & 255L) << 8
                                             | var10[7] & 255L;
                                          switch (var70) {
                                             case 0:
                                                var45[var54] = var72;
                                                if (var3 >= var6) {
                                                   v = var0[10];
                                                   Q = var0[4];
                                                   M = var0[12];
                                                   u = var0[20];
                                                   x = var0[11];
                                                   p = var0[8];
                                                   K = var0[13];
                                                   r = var0[16];
                                                   j = var0[14];
                                                   c = var0[19];
                                                   O = var0[21];
                                                   F = var0[17];
                                                   Z = var0[5];
                                                   V = var0[15];
                                                   l = var0[3];
                                                   P = var0[7];
                                                   H = var0[6];
                                                   e = var0[1];
                                                   z = var0[9];
                                                   J = var0[18];
                                                   m = var0[2];
                                                   k = var0[0];
                                                   L = new _d((char)var33, var34, var35);
                                                   return;
                                                }
                                                break;
                                             default:
                                                var45[var54] = var72;
                                                if (var3 < var6) {
                                                   continue label47;
                                                }

                                                var5 = "\u0096!ù¿\u009b\u0089\u001c\b¡ÁZ*R\u008a\ræ";
                                                var6 = "\u0096!ù¿\u009b\u0089\u001c\b¡ÁZ*R\u008a\ræ".length();
                                                var3 = 0;
                                          }

                                          byte var55 = var3;
                                          var3 += 8;
                                          var7 = var5.substring(var55, var3).getBytes("ISO-8859-1");
                                          var45 = var0;
                                          var54 = var4++;
                                          var64 = (var7[0] & 255L) << 56
                                             | (var7[1] & 255L) << 48
                                             | (var7[2] & 255L) << 40
                                             | (var7[3] & 255L) << 32
                                             | (var7[4] & 255L) << 24
                                             | (var7[5] & 255L) << 16
                                             | (var7[6] & 255L) << 8
                                             | var7[7] & 255L;
                                          var70 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var43[var51] = var72;
                                 if (var13 < var16) {
                                    continue label63;
                                 }

                                 var15 = "Q\u0015Û\u008aî\u0083\u001e¿U\u00856¯ìXQz";
                                 var16 = "Q\u0015Û\u008aî\u0083\u001e¿U\u00856¯ìXQz".length();
                                 var13 = 0;
                           }

                           byte var52 = var13;
                           var13 += 8;
                           var18 = var15.substring(var52, var13).getBytes("ISO-8859-1");
                           var43 = var17;
                           var51 = var14++;
                           var61 = (var18[0] & 255L) << 56
                              | (var18[1] & 255L) << 48
                              | (var18[2] & 255L) << 40
                              | (var18[3] & 255L) << 32
                              | (var18[4] & 255L) << 24
                              | (var18[5] & 255L) << 16
                              | (var18[6] & 255L) << 8
                              | var18[7] & 255L;
                           var67 = 0;
                        }
                     }
                  }

                  var25 = var26.charAt(var39);
                  break;
               default:
                  var29[var27++] = var57;
                  if ((var39 += var25) < var28) {
                     var25 = var26.charAt(var39);
                     continue label81;
                  }

                  var26 = "N¦\u0095ª{à\"W£ã:l\u0082YËÀ\u008d©ÎðÇ=#ÙX$)\u0088ÑSãG\u0010á¤6C\u0007É2C¦)\u008a\tT0\u0097$";
                  var28 = "N¦\u0095ª{à\"W£ã:l\u0082YËÀ\u008d©ÎðÇ=#ÙX$)\u0088ÑSãG\u0010á¤6C\u0007É2C¦)\u008a\tT0\u0097$".length();
                  var25 = ' ';
                  var39 = -1;
            }

            var40 = var26.substring(++var39, var39 + var25);
            var46 = 0;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 8298;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = d.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])f.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/_d", var11);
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
      var10000 = d.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/_d" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 24638;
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
      long var5 = g[var3];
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
         throw new RuntimeException("a/_d", var15);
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
         throw new RuntimeException("a/_d" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (q[var4] != null) {
         return var4;
      }

      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 16;
         case 1 -> 12;
         case 2 -> 60;
         case 3 -> 4;
         case 4 -> 61;
         case 5 -> 53;
         case 6 -> 59;
         case 7 -> 34;
         case 8 -> 30;
         case 9 -> 33;
         case 10 -> 22;
         case 11 -> 43;
         case 12 -> 1;
         case 13 -> 0;
         case 14 -> 8;
         case 15 -> 62;
         case 16 -> 37;
         case 17 -> 15;
         case 18 -> 41;
         case 19 -> 28;
         case 20 -> 7;
         case 21 -> 31;
         case 22 -> 42;
         case 23 -> 9;
         case 24 -> 26;
         case 25 -> 19;
         case 26 -> 24;
         case 27 -> 63;
         case 28 -> 46;
         case 29 -> 35;
         case 30 -> 47;
         case 31 -> 11;
         case 32 -> 17;
         case 33 -> 39;
         case 34 -> 49;
         case 35 -> 29;
         case 36 -> 2;
         case 37 -> 14;
         case 38 -> 45;
         case 39 -> 57;
         case 40 -> 36;
         case 41 -> 25;
         case 42 -> 32;
         case 43 -> 6;
         case 44 -> 13;
         case 45 -> 23;
         case 46 -> 3;
         case 47 -> 44;
         case 48 -> 18;
         case 49 -> 20;
         case 50 -> 40;
         case 51 -> 27;
         case 52 -> 50;
         case 53 -> 54;
         case 54 -> 55;
         case 55 -> 5;
         case 56 -> 21;
         case 57 -> 58;
         case 58 -> 51;
         case 59 -> 52;
         case 60 -> 10;
         case 61 -> 56;
         case 62 -> 38;
         default -> 48;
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

      q[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      o[0] = "\u007f6~-";
      o[1] = "O=\u0013\u001d";
      o[2] = int.class;
      q[2] = "java/lang/Integer";
      o[3] = boolean.class;
      q[3] = "java/lang/Boolean";
      o[4] = "\u001cD.+\u0001\u0004\u0017K?d`\n\u001c@;>";
      o[5] = "\u007f7QE9\u007ft8@\nT{t$tAffp8DA";
      o[6] = float.class;
      q[6] = "java/lang/Float";
      o[7] = "gA?B";
      o[8] = "\u001b_\u000b{i\u000b\u0010P\u001a4\u0015\u0012\u001fJ\u0014w\"\"\t]\u0018j3\u000e\u001eP";
      o[9] = "8^wa";
      o[10] = "\u0014'x|";
      o[11] = "Tc\bl";
      o[12] = "VrZW \tT\"\u0017HA4kt]\u0016<\b\u000bv\r[#";
      o[13] = "l?\u001d\u001d`Yr>P{Z?7m\u001fJu]ttX\u001e\u0005\u0006abM\u0007zZjtC{<Phi\\\u0004`[~g ";
      o[14] = "S\"\b\u0019UMQrE\u00064Tn$\u000fXIL\u000e&_\u0015V";
      o[15] = "L96c4\r\u000f q7D\u000buif4)\u0013\n5m\"'o";
      o[16] = "<d8\r#|:8&\u0005S9\u0003kw\u0003\"1>m+\u001d*";
      o[17] = "xV/t&wfWb\u00121\u0011#\u0004-#3s`\u001djwC(u\u000b\u007fn<t~\u001dq\u0012yw\u007fT(j;q\u007fT\u0012";
      o[18] = "\rO$E\u0017RNVc\u0011gt4\u001ft\u0012\nLKC\u007f\u0004\u00040";
      o[19] = "WfTuNX\bmB212h K(\n\u0017X\u007f@>M";
      o[20] = "uBXvoUw\u0012\u0015i\u000e^HD_7sT(F\u000fzl";
      o[21] = "t.A8_zv~\f'>YI(FyC{)*\u00164\\";
      o[22] = "CT\u001d\b/ZA\u0004P\u0017NU~R\u001aI3[\u001ePJ\u0004,";
      o[23] = "a#r\u0001#=\u007f\"?g\u0007[:qpV69yh7\u0002Fbl~\"\u001b9>gh,gz5c's]-:{\u007fO";
      o[24] = "_\u0014<0L4A\u0015qVHR\u0004F>gY0G_y3)kRIl*V7Y_bV\u0012*\u0000H1*J*\\V\u0001";
      o[25] = "4G14\u0003W*F|R 1o\u00153c\u0016S,\ft7f\b9\u001aa.\u0019T2\foR]]6\u0017t<\f_+D\f";
      o[26] = "[_%g/5E^h\u0001#S\u0007\u0007|s*\"@\u0002egJmZ\u0000ja;*_\u0019~\u0001";
      o[27] = "5@E\u001dv6+A\b{pPn\u0014\u001e\u0016o/2\u001f\b\u0018\u0013mlG\u0005\u001aso<\n\u001a{-k1\u0014GCxm+Gx";
      o[28] = "\u00036X|Pu\u0001f\u0015c1_>0_=Lt^2\u000fpS";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = o[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(q[var4], false, _d.class.getClassLoader());
            o[var4] = var5;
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
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = q[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            o[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  o[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(342714148362216L, 0L);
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
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = q[var4];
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
            o[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(342714148362216L, 0L);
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
                  o[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(342714148362216L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 224 && var8 != 186 && var8 != 230 && var8 != 'B') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)o[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 255) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'n') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)o[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 224) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 186) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 230) {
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
         throw new RuntimeException("a/_d" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
