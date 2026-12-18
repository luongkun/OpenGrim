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
import org.jspecify.annotations.Nullable;

public class U0 extends xC implements F5 {
   private final AQ N;
   private final AQ k;
   private final AG g;
   private final AG o;
   private final AG v;
   private static final long a = odd.XB(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] f = new Object[7];
   private static final String[] h = new String[7];

   public U0() {
      long var1 = a ^ 136385352087971L;
      super(eu.B(a<"g">(30257, 3355400611845144240L ^ var1), false, zO.Z));
      int[] var10004 = new int[a<"g">(10127, 3391322731823083265L ^ var1)];
      var10004[0] = a<"g">(1282, 8700146681477008772L ^ var1);
      var10004[1] = a<"g">(11179, 4428393029735031609L ^ var1);
      var10004[2] = a<"g">(23097, 3634694074912264878L ^ var1);
      var10004[3] = a<"g">(1473, 887439063871065425L ^ var1);
      var10004[4] = a<"g">(8187, 3763618918209263458L ^ var1);
      var10004[5] = a<"g">(26026, 3582227115938409791L ^ var1);
      var10004[a<"g">(32436, 346357951693583913L ^ var1)] = a<"g">(18427, 476696063647436657L ^ var1);
      var10004[a<"g">(28771, 1608556376703170815L ^ var1)] = a<"g">(23097, 3634694074912264878L ^ var1);
      var10004[a<"g">(19938, 2689377818715309410L ^ var1)] = a<"g">(28326, 3057497963154335279L ^ var1);
      this.N = new AQ(this, N9.N(var10004)).A(false);
      var10004 = new int[a<"g">(19535, 8345440172007670989L ^ var1)];
      var10004[0] = a<"g">(28240, 6433269942690178794L ^ var1);
      var10004[1] = a<"g">(5620, 6678467172415511914L ^ var1);
      var10004[2] = a<"g">(23097, 3634694074912264878L ^ var1);
      var10004[3] = a<"g">(5620, 6678467172415511914L ^ var1);
      var10004[4] = a<"g">(7833, 7616722903260206621L ^ var1);
      var10004[5] = a<"g">(8187, 3763618918209263458L ^ var1);
      var10004[a<"g">(32436, 346357951693583913L ^ var1)] = a<"g">(32272, 3256651748267095690L ^ var1);
      var10004[a<"g">(28771, 1608556376703170815L ^ var1)] = a<"g">(7833, 7616722903260206621L ^ var1);
      var10004[a<"g">(19938, 2689377818715309410L ^ var1)] = a<"g">(8561, 8494339390766262754L ^ var1);
      var10004[a<"g">(10127, 3391322731823083265L ^ var1)] = a<"g">(11179, 4428393029735031609L ^ var1);
      var10004[a<"g">(22508, 4363958107710545783L ^ var1)] = a<"g">(8694, 965515904557164903L ^ var1);
      var10004[a<"g">(11, 8062365725887694983L ^ var1)] = a<"g">(24023, 659767410251552072L ^ var1);
      var10004[a<"g">(4230, 3920529350278846494L ^ var1)] = a<"g">(6169, 6007215494741627026L ^ var1);
      var10004[a<"g">(14036, 8881419272289533521L ^ var1)] = a<"g">(24023, 659767410251552072L ^ var1);
      var10004[a<"g">(22424, 1713563933219839765L ^ var1)] = a<"g">(5620, 6678467172415511914L ^ var1);
      var10004[a<"g">(8988, 8707918554636659603L ^ var1)] = a<"g">(11179, 4428393029735031609L ^ var1);
      this.k = new AQ(this, N9.N(var10004));
      var10004 = new int[a<"g">(14036, 8881419272289533521L ^ var1)];
      var10004[0] = a<"g">(13308, 1305979960613878632L ^ var1);
      var10004[1] = a<"g">(11179, 4428393029735031609L ^ var1);
      var10004[2] = a<"g">(8561, 8494339390766262754L ^ var1);
      var10004[3] = a<"g">(21527, 3290957437256490132L ^ var1);
      var10004[4] = a<"g">(23097, 3634694074912264878L ^ var1);
      var10004[5] = a<"g">(18427, 476696063647436657L ^ var1);
      var10004[a<"g">(32436, 346357951693583913L ^ var1)] = a<"g">(18599, 60668073475063857L ^ var1);
      var10004[a<"g">(28771, 1608556376703170815L ^ var1)] = a<"g">(8187, 3763618918209263458L ^ var1);
      var10004[a<"g">(19938, 2689377818715309410L ^ var1)] = a<"g">(28240, 6433269942690178794L ^ var1);
      var10004[a<"g">(10127, 3391322731823083265L ^ var1)] = a<"g">(5620, 6678467172415511914L ^ var1);
      var10004[a<"g">(22508, 4363958107710545783L ^ var1)] = a<"g">(23097, 3634694074912264878L ^ var1);
      var10004[a<"g">(11, 8062365725887694983L ^ var1)] = a<"g">(5620, 6678467172415511914L ^ var1);
      var10004[a<"g">(4230, 3920529350278846494L ^ var1)] = a<"g">(7833, 7616722903260206621L ^ var1);
      this.g = new AG(this, N9.N(var10004)).<AG>w(od.D).F(false);
      var10004 = new int[a<"g">(11, 8062365725887694983L ^ var1)];
      var10004[0] = a<"g">(18962, 720348745543074453L ^ var1);
      var10004[1] = a<"g">(8694, 965515904557164903L ^ var1);
      var10004[2] = a<"g">(24023, 659767410251552072L ^ var1);
      var10004[3] = a<"g">(11179, 4428393029735031609L ^ var1);
      var10004[4] = a<"g">(29915, 1386699056351214688L ^ var1);
      var10004[5] = a<"g">(8187, 3763618918209263458L ^ var1);
      var10004[a<"g">(32436, 346357951693583913L ^ var1)] = a<"g">(28240, 6433269942690178794L ^ var1);
      var10004[a<"g">(28771, 1608556376703170815L ^ var1)] = a<"g">(5620, 6678467172415511914L ^ var1);
      var10004[a<"g">(19938, 2689377818715309410L ^ var1)] = a<"g">(23097, 3634694074912264878L ^ var1);
      var10004[a<"g">(10127, 3391322731823083265L ^ var1)] = a<"g">(5620, 6678467172415511914L ^ var1);
      var10004[a<"g">(22508, 4363958107710545783L ^ var1)] = a<"g">(7833, 7616722903260206621L ^ var1);
      this.o = new AG(this, N9.N(var10004)).<AG>w(od.D).F(false);
      var10004 = new int[a<"g">(22424, 1713563933219839765L ^ var1)];
      var10004[0] = a<"g">(16120, 6584359759383574128L ^ var1);
      var10004[1] = a<"g">(24023, 659767410251552072L ^ var1);
      var10004[2] = a<"g">(8694, 965515904557164903L ^ var1);
      var10004[3] = a<"g">(8561, 8494339390766262754L ^ var1);
      var10004[4] = a<"g">(21527, 3290957437256490132L ^ var1);
      var10004[5] = a<"g">(23097, 3634694074912264878L ^ var1);
      var10004[a<"g">(32436, 346357951693583913L ^ var1)] = a<"g">(18427, 476696063647436657L ^ var1);
      var10004[a<"g">(28771, 1608556376703170815L ^ var1)] = a<"g">(18599, 60668073475063857L ^ var1);
      var10004[a<"g">(19938, 2689377818715309410L ^ var1)] = a<"g">(8187, 3763618918209263458L ^ var1);
      var10004[a<"g">(10127, 3391322731823083265L ^ var1)] = a<"g">(28240, 6433269942690178794L ^ var1);
      var10004[a<"g">(22508, 4363958107710545783L ^ var1)] = a<"g">(5620, 6678467172415511914L ^ var1);
      var10004[a<"g">(11, 8062365725887694983L ^ var1)] = a<"g">(23097, 3634694074912264878L ^ var1);
      var10004[a<"g">(4230, 3920529350278846494L ^ var1)] = a<"g">(5620, 6678467172415511914L ^ var1);
      var10004[a<"g">(14036, 8881419272289533521L ^ var1)] = a<"g">(7833, 7616722903260206621L ^ var1);
      this.v = new AG(this, N9.N(var10004)).<AG>w(od.j).F(false);
   }

