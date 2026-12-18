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

public class rz extends r3 {
   private @Nullable n5 D;
   private long V;
   private String N;
   private static final long c = odd.EF(MethodHandles.lookup().lookupClass());
   private static final long[] d;
   private static final ConcurrentMap g;
   private static final Map i = new HashMap(13);
   private static final long j;
   private static final Object[] k = new Object[13];
   private static final String[] l = new String[13];

   public rz(bu var1) {
      long var2 = c ^ 130098594115409L;
      c<"f">(-1484128040069953519L, var2);
      int[] var10003 = new int[a<"u">(19814, 3447179227824613576L ^ var2)];
      var10003[0] = a<"u">(11341, 3159736944028518886L ^ var2);
      var10003[1] = a<"u">(1922, 7337884964188398112L ^ var2);
      var10003[2] = a<"u">(30271, 9097799589142090650L ^ var2);
      var10003[3] = a<"u">(4528, 516856801977414681L ^ var2);
      var10003[4] = a<"u">(1922, 7337884964188398112L ^ var2);
      var10003[5] = a<"u">(30271, 9097799589142090650L ^ var2);
      var10003[a<"u">(2191, 5250167210944998707L ^ var2)] = a<"u">(27648, 7154465694484351404L ^ var2);
      var10003[a<"u">(1449, 2932634649091710977L ^ var2)] = a<"u">(23734, 4606965002977933580L ^ var2);
      var10003[a<"u">(16952, 4847090347280656259L ^ var2)] = a<"u">(23912, 6159574056211183823L ^ var2);
      var10003[a<"u">(3053, 9046832368412307008L ^ var2)] = a<"u">(28719, 1388229051500287360L ^ var2);
      var10003[a<"u">(3470, 1930734104309868598L ^ var2)] = a<"u">(13452, 1120059661183422760L ^ var2);
      var10003[a<"u">(17279, 5193705235394586335L ^ var2)] = a<"u">(1922, 7337884964188398112L ^ var2);
      var10003[a<"u">(11722, 5869245574482659435L ^ var2)] = a<"u">(21231, 1777123104680638294L ^ var2);
      var10003[a<"u">(23008, 7784593395792968774L ^ var2)] = a<"u">(1922, 7337884964188398112L ^ var2);
      var10003[a<"u">(20275, 6917507875040094862L ^ var2)] = a<"u">(13452, 1120059661183422760L ^ var2);
      var10003[a<"u">(11863, 2827906819398503421L ^ var2)] = a<"u">(18929, 4637931592641801298L ^ var2);
      super(var1, N9.N(var10003));

      try {
         this.N = "";
         if (c<"f">(-1484457417532952973L, var2)) {
            c<"f">(new int[2], -1483964631479869347L, var2);
         }
      } catch (Pl var5) {
         throw c<"f">(var5, -1484018854077336984L, var2);
      }
   }

   @Override
   public CN5 n(cp var1) {
      return var1.B;
   }

   @Override
   public boolean z() {
      long var1 = c ^ 121567100702844L;
      long var10001 = var1 ^ 77696142920286L;
      int var3 = (int)((var1 ^ 77696142920286L) >>> 32);
      int var4 = (int)((var1 ^ 77696142920286L) << 32 >>> 40);
      int var5 = (int)(var10001 << 56 >>> 56);

      try {
         Object[] var10005 = new Object[]{null, null, Integer.valueOf((byte)var5)};
         var10005[1] = var4;
         var10005[0] = var3;
         if (this.S(var10005) != null) {
            return true;
         }
      } catch (Pl var6) {
         throw c<"f">(var6, -7761201387276694203L, var1);
      }

      return false;
   }

