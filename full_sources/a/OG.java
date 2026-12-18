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

public class OG extends OB {
   private static final float ZG = 20.0F;
   private static final float Zc = 10.0F;
   private static final vQ ZI;
   private static final G4 Zw;
   private static final G4 Z9;
   public final MY ZO;
   public final Mo ZM;
   public final MY Z0;
   public final Mo ZS;
   public final M8 ZV;
   public final M8 ZP;
   public final MW<od> Zz;
   private final ju Zs;
   private final ju Z3;
   private final ju Zb;
   private final ju Zg;
   private final ju ZC;
   private final ju Zv;
   private final ju Zk;
   private final ju ZJ;
   private final ju ZB;
   private final ju Zx;
   private final String[] ZF;
   private final String[] Ze;
   private final @Nullable Le[] Z_;
   private final VB Zr;
   private @Nullable f Z2;
   private @Nullable Po Za;
   private @Nullable a1 ZH;
   private @Nullable Is ZE;
   private @Nullable Is Z7;
   private @Nullable od Zt;
   private float ZR;
   private float Z1;
   private static final long ab = odd.nG(MethodHandles.lookup().lookupClass());
   private static final long[] bb;
   private static final ConcurrentMap db;
   private static final Map eb = new HashMap(13);
   private static final Object[] gb = new Object[12];
   private static final String[] ib = new String[12];

