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

public class X5 extends PC<CEN> {
   public static final X5 M;
   private static final long a = odd.cJ(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[28];
   private static final String[] g = new String[28];

   private X5(int var1, long var2) {
      long var4 = ((long)var1 << 32 | var2 << 32 >>> 32) ^ a;
      super(
         new ma(
            a<"o">(805, 1562877647446087488L ^ var4),
            List.of(
               new CNr(
                  a<"o">(26354, 454293022375703190L ^ var4),
                  new lR(b<"Þ">(-1036292285321291401L, var4), a<"o">(26382, 1371478241464677223L ^ var4), false),
                  false
               ),
               new CNr(
                  a<"o">(13341, 5799761352390320245L ^ var4),
                  new lR(b<"Þ">(-1036292285321291401L, var4), a<"o">(27904, 4560294783666420070L ^ var4), false),
                  false
               ),
               new CNr(a<"o">(5635, 7078796074489774701L ^ var4), new lR(b<"Þ">(-1036346192844076575L, var4), null, false), true),
               new CNr(
                  a<"o">(1758, 4553569111778300594L ^ var4),
                  new lR(b<"Þ">(-1036292285321291401L, var4), a<"o">(26568, 901359862154752937L ^ var4), false),
                  false
               ),
               new CNr(
                  a<"o">(31674, 1885056915123892183L ^ var4),
                  new lR(b<"Þ">(-1036292285321291401L, var4), a<"o">(26568, 901359862154752937L ^ var4), false),
                  false
               )
            ),
            List.of(
               new Fn(
                  a<"o">(20107, 77502249923992299L ^ var4),
                  List.of(new lR(b<"Þ">(-1036346192844076575L, var4), null, false), new lR(b<"Þ">(-1036346192844076575L, var4), null, false))
               ),
               new Fn(a<"o">(30084, 3716937135124406758L ^ var4), List.of()),
               new Fn(a<"o">(20559, 1405774311704249376L ^ var4), List.of(new lR(b<"Þ">(-1036346192844076575L, var4), null, false))),
               new Fn(a<"o">(7075, 2484178912212586441L ^ var4), List.of(new lR(b<"Þ">(-1036346192844076575L, var4), null, false))),
               new Fn(
                  a<"o">(27516, 7142833351760543511L ^ var4),
                  List.of(new lR(b<"Þ">(-1036346192844076575L, var4), null, false), new lR(b<"Þ">(-1036346192844076575L, var4), null, false))
               ),
               new Fn(a<"o">(31874, 1765030920469637349L ^ var4), List.of(new lR(b<"Þ">(-1036346192844076575L, var4), null, false)))
            ),
            List.of()
         ),
         CEN.class
      );
   }

   @Override
   public List<_A<?>> s() {
      long var1 = a ^ 11743756815725L;
      return List.of(b<"Þ">(8393554263809897379L, var1), b<"Þ">(8393834794737487092L, var1), b<"Þ">(8393730352941039009L, var1));
   }

   public HQ O(CEN var1, int var2) {
      long var3 = a ^ 68914895378970L;

      try {
         switch (var2) {
            case 0:
               return var1.D;
            case 1:
               return var1.f;
            case 2:
               return var1.r;
            case 3:
               return var1.X;
            case 4:
               return var1.m;
            default:
               throw b<"S">(this, var2, -6698227806460814813L, var3);
         }
      } catch (Pl var5) {
         throw b<"ù">(var5, -6698531779255854017L, var3);
      }
   }

   public void L(CEN param1, int param2, DA param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/X5.a J
      // 003: ldc2_w 87495684952449
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 66429382817885
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 100471096746581
      // 016: lxor
      // 017: lstore 8
      // 019: dup2
      // 01a: ldc2_w 84235526314508
      // 01d: lxor
      // 01e: lstore 10
      // 020: dup2
      // 021: ldc2_w 16638818587160
      // 024: lxor
      // 025: lstore 12
      // 027: dup2
      // 028: ldc2_w 50788364089360
      // 02b: lxor
      // 02c: lstore 14
      // 02e: dup2
      // 02f: ldc2_w 122934857512105
      // 032: lxor
      // 033: lstore 16
      // 035: pop2
      // 036: ldc2_w -1688515709479929863
      // 039: lload 4
      // 03b: invokedynamic ù (JJ)Ljava/lang/String; bsm=a/X5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: astore 18
      // 042: iload 2
      // 043: tableswitch 413 0 5 37 117 155 213 273 353
      // 068: aload 1
      // 069: aload 3
      // 06a: bipush 0
      // 06b: ldc2_w -1688842722132034643
      // 06e: lload 4
      // 070: invokedynamic S (Ljava/lang/Object;IJJ)I bsm=a/X5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: aload 3
      // 076: bipush 1
      // 077: ldc2_w -1688842722132034643
      // 07a: lload 4
      // 07c: invokedynamic S (Ljava/lang/Object;IJJ)I bsm=a/X5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: lload 12
      // 083: dup2_x1
      // 084: pop2
      // 085: bipush 3
      // 086: anewarray 200
      // 089: dup_x1
      // 08a: swap
      // 08b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 08e: bipush 2
      // 08f: swap
      // 090: aastore
      // 091: dup_x2
      // 092: dup_x2
      // 093: pop
      // 094: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 097: bipush 1
      // 098: swap
      // 099: aastore
      // 09a: dup_x1
      // 09b: swap
      // 09c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 09f: bipush 0
      // 0a0: swap
      // 0a1: aastore
      // 0a2: invokevirtual a/CEN.d ([Ljava/lang/Object;)V
      // 0a5: aload 18
      // 0a7: ifnull 1f8
      // 0aa: goto 0b8
      // 0ad: ldc2_w -1688434345294342236
      // 0b0: lload 4
      // 0b2: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/X5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: athrow
      // 0b8: aload 1
      // 0b9: lload 10
      // 0bb: bipush 1
      // 0bc: anewarray 200
      // 0bf: dup_x2
      // 0c0: dup_x2
      // 0c1: pop
      // 0c2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c5: bipush 0
      // 0c6: swap
      // 0c7: aastore
      // 0c8: invokevirtual a/CEN.T ([Ljava/lang/Object;)V
      // 0cb: aload 18
      // 0cd: ifnull 1f8
      // 0d0: goto 0de
      // 0d3: ldc2_w -1688434345294342236
      // 0d6: lload 4
      // 0d8: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/X5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: aload 1
      // 0df: aload 3
      // 0e0: bipush 0
      // 0e1: ldc2_w -1688842722132034643
      // 0e4: lload 4
      // 0e6: invokedynamic S (Ljava/lang/Object;IJJ)I bsm=a/X5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: lload 6
      // 0ed: bipush 2
      // 0ee: anewarray 200
      // 0f1: dup_x2
      // 0f2: dup_x2
      // 0f3: pop
      // 0f4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f7: bipush 1
      // 0f8: swap
      // 0f9: aastore
      // 0fa: dup_x1
      // 0fb: swap
      // 0fc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ff: bipush 0
      // 100: swap
      // 101: aastore
      // 102: invokevirtual a/CEN.A ([Ljava/lang/Object;)V
      // 105: aload 18
      // 107: ifnull 1f8
      // 10a: goto 118
      // 10d: ldc2_w -1688434345294342236
      // 110: lload 4
      // 112: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/X5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: aload 1
      // 119: aload 3
      // 11a: bipush 0
      // 11b: ldc2_w -1688842722132034643
      // 11e: lload 4
      // 120: invokedynamic S (Ljava/lang/Object;IJJ)I bsm=a/X5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: lload 14
      // 127: dup2_x1
      // 128: pop2
      // 129: bipush 2
      // 12a: anewarray 200
      // 12d: dup_x1
      // 12e: swap
      // 12f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 132: bipush 1
      // 133: swap
      // 134: aastore
      // 135: dup_x2
      // 136: dup_x2
      // 137: pop
      // 138: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13b: bipush 0
      // 13c: swap
      // 13d: aastore
      // 13e: invokevirtual a/CEN.r ([Ljava/lang/Object;)V
      // 141: aload 18
      // 143: ifnull 1f8
      // 146: goto 154
      // 149: ldc2_w -1688434345294342236
      // 14c: lload 4
      // 14e: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/X5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: athrow
      // 154: aload 1
      // 155: aload 3
      // 156: bipush 0
      // 157: ldc2_w -1688842722132034643
      // 15a: lload 4
      // 15c: invokedynamic S (Ljava/lang/Object;IJJ)I bsm=a/X5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: lload 8
      // 163: dup2_x1
      // 164: pop2
      // 165: aload 3
      // 166: bipush 1
      // 167: ldc2_w -1688842722132034643
      // 16a: lload 4
      // 16c: invokedynamic S (Ljava/lang/Object;IJJ)I bsm=a/X5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: bipush 3
      // 172: anewarray 200
      // 175: dup_x1
      // 176: swap
      // 177: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 17a: bipush 2
      // 17b: swap
      // 17c: aastore
      // 17d: dup_x1
      // 17e: swap
      // 17f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 182: bipush 1
      // 183: swap
      // 184: aastore
      // 185: dup_x2
      // 186: dup_x2
      // 187: pop
      // 188: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 18b: bipush 0
      // 18c: swap
      // 18d: aastore
      // 18e: invokevirtual a/CEN.p ([Ljava/lang/Object;)V
      // 191: aload 18
      // 193: ifnull 1f8
      // 196: goto 1a4
      // 199: ldc2_w -1688434345294342236
      // 19c: lload 4
      // 19e: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/X5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: athrow
      // 1a4: aload 1
      // 1a5: aload 3
      // 1a6: bipush 0
      // 1a7: ldc2_w -1688842722132034643
      // 1aa: lload 4
      // 1ac: invokedynamic S (Ljava/lang/Object;IJJ)I bsm=a/X5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: lload 16
      // 1b3: dup2_x1
      // 1b4: pop2
      // 1b5: bipush 2
      // 1b6: anewarray 200
      // 1b9: dup_x1
      // 1ba: swap
      // 1bb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1be: bipush 1
      // 1bf: swap
      // 1c0: aastore
      // 1c1: dup_x2
      // 1c2: dup_x2
      // 1c3: pop
      // 1c4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c7: bipush 0
      // 1c8: swap
      // 1c9: aastore
      // 1ca: invokevirtual a/CEN.N ([Ljava/lang/Object;)V
      // 1cd: aload 18
      // 1cf: ifnull 1f8
      // 1d2: goto 1e0
      // 1d5: ldc2_w -1688434345294342236
      // 1d8: lload 4
      // 1da: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/X5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: athrow
      // 1e0: aload 0
      // 1e1: iload 2
      // 1e2: ldc2_w -1688297567532076172
      // 1e5: lload 4
      // 1e7: invokedynamic S (Ljava/lang/Object;IJJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/X5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: athrow
      // 1ed: ldc2_w -1688434345294342236
      // 1f0: lload 4
      // 1f2: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/X5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: athrow
      // 1f8: return
      // try (34 -> 74): 75 a/Pl
      // try (36 -> 93): 94 a/Pl
      // try (79 -> 123): 124 a/Pl
      // try (98 -> 155): 156 a/Pl
      // try (128 -> 198): 199 a/Pl
      // try (160 -> 230): 231 a/Pl
      // try (203 -> 241): 241 a/Pl
   }

   public Object k(CEN var1, int var2) {
      long var3 = a ^ 1810361637544L;
      throw b<"S">(this, var2, 2574882102198051822L, var3);
   }

   static {
      long var9 = a ^ 75628631331586L;
      int var11 = (int)((var9 ^ 21369864675994L) >>> 32);
      long var12 = (var9 ^ 21369864675994L) << 32 >>> 32;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[15];
      int var5 = 0;
      String var4 = "\u008f9ó¾ÞNUy\u0097\u001c\u000bW\u0006Ì1\u0090\u0010\u0099ÊOÁÙ»mÓ1\u008b|K¸\u0098\u001dû\u0010*z\u0010\u0018\"!\b¬\"W\u001e\u001c\u0085*â^\u0010n»õÛô(ócÎ\u009bmL'®EÂ\u0010ãýú\u009fN\u001a\u001a\u001a\u0098.êFè\u0088Ë<\u0018?SýÈÄãWÞÝ\u0003MAAM@\n\u007fhLþ\u0084\u009dÛs\u0010:\u0099\u0087ê4SÉg§yÙ\u0086#N\u0017\u0096\u0010u\u0011\u0091\u0019ø§L\u0004H«@PeÔq\u0080 \u009a6\u0096\b\u001cHõU\u0086x\u0018\reNüyD\u001a\u009b`1\u001cqç\u0099(d\u009b\u0006ú\u0091¦(\tRí\u0085\u000ewO\u000e®\u0080EÉó÷\u008dÅd»T}«Ø](\u008bsÈ¸¯_+$(ú\u0012¥h£vz -\u009eM\nìY\u007fâè\u0091\u0001\u0085\u0018ù°6\u001fh\u0002Ø%\u009aô\u008fg\u001bæ¿Z\u000b¶ò\u0018\u009b.Gä 5¸j)WrJNrP\u0091÷Þ guÆ\u008d~\u0010@T\u0088`ù\u0003Ä½fq¹¾ñô×\u0016";
      int var6 = "\u008f9ó¾ÞNUy\u0097\u001c\u000bW\u0006Ì1\u0090\u0010\u0099ÊOÁÙ»mÓ1\u008b|K¸\u0098\u001dû\u0010*z\u0010\u0018\"!\b¬\"W\u001e\u001c\u0085*â^\u0010n»õÛô(ócÎ\u009bmL'®EÂ\u0010ãýú\u009fN\u001a\u001a\u001a\u0098.êFè\u0088Ë<\u0018?SýÈÄãWÞÝ\u0003MAAM@\n\u007fhLþ\u0084\u009dÛs\u0010:\u0099\u0087ê4SÉg§yÙ\u0086#N\u0017\u0096\u0010u\u0011\u0091\u0019ø§L\u0004H«@PeÔq\u0080 \u009a6\u0096\b\u001cHõU\u0086x\u0018\reNüyD\u001a\u009b`1\u001cqç\u0099(d\u009b\u0006ú\u0091¦(\tRí\u0085\u000ewO\u000e®\u0080EÉó÷\u008dÅd»T}«Ø](\u008bsÈ¸¯_+$(ú\u0012¥h£vz -\u009eM\nìY\u007fâè\u0091\u0001\u0085\u0018ù°6\u001fh\u0002Ø%\u009aô\u008fg\u001bæ¿Z\u000b¶ò\u0018\u009b.Gä 5¸j)WrJNrP\u0091÷Þ guÆ\u008d~\u0010@T\u0088`ù\u0003Ä½fq¹¾ñô×\u0016"
         .length();
      char var3 = 16;
      int var15 = -1;

      label27:
      while (true) {
         String var16 = var4.substring(++var15, var15 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var16.getBytes("ISO-8859-1"));
            String var22 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var22;
                  if ((var15 += var3) >= var6) {
                     b = var7;
                     c = new ConcurrentHashMap();
                     M = new X5(var11, var12);
                     return;
                  }

                  var3 = var4.charAt(var15);
                  break;
               default:
                  var7[var5++] = var22;
                  if ((var15 += var3) < var6) {
                     var3 = var4.charAt(var15);
                     continue label27;
                  }

                  var4 = "p\u0090íRÛ\u00050\u001bã\u0015¥\u0015Ë`DâßJ\u0006Ú{>\u0083u\u0010iSÃè\u0015\u00876§\u0018ñq\f×R\tÈ";
                  var6 = "p\u0090íRÛ\u00050\u001bã\u0015¥\u0015Ë`DâßJ\u0006Ú{>\u0083u\u0010iSÃè\u0015\u00876§\u0018ñq\f×R\tÈ".length();
                  var3 = 24;
                  var15 = -1;
            }

            var16 = var4.substring(++var15, var15 + var3);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 26100;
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
         throw new RuntimeException("a/X5", var11);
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
         throw new RuntimeException("a/X5" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 54;
         case 1 -> 39;
         case 2 -> 57;
         case 3 -> 10;
         case 4 -> 6;
         case 5 -> 12;
         case 6 -> 60;
         case 7 -> 37;
         case 8 -> 15;
         case 9 -> 7;
         case 10 -> 42;
         case 11 -> 43;
         case 12 -> 23;
         case 13 -> 52;
         case 14 -> 53;
         case 15 -> 17;
         case 16 -> 35;
         case 17 -> 19;
         case 18 -> 59;
         case 19 -> 58;
         case 20 -> 41;
         case 21 -> 11;
         case 22 -> 56;
         case 23 -> 49;
         case 24 -> 4;
         case 25 -> 3;
         case 26 -> 24;
         case 27 -> 18;
         case 28 -> 27;
         case 29 -> 29;
         case 30 -> 0;
         case 31 -> 8;
         case 32 -> 26;
         case 33 -> 14;
         case 34 -> 28;
         case 35 -> 16;
         case 36 -> 5;
         case 37 -> 2;
         case 38 -> 46;
         case 39 -> 36;
         case 40 -> 32;
         case 41 -> 9;
         case 42 -> 51;
         case 43 -> 13;
         case 44 -> 33;
         case 45 -> 48;
         case 46 -> 20;
         case 47 -> 44;
         case 48 -> 55;
         case 49 -> 21;
         case 50 -> 61;
         case 51 -> 40;
         case 52 -> 45;
         case 53 -> 38;
         case 54 -> 22;
         case 55 -> 25;
         case 56 -> 47;
         case 57 -> 31;
         case 58 -> 30;
         case 59 -> 1;
         case 60 -> 62;
         case 61 -> 34;
         case 62 -> 50;
         default -> 63;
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
      f[0] = "8Qb\u0015";
      f[1] = "y\u001f\t}\u0015";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "\u0013(c\t";
      f[4] = void.class;
      g[4] = "java/lang/Void";
      f[5] = "wP\u000e>a\u0015|_\u001fq\u0000\u001bwT\u001b+";
      f[6] = "X\u000e.H";
      f[7] = "r>#2i\u001cy12}\u000e\u001e|:-\u001c2\u0004W9\u0017<2\u001e|,\u0010+$\u0015h+<<)";
      f[8] = "Vm\u0016o";
      f[9] = "}\u001ck~";
      f[10] = "x\t\r\u0011";
      f[11] = ".-\t%";
      f[12] = ">\u0000.e";
      f[13] = "pA\u001f>q}{N\u000eq\fehI\u00078";
      f[14] = "Eu\u0001P1;J&J4GV^?\tKd3\\s\u0006490]4\u0006XioP}8\ty4\u0011&\u0007Fr,RM";
      f[15] = "~B\u007fk\u000bH3\\#nhjA\u0019|7SG-TbkV";
      f[16] = "':F\\~d(i\r8%\t{d\u0002Aqe+;\u000f\bO4\"iGH73+9\u001a8";
      f[17] = "\u0013\u0019f>%ATF9;\u001bG)\u001c`|b\u0010EL?q+.\u0010C{x%B@\u001cv1\u001b";
      f[18] = "lGmo\u0013OiHb.qJS\u0007ce\nU+\u0002ljK";
      f[19] = "\u001d\u001fL\u007f02W]\n=J\u0015-W\txp/J\u001dK>2";
      f[20] = "|QX)p\u001es\u0002\u0013M(s'\u0016\u000b.\"\ba\bQvAMf\u0003\u0002.:\u000bxYZM";
      f[21] = "\u0002\u007f\u001e\u001a@6\u00003\u0011eNSMhB\u0018Ui\u0001=EX$";
      f[22] = "ounc>U`&%\u0007A83+*~1Tct'7\u000f\u0005j&oww\u0002cv2\u0007";
      f[23] = "\u0006-m\u0001y#\t~&e\fN\u001dge\u001a,+\u001f+jeq(\u001elj\t!w\u0013%T_t.\\+;\u0018+qY\u0015o\b&wY\u007f$Xr-c";
      f[24] = "\u0003\u0012Pc=\u0006M\u0012['O\u0006?SD5p\u001fT\u001dD>4";
      f[25] = "l\u0002$e\u0012\u0012\"\u0002/!`:PC03_\u000b;\r08\u001b";
      f[26] = "(\u0010\u0013Ac@'CX%1-3Z\u001bZ6H1\u0016\u0014%kK0Q\u0014I;\u0014=\u0018*\u001e-\\.Q\u0016\u001ahFt(";
      f[27] = "\u001deA\t^_\u00126\nm72A;\u0005\u0014Q^\u0011d\b]o\u000f\u00186@\u001d\u0017\b\u0011f\u001dm";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, X5.class.getClassLoader());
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
            var12 = f(397664883438481L, 0L);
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
            var23 = f(397664883438481L, 0L);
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
            var23 = f(397664883438481L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'g' && var8 != 221 && var8 != 222 && var8 != 227) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'S') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 249) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'g') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 221) {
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
         throw new RuntimeException("a/X5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
