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

public class c6 extends ci {
   private static final int Y;
   public final LA A;
   public final LA k;
   public final HO b;
   public final LM<jD> n;
   private final List<jD> g;
   private static String[] l;
   private static final long e = odd.LE(MethodHandles.lookup().lookupClass());
   private static final long[] f;
   private static final ConcurrentMap m;
   private static final Map o = new HashMap(13);
   private static final Object[] r = new Object[12];
   private static final String[] s = new String[12];

   public c6(Uj var1, int var2, String var3, String var4, boolean var5) {
      long var6 = e ^ 41975215936853L;
      super(var1, var2);
      this.g = new ArrayList<>();
      this.A = var1.O(a<"d">(26798, 3855624152804606268L ^ var6));
      this.A.M(var3);
      d<"U">(-7371112589319127066L, var6);
      this.k = var1.O(a<"d">(26798, 3855624152804606268L ^ var6));

      try {
         this.k.M(var4);
         this.b = var1.u(var5);
         this.n = var1.c(a<"d">(18084, 3028816047501176628L ^ var6));
         if (!d<"U">(-7371204818030783757L, var6)) {
            d<"U">(new String[2], -7371180668640801915L, var6);
         }
      } catch (Pl var9) {
         throw d<"U">(var9, -7370986857688295092L, var6);
      }
   }

   public void V(List<FG> param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/c6.e J
      // 003: ldc2_w 123392867708292
      // 006: lxor
      // 007: lstore 3
      // 008: aload 0
      // 009: getfield a/c6.g Ljava/util/List;
      // 00c: invokeinterface java/util/List.clear ()V 1
      // 011: ldc2_w 7018255510593914679
      // 014: lload 3
      // 015: invokedynamic U (JJ)[Ljava/lang/String; bsm=a/c6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: aload 1
      // 01b: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 020: astore 6
      // 022: astore 5
      // 024: aload 6
      // 026: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 02b: ifeq 0d8
      // 02e: aload 6
      // 030: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 035: checkcast a/FG
      // 038: astore 7
      // 03a: aload 5
      // 03c: ifnull 0f9
      // 03f: aload 0
      // 040: getfield a/c6.g Ljava/util/List;
      // 043: aload 5
      // 045: ifnull 08c
      // 048: goto 055
      // 04b: ldc2_w 7018200953148105117
      // 04e: lload 3
      // 04f: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/c6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: athrow
      // 055: invokeinterface java/util/List.stream ()Ljava/util/stream/Stream; 1
      // 05a: aload 7
      // 05c: invokedynamic test (La/FG;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/c6.lambda$show$0 (La/FG;La/jD;)Z, (La/jD;)Z ]
      // 061: invokeinterface java/util/stream/Stream.anyMatch (Ljava/util/function/Predicate;)Z 2
      // 066: ifeq 088
      // 069: goto 076
      // 06c: ldc2_w 7018200953148105117
      // 06f: lload 3
      // 070: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/c6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: athrow
      // 076: aload 5
      // 078: ifnonnull 024
      // 07b: goto 088
      // 07e: ldc2_w 7018200953148105117
      // 081: lload 3
      // 082: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/c6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: athrow
      // 088: aload 0
      // 089: getfield a/c6.g Ljava/util/List;
      // 08c: new a/jD
      // 08f: dup
      // 090: aload 7
      // 092: invokevirtual a/FG.ny ()Ljava/lang/String;
      // 095: aload 7
      // 097: invokevirtual a/FG.nW ()Ljava/lang/String;
      // 09a: aload 7
      // 09c: invokevirtual a/FG.nF ()Ljava/lang/String;
      // 09f: aload 7
      // 0a1: invokevirtual a/FG.Ik ()I
      // 0a4: sipush 28525
      // 0a7: ldc2_w 5102286725996690989
      // 0aa: lload 3
      // 0ab: lxor
      // 0ac: invokedynamic d (IJ)I bsm=a/c6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: idiv
      // 0b2: aload 7
      // 0b4: invokevirtual a/FG.Ik ()I
      // 0b7: sipush 28525
      // 0ba: ldc2_w 5102286725996690989
      // 0bd: lload 3
      // 0be: lxor
      // 0bf: invokedynamic d (IJ)I bsm=a/c6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: irem
      // 0c5: aload 7
      // 0c7: invokevirtual a/FG.Jz ()Z
      // 0ca: invokespecial a/jD.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZ)V
      // 0cd: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0d2: pop
      // 0d3: aload 5
      // 0d5: ifnonnull 024
      // 0d8: aload 0
      // 0d9: getfield a/c6.g Ljava/util/List;
      // 0dc: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/jD.NL ()Ljava/lang/String;, (La/jD;)Ljava/lang/String; ]
      // 0e1: invokestatic java/util/Comparator.comparing (Ljava/util/function/Function;)Ljava/util/Comparator;
      // 0e4: invokeinterface java/util/List.sort (Ljava/util/Comparator;)V 2
      // 0e9: aload 0
      // 0ea: getfield a/c6.n La/LM;
      // 0ed: aload 0
      // 0ee: getfield a/c6.g Ljava/util/List;
      // 0f1: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/jD.NL ()Ljava/lang/String;, (La/jD;)Ljava/lang/Object; ]
      // 0f6: invokevirtual a/LM.c (Ljava/util/List;Ljava/util/function/Function;)V
      // 0f9: aload 0
      // 0fa: aload 0
      // 0fb: getfield a/c6.g Ljava/util/List;
      // 0fe: invokeinterface java/util/List.isEmpty ()Z 1
      // 103: aload 5
      // 105: ifnull 119
      // 108: ifne 11c
      // 10b: goto 118
      // 10e: ldc2_w 7018200953148105117
      // 111: lload 3
      // 112: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/c6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: bipush 1
      // 119: goto 11d
      // 11c: bipush 0
      // 11d: iload 2
      // 11e: invokevirtual a/c6.f (ZZ)V
      // 121: return
      // try (21 -> 27): 28 a/Pl
      // try (23 -> 37): 38 a/Pl
      // try (32 -> 44): 45 a/Pl
      // try (93 -> 100): 101 a/Pl
   }

