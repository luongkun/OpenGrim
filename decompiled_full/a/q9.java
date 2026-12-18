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

public class q9 extends OB {
   private static final long no;
   private static final long nI;
   private static final IO nz;
   public final MY nS;
   public final MW<@Nullable CJl> n8;
   private final lZ nr;
   private final StringBuilder nj;
   private final kp n4;
   private final gP nq;
   private @Nullable Po nY;
   private long nx;
   private @Nullable a1 nW;
   private @Nullable Is n1;
   private float nA;
   private float nJ;
   private float nT;
   private static final long ab = odd.aV(MethodHandles.lookup().lookupClass());
   private static final long[] bb;
   private static final ConcurrentMap db;
   private static final Map eb = new HashMap(13);
   private static final long gb;
   private static final Object[] ib = new Object[90];
   private static final String[] kb = new String[90];

   public q9() {
      long var1 = ab ^ 118682520833265L;
      d<"j">(-1895893898198690315L, var1);
      super();
      this.nS = new MY(this, b<"g">(27706, 6040309921604443412L ^ var1), d<"Y">(-1894602314746769123L, var1));
      this.n8 = new MW<>(this, null, d<"Y">(-1895144869509987646L, var1));

      try {
         this.nr = new lZ(this);
         this.nj = new StringBuilder(2);
         this.n4 = new kp(2);
         this.nq = new gP();
         this.nx = gb;
         this.nT = Float.NaN;
         if (d<"j">(-1894255770531582228L, var1)) {
            d<"j">(new int[2], -1897223807096948586L, var1);
         }
      } catch (Pl var4) {
         throw d<"j">(var4, -1897719229495874966L, var1);
      }
   }

   public boolean E() {
      long var1 = ab ^ 57485266649867L;
      int[] var3 = d<"j">(3047302196666407439L, var1);

      try {
         int var10000 = d<"f">(this.n4, 3049829211836057887L, var1);
         if (var3 == null) {
            return (boolean)var10000;
         }

         if (var10000 > 0) {
            return true;
         }
      } catch (Pl var4) {
         throw d<"j">(var4, 3049972494072063376L, var1);
      }

      return false;
   }

