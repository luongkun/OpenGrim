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

public class AU extends AI {
   private static final String p;
   private boolean k;
   private static String e;
   private static final long c = odd.DD(MethodHandles.lookup().lookupClass());
   private static final String[] j;
   private static final ConcurrentMap n;
   private static final Map o = new HashMap(13);
   private static final Object[] D = new Object[12];
   private static final String[] P = new String[12];

   public AU(N9 var1) {
      super(var1);
   }

   public AU(xr var1, N9 var2) {
      super(var1, var2);
   }

   public boolean F() {
      return this.k;
   }

   public <T extends AU> T P(boolean var1) {
      try {
         if (this.k == var1) {
            return (T)this;
         }
      } catch (Pl var2) {
         throw b(var2);
      }

      this.k = var1;
      this.c();
      return (T)this;
   }

   public <T extends AU> T b() {
      long var1 = c ^ 33549459042583L;
      String var3 = g<"Ñ">(140526950114283941L, var1);

      AU var10000;
      try {
         var10000 = this;
         if (var3 == null) {
            return this.P(this.k);
         }

         if (!this.k) {
            return this.P(true);
         }
      } catch (Pl var4) {
         throw g<"Ñ">(var4, 139891833782044780L, var1);
      }

      return var10000.P(false);
   }

