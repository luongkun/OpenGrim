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
import org.jspecify.annotations.Nullable;

class Wo {
   private final List<mz> a;
   private @Nullable SI F;
   private @Nullable Pg T;
   private int E;
   private int g;
   private float V;
   private float d;
   final UM this$0;
   private static final long b = odd.dC(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap e;
   private static final Map f = new HashMap(13);
   private static final Object[] h = new Object[7];
   private static final String[] i = new String[7];

   private Wo(long var1, UM var3) {
      var1 = b ^ var1;
      Objects.requireNonNull(var3);
      this.this$0 = var3;
      super();
      this.a = new ArrayList<>();
      this.E = a<"v">(29151, 8897854557556756560L ^ var1);
   }

   boolean B(Object[] param1) {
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
      // 004: checkcast a/Pg
      // 007: astore 2
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 4
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: checkcast a/TU
      // 019: astore 3
      // 01a: pop
      // 01b: getstatic a/Wo.b J
      // 01e: lload 4
      // 020: lxor
      // 021: lstore 4
      // 023: ldc2_w -9103730210033220642
      // 026: lload 4
      // 028: invokedynamic Ô (JJ)[Ljava/lang/String; bsm=a/Wo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: astore 6
      // 02f: aload 0
      // 030: aload 6
      // 032: ifnonnull 065
      // 035: getfield a/Wo.E I
      // 038: getstatic a/an.L La/mx;
      // 03b: invokeinterface a/mx.B ()La/z1; 1
      // 040: invokeinterface a/z1.I ()I 1
      // 045: if_icmpne 13a
      // 048: goto 056
      // 04b: ldc2_w -9103474370525924542
      // 04e: lload 4
      // 050: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: athrow
      // 056: aload 0
      // 057: goto 065
      // 05a: ldc2_w -9103474370525924542
      // 05d: lload 4
      // 05f: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: athrow
      // 065: aload 6
      // 067: lconst_0
      // 068: lload 4
      // 06a: lcmp
      // 06b: ifgt 097
      // 06e: ifnonnull 095
      // 071: getfield a/Wo.T La/Pg;
      // 074: aload 2
      // 075: if_acmpne 13a
      // 078: goto 086
      // 07b: ldc2_w -9103474370525924542
      // 07e: lload 4
      // 080: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: aload 0
      // 087: goto 095
      // 08a: ldc2_w -9103474370525924542
      // 08d: lload 4
      // 08f: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: aload 6
      // 097: ifnonnull 0ca
      // 09a: getfield a/Wo.g I
      // 09d: getstatic a/an.L La/mx;
      // 0a0: invokeinterface a/mx.B ()La/z1; 1
      // 0a5: invokeinterface a/z1.r ()I 1
      // 0aa: if_icmpne 13a
      // 0ad: goto 0bb
      // 0b0: ldc2_w -9103474370525924542
      // 0b3: lload 4
      // 0b5: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: athrow
      // 0bb: aload 0
      // 0bc: goto 0ca
      // 0bf: ldc2_w -9103474370525924542
      // 0c2: lload 4
      // 0c4: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: athrow
      // 0ca: getfield a/Wo.V F
      // 0cd: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 0d0: ldc2_w 8443254674159804650
      // 0d3: lload 4
      // 0d5: lcmp
      // 0d6: iflt 10b
      // 0d9: aload 6
      // 0db: ifnonnull 10b
      // 0de: aload 3
      // 0df: invokevirtual a/TU.b ()F
      // 0e2: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 0e5: if_icmpne 13a
      // 0e8: goto 0f6
      // 0eb: ldc2_w -9103474370525924542
      // 0ee: lload 4
      // 0f0: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: athrow
      // 0f6: aload 0
      // 0f7: getfield a/Wo.d F
      // 0fa: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 0fd: goto 10b
      // 100: ldc2_w -9103474370525924542
      // 103: lload 4
      // 105: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: aload 6
      // 10d: ifnonnull 137
      // 110: aload 3
      // 111: invokevirtual a/TU.i ()F
      // 114: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 117: if_icmpne 13a
      // 11a: goto 128
      // 11d: ldc2_w -9103474370525924542
      // 120: lload 4
      // 122: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: bipush 1
      // 129: goto 137
      // 12c: ldc2_w -9103474370525924542
      // 12f: lload 4
      // 131: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Wo.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: athrow
      // 137: goto 13b
      // 13a: bipush 0
      // 13b: ireturn
      // try (26 -> 34): 35 a/Pl
      // try (29 -> 40): 41 a/Pl
      // try (45 -> 54): 55 a/Pl
      // try (51 -> 60): 61 a/Pl
      // try (65 -> 72): 73 a/Pl
      // try (67 -> 78): 79 a/Pl
      // try (83 -> 95): 96 a/Pl
      // try (91 -> 103): 104 a/Pl
      // try (108 -> 114): 115 a/Pl
      // try (110 -> 120): 121 a/Pl
   }

   void z(Object[] var1) {
      long var2 = (Long)var1[0];
      Pg var4 = (Pg)var1[1];
      TU var5 = (TU)var1[2];
      var2 = b ^ var2;
      long var6 = var2 ^ 73530098933014L;
      long var10001 = var2 ^ 34573326318448L;
      int var8 = (int)((var2 ^ 34573326318448L) >>> 56);
      int var9 = (int)((var2 ^ 34573326318448L) << 8 >>> 32);
      int var10 = (int)(var10001 << 40 >>> 40);
      this.T = var4;
      String[] var10000 = b<"Ô">(6888838223596920301L, var2);
      this.E = an.L.B().I();
      String[] var11 = var10000;
      this.g = an.L.B().r();
      this.V = var5.b();
      this.d = var5.i();
      this.a.clear();
      this.F = null;
      DB var12 = it.m(an.L.B(), var4, var5);

      try {
         if (var12 == null) {
            return;
         }
      } catch (Pl var20) {
         throw b<"Ô">(var20, 6889075921466633585L, var2);
      }

      mz var13 = it.J(an.L.B(), var12.uM());
      var12 = new DB(var12.uM(), var12.il(), var12.i0().T(var13.l, 0.0, var13.T));

      label46: {
         try {
            if (var12.uM().G_() == Ls.H) {
               var23 = true;
               break label46;
            }
         } catch (Pl var19) {
            throw b<"Ô">(var19, 6889075921466633585L, var2);
         }

         var23 = false;
      }

      boolean var14 = var23;
      var10000 = var11;
      K4 var15 = tK.r(_0.x(an.L.j(), an.L.B(), var12).K(an.L.j().c() - a<"v">(26758, 3215243118242704591L ^ var2)).U(this::lambda$workOut$0));
      la var17 = var15.iL();

      label36: {
         try {
            if (var10000 != null) {
               return;
            }

            boolean var25 = var17 instanceof lh;
            if (var2 <= -7627015029490936179L) {
               return;
            }

            if (!var25) {
               break label36;
            }
         } catch (Pl var18) {
            throw b<"Ô">(var18, 6889075921466633585L, var2);
         }

         lh var16 = (lh)var17;
         this.F = var16.L();
      }

      this.a.addAll(this.this$0.E(new Object[]{var15.Hj(), var6}));
   }

   private boolean lambda$workOut$0(byte var1, boolean var2, int var3, int var4, SI var5) {
      long var6 = ((long)var1 << 56 | (long)var3 << 32 >>> 8 | (long)var4 << 40 >>> 40) ^ b;
      long var8 = var6 ^ 109232794719457L;
      UM var10000 = this.this$0;
      Object[] var10005 = new Object[]{null, null, var2};
      var10005[1] = var8;
      var10005[0] = var5;
      return var10000.M(var10005);
   }

   static {
      a();
      long var0 = b ^ 79649888296184L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[2];
      int var5 = 0;
      String var6 = "÷Ã?EF\u0003úÒÚL\u0095_\u0095\u0090\u0019Ó";
      int var7 = "÷Ã?EF\u0003úÒÚL\u0095_\u0095\u0090\u0019Ó".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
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
         long var10004 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var14 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      c = var8;
      e = new ConcurrentHashMap();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 7123;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = e.get(var14);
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
      long var5 = c[var3];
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
      Object[] var9 = (Object[])f.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Wo", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = e.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/Wo" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 55;
         case 1 -> 34;
         case 2 -> 13;
         case 3 -> 28;
         case 4 -> 33;
         case 5 -> 23;
         case 6 -> 3;
         case 7 -> 37;
         case 8 -> 49;
         case 9 -> 0;
         case 10 -> 57;
         case 11 -> 45;
         case 12 -> 15;
         case 13 -> 2;
         case 14 -> 19;
         case 15 -> 21;
         case 16 -> 31;
         case 17 -> 36;
         case 18 -> 61;
         case 19 -> 59;
         case 20 -> 35;
         case 21 -> 40;
         case 22 -> 20;
         case 23 -> 39;
         case 24 -> 56;
         case 25 -> 16;
         case 26 -> 32;
         case 27 -> 14;
         case 28 -> 12;
         case 29 -> 53;
         case 30 -> 29;
         case 31 -> 60;
         case 32 -> 48;
         case 33 -> 50;
         case 34 -> 24;
         case 35 -> 26;
         case 36 -> 8;
         case 37 -> 54;
         case 38 -> 30;
         case 39 -> 11;
         case 40 -> 52;
         case 41 -> 46;
         case 42 -> 47;
         case 43 -> 58;
         case 44 -> 4;
         case 45 -> 6;
         case 46 -> 43;
         case 47 -> 9;
         case 48 -> 25;
         case 49 -> 62;
         case 50 -> 10;
         case 51 -> 41;
         case 52 -> 5;
         case 53 -> 18;
         case 54 -> 1;
         case 55 -> 42;
         case 56 -> 51;
         case 57 -> 44;
         case 58 -> 7;
         case 59 -> 22;
         case 60 -> 38;
         case 61 -> 27;
         case 62 -> 17;
         default -> 63;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      h[0] = ")R?G";
      h[1] = "'\u0018Z\b";
      h[2] = "Krhm";
      h[3] = "N2<\u00115\u0015;\u00127\u001e$ZF\n$\u0019-\u0013.";
      h[4] = "\rY^2|^\u0006VO}\u001dP\r]K'";
      h[5] = "PRR+5\t\r\u0005S9DUjQW{?KW\fVp{6";
      h[6] = "!H\u0005i !'\u001d\u0002\u000f&D5\u0017\u00034+'7D\u0011\u000f0+6C\u001bl2x$x";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, Wo.class.getClassLoader());
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            h[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  h[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(311521317333685L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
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
            h[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(311521317333685L, 0L);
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
                  h[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(311521317333685L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 211 && var8 != 206 && var8 != 242 && var8 != 192) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 235) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 212) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 211) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 206) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 242) {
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
         throw new RuntimeException("a/Wo" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