   @Override
   public void A(KN param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/q9.ab J
      // 003: ldc2_w 116155583269025
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6782301333330325083
      // 00b: lload 2
      // 00c: invokedynamic j (JJ)[I bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: getfield a/q9.nr La/lZ;
      // 015: aload 0
      // 016: getfield a/q9.n8 La/MW;
      // 019: ldc2_w -6775067604348856964
      // 01c: lload 2
      // 01d: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: checkcast a/CJl
      // 025: aload 0
      // 026: getfield a/q9.nY La/Po;
      // 029: ldc2_w -6780527525612727076
      // 02c: lload 2
      // 02d: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: astore 5
      // 034: astore 4
      // 036: aload 5
      // 038: aload 4
      // 03a: ifnull 04f
      // 03d: ifnull 052
      // 040: goto 04d
      // 043: ldc2_w -6775120014597870022
      // 046: lload 2
      // 047: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: athrow
      // 04d: aload 5
      // 04f: goto 056
      // 052: aload 0
      // 053: getfield a/q9.n1 La/Is;
      // 056: astore 6
      // 058: aload 0
      // 059: getfield a/q9.nW La/a1;
      // 05c: ifnull 1bd
      // 05f: aload 6
      // 061: ifnull 1bd
      // 064: goto 071
      // 067: ldc2_w -6775120014597870022
      // 06a: lload 2
      // 06b: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: aload 0
      // 072: aload 4
      // 074: ifnull 0ae
      // 077: goto 084
      // 07a: ldc2_w -6775120014597870022
      // 07d: lload 2
      // 07e: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: athrow
      // 084: getfield a/q9.nq La/gP;
      // 087: ldc2_w -6780272583300919503
      // 08a: lload 2
      // 08b: invokedynamic f (Ljava/lang/Object;JJ)I bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: ifle 1bd
      // 093: goto 0a0
      // 096: ldc2_w -6775120014597870022
      // 099: lload 2
      // 09a: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: athrow
      // 0a0: aload 0
      // 0a1: goto 0ae
      // 0a4: ldc2_w -6775120014597870022
      // 0a7: lload 2
      // 0a8: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: athrow
      // 0ae: aload 4
      // 0b0: ifnull 0d8
      // 0b3: getfield a/q9.nT F
      // 0b6: invokestatic java/lang/Float.isNaN (F)Z
      // 0b9: ifeq 0d7
      // 0bc: goto 0c9
      // 0bf: ldc2_w -6775120014597870022
      // 0c2: lload 2
      // 0c3: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: fconst_0
      // 0ca: goto 110
      // 0cd: ldc2_w -6775120014597870022
      // 0d0: lload 2
      // 0d1: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: athrow
      // 0d7: aload 0
      // 0d8: ldc2_w -6773855043856091239
      // 0db: lload 2
      // 0dc: invokedynamic f (Ljava/lang/Object;JJ)F bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: aload 0
      // 0e2: ldc2_w -6781025779512583393
      // 0e5: lload 2
      // 0e6: invokedynamic f (Ljava/lang/Object;JJ)La/CJE; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: ldc2_w -6773821104144690704
      // 0ee: lload 2
      // 0ef: invokedynamic f (Ljava/lang/Object;JJ)F bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: fsub
      // 0f5: aload 0
      // 0f6: ldc2_w -6781025779512583393
      // 0f9: lload 2
      // 0fa: invokedynamic f (Ljava/lang/Object;JJ)La/CJE; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: ldc2_w -6774997682324481554
      // 102: lload 2
      // 103: invokedynamic f (Ljava/lang/Object;JJ)F bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: fsub
      // 109: aload 0
      // 10a: getfield a/q9.nT F
      // 10d: fsub
      // 10e: fconst_2
      // 10f: fdiv
      // 110: fstore 7
      // 112: aload 0
      // 113: aload 4
      // 115: ifnull 13d
      // 118: getfield a/q9.nT F
      // 11b: invokestatic java/lang/Float.isNaN (F)Z
      // 11e: ifeq 13c
      // 121: goto 12e
      // 124: ldc2_w -6775120014597870022
      // 127: lload 2
      // 128: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: fconst_0
      // 12f: goto 175
      // 132: ldc2_w -6775120014597870022
      // 135: lload 2
      // 136: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: athrow
      // 13c: aload 0
      // 13d: ldc2_w -6782377359544373994
      // 140: lload 2
      // 141: invokedynamic f (Ljava/lang/Object;JJ)F bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: aload 0
      // 147: ldc2_w -6781025779512583393
      // 14a: lload 2
      // 14b: invokedynamic f (Ljava/lang/Object;JJ)La/CJE; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: ldc2_w -6780890246714899783
      // 153: lload 2
      // 154: invokedynamic f (Ljava/lang/Object;JJ)F bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: fsub
      // 15a: aload 0
      // 15b: ldc2_w -6781025779512583393
      // 15e: lload 2
      // 15f: invokedynamic f (Ljava/lang/Object;JJ)La/CJE; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: ldc2_w -6780515025590198144
      // 167: lload 2
      // 168: invokedynamic f (Ljava/lang/Object;JJ)F bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: fsub
      // 16e: aload 0
      // 16f: getfield a/q9.nT F
      // 172: fsub
      // 173: fconst_2
      // 174: fdiv
      // 175: fstore 8
      // 177: aload 1
      // 178: aload 0
      // 179: getfield a/q9.nq La/gP;
      // 17c: aload 0
      // 17d: ldc2_w -6781025779512583393
      // 180: lload 2
      // 181: invokedynamic f (Ljava/lang/Object;JJ)La/CJE; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: ldc2_w -6773821104144690704
      // 189: lload 2
      // 18a: invokedynamic f (Ljava/lang/Object;JJ)F bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: fload 7
      // 191: fadd
      // 192: aload 0
      // 193: getfield a/q9.nA F
      // 196: fsub
      // 197: aload 0
      // 198: ldc2_w -6781025779512583393
      // 19b: lload 2
      // 19c: invokedynamic f (Ljava/lang/Object;JJ)La/CJE; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: ldc2_w -6780890246714899783
      // 1a4: lload 2
      // 1a5: invokedynamic f (Ljava/lang/Object;JJ)F bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: fload 8
      // 1ac: fadd
      // 1ad: aload 0
      // 1ae: getfield a/q9.nJ F
      // 1b1: fsub
      // 1b2: aload 6
      // 1b4: ldc2_w -6774326880071570099
      // 1b7: lload 2
      // 1b8: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;FFLjava/lang/Object;JJ)V bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: return
      // try (22 -> 26): 27 a/Pl
      // try (36 -> 41): 42 a/Pl
      // try (39 -> 49): 50 a/Pl
      // try (46 -> 59): 60 a/Pl
      // try (54 -> 65): 66 a/Pl
      // try (70 -> 75): 76 a/Pl
      // try (72 -> 82): 82 a/Pl
      // try (112 -> 118): 119 a/Pl
      // try (115 -> 125): 125 a/Pl
   }

