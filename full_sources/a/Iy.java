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

public class Iy extends IA {
   private static final t Ln;
   private static final float Lf = 10.0F;
   private static final float Lx = 1.5F;
   private static final float LZ = 2.0F;
   private static final float LM = 14.0F;
   private final ly LS;
   public final M8 Lb;
   private boolean L9;
   private long LN;
   private @Nullable f L4;
   private @Nullable Le LC;
   private static final long ab = odd.rX(MethodHandles.lookup().lookupClass());
   private static final Object[] db = new Object[60];
   private static final String[] pb = new String[60];

   public Iy() {
      long var1 = ab ^ 87105609840012L;
      super();
      this.LS = new ly(this);
      this.Lb = new M8(this, false, e<"Ä">(-4422261130871893822L, var1));
      e<"t">(e<"t">(this, -4421293509843079727L, var1), 0.0F, 0.0F, 0.0F, 0.0F, -4420940546890627469L, var1);
   }

   @Override
   public CJU n() {
      long var1 = ab ^ 12990414973268L;
      return e<"Ä">(-7025820476189761549L, var1);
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
      // 000: getstatic a/Iy.ab J
      // 003: ldc2_w 636785841879
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6774312327866708126
      // 00b: lload 2
      // 00c: invokedynamic ð (JJ)Ljava/lang/String; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: ldc2_w -6774594516733928645
      // 015: lload 2
      // 016: invokedynamic t (Ljava/lang/Object;JJ)La/EJ; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: ldc2_w -6774005304244892923
      // 01e: lload 2
      // 01f: invokedynamic t (Ljava/lang/Object;JJ)La/Is; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: astore 5
      // 026: astore 4
      // 028: aload 0
      // 029: ldc2_w -6775204070796040132
      // 02c: lload 2
      // 02d: invokedynamic t (Ljava/lang/Object;JJ)La/Pc; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: astore 6
      // 034: aload 0
      // 035: getfield a/Iy.Lb La/M8;
      // 038: ldc2_w -6773842255407800464
      // 03b: lload 2
      // 03c: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: ifeq 068
      // 044: aload 5
      // 046: ifnull 068
      // 049: goto 056
      // 04c: ldc2_w -6777206998030642145
      // 04f: lload 2
      // 050: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: athrow
      // 056: aload 6
      // 058: ifnonnull 073
      // 05b: goto 068
      // 05e: ldc2_w -6777206998030642145
      // 061: lload 2
      // 062: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: athrow
      // 068: return
      // 069: ldc2_w -6777206998030642145
      // 06c: lload 2
      // 06d: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: aload 0
      // 074: ldc2_w -6774098555476101772
      // 077: lload 2
      // 078: invokedynamic t (Ljava/lang/Object;JJ)F bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: fstore 7
      // 07f: aload 0
      // 080: ldc2_w -6774753219791584339
      // 083: lload 2
      // 084: invokedynamic t (Ljava/lang/Object;JJ)F bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: fstore 8
      // 08b: aload 6
      // 08d: aload 4
      // 08f: ifnonnull 0ba
      // 092: ldc2_w -6777135974831553831
      // 095: lload 2
      // 096: invokedynamic Ä (JJ)La/Pc; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: if_acmpeq 0c6
      // 09e: goto 0ab
      // 0a1: ldc2_w -6777206998030642145
      // 0a4: lload 2
      // 0a5: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: aload 6
      // 0ad: goto 0ba
      // 0b0: ldc2_w -6777206998030642145
      // 0b3: lload 2
      // 0b4: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: ldc2_w -6774356713583635659
      // 0bd: lload 2
      // 0be: invokedynamic Ä (JJ)La/Pc; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: if_acmpne 0d4
      // 0c6: bipush 1
      // 0c7: goto 0d5
      // 0ca: ldc2_w -6777206998030642145
      // 0cd: lload 2
      // 0ce: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: bipush 0
      // 0d5: istore 9
      // 0d7: iload 9
      // 0d9: ifeq 0eb
      // 0dc: fload 7
      // 0de: goto 0ed
      // 0e1: ldc2_w -6777206998030642145
      // 0e4: lload 2
      // 0e5: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: fload 8
      // 0ed: fstore 10
      // 0ef: ldc 10.0
      // 0f1: fload 10
      // 0f3: fconst_2
      // 0f4: fdiv
      // 0f5: invokestatic java/lang/Math.min (FF)F
      // 0f8: fstore 11
      // 0fa: aload 0
      // 0fb: ldc2_w -6775168279755181926
      // 0fe: lload 2
      // 0ff: invokedynamic t (Ljava/lang/Object;JJ)F bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: fload 11
      // 106: fload 11
      // 108: fload 10
      // 10a: fload 11
      // 10c: fsub
      // 10d: invokestatic java/lang/Math.max (FF)F
      // 110: invokestatic java/lang/Math.clamp (FFF)F
      // 113: fstore 12
      // 115: aload 1
      // 116: ldc2_w -6775553377351692350
      // 119: lload 2
      // 11a: invokedynamic t (Ljava/lang/Object;JJ)V bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: ldc2_w -6775296655570724238
      // 122: lload 2
      // 123: invokedynamic Ä (JJ)[I bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: aload 4
      // 12a: ifnonnull 200
      // 12d: aload 6
      // 12f: invokevirtual a/Pc.ordinal ()I
      // 132: iaload
      // 133: tableswitch 196 1 4 39 81 120 162
      // 150: ldc2_w -6777206998030642145
      // 153: lload 2
      // 154: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: athrow
      // 15a: aload 1
      // 15b: ldc -2.0
      // 15d: fload 8
      // 15f: ldc 1.5
      // 161: fsub
      // 162: fload 7
      // 164: ldc 4.0
      // 166: fadd
      // 167: ldc 14.0
      // 169: ldc2_w -6775651112473542065
      // 16c: lload 2
      // 16d: invokedynamic t (Ljava/lang/Object;FFFFJJ)V bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: aload 4
      // 174: ifnull 1f7
      // 177: goto 184
      // 17a: ldc2_w -6777206998030642145
      // 17d: lload 2
      // 17e: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: athrow
      // 184: aload 1
      // 185: ldc -2.0
      // 187: ldc -12.5
      // 189: fload 7
      // 18b: ldc 4.0
      // 18d: fadd
      // 18e: ldc 14.0
      // 190: ldc2_w -6775651112473542065
      // 193: lload 2
      // 194: invokedynamic t (Ljava/lang/Object;FFFFJJ)V bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: aload 4
      // 19b: ifnull 1f7
      // 19e: goto 1ab
      // 1a1: ldc2_w -6777206998030642145
      // 1a4: lload 2
      // 1a5: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: athrow
      // 1ab: aload 1
      // 1ac: fload 7
      // 1ae: ldc 1.5
      // 1b0: fsub
      // 1b1: ldc -2.0
      // 1b3: ldc 14.0
      // 1b5: fload 8
      // 1b7: ldc 4.0
      // 1b9: fadd
      // 1ba: ldc2_w -6775651112473542065
      // 1bd: lload 2
      // 1be: invokedynamic t (Ljava/lang/Object;FFFFJJ)V bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: aload 4
      // 1c5: ifnull 1f7
      // 1c8: goto 1d5
      // 1cb: ldc2_w -6777206998030642145
      // 1ce: lload 2
      // 1cf: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: athrow
      // 1d5: aload 1
      // 1d6: ldc -12.5
      // 1d8: ldc -2.0
      // 1da: ldc 14.0
      // 1dc: fload 8
      // 1de: ldc 4.0
      // 1e0: fadd
      // 1e1: ldc2_w -6775651112473542065
      // 1e4: lload 2
      // 1e5: invokedynamic t (Ljava/lang/Object;FFFFJJ)V bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: goto 1f7
      // 1ed: ldc2_w -6777206998030642145
      // 1f0: lload 2
      // 1f1: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: athrow
      // 1f7: ldc2_w -6775296655570724238
      // 1fa: lload 2
      // 1fb: invokedynamic Ä (JJ)[I bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: aload 6
      // 202: invokevirtual a/Pc.ordinal ()I
      // 205: iaload
      // 206: tableswitch 151 1 4 30 62 93 125
      // 224: aload 1
      // 225: fload 12
      // 227: fload 8
      // 229: ldc2_w -6774172799933706342
      // 22c: lload 2
      // 22d: invokedynamic t (Ljava/lang/Object;FFJJ)V bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: aload 4
      // 234: ifnull 29d
      // 237: goto 244
      // 23a: ldc2_w -6777206998030642145
      // 23d: lload 2
      // 23e: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 243: athrow
      // 244: aload 1
      // 245: fload 12
      // 247: fconst_0
      // 248: ldc2_w -6774172799933706342
      // 24b: lload 2
      // 24c: invokedynamic t (Ljava/lang/Object;FFJJ)V bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 251: aload 4
      // 253: ifnull 29d
      // 256: goto 263
      // 259: ldc2_w -6777206998030642145
      // 25c: lload 2
      // 25d: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 262: athrow
      // 263: aload 1
      // 264: fload 7
      // 266: fload 12
      // 268: ldc2_w -6774172799933706342
      // 26b: lload 2
      // 26c: invokedynamic t (Ljava/lang/Object;FFJJ)V bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 271: aload 4
      // 273: ifnull 29d
      // 276: goto 283
      // 279: ldc2_w -6777206998030642145
      // 27c: lload 2
      // 27d: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 282: athrow
      // 283: aload 1
      // 284: fconst_0
      // 285: fload 12
      // 287: ldc2_w -6774172799933706342
      // 28a: lload 2
      // 28b: invokedynamic t (Ljava/lang/Object;FFJJ)V bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 290: goto 29d
      // 293: ldc2_w -6777206998030642145
      // 296: lload 2
      // 297: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29c: athrow
      // 29d: aload 1
      // 29e: ldc 0.7853982
      // 2a0: ldc2_w -6774236678877843640
      // 2a3: lload 2
      // 2a4: invokedynamic t (Ljava/lang/Object;FJJ)V bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a9: aload 1
      // 2aa: ldc -5.0
      // 2ac: ldc -5.0
      // 2ae: ldc 10.0
      // 2b0: ldc 10.0
      // 2b2: aload 5
      // 2b4: ldc2_w -6773973269003691972
      // 2b7: lload 2
      // 2b8: invokedynamic t (Ljava/lang/Object;FFFFLjava/lang/Object;JJ)V bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bd: aload 1
      // 2be: ldc2_w -6773801710018591086
      // 2c1: lload 2
      // 2c2: invokedynamic t (Ljava/lang/Object;JJ)V bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c7: return
      // try (21 -> 29): 30 a/Pl
      // try (27 -> 36): 37 a/Pl
      // try (34 -> 42): 42 a/Pl
      // try (56 -> 63): 64 a/Pl
      // try (59 -> 69): 70 a/Pl
      // try (74 -> 80): 80 a/Pl
      // try (86 -> 90): 90 a/Pl
      // try (114 -> 127): 127 a/Pl
      // try (123 -> 145): 146 a/Pl
      // try (131 -> 162): 163 a/Pl
      // try (150 -> 181): 182 a/Pl
      // try (167 -> 196): 197 a/Pl
      // try (204 -> 216): 217 a/Pl
      // try (208 -> 229): 230 a/Pl
      // try (221 -> 242): 243 a/Pl
      // try (234 -> 253): 254 a/Pl
   }

