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

public class U8 extends xC {
   private final bN j;
   private final bN O;
   private final bN g;
   private final List<j5> q;
   private final Pw<Ld> r;
   private long s;
   private static final long a = odd.yC(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap h;
   private static final Map k;
   private static final long l;
   private static final Object[] n = new Object[7];
   private static final String[] o = new String[7];

   public U8() {
      long var1 = a ^ 98808377204379L;
      super(eu.B(b<"h">(30025, 5782544544971921280L ^ var1), false, zO.Z));
      int[] var10004 = new int[b<"h">(13600, 792490643034265552L ^ var1)];
      var10004[0] = b<"h">(23145, 1520485830627702968L ^ var1);
      var10004[1] = b<"h">(12208, 1494846075621559677L ^ var1);
      var10004[2] = b<"h">(31983, 1534462529349164585L ^ var1);
      var10004[3] = b<"h">(19581, 1619877879077088907L ^ var1);
      var10004[4] = b<"h">(23748, 1174748236434226707L ^ var1);
      var10004[5] = b<"h">(24904, 1041895159812621247L ^ var1);
      var10004[b<"h">(8102, 8998690141748985196L ^ var1)] = b<"h">(19581, 1619877879077088907L ^ var1);
      var10004[b<"h">(13619, 2567461101182932973L ^ var1)] = b<"h">(19773, 4622343949311455205L ^ var1);
      var10004[b<"h">(14868, 4490133610520107201L ^ var1)] = b<"h">(31225, 6266960694813694773L ^ var1);
      var10004[b<"h">(29812, 1494991628499523238L ^ var1)] = b<"h">(2087, 6887447419424467695L ^ var1);
      var10004[b<"h">(24671, 7168550653248766620L ^ var1)] = b<"h">(19581, 1619877879077088907L ^ var1);
      var10004[b<"h">(73, 6097833187842286269L ^ var1)] = b<"h">(23748, 1174748236434226707L ^ var1);
      var10004[b<"h">(24637, 1268467276746982136L ^ var1)] = b<"h">(16289, 3547669712389463418L ^ var1);
      var10004[b<"h">(5395, 1809429427120601041L ^ var1)] = b<"h">(12208, 1494846075621559677L ^ var1);
      var10004[b<"h">(31043, 5488352574336703367L ^ var1)] = b<"h">(594, 6694107114357514383L ^ var1);
      var10004[b<"h">(9892, 1847343015813694549L ^ var1)] = b<"h">(17276, 6422584120515895741L ^ var1);
      var10004[b<"h">(22440, 2423578408434120056L ^ var1)] = b<"h">(364, 1254058789291320231L ^ var1);
      var10004[b<"h">(21608, 786513265383126682L ^ var1)] = b<"h">(364, 1254058789291320231L ^ var1);
      var10004[b<"h">(27486, 3534961133703563650L ^ var1)] = b<"h">(19581, 1619877879077088907L ^ var1);
      var10004[b<"h">(11799, 6863072345763007693L ^ var1)] = b<"h">(17276, 6422584120515895741L ^ var1);
      var10004[b<"h">(5089, 6804590775360680225L ^ var1)] = b<"h">(2087, 6887447419424467695L ^ var1);
      this.j = new bN(this, N9.N(var10004)).N(1.0).j(1.0).B(15.0).F(8.0).P(a<"o">(31323, 7318323934417061012L ^ var1));
      var10004 = new int[b<"h">(31043, 5488352574336703367L ^ var1)];
      var10004[0] = b<"h">(5024, 5853204459841778041L ^ var1);
      var10004[1] = b<"h">(1601, 4281998623408841870L ^ var1);
      var10004[2] = b<"h">(17276, 6422584120515895741L ^ var1);
      var10004[3] = b<"h">(5863, 6289250626978837530L ^ var1);
      var10004[4] = b<"h">(14185, 6811237499303024061L ^ var1);
      var10004[5] = b<"h">(12208, 1494846075621559677L ^ var1);
      var10004[b<"h">(8102, 8998690141748985196L ^ var1)] = b<"h">(14185, 6811237499303024061L ^ var1);
      var10004[b<"h">(13619, 2567461101182932973L ^ var1)] = b<"h">(25590, 4861507246056472869L ^ var1);
      var10004[b<"h">(14868, 4490133610520107201L ^ var1)] = b<"h">(23748, 1174748236434226707L ^ var1);
      var10004[b<"h">(29812, 1494991628499523238L ^ var1)] = b<"h">(20640, 422623434598494830L ^ var1);
      var10004[b<"h">(24671, 7168550653248766620L ^ var1)] = b<"h">(12208, 1494846075621559677L ^ var1);
      var10004[b<"h">(73, 6097833187842286269L ^ var1)] = b<"h">(31983, 1534462529349164585L ^ var1);
      var10004[b<"h">(24637, 1268467276746982136L ^ var1)] = b<"h">(12208, 1494846075621559677L ^ var1);
      var10004[b<"h">(5395, 1809429427120601041L ^ var1)] = b<"h">(14185, 6811237499303024061L ^ var1);
      this.O = new bN(this, N9.N(var10004)).N(1.0).j(1.0).B(100.0).F(10.0);
      var10004 = new int[b<"h">(24637, 1268467276746982136L ^ var1)];
      var10004[0] = b<"h">(6332, 5486368476760439402L ^ var1);
      var10004[1] = b<"h">(17276, 6422584120515895741L ^ var1);
      var10004[2] = b<"h">(26937, 3212146785548405734L ^ var1);
      var10004[3] = b<"h">(23748, 1174748236434226707L ^ var1);
      var10004[4] = b<"h">(16289, 3547669712389463418L ^ var1);
      var10004[5] = b<"h">(12208, 1494846075621559677L ^ var1);
      var10004[b<"h">(8102, 8998690141748985196L ^ var1)] = b<"h">(594, 6694107114357514383L ^ var1);
      var10004[b<"h">(13619, 2567461101182932973L ^ var1)] = b<"h">(14185, 6811237499303024061L ^ var1);
      var10004[b<"h">(14868, 4490133610520107201L ^ var1)] = b<"h">(17276, 6422584120515895741L ^ var1);
      var10004[b<"h">(29812, 1494991628499523238L ^ var1)] = b<"h">(5863, 6289250626978837530L ^ var1);
      var10004[b<"h">(24671, 7168550653248766620L ^ var1)] = b<"h">(26406, 4009802960956556769L ^ var1);
      var10004[b<"h">(73, 6097833187842286269L ^ var1)] = b<"h">(19581, 1619877879077088907L ^ var1);
      this.g = new bN(this, N9.N(var10004)).N(1.0).j(1.0).B(128.0).F(32.0).P(a<"o">(4978, 524330135474171327L ^ var1));
      this.q = new ArrayList<>();
      this.r = Pw.U(a<"o">(31571, 3428376838742967711L ^ var1));
   }

   @Override
   public void W() {
      super.W();
      this.q.clear();
      this.r.A();
   }

   @EventHandler
   public void Z(YI param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/U8.a J
      // 03: ldc2_w 111704607007346
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 137200955444826
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 3925118867202114429
      // 14: lload 2
      // 15: invokedynamic k (JJ)[La/AY; bsm=a/U8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 6
      // 1c: aload 0
      // 1d: invokevirtual a/U8.k ()Z
      // 20: ifne 2e
      // 23: return
      // 24: ldc2_w 3924897703270339297
      // 27: lload 2
      // 28: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/U8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: aload 1
      // 2f: invokevirtual a/YI.i ()La/Iz;
      // 32: astore 7
      // 34: aload 6
      // 36: aload 7
      // 38: invokevirtual a/Iz.hl ()La/mz;
      // 3b: astore 8
      // 3d: getstatic a/an.L La/mx;
      // 40: invokeinterface a/mx.B ()La/z1; 1
      // 45: invokeinterface a/z1.f ()La/mz; 1
      // 4a: aload 8
      // 4c: invokevirtual a/mz.F (La/mz;)D
      // 4f: dstore 9
      // 51: ifnull b4
      // 54: dload 9
      // 56: aload 0
      // 57: getfield a/U8.g La/bN;
      // 5a: invokevirtual a/bN.O ()F
      // 5d: f2d
      // 5e: dcmpl
      // 5f: ifle 7a
      // 62: goto 6f
      // 65: ldc2_w 3924897703270339297
      // 68: lload 2
      // 69: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/U8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: return
      // 70: ldc2_w 3924897703270339297
      // 73: lload 2
      // 74: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/U8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: aload 0
      // 7b: getfield a/U8.q Ljava/util/List;
      // 7e: new a/j5
      // 81: dup
      // 82: aload 0
      // 83: dup
      // 84: getfield a/U8.s J
      // 87: dup2_x1
      // 88: lconst_1
      // 89: ladd
      // 8a: putfield a/U8.s J
      // 8d: lload 4
      // 8f: aload 7
      // 91: bipush 2
      // 92: anewarray 287
      // 95: dup_x1
      // 96: swap
      // 97: bipush 1
      // 98: swap
      // 99: aastore
      // 9a: dup_x2
      // 9b: dup_x2
      // 9c: pop
      // 9d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a0: bipush 0
      // a1: swap
      // a2: aastore
      // a3: invokestatic a/U8.f ([Ljava/lang/Object;)Ljava/lang/String;
      // a6: aload 8
      // a8: invokestatic java/lang/System.currentTimeMillis ()J
      // ab: invokespecial a/j5.<init> (JLjava/lang/String;La/mz;J)V
      // ae: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // b3: pop
      // b4: return
      // try (14 -> 18): 18 a/Pl
      // try (35 -> 43): 44 a/Pl
      // try (36 -> 49): 49 a/Pl
   }

   @EventHandler
   public void P(Y5 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/U8.a J
      // 003: ldc2_w 23304135724501
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 91471992415436
      // 00d: lxor
      // 00e: dup2
      // 00f: bipush 32
      // 011: lushr
      // 012: l2i
      // 013: istore 4
      // 015: dup2
      // 016: bipush 32
      // 018: lshl
      // 019: bipush 48
      // 01b: lushr
      // 01c: l2i
      // 01d: istore 5
      // 01f: dup2
      // 020: bipush 48
      // 022: lshl
      // 023: bipush 48
      // 025: lushr
      // 026: l2i
      // 027: istore 6
      // 029: pop2
      // 02a: pop2
      // 02b: ldc2_w -2747298603086844710
      // 02e: lload 2
      // 02f: invokedynamic k (JJ)[La/AY; bsm=a/U8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: astore 7
      // 036: aload 0
      // 037: aload 7
      // 039: ifnull 06b
      // 03c: invokevirtual a/U8.k ()Z
      // 03f: ifne 06a
      // 042: goto 04f
      // 045: ldc2_w -2747344193126122170
      // 048: lload 2
      // 049: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/U8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: aload 0
      // 050: getfield a/U8.q Ljava/util/List;
      // 053: invokeinterface java/util/List.clear ()V 1
      // 058: aload 0
      // 059: getfield a/U8.r La/Pw;
      // 05c: invokevirtual a/Pw.A ()V
      // 05f: return
      // 060: ldc2_w -2747344193126122170
      // 063: lload 2
      // 064: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/U8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: athrow
      // 06a: aload 0
      // 06b: getfield a/U8.j La/bN;
      // 06e: invokevirtual a/bN.c ()I
      // 071: i2l
      // 072: getstatic a/U8.l J
      // 075: lmul
      // 076: lstore 8
      // 078: aload 7
      // 07a: invokestatic java/lang/System.currentTimeMillis ()J
      // 07d: lstore 10
      // 07f: aload 0
      // 080: getfield a/U8.q Ljava/util/List;
      // 083: iload 4
      // 085: lload 10
      // 087: iload 5
      // 089: iload 6
      // 08b: lload 8
      // 08d: invokedynamic test (IJIIJ)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/U8.lambda$onTick$0 (IJIIJLa/j5;)Z, (La/j5;)Z ]
      // 092: invokeinterface java/util/List.removeIf (Ljava/util/function/Predicate;)Z 2
      // 097: pop
      // 098: aload 0
      // 099: getfield a/U8.q Ljava/util/List;
      // 09c: invokeinterface java/util/List.size ()I 1
      // 0a1: aload 0
      // 0a2: getfield a/U8.O La/bN;
      // 0a5: invokevirtual a/bN.c ()I
      // 0a8: isub
      // 0a9: istore 12
      // 0ab: ifnull 0e5
      // 0ae: iload 12
      // 0b0: ifle 0de
      // 0b3: goto 0c0
      // 0b6: ldc2_w -2747344193126122170
      // 0b9: lload 2
      // 0ba: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/U8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: athrow
      // 0c0: aload 0
      // 0c1: getfield a/U8.q Ljava/util/List;
      // 0c4: bipush 0
      // 0c5: iload 12
      // 0c7: invokeinterface java/util/List.subList (II)Ljava/util/List; 3
      // 0cc: invokeinterface java/util/List.clear ()V 1
      // 0d1: goto 0de
      // 0d4: ldc2_w -2747344193126122170
      // 0d7: lload 2
      // 0d8: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/U8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: aload 0
      // 0df: getfield a/U8.r La/Pw;
      // 0e2: invokevirtual a/Pw.f ()V
      // 0e5: aload 0
      // 0e6: getfield a/U8.q Ljava/util/List;
      // 0e9: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0ee: astore 13
      // 0f0: aload 13
      // 0f2: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0f7: ifeq 13a
      // 0fa: aload 13
      // 0fc: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 101: checkcast a/j5
      // 104: astore 14
      // 106: aload 0
      // 107: aload 7
      // 109: ifnull 13b
      // 10c: getfield a/U8.r La/Pw;
      // 10f: aload 14
      // 111: invokevirtual a/j5.wm ()J
      // 114: aload 14
      // 116: invokevirtual a/j5.aW ()La/mz;
      // 119: invokevirtual a/Pw.W (JLa/mz;)Ljava/lang/Object;
      // 11c: checkcast a/Ld
      // 11f: aload 14
      // 121: invokevirtual a/j5.U3 ()Ljava/lang/String;
      // 124: invokevirtual a/Ld.w (Ljava/lang/String;)La/Ld;
      // 127: pop
      // 128: aload 7
      // 12a: ifnonnull 0f0
      // 12d: goto 13a
      // 130: ldc2_w -2747344193126122170
      // 133: lload 2
      // 134: invokedynamic k (Ljava/lang/Object;JJ)La/Pl; bsm=a/U8.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: athrow
      // 13a: aload 0
      // 13b: getfield a/U8.r La/Pw;
      // 13e: invokevirtual a/Pw.L ()V
      // 141: return
      // try (33 -> 38): 39 a/Pl
      // try (36 -> 50): 50 a/Pl
      // try (82 -> 85): 86 a/Pl
      // try (83 -> 96): 97 a/Pl
      // try (115 -> 131): 132 a/Pl
   }

   private static String f(Object[] var0) {
      long var2 = (Long)var0[0];
      var2 = a ^ var2;
      return v_.F(
         ((Iz)var0[1])
            .kF()
            .E()
            .replace((char)b<"h">(23230, 5194073909683691251L ^ var2), (char)b<"h">(23748, 1174841067508242603L ^ var2))
            .replace((char)b<"h">(8148, 2867365849761373087L ^ var2), (char)b<"h">(23748, 1174841067508242603L ^ var2))
      );
   }

   static {
      a();
      long var16 = a ^ 94630244492376L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var16 << var19 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[3];
      int var23 = 0;
      String var22 = "Ðs\u008e¿é\u0098Îñ\u0084Ì\u0013\u0011\u0001¢ÝI Ô\u0080¬¼\u0005\\{\"ø\u0004\u009dn\u0097YÀ/!\u008cdÌlß\u000by\u001e,|h(C\u0000i\u0010ÝQ¡\u008a\u0005wE,\u001cÊÐlAy\\¿";
      int var24 = "Ðs\u008e¿é\u0098Îñ\u0084Ì\u0013\u0011\u0001¢ÝI Ô\u0080¬¼\u0005\\{\"ø\u0004\u009dn\u0097YÀ/!\u008cdÌlß\u000by\u001e,|h(C\u0000i\u0010ÝQ¡\u008a\u0005wE,\u001cÊÐlAy\\¿"
         .length();
      char var21 = 16;
      int var20 = -1;

      while (true) {
         byte[] var26 = var18.doFinal(var22.substring(++var20, var20 + var21).getBytes("ISO-8859-1"));
         String var37 = a(var26).intern();
         int var10001 = -1;
         var25[var23++] = var37;
         if ((var20 += var21) >= var24) {
            b = var25;
            c = new ConcurrentHashMap();
            k = new HashMap(13);
            Cipher var5;
            var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var6 = 1; var6 < 8; var6++) {
               var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var11 = new long[41];
            int var8 = 0;
            String var9 = "«q\u0004W-Þ\u009cm\r5\u009cÕMêÄïçpVBGS\u001doj¹¶Üø\u001cêék\u008d\u0006 µ<ºRtU\u0084¢Z\u009e°h~\u0001\u0006p@?Z\u0006S:.Eêãik£]f(¼\u008dÐ¨\u0082k:©§ÐÚâ\n\u0092MÎd\u00ad9\u009f_\u0001T8âUèÆÐg¬uX&r=o\u0012¿¤\u0016ßkÎ\u0090\\ï\u0006H~\u008eåWu8ÿã|. \u008f\u0016urª\u0098¤\u0005¨\u0015@ûâ¨\u008c« Ù ^þ\u000b\u008dÃ\n\u0002\\Wé6ÄXô\u001a\b\u0094A¦¸I¡±¥YÁ\u009cL\u008e\u009cY8Ìz®¼\u0098¶ [\u008a»\u000bXÉ\t\u008e?\f\u000e\u0097=\u0019TÌ\u0091mÿVÚ³Ï§¤\u0091\u0087ZGÈSGXd|ª\u0089RÃñáZýåÑ-z]\u001bú0\u0087R\u0001J}8w\u0015^C\u008emXò¼C9}\u0010\"W\u0018Ä1ÓR\u009a¶nJùÅ;u}~ÛJ×ÑÀw\u0014FK=Ü/ @I0,Â\u0000!oJrug\u009d\u008f ß\u009bÍ\u0086²K\u001cVÿ\u001f\u0016";
            int var10 = "«q\u0004W-Þ\u009cm\r5\u009cÕMêÄïçpVBGS\u001doj¹¶Üø\u001cêék\u008d\u0006 µ<ºRtU\u0084¢Z\u009e°h~\u0001\u0006p@?Z\u0006S:.Eêãik£]f(¼\u008dÐ¨\u0082k:©§ÐÚâ\n\u0092MÎd\u00ad9\u009f_\u0001T8âUèÆÐg¬uX&r=o\u0012¿¤\u0016ßkÎ\u0090\\ï\u0006H~\u008eåWu8ÿã|. \u008f\u0016urª\u0098¤\u0005¨\u0015@ûâ¨\u008c« Ù ^þ\u000b\u008dÃ\n\u0002\\Wé6ÄXô\u001a\b\u0094A¦¸I¡±¥YÁ\u009cL\u008e\u009cY8Ìz®¼\u0098¶ [\u008a»\u000bXÉ\t\u008e?\f\u000e\u0097=\u0019TÌ\u0091mÿVÚ³Ï§¤\u0091\u0087ZGÈSGXd|ª\u0089RÃñáZýåÑ-z]\u001bú0\u0087R\u0001J}8w\u0015^C\u008emXò¼C9}\u0010\"W\u0018Ä1ÓR\u009a¶nJùÅ;u}~ÛJ×ÑÀw\u0014FK=Ü/ @I0,Â\u0000!oJrug\u009d\u008f ß\u009bÍ\u0086²K\u001cVÿ\u001f\u0016"
               .length();
            byte var7 = 0;

            label42:
            while (true) {
               var10001 = var7;
               var7 += 8;
               byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
               long[] var30 = var11;
               var10001 = var8++;
               long var40 = (var12[0] & 255L) << 56
                  | (var12[1] & 255L) << 48
                  | (var12[2] & 255L) << 40
                  | (var12[3] & 255L) << 32
                  | (var12[4] & 255L) << 24
                  | (var12[5] & 255L) << 16
                  | (var12[6] & 255L) << 8
                  | var12[7] & 255L;
               byte var45 = -1;

               while (true) {
                  long var13 = var40;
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
                  long var48 = (var15[0] & 255L) << 56
                     | (var15[1] & 255L) << 48
                     | (var15[2] & 255L) << 40
                     | (var15[3] & 255L) << 32
                     | (var15[4] & 255L) << 24
                     | (var15[5] & 255L) << 16
                     | (var15[6] & 255L) << 8
                     | var15[7] & 255L;
                  switch (var45) {
                     case 0:
                        var30[var10001] = var48;
                        if (var7 >= var10) {
                           f = var11;
                           h = new ConcurrentHashMap();
                           Cipher var0;
                           var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                           var10002 = SecretKeyFactory.getInstance("DES");
                           var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                           for (int var1 = 1; var1 < 8; var1++) {
                              var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
                           }

                           var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                           long var2 = 175677017157046715L;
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
                           long var43 = (var4[0] & 255L) << 56
                              | (var4[1] & 255L) << 48
                              | (var4[2] & 255L) << 40
                              | (var4[3] & 255L) << 32
                              | (var4[4] & 255L) << 24
                              | (var4[5] & 255L) << 16
                              | (var4[6] & 255L) << 8
                              | var4[7] & 255L;
                           byte var36 = -1;
                           l = var43;
                           return;
                        }
                        break;
                     default:
                        var30[var10001] = var48;
                        if (var7 < var10) {
                           continue label42;
                        }

                        var9 = "T¶¨Ub&\u0099\u0095 ¢\u0085á\u0010£À'";
                        var10 = "T¶¨Ub&\u0099\u0095 ¢\u0085á\u0010£À'".length();
                        var7 = 0;
                  }

                  byte var35 = var7;
                  var7 += 8;
                  var12 = var9.substring(var35, var7).getBytes("ISO-8859-1");
                  var30 = var11;
                  var10001 = var8++;
                  var40 = (var12[0] & 255L) << 56
                     | (var12[1] & 255L) << 48
                     | (var12[2] & 255L) << 40
                     | (var12[3] & 255L) << 32
                     | (var12[4] & 255L) << 24
                     | (var12[5] & 255L) << 16
                     | (var12[6] & 255L) << 8
                     | var12[7] & 255L;
                  var45 = 0;
               }
            }
         }

         var21 = var22.charAt(var20);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 13405;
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
         throw new RuntimeException("a/U8", var11);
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
         throw new RuntimeException("a/U8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10309;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = h.get(var14);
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
      long var5 = f[var3];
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
      Object[] var9 = (Object[])k.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            k.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/U8", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = h.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/U8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (o[var4] != null) {
         return var4;
      }

      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 43;
         case 1 -> 59;
         case 2 -> 44;
         case 3 -> 47;
         case 4 -> 28;
         case 5 -> 12;
         case 6 -> 35;
         case 7 -> 25;
         case 8 -> 6;
         case 9 -> 4;
         case 10 -> 30;
         case 11 -> 16;
         case 12 -> 46;
         case 13 -> 11;
         case 14 -> 61;
         case 15 -> 17;
         case 16 -> 23;
         case 17 -> 2;
         case 18 -> 50;
         case 19 -> 14;
         case 20 -> 13;
         case 21 -> 55;
         case 22 -> 29;
         case 23 -> 40;
         case 24 -> 26;
         case 25 -> 32;
         case 26 -> 15;
         case 27 -> 0;
         case 28 -> 60;
         case 29 -> 52;
         case 30 -> 5;
         case 31 -> 58;
         case 32 -> 3;
         case 33 -> 27;
         case 34 -> 54;
         case 35 -> 39;
         case 36 -> 8;
         case 37 -> 56;
         case 38 -> 51;
         case 39 -> 9;
         case 40 -> 1;
         case 41 -> 38;
         case 42 -> 7;
         case 43 -> 21;
         case 44 -> 24;
         case 45 -> 48;
         case 46 -> 34;
         case 47 -> 20;
         case 48 -> 49;
         case 49 -> 10;
         case 50 -> 31;
         case 51 -> 36;
         case 52 -> 57;
         case 53 -> 19;
         case 54 -> 42;
         case 55 -> 62;
         case 56 -> 18;
         case 57 -> 63;
         case 58 -> 41;
         case 59 -> 53;
         case 60 -> 45;
         case 61 -> 22;
         case 62 -> 33;
         default -> 37;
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

      o[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      n[0] = "H\u0014+5";
      n[1] = "\\RS\u001flD<";
      n[2] = "\\M4>";
      n[3] = "\u000e)%]";
      n[4] = "0hG8l\u0010;gVw\r\u001e0lR-";
      n[5] = "5VyV)*iV?NLr\f\u0010&X}p4\u00127\u000f#\u001b6I+\u0007'#4X|YL";
      n[6] = "Wy(;\u001bn\u0017?/W*\u000bT;82\by\u0001~4la";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = n[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(o[var4], false, U8.class.getClassLoader());
            n[var4] = var5;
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
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = o[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            n[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  n[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(334541376059434L, 0L);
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
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = o[var4];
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
            n[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(334541376059434L, 0L);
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
                  n[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(334541376059434L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 195 && var8 != 'j' && var8 != 's' && var8 != 214) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)n[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 234) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'k') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)n[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 195) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'j') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 's') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/U8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