   @Override
   protected void l(MQ param1, long param2, Po param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/q9.ab J
      // 003: ldc2_w 8006696902294
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w 4023687213285148562
      // 00c: lload 5
      // 00e: invokedynamic j (JJ)[I bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: aload 0
      // 014: aload 4
      // 016: putfield a/q9.nY La/Po;
      // 019: astore 7
      // 01b: aload 4
      // 01d: ldc2_w 4023541192961681055
      // 020: lload 5
      // 022: invokedynamic f (Ljava/lang/Object;JJ)J bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: aload 7
      // 029: ifnull 083
      // 02c: aload 0
      // 02d: getfield a/q9.nx J
      // 030: lcmp
      // 031: ifeq 06b
      // 034: goto 042
      // 037: ldc2_w 4021326144406403085
      // 03a: lload 5
      // 03c: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: athrow
      // 042: aload 0
      // 043: aload 4
      // 045: ldc2_w 4023541192961681055
      // 048: lload 5
      // 04a: invokedynamic f (Ljava/lang/Object;JJ)J bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: putfield a/q9.nx J
      // 052: aload 0
      // 053: ldc2_w 4019951377544183338
      // 056: lload 5
      // 058: invokedynamic f (Ljava/lang/Object;JJ)V bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: goto 06b
      // 060: ldc2_w 4021326144406403085
      // 063: lload 5
      // 065: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: athrow
      // 06b: lload 2
      // 06c: aload 7
      // 06e: ifnull 126
      // 071: getstatic a/q9.no J
      // 074: land
      // 075: goto 083
      // 078: ldc2_w 4021326144406403085
      // 07b: lload 5
      // 07d: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: lconst_0
      // 084: lcmp
      // 085: ifeq 110
      // 088: aload 4
      // 08a: ldc2_w 4020680102167994440
      // 08d: lload 5
      // 08f: invokedynamic Y (JJ)La/tG; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: aload 1
      // 095: ldc2_w 4019741098261245106
      // 098: lload 5
      // 09a: invokedynamic Y (JJ)La/Ko; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: aload 4
      // 0a1: ldc2_w 4020680102167994440
      // 0a4: lload 5
      // 0a6: invokedynamic Y (JJ)La/tG; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: ldc2_w 4021746063771409380
      // 0ae: lload 5
      // 0b0: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: ldc2_w 4022870936934424718
      // 0b8: lload 5
      // 0ba: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: ldc2_w 4020744876925323257
      // 0c2: lload 5
      // 0c4: invokedynamic Y (JJ)La/fQ; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: ldc2_w 4021577726025875309
      // 0cc: lload 5
      // 0ce: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;FLjava/lang/Object;JJ)La/a1; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: astore 8
      // 0d5: aload 7
      // 0d7: ifnull 105
      // 0da: aload 8
      // 0dc: aload 0
      // 0dd: getfield a/q9.nW La/a1;
      // 0e0: if_acmpeq 110
      // 0e3: goto 0f1
      // 0e6: ldc2_w 4021326144406403085
      // 0e9: lload 5
      // 0eb: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: aload 0
      // 0f2: aload 8
      // 0f4: putfield a/q9.nW La/a1;
      // 0f7: goto 105
      // 0fa: ldc2_w 4021326144406403085
      // 0fd: lload 5
      // 0ff: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: aload 0
      // 106: ldc2_w 4019951377544183338
      // 109: lload 5
      // 10b: invokedynamic f (Ljava/lang/Object;JJ)V bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: lload 2
      // 111: ldc2_w 4023859304523919226
      // 114: lload 5
      // 116: invokedynamic Y (JJ)La/Ko; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: ldc2_w 4019869477538494770
      // 11e: lload 5
      // 120: invokedynamic f (Ljava/lang/Object;JJ)J bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: land
      // 126: lconst_0
      // 127: lcmp
      // 128: ifeq 172
      // 12b: aload 0
      // 12c: aload 0
      // 12d: ldc2_w 4023859304523919226
      // 130: lload 5
      // 132: invokedynamic Y (JJ)La/Ko; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: aload 1
      // 138: ldc2_w 4023859304523919226
      // 13b: lload 5
      // 13d: invokedynamic Y (JJ)La/Ko; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: ldc2_w 4023598014662473943
      // 145: lload 5
      // 147: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)La/IO; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: getstatic a/q9.nz La/IO;
      // 14f: invokestatic java/util/Objects.requireNonNullElse (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 152: checkcast a/IO
      // 155: aload 4
      // 157: ldc2_w 4023430155879706330
      // 15a: lload 5
      // 15c: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: putfield a/q9.n1 La/Is;
      // 164: goto 172
      // 167: ldc2_w 4021326144406403085
      // 16a: lload 5
      // 16c: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: athrow
      // 172: return
      // try (11 -> 21): 22 a/Pl
      // try (17 -> 36): 37 a/Pl
      // try (41 -> 46): 47 a/Pl
      // try (79 -> 85): 86 a/Pl
      // try (81 -> 93): 94 a/Pl
      // try (110 -> 133): 134 a/Pl
   }

   @Override
   protected boolean k() {
      return true;
   }

