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
import java.util.Locale;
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

public abstract class UV extends UI<d0> {
   protected final bu D;
   private final List<sc> G;
   private int W;
   private static AY[] L;
   private static final long c = odd.xH(MethodHandles.lookup().lookupClass());
   private static final String f;
   private static final long[] r;
   private static final ConcurrentMap t;
   private static final Map u;
   private static final Object[] A = new Object[9];
   private static final String[] C = new String[9];

   protected UV(int var1, De var2, boolean var3) {
      long var4 = c ^ 68587482028552L;
      long var6 = var4 ^ 26350581747318L;
      super(
         var1,
         var2,
         f,
         (var4x, var5) -> {
            var6 = c ^ var6;

            d0 var10000;
            d0 var10001;
            Uj var10002;
            int var10003;
            String var10004x;
            label17: {
               try {
                  var10000 = new d0;
                  var10001 = var10000;
                  var10002 = var4x;
                  var10003 = var5;
                  if (var3) {
                     var10004x = "";
                     break label17;
                  }
               } catch (Pl var6x) {
                  throw f<"Í">(var6x, 1477125681479207024L, var6);
               }

               var10004x = var2.name()
                  .toLowerCase(Locale.ROOT)
                  .replace((char)c<"i">(16715, 7486519798828016665L ^ var6), (char)c<"i">(31535, 2432469105897840243L ^ var6));
            }

            var10001./* $VF: Unable to resugar constructor */<init>(var10002, var10003, var10004x);
            return var10000;
         }
      );
      int[] var10004 = new int[c<"i">(20892, 1356413450702871623L ^ var4)];
      var10004[0] = c<"i">(21389, 7318969781386763867L ^ var4);
      var10004[1] = c<"i">(17128, 3558611622334222137L ^ var4);
      var10004[2] = c<"i">(32067, 6624936878788210839L ^ var4);
      var10004[3] = c<"i">(23823, 3118817054192357599L ^ var4);
      var10004[4] = c<"i">(32067, 6624936878788210839L ^ var4);
      var10004[5] = c<"i">(640, 2391180029581430611L ^ var4);
      var10004[c<"i">(19870, 4666350065399513158L ^ var4)] = c<"i">(19250, 2290911197030860512L ^ var4);
      var10004[c<"i">(7631, 2259357752384196629L ^ var4)] = c<"i">(9473, 3191591739890116820L ^ var4);
      this.D = new bu(this, N9.N(var10004)).<bu>C(1).K(true);
      this.G = new ArrayList<>();
   }

   protected rm G(N9 var1) {
      return this.r(var1, "");
   }

   protected rm r(N9 var1, String var2) {
      return new rm(this.D, var1, var2, this.W++);
   }

   protected abstract void T(z1 var1);

