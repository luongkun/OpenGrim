package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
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

public class tJ {
   private static final long a = odd.LQ(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[39];
   private static final String[] f = new String[39];

   public List<List<pL>> K(gH var1, double var2) {
      long var4 = a ^ 73734178314883L;
      long var6 = var4 ^ 24816391314303L;
      ArrayList var8 = new ArrayList();
      double var9 = Math.max(b<"ö">(var1, -8055844383915054592L, var4), var2 * 2.0);
      pL var10003 = b<"ö">(var1, -8056296880370640293L, var4);
      pL var10004 = b<"ö">(
         b<"ö">(b<"ö">(var1, -8056296880370640293L, var4), b<"ö">(var1, -8052555169852707946L, var4), -8052875657506200872L, var4), -8052960063981437909L, var4
      );
      Pr var10005 = b<"ö">(var1, -8053076147324836139L, var4);
      Object[] var10009 = new Object[]{null, null, null, null, null, null, var2};
      var10009[5] = var9;
      var10009[4] = var10005;
      var10009[3] = var10004;
      var10009[2] = var10003;
      var10009[1] = var6;
      var10009[0] = var8;
      b<"ö">(this, var10009, -8052593169222764795L, var4);
      var10003 = b<"ö">(var1, -8052555169852707946L, var4);
      var10004 = b<"ö">(
         b<"ö">(b<"ö">(var1, -8052555169852707946L, var4), b<"ö">(var1, -8056296880370640293L, var4), -8052875657506200872L, var4), -8052960063981437909L, var4
      );
      var10005 = b<"ö">(var1, -8056029147077090181L, var4);
      var10009 = new Object[]{null, null, null, null, null, null, var2};
      var10009[5] = var9;
      var10009[4] = var10005;
      var10009[3] = var10004;
      var10009[2] = var10003;
      var10009[1] = var6;
      var10009[0] = var8;
      b<"ö">(this, var10009, -8052593169222764795L, var4);
      return List.copyOf(var8);
   }

   private void X(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast a/pL
      // 007: astore 2
      // 008: dup
      // 009: bipush 6
      // 00b: aaload
      // 00c: checkcast java/lang/Double
      // 00f: invokevirtual java/lang/Double.doubleValue ()D
      // 012: dstore 6
      // 014: dup
      // 015: bipush 3
      // 016: aaload
      // 017: checkcast a/pL
      // 01a: astore 8
      // 01c: dup
      // 01d: bipush 1
      // 01e: aaload
      // 01f: checkcast java/lang/Long
      // 022: invokevirtual java/lang/Long.longValue ()J
      // 025: lstore 9
      // 027: dup
      // 028: bipush 0
      // 029: aaload
      // 02a: checkcast java/util/List
      // 02d: astore 3
      // 02e: dup
      // 02f: bipush 5
      // 030: aaload
      // 031: checkcast java/lang/Double
      // 034: invokevirtual java/lang/Double.doubleValue ()D
      // 037: dstore 4
      // 039: dup
      // 03a: bipush 4
      // 03b: aaload
      // 03c: checkcast a/Pr
      // 03f: astore 11
      // 041: pop
      // 042: getstatic a/tJ.a J
      // 045: lload 9
      // 047: lxor
      // 048: lstore 9
      // 04a: lload 9
      // 04c: dup2
      // 04d: ldc2_w 2034019792180
      // 050: lxor
      // 051: lstore 12
      // 053: dup2
      // 054: ldc2_w 84447542252645
      // 057: lxor
      // 058: lstore 14
      // 05a: dup2
      // 05b: ldc2_w 120527459528928
      // 05e: lxor
      // 05f: lstore 16
      // 061: pop2
      // 062: ldc2_w -4470731893609647882
      // 065: lload 9
      // 067: invokedynamic Ñ (JJ)[I bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: astore 18
      // 06e: aload 11
      // 070: ldc2_w -4469173049542917111
      // 073: lload 9
      // 075: invokedynamic ¤ (JJ)La/Pr; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: if_acmpeq 162
      // 07d: dload 4
      // 07f: dconst_0
      // 080: dcmpg
      // 081: dup
      // 082: istore 25
      // 084: aload 18
      // 086: ifnonnull 0d8
      // 089: ifle 0b9
      // 08c: goto 09a
      // 08f: ldc2_w -4468750074301812259
      // 092: lload 9
      // 094: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: athrow
      // 09a: iload 25
      // 09c: sipush 2641
      // 09f: lconst_1
      // 0a0: lload 9
      // 0a2: lcmp
      // 0a3: ifge 0c9
      // 0a6: ldc2_w 7425166082394779801
      // 0a9: lload 9
      // 0ab: lxor
      // 0ac: invokedynamic h (IJ)I bsm=a/tJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: ixor
      // 0b2: istore 26
      // 0b4: aload 18
      // 0b6: ifnull 4a4
      // 0b9: iload 25
      // 0bb: sipush 2341
      // 0be: ldc2_w 428569573158646764
      // 0c1: lload 9
      // 0c3: lxor
      // 0c4: invokedynamic h (IJ)I bsm=a/tJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: ixor
      // 0ca: goto 0d8
      // 0cd: ldc2_w -4468750074301812259
      // 0d0: lload 9
      // 0d2: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: istore 26
      // 0da: aload 18
      // 0dc: ifnull 4a4
      // 0df: aload 8
      // 0e1: ldc2_w -4470402416294220558
      // 0e4: lload 9
      // 0e6: invokedynamic ö (Ljava/lang/Object;JJ)D bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: ldc2_w 1.0E-12
      // 0ee: dcmpg
      // 0ef: dup
      // 0f0: aload 18
      // 0f2: ifnonnull 153
      // 0f5: lconst_1
      // 0f6: lload 9
      // 0f8: lcmp
      // 0f9: ifgt 4b7
      // 0fc: goto 10a
      // 0ff: ldc2_w -4468750074301812259
      // 102: lload 9
      // 104: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: istore 25
      // 10c: lconst_1
      // 10d: lload 9
      // 10f: lcmp
      // 110: ifgt 137
      // 113: ifgt 135
      // 116: iload 25
      // 118: sipush 24064
      // 11b: lload 9
      // 11d: lconst_0
      // 11e: lcmp
      // 11f: ifle 4b7
      // 122: ldc2_w 2247253330561574091
      // 125: lload 9
      // 127: lxor
      // 128: invokedynamic h (IJ)I bsm=a/tJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: ixor
      // 12e: istore 26
      // 130: aload 18
      // 132: ifnull 4a4
      // 135: iload 25
      // 137: sipush 5711
      // 13a: ldc2_w 7011422859364461701
      // 13d: lload 9
      // 13f: lxor
      // 140: invokedynamic h (IJ)I bsm=a/tJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: goto 153
      // 148: ldc2_w -4468750074301812259
      // 14b: lload 9
      // 14d: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: athrow
      // 153: ixor
      // 154: lconst_0
      // 155: lload 9
      // 157: lcmp
      // 158: ifgt 4b8
      // 15b: istore 26
      // 15d: aload 18
      // 15f: ifnull 4a4
      // 162: return
      // 163: new a/pL
      // 166: dup
      // 167: aload 8
      // 169: ldc2_w -4470544936719693911
      // 16c: lload 9
      // 16e: invokedynamic ö (Ljava/lang/Object;JJ)D bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: dneg
      // 174: aload 8
      // 176: ldc2_w -4468847128951493589
      // 179: lload 9
      // 17b: invokedynamic ö (Ljava/lang/Object;JJ)D bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: invokespecial a/pL.<init> (DD)V
      // 183: astore 19
      // 185: aload 2
      // 186: aload 8
      // 188: dload 4
      // 18a: ldc2_w -4468914778049694708
      // 18d: lload 9
      // 18f: invokedynamic ö (Ljava/lang/Object;DJJ)La/pL; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: ldc2_w -4469482935840754913
      // 197: lload 9
      // 199: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: astore 20
      // 1a0: aload 11
      // 1a2: lload 9
      // 1a4: ldc2_w 7165607798137801098
      // 1a7: lcmp
      // 1a8: ifgt 22d
      // 1ab: aload 18
      // 1ad: ifnonnull 22d
      // 1b0: ldc2_w -4467682295161448142
      // 1b3: lload 9
      // 1b5: invokedynamic ¤ (JJ)La/Pr; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: if_acmpne 22b
      // 1bd: goto 1cb
      // 1c0: ldc2_w -4468750074301812259
      // 1c3: lload 9
      // 1c5: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: athrow
      // 1cb: aload 3
      // 1cc: aload 0
      // 1cd: aload 2
      // 1ce: aload 8
      // 1d0: dload 4
      // 1d2: ldc2_w 0.5
      // 1d5: dmul
      // 1d6: ldc2_w -4468914778049694708
      // 1d9: lload 9
      // 1db: invokedynamic ö (Ljava/lang/Object;DJJ)La/pL; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: ldc2_w -4469482935840754913
      // 1e3: lload 9
      // 1e5: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: lload 12
      // 1ec: dup2_x1
      // 1ed: pop2
      // 1ee: dload 4
      // 1f0: ldc2_w 0.5
      // 1f3: dmul
      // 1f4: bipush 3
      // 1f5: anewarray 4
      // 1f8: dup_x2
      // 1f9: dup_x2
      // 1fa: pop
      // 1fb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1fe: bipush 2
      // 1ff: swap
      // 200: aastore
      // 201: dup_x1
      // 202: swap
      // 203: bipush 1
      // 204: swap
      // 205: aastore
      // 206: dup_x2
      // 207: dup_x2
      // 208: pop
      // 209: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 20c: bipush 0
      // 20d: swap
      // 20e: aastore
      // 20f: ldc2_w -4469655984957552044
      // 212: lload 9
      // 214: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 219: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 21e: pop
      // 21f: return
      // 220: ldc2_w -4468750074301812259
      // 223: lload 9
      // 225: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: athrow
      // 22b: aload 11
      // 22d: aload 18
      // 22f: ifnonnull 25d
      // 232: ldc2_w -4469200711831661084
      // 235: lload 9
      // 237: invokedynamic ¤ (JJ)La/Pr; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: if_acmpeq 26a
      // 23f: goto 24d
      // 242: ldc2_w -4468750074301812259
      // 245: lload 9
      // 247: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: athrow
      // 24d: aload 11
      // 24f: goto 25d
      // 252: ldc2_w -4468750074301812259
      // 255: lload 9
      // 257: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25c: athrow
      // 25d: ldc2_w -4469067553074542491
      // 260: lload 9
      // 262: invokedynamic ¤ (JJ)La/Pr; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: if_acmpne 2be
      // 26a: aload 3
      // 26b: aload 0
      // 26c: aload 2
      // 26d: aload 8
      // 26f: lload 16
      // 271: aload 19
      // 273: aload 11
      // 275: dload 4
      // 277: bipush 6
      // 279: anewarray 4
      // 27c: dup_x2
      // 27d: dup_x2
      // 27e: pop
      // 27f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 282: bipush 5
      // 283: swap
      // 284: aastore
      // 285: dup_x1
      // 286: swap
      // 287: bipush 4
      // 288: swap
      // 289: aastore
      // 28a: dup_x1
      // 28b: swap
      // 28c: bipush 3
      // 28d: swap
      // 28e: aastore
      // 28f: dup_x2
      // 290: dup_x2
      // 291: pop
      // 292: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 295: bipush 2
      // 296: swap
      // 297: aastore
      // 298: dup_x1
      // 299: swap
      // 29a: bipush 1
      // 29b: swap
      // 29c: aastore
      // 29d: dup_x1
      // 29e: swap
      // 29f: bipush 0
      // 2a0: swap
      // 2a1: aastore
      // 2a2: ldc2_w -4469737580004176887
      // 2a5: lload 9
      // 2a7: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 2b1: pop
      // 2b2: return
      // 2b3: ldc2_w -4468750074301812259
      // 2b6: lload 9
      // 2b8: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bd: athrow
      // 2be: aload 20
      // 2c0: aload 19
      // 2c2: dload 4
      // 2c4: ldc2_w 0.5
      // 2c7: dmul
      // 2c8: ldc2_w -4468914778049694708
      // 2cb: lload 9
      // 2cd: invokedynamic ö (Ljava/lang/Object;DJJ)La/pL; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d2: ldc2_w -4469333337218589623
      // 2d5: lload 9
      // 2d7: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dc: astore 21
      // 2de: aload 20
      // 2e0: aload 19
      // 2e2: dload 4
      // 2e4: ldc2_w 0.5
      // 2e7: dmul
      // 2e8: ldc2_w -4468914778049694708
      // 2eb: lload 9
      // 2ed: invokedynamic ö (Ljava/lang/Object;DJJ)La/pL; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f2: ldc2_w -4469482935840754913
      // 2f5: lload 9
      // 2f7: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fc: astore 22
      // 2fe: aload 11
      // 300: aload 18
      // 302: ifnonnull 3b4
      // 305: ldc2_w -4469314877391169928
      // 308: lload 9
      // 30a: invokedynamic ¤ (JJ)La/Pr; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30f: if_acmpne 3a4
      // 312: goto 320
      // 315: ldc2_w -4468750074301812259
      // 318: lload 9
      // 31a: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31f: athrow
      // 320: dload 6
      // 322: dload 4
      // 324: ldc2_w 0.15
      // 327: dmul
      // 328: invokestatic java/lang/Math.max (DD)D
      // 32b: dstore 23
      // 32d: aload 18
      // 32f: aload 3
      // 330: aload 0
      // 331: aload 2
      // 332: aload 21
      // 334: lload 14
      // 336: dload 23
      // 338: bipush 4
      // 339: anewarray 4
      // 33c: dup_x2
      // 33d: dup_x2
      // 33e: pop
      // 33f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 342: bipush 3
      // 343: swap
      // 344: aastore
      // 345: dup_x2
      // 346: dup_x2
      // 347: pop
      // 348: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 34b: bipush 2
      // 34c: swap
      // 34d: aastore
      // 34e: dup_x1
      // 34f: swap
      // 350: bipush 1
      // 351: swap
      // 352: aastore
      // 353: dup_x1
      // 354: swap
      // 355: bipush 0
      // 356: swap
      // 357: aastore
      // 358: ldc2_w -4468796430866623910
      // 35b: lload 9
      // 35d: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 362: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 367: pop
      // 368: aload 3
      // 369: aload 0
      // 36a: aload 2
      // 36b: aload 22
      // 36d: lload 14
      // 36f: dload 23
      // 371: bipush 4
      // 372: anewarray 4
      // 375: dup_x2
      // 376: dup_x2
      // 377: pop
      // 378: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 37b: bipush 3
      // 37c: swap
      // 37d: aastore
      // 37e: dup_x2
      // 37f: dup_x2
      // 380: pop
      // 381: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 384: bipush 2
      // 385: swap
      // 386: aastore
      // 387: dup_x1
      // 388: swap
      // 389: bipush 1
      // 38a: swap
      // 38b: aastore
      // 38c: dup_x1
      // 38d: swap
      // 38e: bipush 0
      // 38f: swap
      // 390: aastore
      // 391: ldc2_w -4468796430866623910
      // 394: lload 9
      // 396: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39b: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 3a0: pop
      // 3a1: ifnull 4a3
      // 3a4: aload 11
      // 3a6: goto 3b4
      // 3a9: ldc2_w -4468750074301812259
      // 3ac: lload 9
      // 3ae: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b3: athrow
      // 3b4: ldc2_w -4470934853941820035
      // 3b7: lload 9
      // 3b9: invokedynamic ¤ (JJ)La/Pr; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3be: if_acmpne 486
      // 3c1: dload 6
      // 3c3: dload 4
      // 3c5: ldc2_w 0.12
      // 3c8: dmul
      // 3c9: invokestatic java/lang/Math.max (DD)D
      // 3cc: dstore 23
      // 3ce: lconst_0
      // 3cf: lload 9
      // 3d1: lcmp
      // 3d2: ifgt 495
      // 3d5: aload 18
      // 3d7: aload 3
      // 3d8: aload 0
      // 3d9: aload 2
      // 3da: aload 21
      // 3dc: lload 14
      // 3de: dload 23
      // 3e0: bipush 4
      // 3e1: anewarray 4
      // 3e4: dup_x2
      // 3e5: dup_x2
      // 3e6: pop
      // 3e7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3ea: bipush 3
      // 3eb: swap
      // 3ec: aastore
      // 3ed: dup_x2
      // 3ee: dup_x2
      // 3ef: pop
      // 3f0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3f3: bipush 2
      // 3f4: swap
      // 3f5: aastore
      // 3f6: dup_x1
      // 3f7: swap
      // 3f8: bipush 1
      // 3f9: swap
      // 3fa: aastore
      // 3fb: dup_x1
      // 3fc: swap
      // 3fd: bipush 0
      // 3fe: swap
      // 3ff: aastore
      // 400: ldc2_w -4468796430866623910
      // 403: lload 9
      // 405: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40a: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 40f: pop
      // 410: aload 3
      // 411: aload 0
      // 412: aload 21
      // 414: aload 22
      // 416: lload 14
      // 418: dload 23
      // 41a: bipush 4
      // 41b: anewarray 4
      // 41e: dup_x2
      // 41f: dup_x2
      // 420: pop
      // 421: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 424: bipush 3
      // 425: swap
      // 426: aastore
      // 427: dup_x2
      // 428: dup_x2
      // 429: pop
      // 42a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 42d: bipush 2
      // 42e: swap
      // 42f: aastore
      // 430: dup_x1
      // 431: swap
      // 432: bipush 1
      // 433: swap
      // 434: aastore
      // 435: dup_x1
      // 436: swap
      // 437: bipush 0
      // 438: swap
      // 439: aastore
      // 43a: ldc2_w -4468796430866623910
      // 43d: lload 9
      // 43f: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 444: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 449: pop
      // 44a: aload 3
      // 44b: aload 0
      // 44c: aload 22
      // 44e: aload 2
      // 44f: lload 14
      // 451: dload 23
      // 453: bipush 4
      // 454: anewarray 4
      // 457: dup_x2
      // 458: dup_x2
      // 459: pop
      // 45a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 45d: bipush 3
      // 45e: swap
      // 45f: aastore
      // 460: dup_x2
      // 461: dup_x2
      // 462: pop
      // 463: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 466: bipush 2
      // 467: swap
      // 468: aastore
      // 469: dup_x1
      // 46a: swap
      // 46b: bipush 1
      // 46c: swap
      // 46d: aastore
      // 46e: dup_x1
      // 46f: swap
      // 470: bipush 0
      // 471: swap
      // 472: aastore
      // 473: ldc2_w -4468796430866623910
      // 476: lload 9
      // 478: invokedynamic ö (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47d: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 482: pop
      // 483: ifnull 4a3
      // 486: aload 3
      // 487: aload 2
      // 488: aload 21
      // 48a: aload 22
      // 48c: invokestatic java/util/List.of (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
      // 48f: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 494: pop
      // 495: goto 4a3
      // 498: ldc2_w -4468750074301812259
      // 49b: lload 9
      // 49d: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/tJ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a2: athrow
      // 4a3: return
      // 4a4: iload 26
      // 4a6: iload 25
      // 4a8: ixor
      // 4a9: sipush 2641
      // 4ac: ldc2_w 7425166082394779801
      // 4af: lload 9
      // 4b1: lxor
      // 4b2: invokedynamic h (IJ)I bsm=a/tJ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b7: ixor
      // 4b8: tableswitch 32 0 3 -985 -853 -854 -854
      // 4d8: aconst_null
      // 4d9: athrow
      // try (72 -> 75): 76 a/Pl
      // try (92 -> 101): 102 a/Pl
      // try (107 -> 118): 123 a/Pl
      // try (145 -> 153): 154 a/Pl
      // try (190 -> 201): 202 a/Pl
      // try (197 -> 252): 252 a/Pl
      // try (257 -> 263): 264 a/Pl
      // try (259 -> 269): 270 a/Pl
      // try (274 -> 328): 328 a/Pl
      // try (356 -> 363): 364 a/Pl
      // try (374 -> 451): 452 a/Pl
      // try (470 -> 590): 591 a/Pl
   }

   private List D(Object[] var1) {
      pL var5 = (pL)var1[0];
      Pr var9 = (Pr)var1[4];
      pL var6 = (pL)var1[1];
      long var7 = (Long)var1[2];
      pL var2 = (pL)var1[3];
      double var3 = (Double)var1[5];
      var7 = a ^ var7;
      pL var10 = b<"ö">(var5, b<"ö">(var6, var3 * 0.5, -314400874992857516L, var7), -314958073101121209L, var7);
      if (var9 == b<"¤">(-314529580953849283L, var7)) {
         pL var14 = b<"ö">(var5, b<"ö">(var6, var3, -314400874992857516L, var7), -314958073101121209L, var7);
         return List.of(
            var5,
            b<"ö">(var10, b<"ö">(var2, var3 * 0.5, -314400874992857516L, var7), -314826753792645615L, var7),
            var14,
            b<"ö">(var10, b<"ö">(var2, var3 * 0.5, -314400874992857516L, var7), -314958073101121209L, var7)
         );
      } else {
         pL var11 = b<"ö">(var6, var3 * 0.5, -314400874992857516L, var7);
         pL var12 = b<"ö">(var2, var3 * 0.5, -314400874992857516L, var7);
         return List.of(
            b<"ö">(b<"ö">(var10, var11, -314826753792645615L, var7), var12, -314826753792645615L, var7),
            b<"ö">(b<"ö">(var10, var11, -314826753792645615L, var7), var12, -314958073101121209L, var7),
            b<"ö">(b<"ö">(var10, var11, -314958073101121209L, var7), var12, -314958073101121209L, var7),
            b<"ö">(b<"ö">(var10, var11, -314958073101121209L, var7), var12, -314826753792645615L, var7)
         );
      }
   }

   private List E(Object[] var1) {
      long var3 = (Long)var1[2];
      pL var2 = (pL)var1[1];
      double var5 = (Double)var1[3];
      pL var7 = (pL)var1[0];
      var3 = a ^ var3;
      pL var8 = b<"ö">(b<"ö">(var2, var7, -2367721193202405950L, var3), -2367634312757972175L, var3);
      pL var9 = b<"ö">(new pL(-b<"ö">(var8, -2366516271636424332L, var3), b<"ö">(var8, -2367088163931196682L, var3)), var5 * 0.5, -2367161387881223471L, var3);
      return List.of(
         b<"ö">(var7, var9, -2367587253912517996L, var3),
         b<"ö">(var7, var9, -2367721193202405950L, var3),
         b<"ö">(var2, var9, -2367721193202405950L, var3),
         b<"ö">(var2, var9, -2367587253912517996L, var3)
      );
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Irreducible bytecode was duplicated to produce valid code
   private List a(Object[] var1) {
      pL var2 = (pL)var1[1];
      long var3 = (Long)var1[0];
      var3 = a ^ var3;
      int var8 = a<"h">(26402, 1668495385525641824L ^ var3);
      int[] var10000 = b<"Ñ">(4501513846567784314L, var3);
      ArrayList var9 = new ArrayList(var8);
      int var10 = 0;
      int[] var7 = var10000;

      label40:
      while (var10 < var8) {
         double var11 = (Math.PI * 2) * var10 / var8;
         if (var3 < 1L) {
            try {
               var10++;
               if (var7 == null) {
                  continue;
               }
            } catch (Pl var15) {
               throw b<"Ñ">(var15, 4501238435082833489L, var3);
            }

            if (-4055595151304446453L <= var3) {
               break;
            }
         }

         do {
            try {
               if (var7 != null) {
                  return var9;
               }

               var9.add(b<"ö">(var2, b<"ö">(new pL(Math.cos(var11), Math.sin(var11)), (Double)var1[2], 4501183270206393216L, var3), 4500766167367525317L, var3));
            } catch (Pl var14) {
               throw b<"Ñ">(var14, 4501238435082833489L, var3);
            }

            try {
               var10++;
               if (var7 == null) {
                  continue label40;
               }
            } catch (Pl var13) {
               throw b<"Ñ">(var13, 4501238435082833489L, var3);
            }
         } while (-4055595151304446453L > var3);
         break;
      }

      return var9;
   }

   static {
      a();
      long var0 = a ^ 124106465023709L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[5];
      int var5 = 0;
      String var6 = "TðÏ8\u0001éGä\rFºÜK²Å¾x:¼\u0088aäTn";
      int var7 = "TðÏ8\u0001éGä\rFºÜK²Å¾x:¼\u0088aäTn".length();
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

                  var6 = "ÿm¬\u0082G\u001e\u007f\u0091Òt?/\u009fCÿø";
                  var7 = "ÿm¬\u0082G\u001e\u007f\u0091Òt?/\u009fCÿø".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15158;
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
         throw new RuntimeException("a/tJ", var15);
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
         throw new RuntimeException("a/tJ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 6;
         case 1 -> 22;
         case 2 -> 20;
         case 3 -> 16;
         case 4 -> 49;
         case 5 -> 15;
         case 6 -> 63;
         case 7 -> 55;
         case 8 -> 11;
         case 9 -> 28;
         case 10 -> 61;
         case 11 -> 0;
         case 12 -> 31;
         case 13 -> 19;
         case 14 -> 1;
         case 15 -> 42;
         case 16 -> 35;
         case 17 -> 30;
         case 18 -> 25;
         case 19 -> 38;
         case 20 -> 57;
         case 21 -> 59;
         case 22 -> 21;
         case 23 -> 36;
         case 24 -> 9;
         case 25 -> 13;
         case 26 -> 3;
         case 27 -> 50;
         case 28 -> 24;
         case 29 -> 10;
         case 30 -> 2;
         case 31 -> 40;
         case 32 -> 26;
         case 33 -> 32;
         case 34 -> 56;
         case 35 -> 60;
         case 36 -> 48;
         case 37 -> 39;
         case 38 -> 18;
         case 39 -> 4;
         case 40 -> 58;
         case 41 -> 34;
         case 42 -> 7;
         case 43 -> 45;
         case 44 -> 47;
         case 45 -> 46;
         case 46 -> 44;
         case 47 -> 37;
         case 48 -> 54;
         case 49 -> 29;
         case 50 -> 23;
         case 51 -> 43;
         case 52 -> 52;
         case 53 -> 53;
         case 54 -> 41;
         case 55 -> 27;
         case 56 -> 8;
         case 57 -> 51;
         case 58 -> 62;
         case 59 -> 12;
         case 60 -> 5;
         case 61 -> 33;
         case 62 -> 17;
         default -> 14;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "\u0006$E.";
      e[1] = double.class;
      f[1] = "java/lang/Double";
      e[2] = "sA#c";
      e[3] = "vg\u0013m";
      e[4] = "@{Zo";
      e[5] = "~.";
      e[6] = ">u\"x";
      e[7] = "i\u0014s/k,\u001c4x zc}:s+~9\t";
      e[8] = "Qfkr8tOnq=ZhHs";
      e[9] = "\u000fF'_\u001aczf,P\u000b,\u001bh'[\u000fvo";
      e[10] = "@\u0005[%\u001do5%P*\f T+[!\bz ";
      e[11] = "b\fv\u007f\u0012R\u0017,}p\u0003\u001dv\"v{\u0007G\u0002";
      e[12] = void.class;
      f[12] = "java/lang/Void";
      e[13] = "\u0002\u0001 (";
      e[14] = "\u007fB\u0015jo-tM\u0004%\u000e#\u007fF\u0000\u007f";
      e[15] = "\u0001\u0001E\u0010cQQEDE\u000eE=A\u0002E`FG\u0011FD5";
      e[16] = "hLXioU-P_eTrQ\tNt.\u0006+JX\u007f?>o\u000eUy1\u0003([WuT";
      e[17] = "FR\u000b+vV\u0003N\f'Mm\u007f\u0017\u001d67\u0005\u0005T\u000b=&=OI\u001d:uEBT\u001e;M";
      e[18] = "\u0001-b >\"]{v-Ugz\u0015m8j#N(9{4\u001b";
      e[19] = ":PITR\u0011\u007fLNXi\u0013\u0003\u0015_I\u0013ByVIB\u0002z=\u0012DD\fGzGFHi";
      e[20] = "Gf%\u0019OD\u0013%{!kyGf%\u0019OD\u0013%{!";
      e[21] = "H\u0013\u000fT*o\u001cPQl\u0017RH\u0013\u000fT*o\u001cPQl0(\u0013QNQdkMi";
      e[22] = "Ly]\u007fx\u0000\u001c=\\*\u0015\u001bp9\u001a*{\u0017\ni^+.";
      e[23] = "93V\u0010\u000bBmp\b(\u0011\u007f93V\u0010\u000bBmp\b(\u0011\u0005bq\u0017\u0015EF<I";
      e[24] = "\u001fJ~\u001b)DO\u000e\u007fNDC#\n9N*SYZ}O\u007f";
      e[25] = "JN=qz}\u001a\n<$\u0017Mv\u000ez$yj\f^>%,";
      e[26] = "(Xx\u0011\u0005Vt\u000el\u001cn\u0013#`/\u000fU\u0001t\u001a\u007fKTT\u0019";
      e[27] = "g\u00031\"gz7G0w\nl[Cvwdm!\u00132v1";
      e[28] = "&W+3&yr\u0014u\u000b&yB\u0014(6f!$A{k*D";
      e[29] = "8\u0001\u000eKO\u000blBPsM6eG\fMTP0\u0014Q\u00011R&D\t\r\f\u0006e\u001a1";
      e[30] = "{ SE}l><TIFnB`\u000bZ>u(#U\u0016#\u0007xkHP4m;5\u0004MF";
      e[31] = "%\u001cr8\u0011B`\u0000u4*d\u001cYd%P\u0011f\u001ar.A)\"^\u007f(O\u0014e\u000b}$*";
      e[32] = "\u0019\n/S\u000bqE\\;^`4A2xM[&EH(\tZs(";
      e[33] = "\u001c1V^\u0011\u001eLuW\u000b|  q\u0011\u000b\u0012\tZ!U\nG";
      e[34] = "P\u0017\u0005*E<SE\u000f):\"kD\u0006-[7\u0004\nQ(KR";
      e[35] = ";A{\u00020+g\u0017o\u000f[EPy)\\f,o\u001f|\u000f;`\n";
      e[36] = "<$:k}ahgdS}\u0010Xg9n=9>2j3q\\";
      e[37] = "\"\u001d;\u001d\u001cz~K/\u0010w?\u007f%4\u0005H{m\u0018`F\u0016C";
      e[38] = "oEY%NY;\u0006\u0007\u001dNd2\u0003[#U\u0002gP\u0006o0";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, tJ.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(991399523315937L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(991399523315937L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(991399523315937L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 230 && var8 != 213 && var8 != 164 && var8 != 233) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 246) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 209) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 230) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 213) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 164) {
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
         throw new RuntimeException("a/tJ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
