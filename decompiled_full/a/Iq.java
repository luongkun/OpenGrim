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

public class Iq extends ID {
   private static final vQ py;
   private static final float pl = 290.0F;
   private static final float pD = 60.0F;
   private static final IO pL;
   private static final IO pf;
   public final Mk pq;
   public final M8 pc;
   private final G4 p7;
   private final Vf pK;
   private @Nullable Le pA;
   private @Nullable f pk;
   private @Nullable Po p9;
   private @Nullable Is pb;
   private float pr;
   private long pR;
   private float pO;
   private static final long ab = odd.SI(MethodHandles.lookup().lookupClass());
   private static final long[] rb;
   private static final ConcurrentMap tb;
   private static final Map ub = new HashMap(13);
   private static final Object[] vb = new Object[88];
   private static final String[] wb = new String[88];

   public Iq() {
      long var1 = ab ^ 21178118124542L;
      super();
      this.pq = new Mk(this, 60.0F, f<"S">(2707605572289734945L, var1));
      this.pc = new M8(this, false, f<"S">(2707605572289734945L, var1));
      this.p7 = f<"Y">(14.0, 2705828328408716847L, var1);
      this.pK = new Vf(this);
      this.pr = Float.NaN;
      this.pR = e<"s">(6577, 4911566963092043987L ^ var1);
      this.pO = Float.NaN;
      f<"ö">(f<"h">(this, 2704663269672999083L, var1), false, 2704541512561075104L, var1);
   }

   @Override
   protected int W() {
      return 2;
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
      // 00: getstatic a/Iq.ab J
      // 03: ldc2_w 70515475358116
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w 4023526508915519146
      // 0c: lload 5
      // 0e: invokedynamic Y (JJ)Z bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: istore 7
      // 15: aload 0
      // 16: iload 7
      // 18: ifne 4e
      // 1b: aload 1
      // 1c: lload 2
      // 1d: aload 4
      // 1f: invokespecial a/ID.l (La/MQ;JLa/Po;)V
      // 22: aload 0
      // 23: getfield a/Iq.p9 La/Po;
      // 26: aload 4
      // 28: if_acmpeq 52
      // 2b: goto 39
      // 2e: ldc2_w 4019527984325633015
      // 31: lload 5
      // 33: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: aload 0
      // 3a: aload 4
      // 3c: putfield a/Iq.p9 La/Po;
      // 3f: aload 0
      // 40: goto 4e
      // 43: ldc2_w 4019527984325633015
      // 46: lload 5
      // 48: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aconst_null
      // 4f: putfield a/Iq.pb La/Is;
      // 52: return
      // try (8 -> 19): 20 a/Pl
      // try (11 -> 28): 29 a/Pl
   }