   protected void v(d0 param1, @Nullable z1 param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/UV.c J
      // 003: ldc2_w 85433171275781
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w 1655603491108741351
      // 00c: lload 4
      // 00e: invokedynamic Í (JJ)[La/AY; bsm=a/UV.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 6
      // 015: aload 2
      // 016: ifnull 02c
      // 019: aload 0
      // 01a: aload 2
      // 01b: invokevirtual a/UV.T (La/z1;)V
      // 01e: goto 02c
      // 021: ldc2_w 1655565217075546870
      // 024: lload 4
      // 026: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/UV.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: athrow
      // 02c: aload 0
      // 02d: getfield a/UV.G Ljava/util/List;
      // 030: invokeinterface java/util/List.clear ()V 1
      // 035: aload 0
      // 036: getfield a/UV.D La/bu;
      // 039: invokevirtual a/bu.s ()Ljava/util/List;
      // 03c: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 041: astore 7
      // 043: aload 7
      // 045: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 04a: ifeq 149
      // 04d: aload 7
      // 04f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 054: checkcast a/rR
      // 057: astore 8
      // 059: aload 6
      // 05b: ifnull 15e
      // 05e: aload 8
      // 060: aload 6
      // 062: ifnull 097
      // 065: goto 073
      // 068: ldc2_w 1655565217075546870
      // 06b: lload 4
      // 06d: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/UV.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: invokevirtual a/rR.P ()Z
      // 076: ifeq 144
      // 079: goto 087
      // 07c: ldc2_w 1655565217075546870
      // 07f: lload 4
      // 081: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/UV.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: athrow
      // 087: aload 8
      // 089: goto 097
      // 08c: ldc2_w 1655565217075546870
      // 08f: lload 4
      // 091: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/UV.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: aload 6
      // 099: ifnull 0c0
      // 09c: instanceof a/rm
      // 09f: ifeq 144
      // 0a2: goto 0b0
      // 0a5: ldc2_w 1655565217075546870
      // 0a8: lload 4
      // 0aa: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/UV.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: aload 8
      // 0b2: goto 0c0
      // 0b5: ldc2_w 1655565217075546870
      // 0b8: lload 4
      // 0ba: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/UV.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: athrow
      // 0c0: checkcast a/rm
      // 0c3: astore 9
      // 0c5: aload 1
      // 0c6: getfield a/d0.F La/HO;
      // 0c9: invokevirtual a/HO.H ()Z
      // 0cc: aload 6
      // 0ce: ifnull 110
      // 0d1: ifne 10f
      // 0d4: goto 0e2
      // 0d7: ldc2_w 1655565217075546870
      // 0da: lload 4
      // 0dc: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/UV.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: athrow
      // 0e2: aload 0
      // 0e3: getfield a/UV.G Ljava/util/List;
      // 0e6: invokeinterface java/util/List.isEmpty ()Z 1
      // 0eb: aload 6
      // 0ed: ifnull 110
      // 0f0: goto 0fe
      // 0f3: ldc2_w 1655565217075546870
      // 0f6: lload 4
      // 0f8: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/UV.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: athrow
      // 0fe: ifne 113
      // 101: goto 10f
      // 104: ldc2_w 1655565217075546870
      // 107: lload 4
      // 109: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/UV.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: athrow
      // 10f: bipush 1
      // 110: goto 114
      // 113: bipush 0
      // 114: istore 10
      // 116: aload 0
      // 117: getfield a/UV.G Ljava/util/List;
      // 11a: new a/sc
      // 11d: dup
      // 11e: aload 9
      // 120: bipush 0
      // 121: anewarray 204
      // 124: invokevirtual a/rm.c ([Ljava/lang/Object;)I
      // 127: aload 9
      // 129: bipush 0
      // 12a: anewarray 204
      // 12d: invokevirtual a/rm.s ([Ljava/lang/Object;)Ljava/lang/CharSequence;
      // 130: aload 9
      // 132: bipush 0
      // 133: anewarray 204
      // 136: invokevirtual a/rm.c ([Ljava/lang/Object;)Ljava/lang/String;
      // 139: iload 10
      // 13b: invokespecial a/sc.<init> (ILjava/lang/CharSequence;Ljava/lang/String;Z)V
      // 13e: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 143: pop
      // 144: aload 6
      // 146: ifnonnull 043
      // 149: aload 1
      // 14a: getfield a/d0.p La/LM;
      // 14d: aload 0
      // 14e: getfield a/UV.G Ljava/util/List;
      // 151: invokedynamic applyAsInt ()Ljava/util/function/ToIntFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)I, a/sc.db ()I, (La/sc;)I ]
      // 156: invokevirtual a/LM.N (Ljava/util/List;Ljava/util/function/ToIntFunction;)V
      // 159: aload 1
      // 15a: bipush 1
      // 15b: invokevirtual a/d0.J (Z)V
      // 15e: return
      // try (8 -> 13): 14 a/Pl
      // try (33 -> 38): 39 a/Pl
      // try (35 -> 45): 46 a/Pl
      // try (43 -> 51): 52 a/Pl
      // try (56 -> 60): 61 a/Pl
      // try (58 -> 66): 67 a/Pl
      // try (73 -> 79): 80 a/Pl
      // try (78 -> 89): 90 a/Pl
      // try (84 -> 95): 96 a/Pl
   }

   public static void o(AY[] var0) {
      L = var0;
   }

   public static AY[] k() {
      return L;
   }

