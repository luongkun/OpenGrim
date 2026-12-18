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

public abstract sealed class CFw permits CF9, CFe, CF3, CF5, CFn {
   private @Nullable OB e;
   private @Nullable OB L;
   private tI j;
   private boolean W;
   private boolean g;
   private long v;
   private static int w;
   private static final long f = odd.gW(MethodHandles.lookup().lookupClass());
   private static final long[] h;
   private static final ConcurrentMap i;
   private static final Map k = new HashMap(13);
   private static final Object[] l = new Object[13];
   private static final String[] m = new String[13];

   public CFw() {
      long var1 = f ^ 39609318197315L;
      super();
      this.j = b<"Ö">(-4010795755775933491L, var1);
   }

   public OB l() {
      long var1 = f ^ 82586604338471L;
      int var3 = (int)((var1 ^ 5788049520840L) >>> 56);
      long var4 = (var1 ^ 5788049520840L) << 8 >>> 8;
      byte var10002 = (byte)var3;
      Object[] var10004 = new Object[]{null, this.e, var4};
      var10004[0] = Integer.valueOf(var10002);
      return b<"Y">(var10004, 9021600174004391694L, var1);
   }

   public OB s() {
      long var1 = f ^ 110498534267848L;
      int var3 = (int)((var1 ^ 46318579244583L) >>> 56);
      long var4 = (var1 ^ 46318579244583L) << 8 >>> 8;
      byte var10002 = (byte)var3;
      Object[] var10004 = new Object[]{null, this.L, var4};
      var10004[0] = Integer.valueOf(var10002);
      return b<"Y">(var10004, -7215884889890575903L, var1);
   }

   public long E() {
      return this.v;
   }

   public tI N() {
      return this.j;
   }

   public void v() {
      long var1 = f ^ 33292055649840L;
      this.W = (boolean)a<"p">(13327, 4818853486170704361L ^ var1);
   }

   public boolean Z() {
      return this.W;
   }

   public void c() {
      long var1 = f ^ 58988924396069L;
      this.g = (boolean)a<"p">(13327, 4818898158180333052L ^ var1);
   }

   public boolean A() {
      return this.g;
   }

   void G(Object[] var1) {
      this.v = (Long)var1[0];
   }

   void U(Object[] var1) {
      long var3 = (Long)var1[1];
      OB var2 = (OB)var1[0];
      var3 = f ^ var3;
      this.e = var2;
      this.L = var2;
      this.j = b<"Ö">(-3753600168203927437L, var3);
      this.W = (boolean)a<"p">(30781, 1801980663406137367L ^ var3);
      this.g = (boolean)a<"p">(30781, 1801980663406137367L ^ var3);
   }

   void A(Object[] var1) {
      this.L = (OB)var1[0];
      this.j = (tI)var1[1];
   }

   void s(Object[] var1) {
      this.e = null;
      this.L = null;
   }