   @Override
   protected void I(float var1, float var2, float var3, float var4) {
      long var5 = ab ^ 11235441153138L;
      long var7 = var5 ^ 16905267408603L;
      boolean var10000 = f<"Y">(-9079192943794824324L, var5);
      f<"ö">(this, new Object[]{var7}, -9071392386098662805L, var5);
      float var10 = this.pO;
      boolean var9 = var10000;

      label37: {
         label36: {
            try {
               var16 = this;
               if (var9) {
                  break label37;
               }

               if (f<"ö">(this, -9077780439996163162L, var5) <= 0) {
                  break label36;
               }
            } catch (Pl var14) {
               throw f<"Y">(var14, -9070687864569850335L, var5);
            }

            OB var11 = f<"ö">(this, 0, -9077039004381964874L, var5);
            f<"ö">(var11, 290.0F, 290.0F, 60.0F, 60.0F, -9078088362051729629L, var5);
            f<"ö">(this, var11, 0.0F, 0.0F, -9077345882720506514L, var5);
         }

         var16 = this;
      }

      label28: {
         label27: {
            try {
               if (var9) {
                  break label28;
               }

               if (f<"ö">(var16, -9077780439996163162L, var5) <= 1) {
                  break label27;
               }
            } catch (Pl var13) {
               throw f<"Y">(var13, -9070687864569850335L, var5);
            }

            OB var15 = f<"ö">(this, 1, -9077039004381964874L, var5);
            float var12 = Math.max(126.0F, var10 - 60.0F);
            f<"ö">(var15, 290.0F, 290.0F, var12, var12, -9078088362051729629L, var5);
            f<"ö">(this, var15, 0.0F, 60.0F, -9077345882720506514L, var5);
            f<"ö">(f<"ö">(var15, -9071603578764840657L, var5), f<"ö">(this.pc, -9077448630587517621L, var5), -9071559057333275583L, var5);
         }

         var16 = this;
      }

      f<"ö">(var16, 290.0F, var10, -9072366303746323031L, var5);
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
      // 000: getstatic a/Iq.ab J
      // 003: ldc2_w 51464609773459
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 6527537607366
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w -6782105588700383075
      // 014: lload 2
      // 015: invokedynamic Y (JJ)Z bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: aload 0
      // 01b: getfield a/Iq.p9 La/Po;
      // 01e: astore 7
      // 020: istore 6
      // 022: aload 7
      // 024: ifnonnull 032
      // 027: return
      // 028: ldc2_w -6773601257334753856
      // 02b: lload 2
      // 02c: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: athrow
      // 032: aload 0
      // 033: ldc2_w -6774552034853068893
      // 036: lload 2
      // 037: invokedynamic ö (Ljava/lang/Object;JJ)La/Pk; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: ldc2_w -6781211937583839421
      // 03f: lload 2
      // 040: invokedynamic ö (Ljava/lang/Object;JJ)F bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: fconst_0
      // 046: fconst_1
      // 047: invokestatic java/lang/Math.clamp (FFF)F
      // 04a: fstore 8
      // 04c: iload 6
      // 04e: ifne 10b
      // 051: aload 0
      // 052: getfield a/Iq.pb La/Is;
      // 055: ifnull 0c0
      // 058: goto 065
      // 05b: ldc2_w -6773601257334753856
      // 05e: lload 2
      // 05f: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: athrow
      // 065: aload 0
      // 066: iload 6
      // 068: ifne 10c
      // 06b: goto 078
      // 06e: ldc2_w -6773601257334753856
      // 071: lload 2
      // 072: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: getfield a/Iq.pr F
      // 07b: fload 8
      // 07d: fcmpl
      // 07e: ifne 0c0
      // 081: goto 08e
      // 084: ldc2_w -6773601257334753856
      // 087: lload 2
      // 088: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: aload 0
      // 08f: iload 6
      // 091: ifne 10c
      // 094: goto 0a1
      // 097: ldc2_w -6773601257334753856
      // 09a: lload 2
      // 09b: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: getfield a/Iq.pR J
      // 0a4: aload 7
      // 0a6: ldc2_w -6780676030813628641
      // 0a9: lload 2
      // 0aa: invokedynamic ö (Ljava/lang/Object;JJ)J bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: lcmp
      // 0b0: ifeq 11a
      // 0b3: goto 0c0
      // 0b6: ldc2_w -6773601257334753856
      // 0b9: lload 2
      // 0ba: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: athrow
      // 0c0: aload 0
      // 0c1: aload 7
      // 0c3: aload 7
      // 0c5: fload 8
      // 0c7: lload 4
      // 0c9: bipush 3
      // 0ca: anewarray 163
      // 0cd: dup_x2
      // 0ce: dup_x2
      // 0cf: pop
      // 0d0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d3: bipush 2
      // 0d4: swap
      // 0d5: aastore
      // 0d6: dup_x1
      // 0d7: swap
      // 0d8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0db: bipush 1
      // 0dc: swap
      // 0dd: aastore
      // 0de: dup_x1
      // 0df: swap
      // 0e0: bipush 0
      // 0e1: swap
      // 0e2: aastore
      // 0e3: ldc2_w -6774499729914986239
      // 0e6: lload 2
      // 0e7: invokedynamic Y (Ljava/lang/Object;JJ)La/pD; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: ldc2_w -6780586549269400761
      // 0ef: lload 2
      // 0f0: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: putfield a/Iq.pb La/Is;
      // 0f8: aload 0
      // 0f9: fload 8
      // 0fb: putfield a/Iq.pr F
      // 0fe: goto 10b
      // 101: ldc2_w -6773601257334753856
      // 104: lload 2
      // 105: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: aload 0
      // 10c: aload 7
      // 10e: ldc2_w -6780676030813628641
      // 111: lload 2
      // 112: invokedynamic ö (Ljava/lang/Object;JJ)J bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: putfield a/Iq.pR J
      // 11a: aload 1
      // 11b: ldc2_w -6782047231042602184
      // 11e: lload 2
      // 11f: invokedynamic ö (Ljava/lang/Object;JJ)V bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: aload 1
      // 125: fconst_0
      // 126: fconst_0
      // 127: aload 0
      // 128: ldc2_w -6773679366188164481
      // 12b: lload 2
      // 12c: invokedynamic ö (Ljava/lang/Object;JJ)F bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: aload 0
      // 132: ldc2_w -6780261302517892507
      // 135: lload 2
      // 136: invokedynamic ö (Ljava/lang/Object;JJ)F bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: ldc2_w -6775488478318255268
      // 13e: lload 2
      // 13f: invokedynamic ö (Ljava/lang/Object;FFFFJJ)V bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: aload 1
      // 145: ldc_w 7.0
      // 148: ldc2_w -6774776514712365093
      // 14b: lload 2
      // 14c: invokedynamic ö (Ljava/lang/Object;FJJ)V bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: aload 1
      // 152: ldc2_w -6773518572083599057
      // 155: lload 2
      // 156: invokedynamic S (JJ)La/CJr; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: fconst_0
      // 15c: fconst_0
      // 15d: aload 0
      // 15e: ldc2_w -6773679366188164481
      // 161: lload 2
      // 162: invokedynamic ö (Ljava/lang/Object;JJ)F bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: aload 0
      // 168: ldc2_w -6780261302517892507
      // 16b: lload 2
      // 16c: invokedynamic ö (Ljava/lang/Object;JJ)F bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: aload 0
      // 172: getfield a/Iq.p7 La/G4;
      // 175: ldc2_w -6782196452724907433
      // 178: lload 2
      // 179: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;FFFFLjava/lang/Object;JJ)V bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: aload 1
      // 17f: fconst_0
      // 180: fconst_0
      // 181: aload 0
      // 182: ldc2_w -6773679366188164481
      // 185: lload 2
      // 186: invokedynamic ö (Ljava/lang/Object;JJ)F bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: aload 0
      // 18c: ldc2_w -6780261302517892507
      // 18f: lload 2
      // 190: invokedynamic ö (Ljava/lang/Object;JJ)F bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: aload 0
      // 196: getfield a/Iq.p7 La/G4;
      // 199: aload 0
      // 19a: getfield a/Iq.pb La/Is;
      // 19d: ldc2_w -6775640168345177759
      // 1a0: lload 2
      // 1a1: invokedynamic ö (Ljava/lang/Object;FFFFLjava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: aload 1
      // 1a7: ldc2_w -6775153156418145717
      // 1aa: lload 2
      // 1ab: invokedynamic ö (Ljava/lang/Object;JJ)V bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: return
      // try (17 -> 20): 20 a/Pl
      // try (35 -> 40): 41 a/Pl
      // try (37 -> 48): 49 a/Pl
      // try (45 -> 57): 58 a/Pl
      // try (53 -> 65): 66 a/Pl
      // try (62 -> 77): 78 a/Pl
      // try (70 -> 117): 118 a/Pl
   }