   @Override
   protected void I(float param1, float param2, float param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/q9.ab J
      // 003: ldc2_w 85065752488768
      // 006: lxor
      // 007: lstore 5
      // 009: aload 0
      // 00a: getfield a/q9.nW La/a1;
      // 00d: astore 8
      // 00f: ldc2_w -9078896044036443580
      // 012: lload 5
      // 014: invokedynamic j (JJ)[I bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: aload 0
      // 01a: getfield a/q9.nY La/Po;
      // 01d: astore 9
      // 01f: astore 7
      // 021: aload 9
      // 023: aload 7
      // 025: ifnull 04a
      // 028: ifnonnull 048
      // 02b: goto 039
      // 02e: ldc2_w -9072267496715514405
      // 031: lload 5
      // 033: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: athrow
      // 039: bipush -1
      // 03a: goto 062
      // 03d: ldc2_w -9072267496715514405
      // 040: lload 5
      // 042: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: athrow
      // 048: aload 9
      // 04a: aload 0
      // 04b: getfield a/q9.nS La/MY;
      // 04e: ldc2_w -9071863885036135065
      // 051: lload 5
      // 053: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/CharSequence; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: ldc2_w -9077652586406446089
      // 05b: lload 5
      // 05d: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: istore 10
      // 064: aload 0
      // 065: getfield a/q9.nj Ljava/lang/StringBuilder;
      // 068: bipush 0
      // 069: invokevirtual java/lang/StringBuilder.setLength (I)V
      // 06c: iload 10
      // 06e: dup
      // 06f: istore 17
      // 071: aload 7
      // 073: ifnull 0be
      // 076: iflt 09f
      // 079: goto 087
      // 07c: ldc2_w -9072267496715514405
      // 07f: lload 5
      // 081: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: athrow
      // 087: iload 17
      // 089: sipush 18021
      // 08c: ldc2_w 7967737563714900217
      // 08f: lload 5
      // 091: lxor
      // 092: invokedynamic g (IJ)I bsm=a/q9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: ixor
      // 098: istore 18
      // 09a: aload 7
      // 09c: ifnonnull 38f
      // 09f: iload 17
      // 0a1: sipush 31869
      // 0a4: ldc2_w 7291319530383600358
      // 0a7: lload 5
      // 0a9: lxor
      // 0aa: invokedynamic g (IJ)I bsm=a/q9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: ixor
      // 0b0: goto 0be
      // 0b3: ldc2_w -9072267496715514405
      // 0b6: lload 5
      // 0b8: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: athrow
      // 0be: istore 18
      // 0c0: aload 7
      // 0c2: ifnonnull 38f
      // 0c5: aload 0
      // 0c6: getfield a/q9.nj Ljava/lang/StringBuilder;
      // 0c9: iload 10
      // 0cb: invokevirtual java/lang/StringBuilder.appendCodePoint (I)Ljava/lang/StringBuilder;
      // 0ce: pop
      // 0cf: goto 0dd
      // 0d2: ldc2_w -9072267496715514405
      // 0d5: lload 5
      // 0d7: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: aload 0
      // 0de: aload 7
      // 0e0: ifnull 161
      // 0e3: getfield a/q9.n4 La/kp;
      // 0e6: aload 0
      // 0e7: getfield a/q9.nj Ljava/lang/StringBuilder;
      // 0ea: ldc2_w -9078795346299411449
      // 0ed: lload 5
      // 0ef: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: aload 8
      // 0f6: ifnull 160
      // 0f9: goto 107
      // 0fc: ldc2_w -9072267496715514405
      // 0ff: lload 5
      // 101: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: athrow
      // 107: iload 10
      // 109: dup
      // 10a: aload 7
      // 10c: ifnull 158
      // 10f: goto 11d
      // 112: ldc2_w -9072267496715514405
      // 115: lload 5
      // 117: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: athrow
      // 11d: istore 17
      // 11f: ifge 13a
      // 122: iload 17
      // 124: sipush 17544
      // 127: ldc2_w 5614811279111049749
      // 12a: lload 5
      // 12c: lxor
      // 12d: invokedynamic g (IJ)I bsm=a/q9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: ixor
      // 133: istore 18
      // 135: aload 7
      // 137: ifnonnull 38f
      // 13a: iload 17
      // 13c: sipush 31117
      // 13f: ldc2_w 7003480394100764435
      // 142: lload 5
      // 144: lxor
      // 145: invokedynamic g (IJ)I bsm=a/q9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: goto 158
      // 14d: ldc2_w -9072267496715514405
      // 150: lload 5
      // 152: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: athrow
      // 158: ixor
      // 159: istore 18
      // 15b: aload 7
      // 15d: ifnonnull 38f
      // 160: aload 0
      // 161: fconst_0
      // 162: fconst_0
      // 163: ldc2_w -9070704437715243526
      // 166: lload 5
      // 168: invokedynamic f (Ljava/lang/Object;FFJJ)V bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: return
      // 16e: aload 0
      // 16f: getfield a/q9.nq La/gP;
      // 172: aload 0
      // 173: getfield a/q9.n4 La/kp;
      // 176: aload 8
      // 178: ldc_w Infinity
      // 17b: ldc2_w -9072331311841101994
      // 17e: lload 5
      // 180: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;FJJ)Z bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: pop
      // 186: aload 8
      // 188: ldc2_w -9077907158985626822
      // 18b: lload 5
      // 18d: invokedynamic f (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // 197: checkcast a/eS
      // 19a: ldc2_w -9070935161893301027
      // 19d: lload 5
      // 19f: invokedynamic f (Ljava/lang/Object;JJ)La/aO; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: astore 11
      // 1a6: aload 11
      // 1a8: iload 10
      // 1aa: ldc2_w -9077520417885298803
      // 1ad: lload 5
      // 1af: invokedynamic f (Ljava/lang/Object;IJJ)I bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: istore 12
      // 1b6: iload 12
      // 1b8: ifge 1ca
      // 1bb: aconst_null
      // 1bc: goto 1ec
      // 1bf: ldc2_w -9072267496715514405
      // 1c2: lload 5
      // 1c4: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: athrow
      // 1ca: aload 11
      // 1cc: ldc2_w -9077235735437196240
      // 1cf: lload 5
      // 1d1: invokedynamic f (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: iload 12
      // 1d8: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 1dd: checkcast a/L4
      // 1e0: iload 10
      // 1e2: ldc2_w -9070779470697026680
      // 1e5: lload 5
      // 1e7: invokedynamic f (Ljava/lang/Object;IJJ)La/k_; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: astore 13
      // 1ee: aload 7
      // 1f0: ifnull 2cf
      // 1f3: aload 13
      // 1f5: ifnull 257
      // 1f8: goto 206
      // 1fb: ldc2_w -9072267496715514405
      // 1fe: lload 5
      // 200: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: athrow
      // 206: aload 13
      // 208: ldc2_w -9077295193465890610
      // 20b: lload 5
      // 20d: invokedynamic f (Ljava/lang/Object;JJ)D bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: dconst_0
      // 213: aload 7
      // 215: ifnull 253
      // 218: goto 226
      // 21b: ldc2_w -9072267496715514405
      // 21e: lload 5
      // 220: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: athrow
      // 226: dcmpg
      // 227: ifle 257
      // 22a: goto 238
      // 22d: ldc2_w -9072267496715514405
      // 230: lload 5
      // 232: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: athrow
      // 238: aload 13
      // 23a: ldc2_w -9077837747220584182
      // 23d: lload 5
      // 23f: invokedynamic f (Ljava/lang/Object;JJ)D bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: dconst_0
      // 245: goto 253
      // 248: ldc2_w -9072267496715514405
      // 24b: lload 5
      // 24d: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 252: athrow
      // 253: dcmpg
      // 254: ifgt 2d0
      // 257: aload 0
      // 258: fconst_0
      // 259: putfield a/q9.nA F
      // 25c: aload 0
      // 25d: fconst_0
      // 25e: putfield a/q9.nJ F
      // 261: aload 0
      // 262: ldc NaN
      // 264: putfield a/q9.nT F
      // 267: aload 0
      // 268: aload 0
      // 269: getfield a/q9.nq La/gP;
      // 26c: ldc2_w -9077954145174078302
      // 26f: lload 5
      // 271: invokedynamic f (Ljava/lang/Object;JJ)F bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 276: aload 0
      // 277: getfield a/q9.nq La/gP;
      // 27a: ldc2_w -9071392462341225572
      // 27d: lload 5
      // 27f: invokedynamic f (Ljava/lang/Object;JJ)F bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 284: ldc2_w -9070704437715243526
      // 287: lload 5
      // 289: invokedynamic f (Ljava/lang/Object;FFJJ)V bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28e: aload 0
      // 28f: aload 0
      // 290: getfield a/q9.nq La/gP;
      // 293: ldc2_w -9071506878307941625
      // 296: lload 5
      // 298: invokedynamic f (Ljava/lang/Object;JJ)F bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: ldc2_w -9070552319848811331
      // 2a0: lload 5
      // 2a2: invokedynamic f (Ljava/lang/Object;FJJ)V bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: aload 0
      // 2a8: aload 0
      // 2a9: getfield a/q9.nq La/gP;
      // 2ac: ldc2_w -9077954145174078302
      // 2af: lload 5
      // 2b1: invokedynamic f (Ljava/lang/Object;JJ)F bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b6: fload 2
      // 2b7: ldc2_w -9079072486638165816
      // 2ba: lload 5
      // 2bc: invokedynamic f (Ljava/lang/Object;FFJJ)V bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c1: goto 2cf
      // 2c4: ldc2_w -9072267496715514405
      // 2c7: lload 5
      // 2c9: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ce: athrow
      // 2cf: return
      // 2d0: aload 8
      // 2d2: ldc2_w -9077735903369010453
      // 2d5: lload 5
      // 2d7: invokedynamic f (Ljava/lang/Object;JJ)F bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dc: fstore 14
      // 2de: aload 0
      // 2df: fload 14
      // 2e1: putfield a/q9.nT F
      // 2e4: aload 13
      // 2e6: ldc2_w -9077295193465890610
      // 2e9: lload 5
      // 2eb: invokedynamic f (Ljava/lang/Object;JJ)D bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f0: fload 14
      // 2f2: f2d
      // 2f3: dmul
      // 2f4: d2f
      // 2f5: fstore 15
      // 2f7: aload 13
      // 2f9: ldc2_w -9077837747220584182
      // 2fc: lload 5
      // 2fe: invokedynamic f (Ljava/lang/Object;JJ)D bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 303: fload 14
      // 305: f2d
      // 306: dmul
      // 307: d2f
      // 308: fstore 16
      // 30a: aload 0
      // 30b: aload 13
      // 30d: ldc2_w -9072042652867207989
      // 310: lload 5
      // 312: invokedynamic f (Ljava/lang/Object;JJ)D bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 317: fload 14
      // 319: f2d
      // 31a: dmul
      // 31b: d2f
      // 31c: fload 14
      // 31e: fload 15
      // 320: fsub
      // 321: fconst_2
      // 322: fdiv
      // 323: fsub
      // 324: putfield a/q9.nA F
      // 327: aload 0
      // 328: aload 0
      // 329: getfield a/q9.nq La/gP;
      // 32c: ldc2_w -9071506878307941625
      // 32f: lload 5
      // 331: invokedynamic f (Ljava/lang/Object;JJ)F bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 336: aload 13
      // 338: ldc2_w -9072438294435063334
      // 33b: lload 5
      // 33d: invokedynamic f (Ljava/lang/Object;JJ)D bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 342: fload 14
      // 344: f2d
      // 345: dmul
      // 346: d2f
      // 347: fsub
      // 348: fload 14
      // 34a: fload 16
      // 34c: fsub
      // 34d: fconst_2
      // 34e: fdiv
      // 34f: fsub
      // 350: putfield a/q9.nJ F
      // 353: aload 0
      // 354: fload 14
      // 356: fload 14
      // 358: ldc2_w -9070704437715243526
      // 35b: lload 5
      // 35d: invokedynamic f (Ljava/lang/Object;FFJJ)V bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 362: aload 0
      // 363: aload 0
      // 364: getfield a/q9.nq La/gP;
      // 367: ldc2_w -9071506878307941625
      // 36a: lload 5
      // 36c: invokedynamic f (Ljava/lang/Object;JJ)F bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 371: aload 0
      // 372: getfield a/q9.nJ F
      // 375: fsub
      // 376: ldc2_w -9070552319848811331
      // 379: lload 5
      // 37b: invokedynamic f (Ljava/lang/Object;FJJ)V bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 380: aload 0
      // 381: fload 14
      // 383: fload 2
      // 384: ldc2_w -9079072486638165816
      // 387: lload 5
      // 389: invokedynamic f (Ljava/lang/Object;FFJJ)V bsm=a/q9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38e: return
      // 38f: iload 18
      // 391: iload 17
      // 393: ixor
      // 394: sipush 31117
      // 397: ldc2_w 7003480394100764435
      // 39a: lload 5
      // 39c: lxor
      // 39d: invokedynamic g (IJ)I bsm=a/q9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a2: ixor
      // 3a3: tableswitch 29 0 3 -565 -734 -710 -579
      // 3c0: aconst_null
      // 3c1: athrow
      // try (14 -> 18): 19 a/Pl
      // try (17 -> 25): 25 a/Pl
      // try (46 -> 49): 50 a/Pl
      // try (62 -> 71): 72 a/Pl
      // try (77 -> 84): 85 a/Pl
      // try (89 -> 100): 101 a/Pl
      // try (92 -> 109): 110 a/Pl
      // try (124 -> 132): 133 a/Pl
      // try (174 -> 178): 178 a/Pl
      // try (194 -> 198): 199 a/Pl
      // try (196 -> 210): 211 a/Pl
      // try (203 -> 217): 218 a/Pl
      // try (215 -> 227): 228 a/Pl
      // try (232 -> 276): 277 a/Pl
   }

