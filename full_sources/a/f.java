package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class f {
   private final A1 A;
   private final vZ S;
   private Vb[] y;
   private int a;
   private static String[] J;
   private static final long b = odd.nU(MethodHandles.lookup().lookupClass());
   private static final long c;
   private static final Object[] d = new Object[18];
   private static final String[] e = new String[18];

   public f(A1 var1, vZ var2) {
      long var3 = b ^ 99013457033041L;
      super();
      this.y = new Vb[(int)c];
      this.A = Objects.requireNonNull(var1, null);
      this.S = Objects.requireNonNull(var2, null);
   }

   public A1 p() {
      return this.A;
   }

   public vZ L() {
      return this.S;
   }

   public boolean E() {
      long var1 = b ^ 62410363638848L;
      return a<"W">(this.S, -2357990927489306100L, var1);
   }

   public void F(Vb param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/f.b J
      // 03: ldc2_w 102253344285836
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -5797423280890768514
      // 0b: lload 2
      // 0c: invokedynamic O (JJ)Ljava/lang/String; bsm=a/f.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: ldc2_w -5797245920905001216
      // 17: lload 2
      // 18: invokedynamic l (Ljava/lang/Object;JJ)La/f; bsm=a/f.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: aload 4
      // 1f: ifnonnull 3f
      // 22: aload 0
      // 23: if_acmpne 3e
      // 26: goto 33
      // 29: ldc2_w -5797265268203317093
      // 2c: lload 2
      // 2d: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/f.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: return
      // 34: ldc2_w -5797265268203317093
      // 37: lload 2
      // 38: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/f.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 0
      // 3f: aload 4
      // 41: ifnonnull 7e
      // 44: getfield a/f.a I
      // 47: aload 0
      // 48: getfield a/f.y [La/Vb;
      // 4b: arraylength
      // 4c: if_icmpne 7d
      // 4f: goto 5c
      // 52: ldc2_w -5797265268203317093
      // 55: lload 2
      // 56: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/f.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 0
      // 5d: aload 0
      // 5e: getfield a/f.y [La/Vb;
      // 61: bipush 2
      // 62: aload 0
      // 63: getfield a/f.a I
      // 66: imul
      // 67: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
      // 6a: checkcast [La/Vb;
      // 6d: putfield a/f.y [La/Vb;
      // 70: goto 7d
      // 73: ldc2_w -5797265268203317093
      // 76: lload 2
      // 77: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/f.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: aload 0
      // 7e: getfield a/f.y [La/Vb;
      // 81: aload 0
      // 82: dup
      // 83: getfield a/f.a I
      // 86: dup_x1
      // 87: bipush 1
      // 88: iadd
      // 89: putfield a/f.a I
      // 8c: aload 1
      // 8d: aastore
      // 8e: aload 1
      // 8f: aload 0
      // 90: ldc2_w -5797245920905001216
      // 93: lload 2
      // 94: invokedynamic â (Ljava/lang/Object;La/f;JJ)V bsm=a/f.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: return
      // try (8 -> 16): 17 a/Pl
      // try (14 -> 22): 22 a/Pl
      // try (27 -> 34): 35 a/Pl
      // try (29 -> 49): 50 a/Pl
   }

   public int n() {
      return this.a;
   }

   public void g() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/f.b J
      // 003: ldc2_w 60433817115752
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: getfield a/f.a I
      // 00c: istore 4
      // 00e: ldc2_w 6300254629596621722
      // 011: lload 1
      // 012: invokedynamic O (JJ)Ljava/lang/String; bsm=a/f.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 017: bipush 0
      // 018: istore 5
      // 01a: bipush 0
      // 01b: istore 6
      // 01d: astore 3
      // 01e: iload 6
      // 020: iload 4
      // 022: if_icmpge 0cc
      // 025: aload 0
      // 026: getfield a/f.y [La/Vb;
      // 029: iload 6
      // 02b: aload 3
      // 02c: ifnonnull 0db
      // 02f: aaload
      // 030: astore 7
      // 032: aload 7
      // 034: aload 3
      // 035: ifnonnull 072
      // 038: ldc2_w 6298391305933357028
      // 03b: lload 1
      // 03c: invokedynamic l (Ljava/lang/Object;JJ)La/f; bsm=a/f.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: aload 0
      // 042: if_acmpeq 063
      // 045: goto 052
      // 048: ldc2_w 6300417119665840255
      // 04b: lload 1
      // 04c: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/f.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: athrow
      // 052: aload 3
      // 053: ifnull 0c5
      // 056: goto 063
      // 059: ldc2_w 6300417119665840255
      // 05c: lload 1
      // 05d: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/f.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: aload 7
      // 065: goto 072
      // 068: ldc2_w 6300417119665840255
      // 06b: lload 1
      // 06c: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/f.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: aload 3
      // 073: ifnonnull 0bb
      // 076: ldc2_w 6300522207531283979
      // 079: lload 1
      // 07a: invokedynamic W (Ljava/lang/Object;JJ)Z bsm=a/f.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: ifeq 0ac
      // 082: goto 08f
      // 085: ldc2_w 6300417119665840255
      // 088: lload 1
      // 089: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/f.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: aload 0
      // 090: getfield a/f.y [La/Vb;
      // 093: iload 5
      // 095: iinc 5 1
      // 098: aload 7
      // 09a: aastore
      // 09b: aload 3
      // 09c: ifnull 0c5
      // 09f: goto 0ac
      // 0a2: ldc2_w 6300417119665840255
      // 0a5: lload 1
      // 0a6: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/f.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: athrow
      // 0ac: aload 7
      // 0ae: goto 0bb
      // 0b1: ldc2_w 6300417119665840255
      // 0b4: lload 1
      // 0b5: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/f.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: athrow
      // 0bb: aconst_null
      // 0bc: ldc2_w 6298391305933357028
      // 0bf: lload 1
      // 0c0: invokedynamic â (Ljava/lang/Object;La/f;JJ)V bsm=a/f.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: iinc 6 1
      // 0c8: aload 3
      // 0c9: ifnull 01e
      // 0cc: aload 0
      // 0cd: getfield a/f.a I
      // 0d0: iload 4
      // 0d2: isub
      // 0d3: istore 6
      // 0d5: aload 0
      // 0d6: getfield a/f.y [La/Vb;
      // 0d9: iload 4
      // 0db: aload 0
      // 0dc: getfield a/f.y [La/Vb;
      // 0df: iload 5
      // 0e1: iload 6
      // 0e3: invokestatic java/lang/System.arraycopy (Ljava/lang/Object;ILjava/lang/Object;II)V
      // 0e6: iload 5
      // 0e8: iload 6
      // 0ea: iadd
      // 0eb: istore 7
      // 0ed: aload 0
      // 0ee: getfield a/f.y [La/Vb;
      // 0f1: iload 7
      // 0f3: aload 0
      // 0f4: getfield a/f.a I
      // 0f7: aconst_null
      // 0f8: invokestatic java/util/Arrays.fill ([Ljava/lang/Object;IILjava/lang/Object;)V
      // 0fb: aload 0
      // 0fc: iload 7
      // 0fe: putfield a/f.a I
      // 101: return
      // try (25 -> 33): 34 a/Pl
      // try (28 -> 40): 41 a/Pl
      // try (38 -> 46): 47 a/Pl
      // try (51 -> 57): 58 a/Pl
      // try (53 -> 70): 71 a/Pl
      // try (62 -> 76): 77 a/Pl
   }

   public static void Q(String[] var0) {
      J = var0;
   }

   public static String[] y() {
      return J;
   }

   static {
      long var5 = b ^ 44791615502860L;
      a();
      if (a<"O">(8145719397321501970L, var5) == null) {
         a<"O">(new String[5], 8145920556500480665L, var5);
      }

      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 4613658096873342304L;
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
      long var7 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      byte var10001 = -1;
      c = var7;
   }

   private static Pl a(Pl var0) {
      return var0;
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
         case 0 -> 29;
         case 1 -> 10;
         case 2 -> 35;
         case 3 -> 63;
         case 4 -> 19;
         case 5 -> 14;
         case 6 -> 38;
         case 7 -> 7;
         case 8 -> 16;
         case 9 -> 22;
         case 10 -> 41;
         case 11 -> 54;
         case 12 -> 32;
         case 13 -> 47;
         case 14 -> 21;
         case 15 -> 18;
         case 16 -> 60;
         case 17 -> 51;
         case 18 -> 1;
         case 19 -> 39;
         case 20 -> 34;
         case 21 -> 13;
         case 22 -> 26;
         case 23 -> 30;
         case 24 -> 15;
         case 25 -> 11;
         case 26 -> 59;
         case 27 -> 58;
         case 28 -> 9;
         case 29 -> 24;
         case 30 -> 44;
         case 31 -> 61;
         case 32 -> 12;
         case 33 -> 36;
         case 34 -> 8;
         case 35 -> 20;
         case 36 -> 62;
         case 37 -> 48;
         case 38 -> 45;
         case 39 -> 33;
         case 40 -> 55;
         case 41 -> 53;
         case 42 -> 4;
         case 43 -> 52;
         case 44 -> 42;
         case 45 -> 50;
         case 46 -> 17;
         case 47 -> 28;
         case 48 -> 5;
         case 49 -> 6;
         case 50 -> 0;
         case 51 -> 49;
         case 52 -> 25;
         case 53 -> 56;
         case 54 -> 3;
         case 55 -> 31;
         case 56 -> 43;
         case 57 -> 40;
         case 58 -> 57;
         case 59 -> 2;
         case 60 -> 37;
         case 61 -> 23;
         case 62 -> 46;
         default -> 27;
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
      d[0] = "]\rS\u0016";
      d[1] = boolean.class;
      e[1] = "java/lang/Boolean";
      d[2] = ":]\f";
      d[3] = "\u001d)\u0014r";
      d[4] = "d`W(";
      d[5] = "h\u001f\u0012kA\u0000c\u0010\u0003$<\u0018p\u0017\nm";
      d[6] = "u\"\u0001\u0004";
      d[7] = "Y}Z(\u001f>,]Q'\u000eqQEB \u000789";
      d[8] = "\u001d_7z~9h\u007f<uov\u0015g/rf?}";
      d[9] = void.class;
      e[9] = "java/lang/Void";
      d[10] = "in}\u0005mrbalJ\f|ijh\u0010";
      d[11] = "J\u0002\u007f\u0013\u001bz\u0011W8/X\u001f\u0004\u0014$MHo\u0014P;/";
      d[12] = "5\u000esj\u001a<0\u0006\u007f{q\"\fS&hL:u\u0017$yMS";
      d[13] = "_\n\ru70\u001aRE\u007fE%d\u000e\u0001\u007f.+\u0015Q\u0005k~B";
      d[14] = "PVkT\u0003kW\u00124U2\u0005l\\(UP>\u001cLlJ2";
      d[15] = "\u0019P3rV=\u001cX?c=; \t9`\u00053\u0019Mfv\u0000R\u001aW,)\\k^\b:,=";
      d[16] = "<%w#\u0012V;a(\"#!\u0000d(*@\u0001oa &Q";
      d[17] = "HR\u001a\u001f8\u0002MZ\u0016\u000eS4q\u000fO\u001dn\u0004\bKM\fomO\u0000M\u001b/Q\u0011MI\u0012S";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, f.class.getClassLoader());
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
            var12 = b(723533833994460L, 0L);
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
            var23 = b(723533833994460L, 0L);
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
            var23 = b(723533833994460L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'l' && var8 != 226 && var8 != 250 && var8 != 'H') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'W') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'O') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'l') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 226) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 250) {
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
         throw new RuntimeException("a/f" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