   public boolean L() {
      return this.L9;
   }

   public void X(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Iy.ab J
      // 003: ldc2_w 22203567095875
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 15423793181800
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 125087419328801
      // 014: lxor
      // 015: lstore 6
      // 017: pop2
      // 018: ldc2_w -5230690785989846538
      // 01b: lload 2
      // 01c: invokedynamic ð (JJ)Ljava/lang/String; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: astore 8
      // 023: iload 1
      // 024: aload 0
      // 025: getfield a/Iy.L9 Z
      // 028: if_icmpne 036
      // 02b: return
      // 02c: ldc2_w -5231332831949913461
      // 02f: lload 2
      // 030: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: athrow
      // 036: aload 0
      // 037: iload 1
      // 038: putfield a/Iy.L9 Z
      // 03b: aload 8
      // 03d: aload 0
      // 03e: ldc2_w -5230929470755765583
      // 041: lload 2
      // 042: invokedynamic t (Ljava/lang/Object;JJ)La/f; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: astore 9
      // 049: ifnonnull 0b1
      // 04c: aload 9
      // 04e: ifnull 08b
      // 051: goto 05e
      // 054: ldc2_w -5231332831949913461
      // 057: lload 2
      // 058: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: athrow
      // 05e: aload 9
      // 060: aload 8
      // 062: ifnonnull 100
      // 065: goto 072
      // 068: ldc2_w -5231332831949913461
      // 06b: lload 2
      // 06c: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: ldc2_w -5229638300943055987
      // 075: lload 2
      // 076: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: ifeq 0e6
      // 07e: goto 08b
      // 081: ldc2_w -5231332831949913461
      // 084: lload 2
      // 085: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: aload 0
      // 08c: lload 4
      // 08e: bipush 1
      // 08f: anewarray 227
      // 092: dup_x2
      // 093: dup_x2
      // 094: pop
      // 095: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 098: bipush 0
      // 099: swap
      // 09a: aastore
      // 09b: ldc2_w -5229862840171405557
      // 09e: lload 2
      // 09f: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: goto 0b1
      // 0a7: ldc2_w -5231332831949913461
      // 0aa: lload 2
      // 0ab: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: aload 0
      // 0b2: iload 1
      // 0b3: ifeq 0c4
      // 0b6: fconst_1
      // 0b7: goto 0c5
      // 0ba: ldc2_w -5231332831949913461
      // 0bd: lload 2
      // 0be: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: athrow
      // 0c4: fconst_0
      // 0c5: lload 6
      // 0c7: bipush 2
      // 0c8: anewarray 227
      // 0cb: dup_x2
      // 0cc: dup_x2
      // 0cd: pop
      // 0ce: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d1: bipush 1
      // 0d2: swap
      // 0d3: aastore
      // 0d4: dup_x1
      // 0d5: swap
      // 0d6: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0d9: bipush 0
      // 0da: swap
      // 0db: aastore
      // 0dc: ldc2_w -5229945723625919173
      // 0df: lload 2
      // 0e0: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: return
      // 0e6: aload 0
      // 0e7: aload 9
      // 0e9: ldc2_w -5229468560939493175
      // 0ec: lload 2
      // 0ed: invokedynamic t (Ljava/lang/Object;JJ)La/A1; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: ldc2_w -5231462361454695551
      // 0f5: lload 2
      // 0f6: invokedynamic t (Ljava/lang/Object;JJ)J bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: putfield a/Iy.LN J
      // 0fe: aload 9
      // 100: aload 0
      // 101: getfield a/Iy.LS La/ly;
      // 104: ldc2_w -5228838231515431723
      // 107: lload 2
      // 108: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: return
      // try (18 -> 23): 23 a/Pl
      // try (36 -> 39): 40 a/Pl
      // try (37 -> 47): 48 a/Pl
      // try (44 -> 56): 57 a/Pl
      // try (52 -> 75): 76 a/Pl
      // try (80 -> 85): 85 a/Pl
   }