   public static void S(String[] var0) {
      l = var0;
   }

   public static String[] G() {
      return l;
   }

   static {
      long var11 = e ^ 40768720773347L;
      c();
      String[] var10000 = new String[2];
      d<"U">(var10000, -1440504245748285901L, var11);
      Cipher var0;
      Cipher var14 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var14.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "®\u00adÏÙ\u0084ÂÙO\u0083î\u0017å±\u0093/\u0096";
      int var5 = "®\u00adÏÙ\u0084ÂÙO\u0083î\u0017å±\u0093/\u0096".length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var15 = var6;
         var10001 = var3++;
         long var18 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var20 = -1;

         while (true) {
            long var8 = var18;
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
            long var22 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var20) {
               case 0:
                  var15[var10001] = var22;
                  if (var2 >= var5) {
                     f = var6;
                     m = new ConcurrentHashMap();
                     Y = a<"d">(8295, var11 ^ 7006340410518993986L);
                     return;
                  }
                  break;
               default:
                  var15[var10001] = var22;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "´¿B`[ÑIø\u0086UVx\u001e»âd";
                  var5 = "´¿B`[ÑIø\u0086UVx\u001e»âd".length();
                  var2 = 0;
            }

            byte var17 = var2;
            var2 += 8;
            var7 = var4.substring(var17, var2).getBytes("ISO-8859-1");
            var15 = var6;
            var10001 = var3++;
            var18 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var20 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12325;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = m.get(var14);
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
      Object[] var9 = (Object[])o.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            o.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/c6", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = m.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/c6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (s[var4] != null) {
         return var4;
      }

      Object var5 = r[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 25;
         case 1 -> 32;
         case 2 -> 50;
         case 3 -> 51;
         case 4 -> 23;
         case 5 -> 1;
         case 6 -> 39;
         case 7 -> 62;
         case 8 -> 16;
         case 9 -> 18;
         case 10 -> 14;
         case 11 -> 48;
         case 12 -> 27;
         case 13 -> 5;
         case 14 -> 30;
         case 15 -> 59;
         case 16 -> 47;
         case 17 -> 45;
         case 18 -> 4;
         case 19 -> 22;
         case 20 -> 57;
         case 21 -> 56;
         case 22 -> 38;
         case 23 -> 10;
         case 24 -> 31;
         case 25 -> 61;
         case 26 -> 28;
         case 27 -> 7;
         case 28 -> 52;
         case 29 -> 9;
         case 30 -> 42;
         case 31 -> 15;
         case 32 -> 55;
         case 33 -> 43;
         case 34 -> 63;
         case 35 -> 54;
         case 36 -> 37;
         case 37 -> 12;
         case 38 -> 60;
         case 39 -> 6;
         case 40 -> 35;
         case 41 -> 26;
         case 42 -> 13;
         case 43 -> 53;
         case 44 -> 21;
         case 45 -> 40;
         case 46 -> 29;
         case 47 -> 33;
         case 48 -> 41;
         case 49 -> 49;
         case 50 -> 44;
         case 51 -> 36;
         case 52 -> 46;
         case 53 -> 8;
         case 54 -> 0;
         case 55 -> 17;
         case 56 -> 20;
         case 57 -> 58;
         case 58 -> 11;
         case 59 -> 2;
         case 60 -> 3;
         case 61 -> 34;
         case 62 -> 19;
         default -> 24;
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

      s[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      r[0] = "\u001fbl}";
      r[1] = "m6{t";
      r[2] = "p\u00030[";
      r[3] = boolean.class;
      s[3] = "java/lang/Boolean";
      r[4] = "\u0010e;biheE0mx'\u0018]#jqnp";
      r[5] = void.class;
      s[5] = "java/lang/Void";
      r[6] = ")=Y\u0004h\n\\\u001dR\u000byE!\u0005A\fp\fI";
      r[7] = "\n\u00184\"j\u0007\u0001\u0017%m\u000b\t\n\u001c!7";
      r[8] = "N{g\u000f\u001e_\f, \u0006wotxwMO\u001cD=|\u0014\u000b&";
      r[9] = "r\tU$QGfQ\u0001\u001a4~+KP \u0000\u001ez\u000b[eoErGH`\u0004DjL@\u001a";
      r[10] = "h\u0004\u0016f\u0004\u0007|\\BXu>1F\u0013bU^`\u0006\u0018':";
      r[11] = ".,:*OC:tn\u0014\u0018z;q1{H\u0011z-)\u0014\u0001\u0019,}o\u007f@E4\u0012";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = r[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(s[var4], false, c6.class.getClassLoader());
            r[var4] = var5;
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
      Object var5 = r[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = s[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            r[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  r[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(497574888684188L, 0L);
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
      Object var5 = r[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = s[var4];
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
            r[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(497574888684188L, 0L);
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
                  r[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(497574888684188L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 198 && var8 != 213 && var8 != 251 && var8 != 234) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)r[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 165) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'U') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)r[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 198) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 213) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 251) {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/c6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