   private static pD h(Object[] var0) {
      float var1 = (Float)var0[1];
      long var3 = (Long)var0[2];
      Po var2 = (Po)var0[0];
      var3 = ab ^ var3;
      pD var5 = f<"ö">(var2, pL, -4225263832861451878L, var3);
      return f<"ö">(
         f<"ö">(f<"ö">(var5, 255.0F * var1, -4224834382546112478L, var3), f<"ö">(var2, pf, -4225263832861451878L, var3), 0.3F, -4231988386539614407L, var3),
         f<"ö">(var5, 0.75, -4224687104827081194L, var3),
         var1,
         -4231988386539614407L,
         var3
      );
   }

   private void p(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic a/Iq.ab J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 96871262982599
      // 017: lxor
      // 018: lstore 4
      // 01a: pop2
      // 01b: ldc2_w -379030280057773119
      // 01e: lload 2
      // 01f: invokedynamic Y (JJ)Z bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: aload 0
      // 025: getfield a/Iq.pq La/Mk;
      // 028: ldc2_w -379365296504199590
      // 02b: lload 2
      // 02c: invokedynamic ö (Ljava/lang/Object;JJ)F bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: fstore 7
      // 033: istore 6
      // 035: aload 0
      // 036: ldc2_w -387135289529854928
      // 039: lload 2
      // 03a: invokedynamic ö (Ljava/lang/Object;JJ)La/f; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: astore 8
      // 041: iload 6
      // 043: ifne 0c9
      // 046: aload 0
      // 047: lconst_0
      // 048: lload 2
      // 049: lcmp
      // 04a: ifgt 0b7
      // 04d: getfield a/Iq.pO F
      // 050: invokestatic java/lang/Float.isNaN (F)Z
      // 053: ifne 09d
      // 056: goto 063
      // 059: ldc2_w -386427093972128100
      // 05c: lload 2
      // 05d: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: aload 8
      // 065: lload 2
      // 066: ldc2_w -1820315676891890064
      // 069: lcmp
      // 06a: ifle 091
      // 06d: iload 6
      // 06f: ifne 091
      // 072: goto 07f
      // 075: ldc2_w -386427093972128100
      // 078: lload 2
      // 079: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: ifnull 09d
      // 082: goto 08f
      // 085: ldc2_w -386427093972128100
      // 088: lload 2
      // 089: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: aload 8
      // 091: ldc2_w -378870736157248025
      // 094: lload 2
      // 095: invokedynamic ö (Ljava/lang/Object;JJ)Z bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: ifeq 0ca
      // 09d: aload 0
      // 09e: lload 4
      // 0a0: bipush 1
      // 0a1: anewarray 163
      // 0a4: dup_x2
      // 0a5: dup_x2
      // 0a6: pop
      // 0a7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0aa: bipush 0
      // 0ab: swap
      // 0ac: aastore
      // 0ad: ldc2_w -385817453361626951
      // 0b0: lload 2
      // 0b1: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: aload 0
      // 0b7: fload 7
      // 0b9: putfield a/Iq.pO F
      // 0bc: goto 0c9
      // 0bf: ldc2_w -386427093972128100
      // 0c2: lload 2
      // 0c3: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: return
      // 0ca: aload 0
      // 0cb: iload 6
      // 0cd: ifne 162
      // 0d0: getfield a/Iq.pA La/Le;
      // 0d3: ifnull 10b
      // 0d6: goto 0e3
      // 0d9: ldc2_w -386427093972128100
      // 0dc: lload 2
      // 0dd: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: aload 0
      // 0e4: iload 6
      // 0e6: ifne 168
      // 0e9: goto 0f6
      // 0ec: ldc2_w -386427093972128100
      // 0ef: lload 2
      // 0f0: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: athrow
      // 0f6: getfield a/Iq.pk La/f;
      // 0f9: aload 8
      // 0fb: if_acmpeq 167
      // 0fe: goto 10b
      // 101: ldc2_w -386427093972128100
      // 104: lload 2
      // 105: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: aload 0
      // 10c: lload 4
      // 10e: bipush 1
      // 10f: anewarray 163
      // 112: dup_x2
      // 113: dup_x2
      // 114: pop
      // 115: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 118: bipush 0
      // 119: swap
      // 11a: aastore
      // 11b: ldc2_w -385817453361626951
      // 11e: lload 2
      // 11f: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: aload 0
      // 125: aload 8
      // 127: ldc2_w -385636426336548488
      // 12a: lload 2
      // 12b: invokedynamic ö (Ljava/lang/Object;JJ)La/A1; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: aload 0
      // 131: getfield a/Iq.pO F
      // 134: ldc2_w -387305939012624448
      // 137: lload 2
      // 138: invokedynamic S (JJ)La/MH; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: aload 8
      // 13f: ldc2_w -385370885119783059
      // 142: lload 2
      // 143: invokedynamic ö (Ljava/lang/Object;JJ)La/vZ; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: ldc2_w -379962872076886307
      // 14b: lload 2
      // 14c: invokedynamic Y (Ljava/lang/Object;FLjava/lang/Object;Ljava/lang/Object;JJ)La/Le; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: putfield a/Iq.pA La/Le;
      // 154: aload 0
      // 155: goto 162
      // 158: ldc2_w -386427093972128100
      // 15b: lload 2
      // 15c: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: athrow
      // 162: aload 8
      // 164: putfield a/Iq.pk La/f;
      // 167: aload 0
      // 168: getfield a/Iq.pA La/Le;
      // 16b: astore 9
      // 16d: lload 2
      // 16e: lconst_1
      // 16f: lcmp
      // 170: iflt 1c6
      // 173: iload 6
      // 175: ifne 1c6
      // 178: aload 9
      // 17a: ldc2_w -379607283302561983
      // 17d: lload 2
      // 17e: invokedynamic ö (Ljava/lang/Object;JJ)F bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: fload 7
      // 185: fcmpl
      // 186: ifeq 1b3
      // 189: goto 196
      // 18c: ldc2_w -386427093972128100
      // 18f: lload 2
      // 190: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: athrow
      // 196: aload 9
      // 198: fload 7
      // 19a: getstatic a/Iq.py La/vQ;
      // 19d: ldc2_w -380040674211307173
      // 1a0: lload 2
      // 1a1: invokedynamic ö (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: goto 1b3
      // 1a9: ldc2_w -386427093972128100
      // 1ac: lload 2
      // 1ad: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: athrow
      // 1b3: aload 0
      // 1b4: fconst_0
      // 1b5: aload 9
      // 1b7: ldc2_w -379177096651731535
      // 1ba: lload 2
      // 1bb: invokedynamic ö (Ljava/lang/Object;JJ)F bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: invokestatic java/lang/Math.max (FF)F
      // 1c3: putfield a/Iq.pO F
      // 1c6: aload 9
      // 1c8: ldc2_w -385098601584112531
      // 1cb: lload 2
      // 1cc: invokedynamic ö (Ljava/lang/Object;JJ)Z bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: ifeq 1f0
      // 1d4: aload 8
      // 1d6: aload 0
      // 1d7: getfield a/Iq.pK La/Vf;
      // 1da: ldc2_w -385295240521206989
      // 1dd: lload 2
      // 1de: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: goto 1f0
      // 1e6: ldc2_w -386427093972128100
      // 1e9: lload 2
      // 1ea: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: athrow
      // 1f0: return
      // try (33 -> 43): 44 a/Pl
      // try (35 -> 55): 56 a/Pl
      // try (48 -> 61): 62 a/Pl
      // try (67 -> 88): 89 a/Pl
      // try (94 -> 99): 100 a/Pl
      // try (97 -> 107): 108 a/Pl
      // try (104 -> 115): 116 a/Pl
      // try (112 -> 153): 154 a/Pl
      // try (167 -> 176): 177 a/Pl
      // try (169 -> 187): 188 a/Pl
      // try (200 -> 211): 212 a/Pl
   }

