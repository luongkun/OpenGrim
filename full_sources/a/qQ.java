package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class qQ extends qp {
   private static final String u5;
   private static final String up;
   private static final i2 uf;
   private static final i2 uE;
   private static final i2 u4;
   private static final i2 uM;
   public final Mk u8;
   public final fa u6;
   private final IF ux;
   private final qa uc;
   private final q3 uj;
   private qS/* @Nullable */ uz;
   private static final long ab = odd.aL(MethodHandles.lookup().lookupClass());
   private static final Object[] gb = new Object[48];
   private static final String[] tb = new String[48];

   public qQ() {
      long var1 = ab ^ 136961824695314L;
      long var3 = var1 ^ 1190960268981L;
      super();
      this.u8 = new Mk(this, 0.0F, e<"g">(-3057303451230040559L, var1));
      this.u6 = new fa();
      this.ux = new IF();
      this.uc = new qa(var3);
      this.uj = new q3();
      e<"e">(this.uc, uf, -3057783270453905087L, var1);
      e<"e">(this.uj, uf, -3053785306554966496L, var1);
      q3 var5 = new q3();
      e<"e">(e<"L">(var5, -3057460994044304016L, var1), "0", -3053885052237841802L, var1);
      e<"e">(var5, uE, -3053785306554966496L, var1);
      e<"e">(this.ux, var5, -3057346217122809120L, var1);
      e<"e">(this.ux, this.uc, -3057346217122809120L, var1);
      e<"e">(this, this.ux, -3057403793134228196L, var1);
      e<"e">(this, this.uj, -3057403793134228196L, var1);
   }

   public MY j() {
      long var1 = ab ^ 43376905553335L;
      return e<"L">(this.uc, 8375392922292085412L, var1);
   }

   public MY W() {
      long var1 = ab ^ 38034042512275L;
      return e<"L">(this.uj, -7921575097261939983L, var1);
   }

   @Override
   protected void M(CFK param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/qQ.ab J
      // 003: ldc2_w 133971283747298
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 18360360609320
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 22929832491158
      // 014: lxor
      // 015: lstore 6
      // 017: pop2
      // 018: ldc2_w 5796086660968678908
      // 01b: lload 2
      // 01c: invokedynamic d (JJ)[La/AY; bsm=a/qQ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: astore 8
      // 023: aload 1
      // 024: aload 8
      // 026: ifnull 059
      // 029: ldc2_w 5791756399611821155
      // 02c: lload 2
      // 02d: invokedynamic e (Ljava/lang/Object;JJ)La/tI; bsm=a/qQ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: ldc2_w 5796002347482428957
      // 035: lload 2
      // 036: invokedynamic g (JJ)La/tI; bsm=a/qQ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: if_acmpeq 0c9
      // 03e: goto 04b
      // 041: ldc2_w 5792725500402415910
      // 044: lload 2
      // 045: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/qQ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: aload 1
      // 04c: goto 059
      // 04f: ldc2_w 5792725500402415910
      // 052: lload 2
      // 053: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/qQ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: athrow
      // 059: aload 8
      // 05b: ifnull 08e
      // 05e: ldc2_w 5791663282518006499
      // 061: lload 2
      // 062: invokedynamic e (Ljava/lang/Object;JJ)La/fS; bsm=a/qQ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: ldc2_w 5791867067532181066
      // 06a: lload 2
      // 06b: invokedynamic g (JJ)La/fS; bsm=a/qQ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: if_acmpne 0c9
      // 073: goto 080
      // 076: ldc2_w 5792725500402415910
      // 079: lload 2
      // 07a: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/qQ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: aload 1
      // 081: goto 08e
      // 084: ldc2_w 5792725500402415910
      // 087: lload 2
      // 088: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/qQ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: ldc2_w 5795872773893373012
      // 091: lload 2
      // 092: invokedynamic e (Ljava/lang/Object;JJ)La/n8; bsm=a/qQ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: ldc2_w 5791998926096573570
      // 09a: lload 2
      // 09b: invokedynamic g (JJ)La/n8; bsm=a/qQ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: if_acmpne 0c9
      // 0a3: aload 0
      // 0a4: getfield a/qQ.uz La/qS;
      // 0a7: aload 8
      // 0a9: ifnull 0d4
      // 0ac: goto 0b9
      // 0af: ldc2_w 5792725500402415910
      // 0b2: lload 2
      // 0b3: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/qQ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: ifnull 0ca
      // 0bc: goto 0c9
      // 0bf: ldc2_w 5792725500402415910
      // 0c2: lload 2
      // 0c3: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/qQ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: return
      // 0ca: new a/qS
      // 0cd: dup
      // 0ce: aload 0
      // 0cf: lload 4
      // 0d1: invokespecial a/qS.<init> (La/qQ;J)V
      // 0d4: astore 9
      // 0d6: aload 9
      // 0d8: aload 0
      // 0d9: ldc2_w 5795249298358942806
      // 0dc: lload 2
      // 0dd: invokedynamic e (Ljava/lang/Object;JJ)La/MY; bsm=a/qQ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: ldc2_w 5792492681335251972
      // 0e5: lload 2
      // 0e6: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/CharSequence; bsm=a/qQ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: ldc2_w 5792467571249520353
      // 0ee: lload 2
      // 0ef: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qQ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: aload 0
      // 0f5: aload 9
      // 0f7: putfield a/qQ.uz La/qS;
      // 0fa: aload 0
      // 0fb: getfield a/qQ.uc La/qa;
      // 0fe: lload 6
      // 100: bipush 0
      // 101: bipush 2
      // 102: anewarray 188
      // 105: dup_x1
      // 106: swap
      // 107: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 10a: bipush 1
      // 10b: swap
      // 10c: aastore
      // 10d: dup_x2
      // 10e: dup_x2
      // 10f: pop
      // 110: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 113: bipush 0
      // 114: swap
      // 115: aastore
      // 116: ldc2_w 5795713327067610824
      // 119: lload 2
      // 11a: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qQ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: aload 0
      // 120: getfield a/qQ.ux La/IF;
      // 123: aload 9
      // 125: ldc2_w 5792221311210962704
      // 128: lload 2
      // 129: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qQ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: aload 1
      // 12f: ldc2_w 5792672555810147330
      // 132: lload 2
      // 133: invokedynamic e (Ljava/lang/Object;JJ)V bsm=a/qQ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: return
      // try (18 -> 28): 29 a/Pl
      // try (21 -> 34): 35 a/Pl
      // try (39 -> 48): 49 a/Pl
      // try (41 -> 54): 55 a/Pl
      // try (59 -> 70): 71 a/Pl
      // try (66 -> 76): 77 a/Pl
   }

   private void P(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Boolean
      // 07: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0a: istore 4
      // 0c: dup
      // 0d: bipush 1
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 2
      // 16: dup
      // 17: bipush 0
      // 18: aaload
      // 19: checkcast a/qS
      // 1c: astore 5
      // 1e: pop
      // 1f: getstatic a/qQ.ab J
      // 22: lload 2
      // 23: lxor
      // 24: lstore 2
      // 25: lload 2
      // 26: dup2
      // 27: ldc2_w 88738024344421
      // 2a: lxor
      // 2b: lstore 6
      // 2d: pop2
      // 2e: ldc2_w 2566086922535794191
      // 31: lload 2
      // 32: invokedynamic d (JJ)[La/AY; bsm=a/qQ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: astore 8
      // 39: aload 0
      // 3a: aload 8
      // 3c: ifnull 8c
      // 3f: getfield a/qQ.uz La/qS;
      // 42: aload 5
      // 44: if_acmpeq 5f
      // 47: goto 54
      // 4a: ldc2_w 2562725522580392661
      // 4d: lload 2
      // 4e: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/qQ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: return
      // 55: ldc2_w 2562725522580392661
      // 58: lload 2
      // 59: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/qQ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: aload 0
      // 60: aconst_null
      // 61: putfield a/qQ.uz La/qS;
      // 64: lconst_1
      // 65: lload 2
      // 66: lcmp
      // 67: ifge 7e
      // 6a: aload 0
      // 6b: aload 8
      // 6d: ifnull c3
      // 70: getfield a/qQ.ux La/IF;
      // 73: bipush 2
      // 74: ldc2_w 2565945125325287533
      // 77: lload 2
      // 78: invokedynamic e (Ljava/lang/Object;IJJ)La/OB; bsm=a/qQ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: pop
      // 7e: aload 0
      // 7f: goto 8c
      // 82: ldc2_w 2562725522580392661
      // 85: lload 2
      // 86: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/qQ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: athrow
      // 8c: getfield a/qQ.uc La/qa;
      // 8f: lload 6
      // 91: bipush 1
      // 92: bipush 2
      // 93: anewarray 188
      // 96: dup_x1
      // 97: swap
      // 98: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 9b: bipush 1
      // 9c: swap
      // 9d: aastore
      // 9e: dup_x2
      // 9f: dup_x2
      // a0: pop
      // a1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a4: bipush 0
      // a5: swap
      // a6: aastore
      // a7: ldc2_w 2566426158861307195
      // aa: lload 2
      // ab: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qQ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: iload 4
      // b2: ifeq e3
      // b5: aload 0
      // b6: goto c3
      // b9: ldc2_w 2562725522580392661
      // bc: lload 2
      // bd: invokedynamic d (Ljava/lang/Object;JJ)La/Pl; bsm=a/qQ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2: athrow
      // c3: getfield a/qQ.u6 La/fa;
      // c6: aload 5
      // c8: ldc2_w 2563106108479728730
      // cb: lload 2
      // cc: invokedynamic L (Ljava/lang/Object;JJ)La/MY; bsm=a/qQ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d1: ldc2_w 2562641687027898359
      // d4: lload 2
      // d5: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/CharSequence; bsm=a/qQ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // da: ldc2_w 2562565384011629788
      // dd: lload 2
      // de: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qQ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e3: return
      // try (33 -> 39): 40 a/Pl
      // try (36 -> 45): 45 a/Pl
      // try (49 -> 66): 67 a/Pl
      // try (71 -> 95): 96 a/Pl
   }

   static {
      long var9 = ab ^ 48554088647948L;
      p();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var9 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[6];
      int var6 = 0;
      String var5 = "xJÓ\" «DxÚ\u009eõ\u008e\rUì4\u0092ÅK~vc2ú/\u0001s\u0092úvØ¿ç¶ú.õnù¥p\u001d\u0098í\u009a<&÷\u0091ã\u009büûìfÿsDlz\u00909W¤Çp\u0089K\u001f\u0015\u0092Î\u0095A_\u0011°ýën\u008eÚH\u0081·~\u00007\u0000úãô!\u001d\t²\u0093ÁJù(\u0096H0G\u0092\u001dÆiîþ\u001cf{1\u008d!1Åÿ'\u000e\u007fZ\u0016¡ìåÆÑTýö!>)¡%/#¿¹Vpë[H\u0085ÕNªm\u0007P\u001d\u0098í\u009a<&÷\u0091ã\u009büûìfÿsDlz\u00909W¤Çp\u0089K\u001f\u0015\u0092Î\u0095A_\u0011°ýën\u008eÚH\u0081·~\u00007\u0000úãô!\u001d\t²\u0093ÁJù(\u0096H0G\u0092\u001dÆiîþ\u001cf/¿OwM\u0004j¹p\u001d\u0098í\u009a<&÷\u0091ã\u009büûìfÿsDlz\u00909W¤Çp\u0089K\u001f\u0015\u0092Î\u0095A_\u0011°ýën\u008eÚH\u0081·~\u00007\u0000úãô!\u001d\t²\u0093ÁJù(\u0096H0G\u0092\u001dÆiîþ\u001cf{1\u008d!1Åÿ'\u000e\u007fZ\u0016¡ìåÆÑTýö!>)¡%/#¿¹VpëbEÙF\u0088\u0083\u0086ñ";
      int var7 = "xJÓ\" «DxÚ\u009eõ\u008e\rUì4\u0092ÅK~vc2ú/\u0001s\u0092úvØ¿ç¶ú.õnù¥p\u001d\u0098í\u009a<&÷\u0091ã\u009büûìfÿsDlz\u00909W¤Çp\u0089K\u001f\u0015\u0092Î\u0095A_\u0011°ýën\u008eÚH\u0081·~\u00007\u0000úãô!\u001d\t²\u0093ÁJù(\u0096H0G\u0092\u001dÆiîþ\u001cf{1\u008d!1Åÿ'\u000e\u007fZ\u0016¡ìåÆÑTýö!>)¡%/#¿¹Vpë[H\u0085ÕNªm\u0007P\u001d\u0098í\u009a<&÷\u0091ã\u009büûìfÿsDlz\u00909W¤Çp\u0089K\u001f\u0015\u0092Î\u0095A_\u0011°ýën\u008eÚH\u0081·~\u00007\u0000úãô!\u001d\t²\u0093ÁJù(\u0096H0G\u0092\u001dÆiîþ\u001cf/¿OwM\u0004j¹p\u001d\u0098í\u009a<&÷\u0091ã\u009büûìfÿsDlz\u00909W¤Çp\u0089K\u001f\u0015\u0092Î\u0095A_\u0011°ýën\u008eÚH\u0081·~\u00007\u0000úãô!\u001d\t²\u0093ÁJù(\u0096H0G\u0092\u001dÆiîþ\u001cf{1\u008d!1Åÿ'\u000e\u007fZ\u0016¡ìåÆÑTýö!>)¡%/#¿¹VpëbEÙF\u0088\u0083\u0086ñ"
         .length();
      char var4 = '(';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var5.substring(++var12, var12 + var4);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var1.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = d(var8).intern();
            switch (var10001) {
               case 0:
                  var0[var6++] = var19;
                  if ((var12 += var4) >= var7) {
                     up = var0[0];
                     u5 = var0[4];
                     uf = e<"d">(var0[3], -4859590515236133518L, var9);
                     uE = e<"d">(var0[5], -4859590515236133518L, var9);
                     u4 = e<"d">(var0[2], -4859590515236133518L, var9);
                     uM = e<"d">(var0[1], -4859590515236133518L, var9);
                     return;
                  }

                  var4 = var5.charAt(var12);
                  break;
               default:
                  var0[var6++] = var19;
                  if ((var12 += var4) < var7) {
                     var4 = var5.charAt(var12);
                     continue label27;
                  }

                  var5 = "\u001d\u0098í\u009a<&÷\u0091ã\u009büûìfÿsDlz\u00909W¤Çp\u0089K\u001f\u0015\u0092Î\u0095A_\u0011°ýën\u008eÚH\u0081·~\u00007\u0000úãô!\u001d\t²\u0093ÁJù(\u0096H0G\u0092\u001dÆiîþ\u001cfJ/u\u0007¡ Ñ58\u001d\u0098í\u009a<&÷\u0091ã\u009büûìfÿsfEPV\u0011æ>\u009c6ï\u008f<ºÎWÁí\u0012ý×¦<|m\u009aÝ¬ß\u0095Â\\\u0085 n\u009fQ]öeÊ";
                  var7 = "\u001d\u0098í\u009a<&÷\u0091ã\u009büûìfÿsDlz\u00909W¤Çp\u0089K\u001f\u0015\u0092Î\u0095A_\u0011°ýën\u008eÚH\u0081·~\u00007\u0000úãô!\u001d\t²\u0093ÁJù(\u0096H0G\u0092\u001dÆiîþ\u001cfJ/u\u0007¡ Ñ58\u001d\u0098í\u009a<&÷\u0091ã\u009büûìfÿsfEPV\u0011æ>\u009c6ï\u008f<ºÎWÁí\u0012ý×¦<|m\u009aÝ¬ß\u0095Â\\\u0085 n\u009fQ]öeÊ"
                     .length();
                  var4 = 'P';
                  var12 = -1;
            }

            var13 = var5.substring(++var12, var12 + var4);
            var10001 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static String d(byte[] var0) {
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

   private static int q(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (tb[var4] != null) {
         return var4;
      }

      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 44;
         case 1 -> 20;
         case 2 -> 4;
         case 3 -> 14;
         case 4 -> 15;
         case 5 -> 29;
         case 6 -> 31;
         case 7 -> 41;
         case 8 -> 62;
         case 9 -> 7;
         case 10 -> 45;
         case 11 -> 30;
         case 12 -> 21;
         case 13 -> 27;
         case 14 -> 50;
         case 15 -> 22;
         case 16 -> 33;
         case 17 -> 51;
         case 18 -> 55;
         case 19 -> 49;
         case 20 -> 19;
         case 21 -> 17;
         case 22 -> 58;
         case 23 -> 54;
         case 24 -> 28;
         case 25 -> 23;
         case 26 -> 2;
         case 27 -> 1;
         case 28 -> 32;
         case 29 -> 56;
         case 30 -> 34;
         case 31 -> 9;
         case 32 -> 57;
         case 33 -> 59;
         case 34 -> 37;
         case 35 -> 6;
         case 36 -> 13;
         case 37 -> 42;
         case 38 -> 25;
         case 39 -> 11;
         case 40 -> 47;
         case 41 -> 63;
         case 42 -> 12;
         case 43 -> 61;
         case 44 -> 0;
         case 45 -> 53;
         case 46 -> 60;
         case 47 -> 24;
         case 48 -> 48;
         case 49 -> 35;
         case 50 -> 36;
         case 51 -> 8;
         case 52 -> 3;
         case 53 -> 16;
         case 54 -> 5;
         case 55 -> 10;
         case 56 -> 43;
         case 57 -> 38;
         case 58 -> 18;
         case 59 -> 52;
         case 60 -> 40;
         case 61 -> 26;
         case 62 -> 46;
         default -> 39;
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

      tb[var4] = new String(var13);
      return var4;
   }

   private static void p() {
      gb[0] = "-\u0001m ";
      gb[1] = "\u0007\u0016'[\u00006\f\u00196\u0014}.\u001f\u001e?]";
      gb[2] = "e ]H";
      gb[3] = "\n,\u007fH";
      gb[4] = ",\u000fu6";
      gb[5] = int.class;
      tb[5] = "java/lang/Integer";
      gb[6] = "}>>=";
      gb[7] = "\u0006,>\u0000\u00185\r#/Ou1\r?\u001b\u0004G,\t#+\u0004";
      gb[8] = "oCJ\t";
      gb[9] = "h?\u0015!Fn\b";
      gb[10] = "~;h+";
      gb[11] = void.class;
      tb[11] = "java/lang/Void";
      gb[12] = "5l<U";
      gb[13] = "=t\"r";
      gb[14] = "\u000fdJn";
      gb[15] = "7\u001a\u007f?G8B:t0Vw#4\u007f;R-W";
      gb[16] = ":5N&";
      gb[17] = "[r\u001bUu";
      gb[18] = "m*mw";
      gb[19] = ">^t\u0015";
      gb[20] = ",~%[";
      gb[21] = "y0P~";
      gb[22] = "\n\u0019,\bq!\u0001\u0016=G\u0010/\n\u001d9\u001d";
      gb[23] = "T&\u001dO`\f\u001cq\rN]Vdv\u001f\u001b;W\u0015r\b\u0013\"4";
      gb[24] = "\u0001!vk\u0019s\u00119}*'Ak8=hG!Rc94Z\u001c";
      gb[25] = "\u0011 \u0015)\u0003\f\u0012w\u0013 ek*%\u000e!\u0002ZJp\u0015!\u00015\u0016g\u0019f\u0005^GtS e";
      gb[26] = "|.w,#Sqec>\u0019|\u00102b'w\u000br?)3e";
      gb[27] = "\r\u001aNYJbZ\r\rU.r0A_S_ \rA\tRS\u0018";
      gb[28] = "WFkt&mXG5e\u0017HL,3gzd]]7pr}";
      gb[29] = "6#F.(*24N7K\u0003\fwG+$gi6I0'[3,\u0015* ;u'Y8K";
      gb[30] = "G\"'/n|H#y>_x.!;2-rM\">.#\u0013\u0011.{74sW%7%_";
      gb[31] = " ?\bY=[i&\u0017\t\u0007g\u0019!\u0010\u0000~Xb&\u0011\b\u0007\u0006\u007f}\r[g@t1\u001f0";
      gb[32] = "v-\b\fc?q,\u0000u_D->B\u0016?)i5I\u000f\u0002&kbA\u0014y!jj8";
      gb[33] = "]\u001eF\u001b\u0006\u0004\u0006\u001a\u001a\u0006;V6\u000e\u0003E[\u0000\u000fU\u0007\u0019F";
      gb[34] = "\u0013\u0004 w{;Z\u001d?'A\u0013Xx}w,?I\ty`$&";
      gb[35] = "6]X^sj~\nH_N7\u0006\u000bJ\u0017p2mZY]6R9Q\r\u0005%2\u007fZA\u0017N";
      gb[36] = "o4M\u00110\u001c\u007f,FP\u000e(\u0005*\u001bF?\u0018;;\u001eGts";
      gb[37] = "\u001f&]\tyf\u000f>VHGOu8\u001dQ)3\u00175VE;\t";
      gb[38] = "eP\f/yXjQR>Hi\fX\u0011e1Vw_\u0010mH\bj\u0004\f>(NaH\u001eU";
      gb[39] = "\u0007)\u000b\u001f/%\u0016,\nTD^,\u0012:c\u0013_&\u0001=.(}\u0001~\n\u00109x\u00005";
      gb[40] = "\u001bl)`T=\u001f{!y7\u0001!8(eXpDy&~[L";
      gb[41] = "c\u0006\\ho%f\u0013\u0007n\u0013\\\\_Pw|'9\u001e^l\u007f\u001bc\u0004\u0002vx{%\u000fNd\u0013";
      gb[42] = "G\u0007p'JHW\u001f{ftL-J&$\u0016LM\f-h\u0004'";
      gb[43] = "p\u007f\u001a\u0002u\r8(\n\u0003H\\@$@DrN!z\u0015\u000305q$\u000e\u00013T/qICH";
      gb[44] = "#\u0013cq/m DexI1\u0018\u0011fpw4s@u:1T'K!b\"4a@mpI";
      gb[45] = "5\u0001x\u007fc4`\u001b\u007fs\u000e/X\ttqi23\\nve";
      gb[46] = "|X&\u0005p,'\u000b}\u000e\u0017\u0016Mf$\fz.u\u0017 \u001br7";
      gb[47] = "p\u0004]ol\u0002+W\u0006d\u000b<\u001a\u0007\tldZ\u007fF\u0007wgf%\\[m`\u0006cW\u0017\u007f\u000b";
   }

   private static Class r(long var0, long var2) {
      Class var5 = null;
      int var4 = q(var0, var2);
      Object var6 = gb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(tb[var4], false, qQ.class.getClassLoader());
            gb[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field i(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field j(Class var0, String var1, Class var2) {
      Field var3 = i(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = j(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field s(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = tb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = r(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = i(var12, var10, var11);
         if (var13 != null) {
            gb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = j(var14[var15], var10, var11);
               if (var13 != null) {
                  gb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = r(1557088314819186L, 0L);
         }
      }
   }

   private static Method i(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method j(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = i(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = j(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method t(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = tb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = r(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = i(var23, var10, var15, var13, var14);
         if (var26 != null) {
            gb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = r(1557088314819186L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = j(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  gb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = r(1557088314819186L, 0L);
         }
      }
   }

   private static MethodHandle e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'L' && var8 != 'M' && var8 != 'g' && var8 != 203) {
            var11 = t(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)gb[q(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'e') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'd') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = s(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)gb[q(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'L') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'M') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'g') {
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

   private static Object e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = e(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/qQ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