   private static OB q(Object @Nullable [] param0) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 4
      // 0c: dup
      // 0d: bipush 2
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 2
      // 16: dup
      // 17: bipush 1
      // 18: aaload
      // 19: checkcast a/OB
      // 1c: astore 1
      // 1d: pop
      // 1e: iload 4
      // 20: i2l
      // 21: bipush 56
      // 23: lshl
      // 24: lload 2
      // 25: bipush 8
      // 27: lshl
      // 28: bipush 8
      // 2a: lushr
      // 2b: lor
      // 2c: getstatic a/CFw.f J
      // 2f: lxor
      // 30: lstore 5
      // 32: ldc2_w 5038858445993385239
      // 35: lload 5
      // 37: invokedynamic Y (JJ)I bsm=a/CFw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: istore 7
      // 3e: aload 1
      // 3f: iload 7
      // 41: ifeq 6a
      // 44: ifnonnull 69
      // 47: goto 55
      // 4a: ldc2_w 5038755658844856412
      // 4d: lload 5
      // 4f: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CFw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: new java/lang/IllegalStateException
      // 58: dup
      // 59: aconst_null
      // 5a: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 5d: athrow
      // 5e: ldc2_w 5038755658844856412
      // 61: lload 5
      // 63: invokedynamic Y (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/CFw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: aload 1
      // 6a: areturn
      // try (36 -> 40): 41 java/lang/IllegalStateException
      // try (39 -> 50): 50 java/lang/IllegalStateException
   }

   public static void R(int var0) {
      w = var0;
   }

   public static int n() {
      return w;
   }

   public static int j() {
      int var0 = n();
      return var0 == 0 ? 106 : 0;
   }

   static {
      long var11 = f ^ 95172208447065L;
      a();
      b<"Y">(0, -3581374678062898267L, var11);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "\u0014\u0093+ªP©ºú)\u0081ÙÏRË\u0098\u0093";
      int var5 = "\u0014\u0093+ªP©ºú)\u0081ÙÏRË\u0098\u0093".length();
      byte var2 = 0;

      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         var10001 = var3++;
         long var8 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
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
         long var10004 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         byte var14 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      h = var6;
      i = new ConcurrentHashMap();
   }

   private static IllegalStateException a(IllegalStateException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9153;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = i.get(var14);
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
         throw new RuntimeException("a/CFw", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = i.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/CFw" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      }

      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 4;
         case 1 -> 39;
         case 2 -> 16;
         case 3 -> 18;
         case 4 -> 47;
         case 5 -> 10;
         case 6 -> 37;
         case 7 -> 57;
         case 8 -> 25;
         case 9 -> 34;
         case 10 -> 15;
         case 11 -> 29;
         case 12 -> 17;
         case 13 -> 0;
         case 14 -> 31;
         case 15 -> 21;
         case 16 -> 42;
         case 17 -> 32;
         case 18 -> 59;
         case 19 -> 48;
         case 20 -> 38;
         case 21 -> 9;
         case 22 -> 22;
         case 23 -> 5;
         case 24 -> 27;
         case 25 -> 30;
         case 26 -> 60;
         case 27 -> 28;
         case 28 -> 1;
         case 29 -> 58;
         case 30 -> 63;
         case 31 -> 2;
         case 32 -> 49;
         case 33 -> 19;
         case 34 -> 50;
         case 35 -> 14;
         case 36 -> 35;
         case 37 -> 53;
         case 38 -> 40;
         case 39 -> 7;
         case 40 -> 8;
         case 41 -> 61;
         case 42 -> 33;
         case 43 -> 26;
         case 44 -> 62;
         case 45 -> 36;
         case 46 -> 24;
         case 47 -> 56;
         case 48 -> 52;
         case 49 -> 23;
         case 50 -> 44;
         case 51 -> 6;
         case 52 -> 43;
         case 53 -> 46;
         case 54 -> 41;
         case 55 -> 20;
         case 56 -> 55;
         case 57 -> 51;
         case 58 -> 11;
         case 59 -> 13;
         case 60 -> 12;
         case 61 -> 54;
         case 62 -> 45;
         default -> 3;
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

      m[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      l[0] = "7o@:";
      l[1] = "\u0003bZf.";
      l[2] = "Jo_\b\u001fcA`NGxcLkN\b]\\To]\ftwCkY\u001dX`N";
      l[3] = int.class;
      m[3] = "java/lang/Integer";
      l[4] = void.class;
      m[4] = "java/lang/Void";
      l[5] = "7\u0016^E\u00134B6UJ\u0002{#8^A\u0006!W";
      l[6] = "iv\u0010\u0000";
      l[7] = "-\u00054\u0018qN&\n%W\u0010@-\u0001!\r";
      l[8] = "V\u0002AeL\u0011\u0013\u0003\u001011@o\u0002\u001cl]\u0012\u000bB\u001a$M)VZE8\nM\u0016\\\r(1";
      l[9] = "ZGD\u001bN{\u001fF\u0015O3\u0019cD\u0001\u0017R-Y\u0007I\u0015]CX\u0012\u0015\u0016W'\bC\u001a[3";
      l[10] = "UMN\u001fX\u0005QT\rd\tyUMN\u001fX\u0005QT\r";
      l[11] = "NkTus}\u000bj\u0005!\u000e'wh\u0011yo+M+Y{`E";
      l[12] = "e6\u0010\u0007/\u0004 7ASRE\\4CD3Y7e\u001d\\ <`b\u0013\u0006>N->M\u0006R";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = l[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4], false, CFw.class.getClassLoader());
            l[var4] = var5;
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = m[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            l[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  l[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(514094661174605L, 0L);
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = m[var4];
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
            l[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(514094661174605L, 0L);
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
                  l[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(514094661174605L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'B' && var8 != 'm' && var8 != 214 && var8 != 234) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)l[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'b') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'Y') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)l[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'B') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'm') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 214) {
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
         throw new RuntimeException("a/CFw" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
