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
import org.jspecify.annotations.Nullable;

public class up extends xC {
   private final bN c;
   private final bN g;
   private final List<KE> L;
   private final Pw<Ld> r;
   private long k;
   private @Nullable mt D;
   private static final long a = odd.GB(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap d;
   private static final Map f = new HashMap(13);
   private static final long[] h;
   private static final ConcurrentMap j;
   private static final Map l;
   private static final long n;
   private static final Object[] o = new Object[7];
   private static final String[] p = new String[7];

   public up() {
      long var1 = a ^ 129345818445024L;
      super(eu.B(b<"i">(16055, 2586026957104057150L ^ var1), false, zO.Z));
      int[] var10004 = new int[b<"i">(32222, 599565693594421354L ^ var1)];
      var10004[0] = b<"i">(5670, 6346941260394570631L ^ var1);
      var10004[1] = b<"i">(12350, 221088478327113100L ^ var1);
      var10004[2] = b<"i">(30803, 896236860626882028L ^ var1);
      var10004[3] = b<"i">(21910, 913620705593745470L ^ var1);
      var10004[4] = b<"i">(2685, 7770419310819196919L ^ var1);
      var10004[5] = b<"i">(1096, 3417778361509360115L ^ var1);
      var10004[b<"i">(3761, 6194450721491925773L ^ var1)] = b<"i">(21910, 913620705593745470L ^ var1);
      var10004[b<"i">(24519, 5207613713686391405L ^ var1)] = b<"i">(18056, 7219265841444254518L ^ var1);
      var10004[b<"i">(471, 496337256345547885L ^ var1)] = b<"i">(5635, 6387388287707292577L ^ var1);
      var10004[b<"i">(28977, 2815393960466269330L ^ var1)] = b<"i">(18003, 851389372140483563L ^ var1);
      var10004[b<"i">(21217, 294969357316187978L ^ var1)] = b<"i">(21910, 913620705593745470L ^ var1);
      var10004[b<"i">(12550, 8980325641507243149L ^ var1)] = b<"i">(2685, 7770419310819196919L ^ var1);
      var10004[b<"i">(19903, 6519645274192476174L ^ var1)] = b<"i">(27664, 105185132848929187L ^ var1);
      var10004[b<"i">(21356, 7400868736181724869L ^ var1)] = b<"i">(12350, 221088478327113100L ^ var1);
      var10004[b<"i">(6240, 6249945384990256576L ^ var1)] = b<"i">(10609, 1597685666974997726L ^ var1);
      var10004[b<"i">(8670, 2731278999600862311L ^ var1)] = b<"i">(25001, 7635369672403407887L ^ var1);
      var10004[b<"i">(14844, 4289174115945417809L ^ var1)] = b<"i">(15244, 7895086424002203195L ^ var1);
      var10004[b<"i">(32209, 3212475861727561845L ^ var1)] = b<"i">(15244, 7895086424002203195L ^ var1);
      var10004[b<"i">(7342, 3320325331565914406L ^ var1)] = b<"i">(21910, 913620705593745470L ^ var1);
      var10004[b<"i">(6767, 1466301567556595649L ^ var1)] = b<"i">(25001, 7635369672403407887L ^ var1);
      var10004[b<"i">(27642, 1798290056329846351L ^ var1)] = b<"i">(18003, 851389372140483563L ^ var1);
      this.c = new bN(this, N9.N(var10004)).N(1.0).j(1.0).B(15.0).F(8.0).P(a<"y">(24890, 3427619257328512388L ^ var1));
      var10004 = new int[b<"i">(6240, 6249945384990256576L ^ var1)];
      var10004[0] = b<"i">(6655, 657931910584872009L ^ var1);
      var10004[1] = b<"i">(13103, 4936932775082722975L ^ var1);
      var10004[2] = b<"i">(25001, 7635369672403407887L ^ var1);
      var10004[3] = b<"i">(19921, 2162243070186256500L ^ var1);
      var10004[4] = b<"i">(21473, 7360233780679665222L ^ var1);
      var10004[5] = b<"i">(12350, 221088478327113100L ^ var1);
      var10004[b<"i">(3761, 6194450721491925773L ^ var1)] = b<"i">(21473, 7360233780679665222L ^ var1);
      var10004[b<"i">(24519, 5207613713686391405L ^ var1)] = b<"i">(13497, 8075634358387212548L ^ var1);
      var10004[b<"i">(471, 496337256345547885L ^ var1)] = b<"i">(2685, 7770419310819196919L ^ var1);
      var10004[b<"i">(28977, 2815393960466269330L ^ var1)] = b<"i">(4635, 2463801267765847991L ^ var1);
      var10004[b<"i">(21217, 294969357316187978L ^ var1)] = b<"i">(12350, 221088478327113100L ^ var1);
      var10004[b<"i">(12550, 8980325641507243149L ^ var1)] = b<"i">(30803, 896236860626882028L ^ var1);
      var10004[b<"i">(19903, 6519645274192476174L ^ var1)] = b<"i">(12350, 221088478327113100L ^ var1);
      var10004[b<"i">(21356, 7400868736181724869L ^ var1)] = b<"i">(21473, 7360233780679665222L ^ var1);
      this.g = new bN(this, N9.N(var10004)).N(1.0).j(1.0).B(100.0).F(10.0);
      this.L = new ArrayList<>();
      this.r = Pw.U(a<"y">(32423, 1931436167177974296L ^ var1));
   }

   @Override
   public void W() {
      super.W();
      this.L.clear();
      this.r.A();
   }

   @EventHandler
   public void z(Y5 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/up.a J
      // 003: ldc2_w 111413628633178
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 63129156680925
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
      // 02a: dup2
      // 02b: ldc2_w 77173230300542
      // 02e: lxor
      // 02f: lstore 7
      // 031: pop2
      // 032: ldc2_w 5750785946457714624
      // 035: lload 2
      // 036: invokedynamic E (JJ)[Ljava/lang/String; bsm=a/up.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: astore 9
      // 03d: aload 0
      // 03e: aload 9
      // 040: ifnonnull 072
      // 043: invokevirtual a/up.k ()Z
      // 046: ifne 071
      // 049: goto 056
      // 04c: ldc2_w 5750586373909021631
      // 04f: lload 2
      // 050: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/up.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: athrow
      // 056: aload 0
      // 057: getfield a/up.L Ljava/util/List;
      // 05a: invokeinterface java/util/List.clear ()V 1
      // 05f: aload 0
      // 060: getfield a/up.r La/Pw;
      // 063: invokevirtual a/Pw.A ()V
      // 066: return
      // 067: ldc2_w 5750586373909021631
      // 06a: lload 2
      // 06b: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/up.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: aload 0
      // 072: getfield a/up.c La/bN;
      // 075: invokevirtual a/bN.c ()I
      // 078: i2l
      // 079: getstatic a/up.n J
      // 07c: lmul
      // 07d: lstore 10
      // 07f: invokestatic java/lang/System.currentTimeMillis ()J
      // 082: lstore 12
      // 084: aload 0
      // 085: getfield a/up.L Ljava/util/List;
      // 088: iload 4
      // 08a: lload 12
      // 08c: iload 5
      // 08e: i2c
      // 08f: lload 10
      // 091: iload 6
      // 093: i2c
      // 094: invokedynamic test (IJCJC)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/up.lambda$onTick$0 (IJCJCLa/KE;)Z, (La/KE;)Z ]
      // 099: invokeinterface java/util/List.removeIf (Ljava/util/function/Predicate;)Z 2
      // 09e: pop
      // 09f: aload 0
      // 0a0: getfield a/up.L Ljava/util/List;
      // 0a3: invokeinterface java/util/List.size ()I 1
      // 0a8: aload 0
      // 0a9: getfield a/up.g La/bN;
      // 0ac: invokevirtual a/bN.c ()I
      // 0af: isub
      // 0b0: istore 14
      // 0b2: iload 14
      // 0b4: ifle 0d5
      // 0b7: aload 0
      // 0b8: getfield a/up.L Ljava/util/List;
      // 0bb: bipush 0
      // 0bc: iload 14
      // 0be: invokeinterface java/util/List.subList (II)Ljava/util/List; 3
      // 0c3: invokeinterface java/util/List.clear ()V 1
      // 0c8: goto 0d5
      // 0cb: ldc2_w 5750586373909021631
      // 0ce: lload 2
      // 0cf: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/up.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: aload 0
      // 0d6: lload 7
      // 0d8: bipush 1
      // 0d9: anewarray 286
      // 0dc: dup_x2
      // 0dd: dup_x2
      // 0de: pop
      // 0df: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e2: bipush 0
      // 0e3: swap
      // 0e4: aastore
      // 0e5: invokevirtual a/up.o ([Ljava/lang/Object;)La/mt;
      // 0e8: astore 15
      // 0ea: aload 0
      // 0eb: getfield a/up.r La/Pw;
      // 0ee: invokevirtual a/Pw.f ()V
      // 0f1: aload 0
      // 0f2: getfield a/up.L Ljava/util/List;
      // 0f5: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0fa: astore 16
      // 0fc: aload 16
      // 0fe: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 103: ifeq 143
      // 106: aload 16
      // 108: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 10d: checkcast a/KE
      // 110: astore 17
      // 112: aload 0
      // 113: aload 9
      // 115: ifnonnull 144
      // 118: getfield a/up.r La/Pw;
      // 11b: aload 17
      // 11d: invokevirtual a/KE.IH ()J
      // 120: aload 17
      // 122: invokevirtual a/KE.os ()La/mz;
      // 125: invokevirtual a/Pw.W (JLa/mz;)Ljava/lang/Object;
      // 128: checkcast a/Ld
      // 12b: aload 15
      // 12d: invokevirtual a/Ld.m (La/mt;)La/Ld;
      // 130: pop
      // 131: aload 9
      // 133: ifnull 0fc
      // 136: goto 143
      // 139: ldc2_w 5750586373909021631
      // 13c: lload 2
      // 13d: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/up.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: athrow
      // 143: aload 0
      // 144: getfield a/up.r La/Pw;
      // 147: invokevirtual a/Pw.L ()V
      // 14a: return
      // try (37 -> 42): 43 a/Pl
      // try (40 -> 54): 54 a/Pl
      // try (87 -> 95): 96 a/Pl
      // try (127 -> 142): 143 a/Pl
   }

   @EventHandler
   public void O(JC param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/up.a J
      // 03: ldc2_w 128521412621849
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 8758926154771765635
      // 0b: lload 2
      // 0c: invokedynamic E (JJ)[Ljava/lang/String; bsm=a/up.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 1
      // 12: invokevirtual a/JC.x ()La/SI;
      // 15: astore 6
      // 17: astore 4
      // 19: aload 6
      // 1b: aload 4
      // 1d: ifnonnull 42
      // 20: instanceof a/ff
      // 23: ifeq 87
      // 26: goto 33
      // 29: ldc2_w 8758725440596325884
      // 2c: lload 2
      // 2d: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/up.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: aload 6
      // 35: goto 42
      // 38: ldc2_w 8758725440596325884
      // 3b: lload 2
      // 3c: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/up.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: checkcast a/ff
      // 45: astore 5
      // 47: aload 5
      // 49: invokeinterface a/ff.c ()La/CND; 1
      // 4e: getstatic a/li.v La/CND;
      // 51: if_acmpne 87
      // 54: aload 0
      // 55: getfield a/up.L Ljava/util/List;
      // 58: new a/KE
      // 5b: dup
      // 5c: aload 0
      // 5d: dup
      // 5e: getfield a/up.k J
      // 61: dup2_x1
      // 62: lconst_1
      // 63: ladd
      // 64: putfield a/up.k J
      // 67: aload 5
      // 69: invokeinterface a/ff.f ()La/mz; 1
      // 6e: invokestatic java/lang/System.currentTimeMillis ()J
      // 71: invokespecial a/KE.<init> (JLa/mz;J)V
      // 74: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 79: pop
      // 7a: goto 87
      // 7d: ldc2_w 8758725440596325884
      // 80: lload 2
      // 81: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/up.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: return
      // try (11 -> 16): 17 a/Pl
      // try (14 -> 22): 23 a/Pl
      // try (29 -> 50): 51 a/Pl
   }

   private mt o(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      String[] var10000 = c<"E">(7864891318880144683L, var2);
      mt var5 = this.D;
      String[] var4 = var10000;

      try {
         if (var4 != null) {
            return var5;
         }

         if (var5 != null) {
            return var5;
         }
      } catch (Pl var6) {
         throw c<"E">(var6, 7864831359678718292L, var2);
      }

      var5 = new mt(ia.N().J().F(LC.M9));
      this.D = var5;
      return var5;
   }

   static {
      a();
      long var16 = a ^ 80677448450505L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var16 << var19 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[2];
      int var23 = 0;
      String var22 = "ÝK+\u000f\u0097|¼41\u0099¾<\u009aÌpÚ\u0018ùÊ,_6\u009fÓ\u009f?í\u008a~\u0015\u00006(¡*\u0098 X\u009d\u0003\u009d";
      int var24 = "ÝK+\u000f\u0097|¼41\u0099¾<\u009aÌpÚ\u0018ùÊ,_6\u009fÓ\u009f?í\u008a~\u0015\u00006(¡*\u0098 X\u009d\u0003\u009d".length();
      char var21 = 16;
      int var20 = -1;

      while (true) {
         byte[] var26 = var18.doFinal(var22.substring(++var20, var20 + var21).getBytes("ISO-8859-1"));
         String var37 = a(var26).intern();
         int var10001 = -1;
         var25[var23++] = var37;
         if ((var20 += var21) >= var24) {
            b = var25;
            d = new ConcurrentHashMap();
            l = new HashMap(13);
            Cipher var5;
            var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var6 = 1; var6 < 8; var6++) {
               var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var11 = new long[36];
            int var8 = 0;
            String var9 = "\u0087\u001e¢Co*\u008ammhQÍ\u000f\u0013\u00028¯·¤54\rN[\u0092Ä(\u0003i\u0095Wns\u0007/êAËÐ\u0000[\"KÏâØ §lM-¨ì#\u0016òò\u0007Ì\u0012µÑ\u008dZ-õì\u0091\u0096@é\u0007fgõ\u008a\u00175ióÐÐ\u0099\u0001Ø\u0097\u0087\u0001\u0098RòE\u0095\u000fx\u0083f\u000e\u008f¬Ôc\u001fÙtõYÄì\u001e\u0011z¢RÐ\u00adJôcÎq6µÇ\u0000¥2\u000bè\u0001Á²KÐQ\u0010ÏÁ\u0095Vð¿\u008eøÞ\u008d>ª\u0006oãª¿\u0017\u0003@\rìè#ÌöEååã\u007fGZ =z¯\u0093LnÔÔÑÍ\u0097\r0Ê?+ÜJpänÞ]µ\u0003ìaSµ\u0083h\u008aôIìJàc³\u0097*ÌB\u0010\u0000\u0004¥Ê\u0091Sª¹zÓFw\u0091\u0085XR£¡Wòï¬\u0012Qñ\u009e\u0099/Ô\u0004û\u0086\u0018%¬;\u0019Z`\u008dë\u008eØ\u00adP7è9äé\u0010B§fÒÎ\u009b\u001c";
            int var10 = "\u0087\u001e¢Co*\u008ammhQÍ\u000f\u0013\u00028¯·¤54\rN[\u0092Ä(\u0003i\u0095Wns\u0007/êAËÐ\u0000[\"KÏâØ §lM-¨ì#\u0016òò\u0007Ì\u0012µÑ\u008dZ-õì\u0091\u0096@é\u0007fgõ\u008a\u00175ióÐÐ\u0099\u0001Ø\u0097\u0087\u0001\u0098RòE\u0095\u000fx\u0083f\u000e\u008f¬Ôc\u001fÙtõYÄì\u001e\u0011z¢RÐ\u00adJôcÎq6µÇ\u0000¥2\u000bè\u0001Á²KÐQ\u0010ÏÁ\u0095Vð¿\u008eøÞ\u008d>ª\u0006oãª¿\u0017\u0003@\rìè#ÌöEååã\u007fGZ =z¯\u0093LnÔÔÑÍ\u0097\r0Ê?+ÜJpänÞ]µ\u0003ìaSµ\u0083h\u008aôIìJàc³\u0097*ÌB\u0010\u0000\u0004¥Ê\u0091Sª¹zÓFw\u0091\u0085XR£¡Wòï¬\u0012Qñ\u009e\u0099/Ô\u0004û\u0086\u0018%¬;\u0019Z`\u008dë\u008eØ\u00adP7è9äé\u0010B§fÒÎ\u009b\u001c"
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
                           h = var11;
                           j = new ConcurrentHashMap();
                           Cipher var0;
                           var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                           var10002 = SecretKeyFactory.getInstance("DES");
                           var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                           for (int var1 = 1; var1 < 8; var1++) {
                              var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
                           }

                           var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                           long var2 = -4962873517607146547L;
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
                           n = var43;
                           return;
                        }
                        break;
                     default:
                        var30[var10001] = var48;
                        if (var7 < var10) {
                           continue label42;
                        }

                        var9 = "và\u0006'ªÕ;\u00838\u008ccÜ\u0017Ñ\u0011¡";
                        var10 = "và\u0006'ªÕ;\u00838\u008ccÜ\u0017Ñ\u0011¡".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18379;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = d.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])f.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/up", var11);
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
      var10000 = d.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/up" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16092;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = j.get(var14);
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
      long var5 = h[var3];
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
      Object[] var9 = (Object[])l.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            l.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/up", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = j.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/up" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (p[var4] != null) {
         return var4;
      }

      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 18;
         case 1 -> 17;
         case 2 -> 56;
         case 3 -> 30;
         case 4 -> 16;
         case 5 -> 10;
         case 6 -> 39;
         case 7 -> 48;
         case 8 -> 51;
         case 9 -> 2;
         case 10 -> 9;
         case 11 -> 45;
         case 12 -> 37;
         case 13 -> 61;
         case 14 -> 62;
         case 15 -> 8;
         case 16 -> 24;
         case 17 -> 43;
         case 18 -> 49;
         case 19 -> 14;
         case 20 -> 57;
         case 21 -> 12;
         case 22 -> 44;
         case 23 -> 11;
         case 24 -> 0;
         case 25 -> 4;
         case 26 -> 19;
         case 27 -> 55;
         case 28 -> 13;
         case 29 -> 26;
         case 30 -> 15;
         case 31 -> 63;
         case 32 -> 42;
         case 33 -> 21;
         case 34 -> 31;
         case 35 -> 52;
         case 36 -> 47;
         case 37 -> 38;
         case 38 -> 53;
         case 39 -> 22;
         case 40 -> 32;
         case 41 -> 36;
         case 42 -> 20;
         case 43 -> 58;
         case 44 -> 35;
         case 45 -> 50;
         case 46 -> 23;
         case 47 -> 25;
         case 48 -> 60;
         case 49 -> 27;
         case 50 -> 1;
         case 51 -> 3;
         case 52 -> 46;
         case 53 -> 6;
         case 54 -> 28;
         case 55 -> 40;
         case 56 -> 29;
         case 57 -> 7;
         case 58 -> 5;
         case 59 -> 54;
         case 60 -> 34;
         case 61 -> 41;
         case 62 -> 33;
         default -> 59;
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

      p[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      o[0] = "V\u00059I";
      o[1] = "4/N\u0014";
      o[2] = "\u00126\u0018u";
      o[3] = "\u001e1\f}\u000e]k\u0011\u0007r\u001f\u0012\u0016\t\u0014u\u0016[~";
      o[4] = "\u0018GGck[\u0013HV,\nU\u0018CRv";
      o[5] = "s\u001e\u001d<9\u0012$\u0000[Plmo\u0014[.\u007f\u000bz\u0006\u0017Pu\u001d\"\u001a\u001c6`\u000fnd";
      o[6] = "|\n\u0012(}\u001cu\u0010\u0011,\u0012\u0002ET\u0007?l\u00007\u0004\u000b/#a";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = o[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(p[var4], false, up.class.getClassLoader());
            o[var4] = var5;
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
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = p[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            o[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  o[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(317954760473706L, 0L);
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
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = p[var4];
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
            o[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(317954760473706L, 0L);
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
                  o[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(317954760473706L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'm' && var8 != 'P' && var8 != 'k' && var8 != 'T') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)o[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'u') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'E') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)o[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'm') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'P') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'k') {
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
         throw new RuntimeException("a/up" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