   @Override
   public void F(cp param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/rz.c J
      // 003: ldc2_w 32058879504713
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 58354835303275
      // 00d: lxor
      // 00e: dup2
      // 00f: bipush 32
      // 011: lushr
      // 012: l2i
      // 013: istore 4
      // 015: dup2
      // 016: bipush 32
      // 018: lshl
      // 019: bipush 40
      // 01b: lushr
      // 01c: l2i
      // 01d: istore 5
      // 01f: dup2
      // 020: bipush 56
      // 022: lshl
      // 023: bipush 56
      // 025: lushr
      // 026: l2i
      // 027: istore 6
      // 029: pop2
      // 02a: pop2
      // 02b: ldc2_w -756822356679453175
      // 02e: lload 2
      // 02f: invokedynamic f (JJ)[I bsm=a/rz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: aload 0
      // 035: iload 4
      // 037: iload 5
      // 039: iload 6
      // 03b: i2b
      // 03c: bipush 3
      // 03d: anewarray 145
      // 040: dup_x1
      // 041: swap
      // 042: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 045: bipush 2
      // 046: swap
      // 047: aastore
      // 048: dup_x1
      // 049: swap
      // 04a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 04d: bipush 1
      // 04e: swap
      // 04f: aastore
      // 050: dup_x1
      // 051: swap
      // 052: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 055: bipush 0
      // 056: swap
      // 057: aastore
      // 058: invokevirtual a/rz.S ([Ljava/lang/Object;)La/n5;
      // 05b: astore 8
      // 05d: astore 7
      // 05f: getstatic a/an.L La/mx;
      // 062: invokeinterface a/mx.B ()La/z1; 1
      // 067: astore 9
      // 069: aload 8
      // 06b: ifnull 080
      // 06e: aload 9
      // 070: ifnonnull 08b
      // 073: goto 080
      // 076: ldc2_w -756640137711981456
      // 079: lload 2
      // 07a: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/rz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: return
      // 081: ldc2_w -756640137711981456
      // 084: lload 2
      // 085: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/rz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: aload 8
      // 08d: invokevirtual a/n5.w0 ()La/mz;
      // 090: getfield a/mz.l D
      // 093: aload 9
      // 095: invokeinterface a/z1.v ()D 1
      // 09a: dsub
      // 09b: dstore 10
      // 09d: aload 7
      // 09f: aload 8
      // 0a1: invokevirtual a/n5.w0 ()La/mz;
      // 0a4: getfield a/mz.T D
      // 0a7: aload 9
      // 0a9: invokeinterface a/z1.I ()D 1
      // 0ae: dsub
      // 0af: dstore 12
      // 0b1: dload 10
      // 0b3: dload 10
      // 0b5: dmul
      // 0b6: dload 12
      // 0b8: dload 12
      // 0ba: dmul
      // 0bb: dadd
      // 0bc: invokestatic java/lang/Math.sqrt (D)D
      // 0bf: invokestatic java/lang/Math.round (D)J
      // 0c2: lstore 14
      // 0c4: ifnonnull 10d
      // 0c7: aload 8
      // 0c9: aload 0
      // 0ca: getfield a/rz.D La/n5;
      // 0cd: if_acmpne 0f4
      // 0d0: goto 0dd
      // 0d3: ldc2_w -756640137711981456
      // 0d6: lload 2
      // 0d7: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/rz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: lload 14
      // 0df: aload 0
      // 0e0: getfield a/rz.V J
      // 0e3: lcmp
      // 0e4: ifeq 11d
      // 0e7: goto 0f4
      // 0ea: ldc2_w -756640137711981456
      // 0ed: lload 2
      // 0ee: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/rz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: aload 0
      // 0f5: aload 8
      // 0f7: putfield a/rz.D La/n5;
      // 0fa: aload 0
      // 0fb: lload 14
      // 0fd: putfield a/rz.V J
      // 100: goto 10d
      // 103: ldc2_w -756640137711981456
      // 106: lload 2
      // 107: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/rz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: aload 0
      // 10e: aload 8
      // 110: invokevirtual a/n5.Zt ()Ljava/lang/String;
      // 113: lload 14
      // 115: invokedynamic makeConcatWithConstants (Ljava/lang/String;J)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 \u0001m" ]
      // 11a: putfield a/rz.N Ljava/lang/String;
      // 11d: dload 12
      // 11f: dload 10
      // 121: invokestatic a/wK.H (DD)D
      // 124: ldc2_w 57.2957763671875
      // 127: dmul
      // 128: d2f
      // 129: ldc 90.0
      // 12b: fsub
      // 12c: fstore 16
      // 12e: aload 1
      // 12f: getfield a/cp.B La/CNe;
      // 132: fload 16
      // 134: aload 9
      // 136: invokeinterface a/z1.a ()F 1
      // 13b: fsub
      // 13c: invokestatic a/wK.Y (F)F
      // 13f: aload 0
      // 140: getfield a/rz.N Ljava/lang/String;
      // 143: ldc 255.0
      // 145: ldc 170.0
      // 147: ldc 40.0
      // 149: invokestatic a/od.g (FFF)La/od;
      // 14c: invokevirtual a/CNe.D (FLjava/lang/String;La/od;)V
      // 14f: return
      // try (63 -> 67): 68 a/Pl
      // try (65 -> 73): 73 a/Pl
      // try (102 -> 107): 108 a/Pl
      // try (103 -> 117): 118 a/Pl
      // try (112 -> 128): 129 a/Pl
   }

