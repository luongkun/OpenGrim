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
import java.util.Iterator;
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
import lombok.Generated;
import org.jspecify.annotations.Nullable;

public class dW implements K8 {
   private float u;
   private float o;
   private int f;
   private List<Bb> e;
   private static final Map<String, dW> a;
   private static final long b = odd.Kr(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[14];
   private static final String[] i = new String[14];

   @Override
   public void f(C0E param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/dW.b J
      // 03: ldc2_w 35302949786991
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 4949748772393646573
      // 0b: lload 2
      // 0c: invokedynamic é (JJ)Z bsm=a/dW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: aload 1
      // 13: sipush 10478
      // 16: ldc2_w 2669272657571604780
      // 19: lload 2
      // 1a: lxor
      // 1b: invokedynamic m (IJ)Ljava/lang/String; bsm=a/dW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: invokestatic a/kd.L (La/C0E;Ljava/lang/String;)F
      // 23: putfield a/dW.u F
      // 26: istore 4
      // 28: aload 0
      // 29: aload 1
      // 2a: sipush 25048
      // 2d: ldc2_w 1621307856803504155
      // 30: lload 2
      // 31: lxor
      // 32: invokedynamic m (IJ)Ljava/lang/String; bsm=a/dW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: invokestatic a/kd.L (La/C0E;Ljava/lang/String;)F
      // 3a: putfield a/dW.o F
      // 3d: aload 0
      // 3e: aload 1
      // 3f: sipush 17366
      // 42: ldc2_w 132062480129917462
      // 45: lload 2
      // 46: lxor
      // 47: invokedynamic m (IJ)Ljava/lang/String; bsm=a/dW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: bipush 0
      // 4d: invokestatic a/kd.q (La/C0E;Ljava/lang/String;I)I
      // 50: putfield a/dW.f I
      // 53: aload 0
      // 54: aload 1
      // 55: sipush 20920
      // 58: ldc2_w 603337739879747705
      // 5b: lload 2
      // 5c: lxor
      // 5d: invokedynamic m (IJ)Ljava/lang/String; bsm=a/dW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: invokedynamic get ()Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/Bb.<init> ()V, ()La/Bb; ]
      // 67: invokevirtual a/dW.l (La/C0E;Ljava/lang/String;Ljava/util/function/Supplier;)Ljava/util/List;
      // 6a: astore 5
      // 6c: aload 0
      // 6d: aload 5
      // 6f: iload 4
      // 71: ifne 86
      // 74: ifnull 89
      // 77: goto 84
      // 7a: ldc2_w 4949691656328513742
      // 7d: lload 2
      // 7e: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/dW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: aload 5
      // 86: goto 90
      // 89: new java/util/ArrayList
      // 8c: dup
      // 8d: invokespecial java/util/ArrayList.<init> ()V
      // 90: putfield a/dW.e Ljava/util/List;
      // 93: ldc2_w 4949833581016677885
      // 96: lload 2
      // 97: invokedynamic é (JJ)Z bsm=a/dW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: ifeq c9
      // 9f: iload 4
      // a1: ifeq bf
      // a4: goto b1
      // a7: ldc2_w 4949691656328513742
      // aa: lload 2
      // ab: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/dW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: athrow
      // b1: bipush 0
      // b2: goto c0
      // b5: ldc2_w 4949691656328513742
      // b8: lload 2
      // b9: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/dW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: athrow
      // bf: bipush 1
      // c0: ldc2_w 4949553357701000874
      // c3: lload 2
      // c4: invokedynamic é (ZJJ)V bsm=a/dW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: return
      // try (46 -> 51): 52 a/Pl
      // try (61 -> 68): 69 a/Pl
      // try (66 -> 75): 75 a/Pl
   }

   @Override
   public C0E Z() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/dW.b J
      // 03: ldc2_w 43490102159799
      // 06: lxor
      // 07: lstore 1
      // 08: new a/C0E
      // 0b: dup
      // 0c: invokespecial a/C0E.<init> ()V
      // 0f: astore 4
      // 11: aload 4
      // 13: sipush 10478
      // 16: ldc2_w 2669278609485125108
      // 19: lload 1
      // 1a: lxor
      // 1b: invokedynamic m (IJ)Ljava/lang/String; bsm=a/dW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: aload 0
      // 21: getfield a/dW.u F
      // 24: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 27: invokevirtual a/C0E.n (Ljava/lang/String;Ljava/lang/Number;)V
      // 2a: aload 4
      // 2c: sipush 25048
      // 2f: ldc2_w 1621310647311375555
      // 32: lload 1
      // 33: lxor
      // 34: invokedynamic m (IJ)Ljava/lang/String; bsm=a/dW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: aload 0
      // 3a: getfield a/dW.o F
      // 3d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 40: invokevirtual a/C0E.n (Ljava/lang/String;Ljava/lang/Number;)V
      // 43: aload 4
      // 45: sipush 17366
      // 48: ldc2_w 132057625999326926
      // 4b: lload 1
      // 4c: lxor
      // 4d: invokedynamic m (IJ)Ljava/lang/String; bsm=a/dW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: aload 0
      // 53: getfield a/dW.f I
      // 56: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 59: invokevirtual a/C0E.n (Ljava/lang/String;Ljava/lang/Number;)V
      // 5c: ldc2_w 8676188433150023255
      // 5f: lload 1
      // 60: invokedynamic é (JJ)Z bsm=a/dW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: aload 4
      // 67: sipush 20920
      // 6a: ldc2_w 603337129149443233
      // 6d: lload 1
      // 6e: lxor
      // 6f: invokedynamic m (IJ)Ljava/lang/String; bsm=a/dW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: aload 0
      // 75: aload 0
      // 76: getfield a/dW.e Ljava/util/List;
      // 79: invokevirtual a/dW.I (Ljava/util/List;)La/CJG;
      // 7c: invokevirtual a/C0E.w (Ljava/lang/String;La/CJQ;)V
      // 7f: istore 3
      // 80: aload 4
      // 82: iload 3
      // 83: ifne b7
      // 86: ldc2_w 8677278968785235571
      // 89: lload 1
      // 8a: invokedynamic é (JJ)Z bsm=a/dW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: ifeq ad
      // 92: goto 9f
      // 95: ldc2_w 8676415306655216662
      // 98: lload 1
      // 99: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/dW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: athrow
      // 9f: bipush 0
      // a0: goto ae
      // a3: ldc2_w 8676415306655216662
      // a6: lload 1
      // a7: invokedynamic é (Ljava/lang/Object;JJ)La/Pl; bsm=a/dW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: athrow
      // ad: bipush 1
      // ae: ldc2_w 8676379966891881656
      // b1: lload 1
      // b2: invokedynamic é (ZJJ)V bsm=a/dW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: areturn
      // try (53 -> 60): 61 a/Pl
      // try (56 -> 67): 67 a/Pl
   }