   @Override
   protected CJQ j() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AU.c J
      // 03: ldc2_w 114616393124075
      // 06: lxor
      // 07: lstore 1
      // 08: new a/C0E
      // 0b: dup
      // 0c: invokespecial a/C0E.<init> ()V
      // 0f: astore 4
      // 11: ldc2_w 8651193029188462681
      // 14: lload 1
      // 15: invokedynamic Ñ (JJ)Ljava/lang/String; bsm=a/AU.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 4
      // 1c: sipush 17212
      // 1f: ldc2_w 8100725898588372392
      // 22: lload 1
      // 23: lxor
      // 24: invokedynamic w (IJ)Ljava/lang/String; bsm=a/AU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: aload 0
      // 2a: getfield a/AU.k Z
      // 2d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 30: invokevirtual a/C0E.z (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 33: astore 3
      // 34: aload 0
      // 35: invokevirtual a/AU.H ()Ljava/util/List;
      // 38: aload 4
      // 3a: invokestatic a/Xj.R (Ljava/lang/Iterable;La/C0E;)La/C0E;
      // 3d: aload 3
      // 3e: ifnonnull 72
      // 41: ldc2_w 8651317840164478682
      // 44: lload 1
      // 45: invokedynamic Ñ (JJ)Z bsm=a/AU.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ifeq 68
      // 4d: goto 5a
      // 50: ldc2_w 8650438916504940944
      // 53: lload 1
      // 54: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/AU.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: bipush 0
      // 5b: goto 69
      // 5e: ldc2_w 8650438916504940944
      // 61: lload 1
      // 62: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/AU.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: bipush 1
      // 69: ldc2_w 8651270028029629526
      // 6c: lload 1
      // 6d: invokedynamic Ñ (ZJJ)V bsm=a/AU.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: areturn
      // try (22 -> 32): 33 a/Pl
      // try (28 -> 39): 39 a/Pl
   }

   @Override
   protected void r(CJQ param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/AU.c J
      // 03: ldc2_w 109784090631828
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1265443469707330010
      // 0b: lload 2
      // 0c: invokedynamic Ñ (JJ)Ljava/lang/String; bsm=a/AU.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: aload 4
      // 16: ifnull 41
      // 19: invokestatic a/Xj.N (La/CJQ;)Z
      // 1c: ifeq 40
      // 1f: goto 2c
      // 22: ldc2_w -1264522226923640849
      // 25: lload 2
      // 26: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/AU.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: aload 0
      // 2d: aload 1
      // 2e: invokevirtual a/CJQ.i ()Z
      // 31: invokevirtual a/AU.P (Z)La/AU;
      // 34: pop
      // 35: return
      // 36: ldc2_w -1264522226923640849
      // 39: lload 2
      // 3a: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/AU.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: aload 1
      // 41: aload 4
      // 43: ifnull 65
      // 46: invokevirtual a/CJQ.p ()Z
      // 49: ifne 64
      // 4c: goto 59
      // 4f: ldc2_w -1264522226923640849
      // 52: lload 2
      // 53: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/AU.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: return
      // 5a: ldc2_w -1264522226923640849
      // 5d: lload 2
      // 5e: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/AU.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: aload 1
      // 65: invokevirtual a/CJQ.e ()La/C0E;
      // 68: invokestatic a/Xj.f (La/C0E;)Ljava/lang/Boolean;
      // 6b: astore 5
      // 6d: aload 4
      // 6f: ifnull a0
      // 72: aload 5
      // 74: ifnull 9b
      // 77: goto 84
      // 7a: ldc2_w -1264522226923640849
      // 7d: lload 2
      // 7e: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/AU.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: aload 0
      // 85: aload 5
      // 87: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 8a: invokevirtual a/AU.P (Z)La/AU;
      // 8d: pop
      // 8e: goto 9b
      // 91: ldc2_w -1264522226923640849
      // 94: lload 2
      // 95: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/AU.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: athrow
      // 9b: aload 0
      // 9c: aload 1
      // 9d: invokespecial a/AI.r (La/CJQ;)V
      // a0: ldc2_w -1265321992696084315
      // a3: lload 2
      // a4: invokedynamic Ñ (JJ)Z bsm=a/AU.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: ifeq c4
      // ac: ldc "m04xR"
      // ae: ldc2_w -1265243126549683345
      // b1: lload 2
      // b2: invokedynamic Ñ (Ljava/lang/Object;JJ)V bsm=a/AU.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: goto c4
      // ba: ldc2_w -1264522226923640849
      // bd: lload 2
      // be: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/AU.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c3: athrow
      // c4: return
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 24): 24 a/Pl
      // try (29 -> 33): 34 a/Pl
      // try (31 -> 39): 39 a/Pl
      // try (47 -> 51): 52 a/Pl
      // try (49 -> 61): 62 a/Pl
      // try (69 -> 77): 78 a/Pl
   }

   public static void m(String var0) {
      e = var0;
   }

   public static String Y() {
      return e;
   }

   static {
      long var9 = c ^ 113433536823618L;
      d();
      g<"Ñ">("Dy9oY", -5645560205189956423L, var9);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[2];
      int var5 = 0;
      String var4 = "v\u009e\u0090\u008e<W\"$\u00179\u000b\u0011>¶K\u0018\u0010H\u009f´gû±\u009eÀ<õ5\u0085\t\u001e`Ë";
      int var6 = "v\u009e\u0090\u008e<W\"$\u00179\u000b\u0011>¶K\u0018\u0010H\u009f´gû±\u009eÀ<õ5\u0085\t\u001e`Ë".length();
      char var3 = 16;
      int var2 = -1;

      while (true) {
         byte[] var8 = var0.doFinal(var4.substring(++var2, var2 + var3).getBytes("ISO-8859-1"));
         String var13 = b(var8).intern();
         byte var10001 = -1;
         var7[var5++] = var13;
         if ((var2 += var3) >= var6) {
            j = var7;
            n = new ConcurrentHashMap();
            p = b<"w">(604, 1270942339056153952L ^ var9);
            return;
         }

         var3 = var4.charAt(var2);
      }
   }

   private static Pl b(Pl var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1688;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = n.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])o.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            o.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/AU", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = j[var5].getBytes("ISO-8859-1");
      String var13 = b(((Cipher)var4[0]).doFinal(var9));
      var10000 = n.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String b(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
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
         throw new RuntimeException("a/AU" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (P[var4] != null) {
         return var4;
      }

      Object var5 = D[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 19;
         case 1 -> 53;
         case 2 -> 39;
         case 3 -> 36;
         case 4 -> 18;
         case 5 -> 56;
         case 6 -> 21;
         case 7 -> 22;
         case 8 -> 31;
         case 9 -> 10;
         case 10 -> 28;
         case 11 -> 46;
         case 12 -> 54;
         case 13 -> 20;
         case 14 -> 40;
         case 15 -> 14;
         case 16 -> 47;
         case 17 -> 35;
         case 18 -> 41;
         case 19 -> 11;
         case 20 -> 1;
         case 21 -> 50;
         case 22 -> 59;
         case 23 -> 16;
         case 24 -> 58;
         case 25 -> 37;
         case 26 -> 49;
         case 27 -> 29;
         case 28 -> 62;
         case 29 -> 24;
         case 30 -> 42;
         case 31 -> 63;
         case 32 -> 32;
         case 33 -> 55;
         case 34 -> 51;
         case 35 -> 4;
         case 36 -> 27;
         case 37 -> 23;
         case 38 -> 57;
         case 39 -> 38;
         case 40 -> 52;
         case 41 -> 7;
         case 42 -> 12;
         case 43 -> 60;
         case 44 -> 13;
         case 45 -> 33;
         case 46 -> 44;
         case 47 -> 8;
         case 48 -> 45;
         case 49 -> 43;
         case 50 -> 3;
         case 51 -> 34;
         case 52 -> 17;
         case 53 -> 30;
         case 54 -> 5;
         case 55 -> 26;
         case 56 -> 6;
         case 57 -> 48;
         case 58 -> 0;
         case 59 -> 2;
         case 60 -> 61;
         case 61 -> 15;
         case 62 -> 9;
         default -> 25;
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

      P[var4] = new String(var13);
      return var4;
   }

   private static void d() {
      D[0] = "N0#\u000b";
      D[1] = "?Hd\u0000";
      D[2] = "\u0011\u001d\u001e>3]\u001a\u0012\u000fqNE\t\u0015\u00068";
      D[3] = "EC\u001bQ";
      D[4] = boolean.class;
      P[4] = "java/lang/Boolean";
      D[5] = void.class;
      P[5] = "java/lang/Void";
      D[6] = "QV+1p\u0011ZY:~\u0011\u001fQR>$";
      D[7] = "$\b.!vc7M^;\n{3\\,52{2\n^.ak*Wf.`=X";
      D[8] = "j4\u000b<#%,2\u001a'F!P5\u0006#6=3\u007f\u000f76Yl4\u0006=/&<q\u0015,F";
      D[9] = "dD\u00174wXw\u0001g\u0015\u000b\u0006f\u0007\u0003?`\u000f)N\u001fD";
      D[10] = "y\u001eW\u001fgyj['\n\u001b'{]C\u0014p.4\u0014_o'%tEN\u0010w`gT'";
      D[11] = "6\twlYJp\u000ffw<V\f\bzsLRoBsgL6";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = D[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(P[var4], false, AU.class.getClassLoader());
            D[var4] = var5;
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
      Object var5 = D[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = P[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            D[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  D[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(474710708260153L, 0L);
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
      Object var5 = D[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = P[var4];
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
            D[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(474710708260153L, 0L);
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
                  D[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(474710708260153L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 244 && var8 != 'H' && var8 != 248 && var8 != 'V') {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)D[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 205) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 209) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)D[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 244) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'H') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 248) {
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

   private static CallSite g(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/AU" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