   private @Nullable n5 S(Object[] var1) {
      int var2 = (Integer)var1[0];
      int var3 = (Integer)var1[2];
      int var4 = (Integer)var1[1];
      long var5 = ((long)var2 << 32 | (long)var4 << 40 >>> 32 | (long)var3 << 56 >>> 56) ^ c;
      long var7 = var5 ^ 22518699160658L;

      try {
         if (an.L.B() == null) {
            return null;
         }
      } catch (Pl var15) {
         throw c<"f">(var15, 6494357338569982767L, var5);
      }

      long var9 = aZ.P();
      Uv var11 = _P.w().m(Uv.class);
      U2 var12 = _P.w().m(U2.class);
      Ut var13 = _P.w().m(Ut.class);
      n5 var10002 = var11.M();
      Object[] var10006 = new Object[]{null, null, null, null, var7};
      var10006[3] = var9;
      var10006[2] = var10002;
      var10006[1] = var11;
      var10006[0] = null;
      n5 var14 = D(var10006);
      var10002 = var12.P();
      var10006 = new Object[]{null, null, null, null, var7};
      var10006[3] = var9;
      var10006[2] = var10002;
      var10006[1] = var12;
      var10006[0] = var14;
      var14 = D(var10006);
      var10002 = var13.i();
      var10006 = new Object[]{null, null, null, null, var7};
      var10006[3] = var9;
      var10006[2] = var10002;
      var10006[1] = var13;
      var10006[0] = var14;
      return D(var10006);
   }

   private static @Nullable n5 D(Object @Nullable [] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast a/n5
      // 07: astore 2
      // 08: dup
      // 09: bipush 3
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 4
      // 13: dup
      // 14: bipush 2
      // 15: aaload
      // 16: checkcast a/n5
      // 19: astore 1
      // 1a: dup
      // 1b: bipush 4
      // 1c: aaload
      // 1d: checkcast java/lang/Long
      // 20: invokevirtual java/lang/Long.longValue ()J
      // 23: lstore 6
      // 25: pop
      // 26: getstatic a/rz.c J
      // 29: lload 6
      // 2b: lxor
      // 2c: lstore 6
      // 2e: ldc2_w 3046152410107398448
      // 31: lload 6
      // 33: invokedynamic f (JJ)[I bsm=a/rz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: astore 8
      // 3a: aload 0
      // 3b: bipush 1
      // 3c: aaload
      // 3d: checkcast a/xC
      // 40: invokevirtual a/xC.L ()Z
      // 43: ifeq 87
      // 46: aload 1
      // 47: aload 8
      // 49: ifnonnull 96
      // 4c: goto 5a
      // 4f: ldc2_w 3046402180320146249
      // 52: lload 6
      // 54: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/rz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: ifnull 87
      // 5d: goto 6b
      // 60: ldc2_w 3046402180320146249
      // 63: lload 6
      // 65: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/rz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: lload 4
      // 6d: aload 1
      // 6e: invokevirtual a/n5.se ()J
      // 71: lsub
      // 72: getstatic a/rz.j J
      // 75: lcmp
      // 76: ifle 97
      // 79: goto 87
      // 7c: ldc2_w 3046402180320146249
      // 7f: lload 6
      // 81: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/rz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: aload 2
      // 88: goto 96
      // 8b: ldc2_w 3046402180320146249
      // 8e: lload 6
      // 90: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/rz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: athrow
      // 96: areturn
      // 97: aload 2
      // 98: aload 8
      // 9a: ifnonnull ea
      // 9d: ifnull db
      // a0: goto ae
      // a3: ldc2_w 3046402180320146249
      // a6: lload 6
      // a8: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/rz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: athrow
      // ae: aload 1
      // af: aload 8
      // b1: ifnonnull ea
      // b4: goto c2
      // b7: ldc2_w 3046402180320146249
      // ba: lload 6
      // bc: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/rz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1: athrow
      // c2: invokevirtual a/n5.se ()J
      // c5: aload 2
      // c6: invokevirtual a/n5.se ()J
      // c9: lcmp
      // ca: ifle ed
      // cd: goto db
      // d0: ldc2_w 3046402180320146249
      // d3: lload 6
      // d5: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/rz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // da: athrow
      // db: aload 1
      // dc: goto ea
      // df: ldc2_w 3046402180320146249
      // e2: lload 6
      // e4: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/rz.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e9: athrow
      // ea: goto ee
      // ed: aload 2
      // ee: areturn
      // try (32 -> 41): 42 a/Pl
      // try (38 -> 47): 48 a/Pl
      // try (46 -> 59): 60 a/Pl
      // try (52 -> 65): 66 a/Pl
      // try (71 -> 75): 76 a/Pl
      // try (74 -> 83): 84 a/Pl
      // try (80 -> 93): 94 a/Pl
      // try (88 -> 99): 100 a/Pl
   }