   static {
      long var14 = c ^ 123496018971516L;
      d();
      if (f<"Í">(-1332819780429014114L, var14) == null) {
         f<"Í">(new AY[1], -1332110520426296410L, var14);
      }

      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var14 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var13 = var11.doFinal("\u008d29e\u0004\u0087óÿ\r\u0005\u0094(Gtò¬".getBytes("ISO-8859-1"));
      String var22 = a(var13).intern();
      int var10001 = -1;
      f = var22;
      u = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[12];
      int var3 = 0;
      String var4 = "NmÞïH¿E\u0087\u008cç{\b´AÏ¼l¾©rôãÆ+u³fTÎÉM\"\u009c\u0087O¾\u008aÜ\u008b7\u0086ê\u0095Ïk¦!«\u0014Êb{\u0093ë»t¢«\u0089¥¥¨ê\u009cM\u0092\u0002¢üªc\u0004\u0013}%\u008a\u001a\u001aüC";
      int var5 = "NmÞïH¿E\u0087\u008cç{\b´AÏ¼l¾©rôãÆ+u³fTÎÉM\"\u009c\u0087O¾\u008aÜ\u008b7\u0086ê\u0095Ïk¦!«\u0014Êb{\u0093ë»t¢«\u0089¥¥¨ê\u009cM\u0092\u0002¢üªc\u0004\u0013}%\u008a\u001a\u001aüC"
         .length();
      byte var2 = 0;

      label33:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var18 = var6;
         var10001 = var3++;
         long var24 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var27 = -1;

         while (true) {
            long var8 = var24;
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
            long var29 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var27) {
               case 0:
                  var18[var10001] = var29;
                  if (var2 >= var5) {
                     r = var6;
                     t = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label33;
                  }

                  var4 = "T:CgËo=nkó6--P¤¿";
                  var5 = "T:CgËo=nkó6--P¤¿".length();
                  var2 = 0;
            }

            byte var21 = var2;
            var2 += 8;
            var7 = var4.substring(var21, var2).getBytes("ISO-8859-1");
            var18 = var6;
            var10001 = var3++;
            var24 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var27 = 0;
         }
      }
   }

   private static Pl c(Pl var0) {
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

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 28967;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = t.get(var14);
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
      long var5 = r[var3];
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
      Object[] var9 = (Object[])u.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            u.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/UV", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = t.putIfAbsent(var14, var17);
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

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = c(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/UV" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (C[var4] != null) {
         return var4;
      }

      Object var5 = A[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 49;
         case 1 -> 35;
         case 2 -> 14;
         case 3 -> 26;
         case 4 -> 34;
         case 5 -> 20;
         case 6 -> 30;
         case 7 -> 57;
         case 8 -> 51;
         case 9 -> 39;
         case 10 -> 52;
         case 11 -> 44;
         case 12 -> 16;
         case 13 -> 13;
         case 14 -> 54;
         case 15 -> 25;
         case 16 -> 11;
         case 17 -> 42;
         case 18 -> 58;
         case 19 -> 0;
         case 20 -> 9;
         case 21 -> 47;
         case 22 -> 46;
         case 23 -> 61;
         case 24 -> 45;
         case 25 -> 4;
         case 26 -> 29;
         case 27 -> 27;
         case 28 -> 10;
         case 29 -> 3;
         case 30 -> 6;
         case 31 -> 1;
         case 32 -> 53;
         case 33 -> 55;
         case 34 -> 40;
         case 35 -> 22;
         case 36 -> 19;
         case 37 -> 17;
         case 38 -> 60;
         case 39 -> 56;
         case 40 -> 23;
         case 41 -> 12;
         case 42 -> 50;
         case 43 -> 8;
         case 44 -> 62;
         case 45 -> 37;
         case 46 -> 63;
         case 47 -> 48;
         case 48 -> 5;
         case 49 -> 31;
         case 50 -> 2;
         case 51 -> 33;
         case 52 -> 59;
         case 53 -> 28;
         case 54 -> 24;
         case 55 -> 41;
         case 56 -> 18;
         case 57 -> 36;
         case 58 -> 43;
         case 59 -> 21;
         case 60 -> 7;
         case 61 -> 32;
         case 62 -> 38;
         default -> 15;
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

      C[var4] = new String(var13);
      return var4;
   }

   private static void d() {
      A[0] = "*oL\u0019";
      A[1] = "m%\u001b`";
      A[2] = "Vd\u0018\u000fV\u000e6";
      A[3] = "\u0005dwYX\u0019e";
      A[4] = void.class;
      C[4] = "java/lang/Void";
      A[5] = "';#5m\\,42z\fR'?6 ";
      A[6] = "]s,l]\u0002Pa6\u0010FhZc\"-_\u0016Zll\u007f%";
      A[7] = "\\F\u0018;d\bQT\u0002Gwb\u001b\u0004\u0018*e\r\u0006K\u0018Gf_\u0010T\u0010({\u0010\u00109";
      A[8] = "\u001d@^bk\u0014\u0010RD\u001et~\u001aPP#i\u0000\u001a_\u001eq\u0013EI\u0007Ag}\fI\u0005Q\u001e";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = A[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(C[var4], false, UV.class.getClassLoader());
            A[var4] = var5;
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
      Object var5 = A[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = C[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            A[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  A[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(391221864331357L, 0L);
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
      Object var5 = A[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = C[var4];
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
            A[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(391221864331357L, 0L);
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
                  A[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(391221864331357L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'o' && var8 != 233 && var8 != 'J' && var8 != 224) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)A[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'R') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 205) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)A[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'o') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 233) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'J') {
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

   private static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/UV" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