   public static @Nullable dW d(String var0) {
      long var1 = b ^ 81650268974224L;
      long var3 = var1 ^ 37068683819709L;
      return a.computeIfAbsent(var0, dW::R);
   }

   public static void E() {
      long var0 = b ^ 127871589867167L;
      boolean var10000 = b<"é">(-8124405041484963457L, var0);
      Iterator var3 = a.values().iterator();
      boolean var2 = var10000;

      label29:
      while (true) {
         if (var3.hasNext()) {
            dW var4 = (dW)var3.next();
            if (!var2) {
               break;
            }

            for (Bb var6 : var4.e) {
               if (!var2) {
                  continue label29;
               }

               ia.N().s().u(var6.r);
               if (!var2) {
                  break;
               }
            }

            if (var2) {
               continue;
            }
         }

         a.clear();
         break;
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static @Nullable dW R(long var0, String var2) {
      var0 = b ^ var0;
      boolean var10000 = b<"é">(1598305979181607794L, var0);
      long[] var4 = da.T(var2);
      boolean var3 = var10000;

      try {
         if (var4 == null) {
            return null;
         }
      } catch (Pl var13) {
         throw b<"é">(var13, 1598653413545957969L, var0);
      }

      dW var5 = new dW();
      var5.u = (float)var4[1];
      var5.o = (float)var4[2];
      var5.f = (int)var4[3];
      int var6 = (int)var4[4];
      ArrayList var7 = new ArrayList(var6);
      int var8 = 0;

      label45:
      while (var8 < var6) {
         Bb var9 = new Bb();
         if (4390729235556762662L < var0) {
            try {
               var8++;
               if (!var3) {
                  continue;
               }
            } catch (Pl var12) {
               throw b<"é">(var12, 1598653413545957969L, var0);
            }

            if (1L < var0) {
               break;
            }
         }

         do {
            try {
               var9.a(ia.N().s().t(var4[0], var8, (int)var4[1], (int)var4[2]));
               if (var3) {
                  return var5;
               }

               var7.add(var9);
            } catch (Pl var11) {
               throw b<"é">(var11, 1598653413545957969L, var0);
            }

            try {
               var8++;
               if (!var3) {
                  continue label45;
               }
            } catch (Pl var10) {
               throw b<"é">(var10, 1598653413545957969L, var0);
            }
         } while (1L >= var0);
         break;
      }

      var5.e = var7;
      return var5;
   }

   public int N() {
      return this.e.size();
   }

   @Generated
   public float p() {
      return this.u;
   }

   @Generated
   public float a() {
      return this.o;
   }

   @Generated
   public int H() {
      return this.f;
   }

   @Generated
   public List<Bb> W() {
      return this.e;
   }

   @Generated
   public dW h(float var1) {
      this.u = var1;
      return this;
   }

   @Generated
   public dW S(float var1) {
      this.o = var1;
      return this;
   }

   @Generated
   public dW C(int var1) {
      this.f = var1;
      return this;
   }

   @Generated
   public dW c(List<Bb> var1) {
      this.e = var1;
      return this;
   }

   static {
      b();
      long var0 = b ^ 83626843947877L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[4];
      int var7 = 0;
      String var6 = "ÍJÚTÐÚ\u0012ã·ãú\u0085ucbz\u0010¦\tÞ\u0099\\@ßÊ.2û\u000f\u0013ÂÉk";
      int var8 = "ÍJÚTÐÚ\u0012ã·ãú\u0085ucbz\u0010¦\tÞ\u0099\\@ßÊ.2û\u000f\u0013ÂÉk".length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     c = var9;
                     d = new ConcurrentHashMap();
                     a = new ConcurrentHashMap<>();
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "mIôþ&n{¦\u0085Ò\u009df\u0098ÈÊW\u0010\u0014;\u0083êÝ\u0089¡.1]\u009e\u0095u\u0098¹7";
                  var8 = "mIôþ&n{¦\u0085Ò\u009df\u0098ÈÊW\u0010\u0014;\u0083êÝ\u0089¡.1]\u009e\u0095u\u0098¹7".length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1393;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = d.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])g.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            g.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/dW", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = c[var5].getBytes("ISO-8859-1");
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
         throw new RuntimeException("a/dW" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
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
         case 0 -> 0;
         case 1 -> 48;
         case 2 -> 51;
         case 3 -> 32;
         case 4 -> 12;
         case 5 -> 53;
         case 6 -> 5;
         case 7 -> 34;
         case 8 -> 57;
         case 9 -> 62;
         case 10 -> 18;
         case 11 -> 26;
         case 12 -> 6;
         case 13 -> 54;
         case 14 -> 58;
         case 15 -> 45;
         case 16 -> 2;
         case 17 -> 63;
         case 18 -> 23;
         case 19 -> 49;
         case 20 -> 40;
         case 21 -> 19;
         case 22 -> 10;
         case 23 -> 11;
         case 24 -> 56;
         case 25 -> 3;
         case 26 -> 29;
         case 27 -> 50;
         case 28 -> 36;
         case 29 -> 42;
         case 30 -> 37;
         case 31 -> 21;
         case 32 -> 30;
         case 33 -> 38;
         case 34 -> 14;
         case 35 -> 41;
         case 36 -> 44;
         case 37 -> 46;
         case 38 -> 52;
         case 39 -> 16;
         case 40 -> 7;
         case 41 -> 27;
         case 42 -> 61;
         case 43 -> 17;
         case 44 -> 20;
         case 45 -> 1;
         case 46 -> 39;
         case 47 -> 35;
         case 48 -> 13;
         case 49 -> 31;
         case 50 -> 24;
         case 51 -> 28;
         case 52 -> 60;
         case 53 -> 59;
         case 54 -> 4;
         case 55 -> 8;
         case 56 -> 47;
         case 57 -> 22;
         case 58 -> 9;
         case 59 -> 25;
         case 60 -> 33;
         case 61 -> 43;
         case 62 -> 15;
         default -> 55;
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

   private static void b() {
      h[0] = "kV[\u0012";
      h[1] = ",#3O";
      h[2] = "260U";
      h[3] = boolean.class;
      i[3] = "java/lang/Boolean";
      h[4] = void.class;
      i[4] = "java/lang/Void";
      h[5] = "_7\u001f\\";
      h[6] = "\u000bo=|F_\u0000`,3'Q\u000bk(i";
      h[7] = "\u000ep^N\u0001iMz\u0000Oy\u001f58\u0004]H(V8_\u0017\u0016V";
      h[8] = "\r\u0005+~@iH\by).s4Cpa\u001fqWC++A\u000f";
      h[9] = "nnjKQ\u0015+c8\u001c?*W(1T\u000e\r4(j\u001ePsmm<\u001d]\u0016l\u007faF?";
      h[10] = "5*?_\u0003\u001bv a^{\\\u000ebeLJZmb>\u0006\u0014$4'h\u0005\u0019A555^{";
      h[11] = "$)Q\u00155RefO\u007fcn *S\u0003l\fu'F\u001e\nW$kS\u0019h\u0002)~N\u007f";
      h[12] = "[QH_&K\u001e\\\u001a\bHVb\u0017\u0013@yS\u0001\u0017H\n'-";
      h[13] = "N\u0003\u007fn\u001f{\r\t!og$uK%}V:\u0016K~7\bD";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, dW.class.getClassLoader());
            h[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            h[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(488333986760150L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            h[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(488333986760150L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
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
            var23 = f(488333986760150L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'R' && var8 != 'B' && var8 != 'a' && var8 != 209) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'p') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 233) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'R') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'B') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'a') {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/dW" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