   static {
      d();
      long var5 = c ^ 12544345867797L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var13 = new long[22];
      int var10 = 0;
      String var11 = "89\u007fu\u008f|\nàs/;À\u001e\u0099¡\u001alÌÛWn\u008dq0¡&ã kA'å\u0095~\u0018\"A6m@Ã\u00817M4nÛ\u008c=éÿ\u0088fá'\u0090\u0085»j4èqDÛ\u0018\tOcå¨þI´a\u0098ù¼\u0089-3é?piÑÈÅ^Jù'ÈXV\u0004S\u008a(\u009dÛ\u009e;\bà\u008c\u0014\u008c±M}¿\u00ad\u0019m\u009f\u0092'Taz8´\u00989!\u008bw \f§\u000fCt\u008c6ö{û\u001a\"\u0085º²U#«\u0016\u0099ø©\u0011\u0099t(ôSÐ.\nÙ";
      int var12 = "89\u007fu\u008f|\nàs/;À\u001e\u0099¡\u001alÌÛWn\u008dq0¡&ã kA'å\u0095~\u0018\"A6m@Ã\u00817M4nÛ\u008c=éÿ\u0088fá'\u0090\u0085»j4èqDÛ\u0018\tOcå¨þI´a\u0098ù¼\u0089-3é?piÑÈÅ^Jù'ÈXV\u0004S\u008a(\u009dÛ\u009e;\bà\u008c\u0014\u008c±M}¿\u00ad\u0019m\u009f\u0092'Taz8´\u00989!\u008bw \f§\u000fCt\u008c6ö{û\u001a\"\u0085º²U#«\u0016\u0099ø©\u0011\u0099t(ôSÐ.\nÙ"
         .length();
      byte var9 = 0;

      label33:
      while (true) {
         int var10001 = var9;
         var9 += 8;
         byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
         long[] var19 = var13;
         var10001 = var10++;
         long var24 = (var14[0] & 255L) << 56
            | (var14[1] & 255L) << 48
            | (var14[2] & 255L) << 40
            | (var14[3] & 255L) << 32
            | (var14[4] & 255L) << 24
            | (var14[5] & 255L) << 16
            | (var14[6] & 255L) << 8
            | var14[7] & 255L;
         byte var28 = -1;

         while (true) {
            long var15 = var24;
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
            long var31 = (var17[0] & 255L) << 56
               | (var17[1] & 255L) << 48
               | (var17[2] & 255L) << 40
               | (var17[3] & 255L) << 32
               | (var17[4] & 255L) << 24
               | (var17[5] & 255L) << 16
               | (var17[6] & 255L) << 8
               | var17[7] & 255L;
            switch (var28) {
               case 0:
                  var19[var10001] = var31;
                  if (var9 >= var12) {
                     d = var13;
                     g = new ConcurrentHashMap();
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -7723048979553795720L;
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
                     j = var27;
                     return;
                  }
                  break;
               default:
                  var19[var10001] = var31;
                  if (var9 < var12) {
                     continue label33;
                  }

                  var11 = "\fí$xmÆuàMh\u0016H\u001c_ïM";
                  var12 = "\fí$xmÆuàMh\u0016H\u001c_ïM".length();
                  var9 = 0;
            }

            byte var22 = var9;
            var9 += 8;
            var14 = var11.substring(var22, var9).getBytes("ISO-8859-1");
            var19 = var13;
            var10001 = var10++;
            var24 = (var14[0] & 255L) << 56
               | (var14[1] & 255L) << 48
               | (var14[2] & 255L) << 40
               | (var14[3] & 255L) << 32
               | (var14[4] & 255L) << 24
               | (var14[5] & 255L) << 16
               | (var14[6] & 255L) << 8
               | var14[7] & 255L;
            var28 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20173;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = g.get(var14);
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
      long var5 = d[var3];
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
      Object[] var9 = (Object[])i.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            i.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/rz", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = g.putIfAbsent(var14, var17);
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

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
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
         throw new RuntimeException("a/rz" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      }

      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 39;
         case 1 -> 25;
         case 2 -> 55;
         case 3 -> 52;
         case 4 -> 10;
         case 5 -> 48;
         case 6 -> 20;
         case 7 -> 34;
         case 8 -> 29;
         case 9 -> 60;
         case 10 -> 57;
         case 11 -> 1;
         case 12 -> 44;
         case 13 -> 50;
         case 14 -> 16;
         case 15 -> 12;
         case 16 -> 24;
         case 17 -> 7;
         case 18 -> 9;
         case 19 -> 40;
         case 20 -> 41;
         case 21 -> 46;
         case 22 -> 13;
         case 23 -> 22;
         case 24 -> 62;
         case 25 -> 38;
         case 26 -> 2;
         case 27 -> 4;
         case 28 -> 23;
         case 29 -> 0;
         case 30 -> 30;
         case 31 -> 43;
         case 32 -> 33;
         case 33 -> 8;
         case 34 -> 17;
         case 35 -> 58;
         case 36 -> 45;
         case 37 -> 31;
         case 38 -> 53;
         case 39 -> 49;
         case 40 -> 26;
         case 41 -> 36;
         case 42 -> 21;
         case 43 -> 61;
         case 44 -> 56;
         case 45 -> 32;
         case 46 -> 59;
         case 47 -> 14;
         case 48 -> 5;
         case 49 -> 42;
         case 50 -> 28;
         case 51 -> 6;
         case 52 -> 3;
         case 53 -> 47;
         case 54 -> 15;
         case 55 -> 37;
         case 56 -> 11;
         case 57 -> 35;
         case 58 -> 51;
         case 59 -> 54;
         case 60 -> 19;
         case 61 -> 63;
         case 62 -> 18;
         default -> 27;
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

      l[var4] = new String(var13);
      return var4;
   }

   private static void d() {
      k[0] = "B3\u001f\u0014\u007f";
      k[1] = "\u0005G";
      k[2] = "o#\u0011=";
      k[3] = "p=m\u0010";
      k[4] = "\u0019P";
      k[5] = void.class;
      l[5] = "java/lang/Void";
      k[6] = "i<3'";
      k[7] = boolean.class;
      l[7] = "java/lang/Boolean";
      k[8] = "z\u0017?=gSq\u0018.r\u0006]z\u0013*(";
      k[9] = "yE\n\u0012\t\by[@nSor\tE\u0004N\r3Y\u0000\u000b1";
      k[10] = "V6\u001fMHK\u000fz\u0015X,\u001eo|\u001aKP\u0017\u001f7\u0002\u0017IwU,\u001dZL\u0007\u001e4AC,";
      k[11] = "UU[UPmUK\u0011)9\n^\u0019\u0014C\u0017h\u001fIQLh1\u001a\u0017\u0004\u0017\u0011zU\u0010\u0011)";
      k[12] = "l#\n~p (c\u000e;\u0001}Pg\\9g|>c_r8\u001d";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4], false, rz.class.getClassLoader());
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            k[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  k[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(599685829915484L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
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
            k[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(599685829915484L, 0L);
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
                  k[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(599685829915484L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 193 && var8 != 235 && var8 != 'q' && var8 != 229) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)k[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 194) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'f') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)k[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 193) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 235) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'q') {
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
         throw new RuntimeException("a/rz" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
