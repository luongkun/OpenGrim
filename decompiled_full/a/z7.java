package a;

import java.lang.foreign.Arena;
import java.lang.foreign.FunctionDescriptor;
import java.lang.foreign.Linker;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.SymbolLookup;
import java.lang.foreign.ValueLayout;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.ref.Cleaner;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class z7 {
   private static final MethodType O;
   static final Cleaner o;
   private static volatile MethodHandle H;
   private static final long a = odd.yT(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final long c;
   private static final Object[] d = new Object[17];
   private static final String[] e = new String[17];

   public static synchronized void H(MethodHandle param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: aconst_null
      // 02: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 05: pop
      // 06: aload 0
      // 07: invokevirtual java/lang/invoke/MethodHandle.type ()Ljava/lang/invoke/MethodType;
      // 0a: getstatic a/z7.O Ljava/lang/invoke/MethodType;
      // 0d: invokevirtual java/lang/invoke/MethodType.equals (Ljava/lang/Object;)Z
      // 10: ifne 27
      // 13: new java/lang/IllegalArgumentException
      // 16: dup
      // 17: getstatic a/z7.O Ljava/lang/invoke/MethodType;
      // 1a: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 1d: pop
      // 1e: aconst_null
      // 1f: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 22: athrow
      // 23: invokestatic a/z7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 26: athrow
      // 27: getstatic a/z7.H Ljava/lang/invoke/MethodHandle;
      // 2a: astore 1
      // 2b: aload 1
      // 2c: ifnull 48
      // 2f: aload 1
      // 30: aload 0
      // 31: if_acmpeq 48
      // 34: goto 3b
      // 37: invokestatic a/z7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3a: athrow
      // 3b: new java/lang/IllegalStateException
      // 3e: dup
      // 3f: aconst_null
      // 40: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 43: athrow
      // 44: invokestatic a/z7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 47: athrow
      // 48: aload 0
      // 49: putstatic a/z7.H Ljava/lang/invoke/MethodHandle;
      // 4c: return
      // try (0 -> 17): 17 java/lang/IllegalArgumentException
      // try (21 -> 26): 27 java/lang/IllegalArgumentException
      // try (23 -> 34): 34 java/lang/IllegalArgumentException
   }

   public static void f(Path var0) {
      long var1 = a ^ 52551500010782L;
      SymbolLookup var3 = SymbolLookup.libraryLookup(var0, Arena.global());
      MemorySegment var4 = var3.find(b).orElseThrow(() -> {
         String.valueOf(var0);
         return new IllegalArgumentException((String)null);
      });
      a<"U">(Linker.nativeLinker().downcallHandle(var4, FunctionDescriptor.of(ValueLayout.JAVA_LONG, ValueLayout.ADDRESS)), 8928482544217911996L, var1);
   }

   public static boolean C() {
      try {
         if (H != null) {
            return true;
         }
      } catch (IllegalArgumentException var0) {
         throw a(var0);
      }

      return false;
   }

   public static boolean x() {
      long var0 = a ^ 105058458626836L;
      long var2 = var0 ^ 79945546858742L;
      String[] var10000 = a<"U">(-8798379075236394283L, var0);
      Arena var5 = Arena.ofConfined();
      String[] var4 = var10000;

      int var7;
      try {
         eQ var6 = new eQ(var5, var2);

         label62: {
            label61: {
               try {
                  a<"ñ">(var6, new Object[]{(int)c}, -8798624766091989293L, var0);
                  long var15;
                  var13 = (var15 = a<"ñ">(var6, new Object[0], -8798439305113481340L, var0) - 1L) == 0L ? 0 : (var15 < 0L ? -1 : 1);
                  if (var4 != null) {
                     break label62;
                  }

                  if (!var13) {
                     break label61;
                  }
               } catch (Throwable var11) {
                  throw a<"U">(var11, -8798547207198934355L, var0);
               }

               var13 = 0;
               break label62;
            }

            var13 = 1;
         }

         var7 = var13;
      } catch (Throwable var12) {
         try {
            if (var4 != null || var5 == null) {
               throw var12;
            }
         } catch (Throwable var9) {
            throw a<"U">(var9, -8798547207198934355L, var0);
         }

         try {
            var5.close();
         } catch (Throwable var8) {
            var12.addSuppressed(var8);
         }

         throw var12;
      }

      label51: {
         try {
            var14 = var5;
            if (var4 != null) {
               break label51;
            }

            if (var5 == null) {
               return (boolean)var7;
            }
         } catch (Throwable var10) {
            throw a<"U">(var10, -8798547207198934355L, var0);
         }

         var14 = var5;
      }

      var14.close();
      return (boolean)var7;
   }

   static MethodHandle X(Object[] param0) {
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
      // 0a: lstore 1
      // 0b: pop
      // 0c: getstatic a/z7.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: ldc2_w 5447624815152776361
      // 15: lload 1
      // 16: invokedynamic U (JJ)[Ljava/lang/String; bsm=a/z7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: getstatic a/z7.H Ljava/lang/invoke/MethodHandle;
      // 1e: astore 4
      // 20: astore 3
      // 21: aload 4
      // 23: aload 3
      // 24: ifnonnull 4c
      // 27: ifnonnull 4a
      // 2a: goto 37
      // 2d: ldc2_w 5447524717619590353
      // 30: lload 1
      // 31: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/z7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: new java/lang/IllegalStateException
      // 3a: dup
      // 3b: aconst_null
      // 3c: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 3f: athrow
      // 40: ldc2_w 5447524717619590353
      // 43: lload 1
      // 44: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/z7.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: aload 4
      // 4c: areturn
      // try (18 -> 22): 23 java/lang/IllegalArgumentException
      // try (21 -> 32): 32 java/lang/IllegalArgumentException
   }

   static {
      a();
      long var5 = a ^ 117566872237288L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var9 = var7.doFinal("|fG9\u001e\u0018\u008bl\u001dd\u008b\u0080My\u009f~nM¯á)å\u0007(".getBytes("ISO-8859-1"));
      String var12 = a(var9).intern();
      byte var10001 = -1;
      b = var12;
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 4044083497955171594L;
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
      long var14 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      var10001 = -1;
      c = var14;
      O = MethodType.methodType(long.class, MemorySegment.class);
      o = Cleaner.create();
   }

   private static Throwable a(Throwable var0) {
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

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      }

      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 23;
         case 1 -> 62;
         case 2 -> 57;
         case 3 -> 28;
         case 4 -> 36;
         case 5 -> 38;
         case 6 -> 30;
         case 7 -> 14;
         case 8 -> 51;
         case 9 -> 54;
         case 10 -> 26;
         case 11 -> 9;
         case 12 -> 53;
         case 13 -> 20;
         case 14 -> 0;
         case 15 -> 10;
         case 16 -> 43;
         case 17 -> 11;
         case 18 -> 49;
         case 19 -> 12;
         case 20 -> 17;
         case 21 -> 19;
         case 22 -> 58;
         case 23 -> 27;
         case 24 -> 15;
         case 25 -> 39;
         case 26 -> 16;
         case 27 -> 31;
         case 28 -> 45;
         case 29 -> 4;
         case 30 -> 46;
         case 31 -> 7;
         case 32 -> 22;
         case 33 -> 3;
         case 34 -> 59;
         case 35 -> 42;
         case 36 -> 1;
         case 37 -> 47;
         case 38 -> 24;
         case 39 -> 18;
         case 40 -> 40;
         case 41 -> 35;
         case 42 -> 55;
         case 43 -> 21;
         case 44 -> 48;
         case 45 -> 32;
         case 46 -> 63;
         case 47 -> 8;
         case 48 -> 52;
         case 49 -> 56;
         case 50 -> 50;
         case 51 -> 44;
         case 52 -> 25;
         case 53 -> 34;
         case 54 -> 6;
         case 55 -> 41;
         case 56 -> 29;
         case 57 -> 60;
         case 58 -> 37;
         case 59 -> 61;
         case 60 -> 2;
         case 61 -> 13;
         case 62 -> 5;
         default -> 33;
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

      e[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      d[0] = "!!_-";
      d[1] = "@\u0006\b?R3K\t\u0019p\u00151\\\b\u0015;R\u0012O\u0013\u00161\u0018\u0017K\t\u001a2\u0019";
      d[2] = void.class;
      e[2] = "java/lang/Void";
      d[3] = "\u0019eWx";
      d[4] = "p<uA@I\u0005\u001c~NQ\u0006d\u0012uEU\\\u0010";
      d[5] = "d\bK2> o\u0007Z}v#|\fT4~bC\fP<b5]\fZ>u\"z";
      d[6] = "\t3\"\u0016";
      d[7] = "\u0018Z\u000eQgcmz\u0005^v,\u0010b\u0016Y\u007fex";
      d[8] = "ZV!]X6QY0\u0012\"2BX ]\u00146U";
      d[9] = "\"\u0003\fU+>W#\u0007Z:q6-\fQ>+B";
      d[10] = long.class;
      e[10] = "java/lang/Long";
      d[11] = "F)\u0003\u0005\u001d\u000bM&\u0012J|\u0005F-\u0016\u0010";
      d[12] = "t\u001ey!Og \fx-7sNNqrZx3\u0002\"!X\u0016u\fx?IsrOsu7";
      d[13] = "`|#LK4j&|>\u0012H4m(_\u0005,ngiZ{uy-y@\u001f/sl|>";
      d[14] = "NN\u001bC-R\u001a\\\u001aOU@t\u001e\u0013\u00108M\tR@C:#JP\u0019\u00164L\u001a\u001d\n\u0014U";
      d[15] = "yHNpsp AI}\t\\E\u0012O\"un\u007fAC)2\u001e";
      d[16] = "4\u0006Ihdn>\\\u0016\u001a\u0014\u0012d\f\u0002}4he\u0018LwT+$\u000e\u0013k,o2]O\u001a";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, z7.class.getClassLoader());
            d[var4] = var5;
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            d[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  d[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(786114925671065L, 0L);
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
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
            d[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(786114925671065L, 0L);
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
                  d[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(786114925671065L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 222 && var8 != 197 && var8 != 226 && var8 != 'W') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 241) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'U') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 222) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 197) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 226) {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/z7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