   private void s(Object[] var1) {
      long var2 = (Long)var1[1];
      float var4 = (Float)var1[0];
      var2 = ab ^ var2;
      e<"t">(e<"t">(this, 2983688514065319453L, var2), Math.clamp(var4, 0.0F, 1.0F), 0.0F, 0.0F, Math.max(0.0F, var4), 2984182179096980927L, var2);
   }

   private void q(Object[] param1) {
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
      // 0c: getstatic a/Iy.ab J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 8368434283457501884
      // 15: lload 2
      // 16: invokedynamic ð (JJ)Ljava/lang/String; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 4
      // 1f: aload 0
      // 20: getfield a/Iy.LC La/Le;
      // 23: astore 5
      // 25: ifnonnull 5c
      // 28: aload 5
      // 2a: ifnull 52
      // 2d: goto 3a
      // 30: ldc2_w 8371327854290158017
      // 33: lload 2
      // 34: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 5
      // 3c: ldc2_w 8368002799236356335
      // 3f: lload 2
      // 40: invokedynamic t (Ljava/lang/Object;JJ)V bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: goto 52
      // 48: ldc2_w 8371327854290158017
      // 4b: lload 2
      // 4c: invokedynamic ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/Iy.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: aload 0
      // 53: aconst_null
      // 54: putfield a/Iy.LC La/Le;
      // 57: aload 0
      // 58: aconst_null
      // 59: putfield a/Iy.L4 La/f;
      // 5c: return
      // try (20 -> 23): 24 a/Pl
      // try (21 -> 32): 33 a/Pl
   }