   private void R(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/Iq.ab J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -208171200047930272
      // 15: lload 2
      // 16: invokedynamic Y (JJ)Z bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: aload 0
      // 1e: iload 4
      // 20: ifne 56
      // 23: getfield a/Iq.pA La/Le;
      // 26: ifnull 50
      // 29: goto 36
      // 2c: ldc2_w -215568013899634371
      // 2f: lload 2
      // 30: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: getfield a/Iq.pA La/Le;
      // 3a: ldc2_w -208960173830445751
      // 3d: lload 2
      // 3e: invokedynamic ö (Ljava/lang/Object;JJ)V bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: goto 50
      // 46: ldc2_w -215568013899634371
      // 49: lload 2
      // 4a: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iq.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 0
      // 51: aconst_null
      // 52: putfield a/Iq.pA La/Le;
      // 55: aload 0
      // 56: aconst_null
      // 57: putfield a/Iq.pk La/f;
      // 5a: return
      // try (16 -> 21): 22 a/Pl
      // try (19 -> 31): 32 a/Pl
   }

   static {
      long var11 = ab ^ 23425440281148L;
      r();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "A[d\b\u0088:ùª\u0010;´\u001bó(\u0093Ð";
      int var5 = "A[d\b\u0088:ùª\u0010;´\u001bó(\u0093Ð".length();
      byte var2 = 0;

      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         var10001 = var3++;
         long var8 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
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
         long var10004 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         byte var14 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      rb = var6;
      tb = new ConcurrentHashMap();
      py = f<"Y">(e<"s">(13334, 2596448173086069943L ^ var11), f<"S">(-1994579114450305644L, var11), -1995405331434600273L, var11);
      pL = new IO(f<"S">(-1992991748721330588L, var11), 1.0F);
      pf = new IO(f<"S">(-1992868884609660852L, var11), 1.0F);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static long e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1275;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = tb.get(var14);
      if (var10000 != null) {
         return (Long)var10000;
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
      long var5 = rb[var3];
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
      Object[] var9 = (Object[])ub.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            ub.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Iq", var15);
      }

      long var16 = (var10[0] & 255L) << 56
         | (var10[1] & 255L) << 48
         | (var10[2] & 255L) << 40
         | (var10[3] & 255L) << 32
         | (var10[4] & 255L) << 24
         | (var10[5] & 255L) << 16
         | (var10[6] & 255L) << 8
         | var10[7] & 255L;
      Long var17 = var16;
      var10000 = tb.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Long)var10000;
   }

   private static long a(int var0, long var1, long var3, int var5, long var6) {
      if (var0 == var5 && var1 == var6) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static long e(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = e(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Iq" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int q(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (wb[var4] != null) {
         return var4;
      }

      Object var5 = vb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 1;
         case 1 -> 15;
         case 2 -> 36;
         case 3 -> 26;
         case 4 -> 59;
         case 5 -> 3;
         case 6 -> 17;
         case 7 -> 27;
         case 8 -> 24;
         case 9 -> 28;
         case 10 -> 22;
         case 11 -> 55;
         case 12 -> 60;
         case 13 -> 29;
         case 14 -> 21;
         case 15 -> 54;
         case 16 -> 11;
         case 17 -> 4;
         case 18 -> 48;
         case 19 -> 8;
         case 20 -> 41;
         case 21 -> 38;
         case 22 -> 9;
         case 23 -> 32;
         case 24 -> 12;
         case 25 -> 44;
         case 26 -> 34;
         case 27 -> 49;
         case 28 -> 5;
         case 29 -> 16;
         case 30 -> 58;
         case 31 -> 42;
         case 32 -> 39;
         case 33 -> 61;
         case 34 -> 25;
         case 35 -> 33;
         case 36 -> 2;
         case 37 -> 62;
         case 38 -> 50;
         case 39 -> 46;
         case 40 -> 35;
         case 41 -> 10;
         case 42 -> 0;
         case 43 -> 23;
         case 44 -> 6;
         case 45 -> 40;
         case 46 -> 30;
         case 47 -> 43;
         case 48 -> 57;
         case 49 -> 37;
         case 50 -> 56;
         case 51 -> 53;
         case 52 -> 7;
         case 53 -> 20;
         case 54 -> 13;
         case 55 -> 14;
         case 56 -> 31;
         case 57 -> 19;
         case 58 -> 18;
         case 59 -> 63;
         case 60 -> 51;
         case 61 -> 45;
         case 62 -> 47;
         default -> 52;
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

      wb[var4] = new String(var13);
      return var4;
   }

   private static void r() {
      vb[0] = "\u001cOr\u001b";
      vb[1] = "K~\u0000G";
      vb[2] = float.class;
      wb[2] = "java/lang/Float";
      vb[3] = "+*\u0015";
      vb[4] = "F`U^";
      vb[5] = boolean.class;
      wb[5] = "java/lang/Boolean";
      vb[6] = "^GW3";
      vb[7] = ")~d-";
      vb[8] = "S$F4";
      vb[9] = "K8\u0006b";
      vb[10] = "\nte\u0004";
      vb[11] = void.class;
      wb[11] = "java/lang/Void";
      vb[12] = "9\\&";
      vb[13] = "D5$~";
      vb[14] = "tdXE\u0012\u0004\u0001DSJ\u0003K`JXA\u0007\u0011\u0014";
      vb[15] = "SST)";
      vb[16] = "QHL\u0013";
      vb[17] = "\u00144pv";
      vb[18] = double.class;
      wb[18] = "java/lang/Double";
      vb[19] = "\u0015Q-2";
      vb[20] = "%^\u001e2";
      vb[21] = "J09j";
      vb[22] = "+6%\u0001";
      vb[23] = long.class;
      wb[23] = "java/lang/Long";
      vb[24] = ";\u0013\u0014S";
      vb[25] = "\u0019d\u0001~";
      vb[26] = "\r,DZ\u0019?x\fOU\bp\u0019\u0002D^\f*m";
      vb[27] = int.class;
      wb[27] = "java/lang/Integer";
      vb[28] = "Wj-B";
      vb[29] = "C~\u0004mSi6^\u000fbB&WP\u0004iF|#";
      vb[30] = "\"\u001e\u0004j";
      vb[31] = "K\u001c\u007f8";
      vb[32] = ";k\u0015W";
      vb[33] = "\u0007TKZ\f";
      vb[34] = "\u0015r\u001b ";
      vb[35] = "\u0015m\u0004\u007f\u001cx\u001eb\u00150}v\u0015i\u0011j";
      vb[36] = "\u0002Y\n\u0015AbQFQ%tR\u0002Y\n\u0015AbQFQ";
      vb[37] = "+@*I(z\u007f\u00197\u001c\u0013&\u0016A1\u0013\"**C/\u0001jFrH4\u000bl4xLuH\u0013";
      vb[38] = "}S#d\u0018S)\n>1#\u0016@\u000bx#M\u0014\u007f[=dXo";
      vb[39] = "+\"oAe**voS\u000e]N-l\\rzv-,\nh\u0014*!mJqf %,\t\u000e";
      vb[40] = "h_Lc?-<\u0006Q6\u0004xU\u0000\\8;q6QCf4\u0011hLOedr9S\u0011j\u0004";
      vb[41] = "[#*m~T\u000fz78E0f{ql$\t^{!o(h";
      vb[42] = "Eo\u0000$\u0011\u0004\u00116\u001dq*Xx2\u001d|\u0014C\u001f=\u001a \u001a8";
      vb[43] = "6!7an%(jkg\u0002\tP~3:d7.`xfb";
      vb[44] = "\u0000\rZ'}S\u0010\u0007K;\u001eSi\u0001D,n]\u0004\u0011N=r";
      vb[45] = "hp^\u0011-\u001dbt\u001fRR%\fqS\u0013?S5!N\r6ohp^\u0011-\u001dbt\u001fRR";
      vb[46] = "\u0010Bla0\u0014\u0010B|h\rf}\u0012&(fS\u0019B&+}";
      vb[47] = "y#\u001eO6ts'_\fIm\u001d\"\u0013M$:$r\u000eS-\u0006y#\u001eO6ts'_\fI";
      vb[48] = "fsHv[22*U#`O[+\u0013w\u0001oc+Ct\r\u000ea+\u0011.\u00016a{\u0012\"`1'p\u00174\u0007> ,\u0019O";
      vb[49] = "mD\u0018.wT9\u001d\u0005{L2PE\u0003t}\u0004lG\u001df5hoZ\u0018)7\u000f`]D'L";
      vb[50] = "\u0002>\u0005\u0019jt\u00021\u0004\u0004\fk`n\u0005\u00052h\u0007a\u0002Y<\u0013";
      vb[51] = "]UgoI\u0013\r\u0010 z2TgTr\u007fU\u0016\b\u0005ffQ,";
      vb[52] = "\nG0@\u001dz\rKq\\`ofHj\u001e\u0007w\u0016Of_\u001b";
      vb[53] = "kr\u0015<\u001b\u0007k}\u0014!}:\t'Sy\u001c\u00011'\u0003z\u0010`3'Q \u001cX3wR,}Z3%\b EZc&\u0004AGZ1|\byG\n2pi*G\u0010l'\u001b3C\u0019h\u001d\r:\u0000\u0019ks\u0018;M\u001d\t\"\u0015 C\u001bn-\u0012|M`";
      vb[54] = "j\u000ba=@\u000bm\u0007 !=\u000b\u0006\u0004;cZ\u0006v\u00037\"F";
      vb[55] = "\u000f\u000fO\b\u0010M\u000f\u0000N\u0015vTmZ\tM\u0017KUZYN\u001b*WZ\u000b\u0014\u0017\u0012W\n\b\u0018v\u0010WXR\u0014N\u0010\u0007[^uL\u0010U\u0001RML@V\r3J\nKS\u001bTE\r\u0017]`";
      vb[56] = "AG\u0017T/T\u0011\u0002PAT%{BS\u000b.\n\u001f\u0004\u0019\u00071kD\u0001\b\u0004/\fK\u0006T\nT";
      vb[57] = "9`0\u0004\rJ9o1\u0019kN[5vA\nLc5&B\u0006-ds-G\u0010JktqIk";
      vb[58] = " \\O\u0019\f-t\u0005RL7r\u001d^\\MYqeRWCQ\u0011";
      vb[59] = "\u001a_>\r'A\u0007Ioh\u0014>PJ1\u0006jR\fO/\u0002W";
      vb[60] = "2+\u0005j:K> \u000bbZNRb\rg4\u000e>>\by03m%\t:!Tb\"U4Z";
      vb[61] = "\u007fPG\u000f\rbo\u0018V\u000b2d\u0010HU\u001b\\ghD^\u0015T\u0007";
      vb[62] = "\rn;NeAY7&\u001b^\u00050o \u0014o\u0011\fm>\u0006'}\u000fp;I%\u001a\u0000wgG^";
      vb[63] = "\bm\fm+\u0006X(KxP}2k\u0010i,_[;\u001bx:9";
      vb[64] = "E7%iDKV9u\u007f\u007fM/myx\u0011\u0016C1|f\u0015+\u0010*}%\u0004L\u001f-!+\u007f";
      vb[65] = "\u001c3Pn2_\f{Aj\r@sq\n/l[KqZ,`:Iq\bvl\u0002I!\u000bz\r\u0000IsQv5\u0000\u0019p]\u00177\u0000K*Q/7PH&0(q[M0W'v\u0007CK";
      vb[66] = "QT\u000b\u0006I\u0007\u0005\r\u0016SrQ\u00106\u0000^KIWV\u0013P\u001b_";
      vb[67] = "Oa\u0013\u0003[)RwBfPV\u0004+G\u0007Jn\u0004{D\u000b+fOo\u0005\u0019I5D{\u001ef\u0014*_/\u0004\u0001\u001b-\u0003!\u007f";
      vb[68] = "@?\u000f0PQL4\u000180T wXfQH\u0018w\be])";
      vb[69] = "Y+|-\"$\rrax\u0019hd+wl xXsov\"\u0018";
      vb[70] = "m\u00156\u001bzdp\u0003g~P\u001b#\u0019;@q|,\u001egN\n";
      vb[71] = "\u0001$\u000e\u001bq$\u000b OX\u000e&e*\u001b\u001fu)\u0017 \u001f^6V\u000e<\b\r2o^!\u0016\u0004\u000e2\u000f1\n\u001f|8\u000bpI`";
      vb[72] = "R\r\u0002!*\"A\u0003R7\u0011\u001f8W^0\u007f\u007fT\u000b[.{B";
      vb[73] = "\u007f\u000f\u001f=\n(b\u0019NX%W4EK9\u001bo4\u0015H5z";
      vb[74] = "\\s`.\u0003x\b*}{8\u0005a~ywA{\u0004n1fED[+9vY|[{:z8~[)`v\u0000~\u000b*l\u0017\u00078\u0000/zp\b?\\!\u0001";
      vb[75] = "\u0007wuB\u001a6S.h\u0017!q:/.C@k\u0002/~@L\n";
      vb[76] = "\u000e\u001dQ}U.\u0013\u000b\u0000\u0018yQD\u0006C\u007f\u001f>\u0015\u0012Z{%kEU\\y\u001dk\u0015VP\u0018\u001b!B]O(H>\u0019m\u0001zO-\u0019\u0004Qq^;\u007f\u001cMt@!\u0000\u0001[%%";
      vb[77] = "r&@W\u0001isr@Ej\r\u0017 \r_Vm~ X\u001fVW";
      vb[78] = "y\u00005\u00054N-Y(P\u000f1D\u0000>D6\u0012xX&^4r+\u001a4E0\u0017;R%A\u000f";
      vb[79] = "te@V\u001b3u1@Dpt\u0011hWY\u000brcbS\u0018H\ruw@_\u0012c`v\r[p";
      vb[80] = "u\u0006@\u0011sZu\tA\f\u0015g\u0017V@\r+FpYGQ%=";
      vb[81] = "U#r\u000fpAUz)\u0017\tUk|r\rg\u0002\u0007 w\u0013c?";
      vb[82] = "\u0018vR\u0015p-\tz\bPJ\u000fvv\u0004\u0016vl\u001fvQVvV\u0018#\u000f\u000512H#\f\u001eJ8\u0019\u007fOT1)\u0015%\nn";
      vb[83] = "&\u0012~4\u0019-vW9!b_\u001c\u0013e9\f/pO`'\b\u0012";
      vb[84] = "u\u0001nn1UuU:m\u000bkD_j3jT|_:0f5";
      vb[85] = "\u0006b&7QI\u001ff/3kXm3$+\u0006\u0007Tc95\u000f;\u0006b&7QI\u001ff/3k";
      vb[86] = "\u007fCb?2\u0018\u007fLc\"T\u001b\u001dJ'\u007f2\u0013cTl#4\u007f'\u0016&#5G'F%/TE'\u0014\u007f#lEw\u0017sBnE%M\u007fzn\u0015&A\u001exnG|M&x>Dp,ux$\u001a'^l|-\u001e\u001d\u0013b#j\u0004z\u001ce\u007fd\u007f";
      vb[87] = "|/\u001d]7\u000ea9L8\u000bq7eIY&I75JUG";
   }

   private static Class r(long var0, long var2) {
      Class var5 = null;
      int var4 = q(var0, var2);
      Object var6 = vb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(wb[var4], false, Iq.class.getClassLoader());
            vb[var4] = var5;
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
      Object var5 = vb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = wb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = r(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = i(var12, var10, var11);
         if (var13 != null) {
            vb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = j(var14[var15], var10, var11);
               if (var13 != null) {
                  vb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = r(2489713620082593L, 0L);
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
      Object var5 = vb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = wb[var4];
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
            vb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = r(2489713620082593L, 0L);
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
                  vb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = r(2489713620082593L, 0L);
         }
      }
   }

   private static MethodHandle e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'h' && var8 != 248 && var8 != 'S' && var8 != 240) {
            var11 = t(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)vb[q(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 246) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'Y') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = s(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)vb[q(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'h') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 248) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'S') {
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

   private static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Iq" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