   public od u(CEs param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/U0.a J
      // 003: ldc2_w 49581254697534
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6740011553509975361
      // 00b: lload 2
      // 00c: invokedynamic Ó (JJ)[Ljava/lang/String; bsm=a/U0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 1
      // 014: aload 4
      // 016: ifnonnull 03d
      // 019: ifnull 05f
      // 01c: goto 029
      // 01f: ldc2_w -6740084761963636309
      // 022: lload 2
      // 023: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/U0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: athrow
      // 029: aload 0
      // 02a: getfield a/U0.N La/AQ;
      // 02d: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 030: goto 03d
      // 033: ldc2_w -6740084761963636309
      // 036: lload 2
      // 037: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/U0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: athrow
      // 03d: checkcast java/lang/Boolean
      // 040: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 043: ifeq 06d
      // 046: aload 1
      // 047: getstatic a/an.L La/mx;
      // 04a: invokeinterface a/mx.B ()La/z1; 1
      // 04f: if_acmpeq 06d
      // 052: goto 05f
      // 055: ldc2_w -6740084761963636309
      // 058: lload 2
      // 059: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/U0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: athrow
      // 05f: getstatic a/od.L La/od;
      // 062: areturn
      // 063: ldc2_w -6740084761963636309
      // 066: lload 2
      // 067: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/U0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: athrow
      // 06d: invokestatic a/_P.A ()La/CFE;
      // 070: astore 5
      // 072: aload 5
      // 074: aload 1
      // 075: invokevirtual a/CFE.N (La/CEs;)Z
      // 078: istore 6
      // 07a: aload 5
      // 07c: aload 4
      // 07e: ifnonnull 0b1
      // 081: aload 1
      // 082: invokevirtual a/CFE.v (La/CEs;)Z
      // 085: ifeq 0aa
      // 088: goto 095
      // 08b: ldc2_w -6740084761963636309
      // 08e: lload 2
      // 08f: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/U0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: aload 0
      // 096: getfield a/U0.o La/AG;
      // 099: invokevirtual a/AG.C ()La/pD;
      // 09c: invokestatic a/C0b.k (La/pD;)La/od;
      // 09f: areturn
      // 0a0: ldc2_w -6740084761963636309
      // 0a3: lload 2
      // 0a4: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/U0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: aload 0
      // 0ab: getfield a/U0.k La/AQ;
      // 0ae: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 0b1: checkcast java/lang/Boolean
      // 0b4: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0b7: aload 4
      // 0b9: ifnonnull 102
      // 0bc: ifne 100
      // 0bf: goto 0cc
      // 0c2: ldc2_w -6740084761963636309
      // 0c5: lload 2
      // 0c6: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/U0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: athrow
      // 0cc: iload 6
      // 0ce: ifeq 0f5
      // 0d1: goto 0de
      // 0d4: ldc2_w -6740084761963636309
      // 0d7: lload 2
      // 0d8: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/U0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: aload 0
      // 0df: getfield a/U0.v La/AG;
      // 0e2: invokevirtual a/AG.C ()La/pD;
      // 0e5: invokestatic a/C0b.k (La/pD;)La/od;
      // 0e8: goto 0ff
      // 0eb: ldc2_w -6740084761963636309
      // 0ee: lload 2
      // 0ef: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/U0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: aload 0
      // 0f6: getfield a/U0.g La/AG;
      // 0f9: invokevirtual a/AG.C ()La/pD;
      // 0fc: invokestatic a/C0b.k (La/pD;)La/od;
      // 0ff: areturn
      // 100: iload 6
      // 102: ifeq 118
      // 105: aload 5
      // 107: aload 1
      // 108: invokevirtual a/CFE.a (La/CEs;)F
      // 10b: goto 119
      // 10e: ldc2_w -6740084761963636309
      // 111: lload 2
      // 112: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/U0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: fconst_0
      // 119: fstore 7
      // 11b: aload 0
      // 11c: getfield a/U0.g La/AG;
      // 11f: invokevirtual a/AG.C ()La/pD;
      // 122: invokestatic a/C0b.k (La/pD;)La/od;
      // 125: aload 0
      // 126: getfield a/U0.v La/AG;
      // 129: invokevirtual a/AG.C ()La/pD;
      // 12c: invokestatic a/C0b.k (La/pD;)La/od;
      // 12f: fload 7
      // 131: f2d
      // 132: invokestatic a/Kf.I (La/od;La/od;D)La/od;
      // 135: areturn
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 20): 21 a/Pl
      // try (25 -> 32): 33 a/Pl
      // try (28 -> 39): 39 a/Pl
      // try (49 -> 55): 56 a/Pl
      // try (52 -> 65): 65 a/Pl
      // try (72 -> 77): 78 a/Pl
      // try (76 -> 84): 85 a/Pl
      // try (82 -> 94): 94 a/Pl
      // try (104 -> 109): 109 a/Pl
   }

   @Override
   public @Nullable oD f(cC param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/U0.a J
      // 03: ldc2_w 62983363834869
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 8340032520088685428
      // 0b: lload 2
      // 0c: invokedynamic Ó (JJ)[Ljava/lang/String; bsm=a/U0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: aload 4
      // 16: ifnonnull 3a
      // 19: getstatic a/cC.A La/cC;
      // 1c: if_acmpeq 40
      // 1f: goto 2c
      // 22: ldc2_w 8339959313111418976
      // 25: lload 2
      // 26: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/U0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: aload 1
      // 2d: goto 3a
      // 30: ldc2_w 8339959313111418976
      // 33: lload 2
      // 34: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/U0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: getstatic a/cC.o La/cC;
      // 3d: if_acmpne 50
      // 40: getstatic a/oD.o La/oD;
      // 43: goto 51
      // 46: ldc2_w 8339959313111418976
      // 49: lload 2
      // 4a: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/U0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aconst_null
      // 51: areturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 20 a/Pl
      // try (24 -> 28): 28 a/Pl
   }

   @Override
   public void x(cC var1, J var2, Dw var3) {
      var3.J(() -> ia.N().i().a());
   }

   @Override
   public void W() {
      super.W();
      ia.N().i().V();
   }

   static {
      a();
      long var0 = a ^ 58159583632821L;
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
      String var6 = "\u0093¬,>\u000eCx½N\"\u0093Í\u008b\u0005!^·¶\u0080\u000es\u008f-Ñÿ!Þ[\u008eÆý(5ëñ<ò\u001d\u008bõQ:~E\u0082þÄµ\u00add\u009c¬í8\u000f1\u007f+û½.%òaØD¥}ÖLu\u009e¾®Rpü\r\u0098tÎ«ó uÖB$4ßÚLrÐÁG\u009c¦\u0007oP\u0019\u007f>wg{ÂaÄ\u0010ÝC\u0001ºüµ\u0018\u0099¥\u009e~+I\u0007ðW\u0017î\u0012\u009cÕ,lPÁ4Ëº¦p\u001fø\u0003ÿÜäJ\r}¯½\u001aFå_<ç\u0006g\b:¾Ì¯¦\u001bîB\u0084\u0088<ãÄâ£«\u0081\u0080\u001cZ¸\u008d*Ö\u0019G\u001b\u001c~,ìe<v\u009cÞkÌd¯\u00843R\u0086\u0089M/\u008c>cÞ\u0013Ì\u000f*IJpK\u0016ÜÃ]üÁ§Þ\u0090¿T\u0000^*7)ç®ÇÍ\u0098¯Ío:¸O\u001bHa\u001aóÌÓ/{";
      int var7 = "\u0093¬,>\u000eCx½N\"\u0093Í\u008b\u0005!^·¶\u0080\u000es\u008f-Ñÿ!Þ[\u008eÆý(5ëñ<ò\u001d\u008bõQ:~E\u0082þÄµ\u00add\u009c¬í8\u000f1\u007f+û½.%òaØD¥}ÖLu\u009e¾®Rpü\r\u0098tÎ«ó uÖB$4ßÚLrÐÁG\u009c¦\u0007oP\u0019\u007f>wg{ÂaÄ\u0010ÝC\u0001ºüµ\u0018\u0099¥\u009e~+I\u0007ðW\u0017î\u0012\u009cÕ,lPÁ4Ëº¦p\u001fø\u0003ÿÜäJ\r}¯½\u001aFå_<ç\u0006g\b:¾Ì¯¦\u001bîB\u0084\u0088<ãÄâ£«\u0081\u0080\u001cZ¸\u008d*Ö\u0019G\u001b\u001c~,ìe<v\u009cÞkÌd¯\u00843R\u0086\u0089M/\u008c>cÞ\u0013Ì\u000f*IJpK\u0016ÜÃ]üÁ§Þ\u0090¿T\u0000^*7)ç®ÇÍ\u0098¯Ío:¸O\u001bHa\u001aóÌÓ/{"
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
                     b = var8;
                     c = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "$6\u0007¨uü\u008e\u0004Á\u00836u)1µM";
                  var7 = "$6\u0007¨uü\u008e\u0004Á\u00836u)1µM".length();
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29040;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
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
      long var5 = b[var3];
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
      Object[] var9 = (Object[])d.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/U0", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = c.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/U0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 7;
         case 1 -> 53;
         case 2 -> 34;
         case 3 -> 12;
         case 4 -> 56;
         case 5 -> 59;
         case 6 -> 43;
         case 7 -> 16;
         case 8 -> 46;
         case 9 -> 63;
         case 10 -> 40;
         case 11 -> 3;
         case 12 -> 61;
         case 13 -> 17;
         case 14 -> 47;
         case 15 -> 31;
         case 16 -> 32;
         case 17 -> 8;
         case 18 -> 25;
         case 19 -> 24;
         case 20 -> 60;
         case 21 -> 58;
         case 22 -> 42;
         case 23 -> 26;
         case 24 -> 55;
         case 25 -> 54;
         case 26 -> 49;
         case 27 -> 51;
         case 28 -> 1;
         case 29 -> 27;
         case 30 -> 37;
         case 31 -> 22;
         case 32 -> 48;
         case 33 -> 9;
         case 34 -> 57;
         case 35 -> 4;
         case 36 -> 50;
         case 37 -> 11;
         case 38 -> 20;
         case 39 -> 28;
         case 40 -> 41;
         case 41 -> 35;
         case 42 -> 18;
         case 43 -> 23;
         case 44 -> 29;
         case 45 -> 36;
         case 46 -> 30;
         case 47 -> 44;
         case 48 -> 6;
         case 49 -> 39;
         case 50 -> 10;
         case 51 -> 21;
         case 52 -> 5;
         case 53 -> 0;
         case 54 -> 62;
         case 55 -> 52;
         case 56 -> 38;
         case 57 -> 45;
         case 58 -> 15;
         case 59 -> 14;
         case 60 -> 13;
         case 61 -> 2;
         case 62 -> 19;
         default -> 33;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "'\u0004A\u0018";
      f[1] = "IJ\n\t";
      f[2] = "\nhSy";
      f[3] = "\u001aGH\u001bx!ogC\u0014in\u0012\u007fP\u0013`'z";
      f[4] = "M[X\u0019t#FTIV\u0015-M_M\f";
      f[5] = "86\u0004'!QcjZX!-=k\u0002\"6Px:M=H\u00144fE&5Qe)ZX";
      f[6] = "<QPi|nf\u000e\\4@t\u0005\u0004K6'~i\u0006H(y\u0017";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, U0.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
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
            var12 = b(314171082290527L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(314171082290527L, 0L);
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
            var23 = b(314171082290527L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 234 && var8 != 255 && var8 != 219 && var8 != 'Z') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 199) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 211) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 234) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 255) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 219) {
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
         throw new RuntimeException("a/U0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
