package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class um extends xC {
   private final HashSet<CEs> r;
   private static boolean E;
   private static final long a = odd.vB(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[9];
   private static final String[] d = new String[9];

   public um() {
      long var1 = a ^ 133483552872362L;
      super(eu.B((int)b, false, zO.r));
      this.r = new HashSet<>();
   }

   @Override
   public void R() {
      super.R();
      this.r.clear();
   }

   @Override
   public void W() {
      super.W();
      this.r.clear();
   }

   @EventHandler
   public void G(Yl var1) {
      this.r.clear();
   }

   @EventHandler
   public void v(Yr var1) {
      this.r.clear();
   }

   @EventHandler
   public void Y(Ya var1) {
      this.r.clear();
   }

   @EventHandler
   public void L(Y5 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/um.a J
      // 003: ldc2_w 93061850449901
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 103718334000707
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w -3879445129101510265
      // 014: lload 2
      // 015: invokedynamic ë (JJ)Z bsm=a/um.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: istore 6
      // 01c: aload 0
      // 01d: invokevirtual a/um.k ()Z
      // 020: ifne 02e
      // 023: return
      // 024: ldc2_w -3879363835777849959
      // 027: lload 2
      // 028: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/um.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: athrow
      // 02e: invokestatic a/ia.N ()La/ia;
      // 031: invokeinterface a/ia.t ()La/vq; 1
      // 036: astore 7
      // 038: aload 7
      // 03a: getstatic a/an.L La/mx;
      // 03d: invokeinterface a/mx.B ()La/z1; 1
      // 042: invokeinterface a/z1.H ()Ljava/lang/String; 1
      // 047: invokeinterface a/vq.m (Ljava/lang/String;)La/ez; 2
      // 04c: astore 8
      // 04e: aload 8
      // 050: iload 6
      // 052: ifne 077
      // 055: ifnonnull 075
      // 058: goto 065
      // 05b: ldc2_w -3879363835777849959
      // 05e: lload 2
      // 05f: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/um.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: athrow
      // 065: invokestatic java/util/OptionalInt.empty ()Ljava/util/OptionalInt;
      // 068: goto 07c
      // 06b: ldc2_w -3879363835777849959
      // 06e: lload 2
      // 06f: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/um.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: aload 8
      // 077: invokeinterface a/ez.B ()Ljava/util/OptionalInt; 1
      // 07c: astore 9
      // 07e: getstatic a/an.L La/mx;
      // 081: invokeinterface a/mx.j ()La/CE2; 1
      // 086: invokeinterface a/CE2.d ()Ljava/util/List; 1
      // 08b: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 090: astore 10
      // 092: aload 10
      // 094: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 099: ifeq 15e
      // 09c: aload 10
      // 09e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0a3: checkcast a/CEs
      // 0a6: astore 11
      // 0a8: aload 11
      // 0aa: getstatic a/an.L La/mx;
      // 0ad: invokeinterface a/mx.B ()La/z1; 1
      // 0b2: if_acmpne 0c7
      // 0b5: iload 6
      // 0b7: ifeq 092
      // 0ba: goto 0c7
      // 0bd: ldc2_w -3879363835777849959
      // 0c0: lload 2
      // 0c1: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/um.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: aload 8
      // 0c9: iload 6
      // 0cb: ifne 0e0
      // 0ce: ifnull 142
      // 0d1: goto 0de
      // 0d4: ldc2_w -3879363835777849959
      // 0d7: lload 2
      // 0d8: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/um.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: aload 8
      // 0e0: aload 9
      // 0e2: aload 7
      // 0e4: aload 11
      // 0e6: invokeinterface a/CEs.H ()Ljava/lang/String; 1
      // 0eb: lload 4
      // 0ed: bipush 5
      // 0ee: anewarray 158
      // 0f1: dup_x2
      // 0f2: dup_x2
      // 0f3: pop
      // 0f4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f7: bipush 4
      // 0f8: swap
      // 0f9: aastore
      // 0fa: dup_x1
      // 0fb: swap
      // 0fc: bipush 3
      // 0fd: swap
      // 0fe: aastore
      // 0ff: dup_x1
      // 100: swap
      // 101: bipush 2
      // 102: swap
      // 103: aastore
      // 104: dup_x1
      // 105: swap
      // 106: bipush 1
      // 107: swap
      // 108: aastore
      // 109: dup_x1
      // 10a: swap
      // 10b: bipush 0
      // 10c: swap
      // 10d: aastore
      // 10e: invokestatic a/um.f ([Ljava/lang/Object;)Z
      // 111: iload 6
      // 113: ifne 158
      // 116: ifeq 142
      // 119: goto 126
      // 11c: ldc2_w -3879363835777849959
      // 11f: lload 2
      // 120: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/um.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: athrow
      // 126: aload 0
      // 127: getfield a/um.r Ljava/util/HashSet;
      // 12a: aload 11
      // 12c: invokevirtual java/util/HashSet.add (Ljava/lang/Object;)Z
      // 12f: pop
      // 130: iload 6
      // 132: ifeq 159
      // 135: goto 142
      // 138: ldc2_w -3879363835777849959
      // 13b: lload 2
      // 13c: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/um.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: athrow
      // 142: aload 0
      // 143: getfield a/um.r Ljava/util/HashSet;
      // 146: aload 11
      // 148: invokevirtual java/util/HashSet.remove (Ljava/lang/Object;)Z
      // 14b: goto 158
      // 14e: ldc2_w -3879363835777849959
      // 151: lload 2
      // 152: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/um.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: athrow
      // 158: pop
      // 159: iload 6
      // 15b: ifeq 092
      // 15e: return
      // try (14 -> 18): 18 a/Pl
      // try (31 -> 35): 36 a/Pl
      // try (34 -> 42): 42 a/Pl
      // try (61 -> 67): 68 a/Pl
      // try (72 -> 76): 77 a/Pl
      // try (82 -> 120): 121 a/Pl
      // try (119 -> 132): 133 a/Pl
      // try (125 -> 141): 142 a/Pl
   }

   private static boolean f(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 3
      // 03: aaload
      // 04: checkcast java/lang/String
      // 07: astore 5
      // 09: dup
      // 0a: bipush 4
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: dup
      // 14: bipush 1
      // 15: aaload
      // 16: checkcast java/util/OptionalInt
      // 19: astore 6
      // 1b: pop
      // 1c: getstatic a/um.a J
      // 1f: lload 2
      // 20: lxor
      // 21: lstore 2
      // 22: ldc2_w -6219637435600627199
      // 25: lload 2
      // 26: invokedynamic ë (JJ)Z bsm=a/um.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: istore 7
      // 2d: aload 0
      // 2e: bipush 0
      // 2f: aaload
      // 30: checkcast a/ez
      // 33: invokeinterface a/ez.n ()Ljava/util/Collection; 1
      // 38: aload 5
      // 3a: invokeinterface java/util/Collection.contains (Ljava/lang/Object;)Z 2
      // 3f: iload 7
      // 41: ifne 65
      // 44: ifeq 60
      // 47: goto 54
      // 4a: ldc2_w -6219573734497090017
      // 4d: lload 2
      // 4e: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/um.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: bipush 1
      // 55: ireturn
      // 56: ldc2_w -6219573734497090017
      // 59: lload 2
      // 5a: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/um.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: aload 6
      // 62: invokevirtual java/util/OptionalInt.isPresent ()Z
      // 65: ifeq 82
      // 68: aload 0
      // 69: bipush 2
      // 6a: aaload
      // 6b: checkcast a/vq
      // 6e: aload 5
      // 70: invokeinterface a/vq.m (Ljava/lang/String;)La/ez; 2
      // 75: goto 83
      // 78: ldc2_w -6219573734497090017
      // 7b: lload 2
      // 7c: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/um.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: aconst_null
      // 83: astore 8
      // 85: aload 8
      // 87: ldc2_w -4041687779645378636
      // 8a: lload 2
      // 8b: lcmp
      // 8c: ifgt a6
      // 8f: iload 7
      // 91: ifne a6
      // 94: ifnull c9
      // 97: goto a4
      // 9a: ldc2_w -6219573734497090017
      // 9d: lload 2
      // 9e: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/um.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: athrow
      // a4: aload 8
      // a6: invokeinterface a/ez.B ()Ljava/util/OptionalInt; 1
      // ab: aload 6
      // ad: invokevirtual java/util/OptionalInt.equals (Ljava/lang/Object;)Z
      // b0: iload 7
      // b2: ifne c6
      // b5: ifeq c9
      // b8: goto c5
      // bb: ldc2_w -6219573734497090017
      // be: lload 2
      // bf: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/um.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: athrow
      // c5: bipush 1
      // c6: goto ca
      // c9: bipush 0
      // ca: ireturn
      // try (26 -> 36): 37 a/Pl
      // try (35 -> 43): 43 a/Pl
      // try (49 -> 57): 57 a/Pl
      // try (63 -> 71): 72 a/Pl
      // try (77 -> 83): 84 a/Pl
   }

   public boolean d(CEs param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/um.a J
      // 03: ldc2_w 85885175462773
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -670470390483724960
      // 0b: lload 2
      // 0c: invokedynamic ë (JJ)Z bsm=a/um.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: iload 4
      // 16: ifeq 39
      // 19: invokevirtual a/um.L ()Z
      // 1c: ifne 38
      // 1f: goto 2c
      // 22: ldc2_w -670577185896998655
      // 25: lload 2
      // 26: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/um.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: bipush 0
      // 2d: ireturn
      // 2e: ldc2_w -670577185896998655
      // 31: lload 2
      // 32: invokedynamic ë (Ljava/lang/Object;JJ)La/Pl; bsm=a/um.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: aload 0
      // 39: getfield a/um.r Ljava/util/HashSet;
      // 3c: aload 1
      // 3d: invokevirtual java/util/HashSet.contains (Ljava/lang/Object;)Z
      // 40: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 20): 20 a/Pl
   }

   public static void I(boolean var0) {
      E = var0;
   }

   public static boolean x() {
      return E;
   }

   public static boolean V() {
      boolean var0 = x();
      return !var0;
   }

   static {
      long var5 = a ^ 34377847147699L;
      a();
      if (!a<"ë">(104800929698357926L, var5)) {
         a<"ë">(true, 105711613814681454L, var5);
      }

      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 4985964189101854614L;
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
      b = var7;
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 48;
         case 1 -> 62;
         case 2 -> 52;
         case 3 -> 44;
         case 4 -> 19;
         case 5 -> 10;
         case 6 -> 28;
         case 7 -> 39;
         case 8 -> 63;
         case 9 -> 13;
         case 10 -> 9;
         case 11 -> 24;
         case 12 -> 2;
         case 13 -> 20;
         case 14 -> 41;
         case 15 -> 53;
         case 16 -> 22;
         case 17 -> 18;
         case 18 -> 42;
         case 19 -> 31;
         case 20 -> 3;
         case 21 -> 55;
         case 22 -> 26;
         case 23 -> 45;
         case 24 -> 7;
         case 25 -> 56;
         case 26 -> 30;
         case 27 -> 11;
         case 28 -> 4;
         case 29 -> 16;
         case 30 -> 38;
         case 31 -> 57;
         case 32 -> 37;
         case 33 -> 25;
         case 34 -> 33;
         case 35 -> 50;
         case 36 -> 40;
         case 37 -> 43;
         case 38 -> 49;
         case 39 -> 23;
         case 40 -> 21;
         case 41 -> 36;
         case 42 -> 46;
         case 43 -> 54;
         case 44 -> 61;
         case 45 -> 58;
         case 46 -> 1;
         case 47 -> 51;
         case 48 -> 59;
         case 49 -> 60;
         case 50 -> 14;
         case 51 -> 27;
         case 52 -> 17;
         case 53 -> 29;
         case 54 -> 15;
         case 55 -> 34;
         case 56 -> 8;
         case 57 -> 35;
         case 58 -> 47;
         case 59 -> 6;
         case 60 -> 12;
         case 61 -> 0;
         case 62 -> 5;
         default -> 32;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "wLH|";
      c[1] = boolean.class;
      d[1] = "java/lang/Boolean";
      c[2] = "\u0015\u001eSz";
      c[3] = void.class;
      d[3] = "java/lang/Void";
      c[4] = "n/\u0018z\u0007?e \t5f1n+\ro";
      c[5] = "%Q2]PQ'N,1\u0018 1Yd[\u0002A*\\<1";
      c[6] = "8oVn\u0001z:pH\u0002P\u000bmu\u0005|\u0000p0~Gb92/1D;Bo$sZ\u0002";
      c[7] = "l\t\u0007\u001c~sn\u0016\u0019p\u0007\u0002x\u0001Q\u001a,cc\u0004\tp|ij\u0012\nH8i`\tk";
      c[8] = "^\u0004\u00070#e\\\u001b\u0019\\E\u0014J\fQ6quQ\t\t\\";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, um.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(292195824561799L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(292195824561799L, 0L);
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
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(292195824561799L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 242 && var8 != 'P' && var8 != 219 && var8 != 'j') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'a') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 235) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 242) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'P') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 219) {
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
         throw new RuntimeException("a/um" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
