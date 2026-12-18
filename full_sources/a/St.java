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

public class St extends _A<pq> {
   public static final St o;
   public static final long W;
   private static final long a = odd.vL(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[24];
   private static final String[] f = new String[24];

   private St(int var1, char var2, short var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      super(
         new QR(
            a<"r">(22026, 3508949859996561750L ^ var4),
            List.of(new FC(a<"r">(17319, 2241480099095405818L ^ var4), new lR(b<"Ñ">(-6482813942354364476L, var4), null, false))),
            List.of()
         ),
         pq.class
      );
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean Q(pq var1, int var2) {
      long var3 = a ^ 101826492654735L;
      throw b<"É">(this, var2, b<"Ñ">(2467990903784141781L, var3), 2468145645380035462L, var3);
   }

   public int X(pq param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/St.a J
      // 03: ldc2_w 29541208858416
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -2740238264105886810
      // 0b: lload 3
      // 0c: invokedynamic E (JJ)I bsm=a/St.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: iload 2
      // 14: iload 5
      // 16: ifeq 4b
      // 19: lookupswitch 53 1 0 29
      // 2c: ldc2_w -2740375783085555696
      // 2f: lload 3
      // 30: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/St.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: bipush 0
      // 38: anewarray 106
      // 3b: invokevirtual a/pq.r ([Ljava/lang/Object;)I
      // 3e: goto 4b
      // 41: ldc2_w -2740375783085555696
      // 44: lload 3
      // 45: invokedynamic E (Ljava/lang/Object;JJ)La/Pl; bsm=a/St.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: goto 63
      // 4e: aload 0
      // 4f: iload 2
      // 50: ldc2_w -2740106186210031563
      // 53: lload 3
      // 54: invokedynamic Ñ (JJ)La/f9; bsm=a/St.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: ldc2_w -2738229111684917191
      // 5c: lload 3
      // 5d: invokedynamic É (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/St.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (11 -> 20): 21 a/Pl
   }

   public float B(pq var1, int var2) {
      long var3 = a ^ 81772838361598L;
      throw b<"É">(this, var2, b<"Ñ">(-2362213139666713285L, var3), -2363954808641413385L, var3);
   }

   public CharSequence R(pq var1, int var2) {
      long var3 = a ^ 77411646519331L;
      throw b<"É">(this, var2, b<"Ñ">(9146205426899435831L, var3), 9145834032881254186L, var3);
   }

   public Object R(pq var1, int var2) {
      long var3 = a ^ 113394171594236L;
      throw b<"É">(this, var2, b<"Ñ">(231336564786013035L, var3), 230711481802474229L, var3);
   }

   static {
      long var16 = a ^ 22094823412221L;
      long var10001 = var16 ^ 29225948379120L;
      int var18 = (int)((var16 ^ 29225948379120L) >>> 32);
      int var19 = (int)((var16 ^ 29225948379120L) << 32 >>> 48);
      int var20 = (int)(var10001 << 48 >>> 48);
      b();
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var16 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[2];
      int var12 = 0;
      String var11 = ",\u0083ï\u0083\u008c\u0091#àT·)äP\u009cklDÀèÐc\u0091æ¨\u00105Åñ]j\u0099¤\u0083T\u001f9\u000f\u0018ÁQ\u0014";
      int var13 = ",\u0083ï\u0083\u008c\u0091#àT·)äP\u009cklDÀèÐc\u0091æ¨\u00105Åñ]j\u0099¤\u0083T\u001f9\u000f\u0018ÁQ\u0014".length();
      char var10 = 24;
      int var9 = -1;

      while (true) {
         byte[] var15 = var7.doFinal(var11.substring(++var9, var9 + var10).getBytes("ISO-8859-1"));
         String var26 = a(var15).intern();
         byte var23 = -1;
         var14[var12++] = var26;
         if ((var9 += var10) >= var13) {
            b = var14;
            c = new ConcurrentHashMap();
            Cipher var2;
            var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var3 = 1; var3 < 8; var3++) {
               var10003[var3] = (byte)(var16 << var3 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var4 = 5888449884382881044L;
            byte[] var6 = var2.doFinal(
               new byte[]{
                  (byte)(var4 >>> 56),
                  (byte)(var4 >>> 48),
                  (byte)(var4 >>> 40),
                  (byte)(var4 >>> 32),
                  (byte)(var4 >>> 24),
                  (byte)(var4 >>> 16),
                  (byte)(var4 >>> 8),
                  (byte)var4
               }
            );
            long var29 = (var6[0] & 255L) << 56
               | (var6[1] & 255L) << 48
               | (var6[2] & 255L) << 40
               | (var6[3] & 255L) << 32
               | (var6[4] & 255L) << 24
               | (var6[5] & 255L) << 16
               | (var6[6] & 255L) << 8
               | var6[7] & 255L;
            byte var25 = -1;
            long var0 = var29;
            W = var0;
            o = new St(var18, (char)var19, (short)var20);
            return;
         }

         var10 = var11.charAt(var9);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 337;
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
         throw new RuntimeException("a/St", var11);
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
         throw new RuntimeException("a/St" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 18;
         case 1 -> 41;
         case 2 -> 9;
         case 3 -> 55;
         case 4 -> 27;
         case 5 -> 16;
         case 6 -> 43;
         case 7 -> 38;
         case 8 -> 1;
         case 9 -> 10;
         case 10 -> 54;
         case 11 -> 3;
         case 12 -> 40;
         case 13 -> 22;
         case 14 -> 25;
         case 15 -> 2;
         case 16 -> 7;
         case 17 -> 62;
         case 18 -> 0;
         case 19 -> 51;
         case 20 -> 5;
         case 21 -> 37;
         case 22 -> 47;
         case 23 -> 49;
         case 24 -> 61;
         case 25 -> 50;
         case 26 -> 6;
         case 27 -> 8;
         case 28 -> 4;
         case 29 -> 48;
         case 30 -> 30;
         case 31 -> 57;
         case 32 -> 14;
         case 33 -> 59;
         case 34 -> 63;
         case 35 -> 26;
         case 36 -> 52;
         case 37 -> 12;
         case 38 -> 19;
         case 39 -> 45;
         case 40 -> 36;
         case 41 -> 46;
         case 42 -> 34;
         case 43 -> 58;
         case 44 -> 33;
         case 45 -> 23;
         case 46 -> 28;
         case 47 -> 60;
         case 48 -> 11;
         case 49 -> 39;
         case 50 -> 21;
         case 51 -> 44;
         case 52 -> 13;
         case 53 -> 42;
         case 54 -> 53;
         case 55 -> 31;
         case 56 -> 24;
         case 57 -> 32;
         case 58 -> 17;
         case 59 -> 56;
         case 60 -> 29;
         case 61 -> 35;
         case 62 -> 15;
         default -> 20;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      e[0] = "^9 @";
      e[1] = "zzd\u0004";
      e[2] = int.class;
      f[2] = "java/lang/Integer";
      e[3] = "5giSN$>hx\u001c2=1rv_\u0005\r'ezB\u0014!0h";
      e[4] = "\rx7N";
      e[5] = "\u000b\u0005Vp";
      e[6] = "\u000ezNY";
      e[7] = "\u0015@\rw\t\u001b\u001eO\u001c8d\u001f\u001eS(sV\u0002\u001aO\u0018s";
      e[8] = float.class;
      f[8] = "java/lang/Float";
      e[9] = "o\t\u0012PU?d\u0006\u0003\u001f41o\r\u0007E";
      e[10] = boolean.class;
      f[10] = "java/lang/Boolean";
      e[11] = ". M\u0019b[x\u007f@`\u0006$. M\u0019b[x\u007f@";
      e[12] = "\u000fA\u0006 L\u0007Y\u001e\u000bY\fx\u000fA\u0006 L\u0007Y\u001e\u000b";
      e[13] = "nUM72khODpMUW\u0003C46h/PN6+\u000fnPP1r2kY\\=M2;YWo o6]\u001d\r";
      e[14] = "Dq]e8}BkT\"Gz}\"R\"{&@'[.w\u0019\u0011*\u0001&~fGu\f_}&\u001br\u00043?cF|=";
      e[15] = "Uf6AJ>S|?\u00065\u0010l08BN=\u0014c5@SZUc+G\ngPj'K5g\u000b0?\u0000Mf\u001c|6{";
      e[16] = "Yp]3R\u0002_jTt-6`&S0V\u0001\u0018u^2KfYu@5\u0012[\\|L9-_\u000fg\u00016\u0010Z\u0006k\r\t";
      e[17] = "'W>XX\u0004!M7\u001f'\t\u001e\u0007/Y[\u0012}\u0004d\u001fA`$Le\u001eU\u0003'\u0007#\u0004'";
      e[18] = "*ie(\u001c(,sloc\u0015\u0013?k+\u0018+klf)\u0005L*lx.\\q/et\"cs*?>(\u00130sni\u0012";
      e[19] = "\u0010]/y\u00152\u0010H?kx\f+\u001e1zDq\u0016\u001b8vHN";
      e[20] = "|fD's9z|M`\f\u0007E0J$w:=cG&j]|cY!3`yjU-\fc,rHwl`}6\u0015\u001d";
      e[21] = "e\u0014L_@`3KA&:\u001fe\u0014L_@`3KA";
      e[22] = "`\u0004$)!\u00126[)Pwm`\u0004$)!\u00126[)";
      e[23] = "i\u0017\"J\u001e=?H/3mBi\u0017\"J\u001e=?H/";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, St.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(640029120257169L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(640029120257169L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(640029120257169L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 213 && var8 != 'H' && var8 != 209 && var8 != 243) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 201) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'E') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 213) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'H') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 209) {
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
         throw new RuntimeException("a/St" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
