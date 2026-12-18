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
import java.util.Objects;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public non-sealed class vQ implements t {
   private final long S;
   private final IL W;
   private final long x;
   private final Cg f;
   private final VF y;
   private static int[] C;
   private static final long a = odd.oO(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[31];
   private static final String[] g = new String[31];

   private vQ(long var1, IL var3, long var4, Cg var6, VF var7) {
      this.S = var1;
      this.W = var3;
      this.x = var4;
      this.f = var6;
      this.y = var7;
   }

   public static vQ Q(long var0, IL var2) {
      long var3 = a ^ 119758051280967L;
      Objects.requireNonNull(var2, null);
      return new vQ(
         b<"à">(var0, a<"o">(1827, 5143835626740965041L ^ var3), 7640145372474008947L, var3),
         var2,
         0L,
         b<"ñ">(7639584360080521364L, var3),
         b<"ñ">(7639990979940954331L, var3)
      );
   }

   @Override
   public boolean Y() {
      long var1 = a ^ 73185794049189L;
      int[] var3 = b<"à">(-6420273394140659779L, var1);

      try {
         boolean var10000 = b<"Ñ">(this.f, -6420783971551194864L, var1);
         if (var3 == null) {
            return var10000;
         }

         if (!var10000) {
            return true;
         }
      } catch (Pl var4) {
         throw b<"à">(var4, -6420958088705126609L, var1);
      }

      return false;
   }

   @Override
   public long I() {
      return this.x;
   }

   public vQ v(long var1) {
      long var3 = a ^ 36168379398269L;
      return new vQ(this.S, this.W, b<"à">(var1, a<"o">(14560, 5027369135996145994L ^ var3), -7332577405957794487L, var3), this.f, this.y);
   }

   public vQ P(int var1, bm var2) {
      long var3 = a ^ 23248538998223L;
      return new vQ(this.S, this.W, this.x, b<"à">(var1, var2, this.S, -608751111252730750L, var3), this.y);
   }

   public vQ p(bm var1) {
      long var2 = a ^ 104610484910213L;
      return new vQ(this.S, this.W, this.x, b<"à">(var1, this.S, -7294028850926930660L, var2), this.y);
   }

   public vQ O(CFO var1) {
      long var2 = a ^ 2528757216129L;
      return new vQ(this.S, this.W, this.x, this.f, b<"à">(var1, -7944333161331952708L, var2));
   }

   public vQ G() {
      long var1 = a ^ 125478870783361L;
      return new vQ(this.S, this.W, this.x, this.f, b<"ñ">(8629731130399934841L, var1));
   }

   @Override
   public boolean equals(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/vQ.a J
      // 003: ldc2_w 13883711489307
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 7446936671031557635
      // 00b: lload 2
      // 00c: invokedynamic à (JJ)[I bsm=a/vQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 1
      // 014: aload 4
      // 016: ifnull 03a
      // 019: instanceof a/vQ
      // 01c: ifeq 126
      // 01f: goto 02c
      // 022: ldc2_w 7447373288285638289
      // 025: lload 2
      // 026: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/vQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: athrow
      // 02c: aload 1
      // 02d: goto 03a
      // 030: ldc2_w 7447373288285638289
      // 033: lload 2
      // 034: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/vQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: athrow
      // 03a: checkcast a/vQ
      // 03d: astore 5
      // 03f: aload 5
      // 041: aload 4
      // 043: ifnull 06d
      // 046: getfield a/vQ.S J
      // 049: aload 0
      // 04a: getfield a/vQ.S J
      // 04d: lcmp
      // 04e: ifne 126
      // 051: goto 05e
      // 054: ldc2_w 7447373288285638289
      // 057: lload 2
      // 058: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/vQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: athrow
      // 05e: aload 5
      // 060: goto 06d
      // 063: ldc2_w 7447373288285638289
      // 066: lload 2
      // 067: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/vQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: athrow
      // 06d: aload 4
      // 06f: ifnull 09d
      // 072: getfield a/vQ.W La/IL;
      // 075: aload 0
      // 076: getfield a/vQ.W La/IL;
      // 079: invokeinterface a/IL.equals (Ljava/lang/Object;)Z 2
      // 07e: ifeq 126
      // 081: goto 08e
      // 084: ldc2_w 7447373288285638289
      // 087: lload 2
      // 088: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/vQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: aload 5
      // 090: goto 09d
      // 093: ldc2_w 7447373288285638289
      // 096: lload 2
      // 097: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/vQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: aload 4
      // 09f: ifnull 0c9
      // 0a2: getfield a/vQ.x J
      // 0a5: aload 0
      // 0a6: getfield a/vQ.x J
      // 0a9: lcmp
      // 0aa: ifne 126
      // 0ad: goto 0ba
      // 0b0: ldc2_w 7447373288285638289
      // 0b3: lload 2
      // 0b4: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/vQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: aload 5
      // 0bc: goto 0c9
      // 0bf: ldc2_w 7447373288285638289
      // 0c2: lload 2
      // 0c3: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/vQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: aload 4
      // 0cb: ifnull 0fd
      // 0ce: getfield a/vQ.f La/Cg;
      // 0d1: aload 0
      // 0d2: getfield a/vQ.f La/Cg;
      // 0d5: ldc2_w 7446814004200214309
      // 0d8: lload 2
      // 0d9: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/vQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: ifeq 126
      // 0e1: goto 0ee
      // 0e4: ldc2_w 7447373288285638289
      // 0e7: lload 2
      // 0e8: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/vQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: aload 5
      // 0f0: goto 0fd
      // 0f3: ldc2_w 7447373288285638289
      // 0f6: lload 2
      // 0f7: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/vQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: getfield a/vQ.y La/VF;
      // 100: aload 0
      // 101: getfield a/vQ.y La/VF;
      // 104: ldc2_w 7447256488170685174
      // 107: lload 2
      // 108: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/vQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: aload 4
      // 10f: ifnull 123
      // 112: ifeq 126
      // 115: goto 122
      // 118: ldc2_w 7447373288285638289
      // 11b: lload 2
      // 11c: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/vQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: athrow
      // 122: bipush 1
      // 123: goto 127
      // 126: bipush 0
      // 127: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 19): 20 a/Pl
      // try (26 -> 34): 35 a/Pl
      // try (29 -> 40): 41 a/Pl
      // try (45 -> 52): 53 a/Pl
      // try (47 -> 58): 59 a/Pl
      // try (63 -> 70): 71 a/Pl
      // try (65 -> 76): 77 a/Pl
      // try (81 -> 90): 91 a/Pl
      // try (83 -> 96): 97 a/Pl
      // try (101 -> 110): 111 a/Pl
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.S, this.W, this.x, this.f, this.y);
   }

   @Override
   public String toString() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/vQ.a J
      // 03: ldc2_w 106081102712837
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -5600584954335810787
      // 0b: lload 1
      // 0c: invokedynamic à (JJ)[I bsm=a/vQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: getfield a/vQ.S J
      // 16: aload 0
      // 17: getfield a/vQ.W La/IL;
      // 1a: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 1d: aload 0
      // 1e: getfield a/vQ.x J
      // 21: aload 0
      // 22: aload 3
      // 23: ifnull 5d
      // 26: getfield a/vQ.f La/Cg;
      // 29: ldc2_w -5601096906104420944
      // 2c: lload 1
      // 2d: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=a/vQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: ifeq 5c
      // 35: goto 42
      // 38: ldc2_w -5601336272430867569
      // 3b: lload 1
      // 3c: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/vQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: sipush 8348
      // 45: ldc2_w 6583226970170204495
      // 48: lload 1
      // 49: lxor
      // 4a: invokedynamic o (IJ)Ljava/lang/String; bsm=a/vQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: goto 7b
      // 52: ldc2_w -5601336272430867569
      // 55: lload 1
      // 56: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/vQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 0
      // 5d: getfield a/vQ.f La/Cg;
      // 60: ldc2_w -5601393039625365095
      // 63: lload 1
      // 64: invokedynamic Ñ (Ljava/lang/Object;JJ)J bsm=a/vQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: sipush 13661
      // 6c: ldc2_w 4222010008211567756
      // 6f: lload 1
      // 70: lxor
      // 71: invokedynamic o (IJ)Ljava/lang/String; bsm=a/vQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: invokedynamic makeConcatWithConstants (JLjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 7b: aload 0
      // 7c: getfield a/vQ.f La/Cg;
      // 7f: ldc2_w -5600997416675436478
      // 82: lload 1
      // 83: invokedynamic Ñ (Ljava/lang/Object;JJ)La/bm; bsm=a/vQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 8b: aload 0
      // 8c: getfield a/vQ.y La/VF;
      // 8f: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 92: astore 4
      // 94: astore 5
      // 96: astore 6
      // 98: lstore 7
      // 9a: astore 9
      // 9c: lstore 10
      // 9e: sipush 13821
      // a1: ldc2_w 2608703818708661291
      // a4: lload 1
      // a5: lxor
      // a6: invokedynamic o (IJ)Ljava/lang/String; bsm=a/vQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: lload 10
      // ad: sipush 28458
      // b0: ldc2_w 6685054817605840638
      // b3: lload 1
      // b4: lxor
      // b5: invokedynamic o (IJ)Ljava/lang/String; bsm=a/vQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba: aload 9
      // bc: sipush 17524
      // bf: ldc2_w 8119334026300278177
      // c2: lload 1
      // c3: lxor
      // c4: invokedynamic o (IJ)Ljava/lang/String; bsm=a/vQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: lload 7
      // cb: sipush 28458
      // ce: ldc2_w 6685054817605840638
      // d1: lload 1
      // d2: lxor
      // d3: invokedynamic o (IJ)Ljava/lang/String; bsm=a/vQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d8: aload 6
      // da: sipush 30808
      // dd: ldc2_w 8614246812306766223
      // e0: lload 1
      // e1: lxor
      // e2: invokedynamic o (IJ)Ljava/lang/String; bsm=a/vQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e7: aload 5
      // e9: sipush 30808
      // ec: ldc2_w 8614246812306766223
      // ef: lload 1
      // f0: lxor
      // f1: invokedynamic o (IJ)Ljava/lang/String; bsm=a/vQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f6: aload 4
      // f8: ldc ")"
      // fa: invokedynamic makeConcatWithConstants (Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001" ]
      // ff: areturn
      // try (8 -> 23): 24 a/Pl
      // try (18 -> 34): 34 a/Pl
   }

   public long D() {
      return this.S;
   }

   public IL b() {
      return this.W;
   }

   public Cg o() {
      return this.f;
   }

   public VF x() {
      return this.y;
   }

   public static void z(int[] var0) {
      C = var0;
   }

   public static int[] L() {
      return C;
   }

   static {
      long var9 = a ^ 79761598283523L;
      a();
      int[] var10000 = new int[5];
      b<"à">(var10000, 2108755203382077042L, var9);
      Cipher var0;
      Cipher var13 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var13.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[8];
      int var5 = 0;
      String var4 = "\u0093Æ\u001e\u009dæ\u009a@/\u000eÖK\u0010iW\u0015I\u0018ÐÙ¬½Ä³\u001a\u0094\u0081âù\u0011{\u008b·\u009f6Å\u0003°\u0010E\u0000à\u0010Ð2c\u0015ãÞ?iê)õ\u0014¡\u0093Y«\u0010×§6ókZ§Ö{ª\u001aÎXgW\u0000 ÷Kb \u001e_\u009c/ûÏrØz6\u001c\u0082\u000bL\rÙRÖqAÙ\u0090,¬È\u008c|¹\u0010´á\u0080ä\u0010ë\u0080äê)g\u001f\u00972*ò";
      int var6 = "\u0093Æ\u001e\u009dæ\u009a@/\u000eÖK\u0010iW\u0015I\u0018ÐÙ¬½Ä³\u001a\u0094\u0081âù\u0011{\u008b·\u009f6Å\u0003°\u0010E\u0000à\u0010Ð2c\u0015ãÞ?iê)õ\u0014¡\u0093Y«\u0010×§6ókZ§Ö{ª\u001aÎXgW\u0000 ÷Kb \u001e_\u009c/ûÏrØz6\u001c\u0082\u000bL\rÙRÖqAÙ\u0090,¬È\u008c|¹\u0010´á\u0080ä\u0010ë\u0080äê)g\u001f\u00972*ò"
         .length();
      char var3 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var14 = var4.substring(++var12, var12 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var14.getBytes("ISO-8859-1"));
            String var20 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var20;
                  if ((var12 += var3) >= var6) {
                     b = var7;
                     c = new ConcurrentHashMap();
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var20;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "P\u0095Ï\u009a\u0088~v;Xý\u0092AP\u001cç{l5'òÈ\u00111mö\u009fXO²\u0096wÅ\u0010ÛÕ\u0010È}é£\u000e°Å³Ô\u001e`\u0081¤";
                  var6 = "P\u0095Ï\u009a\u0088~v;Xý\u0092AP\u001cç{l5'òÈ\u00111mö\u009fXO²\u0096wÅ\u0010ÛÕ\u0010È}é£\u000e°Å³Ô\u001e`\u0081¤".length();
                  var3 = ' ';
                  var12 = -1;
            }

            var14 = var4.substring(++var12, var12 + var3);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 13204;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/vQ", var11);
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
         throw new RuntimeException("a/vQ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 28;
         case 1 -> 0;
         case 2 -> 26;
         case 3 -> 60;
         case 4 -> 27;
         case 5 -> 49;
         case 6 -> 25;
         case 7 -> 40;
         case 8 -> 46;
         case 9 -> 18;
         case 10 -> 63;
         case 11 -> 58;
         case 12 -> 48;
         case 13 -> 6;
         case 14 -> 39;
         case 15 -> 45;
         case 16 -> 47;
         case 17 -> 36;
         case 18 -> 19;
         case 19 -> 23;
         case 20 -> 55;
         case 21 -> 9;
         case 22 -> 53;
         case 23 -> 3;
         case 24 -> 37;
         case 25 -> 62;
         case 26 -> 34;
         case 27 -> 13;
         case 28 -> 61;
         case 29 -> 14;
         case 30 -> 32;
         case 31 -> 56;
         case 32 -> 59;
         case 33 -> 35;
         case 34 -> 2;
         case 35 -> 12;
         case 36 -> 16;
         case 37 -> 22;
         case 38 -> 54;
         case 39 -> 17;
         case 40 -> 43;
         case 41 -> 7;
         case 42 -> 5;
         case 43 -> 29;
         case 44 -> 52;
         case 45 -> 24;
         case 46 -> 15;
         case 47 -> 57;
         case 48 -> 44;
         case 49 -> 21;
         case 50 -> 51;
         case 51 -> 31;
         case 52 -> 11;
         case 53 -> 50;
         case 54 -> 4;
         case 55 -> 41;
         case 56 -> 42;
         case 57 -> 1;
         case 58 -> 20;
         case 59 -> 10;
         case 60 -> 8;
         case 61 -> 38;
         case 62 -> 33;
         default -> 30;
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

   private static void a() {
      e[0] = "h\u001cS\u001b";
      e[1] = long.class;
      g[1] = "java/lang/Long";
      e[2] = ":\u0014o[";
      e[3] = "^\u0011&\u0003";
      e[4] = boolean.class;
      g[4] = "java/lang/Boolean";
      e[5] = "imX]";
      e[6] = "\u0006U";
      e[7] = int.class;
      g[7] = "java/lang/Integer";
      e[8] = "$\n6;";
      e[9] = "fW";
      e[10] = void.class;
      g[10] = "java/lang/Void";
      e[11] = "^\u0012\u001dB";
      e[12] = "\u0010\u0012?}\u001eq\u001b\u001d.2ci\b\u001a'{";
      e[13] = "N\u000b\u000e }";
      e[14] = "D>A\u0013i3O1P\\\b=D:T\u0006";
      e[15] = "\u001dRv,\u0010T\t\u000frNE^q\u0011b,O\u001e\u0012W(t,";
      e[16] = "9n \u000f[\u0010n}c\u0011#F\u00006`J\u001c\u0016{6;\n\u001e/:0aH\u001aT:k!J#";
      e[17] = "\u0013Sw\u001ahqW\\(S\u00046.\u0010t\u001e<r@@uO:H\u0013Sw\u001ahqW\\(S\u0004";
      e[18] = "PP\u001a)|\r\u0014_E`\u0010[m\u001fW-+XT[Xrb";
      e[19] = ">\u007f2|z=*\"6\u001e\b(Rx!$x?(~:u&G";
      e[20] = "I^{C\u0012uF\u0018%\u0010x\u000by\u001coH\u001b{\u001aZ%\u0010x{\u0013\u0006~M@1\u0003\u0013,*\u00061\u001b\u0001%I@{Cb";
      e[21] = "\u0017@[A)9\u0003\u001d_#e${FL_o~\u0014E\u000eQ|C";
      e[22] = "<rfjM`ka%t5!\u0005n`pVof(*(5fglbj\n1t/|\u0012";
      e[23] = "\u001a|\u0013\u001b 9MoP\u0005Xt# \u001f\tf`\u001bu\u0002X<\u0006\u001c{P\u0012>a\u0012u\u001f\u0018X";
      e[24] = " ozR\u0003\u001042~0R\u00131;pK?[3mrQS\r=#+0\u0005\u0017vllJ\u0003\f'2\u0014";
      e[25] = "\u000eu{\u001bx;\u001a(\u007fy\u001aAY1i\u0003y.Zsg\u0010D?\u0018*vI'yRr\u0015\u0015y/\u0000to\u0001$+b";
      e[26] = "{/\r\u001b]o,<N\u0005%\u0014Bs\u0001\t\u001b6z&\u001cXAP";
      e[27] = "\u000eX\u0007y3&JWX0__3\u0017J}ds\nSE\"-";
      e[28] = "}8\u0010\u000f(<ie\u0014m^F,e\u0019\u001dy?w=\u0001Q\u0014}hy\u0004P{~*w\u0017mj<sfN\u000e,v+\u0005\u0012Pz$-\u007f\u0006\r~F";
      e[29] = " \u001e*r\u0016a4C.\u0010{\u001b \u001e*r\u0016a4C.";
      e[30] = "})\u0004\u0001L49&[H `9&R^[\rq$\u0004\\Aa'*J\u0005 7=a\u0005BZ1&0[:";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, vQ.class.getClassLoader());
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

      String var6 = g[var4];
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
            var12 = b(1004914853587951L, 0L);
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

      String var6 = g[var4];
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
            var23 = b(1004914853587951L, 0L);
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
            var23 = b(1004914853587951L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'L' && var8 != 'T' && var8 != 241 && var8 != 220) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 209) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 224) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'L') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'T') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 241) {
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
         throw new RuntimeException("a/vQ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