   @Override
   protected int W() {
      return 0;
   }

   @Override
   public long G() {
      return nI;
   }

   @Override
   public void i(cJ var1) {
      long var2 = ab ^ 99783917018429L;
      d<"f">(this.nr, var1, -5448137099682378957L, var2);
   }

   static {
      long var16 = ab ^ 94047030013186L;
      c();
      Cipher var5;
      Cipher var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var11 = new long[5];
      int var8 = 0;
      String var9 = "\u009eZ\u0086iPÊß\u0080:\u0002ãN.¨N,´vß\u008c!9¥W";
      int var10 = "\u009eZ\u0086iPÊß\u0080:\u0002ãN.¨N,´vß\u008c!9¥W".length();
      byte var7 = 0;

      label33:
      while (true) {
         int var10001 = var7;
         var7 += 8;
         byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
         long[] var19 = var11;
         var10001 = var8++;
         long var24 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var28 = -1;

         while (true) {
            long var13 = var24;
            byte[] var15 = var5.doFinal(
               new byte[]{
                  (byte)(var13 >>> 56),
                  (byte)(var13 >>> 48),
                  (byte)(var13 >>> 40),
                  (byte)(var13 >>> 32),
                  (byte)(var13 >>> 24),
                  (byte)(var13 >>> 16),
                  (byte)(var13 >>> 8),
                  (byte)var13
               }
            );
            long var31 = (var15[0] & 255L) << 56
               | (var15[1] & 255L) << 48
               | (var15[2] & 255L) << 40
               | (var15[3] & 255L) << 32
               | (var15[4] & 255L) << 24
               | (var15[5] & 255L) << 16
               | (var15[6] & 255L) << 8
               | var15[7] & 255L;
            switch (var28) {
               case 0:
                  var19[var10001] = var31;
                  if (var7 >= var10) {
                     bb = var11;
                     db = new ConcurrentHashMap();
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 1947469730514423431L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)(var2 >>> 56),
                           (byte)(var2 >>> 48),
                           (byte)(var2 >>> 40),
                           (byte)(var2 >>> 32),
                           (byte)(var2 >>> 24),
                           (byte)(var2 >>> 16),
                           (byte)(var2 >>> 8),
                           (byte)var2
                        }
                     );
                     long var27 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     byte var23 = -1;
                     gb = var27;
                     no = d<"f">(d<"Y">(-4297366455983956186L, var16), -4297239724816463194L, var16);
                     nI = d<"f">(d<"Y">(-4297366455983956186L, var16), -4297239724816463194L, var16)
                        | d<"f">(d<"Y">(-4304372007701603090L, var16), -4297239724816463194L, var16);
                     nz = new IO(d<"Y">(-4297824579555742575L, var16), 1.0F);
                     return;
                  }
                  break;
               default:
                  var19[var10001] = var31;
                  if (var7 < var10) {
                     continue label33;
                  }

                  var9 = "ÆE¹ÛR\u0083õß§Æ\u0089¥!\t\u0092å";
                  var10 = "ÆE¹ÛR\u0083õß§Æ\u0089¥!\t\u0092å".length();
                  var7 = 0;
            }

