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

public class RY {
   static final String v;
   public final HO g;
   public final HO U;
   public final LA l;
   private long j;
   private static final long a = odd.nn(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final long f;
   private static final Object[] h = new Object[18];
   private static final String[] i = new String[18];

   RY(Uj var1, char var2, int var3, short var4) {
      long var5 = ((long)var2 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ a;
      super();
      this.j = f;
      this.g = b<"Ö">(var1, false, 2908896672614598525L, var5);
      this.U = b<"Ö">(var1, false, 2908896672614598525L, var5);
      this.l = b<"Ö">(var1, (int)e, 2907406680782173968L, var5);
   }

   void U(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Boolean
      // 07: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0a: istore 5
      // 0c: dup
      // 0d: bipush 3
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 3
      // 16: dup
      // 17: bipush 0
      // 18: aaload
      // 19: checkcast java/lang/Long
      // 1c: invokevirtual java/lang/Long.longValue ()J
      // 1f: lstore 6
      // 21: pop
      // 22: getstatic a/RY.a J
      // 25: lload 6
      // 27: lxor
      // 28: lstore 6
      // 2a: ldc2_w -3471827201083314079
      // 2d: lload 6
      // 2f: invokedynamic µ (JJ)[Ljava/lang/String; bsm=a/RY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: aload 0
      // 35: getfield a/RY.g La/HO;
      // 38: aload 1
      // 39: bipush 1
      // 3a: aaload
      // 3b: checkcast java/lang/Boolean
      // 3e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 41: ldc2_w -3471921026942077790
      // 44: lload 6
      // 46: invokedynamic Ö (Ljava/lang/Object;ZJJ)V bsm=a/RY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: astore 8
      // 4d: aload 0
      // 4e: getfield a/RY.U La/HO;
      // 51: iload 5
      // 53: ldc2_w -3471921026942077790
      // 56: lload 6
      // 58: invokedynamic Ö (Ljava/lang/Object;ZJJ)V bsm=a/RY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: iload 5
      // 5f: ifeq 73
      // 62: getstatic a/RY.f J
      // 65: goto 74
      // 68: ldc2_w -3470556280032519789
      // 6b: lload 6
      // 6d: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/RY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: lload 3
      // 74: lstore 9
      // 76: lload 6
      // 78: lconst_1
      // 79: lcmp
      // 7a: ifle ae
      // 7d: aload 8
      // 7f: ifnull ae
      // 82: lload 9
      // 84: aload 0
      // 85: getfield a/RY.j J
      // 88: lcmp
      // 89: ifeq e9
      // 8c: goto 9a
      // 8f: ldc2_w -3470556280032519789
      // 92: lload 6
      // 94: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/RY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: athrow
      // 9a: aload 0
      // 9b: lload 9
      // 9d: putfield a/RY.j J
      // a0: goto ae
      // a3: ldc2_w -3470556280032519789
      // a6: lload 6
      // a8: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/RY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: athrow
      // ae: aload 0
      // af: getfield a/RY.l La/LA;
      // b2: iload 5
      // b4: ifeq c7
      // b7: ldc ""
      // b9: goto df
      // bc: ldc2_w -3470556280032519789
      // bf: lload 6
      // c1: invokedynamic µ (Ljava/lang/Object;JJ)La/Pl; bsm=a/RY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c6: athrow
      // c7: lload 3
      // c8: sipush 14813
      // cb: ldc2_w 6419359947980945500
      // ce: lload 6
      // d0: lxor
      // d1: invokedynamic q (IJ)Ljava/lang/String; bsm=a/RY.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d6: dup_x2
      // d7: pop
      // d8: ldc "s"
      // da: invokedynamic makeConcatWithConstants (Ljava/lang/String;JLjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // df: ldc2_w -3471749338196544274
      // e2: lload 6
      // e4: invokedynamic Ö (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/RY.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e9: return
      // try (38 -> 48): 48 a/Pl
      // try (58 -> 65): 66 a/Pl
      // try (60 -> 73): 74 a/Pl
      // try (78 -> 84): 84 a/Pl
   }

   static {
      a();
      long var10 = a ^ 50510526858333L;
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var10 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var10 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var19 = new String[2];
      int var17 = 0;
      String var16 = "Â\u0013«;è_\u0080¢\u0007ÐÄ~\u001b\u0007\u0084\u0086]ºy ÷°é\u009f.)_Ü\u007f@ê@»û\"\u0088$^å«\u0018÷B^\u0015D×z\u0099TöhXã|t0~¾PÄeD-Z";
      int var18 = "Â\u0013«;è_\u0080¢\u0007ÐÄ~\u001b\u0007\u0084\u0086]ºy ÷°é\u009f.)_Ü\u007f@ê@»û\"\u0088$^å«\u0018÷B^\u0015D×z\u0099TöhXã|t0~¾PÄeD-Z"
         .length();
      char var15 = '(';
      int var14 = -1;

      while (true) {
         byte[] var20 = var12.doFinal(var16.substring(++var14, var14 + var15).getBytes("ISO-8859-1"));
         String var27 = a(var20).intern();
         byte var10001 = -1;
         var19[var17++] = var27;
         if ((var14 += var15) >= var18) {
            b = var19;
            c = new ConcurrentHashMap();
            v = a<"q">(22289, 341725895256929697L ^ var10);
            Cipher var5;
            var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var10 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var6 = 1; var6 < 8; var6++) {
               var10003[var6] = (byte)(var10 << var6 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var7 = -5807790101270236321L;
            byte[] var9 = var5.doFinal(
               new byte[]{
                  (byte)(var7 >>> 56),
                  (byte)(var7 >>> 48),
                  (byte)(var7 >>> 40),
                  (byte)(var7 >>> 32),
                  (byte)(var7 >>> 24),
                  (byte)(var7 >>> 16),
                  (byte)(var7 >>> 8),
                  (byte)var7
               }
            );
            long var30 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var10001 = -1;
            e = var30;
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var10 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var10 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var2 = 6431923833919982399L;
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
            long var32 = (var4[0] & 255L) << 56
               | (var4[1] & 255L) << 48
               | (var4[2] & 255L) << 40
               | (var4[3] & 255L) << 32
               | (var4[4] & 255L) << 24
               | (var4[5] & 255L) << 16
               | (var4[6] & 255L) << 8
               | var4[7] & 255L;
            var10001 = -1;
            f = var32;
            return;
         }

         var15 = var16.charAt(var14);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20050;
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
         throw new RuntimeException("a/RY", var11);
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
         throw new RuntimeException("a/RY" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 17;
         case 1 -> 44;
         case 2 -> 48;
         case 3 -> 43;
         case 4 -> 22;
         case 5 -> 26;
         case 6 -> 15;
         case 7 -> 47;
         case 8 -> 8;
         case 9 -> 60;
         case 10 -> 19;
         case 11 -> 51;
         case 12 -> 1;
         case 13 -> 49;
         case 14 -> 61;
         case 15 -> 11;
         case 16 -> 16;
         case 17 -> 27;
         case 18 -> 45;
         case 19 -> 30;
         case 20 -> 42;
         case 21 -> 59;
         case 22 -> 38;
         case 23 -> 12;
         case 24 -> 62;
         case 25 -> 33;
         case 26 -> 31;
         case 27 -> 57;
         case 28 -> 5;
         case 29 -> 20;
         case 30 -> 0;
         case 31 -> 53;
         case 32 -> 41;
         case 33 -> 4;
         case 34 -> 25;
         case 35 -> 18;
         case 36 -> 7;
         case 37 -> 50;
         case 38 -> 39;
         case 39 -> 35;
         case 40 -> 6;
         case 41 -> 2;
         case 42 -> 9;
         case 43 -> 13;
         case 44 -> 58;
         case 45 -> 40;
         case 46 -> 34;
         case 47 -> 54;
         case 48 -> 55;
         case 49 -> 37;
         case 50 -> 52;
         case 51 -> 10;
         case 52 -> 32;
         case 53 -> 21;
         case 54 -> 36;
         case 55 -> 56;
         case 56 -> 23;
         case 57 -> 46;
         case 58 -> 14;
         case 59 -> 63;
         case 60 -> 24;
         case 61 -> 3;
         case 62 -> 29;
         default -> 28;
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
      h[0] = "|<-)";
      h[1] = boolean.class;
      i[1] = "java/lang/Boolean";
      h[2] = "|sO ";
      h[3] = int.class;
      i[3] = "java/lang/Integer";
      h[4] = "=\u001c\u00055";
      h[5] = void.class;
      i[5] = "java/lang/Void";
      h[6] = "2\u0005TK";
      h[7] = "\u0014\u00019M";
      h[8] = "z\u0010},/}q\u001flcByq\u0003X(pdu\u001fh(";
      h[9] = "LSN>";
      h[10] = "z\u0001NK\u00161\u000f!ED\u0007~r9VC\u000e7\u001a";
      h[11] = "[I1Fo(PF \t\u000e&[M$S";
      h[12] = "&\f\u0015D[QgM\u0014\u00132v\u001f\u0002\u0013\u001ePSf\u001eO[2\u0007n\u001bM\u001bUCd\u001bH\"";
      h[13] = "|pD_W\u0002a&M`Po`*\u0000\u0002B\u0016|vE`\u0014\u001fx,U\rU^y{<";
      h[14] = "\u000eSL1&|RWNd\\W5\u0001^cgvZZGx?\u0012\u000eME4euJGE1\\";
      h[15] = "{8UA_w=u\u0011\u0004oKEwV\t\u0016p/)\u0014AV\u0013";
      h[16] = "|00#suaf9\u001cN\u0018$l/#ohcd1|\t#qdsfg\u007fuf&\u001c";
      h[17] = "q8+@\u0005;&6s^\u007fmMl*DF;)n!DN\u0004pkr\u001f@`r`r\u0017\u007f";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, RY.class.getClassLoader());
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
            var12 = b(786347568069368L, 0L);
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
            var23 = b(786347568069368L, 0L);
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
            var23 = b(786347568069368L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 218 && var8 != 'J' && var8 != 'd' && var8 != 198) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 214) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 181) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 218) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'J') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'd') {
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
         throw new RuntimeException("a/RY" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
