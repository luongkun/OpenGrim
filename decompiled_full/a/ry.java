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
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class ry {
   private static boolean O;
   private static final long a = odd.XX(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[8];
   private static final String[] f = new String[8];

   static List b(Object[] var0) {
      String var1 = (String)var0[3];
      Function var5 = (Function)var0[1];
      List var2 = (List)var0[0];
      long var3 = (Long)var0[2];
      var3 = a ^ var3;
      long var6 = var3 ^ 42500447207657L;
      long var8 = var3 ^ 85346276729409L;
      ArrayList var10 = new ArrayList(Objects.requireNonNull(var2, () -> {
         var6 = a ^ var6;
         return var1 + a<"m">(12981, 3676163813424073158L ^ var6);
      }));
      Iterator var11 = var10.iterator();

      while (true) {
         if (var11.hasNext()) {
            Object var12 = var11.next();
            if (var3 <= 0L) {
               break;
            }

            Objects.requireNonNull(var12, () -> {
               var8 = a ^ var8;
               return var1 + a<"m">(17688, 6734651193943268546L ^ var8);
            });
            if (0L < var3) {
               continue;
            }
         }

         var10.sort(Comparator.comparing(var5));
         break;
      }

      int var15 = 1;

      while (var15 < var10.size()) {
         String var16 = (String)var5.apply(var10.get(var15 - 1));
         if (1L <= var3) {
            try {
               if (var16.equals(var5.apply(var10.get(var15)))) {
                  Object var10002 = null;
                  Object var10003 = null;
                  throw new IllegalArgumentException((String)null);
               }
            } catch (IllegalArgumentException var13) {
               throw b<"Ù">(var13, -2623541419923850114L, var3);
            }

            var15++;
         }

         if (1L > var3) {
            break;
         }
      }

      return List.copyOf(var10);
   }

   static int x(Object[] param0) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/util/List
      // 11: astore 4
      // 13: pop
      // 14: getstatic a/ry.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: ldc2_w -6166281068789480666
      // 1d: lload 2
      // 1e: invokedynamic Ù (JJ)Z bsm=a/ry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: bipush 0
      // 24: istore 7
      // 26: istore 6
      // 28: iload 7
      // 2a: aload 4
      // 2c: invokeinterface java/util/List.size ()I 1
      // 31: if_icmpge 8b
      // 34: aload 0
      // 35: bipush 2
      // 36: aaload
      // 37: checkcast java/util/function/Function
      // 3a: aload 4
      // 3c: iload 7
      // 3e: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 43: invokeinterface java/util/function/Function.apply (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 48: checkcast java/lang/String
      // 4b: aload 0
      // 4c: bipush 3
      // 4d: aaload
      // 4e: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 51: iload 6
      // 53: lload 2
      // 54: ldc2_w 8427004524571536579
      // 57: lcmp
      // 58: ifgt 60
      // 5b: ifeq 92
      // 5e: iload 6
      // 60: ifeq 82
      // 63: goto 70
      // 66: ldc2_w -6166484766555026043
      // 69: lload 2
      // 6a: invokedynamic Ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: ifeq 83
      // 73: goto 80
      // 76: ldc2_w -6166484766555026043
      // 79: lload 2
      // 7a: invokedynamic Ù (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: iload 7
      // 82: ireturn
      // 83: iinc 7 1
      // 86: iload 6
      // 88: ifne 28
      // 8b: lload 2
      // 8c: lconst_0
      // 8d: lcmp
      // 8e: iflt 34
      // 91: bipush -1
      // 92: ireturn
      // try (27 -> 48): 49 java/lang/IllegalArgumentException
      // try (46 -> 54): 55 java/lang/IllegalArgumentException
   }

   public static void y(boolean var0) {
      O = var0;
   }

   public static boolean k() {
      return O;
   }

   public static boolean W() {
      boolean var0 = k();
      return !var0;
   }

   static {
      long var9 = a ^ 32023053951068L;
      a();
      b<"Ù">(false, 954431620738473982L, var9);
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
      String var4 = "oåQºÌo\u0092\u0007`zD?\u0018Öj¬I\u009e\u0019ÇTb}\u001d\u0004\nÐU\u001c\f}O5~¡=\u0087\u0084lMEé\u009aâã1´\u0092ø\u0087\u0013\u009a\u008c¸\u0006ú(êÇ\u0005k»¾\u009b>r#S{ú2L¢Q\u008bCÂ\u0013ó]Ñðs\u0085üÒCBhÌ\u0000ýSj\u0086Ô\u0005";
      int var6 = "oåQºÌo\u0092\u0007`zD?\u0018Öj¬I\u009e\u0019ÇTb}\u001d\u0004\nÐU\u001c\f}O5~¡=\u0087\u0084lMEé\u009aâã1´\u0092ø\u0087\u0013\u009a\u008c¸\u0006ú(êÇ\u0005k»¾\u009b>r#S{ú2L¢Q\u008bCÂ\u0013ó]Ñðs\u0085üÒCBhÌ\u0000ýSj\u0086Ô\u0005"
         .length();
      char var3 = '8';
      int var2 = -1;

      while (true) {
         byte[] var8 = var0.doFinal(var4.substring(++var2, var2 + var3).getBytes("ISO-8859-1"));
         String var13 = a(var8).intern();
         byte var10001 = -1;
         var7[var5++] = var13;
         if ((var2 += var3) >= var6) {
            b = var7;
            c = new ConcurrentHashMap();
            return;
         }

         var3 = var4.charAt(var2);
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 3438;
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
         throw new RuntimeException("a/ry", var11);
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
         throw new RuntimeException("a/ry" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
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
         case 0 -> 53;
         case 1 -> 59;
         case 2 -> 30;
         case 3 -> 0;
         case 4 -> 33;
         case 5 -> 2;
         case 6 -> 43;
         case 7 -> 50;
         case 8 -> 25;
         case 9 -> 19;
         case 10 -> 48;
         case 11 -> 27;
         case 12 -> 52;
         case 13 -> 4;
         case 14 -> 16;
         case 15 -> 62;
         case 16 -> 49;
         case 17 -> 35;
         case 18 -> 47;
         case 19 -> 6;
         case 20 -> 28;
         case 21 -> 22;
         case 22 -> 34;
         case 23 -> 61;
         case 24 -> 11;
         case 25 -> 42;
         case 26 -> 5;
         case 27 -> 9;
         case 28 -> 57;
         case 29 -> 20;
         case 30 -> 55;
         case 31 -> 39;
         case 32 -> 10;
         case 33 -> 18;
         case 34 -> 7;
         case 35 -> 26;
         case 36 -> 37;
         case 37 -> 24;
         case 38 -> 46;
         case 39 -> 58;
         case 40 -> 38;
         case 41 -> 56;
         case 42 -> 15;
         case 43 -> 17;
         case 44 -> 3;
         case 45 -> 45;
         case 46 -> 32;
         case 47 -> 60;
         case 48 -> 40;
         case 49 -> 36;
         case 50 -> 63;
         case 51 -> 31;
         case 52 -> 13;
         case 53 -> 21;
         case 54 -> 8;
         case 55 -> 12;
         case 56 -> 41;
         case 57 -> 44;
         case 58 -> 29;
         case 59 -> 1;
         case 60 -> 14;
         case 61 -> 54;
         case 62 -> 23;
         default -> 51;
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

   private static void a() {
      e[0] = "\tE\u0001@";
      e[1] = "`9\u001fI7;k6\u000e\u0006P;f=\u000eIu\u0016x?\u001cE|9~\u001d\u0011K|'~1\u0006F";
      e[2] = boolean.class;
      f[2] = "java/lang/Boolean";
      e[3] = void.class;
      f[3] = "java/lang/Void";
      e[4] = "0[\u0014mcB;T\u0005\"\u0002L0_\u0001x";
      e[5] = "4Ps-19\"H%\\%U!H,24m4Vm\\7/j\\dd\"1+2";
      e[6] = "*\u0010\u00192ow<\bOCM\u001b}\u0011H(.v8\u0011\u00141\u0012";
      e[7] = "p\t(emPf\u0011~\u0014a<'\by\u007f,Qb\b%f\u0010\u0006\u007f\u000f|-(EdVw\u0014";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, ry.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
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
            var12 = b(306642621278128L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(306642621278128L, 0L);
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
            var23 = b(306642621278128L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 243 && var8 != 'D' && var8 != 'C' && var8 != 170) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 244) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 217) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 243) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'D') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'C') {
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
         throw new RuntimeException("a/ry" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