   static {
      long var7 = ab ^ 90167503028177L;
      p();
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var7 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var7 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -3613784865351378879L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var9 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      long var0 = var9;
      Ln = e<"ð">(var0, e<"Ä">(-8578191793538627232L, var7), -8575260945593377382L, var7);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (pb[var4] != null) {
         return var4;
      }

      Object var5 = db[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 38;
         case 1 -> 25;
         case 2 -> 49;
         case 3 -> 28;
         case 4 -> 3;
         case 5 -> 45;
         case 6 -> 40;
         case 7 -> 44;
         case 8 -> 56;
         case 9 -> 6;
         case 10 -> 1;
         case 11 -> 11;
         case 12 -> 59;
         case 13 -> 53;
         case 14 -> 35;
         case 15 -> 54;
         case 16 -> 37;
         case 17 -> 24;
         case 18 -> 23;
         case 19 -> 32;
         case 20 -> 36;
         case 21 -> 16;
         case 22 -> 55;
         case 23 -> 51;
         case 24 -> 34;
         case 25 -> 57;
         case 26 -> 41;
         case 27 -> 33;
         case 28 -> 19;
         case 29 -> 58;
         case 30 -> 62;
         case 31 -> 2;
         case 32 -> 13;
         case 33 -> 9;
         case 34 -> 27;
         case 35 -> 29;
         case 36 -> 43;
         case 37 -> 7;
         case 38 -> 48;
         case 39 -> 14;
         case 40 -> 10;
         case 41 -> 21;
         case 42 -> 5;
         case 43 -> 12;
         case 44 -> 42;
         case 45 -> 47;
         case 46 -> 30;
         case 47 -> 52;
         case 48 -> 18;
         case 49 -> 4;
         case 50 -> 46;
         case 51 -> 50;
         case 52 -> 22;
         case 53 -> 0;
         case 54 -> 20;
         case 55 -> 39;
         case 56 -> 60;
         case 57 -> 63;
         case 58 -> 15;
         case 59 -> 31;
         case 60 -> 61;
         case 61 -> 26;
         case 62 -> 8;
         default -> 17;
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

      pb[var4] = new String(var13);
      return var4;
   }

   private static void p() {
      db[0] = "!!O\u001a";
      db[1] = "uqq!";
      db[2] = "\u0015\u0007d%V";
      db[3] = "=E}hF\r6Jl';\u0015%Men";
      db[4] = "\u0007P\u001d0";
      db[5] = void.class;
      pb[5] = "java/lang/Void";
      db[6] = "R6)*}";
      db[7] = ".=rz";
      db[8] = float.class;
      pb[8] = "java/lang/Float";
      db[9] = "5+S\u0002";
      db[10] = "qD/\f";
      db[11] = "Ti";
      db[12] = "Ynw\f";
      db[13] = "\u001b\u000b\\\u000e";
      db[14] = "4[ua";
      db[15] = boolean.class;
      pb[15] = "java/lang/Boolean";
      db[16] = "\u0004tB\n";
      db[17] = "!Mv ";
      db[18] = "CV&D";
      db[19] = "\u0010|K`";
      db[20] = "F\u000b5L";
      db[21] = long.class;
      pb[21] = "java/lang/Long";
      db[22] = "G\u0013?\u000e";
      db[23] = "][\u0011";
      db[24] = "F1<{";
      db[25] = "\"\u0015`-&vW5k\"796;`)3cB";
      db[26] = "T.$$x8!\u000e/+iw@\u0000$ m-4";
      db[27] = "T\u0001/i\u0017j_\u000e>&vdT\u0005:|";
      db[28] = "b\u00020*\u001b\u0002m@;,b+\t\u0015:~\\\u001d8\u001dm:[";
      db[29] = "j>\u001cw\nD||N{sg\u0004(\u0010v\u000fWa7\u0016;\u000b*";
      db[30] = "H\u000fqu$\nF\u0017iv\u001f4xCdzyN\u0007M|bz";
      db[31] = "\u001c7A\u001f(f\u0011?\u0019n0X\u00007S\bfcKcKn#a\u0001h\u0017Uh5\u0019\u000e";
      db[32] = "}o\u007f;BL3v\u007f:.SA sx\u0016U,dx!S1|x(~J\\8sq;.\n= )*\u0011\n/yyF";
      db[33] = ".#i\b\u001fn`:i\tsB\u0012leKKw\u007f(n\u0012\u000e\u0013)-=J\u001f,)?d\u001as";
      db[34] = ":T#r<[p\u0015-hF\u001d\u000bT0w}\u0003:Ubo%a";
      db[35] = "J\bm\u000b\u0014sG\u00005z=M\u0011T:B\u0001 U_c\u0007e";
      db[36] = "n\u0010e\u001f)'-\u000b|\u0006E:RMz\u0006\"+2\u000ea\u001f;";
      db[37] = "PwOhK!]\u007f\u0017\u0019C\u001fYp\u0016\u007f@ \r3K}:";
      db[38] = "o\u001e\boEV(\\Vm!\u001bV_U+A\u0010$\bLiXk";
      db[39] = ">s[rV70kCqm8\u000e?N}\u000bsq1Ve\b";
      db[40] = "T}!|9\\\u0005y>\u007fHyo/\"ywOP/0 '#";
      db[41] = "|J\u007f^7YqB'/%gp\u0019*\u0015&\u0017&IkSF";
      db[42] = "HW}.=hE_%_5VO^p!%6\u001f\u000el4LmRS+3sm@\n{_";
      db[43] = "qi3N\f-|ak?\u0006\u0013v`>A\u0014s&0\"T}(kmeSB(y45?";
      db[44] = "3\u001eyNxd>D\u007fOD\u0001ZMjL5ckTkM$\\";
      db[45] = "/0\u0016*\u0004Ca)\u0016+h|\u0013\u007f\u001aiPZ~;\u00110\u0015>.'Ao\fSj,\u0018*h\u0003v|G3\u0005G}%\u0002WU[-z\u001b:\u0011Pt?\u007fi\u0005Z( NhWBpBD+U\u0001\u007f}D9\fQ\u0013";
      db[46] = "\u0019[Z\u0014j.O\u000b\u001bR\n.s\f\u0003\u00102:\u001eH\bIw^NTX\u0016n3\n_\u0001S\nc\u0016\u000f^Jg'\u001dV\u001b.7;M\t\u0002Cs0\u0014Lf\u0015vcL]Y\u0015d:\u001c1";
      db[47] = "$A\u000b(K=jX\u000b)'8\u0018\b\u001eh\u0018,'\b\f1H@";
      db[48] = "3?6V5!n;fQI2\fa*T*+t`<\u0012x";
      db[49] = "jPu{=/>\u0013(yGh\u0005\u0000>rvik\u0016| z\u0010";
      db[50] = "zq\u0001\u001c\nvwyYm\u0007H!-VU\u001f%e&\u000f\u0010{";
      db[51] = "u\f\u0012\"\u0004\u0005x\u0004JS4;#I\u00125ND-Q\n6u";
      db[52] = "j`\u0012XK\u007f$y\u0012Y'XV)\u0007\u0018\u0018ni)\u0015AH\u0002";
      db[53] = "X{i\u000e!M\u0016bi\u000fMNd4eMuT\tpn\u001400Yl>K)]\u001dgg\u000eM\r\u000178\u0017 I\nn}spUZ1d\u001e4^\u0003t\u0000H1\r[e?H#T\u000b\t";
      db[54] = "x=lJ}'+jfC\u0016\f\u0015nt\u000bj(pqrFnUyi.\u0005ydq>j\u0002\u00168+xfPdk|ro;";
      db[55] = "\u000b\tK\u0003^\u0018_J\u0016\u0001$jd^\u0015\u0000U\u0018UG\u0014\u0001D'";
      db[56] = "bs70\u0014460j2nE\r\"v5\u0012`t7n'\b\u000b61:i\u000246#c9n";
      db[57] = "<E\u0018I]\u000e1M@8W0g\u0019O\u0000H]#\u0012\u0016E,";
      db[58] = "7`\u0001d8,:hY\u0015\u0012\u0012`g\u0016t3(*&\u0018nI";
      db[59] = "\u007f}?\u000bJ\u0004%3>\u000e( \u0014&p\bT\u0002p|>\tQ";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = db[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(pb[var4], false, Iy.class.getClassLoader());
            db[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = h(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = db[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = pb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = g(var12, var10, var11);
         if (var13 != null) {
            db[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = h(var14[var15], var10, var11);
               if (var13 != null) {
                  db[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = n(1939339914328770L, 0L);
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = h(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = db[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = pb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = g(var23, var10, var15, var13, var14);
         if (var26 != null) {
            db[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = n(1939339914328770L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = h(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  db[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = n(1939339914328770L, 0L);
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 254 && var8 != 248 && var8 != 196 && var8 != 'T') {
            var11 = p(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)db[m(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 't') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 240) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)db[m(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 254) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 248) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 196) {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Iy" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