            byte var22 = var7;
            var7 += 8;
            var12 = var9.substring(var22, var7).getBytes("ISO-8859-1");
            var19 = var11;
            var10001 = var8++;
            var24 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            var28 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5259;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = db.get(var14);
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
      long var5 = bb[var3];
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
      Object[] var9 = (Object[])eb.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            eb.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/q9", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = db.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int b(int var0, long var1, int var3, int var4, long var5) {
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
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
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
         throw new RuntimeException("a/q9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (kb[var4] != null) {
         return var4;
      }

      Object var5 = ib[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 3;
         case 1 -> 14;
         case 2 -> 63;
         case 3 -> 0;
         case 4 -> 23;
         case 5 -> 31;
         case 6 -> 52;
         case 7 -> 47;
         case 8 -> 60;
         case 9 -> 22;
         case 10 -> 57;
         case 11 -> 10;
         case 12 -> 29;
         case 13 -> 34;
         case 14 -> 32;
         case 15 -> 55;
         case 16 -> 6;
         case 17 -> 30;
         case 18 -> 61;
         case 19 -> 41;
         case 20 -> 58;
         case 21 -> 53;
         case 22 -> 15;
         case 23 -> 13;
         case 24 -> 21;
         case 25 -> 62;
         case 26 -> 12;
         case 27 -> 28;
         case 28 -> 56;
         case 29 -> 18;
         case 30 -> 24;
         case 31 -> 35;
         case 32 -> 38;
         case 33 -> 25;
         case 34 -> 4;
         case 35 -> 40;
         case 36 -> 39;
         case 37 -> 9;
         case 38 -> 36;
         case 39 -> 43;
         case 40 -> 27;
         case 41 -> 50;
         case 42 -> 7;
         case 43 -> 2;
         case 44 -> 33;
         case 45 -> 19;
         case 46 -> 45;
         case 47 -> 42;
         case 48 -> 59;
         case 49 -> 20;
         case 50 -> 44;
         case 51 -> 11;
         case 52 -> 49;
         case 53 -> 17;
         case 54 -> 8;
         case 55 -> 48;
         case 56 -> 16;
         case 57 -> 37;
         case 58 -> 51;
         case 59 -> 5;
         case 60 -> 46;
         case 61 -> 1;
         case 62 -> 54;
         default -> 26;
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

      kb[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      ib[0] = "TH4f";
      ib[1] = "\u0013\u00163O";
      ib[2] = "yys\u0004";
      ib[3] = "=f)s";
      ib[4] = float.class;
      kb[4] = "java/lang/Float";
      ib[5] = "\"S\\Z";
      ib[6] = "\u0001Y#}";
      ib[7] = ":D7\u000f";
      ib[8] = "\\\u0001n\r";
      ib[9] = "!\u001cKK";
      ib[10] = long.class;
      kb[10] = "java/lang/Long";
      ib[11] = "2@\u001b+";
      ib[12] = ";Tb2";
      ib[13] = "\u0012o";
      ib[14] = void.class;
      kb[14] = "java/lang/Void";
      ib[15] = ",!b4";
      ib[16] = "Js(-~";
      ib[17] = "\u001d-\u001f\u001c";
      ib[18] = "LeA\u0012";
      ib[19] = int.class;
      kb[19] = "java/lang/Integer";
      ib[20] = "o4Nb";
      ib[21] = "\u0005f\u001bt`\u0000\u000ei\n;\u0001\u000e\u0005b\u000ea";
      ib[22] = "\u0000&X\u001e";
      ib[23] = "}0)Z\u0014";
      ib[24] = "D\u0006\u0005\u0017";
      ib[25] = boolean.class;
      kb[25] = "java/lang/Boolean";
      ib[26] = "2\u001d";
      ib[27] = "P\u000fT\u001b";
      ib[28] = "\n!BY";
      ib[29] = "\u001c\u0005\u0006r}H\u0017\n\u0017=\u0010L\u0017\u0016#v\"Q\u0013\n\u0013v";
      ib[30] = "\u0006\b \u000e";
      ib[31] = "{'\u0010P";
      ib[32] = "\u001dF\u0016\t";
      ib[33] = double.class;
      kb[33] = "java/lang/Double";
      ib[34] = "y7\"[";
      ib[35] = "j\u000e\n\u001b";
      ib[36] = "M,*AxiS$0\u000e\u001auT9";
      ib[37] = "i\u00106\u000b";
      ib[38] = "9% _\u000e|#$5\u0015pCR =]Au00-\u001fJ\u001fh;>\\N|o'l\u0006p%\")e[\u0013\">{?eNxh+l\u0019Nf81\\T\n'brg^\u001egoK";
      ib[39] = "X\u000ege`ATO%c\u0011xj\u007fz!+YA\u001bxftT;";
      ib[40] = "\u0016\u000115\r5\r\u0015,\rtDH\u001b(4\u000b'O\u0007zn5~\u0002\ts3Vy\u001e[)\r\u0004>J[s6\u000e*\nVJ";
      ib[41] = "9\u0011\u0018.'%\"_\bv\u001e\u0016^M\nqz+>\u001e\u0017wbW;D\u001fqz(e\u001b\u0013)\u001e";
      ib[42] = "\u007fV/\u0018p\u0005dB2 &t!L6\u0019v\u0017&PdCHEa\u0004d\u0019sOuDi ";
      ib[43] = "\u0017oq<K\u0018H{ v.\u0011*;ta\u001f\rZd`0U";
      ib[44] = "\u001cu%?MD\u0007a8\u0007-5Bo<>KVEsndu";
      ib[45] = ";5\u0012fl,d!C,\t8\u0006c\u0015i`1c:B*b\\";
      ib[46] = "\u0013\t*TH4\b\u001d7l\u0010EF\u0019i\\I~L\r)Qp";
      ib[47] = "\u0003#8\t!\u0001\u0010>|\u0007N\u001d\u0002@}\u0019,ZW#z\u0005~\u0000i";
      ib[48] = "\u001d\u0014~AKU\u001f\u0013 V0~\u007f\u001bb@TF\u001fH\u007fFL:";
      ib[49] = "07qdwEnh}<\u0013t,Ryl\"F-7~lz\nU";
      ib[50] = "E=q\u0004IP^)l<\u0018!Z1:\u0001\f\u0011\u001ekj<\nG\u0011jw\fN\u001dAW";
      ib[51] = "\u0016q|\u0018=]\u0006a>\u0013WU}r'N0D\u0012p \u0010'?A <\u0013i\u0007\u0019,5YW\u0005\rr}\u00174\u0002\u0011 ')7FD.8T2\u000e\u0019nD";
      ib[52] = "d=hJ/]71qCW^\n8mDoPm?p^&3;:*\u0017n\b1.j\u001aW";
      ib[53] = "@T!?&yCL,dC))L<m},\u0019O$`&";
      ib[54] = "\u0007'G\u0019\u0016t[8H\\n^>mI\u001b\u001fiFg@\u0001U\f\u0004'L\\Po\u0003;\u001e\u0006n7[/V\u0001\bkP-QeR<Fm\u0010]\n0O'.";
      ib[55] = "\u0013@\u007fXP)M\u001fs\u00004\u0018\u000b%wP\u0005*\u000e@pP]fv";
      ib[56] = "b~C`|moj\u00185\u0017\u0011\u0005rK4*-=q\u0015bk\\";
      ib[57] = "fl\u0004Mk\u0011le\u001e\u0007\u000e\t\\1\u001dB\u007f\f$;\u0014X5";
      ib[58] = "\u001a}gIUzFveN1]!#zIIxG\u007fqKN";
      ib[59] = "10\u0003jA'f&\u0018'.p\u0001 O$J,`*I-D\u00170;Kf\u0017,:/\u000bk.";
      ib[60] = "L\u000b\fm\u0001{_\u0016Hcng\u0016hI}\f \u0018\u000bNa^z&";
      ib[61] = "|.\u0000Bx\u0019(~\u000eAE\f\u0011(\u0013O~]q?\u001aJ<e";
      ib[62] = "q\t^\u00023<a\u0019\u001c\tY?\u001aR\u0016Q``yU\n\u0003:^";
      ib[63] = "u\u0000x\u001a0\te\u0010:\u0011Z!\u001e[0IcU}\\,\u001b9k";
      ib[64] = ".{{.$#=f? K?\u0000\u0018>>)xz{9\"{\"D";
      ib[65] = "z}\u0010-`A!3\rg_^\u001bn\u0000td\u0011t5Ni.";
      ib[66] = "O\u000f\u007fO\u00113\u0017\u0003v\u0005/D8?\u007fEAo\u0012Cb\fJls";
      ib[67] = ".M\"X\u001e_>]`StZE\u0016j\u000bM\u0003&\u0011vY\u0017=";
      ib[68] = "\u0015\u0006\u001bD\u0012RM\n\u0012\u000e,\bh6Y\u000eNS\u0017U^\u0012\u001c\t)";
      ib[69] = "\u0018%VF%fFzZ\u001eAW\u0019@^Npe\u0005%YN()}";
      ib[70] = "R_\u0003\fl(IK\u001e4(Y\\V\u0007T;;OKCZT";
      ib[71] = "!:\u0015^>N}%\u001a\u001bFK\u0018)LL{G *\u0012\u001a:6t1\u001aF:V',\u001c^F";
      ib[72] = "N\u001c\u000bk%S\u0012\u0003\u0004.]IwV\u0005i,N\u000f\\\fsf+M\u001c\u0000.cHJ\u0000Rt]";
      ib[73] = "p\u0006ZDj\u001arA\u0005I\u0010\u001e\u0014\u0016\u001bFt\u0002tE\u0006@l~x\u0001\u0006Dl\u001e+\u001c\u0000\\\u0010";
      ib[74] = "?H;\u0015_/a\u00177M;\u001e\u000b-3\u001d\n,\"H4\u001dR`Z";
      ib[75] = "4{1+Ny$ks $i_vr|@g?%ozX\u001b";
      ib[76] = "\u001a-l\tJA\u0002h?TqDzvx\u000bOX\u0007s0V\u000f$";
      ib[77] = "\u0015=cq\u0006`\u0017z<||C(A!%\u0012`\u0010=<l\u0019cq";
      ib[78] = "\u0007[Qx\b\b\u0014F\u0015vg\u0014\n8\u0014h\u0005SS[\u0013tW\tm";
      ib[79] = "\u0006XdvN\u001bUT}\u007f6\u0011hJp*_OSDarVuQUwgN\r\rJx\"6K\u000f\u001f~+JK\u0011Od\u001b";
      ib[80] = "fw-\u001d\u0014s}c0%P\u0002?t:\u0014Ir``k^,?g%$EQ=? f%\u0015rka.]Imd$V\u001bK8b-*\u001bUhx\u001d";
      ib[81] = "\u0015\u0019K\u0002}8I\u0006DG\u0005\u001a,VI@l-I\u000f\u001e\u0003n@";
      ib[82] = "\u0002kaBp`\u0000'dX\u0014r=&b_%~Myv\u000eo\u001b\u0000~3Atf\u0002&6\u0003\u0014";
      ib[83] = "\u0018\u0016\u00017'W\u0003\u0002\u001c\u000f_&F\f\u00186!EA\u0010Jl\u001f\u001c\f\u001eC1|\u001b\u0010L\u0019\u000f.\\DLC4$H\u0004Az";
      ib[84] = "\u001c\u001e\u0004[V\u0019K\b\u001f\u00169O,\u000eH\u0015]\u0012M\u0004N\u001cS)";
      ib[85] = "f')gTW}34_\u0017&8=0fRE?!b<l";
      ib[86] = "(Kn.fjw_?d\u0003}p\"?vo+pR`b>a";
      ib[87] = "u&+\u00148uw!u\u0003CT\u0017&|\u001d~k/%\"K?\u001a&?tCz!,+4NC";
      ib[88] = "i\u001e/'LMkR*=([VS,:\u0019S&\f8kS6l\u001e'o\u0016Uk\u0002u5(\f&\f|hK\u000b:^&V";
      ib[89] = "T\u001f$\u001e'N\u000fQ9T\u0018a5\f4G#\u001eZWzZi";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = ib[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(kb[var4], false, q9.class.getClassLoader());
            ib[var4] = var5;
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
      Object var5 = ib[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = kb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            ib[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  ib[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(1496762094437414L, 0L);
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
      Object var5 = ib[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = kb[var4];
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
            ib[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(1496762094437414L, 0L);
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
                  ib[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(1496762094437414L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 214 && var8 != 231 && var8 != 'Y' && var8 != 162) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)ib[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'f') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'j') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)ib[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 214) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 231) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Y') {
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
         throw new RuntimeException("a/q9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