   public OG() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/OG.ab J
      // 003: ldc2_w 87693740840631
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 50047302219190
      // 00d: lxor
      // 00e: dup2
      // 00f: bipush 48
      // 011: lushr
      // 012: l2i
      // 013: istore 3
      // 014: dup2
      // 015: bipush 16
      // 017: lshl
      // 018: bipush 32
      // 01a: lushr
      // 01b: l2i
      // 01c: istore 4
      // 01e: dup2
      // 01f: bipush 48
      // 021: lshl
      // 022: bipush 48
      // 024: lushr
      // 025: l2i
      // 026: istore 5
      // 028: pop2
      // 029: pop2
      // 02a: aload 0
      // 02b: invokespecial a/OB.<init> ()V
      // 02e: aload 0
      // 02f: new a/MY
      // 032: dup
      // 033: aload 0
      // 034: bipush 4
      // 035: getstatic a/Kw.e La/Kw;
      // 038: invokespecial a/MY.<init> (La/OB;ILa/Kw;)V
      // 03b: putfield a/OG.ZO La/MY;
      // 03e: aload 0
      // 03f: new a/Mo
      // 042: dup
      // 043: aload 0
      // 044: bipush 0
      // 045: getstatic a/Kw.e La/Kw;
      // 048: invokespecial a/Mo.<init> (La/OB;ILa/Kw;)V
      // 04b: putfield a/OG.ZM La/Mo;
      // 04e: aload 0
      // 04f: new a/MY
      // 052: dup
      // 053: aload 0
      // 054: bipush 4
      // 055: getstatic a/Kw.e La/Kw;
      // 058: invokespecial a/MY.<init> (La/OB;ILa/Kw;)V
      // 05b: putfield a/OG.Z0 La/MY;
      // 05e: aload 0
      // 05f: new a/Mo
      // 062: dup
      // 063: aload 0
      // 064: bipush 0
      // 065: getstatic a/Kw.e La/Kw;
      // 068: invokespecial a/Mo.<init> (La/OB;ILa/Kw;)V
      // 06b: putfield a/OG.ZS La/Mo;
      // 06e: aload 0
      // 06f: new a/M8
      // 072: dup
      // 073: aload 0
      // 074: bipush 0
      // 075: getstatic a/Kw.e La/Kw;
      // 078: invokespecial a/M8.<init> (La/OB;ZLa/Kw;)V
      // 07b: putfield a/OG.ZV La/M8;
      // 07e: aload 0
      // 07f: new a/M8
      // 082: dup
      // 083: aload 0
      // 084: bipush 0
      // 085: getstatic a/Kw.e La/Kw;
      // 088: invokespecial a/M8.<init> (La/OB;ZLa/Kw;)V
      // 08b: putfield a/OG.ZP La/M8;
      // 08e: aload 0
      // 08f: new a/MW
      // 092: dup
      // 093: aload 0
      // 094: getstatic a/od.L La/od;
      // 097: getstatic a/Kw.H La/Kw;
      // 09a: invokespecial a/MW.<init> (La/OB;Ljava/lang/Object;La/Kw;)V
      // 09d: putfield a/OG.Zz La/MW;
      // 0a0: aload 0
      // 0a1: new a/ju
      // 0a4: dup
      // 0a5: iload 3
      // 0a6: i2c
      // 0a7: iload 4
      // 0a9: iload 5
      // 0ab: i2s
      // 0ac: invokespecial a/ju.<init> (CIS)V
      // 0af: putfield a/OG.Zs La/ju;
      // 0b2: aload 0
      // 0b3: new a/ju
      // 0b6: dup
      // 0b7: iload 3
      // 0b8: i2c
      // 0b9: iload 4
      // 0bb: iload 5
      // 0bd: i2s
      // 0be: invokespecial a/ju.<init> (CIS)V
      // 0c1: putfield a/OG.Z3 La/ju;
      // 0c4: aload 0
      // 0c5: new a/ju
      // 0c8: dup
      // 0c9: iload 3
      // 0ca: i2c
      // 0cb: iload 4
      // 0cd: iload 5
      // 0cf: i2s
      // 0d0: invokespecial a/ju.<init> (CIS)V
      // 0d3: putfield a/OG.Zb La/ju;
      // 0d6: ldc2_w -7192941798156471157
      // 0d9: lload 1
      // 0da: invokedynamic å (JJ)Z bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: aload 0
      // 0e0: new a/ju
      // 0e3: dup
      // 0e4: iload 3
      // 0e5: i2c
      // 0e6: iload 4
      // 0e8: iload 5
      // 0ea: i2s
      // 0eb: invokespecial a/ju.<init> (CIS)V
      // 0ee: putfield a/OG.Zg La/ju;
      // 0f1: aload 0
      // 0f2: new a/ju
      // 0f5: dup
      // 0f6: iload 3
      // 0f7: i2c
      // 0f8: iload 4
      // 0fa: iload 5
      // 0fc: i2s
      // 0fd: invokespecial a/ju.<init> (CIS)V
      // 100: putfield a/OG.ZC La/ju;
      // 103: istore 6
      // 105: aload 0
      // 106: new a/ju
      // 109: dup
      // 10a: iload 3
      // 10b: i2c
      // 10c: iload 4
      // 10e: iload 5
      // 110: i2s
      // 111: invokespecial a/ju.<init> (CIS)V
      // 114: putfield a/OG.Zv La/ju;
      // 117: aload 0
      // 118: new a/ju
      // 11b: dup
      // 11c: iload 3
      // 11d: i2c
      // 11e: iload 4
      // 120: iload 5
      // 122: i2s
      // 123: invokespecial a/ju.<init> (CIS)V
      // 126: putfield a/OG.Zk La/ju;
      // 129: aload 0
      // 12a: new a/ju
      // 12d: dup
      // 12e: iload 3
      // 12f: i2c
      // 130: iload 4
      // 132: iload 5
      // 134: i2s
      // 135: invokespecial a/ju.<init> (CIS)V
      // 138: putfield a/OG.ZJ La/ju;
      // 13b: aload 0
      // 13c: new a/ju
      // 13f: dup
      // 140: iload 3
      // 141: i2c
      // 142: iload 4
      // 144: iload 5
      // 146: i2s
      // 147: invokespecial a/ju.<init> (CIS)V
      // 14a: putfield a/OG.ZB La/ju;
      // 14d: aload 0
      // 14e: new a/ju
      // 151: dup
      // 152: iload 3
      // 153: i2c
      // 154: iload 4
      // 156: iload 5
      // 158: i2s
      // 159: invokespecial a/ju.<init> (CIS)V
      // 15c: putfield a/OG.Zx La/ju;
      // 15f: aload 0
      // 160: bipush 2
      // 161: anewarray 172
      // 164: dup
      // 165: bipush 0
      // 166: ldc ""
      // 168: aastore
      // 169: dup
      // 16a: bipush 1
      // 16b: ldc ""
      // 16d: aastore
      // 16e: putfield a/OG.ZF [Ljava/lang/String;
      // 171: aload 0
      // 172: bipush 2
      // 173: anewarray 172
      // 176: dup
      // 177: bipush 0
      // 178: ldc ""
      // 17a: aastore
      // 17b: dup
      // 17c: bipush 1
      // 17d: ldc ""
      // 17f: aastore
      // 180: putfield a/OG.Ze [Ljava/lang/String;
      // 183: aload 0
      // 184: bipush 2
      // 185: anewarray 180
      // 188: putfield a/OG.Z_ [La/Le;
      // 18b: aload 0
      // 18c: new a/VB
      // 18f: dup
      // 190: aload 0
      // 191: invokespecial a/VB.<init> (La/OG;)V
      // 194: putfield a/OG.Zr La/VB;
      // 197: iload 6
      // 199: ifeq 1cd
      // 19c: ldc2_w -7192616323753298410
      // 19f: lload 1
      // 1a0: invokedynamic å (JJ)Z bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: ifeq 1c3
      // 1a8: goto 1b5
      // 1ab: ldc2_w -7192598688451366041
      // 1ae: lload 1
      // 1af: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: athrow
      // 1b5: bipush 0
      // 1b6: goto 1c4
      // 1b9: ldc2_w -7192598688451366041
      // 1bc: lload 1
      // 1bd: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: athrow
      // 1c3: bipush 1
      // 1c4: ldc2_w -7192810201241693353
      // 1c7: lload 1
      // 1c8: invokedynamic å (ZJJ)V bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: return
      // try (141 -> 231): 232 a/Pl
      // try (227 -> 238): 238 a/Pl
   }

   @Override
   protected void l(MQ var1, long var2, Po var4) {
      this.Za = var4;
      this.ZH = null;
      this.ZE = null;
      this.h();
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
      // 000: getstatic a/OG.ab J
      // 003: ldc2_w 86643441240207
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 74765757815647
      // 00f: lxor
      // 010: dup2
      // 011: bipush 48
      // 013: lushr
      // 014: l2i
      // 015: istore 7
      // 017: dup2
      // 018: bipush 16
      // 01a: lshl
      // 01b: bipush 32
      // 01d: lushr
      // 01e: l2i
      // 01f: istore 8
      // 021: dup2
      // 022: bipush 48
      // 024: lshl
      // 025: bipush 48
      // 027: lushr
      // 028: l2i
      // 029: istore 9
      // 02b: pop2
      // 02c: dup2
      // 02d: ldc2_w 74406947852451
      // 030: lxor
      // 031: lstore 10
      // 033: dup2
      // 034: ldc2_w 51764227951828
      // 037: lxor
      // 038: lstore 12
      // 03a: pop2
      // 03b: ldc2_w -9073195757995103565
      // 03e: lload 5
      // 040: invokedynamic å (JJ)Z bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: aload 0
      // 046: getfield a/OG.Za La/Po;
      // 049: astore 15
      // 04b: aload 0
      // 04c: getfield a/OG.ZP La/M8;
      // 04f: invokevirtual a/M8.U ()Z
      // 052: istore 16
      // 054: istore 14
      // 056: aload 15
      // 058: ifnull 0e1
      // 05b: aload 0
      // 05c: iload 14
      // 05e: ifne 0e2
      // 061: goto 06f
      // 064: ldc2_w -9072852652451795617
      // 067: lload 5
      // 069: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: athrow
      // 06f: getfield a/OG.ZH La/a1;
      // 072: ifnonnull 0e1
      // 075: goto 083
      // 078: ldc2_w -9072852652451795617
      // 07b: lload 5
      // 07d: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: aload 0
      // 084: iload 16
      // 086: ifeq 0c1
      // 089: goto 097
      // 08c: ldc2_w -9072852652451795617
      // 08f: lload 5
      // 091: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: aload 15
      // 099: getstatic a/tG.Z La/tG;
      // 09c: ldc 11.0
      // 09e: getstatic a/fQ.I La/fQ;
      // 0a1: bipush 0
      // 0a2: sipush 29961
      // 0a5: ldc2_w 5671678481465563372
      // 0a8: lload 5
      // 0aa: lxor
      // 0ab: invokedynamic n (IJ)I bsm=a/OG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: invokevirtual a/Po.Y (La/tG;FLa/fQ;ZI)La/a1;
      // 0b3: goto 0de
      // 0b6: ldc2_w -9072852652451795617
      // 0b9: lload 5
      // 0bb: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: athrow
      // 0c1: aload 15
      // 0c3: getstatic a/tG.Z La/tG;
      // 0c6: ldc_w 12.0
      // 0c9: getstatic a/fQ.I La/fQ;
      // 0cc: bipush 0
      // 0cd: sipush 28697
      // 0d0: ldc2_w 3525616791868399093
      // 0d3: lload 5
      // 0d5: lxor
      // 0d6: invokedynamic n (IJ)I bsm=a/OG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: invokevirtual a/Po.Y (La/tG;FLa/fQ;ZI)La/a1;
      // 0de: putfield a/OG.ZH La/a1;
      // 0e1: aload 0
      // 0e2: getfield a/OG.ZH La/a1;
      // 0e5: astore 17
      // 0e7: iload 14
      // 0e9: fconst_0
      // 0ea: fstore 18
      // 0ec: ifne 19b
      // 0ef: aload 17
      // 0f1: ifnull 3be
      // 0f4: goto 102
      // 0f7: ldc2_w -9072852652451795617
      // 0fa: lload 5
      // 0fc: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: aload 0
      // 103: getfield a/OG.Zs La/ju;
      // 106: aload 0
      // 107: getfield a/OG.ZO La/MY;
      // 10a: invokevirtual a/MY.E ()Ljava/lang/CharSequence;
      // 10d: invokeinterface java/lang/CharSequence.toString ()Ljava/lang/String; 1
      // 112: lload 10
      // 114: aload 17
      // 116: bipush 3
      // 117: anewarray 271
      // 11a: dup_x1
      // 11b: swap
      // 11c: bipush 2
      // 11d: swap
      // 11e: aastore
      // 11f: dup_x2
      // 120: dup_x2
      // 121: pop
      // 122: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 125: bipush 1
      // 126: swap
      // 127: aastore
      // 128: dup_x1
      // 129: swap
      // 12a: bipush 0
      // 12b: swap
      // 12c: aastore
      // 12d: invokevirtual a/ju.U ([Ljava/lang/Object;)La/gP;
      // 130: pop
      // 131: aload 0
      // 132: getfield a/OG.Zb La/ju;
      // 135: aload 0
      // 136: getfield a/OG.Z0 La/MY;
      // 139: invokevirtual a/MY.E ()Ljava/lang/CharSequence;
      // 13c: invokeinterface java/lang/CharSequence.toString ()Ljava/lang/String; 1
      // 141: lload 10
      // 143: aload 17
      // 145: bipush 3
      // 146: anewarray 271
      // 149: dup_x1
      // 14a: swap
      // 14b: bipush 2
      // 14c: swap
      // 14d: aastore
      // 14e: dup_x2
      // 14f: dup_x2
      // 150: pop
      // 151: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 154: bipush 1
      // 155: swap
      // 156: aastore
      // 157: dup_x1
      // 158: swap
      // 159: bipush 0
      // 15a: swap
      // 15b: aastore
      // 15c: invokevirtual a/ju.U ([Ljava/lang/Object;)La/gP;
      // 15f: pop
      // 160: aload 0
      // 161: getfield a/OG.Z3 La/ju;
      // 164: aload 0
      // 165: getfield a/OG.ZM La/Mo;
      // 168: invokevirtual a/Mo.G ()I
      // 16b: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 16e: lload 10
      // 170: aload 17
      // 172: bipush 3
      // 173: anewarray 271
      // 176: dup_x1
      // 177: swap
      // 178: bipush 2
      // 179: swap
      // 17a: aastore
      // 17b: dup_x2
      // 17c: dup_x2
      // 17d: pop
      // 17e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 181: bipush 1
      // 182: swap
      // 183: aastore
      // 184: dup_x1
      // 185: swap
      // 186: bipush 0
      // 187: swap
      // 188: aastore
      // 189: invokevirtual a/ju.U ([Ljava/lang/Object;)La/gP;
      // 18c: pop
      // 18d: goto 19b
      // 190: ldc2_w -9072852652451795617
      // 193: lload 5
      // 195: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: athrow
      // 19b: aload 0
      // 19c: getfield a/OG.ZV La/M8;
      // 19f: invokevirtual a/M8.U ()Z
      // 1a2: dup
      // 1a3: istore 21
      // 1a5: iload 14
      // 1a7: ifne 1f2
      // 1aa: ifeq 1d3
      // 1ad: goto 1bb
      // 1b0: ldc2_w -9072852652451795617
      // 1b3: lload 5
      // 1b5: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: athrow
      // 1bb: iload 21
      // 1bd: sipush 19068
      // 1c0: ldc2_w 6468470928371017628
      // 1c3: lload 5
      // 1c5: lxor
      // 1c6: invokedynamic n (IJ)I bsm=a/OG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: ixor
      // 1cc: istore 22
      // 1ce: iload 14
      // 1d0: ifeq 405
      // 1d3: iload 21
      // 1d5: sipush 26038
      // 1d8: ldc2_w 8247393882026166356
      // 1db: lload 5
      // 1dd: lxor
      // 1de: invokedynamic n (IJ)I bsm=a/OG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: ixor
      // 1e4: goto 1f2
      // 1e7: ldc2_w -9072852652451795617
      // 1ea: lload 5
      // 1ec: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: athrow
      // 1f2: istore 22
      // 1f4: iload 14
      // 1f6: ifeq 405
      // 1f9: iload 16
      // 1fb: iload 14
      // 1fd: ifne 24b
      // 200: goto 20e
      // 203: ldc2_w -9072852652451795617
      // 206: lload 5
      // 208: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20d: athrow
      // 20e: dup
      // 20f: istore 21
      // 211: ifne 22c
      // 214: iload 21
      // 216: sipush 8460
      // 219: ldc2_w 6481152261971578087
      // 21c: lload 5
      // 21e: lxor
      // 21f: invokedynamic n (IJ)I bsm=a/OG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: ixor
      // 225: istore 22
      // 227: iload 14
      // 229: ifeq 405
      // 22c: iload 21
      // 22e: sipush 28945
      // 231: ldc2_w 2320467044185496823
      // 234: lload 5
      // 236: lxor
      // 237: invokedynamic n (IJ)I bsm=a/OG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: ixor
      // 23d: goto 24b
      // 240: ldc2_w -9072852652451795617
      // 243: lload 5
      // 245: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: athrow
      // 24b: istore 22
      // 24d: iload 14
      // 24f: ifeq 405
      // 252: aload 0
      // 253: iload 7
      // 255: i2s
      // 256: iload 8
      // 258: iload 9
      // 25a: i2s
      // 25b: aload 17
      // 25d: bipush 4
      // 25e: anewarray 271
      // 261: dup_x1
      // 262: swap
      // 263: bipush 3
      // 264: swap
      // 265: aastore
      // 266: dup_x1
      // 267: swap
      // 268: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 26b: bipush 2
      // 26c: swap
      // 26d: aastore
      // 26e: dup_x1
      // 26f: swap
      // 270: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 273: bipush 1
      // 274: swap
      // 275: aastore
      // 276: dup_x1
      // 277: swap
      // 278: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 27b: bipush 0
      // 27c: swap
      // 27d: aastore
      // 27e: invokevirtual a/OG.j ([Ljava/lang/Object;)Z
      // 281: iload 14
      // 283: ifne 2d1
      // 286: goto 294
      // 289: ldc2_w -9072852652451795617
      // 28c: lload 5
      // 28e: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 293: athrow
      // 294: dup
      // 295: istore 21
      // 297: ifeq 2b2
      // 29a: iload 21
      // 29c: sipush 5299
      // 29f: ldc2_w 505756898530146640
      // 2a2: lload 5
      // 2a4: lxor
      // 2a5: invokedynamic n (IJ)I bsm=a/OG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2aa: ixor
      // 2ab: istore 22
      // 2ad: iload 14
      // 2af: ifeq 405
      // 2b2: iload 21
      // 2b4: sipush 16904
      // 2b7: ldc2_w 4181158108464410607
      // 2ba: lload 5
      // 2bc: lxor
      // 2bd: invokedynamic n (IJ)I bsm=a/OG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c2: ixor
      // 2c3: goto 2d1
      // 2c6: ldc2_w -9072852652451795617
      // 2c9: lload 5
      // 2cb: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d0: athrow
      // 2d1: istore 22
      // 2d3: iload 14
      // 2d5: ifeq 405
      // 2d8: bipush 1
      // 2d9: goto 2e8
      // 2dc: ldc2_w -9072852652451795617
      // 2df: lload 5
      // 2e1: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e6: athrow
      // 2e7: bipush 0
      // 2e8: istore 19
      // 2ea: aload 0
      // 2eb: iload 19
      // 2ed: ifeq 318
      // 2f0: aload 0
      // 2f1: lload 12
      // 2f3: aload 17
      // 2f5: bipush 2
      // 2f6: anewarray 271
      // 2f9: dup_x1
      // 2fa: swap
      // 2fb: bipush 1
      // 2fc: swap
      // 2fd: aastore
      // 2fe: dup_x2
      // 2ff: dup_x2
      // 300: pop
      // 301: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 304: bipush 0
      // 305: swap
      // 306: aastore
      // 307: invokevirtual a/OG.O ([Ljava/lang/Object;)F
      // 30a: goto 322
      // 30d: ldc2_w -9072852652451795617
      // 310: lload 5
      // 312: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 317: athrow
      // 318: aload 0
      // 319: getfield a/OG.Z3 La/ju;
      // 31c: getfield a/ju.G La/gP;
      // 31f: invokevirtual a/gP.o ()F
      // 322: putfield a/OG.Z1 F
      // 325: aload 0
      // 326: iload 14
      // 328: ifne 383
      // 32b: getfield a/OG.ZS La/Mo;
      // 32e: invokevirtual a/Mo.G ()I
      // 331: ifle 382
      // 334: goto 342
      // 337: ldc2_w -9072852652451795617
      // 33a: lload 5
      // 33c: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 341: athrow
      // 342: aload 0
      // 343: getfield a/OG.Zg La/ju;
      // 346: ldc_w "0"
      // 349: aload 0
      // 34a: getfield a/OG.ZS La/Mo;
      // 34d: invokevirtual a/Mo.G ()I
      // 350: invokevirtual java/lang/String.repeat (I)Ljava/lang/String;
      // 353: lload 10
      // 355: aload 17
      // 357: bipush 3
      // 358: anewarray 271
      // 35b: dup_x1
      // 35c: swap
      // 35d: bipush 2
      // 35e: swap
      // 35f: aastore
      // 360: dup_x2
      // 361: dup_x2
      // 362: pop
      // 363: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 366: bipush 1
      // 367: swap
      // 368: aastore
      // 369: dup_x1
      // 36a: swap
      // 36b: bipush 0
      // 36c: swap
      // 36d: aastore
      // 36e: invokevirtual a/ju.U ([Ljava/lang/Object;)La/gP;
      // 371: invokevirtual a/gP.o ()F
      // 374: goto 386
      // 377: ldc2_w -9072852652451795617
      // 37a: lload 5
      // 37c: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 381: athrow
      // 382: aload 0
      // 383: getfield a/OG.Z1 F
      // 386: fstore 20
      // 388: aload 0
      // 389: getfield a/OG.Zs La/ju;
      // 38c: getfield a/ju.G La/gP;
      // 38f: invokevirtual a/gP.o ()F
      // 392: fload 20
      // 394: fadd
      // 395: aload 0
      // 396: getfield a/OG.Zb La/ju;
      // 399: getfield a/ju.G La/gP;
      // 39c: invokevirtual a/gP.o ()F
      // 39f: fadd
      // 3a0: fconst_2
      // 3a1: iload 16
      // 3a3: ifeq 3b7
      // 3a6: ldc_w 6.0
      // 3a9: goto 3ba
      // 3ac: ldc2_w -9072852652451795617
      // 3af: lload 5
      // 3b1: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b6: athrow
      // 3b7: ldc_w 7.0
      // 3ba: fmul
      // 3bb: fadd
      // 3bc: fstore 18
      // 3be: iload 16
      // 3c0: ifeq 3d3
      // 3c3: ldc 20.0
      // 3c5: goto 3d6
      // 3c8: ldc2_w -9072852652451795617
      // 3cb: lload 5
      // 3cd: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d2: athrow
      // 3d3: ldc_w 16.0
      // 3d6: fstore 19
      // 3d8: aload 0
      // 3d9: fload 18
      // 3db: iload 16
      // 3dd: ifeq 3f0
      // 3e0: ldc 20.0
      // 3e2: goto 3f1
      // 3e5: ldc2_w -9072852652451795617
      // 3e8: lload 5
      // 3ea: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ef: athrow
      // 3f0: fconst_0
      // 3f1: invokestatic java/lang/Math.max (FF)F
      // 3f4: fload 1
      // 3f5: fload 2
      // 3f6: invokestatic java/lang/Math.clamp (FFF)F
      // 3f9: fload 19
      // 3fb: fload 3
      // 3fc: fload 4
      // 3fe: invokestatic java/lang/Math.clamp (FFF)F
      // 401: invokevirtual a/OG.I (FF)V
      // 404: return
      // 405: iload 22
      // 407: iload 21
      // 409: ixor
      // 40a: sipush 26038
      // 40d: ldc2_w 8247393882026166356
      // 410: lload 5
      // 412: lxor
      // 413: invokedynamic n (IJ)I bsm=a/OG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 418: ixor
      // 419: tableswitch 39 0 5 -306 -306 -544 -306 -321 -455
      // 440: aconst_null
      // 441: athrow
      // try (48 -> 53): 54 a/Pl
      // try (50 -> 60): 61 a/Pl
      // try (58 -> 68): 69 a/Pl
      // try (65 -> 85): 85 a/Pl
      // try (107 -> 110): 111 a/Pl
      // try (108 -> 202): 203 a/Pl
      // try (212 -> 215): 216 a/Pl
      // try (228 -> 237): 238 a/Pl
      // try (243 -> 248): 249 a/Pl
      // try (264 -> 273): 274 a/Pl
      // try (279 -> 316): 317 a/Pl
      // try (332 -> 341): 342 a/Pl
      // try (347 -> 351): 351 a/Pl
      // try (357 -> 379): 379 a/Pl
      // try (387 -> 394): 395 a/Pl
      // try (391 -> 430): 430 a/Pl
      // try (437 -> 453): 453 a/Pl
      // try (461 -> 465): 465 a/Pl
      // try (471 -> 477): 477 a/Pl
   }

   @Override
   protected int W() {
      return 0;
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
      // 000: getstatic a/OG.ab J
      // 003: ldc2_w 116772682050414
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 11589949612367
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 10856444737797
      // 014: lxor
      // 015: lstore 6
      // 017: dup2
      // 018: ldc2_w 104153786032366
      // 01b: lxor
      // 01c: lstore 8
      // 01e: pop2
      // 01f: ldc2_w -6775857705093633569
      // 022: lload 2
      // 023: invokedynamic å (JJ)Z bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: aload 0
      // 029: getfield a/OG.Za La/Po;
      // 02c: astore 11
      // 02e: istore 10
      // 030: aload 11
      // 032: ifnull 05b
      // 035: aload 0
      // 036: iload 10
      // 038: ifeq 067
      // 03b: goto 048
      // 03e: ldc2_w -6775695960328352066
      // 041: lload 2
      // 042: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: athrow
      // 048: getfield a/OG.ZH La/a1;
      // 04b: ifnonnull 066
      // 04e: goto 05b
      // 051: ldc2_w -6775695960328352066
      // 054: lload 2
      // 055: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: athrow
      // 05b: return
      // 05c: ldc2_w -6775695960328352066
      // 05f: lload 2
      // 060: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: aload 0
      // 067: iload 10
      // 069: ifeq 0e5
      // 06c: getfield a/OG.ZE La/Is;
      // 06f: ifnull 0b2
      // 072: goto 07f
      // 075: ldc2_w -6775695960328352066
      // 078: lload 2
      // 079: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: aload 0
      // 080: iload 10
      // 082: ifeq 0f3
      // 085: goto 092
      // 088: ldc2_w -6775695960328352066
      // 08b: lload 2
      // 08c: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: getfield a/OG.Zz La/MW;
      // 095: invokevirtual a/MW.a ()Ljava/lang/Object;
      // 098: checkcast a/od
      // 09b: aload 0
      // 09c: getfield a/OG.Zt La/od;
      // 09f: invokevirtual a/od.equals (Ljava/lang/Object;)Z
      // 0a2: ifne 0f2
      // 0a5: goto 0b2
      // 0a8: ldc2_w -6775695960328352066
      // 0ab: lload 2
      // 0ac: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: aload 0
      // 0b3: aload 11
      // 0b5: aload 0
      // 0b6: getfield a/OG.Zz La/MW;
      // 0b9: invokevirtual a/MW.a ()Ljava/lang/Object;
      // 0bc: checkcast a/od
      // 0bf: invokestatic a/Km.s (La/od;)La/Wi;
      // 0c2: invokevirtual a/Po.q (La/pD;)La/Is;
      // 0c5: putfield a/OG.ZE La/Is;
      // 0c8: aload 0
      // 0c9: aload 11
      // 0cb: getstatic a/od.T La/od;
      // 0ce: invokestatic a/Km.s (La/od;)La/Wi;
      // 0d1: invokevirtual a/Po.q (La/pD;)La/Is;
      // 0d4: putfield a/OG.Z7 La/Is;
      // 0d7: aload 0
      // 0d8: goto 0e5
      // 0db: ldc2_w -6775695960328352066
      // 0de: lload 2
      // 0df: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: athrow
      // 0e5: aload 0
      // 0e6: getfield a/OG.Zz La/MW;
      // 0e9: invokevirtual a/MW.a ()Ljava/lang/Object;
      // 0ec: checkcast a/od
      // 0ef: putfield a/OG.Zt La/od;
      // 0f2: aload 0
      // 0f3: getfield a/OG.ZP La/M8;
      // 0f6: invokevirtual a/M8.U ()Z
      // 0f9: istore 12
      // 0fb: aload 1
      // 0fc: fconst_0
      // 0fd: fconst_0
      // 0fe: aload 0
      // 0ff: invokevirtual a/OG.P ()F
      // 102: aload 0
      // 103: invokevirtual a/OG.s ()F
      // 106: iload 12
      // 108: ifeq 11b
      // 10b: getstatic a/OG.Z9 La/G4;
      // 10e: goto 11e
      // 111: ldc2_w -6775695960328352066
      // 114: lload 2
      // 115: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: athrow
      // 11b: getstatic a/OG.Zw La/G4;
      // 11e: aload 0
      // 11f: getfield a/OG.ZE La/Is;
      // 122: invokeinterface a/KN.R (FFFFLa/G4;La/Is;)V 7
      // 127: aload 0
      // 128: getfield a/OG.Zs La/ju;
      // 12b: getfield a/ju.G La/gP;
      // 12e: invokevirtual a/gP.o ()F
      // 131: aload 0
      // 132: getfield a/OG.Z1 F
      // 135: fadd
      // 136: aload 0
      // 137: getfield a/OG.Zb La/ju;
      // 13a: getfield a/ju.G La/gP;
      // 13d: invokevirtual a/gP.o ()F
      // 140: fadd
      // 141: fstore 13
      // 143: aload 0
      // 144: invokevirtual a/OG.P ()F
      // 147: fload 13
      // 149: fsub
      // 14a: fconst_2
      // 14b: fdiv
      // 14c: fstore 14
      // 14e: iload 12
      // 150: ifeq 193
      // 153: aload 0
      // 154: invokevirtual a/OG.s ()F
      // 157: aload 0
      // 158: getfield a/OG.Zs La/ju;
      // 15b: getfield a/ju.G La/gP;
      // 15e: aload 0
      // 15f: getfield a/OG.Z3 La/ju;
      // 162: getfield a/ju.G La/gP;
      // 165: lload 8
      // 167: dup2_x1
      // 168: pop2
      // 169: bipush 3
      // 16a: anewarray 271
      // 16d: dup_x1
      // 16e: swap
      // 16f: bipush 2
      // 170: swap
      // 171: aastore
      // 172: dup_x2
      // 173: dup_x2
      // 174: pop
      // 175: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 178: bipush 1
      // 179: swap
      // 17a: aastore
      // 17b: dup_x1
      // 17c: swap
      // 17d: bipush 0
      // 17e: swap
      // 17f: aastore
      // 180: invokestatic a/OG.m ([Ljava/lang/Object;)F
      // 183: fsub
      // 184: fconst_2
      // 185: fdiv
      // 186: goto 196
      // 189: ldc2_w -6775695960328352066
      // 18c: lload 2
      // 18d: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: athrow
      // 193: ldc_w 4.0
      // 196: fstore 15
      // 198: aload 1
      // 199: aload 0
      // 19a: getfield a/OG.Zs La/ju;
      // 19d: getfield a/ju.G La/gP;
      // 1a0: fload 14
      // 1a2: fload 15
      // 1a4: aload 0
      // 1a5: getfield a/OG.Z7 La/Is;
      // 1a8: lload 6
      // 1aa: dup2_x1
      // 1ab: pop2
      // 1ac: bipush 6
      // 1ae: anewarray 271
      // 1b1: dup_x1
      // 1b2: swap
      // 1b3: bipush 5
      // 1b4: swap
      // 1b5: aastore
      // 1b6: dup_x2
      // 1b7: dup_x2
      // 1b8: pop
      // 1b9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1bc: bipush 4
      // 1bd: swap
      // 1be: aastore
      // 1bf: dup_x1
      // 1c0: swap
      // 1c1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1c4: bipush 3
      // 1c5: swap
      // 1c6: aastore
      // 1c7: dup_x1
      // 1c8: swap
      // 1c9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1cc: bipush 2
      // 1cd: swap
      // 1ce: aastore
      // 1cf: dup_x1
      // 1d0: swap
      // 1d1: bipush 1
      // 1d2: swap
      // 1d3: aastore
      // 1d4: dup_x1
      // 1d5: swap
      // 1d6: bipush 0
      // 1d7: swap
      // 1d8: aastore
      // 1d9: invokestatic a/OG.w ([Ljava/lang/Object;)V
      // 1dc: aload 0
      // 1dd: getfield a/OG.ZV La/M8;
      // 1e0: invokevirtual a/M8.U ()Z
      // 1e3: dup
      // 1e4: istore 16
      // 1e6: iload 10
      // 1e8: ifeq 22f
      // 1eb: ifeq 212
      // 1ee: goto 1fb
      // 1f1: ldc2_w -6775695960328352066
      // 1f4: lload 2
      // 1f5: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: athrow
      // 1fb: iload 16
      // 1fd: sipush 30822
      // 200: ldc2_w 140239913304716906
      // 203: lload 2
      // 204: lxor
      // 205: invokedynamic n (IJ)I bsm=a/OG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: ixor
      // 20b: istore 17
      // 20d: iload 10
      // 20f: ifne 38d
      // 212: iload 16
      // 214: sipush 31481
      // 217: ldc2_w 8404885448462955766
      // 21a: lload 2
      // 21b: lxor
      // 21c: invokedynamic n (IJ)I bsm=a/OG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: ixor
      // 222: goto 22f
      // 225: ldc2_w -6775695960328352066
      // 228: lload 2
      // 229: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: athrow
      // 22f: istore 17
      // 231: iload 10
      // 233: ifne 38d
      // 236: iload 12
      // 238: iload 10
      // 23a: ifeq 284
      // 23d: goto 24a
      // 240: ldc2_w -6775695960328352066
      // 243: lload 2
      // 244: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: athrow
      // 24a: dup
      // 24b: istore 16
      // 24d: ifne 267
      // 250: iload 16
      // 252: sipush 1793
      // 255: ldc2_w 3230077780662061322
      // 258: lload 2
      // 259: lxor
      // 25a: invokedynamic n (IJ)I bsm=a/OG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25f: ixor
      // 260: istore 17
      // 262: iload 10
      // 264: ifne 38d
      // 267: iload 16
      // 269: sipush 6712
      // 26c: ldc2_w 6865496947588764733
      // 26f: lload 2
      // 270: lxor
      // 271: invokedynamic n (IJ)I bsm=a/OG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 276: ixor
      // 277: goto 284
      // 27a: ldc2_w -6775695960328352066
      // 27d: lload 2
      // 27e: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 283: athrow
      // 284: istore 17
      // 286: iload 10
      // 288: ifne 38d
      // 28b: aload 0
      // 28c: aload 1
      // 28d: lload 4
      // 28f: aload 11
      // 291: fload 14
      // 293: aload 0
      // 294: getfield a/OG.Zs La/ju;
      // 297: getfield a/ju.G La/gP;
      // 29a: invokevirtual a/gP.o ()F
      // 29d: fadd
      // 29e: fload 15
      // 2a0: bipush 5
      // 2a1: anewarray 271
      // 2a4: dup_x1
      // 2a5: swap
      // 2a6: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2a9: bipush 4
      // 2aa: swap
      // 2ab: aastore
      // 2ac: dup_x1
      // 2ad: swap
      // 2ae: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2b1: bipush 3
      // 2b2: swap
      // 2b3: aastore
      // 2b4: dup_x1
      // 2b5: swap
      // 2b6: bipush 2
      // 2b7: swap
      // 2b8: aastore
      // 2b9: dup_x2
      // 2ba: dup_x2
      // 2bb: pop
      // 2bc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2bf: bipush 1
      // 2c0: swap
      // 2c1: aastore
      // 2c2: dup_x1
      // 2c3: swap
      // 2c4: bipush 0
      // 2c5: swap
      // 2c6: aastore
      // 2c7: invokevirtual a/OG.I ([Ljava/lang/Object;)V
      // 2ca: iload 10
      // 2cc: ifne 338
      // 2cf: goto 2dc
      // 2d2: ldc2_w -6775695960328352066
      // 2d5: lload 2
      // 2d6: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2db: athrow
      // 2dc: aload 1
      // 2dd: aload 0
      // 2de: getfield a/OG.Z3 La/ju;
      // 2e1: getfield a/ju.G La/gP;
      // 2e4: fload 14
      // 2e6: aload 0
      // 2e7: getfield a/OG.Zs La/ju;
      // 2ea: getfield a/ju.G La/gP;
      // 2ed: invokevirtual a/gP.o ()F
      // 2f0: fadd
      // 2f1: fload 15
      // 2f3: aload 0
      // 2f4: getfield a/OG.Z7 La/Is;
      // 2f7: lload 6
      // 2f9: dup2_x1
      // 2fa: pop2
      // 2fb: bipush 6
      // 2fd: anewarray 271
      // 300: dup_x1
      // 301: swap
      // 302: bipush 5
      // 303: swap
      // 304: aastore
      // 305: dup_x2
      // 306: dup_x2
      // 307: pop
      // 308: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 30b: bipush 4
      // 30c: swap
      // 30d: aastore
      // 30e: dup_x1
      // 30f: swap
      // 310: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 313: bipush 3
      // 314: swap
      // 315: aastore
      // 316: dup_x1
      // 317: swap
      // 318: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 31b: bipush 2
      // 31c: swap
      // 31d: aastore
      // 31e: dup_x1
      // 31f: swap
      // 320: bipush 1
      // 321: swap
      // 322: aastore
      // 323: dup_x1
      // 324: swap
      // 325: bipush 0
      // 326: swap
      // 327: aastore
      // 328: invokestatic a/OG.w ([Ljava/lang/Object;)V
      // 32b: goto 338
      // 32e: ldc2_w -6775695960328352066
      // 331: lload 2
      // 332: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 337: athrow
      // 338: aload 1
      // 339: aload 0
      // 33a: getfield a/OG.Zb La/ju;
      // 33d: getfield a/ju.G La/gP;
      // 340: fload 14
      // 342: aload 0
      // 343: getfield a/OG.Zs La/ju;
      // 346: getfield a/ju.G La/gP;
      // 349: invokevirtual a/gP.o ()F
      // 34c: fadd
      // 34d: aload 0
      // 34e: getfield a/OG.Z1 F
      // 351: fadd
      // 352: fload 15
      // 354: aload 0
      // 355: getfield a/OG.Z7 La/Is;
      // 358: lload 6
      // 35a: dup2_x1
      // 35b: pop2
      // 35c: bipush 6
      // 35e: anewarray 271
      // 361: dup_x1
      // 362: swap
      // 363: bipush 5
      // 364: swap
      // 365: aastore
      // 366: dup_x2
      // 367: dup_x2
      // 368: pop
      // 369: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 36c: bipush 4
      // 36d: swap
      // 36e: aastore
      // 36f: dup_x1
      // 370: swap
      // 371: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 374: bipush 3
      // 375: swap
      // 376: aastore
      // 377: dup_x1
      // 378: swap
      // 379: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 37c: bipush 2
      // 37d: swap
      // 37e: aastore
      // 37f: dup_x1
      // 380: swap
      // 381: bipush 1
      // 382: swap
      // 383: aastore
      // 384: dup_x1
      // 385: swap
      // 386: bipush 0
      // 387: swap
      // 388: aastore
      // 389: invokestatic a/OG.w ([Ljava/lang/Object;)V
      // 38c: return
      // 38d: iload 17
      // 38f: iload 16
      // 391: ixor
      // 392: sipush 31481
      // 395: ldc2_w 8404885448462955766
      // 398: lload 2
      // 399: lxor
      // 39a: invokedynamic n (IJ)I bsm=a/OG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39f: ixor
      // 3a0: tableswitch 32 0 3 -196 -196 -277 -362
      // 3c0: aconst_null
      // 3c1: athrow
      // try (25 -> 30): 31 a/Pl
      // try (27 -> 37): 38 a/Pl
      // try (35 -> 43): 43 a/Pl
      // try (48 -> 52): 53 a/Pl
      // try (50 -> 60): 61 a/Pl
      // try (57 -> 72): 73 a/Pl
      // try (65 -> 93): 94 a/Pl
      // try (107 -> 118): 118 a/Pl
      // try (146 -> 183): 183 a/Pl
      // try (242 -> 245): 246 a/Pl
      // try (258 -> 267): 268 a/Pl
      // try (273 -> 278): 279 a/Pl
      // try (294 -> 303): 304 a/Pl
      // try (309 -> 356): 357 a/Pl
      // try (311 -> 414): 415 a/Pl
   }

   private boolean j(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 4
      // 00c: dup
      // 00d: bipush 3
      // 00e: aaload
      // 00f: checkcast a/a1
      // 012: astore 5
      // 014: dup
      // 015: bipush 0
      // 016: aaload
      // 017: checkcast java/lang/Integer
      // 01a: invokevirtual java/lang/Integer.intValue ()I
      // 01d: istore 3
      // 01e: dup
      // 01f: bipush 2
      // 020: aaload
      // 021: checkcast java/lang/Integer
      // 024: invokevirtual java/lang/Integer.intValue ()I
      // 027: istore 2
      // 028: pop
      // 029: iload 3
      // 02a: i2l
      // 02b: bipush 48
      // 02d: lshl
      // 02e: iload 4
      // 030: i2l
      // 031: bipush 32
      // 033: lshl
      // 034: bipush 16
      // 036: lushr
      // 037: lor
      // 038: iload 2
      // 039: i2l
      // 03a: bipush 48
      // 03c: lshl
      // 03d: bipush 48
      // 03f: lushr
      // 040: lor
      // 041: getstatic a/OG.ab J
      // 044: lxor
      // 045: lstore 6
      // 047: lload 6
      // 049: dup2
      // 04a: ldc2_w 26533396840807
      // 04d: lxor
      // 04e: lstore 8
      // 050: pop2
      // 051: ldc2_w 1428254771315039226
      // 054: lload 6
      // 056: invokedynamic å (JJ)Z bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: aload 0
      // 05c: invokevirtual a/OG.q ()La/f;
      // 05f: astore 11
      // 061: istore 10
      // 063: aload 11
      // 065: iload 10
      // 067: ifeq 07d
      // 06a: ifnull 096
      // 06d: goto 07b
      // 070: ldc2_w 1428374562854534299
      // 073: lload 6
      // 075: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: athrow
      // 07b: aload 11
      // 07d: iload 10
      // 07f: ifeq 0ba
      // 082: invokevirtual a/f.E ()Z
      // 085: ifeq 0a3
      // 088: goto 096
      // 08b: ldc2_w 1428374562854534299
      // 08e: lload 6
      // 090: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: bipush 0
      // 097: ireturn
      // 098: ldc2_w 1428374562854534299
      // 09b: lload 6
      // 09d: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: aload 0
      // 0a4: iload 10
      // 0a6: ifeq 102
      // 0a9: getfield a/OG.Z2 La/f;
      // 0ac: goto 0ba
      // 0af: ldc2_w 1428374562854534299
      // 0b2: lload 6
      // 0b4: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: aload 11
      // 0bc: if_acmpeq 101
      // 0bf: aload 0
      // 0c0: getfield a/OG.Z_ [La/Le;
      // 0c3: bipush 0
      // 0c4: aload 11
      // 0c6: invokevirtual a/f.p ()La/A1;
      // 0c9: fconst_0
      // 0ca: getstatic a/MH.D La/MH;
      // 0cd: aload 11
      // 0cf: invokevirtual a/f.L ()La/vZ;
      // 0d2: invokestatic a/Le.T (La/A1;FLa/MH;La/vZ;)La/Le;
      // 0d5: aastore
      // 0d6: aload 0
      // 0d7: getfield a/OG.Z_ [La/Le;
      // 0da: bipush 1
      // 0db: aload 11
      // 0dd: invokevirtual a/f.p ()La/A1;
      // 0e0: fconst_0
      // 0e1: getstatic a/MH.D La/MH;
      // 0e4: aload 11
      // 0e6: invokevirtual a/f.L ()La/vZ;
      // 0e9: invokestatic a/Le.T (La/A1;FLa/MH;La/vZ;)La/Le;
      // 0ec: aastore
      // 0ed: aload 0
      // 0ee: aload 11
      // 0f0: putfield a/OG.Z2 La/f;
      // 0f3: goto 101
      // 0f6: ldc2_w 1428374562854534299
      // 0f9: lload 6
      // 0fb: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: aload 0
      // 102: getfield a/OG.ZM La/Mo;
      // 105: invokevirtual a/Mo.G ()I
      // 108: istore 12
      // 10a: iload 12
      // 10c: sipush 4484
      // 10f: ldc2_w 4821628553804459432
      // 112: lload 6
      // 114: lxor
      // 115: invokedynamic n (IJ)I bsm=a/OG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: idiv
      // 11b: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 11e: astore 13
      // 120: iload 12
      // 122: sipush 4484
      // 125: ldc2_w 4821628553804459432
      // 128: lload 6
      // 12a: lxor
      // 12b: invokedynamic n (IJ)I bsm=a/OG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: irem
      // 131: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 134: astore 14
      // 136: aload 14
      // 138: aload 0
      // 139: getfield a/OG.ZF [Ljava/lang/String;
      // 13c: bipush 1
      // 13d: aaload
      // 13e: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 141: dup
      // 142: istore 19
      // 144: iload 10
      // 146: ifeq 196
      // 149: ifne 177
      // 14c: goto 15a
      // 14f: ldc2_w 1428374562854534299
      // 152: lload 6
      // 154: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: athrow
      // 15a: iload 19
      // 15c: sipush 27861
      // 15f: ldc2_w 636628249489887480
      // 162: lload 6
      // 164: lxor
      // 165: invokedynamic n (IJ)I bsm=a/OG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: ixor
      // 16b: istore 20
      // 16d: iload 10
      // 16f: iload 4
      // 171: iflt 327
      // 174: ifne 313
      // 177: iload 19
      // 179: sipush 23677
      // 17c: ldc2_w 4955505469013385304
      // 17f: lload 6
      // 181: lxor
      // 182: invokedynamic n (IJ)I bsm=a/OG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: ixor
      // 188: goto 196
      // 18b: ldc2_w 1428374562854534299
      // 18e: lload 6
      // 190: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: athrow
      // 196: istore 20
      // 198: iload 10
      // 19a: iload 4
      // 19c: iflt 327
      // 19f: ifne 313
      // 1a2: aload 0
      // 1a3: aload 0
      // 1a4: getfield a/OG.ZC La/ju;
      // 1a7: aload 0
      // 1a8: getfield a/OG.ZF [Ljava/lang/String;
      // 1ab: bipush 0
      // 1ac: aaload
      // 1ad: lload 8
      // 1af: aload 5
      // 1b1: bipush 3
      // 1b2: anewarray 271
      // 1b5: dup_x1
      // 1b6: swap
      // 1b7: bipush 2
      // 1b8: swap
      // 1b9: aastore
      // 1ba: dup_x2
      // 1bb: dup_x2
      // 1bc: pop
      // 1bd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c0: bipush 1
      // 1c1: swap
      // 1c2: aastore
      // 1c3: dup_x1
      // 1c4: swap
      // 1c5: bipush 0
      // 1c6: swap
      // 1c7: aastore
      // 1c8: invokevirtual a/ju.U ([Ljava/lang/Object;)La/gP;
      // 1cb: invokevirtual a/gP.o ()F
      // 1ce: putfield a/OG.ZR F
      // 1d1: aload 0
      // 1d2: getfield a/OG.Ze [Ljava/lang/String;
      // 1d5: bipush 1
      // 1d6: aload 0
      // 1d7: getfield a/OG.ZF [Ljava/lang/String;
      // 1da: bipush 1
      // 1db: aaload
      // 1dc: aastore
      // 1dd: aload 0
      // 1de: getfield a/OG.ZF [Ljava/lang/String;
      // 1e1: bipush 1
      // 1e2: aload 14
      // 1e4: aastore
      // 1e5: aload 0
      // 1e6: getfield a/OG.Z_ [La/Le;
      // 1e9: bipush 1
      // 1ea: aaload
      // 1eb: fconst_0
      // 1ec: invokevirtual a/Le.I (F)V
      // 1ef: goto 1fd
      // 1f2: ldc2_w 1428374562854534299
      // 1f5: lload 6
      // 1f7: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: athrow
      // 1fd: aload 13
      // 1ff: aload 0
      // 200: getfield a/OG.ZF [Ljava/lang/String;
      // 203: bipush 0
      // 204: aaload
      // 205: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 208: iload 10
      // 20a: ifeq 257
      // 20d: dup
      // 20e: iload 4
      // 210: ifle 326
      // 213: iload 2
      // 214: iflt 248
      // 217: istore 19
      // 219: ifne 238
      // 21c: iload 19
      // 21e: sipush 837
      // 221: ldc2_w 7006261812739915641
      // 224: lload 6
      // 226: iload 3
      // 227: iflt 320
      // 22a: lxor
      // 22b: invokedynamic n (IJ)I bsm=a/OG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: ixor
      // 231: istore 20
      // 233: iload 10
      // 235: ifne 313
      // 238: iload 19
      // 23a: sipush 2798
      // 23d: ldc2_w 7063076002154657477
      // 240: lload 6
      // 242: lxor
      // 243: invokedynamic n (IJ)I bsm=a/OG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: ixor
      // 249: goto 257
      // 24c: ldc2_w 1428374562854534299
      // 24f: lload 6
      // 251: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 256: athrow
      // 257: istore 20
      // 259: iload 10
      // 25b: iload 4
      // 25d: ifle 327
      // 260: ifne 313
      // 263: aload 0
      // 264: getfield a/OG.Ze [Ljava/lang/String;
      // 267: bipush 0
      // 268: aload 0
      // 269: getfield a/OG.ZF [Ljava/lang/String;
      // 26c: bipush 0
      // 26d: aaload
      // 26e: iload 10
      // 270: ifeq 2b0
      // 273: goto 281
      // 276: ldc2_w 1428374562854534299
      // 279: lload 6
      // 27b: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: athrow
      // 281: aastore
      // 282: aload 0
      // 283: getfield a/OG.ZF [Ljava/lang/String;
      // 286: bipush 0
      // 287: aload 13
      // 289: ldc_w "0"
      // 28c: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 28f: ifeq 2b3
      // 292: goto 2a0
      // 295: ldc2_w 1428374562854534299
      // 298: lload 6
      // 29a: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29f: athrow
      // 2a0: ldc ""
      // 2a2: goto 2b0
      // 2a5: ldc2_w 1428374562854534299
      // 2a8: lload 6
      // 2aa: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2af: athrow
      // 2b0: goto 2b5
      // 2b3: aload 13
      // 2b5: aastore
      // 2b6: aload 0
      // 2b7: getfield a/OG.Z_ [La/Le;
      // 2ba: bipush 0
      // 2bb: aaload
      // 2bc: fconst_0
      // 2bd: invokevirtual a/Le.I (F)V
      // 2c0: aload 0
      // 2c1: getfield a/OG.Z_ [La/Le;
      // 2c4: astore 15
      // 2c6: aload 15
      // 2c8: arraylength
      // 2c9: istore 16
      // 2cb: bipush 0
      // 2cc: istore 17
      // 2ce: iload 17
      // 2d0: iload 16
      // 2d2: if_icmpge 308
      // 2d5: aload 15
      // 2d7: iload 17
      // 2d9: aaload
      // 2da: astore 18
      // 2dc: iload 10
      // 2de: iload 2
      // 2df: iflt 312
      // 2e2: aload 18
      // 2e4: fconst_1
      // 2e5: getstatic a/OG.ZI La/vQ;
      // 2e8: invokevirtual a/Le.s (FLa/t;)V
      // 2eb: ifeq 311
      // 2ee: iinc 17 1
      // 2f1: iload 10
      // 2f3: ifne 2ce
      // 2f6: iload 3
      // 2f7: iflt 2dc
      // 2fa: goto 308
      // 2fd: ldc2_w 1428374562854534299
      // 300: lload 6
      // 302: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 307: athrow
      // 308: aload 11
      // 30a: aload 0
      // 30b: getfield a/OG.Zr La/VB;
      // 30e: invokevirtual a/f.F (La/Vb;)V
      // 311: bipush 1
      // 312: ireturn
      // 313: iload 20
      // 315: iload 19
      // 317: ixor
      // 318: sipush 27861
      // 31b: ldc2_w 636628249489887480
      // 31e: lload 6
      // 320: lxor
      // 321: invokedynamic n (IJ)I bsm=a/OG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 326: ixor
      // 327: tableswitch 29 0 3 -389 -298 -103 -196
      // 344: aconst_null
      // 345: athrow
      // try (59 -> 63): 64 a/Pl
      // try (69 -> 73): 74 a/Pl
      // try (71 -> 80): 80 a/Pl
      // try (84 -> 88): 89 a/Pl
      // try (93 -> 120): 121 a/Pl
      // try (155 -> 158): 159 a/Pl
      // try (171 -> 182): 183 a/Pl
      // try (188 -> 242): 243 a/Pl
      // try (272 -> 281): 282 a/Pl
      // try (287 -> 300): 301 a/Pl
      // try (291 -> 313): 314 a/Pl
      // try (305 -> 319): 320 a/Pl
      // try (348 -> 359): 362 a/Pl
   }

   private float O(Object[] var1) {
      a1 var4 = (a1)var1[1];
      long var2 = (Long)var1[0];
      var2 = ab ^ var2;
      long var5 = var2 ^ 128412135282412L;
      float var7 = this.ZB.U(new Object[]{this.ZF[0] + this.ZF[1], var5, var4}).o();
      float var8 = this.Zx.U(new Object[]{this.Ze[0] + this.Ze[1], var5, var4}).o();
      return Math.max(var7, var8);
   }

   private void I(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast a/KN
      // 011: astore 7
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: checkcast a/Po
      // 019: astore 2
      // 01a: dup
      // 01b: bipush 4
      // 01c: aaload
      // 01d: checkcast java/lang/Float
      // 020: invokevirtual java/lang/Float.floatValue ()F
      // 023: fstore 5
      // 025: dup
      // 026: bipush 3
      // 027: aaload
      // 028: checkcast java/lang/Float
      // 02b: invokevirtual java/lang/Float.floatValue ()F
      // 02e: fstore 6
      // 030: pop
      // 031: getstatic a/OG.ab J
      // 034: lload 3
      // 035: lxor
      // 036: lstore 3
      // 037: lload 3
      // 038: dup2
      // 039: ldc2_w 129386036091030
      // 03c: lxor
      // 03d: lstore 8
      // 03f: dup2
      // 040: ldc2_w 26488241558569
      // 043: lxor
      // 044: lstore 10
      // 046: pop2
      // 047: ldc2_w -3881893393574092154
      // 04a: lload 3
      // 04b: invokedynamic å (JJ)Z bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: aload 0
      // 051: getfield a/OG.ZH La/a1;
      // 054: astore 13
      // 056: istore 12
      // 058: aload 0
      // 059: getfield a/OG.Z_ [La/Le;
      // 05c: bipush 0
      // 05d: aaload
      // 05e: astore 14
      // 060: aload 0
      // 061: getfield a/OG.Z_ [La/Le;
      // 064: bipush 1
      // 065: aaload
      // 066: astore 15
      // 068: aload 13
      // 06a: ifnull 0ae
      // 06d: aload 14
      // 06f: lload 3
      // 070: lconst_1
      // 071: lcmp
      // 072: ifle 099
      // 075: iload 12
      // 077: ifne 099
      // 07a: goto 087
      // 07d: ldc2_w -3880987337942096534
      // 080: lload 3
      // 081: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: athrow
      // 087: ifnull 0ae
      // 08a: goto 097
      // 08d: ldc2_w -3880987337942096534
      // 090: lload 3
      // 091: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: aload 15
      // 099: iload 12
      // 09b: ifne 0b1
      // 09e: ifnonnull 0af
      // 0a1: goto 0ae
      // 0a4: ldc2_w -3880987337942096534
      // 0a7: lload 3
      // 0a8: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: athrow
      // 0ae: return
      // 0af: aload 14
      // 0b1: invokevirtual a/Le.D ()F
      // 0b4: fstore 16
      // 0b6: aload 15
      // 0b8: invokevirtual a/Le.D ()F
      // 0bb: fstore 17
      // 0bd: aload 0
      // 0be: getfield a/OG.Zv La/ju;
      // 0c1: aload 0
      // 0c2: getfield a/OG.Ze [Ljava/lang/String;
      // 0c5: bipush 0
      // 0c6: aaload
      // 0c7: lload 8
      // 0c9: aload 13
      // 0cb: bipush 3
      // 0cc: anewarray 271
      // 0cf: dup_x1
      // 0d0: swap
      // 0d1: bipush 2
      // 0d2: swap
      // 0d3: aastore
      // 0d4: dup_x2
      // 0d5: dup_x2
      // 0d6: pop
      // 0d7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0da: bipush 1
      // 0db: swap
      // 0dc: aastore
      // 0dd: dup_x1
      // 0de: swap
      // 0df: bipush 0
      // 0e0: swap
      // 0e1: aastore
      // 0e2: invokevirtual a/ju.U ([Ljava/lang/Object;)La/gP;
      // 0e5: astore 18
      // 0e7: aload 0
      // 0e8: getfield a/OG.ZC La/ju;
      // 0eb: aload 0
      // 0ec: getfield a/OG.ZF [Ljava/lang/String;
      // 0ef: bipush 0
      // 0f0: aaload
      // 0f1: lload 8
      // 0f3: aload 13
      // 0f5: bipush 3
      // 0f6: anewarray 271
      // 0f9: dup_x1
      // 0fa: swap
      // 0fb: bipush 2
      // 0fc: swap
      // 0fd: aastore
      // 0fe: dup_x2
      // 0ff: dup_x2
      // 100: pop
      // 101: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 104: bipush 1
      // 105: swap
      // 106: aastore
      // 107: dup_x1
      // 108: swap
      // 109: bipush 0
      // 10a: swap
      // 10b: aastore
      // 10c: invokevirtual a/ju.U ([Ljava/lang/Object;)La/gP;
      // 10f: astore 19
      // 111: aload 0
      // 112: getfield a/OG.ZJ La/ju;
      // 115: aload 0
      // 116: getfield a/OG.Ze [Ljava/lang/String;
      // 119: bipush 1
      // 11a: aaload
      // 11b: lload 8
      // 11d: aload 13
      // 11f: bipush 3
      // 120: anewarray 271
      // 123: dup_x1
      // 124: swap
      // 125: bipush 2
      // 126: swap
      // 127: aastore
      // 128: dup_x2
      // 129: dup_x2
      // 12a: pop
      // 12b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12e: bipush 1
      // 12f: swap
      // 130: aastore
      // 131: dup_x1
      // 132: swap
      // 133: bipush 0
      // 134: swap
      // 135: aastore
      // 136: invokevirtual a/ju.U ([Ljava/lang/Object;)La/gP;
      // 139: astore 20
      // 13b: aload 0
      // 13c: getfield a/OG.Zk La/ju;
      // 13f: aload 0
      // 140: getfield a/OG.ZF [Ljava/lang/String;
      // 143: bipush 1
      // 144: aaload
      // 145: lload 8
      // 147: aload 13
      // 149: bipush 3
      // 14a: anewarray 271
      // 14d: dup_x1
      // 14e: swap
      // 14f: bipush 2
      // 150: swap
      // 151: aastore
      // 152: dup_x2
      // 153: dup_x2
      // 154: pop
      // 155: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 158: bipush 1
      // 159: swap
      // 15a: aastore
      // 15b: dup_x1
      // 15c: swap
      // 15d: bipush 0
      // 15e: swap
      // 15f: aastore
      // 160: invokevirtual a/ju.U ([Ljava/lang/Object;)La/gP;
      // 163: astore 21
      // 165: aload 7
      // 167: aload 2
      // 168: aload 18
      // 16a: fload 6
      // 16c: fload 5
      // 16e: ldc 10.0
      // 170: fload 16
      // 172: fmul
      // 173: fadd
      // 174: lload 10
      // 176: dup2_x1
      // 177: pop2
      // 178: fconst_1
      // 179: fload 16
      // 17b: fsub
      // 17c: bipush 7
      // 17e: anewarray 271
      // 181: dup_x1
      // 182: swap
      // 183: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 186: bipush 6
      // 188: swap
      // 189: aastore
      // 18a: dup_x1
      // 18b: swap
      // 18c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 18f: bipush 5
      // 190: swap
      // 191: aastore
      // 192: dup_x2
      // 193: dup_x2
      // 194: pop
      // 195: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 198: bipush 4
      // 199: swap
      // 19a: aastore
      // 19b: dup_x1
      // 19c: swap
      // 19d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1a0: bipush 3
      // 1a1: swap
      // 1a2: aastore
      // 1a3: dup_x1
      // 1a4: swap
      // 1a5: bipush 2
      // 1a6: swap
      // 1a7: aastore
      // 1a8: dup_x1
      // 1a9: swap
      // 1aa: bipush 1
      // 1ab: swap
      // 1ac: aastore
      // 1ad: dup_x1
      // 1ae: swap
      // 1af: bipush 0
      // 1b0: swap
      // 1b1: aastore
      // 1b2: invokestatic a/OG.j ([Ljava/lang/Object;)V
      // 1b5: aload 7
      // 1b7: aload 2
      // 1b8: aload 19
      // 1ba: fload 6
      // 1bc: fload 5
      // 1be: ldc 10.0
      // 1c0: fsub
      // 1c1: ldc 10.0
      // 1c3: fload 16
      // 1c5: fmul
      // 1c6: fadd
      // 1c7: lload 10
      // 1c9: dup2_x1
      // 1ca: pop2
      // 1cb: fload 16
      // 1cd: bipush 7
      // 1cf: anewarray 271
      // 1d2: dup_x1
      // 1d3: swap
      // 1d4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1d7: bipush 6
      // 1d9: swap
      // 1da: aastore
      // 1db: dup_x1
      // 1dc: swap
      // 1dd: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1e0: bipush 5
      // 1e1: swap
      // 1e2: aastore
      // 1e3: dup_x2
      // 1e4: dup_x2
      // 1e5: pop
      // 1e6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e9: bipush 4
      // 1ea: swap
      // 1eb: aastore
      // 1ec: dup_x1
      // 1ed: swap
      // 1ee: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1f1: bipush 3
      // 1f2: swap
      // 1f3: aastore
      // 1f4: dup_x1
      // 1f5: swap
      // 1f6: bipush 2
      // 1f7: swap
      // 1f8: aastore
      // 1f9: dup_x1
      // 1fa: swap
      // 1fb: bipush 1
      // 1fc: swap
      // 1fd: aastore
      // 1fe: dup_x1
      // 1ff: swap
      // 200: bipush 0
      // 201: swap
      // 202: aastore
      // 203: invokestatic a/OG.j ([Ljava/lang/Object;)V
      // 206: aload 7
      // 208: aload 2
      // 209: aload 20
      // 20b: fload 6
      // 20d: aload 0
      // 20e: getfield a/OG.ZR F
      // 211: fadd
      // 212: fload 5
      // 214: ldc 10.0
      // 216: fload 17
      // 218: fmul
      // 219: fadd
      // 21a: lload 10
      // 21c: dup2_x1
      // 21d: pop2
      // 21e: fconst_1
      // 21f: fload 17
      // 221: fsub
      // 222: bipush 7
      // 224: anewarray 271
      // 227: dup_x1
      // 228: swap
      // 229: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 22c: bipush 6
      // 22e: swap
      // 22f: aastore
      // 230: dup_x1
      // 231: swap
      // 232: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 235: bipush 5
      // 236: swap
      // 237: aastore
      // 238: dup_x2
      // 239: dup_x2
      // 23a: pop
      // 23b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 23e: bipush 4
      // 23f: swap
      // 240: aastore
      // 241: dup_x1
      // 242: swap
      // 243: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 246: bipush 3
      // 247: swap
      // 248: aastore
      // 249: dup_x1
      // 24a: swap
      // 24b: bipush 2
      // 24c: swap
      // 24d: aastore
      // 24e: dup_x1
      // 24f: swap
      // 250: bipush 1
      // 251: swap
      // 252: aastore
      // 253: dup_x1
      // 254: swap
      // 255: bipush 0
      // 256: swap
      // 257: aastore
      // 258: invokestatic a/OG.j ([Ljava/lang/Object;)V
      // 25b: aload 7
      // 25d: aload 2
      // 25e: aload 21
      // 260: fload 6
      // 262: aload 19
      // 264: invokevirtual a/gP.o ()F
      // 267: fadd
      // 268: fload 5
      // 26a: ldc 10.0
      // 26c: fsub
      // 26d: ldc 10.0
      // 26f: fload 17
      // 271: fmul
      // 272: fadd
      // 273: lload 10
      // 275: dup2_x1
      // 276: pop2
      // 277: fload 17
      // 279: bipush 7
      // 27b: anewarray 271
      // 27e: dup_x1
      // 27f: swap
      // 280: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 283: bipush 6
      // 285: swap
      // 286: aastore
      // 287: dup_x1
      // 288: swap
      // 289: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 28c: bipush 5
      // 28d: swap
      // 28e: aastore
      // 28f: dup_x2
      // 290: dup_x2
      // 291: pop
      // 292: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 295: bipush 4
      // 296: swap
      // 297: aastore
      // 298: dup_x1
      // 299: swap
      // 29a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 29d: bipush 3
      // 29e: swap
      // 29f: aastore
      // 2a0: dup_x1
      // 2a1: swap
      // 2a2: bipush 2
      // 2a3: swap
      // 2a4: aastore
      // 2a5: dup_x1
      // 2a6: swap
      // 2a7: bipush 1
      // 2a8: swap
      // 2a9: aastore
      // 2aa: dup_x1
      // 2ab: swap
      // 2ac: bipush 0
      // 2ad: swap
      // 2ae: aastore
      // 2af: invokestatic a/OG.j ([Ljava/lang/Object;)V
      // 2b2: return
      // try (61 -> 70): 71 a/Pl
      // try (63 -> 76): 77 a/Pl
      // try (82 -> 85): 86 a/Pl
   }

   private static void j(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 3
      // 03: aaload
      // 04: checkcast java/lang/Float
      // 07: invokevirtual java/lang/Float.floatValue ()F
      // 0a: fstore 1
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast a/KN
      // 11: astore 2
      // 12: dup
      // 13: bipush 2
      // 14: aaload
      // 15: checkcast a/gP
      // 18: astore 3
      // 19: dup
      // 1a: bipush 4
      // 1b: aaload
      // 1c: checkcast java/lang/Long
      // 1f: invokevirtual java/lang/Long.longValue ()J
      // 22: lstore 7
      // 24: dup
      // 25: bipush 5
      // 26: aaload
      // 27: checkcast java/lang/Float
      // 2a: invokevirtual java/lang/Float.floatValue ()F
      // 2d: fstore 5
      // 2f: pop
      // 30: getstatic a/OG.ab J
      // 33: lload 7
      // 35: lxor
      // 36: lstore 7
      // 38: lload 7
      // 3a: dup2
      // 3b: ldc2_w 29972670893155
      // 3e: lxor
      // 3f: lstore 9
      // 41: pop2
      // 42: ldc2_w 6093726314523663545
      // 45: lload 7
      // 47: invokedynamic å (JJ)Z bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: aload 0
      // 4d: bipush 6
      // 4f: aaload
      // 50: checkcast java/lang/Float
      // 53: invokevirtual java/lang/Float.floatValue ()F
      // 56: fconst_0
      // 57: fconst_1
      // 58: invokestatic java/lang/Math.clamp (FFF)F
      // 5b: fstore 12
      // 5d: istore 11
      // 5f: fload 12
      // 61: fconst_0
      // 62: fcmpg
      // 63: iload 11
      // 65: ifeq 8b
      // 68: ifle 8e
      // 6b: goto 79
      // 6e: ldc2_w 6093923287408753624
      // 71: lload 7
      // 73: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: aload 3
      // 7a: invokevirtual a/gP.z ()I
      // 7d: goto 8b
      // 80: ldc2_w 6093923287408753624
      // 83: lload 7
      // 85: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: athrow
      // 8b: ifne 8f
      // 8e: return
      // 8f: aload 2
      // 90: aload 3
      // 91: fload 1
      // 92: fload 5
      // 94: aload 0
      // 95: bipush 1
      // 96: aaload
      // 97: checkcast a/Po
      // 9a: getstatic a/od.T La/od;
      // 9d: fload 12
      // 9f: f2d
      // a0: invokevirtual a/od.k (D)La/od;
      // a3: invokestatic a/Km.s (La/od;)La/Wi;
      // a6: invokevirtual a/Po.q (La/pD;)La/Is;
      // a9: lload 9
      // ab: dup2_x1
      // ac: pop2
      // ad: bipush 6
      // af: anewarray 271
      // b2: dup_x1
      // b3: swap
      // b4: bipush 5
      // b5: swap
      // b6: aastore
      // b7: dup_x2
      // b8: dup_x2
      // b9: pop
      // ba: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // bd: bipush 4
      // be: swap
      // bf: aastore
      // c0: dup_x1
      // c1: swap
      // c2: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // c5: bipush 3
      // c6: swap
      // c7: aastore
      // c8: dup_x1
      // c9: swap
      // ca: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // cd: bipush 2
      // ce: swap
      // cf: aastore
      // d0: dup_x1
      // d1: swap
      // d2: bipush 1
      // d3: swap
      // d4: aastore
      // d5: dup_x1
      // d6: swap
      // d7: bipush 0
      // d8: swap
      // d9: aastore
      // da: invokestatic a/OG.w ([Ljava/lang/Object;)V
      // dd: return
      // try (53 -> 59): 60 a/Pl
      // try (58 -> 66): 67 a/Pl
   }

   private static void w(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast a/gP
      // 07: astore 4
      // 09: dup
      // 0a: bipush 5
      // 0b: aaload
      // 0c: checkcast a/Is
      // 0f: astore 6
      // 11: dup
      // 12: bipush 3
      // 13: aaload
      // 14: checkcast java/lang/Float
      // 17: invokevirtual java/lang/Float.floatValue ()F
      // 1a: fstore 3
      // 1b: dup
      // 1c: bipush 4
      // 1d: aaload
      // 1e: checkcast java/lang/Long
      // 21: invokevirtual java/lang/Long.longValue ()J
      // 24: lstore 1
      // 25: pop
      // 26: getstatic a/OG.ab J
      // 29: lload 1
      // 2a: lxor
      // 2b: lstore 1
      // 2c: aload 6
      // 2e: ifnull 7f
      // 31: aload 4
      // 33: invokevirtual a/gP.z ()I
      // 36: ifle 7f
      // 39: goto 46
      // 3c: ldc2_w -7896510258842927840
      // 3f: lload 1
      // 40: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: aload 0
      // 47: bipush 0
      // 48: aaload
      // 49: checkcast a/KN
      // 4c: aload 4
      // 4e: aload 0
      // 4f: bipush 2
      // 50: aaload
      // 51: checkcast java/lang/Float
      // 54: invokevirtual java/lang/Float.floatValue ()F
      // 57: fload 3
      // 58: aload 4
      // 5a: invokevirtual a/gP.i ()F
      // 5d: aload 4
      // 5f: invokevirtual a/gP.I ()I
      // 62: i2f
      // 63: fdiv
      // 64: aload 4
      // 66: invokevirtual a/gP.B ()F
      // 69: fsub
      // 6a: fsub
      // 6b: aload 6
      // 6d: invokeinterface a/KN.T (La/gP;FFLa/Is;)V 5
      // 72: goto 7f
      // 75: ldc2_w -7896510258842927840
      // 78: lload 1
      // 79: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: return
      // try (28 -> 33): 34 a/Pl
      // try (30 -> 61): 62 a/Pl
   }

   private static float m(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast a/gP
      // 07: astore 3
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 1
      // 12: dup
      // 13: bipush 0
      // 14: aaload
      // 15: checkcast a/gP
      // 18: astore 4
      // 1a: pop
      // 1b: getstatic a/OG.ab J
      // 1e: lload 1
      // 1f: lxor
      // 20: lstore 1
      // 21: ldc2_w -8394120808589704278
      // 24: lload 1
      // 25: invokedynamic å (JJ)Z bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: istore 5
      // 2c: aload 4
      // 2e: iload 5
      // 30: ifeq 55
      // 33: invokevirtual a/gP.z ()I
      // 36: ifle 58
      // 39: goto 46
      // 3c: ldc2_w -8393967928737569589
      // 3f: lload 1
      // 40: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: aload 4
      // 48: goto 55
      // 4b: ldc2_w -8393967928737569589
      // 4e: lload 1
      // 4f: invokedynamic å (Ljava/lang/Object;JJ)La/Pl; bsm=a/OG.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: goto 59
      // 58: aload 3
      // 59: astore 6
      // 5b: aload 6
      // 5d: invokevirtual a/gP.B ()F
      // 60: aload 6
      // 62: invokevirtual a/gP.i ()F
      // 65: aload 6
      // 67: invokevirtual a/gP.I ()I
      // 6a: i2f
      // 6b: fdiv
      // 6c: aload 6
      // 6e: invokevirtual a/gP.B ()F
      // 71: fsub
      // 72: fsub
      // 73: freturn
      // try (26 -> 31): 32 a/Pl
      // try (29 -> 37): 38 a/Pl
   }

   static {
      long var18 = ab ^ 53380566947772L;
      c();
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var18 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var18 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var13 = new long[17];
      int var10 = 0;
      String var11 = "ÙA\u0014ä48\u008d\u0098A¥«>e÷\u0094U\u0086ò!\u0089\u0010{\\¤G\u0002\f¡f3ýé\u0005ÔÐ¨Nþl\u008eN\u0082µâ\u009bWZò1©\u0005³\u0097\u0085jÐCØ\u0010Þ\bw¢I;\u0012_\t2e\u0002I¥ó\u0011d\t´§ýH¦TRæ!\u0013tT\u0010¨M\u0000à¼\u0090\u0092\rõ«\\µìL>æüßéàe\u009c>\u001c\u001dq*Ô\u0003Â";
      int var12 = "ÙA\u0014ä48\u008d\u0098A¥«>e÷\u0094U\u0086ò!\u0089\u0010{\\¤G\u0002\f¡f3ýé\u0005ÔÐ¨Nþl\u008eN\u0082µâ\u009bWZò1©\u0005³\u0097\u0085jÐCØ\u0010Þ\bw¢I;\u0012_\t2e\u0002I¥ó\u0011d\t´§ýH¦TRæ!\u0013tT\u0010¨M\u0000à¼\u0090\u0092\rõ«\\µìL>æüßéàe\u009c>\u001c\u001dq*Ô\u0003Â"
         .length();
      byte var9 = 0;

      label33:
      while (true) {
         int var10001 = var9;
         var9 += 8;
         byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
         long[] var21 = var13;
         var10001 = var10++;
         long var26 = (var14[0] & 255L) << 56
            | (var14[1] & 255L) << 48
            | (var14[2] & 255L) << 40
            | (var14[3] & 255L) << 32
            | (var14[4] & 255L) << 24
            | (var14[5] & 255L) << 16
            | (var14[6] & 255L) << 8
            | var14[7] & 255L;
         byte var30 = -1;

         while (true) {
            long var15 = var26;
            byte[] var17 = var7.doFinal(
               new byte[]{
                  (byte)(var15 >>> 56),
                  (byte)(var15 >>> 48),
                  (byte)(var15 >>> 40),
                  (byte)(var15 >>> 32),
                  (byte)(var15 >>> 24),
                  (byte)(var15 >>> 16),
                  (byte)(var15 >>> 8),
                  (byte)var15
               }
            );
            long var33 = (var17[0] & 255L) << 56
               | (var17[1] & 255L) << 48
               | (var17[2] & 255L) << 40
               | (var17[3] & 255L) << 32
               | (var17[4] & 255L) << 24
               | (var17[5] & 255L) << 16
               | (var17[6] & 255L) << 8
               | var17[7] & 255L;
            switch (var30) {
               case 0:
                  var21[var10001] = var33;
                  if (var9 >= var12) {
                     bb = var13;
                     db = new ConcurrentHashMap();
                     Cipher var2;
                     var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var18 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var3 = 1; var3 < 8; var3++) {
                        var10003[var3] = (byte)(var18 << var3 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var4 = -6648189543264849197L;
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
                     long var29 = (var6[0] & 255L) << 56
                        | (var6[1] & 255L) << 48
                        | (var6[2] & 255L) << 40
                        | (var6[3] & 255L) << 32
                        | (var6[4] & 255L) << 24
                        | (var6[5] & 255L) << 16
                        | (var6[6] & 255L) << 8
                        | var6[7] & 255L;
                     byte var25 = -1;
                     long var0 = var29;
                     ZI = vQ.Q(var0, Lx.p);
                     Zw = G4.k(7.0);
                     Z9 = G4.k(10.0);
                     return;
                  }
                  break;
               default:
                  var21[var10001] = var33;
                  if (var9 < var12) {
                     continue label33;
                  }

                  var11 = "µé\u0004iÆ¢Ãcz¾ ùÅ Î\u001d";
                  var12 = "µé\u0004iÆ¢Ãcz¾ ùÅ Î\u001d".length();
                  var9 = 0;
            }

            byte var24 = var9;
            var9 += 8;
            var14 = var11.substring(var24, var9).getBytes("ISO-8859-1");
            var21 = var13;
            var10001 = var10++;
            var26 = (var14[0] & 255L) << 56
               | (var14[1] & 255L) << 48
               | (var14[2] & 255L) << 40
               | (var14[3] & 255L) << 32
               | (var14[4] & 255L) << 24
               | (var14[5] & 255L) << 16
               | (var14[6] & 255L) << 8
               | var14[7] & 255L;
            var30 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12284;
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
         throw new RuntimeException("a/OG", var15);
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
         throw new RuntimeException("a/OG" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (ib[var4] != null) {
         return var4;
      }

      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 43;
         case 1 -> 61;
         case 2 -> 44;
         case 3 -> 62;
         case 4 -> 37;
         case 5 -> 20;
         case 6 -> 38;
         case 7 -> 40;
         case 8 -> 2;
         case 9 -> 31;
         case 10 -> 6;
         case 11 -> 60;
         case 12 -> 30;
         case 13 -> 42;
         case 14 -> 17;
         case 15 -> 0;
         case 16 -> 19;
         case 17 -> 53;
         case 18 -> 22;
         case 19 -> 4;
         case 20 -> 7;
         case 21 -> 5;
         case 22 -> 39;
         case 23 -> 8;
         case 24 -> 25;
         case 25 -> 34;
         case 26 -> 11;
         case 27 -> 32;
         case 28 -> 45;
         case 29 -> 21;
         case 30 -> 9;
         case 31 -> 33;
         case 32 -> 1;
         case 33 -> 35;
         case 34 -> 55;
         case 35 -> 47;
         case 36 -> 58;
         case 37 -> 28;
         case 38 -> 23;
         case 39 -> 59;
         case 40 -> 14;
         case 41 -> 54;
         case 42 -> 57;
         case 43 -> 18;
         case 44 -> 12;
         case 45 -> 50;
         case 46 -> 16;
         case 47 -> 56;
         case 48 -> 36;
         case 49 -> 52;
         case 50 -> 24;
         case 51 -> 51;
         case 52 -> 46;
         case 53 -> 27;
         case 54 -> 13;
         case 55 -> 41;
         case 56 -> 15;
         case 57 -> 26;
         case 58 -> 48;
         case 59 -> 49;
         case 60 -> 10;
         case 61 -> 63;
         case 62 -> 3;
         default -> 29;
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

      ib[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      gb[0] = ">\u0018d#";
      gb[1] = "%j\u0017i";
      gb[2] = "\r\u0003e;E";
      gb[3] = boolean.class;
      ib[3] = "java/lang/Boolean";
      gb[4] = "UnMW";
      gb[5] = void.class;
      ib[5] = "java/lang/Void";
      gb[6] = "!B\u0017\u0011e\u001d*M\u0006^\u0004\u0013!F\u0002\u0004";
      gb[7] = "/\nr#\u0011\u001d(W.u +\u0016Sv3K\u0014n\u0010.7Qv";
      gb[8] = "Q\u0019*\f7KVDvZ\u0006Ih@.\u001cmB\u0010\u0003v\u0018w ";
      gb[9] = "\u007f0ik{\u0006/x4b\u0011\u0006D:3oz\u001c<ykk`~\u007f{+|t\u00079qmb\u0011";
      gb[10] = "\u001c7b\u00143AO>?{#'\u0018gk\u0004+\u001b\u001bs?\u0003J\u001eHg}\u001av\u001d\\3z{";
      gb[11] = "\u001e\u0011mgXPNY0n2H%\u001b7cYJ]XogC(";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = gb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(ib[var4], false, OG.class.getClassLoader());
            gb[var4] = var5;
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
      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = ib[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            gb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(460468242066687L, 0L);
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
      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = ib[var4];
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
            gb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(460468242066687L, 0L);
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
            var23 = f(460468242066687L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 252 && var8 != '$' && var8 != 200 && var8 != 'Y') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)gb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 196) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 229) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)gb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 252) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == '$') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 200) {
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
         throw new RuntimeException("a/OG" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
