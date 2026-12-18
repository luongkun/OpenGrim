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

public class AL extends AI {
   private final bZ Z;
   private final ri T;
   private final ri k;
   private final ri x;
   private final ri M;
   private final b0 I;
   private final bA K;
   private static final long a = odd.SD(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[7];
   private static final String[] j = new String[7];

   public AL(xr var1) {
      long var2 = a ^ 95676373039734L;
      int[] var10002 = new int[b<"i">(237, 6034915186496829530L ^ var2)];
      var10002[0] = b<"i">(6061, 7742893919582088979L ^ var2);
      var10002[1] = b<"i">(11263, 3184848647285887815L ^ var2);
      var10002[2] = b<"i">(29858, 8429400801735969792L ^ var2);
      var10002[3] = b<"i">(7108, 7912462200551596923L ^ var2);
      var10002[4] = b<"i">(28403, 7825141871173998170L ^ var2);
      var10002[5] = b<"i">(24444, 5508141310709082060L ^ var2);
      var10002[b<"i">(26670, 762474743396241551L ^ var2)] = b<"i">(7641, 6149820197050508652L ^ var2);
      var10002[b<"i">(283, 1547013639918090680L ^ var2)] = b<"i">(1805, 369037560155307938L ^ var2);
      var10002[b<"i">(18203, 3718728041396060077L ^ var2)] = b<"i">(24444, 5508141310709082060L ^ var2);
      var10002[b<"i">(4074, 8635675183781803865L ^ var2)] = b<"i">(4707, 6860474303116667610L ^ var2);
      var10002[b<"i">(19867, 5358141449352525105L ^ var2)] = b<"i">(28403, 7825141871173998170L ^ var2);
      var10002[b<"i">(25620, 589099739120114856L ^ var2)] = b<"i">(29858, 8429400801735969792L ^ var2);
      super(var1, N9.N(var10002));
      this.Z = new bZ(
         N9.N(
            new int[]{
               b<"i">(898, 6749519366111820578L ^ var2),
               b<"i">(1805, 369037560155307938L ^ var2),
               b<"i">(11155, 1502208510287434542L ^ var2),
               b<"i">(29858, 8429400801735969792L ^ var2)
            }
         )
      );
      this.T = new ri(
         this.Z,
         N9.N(new int[]{b<"i">(25353, 4170328702358690738L ^ var2), b<"i">(23831, 6279388971291420091L ^ var2), b<"i">(23831, 6279388971291420091L ^ var2)})
      );
      bZ var10003 = this.Z;
      int[] var10004 = new int[b<"i">(283, 1547013639918090680L ^ var2)];
      var10004[0] = b<"i">(10632, 7900782908692123962L ^ var2);
      var10004[1] = b<"i">(29858, 8429400801735969792L ^ var2);
      var10004[2] = b<"i">(27078, 896129041728311649L ^ var2);
      var10004[3] = b<"i">(29793, 3468403239891406020L ^ var2);
      var10004[4] = b<"i">(1805, 369037560155307938L ^ var2);
      var10004[5] = b<"i">(19916, 6077378349717435745L ^ var2);
      var10004[b<"i">(26670, 762474743396241551L ^ var2)] = b<"i">(28403, 7825141871173998170L ^ var2);
      this.k = new ri(var10003, N9.N(var10004));
      var10003 = this.Z;
      var10004 = new int[b<"i">(17027, 2983661794609216055L ^ var2)];
      var10004[0] = b<"i">(16092, 3435913354054256244L ^ var2);
      var10004[1] = b<"i">(29793, 3468403239891406020L ^ var2);
      var10004[2] = b<"i">(29858, 8429400801735969792L ^ var2);
      var10004[3] = b<"i">(8706, 8406363904299817651L ^ var2);
      var10004[4] = b<"i">(24607, 4283763958183008436L ^ var2);
      var10004[5] = b<"i">(24710, 5535925207103707176L ^ var2);
      var10004[b<"i">(26670, 762474743396241551L ^ var2)] = b<"i">(24607, 4283763958183008436L ^ var2);
      var10004[b<"i">(283, 1547013639918090680L ^ var2)] = b<"i">(29858, 8429400801735969792L ^ var2);
      var10004[b<"i">(18203, 3718728041396060077L ^ var2)] = b<"i">(11155, 1502208510287434542L ^ var2);
      var10004[b<"i">(4074, 8635675183781803865L ^ var2)] = b<"i">(24444, 5508141310709082060L ^ var2);
      var10004[b<"i">(19867, 5358141449352525105L ^ var2)] = b<"i">(16092, 3435913354054256244L ^ var2);
      var10004[b<"i">(25620, 589099739120114856L ^ var2)] = b<"i">(23831, 6279388971291420091L ^ var2);
      var10004[b<"i">(237, 6034915186496829530L ^ var2)] = b<"i">(1805, 369037560155307938L ^ var2);
      var10004[b<"i">(31620, 4944652833414415138L ^ var2)] = b<"i">(11263, 3184848647285887815L ^ var2);
      var10004[b<"i">(13429, 8954789680686419153L ^ var2)] = b<"i">(28403, 7825141871173998170L ^ var2);
      this.x = new ri(var10003, N9.N(var10004));
      var10003 = this.Z;
      var10004 = new int[b<"i">(17027, 2983661794609216055L ^ var2)];
      var10004[0] = b<"i">(16092, 3435913354054256244L ^ var2);
      var10004[1] = b<"i">(29793, 3468403239891406020L ^ var2);
      var10004[2] = b<"i">(29858, 8429400801735969792L ^ var2);
      var10004[3] = b<"i">(8706, 8406363904299817651L ^ var2);
      var10004[4] = b<"i">(24607, 4283763958183008436L ^ var2);
      var10004[5] = b<"i">(24710, 5535925207103707176L ^ var2);
      var10004[b<"i">(26670, 762474743396241551L ^ var2)] = b<"i">(24607, 4283763958183008436L ^ var2);
      var10004[b<"i">(283, 1547013639918090680L ^ var2)] = b<"i">(29858, 8429400801735969792L ^ var2);
      var10004[b<"i">(18203, 3718728041396060077L ^ var2)] = b<"i">(11155, 1502208510287434542L ^ var2);
      var10004[b<"i">(4074, 8635675183781803865L ^ var2)] = b<"i">(24444, 5508141310709082060L ^ var2);
      var10004[b<"i">(19867, 5358141449352525105L ^ var2)] = b<"i">(6061, 7742893919582088979L ^ var2);
      var10004[b<"i">(25620, 589099739120114856L ^ var2)] = b<"i">(11263, 3184848647285887815L ^ var2);
      var10004[b<"i">(237, 6034915186496829530L ^ var2)] = b<"i">(29858, 8429400801735969792L ^ var2);
      var10004[b<"i">(31620, 4944652833414415138L ^ var2)] = b<"i">(7108, 7912462200551596923L ^ var2);
      var10004[b<"i">(13429, 8954789680686419153L ^ var2)] = b<"i">(28403, 7825141871173998170L ^ var2);
      this.M = new ri(var10003, N9.N(var10004));
      this.I = new b0(
         N9.N(
            new int[]{
               b<"i">(16092, 3435913354054256244L ^ var2),
               b<"i">(23831, 6279388971291420091L ^ var2),
               b<"i">(1805, 369037560155307938L ^ var2),
               b<"i">(11263, 3184848647285887815L ^ var2),
               b<"i">(28403, 7825141871173998170L ^ var2)
            }
         )
      );
      this.I.P(this.x::P);
      this.K = new bA(
            N9.N(
               new int[]{
                  b<"i">(6061, 7742893919582088979L ^ var2),
                  b<"i">(11263, 3184848647285887815L ^ var2),
                  b<"i">(29858, 8429400801735969792L ^ var2),
                  b<"i">(7108, 7912462200551596923L ^ var2),
                  b<"i">(28403, 7825141871173998170L ^ var2)
               }
            )
         )
         .d(CFi.Z);
      this.K.P(this.M::P);
      this.u(this.Z, this.I, this.K);
   }

   public boolean F(Pg param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/AL.a J
      // 003: ldc2_w 7675432581285
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 7773019521561317401
      // 00b: lload 2
      // 00c: invokedynamic l (JJ)[La/AY; bsm=a/AL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: getfield a/AL.T La/ri;
      // 017: aload 4
      // 019: ifnonnull 051
      // 01c: invokevirtual a/ri.P ()Z
      // 01f: ifeq 03b
      // 022: goto 02f
      // 025: ldc2_w 7773126859635837649
      // 028: lload 2
      // 029: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/AL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: athrow
      // 02f: bipush 1
      // 030: ireturn
      // 031: ldc2_w 7773126859635837649
      // 034: lload 2
      // 035: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/AL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: athrow
      // 03b: aload 0
      // 03c: aload 4
      // 03e: ifnonnull 08a
      // 041: getfield a/AL.k La/ri;
      // 044: goto 051
      // 047: ldc2_w 7773126859635837649
      // 04a: lload 2
      // 04b: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/AL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: athrow
      // 051: invokevirtual a/ri.P ()Z
      // 054: ifeq 089
      // 057: aload 1
      // 058: invokestatic a/CFi.x (La/Pg;)Z
      // 05b: aload 4
      // 05d: ifnonnull 0a2
      // 060: goto 06d
      // 063: ldc2_w 7773126859635837649
      // 066: lload 2
      // 067: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/AL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: athrow
      // 06d: ifne 089
      // 070: goto 07d
      // 073: ldc2_w 7773126859635837649
      // 076: lload 2
      // 077: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/AL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: athrow
      // 07d: bipush 0
      // 07e: ireturn
      // 07f: ldc2_w 7773126859635837649
      // 082: lload 2
      // 083: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/AL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: athrow
      // 089: aload 0
      // 08a: getfield a/AL.x La/ri;
      // 08d: aload 4
      // 08f: ifnonnull 0de
      // 092: invokevirtual a/ri.P ()Z
      // 095: goto 0a2
      // 098: ldc2_w 7773126859635837649
      // 09b: lload 2
      // 09c: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/AL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: athrow
      // 0a2: ifeq 0da
      // 0a5: aload 0
      // 0a6: aload 4
      // 0a8: ifnonnull 0db
      // 0ab: goto 0b8
      // 0ae: ldc2_w 7773126859635837649
      // 0b1: lload 2
      // 0b2: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/AL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: athrow
      // 0b8: getfield a/AL.I La/b0;
      // 0bb: invokevirtual a/b0.B ()Z
      // 0be: ifne 0da
      // 0c1: goto 0ce
      // 0c4: ldc2_w 7773126859635837649
      // 0c7: lload 2
      // 0c8: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/AL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: athrow
      // 0ce: bipush 0
      // 0cf: ireturn
      // 0d0: ldc2_w 7773126859635837649
      // 0d3: lload 2
      // 0d4: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/AL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: aload 0
      // 0db: getfield a/AL.M La/ri;
      // 0de: invokevirtual a/ri.P ()Z
      // 0e1: aload 4
      // 0e3: ifnonnull 12d
      // 0e6: ifeq 12c
      // 0e9: goto 0f6
      // 0ec: ldc2_w 7773126859635837649
      // 0ef: lload 2
      // 0f0: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/AL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: athrow
      // 0f6: aload 0
      // 0f7: getfield a/AL.K La/bA;
      // 0fa: aload 1
      // 0fb: invokevirtual a/bA.N (La/Pg;)Z
      // 0fe: aload 4
      // 100: ifnonnull 12d
      // 103: goto 110
      // 106: ldc2_w 7773126859635837649
      // 109: lload 2
      // 10a: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/AL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: ifne 12c
      // 113: goto 120
      // 116: ldc2_w 7773126859635837649
      // 119: lload 2
      // 11a: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/AL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: athrow
      // 120: bipush 0
      // 121: ireturn
      // 122: ldc2_w 7773126859635837649
      // 125: lload 2
      // 126: invokedynamic l (Ljava/lang/Object;JJ)La/Pl; bsm=a/AL.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: athrow
      // 12c: bipush 1
      // 12d: ireturn
      // try (8 -> 14): 15 a/Pl
      // try (12 -> 21): 21 a/Pl
      // try (25 -> 29): 30 a/Pl
      // try (34 -> 40): 41 a/Pl
      // try (36 -> 46): 47 a/Pl
      // try (45 -> 53): 53 a/Pl
      // try (58 -> 62): 63 a/Pl
      // try (67 -> 71): 72 a/Pl
      // try (68 -> 79): 80 a/Pl
      // try (76 -> 86): 86 a/Pl
      // try (92 -> 96): 97 a/Pl
      // try (95 -> 107): 108 a/Pl
      // try (101 -> 113): 114 a/Pl
      // try (112 -> 120): 120 a/Pl
   }

   @Generated
   public bZ B() {
      return this.Z;
   }

   @Generated
   public ri v() {
      return this.T;
   }

   @Generated
   public ri W() {
      return this.k;
   }

   @Generated
   public ri T() {
      return this.x;
   }

   @Generated
   public ri r() {
      return this.M;
   }

   @Generated
   public b0 X() {
      return this.I;
   }

   @Generated
   public bA D() {
      return this.K;
   }

   static {
      a();
      long var0 = a ^ 56912624865277L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[31];
      int var5 = 0;
      String var6 = "\u0000 òeáÃ×pMÆ\u0095¿`\u009a,\u000eáLLÔ\u009d\u0017Sd@C|µ\u0096F{\u0090ùü\u0088ª\u0097x\u00146I?\u008f¢Âó\u0001ßÞGIE\u0097ç\u0085]5»M,ÚYp\u001b'R\u0015\n!·Àê\râ'\u009eóY¥¡l\u0092_:©X\u0015wÓÛ?GØ\u0099K§&ÿ\u0012CâZeý\u000fPè\u0002\u0016\u009aI\u0084ós2\u000b\rµÂîR\u00ad¦ØÕÞ¥Gº¢|\u0018\u00979ô\u008e1Ý\u000fFè\u0081\u0099juF^§\u008b)6°¤^åµ\u0004\u001b\u0004öµ×#\u0089ÓÁïÕ\u009bvälãF\u001d\u001f½÷\u0000I-G{û\u0092êxz>ä°dìn#83§äÌ\u00ad\u00ad´\u0093IQ\u0017\\\u0097â7b³g\u0093G\u009ehÐþ3Î\bÒÿÛ8\u0013\u0098W÷â";
      int var7 = "\u0000 òeáÃ×pMÆ\u0095¿`\u009a,\u000eáLLÔ\u009d\u0017Sd@C|µ\u0096F{\u0090ùü\u0088ª\u0097x\u00146I?\u008f¢Âó\u0001ßÞGIE\u0097ç\u0085]5»M,ÚYp\u001b'R\u0015\n!·Àê\râ'\u009eóY¥¡l\u0092_:©X\u0015wÓÛ?GØ\u0099K§&ÿ\u0012CâZeý\u000fPè\u0002\u0016\u009aI\u0084ós2\u000b\rµÂîR\u00ad¦ØÕÞ¥Gº¢|\u0018\u00979ô\u008e1Ý\u000fFè\u0081\u0099juF^§\u008b)6°¤^åµ\u0004\u001b\u0004öµ×#\u0089ÓÁïÕ\u009bvälãF\u001d\u001f½÷\u0000I-G{û\u0092êxz>ä°dìn#83§äÌ\u00ad\u00ad´\u0093IQ\u0017\\\u0097â7b³g\u0093G\u009ehÐþ3Î\bÒÿÛ8\u0013\u0098W÷â"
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

                  var6 = "=Ç!Ä©ÍÕv\u0085:íz\\j>²";
                  var7 = "=Ç!Ä©ÍÕv\u0085:íz\\j>²".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20904;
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
         throw new RuntimeException("a/AL", var15);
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
         throw new RuntimeException("a/AL" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 1;
         case 1 -> 10;
         case 2 -> 63;
         case 3 -> 14;
         case 4 -> 17;
         case 5 -> 33;
         case 6 -> 18;
         case 7 -> 19;
         case 8 -> 54;
         case 9 -> 38;
         case 10 -> 55;
         case 11 -> 13;
         case 12 -> 16;
         case 13 -> 43;
         case 14 -> 15;
         case 15 -> 24;
         case 16 -> 3;
         case 17 -> 31;
         case 18 -> 26;
         case 19 -> 62;
         case 20 -> 39;
         case 21 -> 6;
         case 22 -> 51;
         case 23 -> 0;
         case 24 -> 35;
         case 25 -> 58;
         case 26 -> 32;
         case 27 -> 34;
         case 28 -> 8;
         case 29 -> 23;
         case 30 -> 40;
         case 31 -> 52;
         case 32 -> 36;
         case 33 -> 45;
         case 34 -> 21;
         case 35 -> 44;
         case 36 -> 56;
         case 37 -> 29;
         case 38 -> 25;
         case 39 -> 2;
         case 40 -> 50;
         case 41 -> 9;
         case 42 -> 47;
         case 43 -> 37;
         case 44 -> 11;
         case 45 -> 7;
         case 46 -> 30;
         case 47 -> 20;
         case 48 -> 4;
         case 49 -> 42;
         case 50 -> 28;
         case 51 -> 57;
         case 52 -> 60;
         case 53 -> 49;
         case 54 -> 46;
         case 55 -> 61;
         case 56 -> 22;
         case 57 -> 12;
         case 58 -> 53;
         case 59 -> 27;
         case 60 -> 48;
         case 61 -> 5;
         case 62 -> 59;
         default -> 41;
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

      j[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      i[0] = "\u0016|r\u001d";
      i[1] = "Dt\u000ekg\u001d$";
      i[2] = "`jC?";
      i[3] = "\u0017{HS";
      i[4] = "JyB91+AvSvP%J}W,";
      i[5] = "\u001a \u001a!eP\u001e`\nN\u0014/\u0018jT4$\u0015L=\u0015-_";
      i[6] = "YETg\u001dM\u0000FV!%\u001b`\u0006HpD\u0000\u001fEMaXrZRI~W\r\u0019WXb%";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, AL.class.getClassLoader());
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

      String var6 = j[var4];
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
            var12 = j(309592665528537L, 0L);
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

      String var6 = j[var4];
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
            var23 = j(309592665528537L, 0L);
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
            var23 = j(309592665528537L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 181 && var8 != 250 && var8 != 'w' && var8 != 196) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'o') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'l') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 181) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 250) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'w') {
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
         throw new RuntimeException("a/AL" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
