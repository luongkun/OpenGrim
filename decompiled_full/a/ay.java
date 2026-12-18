package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;

public class ay {
   private final StringBuilder s;
   private final StringBuilder w;
   private yE X;
   private int b;
   private int D;
   private int A;
   private int t;
   private int Q;
   private static String q;
   private static final long a = odd.FS(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[13];
   private static final String[] d = new String[13];

   public ay() {
      long var1 = a ^ 90799007997013L;
      super();
      this.s = new StringBuilder();
      this.w = new StringBuilder();
      this.X = a<"å">(-5195515133557718654L, var1);
   }

   void Z(Object[] var1) {
      this.X = (yE)var1[0];
      this.b = (Integer)var1[1];
      this.D = (Integer)var1[2];
      this.A = (Integer)var1[3];
      this.s.setLength(0);
      this.w.setLength(0);
   }

   boolean O(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast a/yE
      // 07: astore 2
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: getstatic a/ay.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: ldc2_w 1298870218302366451
      // 1c: lload 3
      // 1d: invokedynamic q (JJ)Ljava/lang/String; bsm=a/ay.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 5
      // 24: aload 2
      // 25: aload 5
      // 27: ifnull 4f
      // 2a: aload 0
      // 2b: getfield a/ay.X La/yE;
      // 2e: if_acmpne 69
      // 31: goto 3e
      // 34: ldc2_w 1298789985669104049
      // 37: lload 3
      // 38: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/ay.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 0
      // 3f: getfield a/ay.X La/yE;
      // 42: goto 4f
      // 45: ldc2_w 1298789985669104049
      // 48: lload 3
      // 49: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/ay.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: ldc2_w 1298978192260981857
      // 52: lload 3
      // 53: invokedynamic å (JJ)La/yE; bsm=a/ay.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: if_acmpeq 69
      // 5b: bipush 1
      // 5c: goto 6a
      // 5f: ldc2_w 1298789985669104049
      // 62: lload 3
      // 63: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/ay.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: bipush 0
      // 6a: ireturn
      // try (21 -> 27): 28 java/lang/MatchException
      // try (24 -> 34): 35 java/lang/MatchException
      // try (39 -> 45): 45 java/lang/MatchException
   }

   boolean x(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 6
      // 016: dup
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast java/lang/Integer
      // 01c: invokevirtual java/lang/Integer.intValue ()I
      // 01f: istore 5
      // 021: dup
      // 022: bipush 1
      // 023: aaload
      // 024: checkcast java/lang/Long
      // 027: invokevirtual java/lang/Long.longValue ()J
      // 02a: lstore 3
      // 02b: pop
      // 02c: getstatic a/ay.a J
      // 02f: lload 3
      // 030: lxor
      // 031: lstore 3
      // 032: ldc2_w -4812778240252342848
      // 035: lload 3
      // 036: invokedynamic q (JJ)Ljava/lang/String; bsm=a/ay.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: astore 7
      // 03d: ldc2_w -4812837527217135704
      // 040: lload 3
      // 041: invokedynamic å (JJ)[I bsm=a/ay.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: aload 0
      // 047: getfield a/ay.X La/yE;
      // 04a: invokevirtual a/yE.ordinal ()I
      // 04d: iaload
      // 04e: tableswitch 30 1 4 50 139 222 302
      // 06c: new java/lang/MatchException
      // 06f: dup
      // 070: aconst_null
      // 071: aconst_null
      // 072: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 075: athrow
      // 076: ldc2_w -4812893656315007358
      // 079: lload 3
      // 07a: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/ay.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: iload 6
      // 082: aload 7
      // 084: ifnull 0d6
      // 087: ifne 0d5
      // 08a: goto 097
      // 08d: ldc2_w -4812893656315007358
      // 090: lload 3
      // 091: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/ay.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: iload 5
      // 099: aload 7
      // 09b: ifnull 0d6
      // 09e: goto 0ab
      // 0a1: ldc2_w -4812893656315007358
      // 0a4: lload 3
      // 0a5: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/ay.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: aload 0
      // 0ac: getfield a/ay.b I
      // 0af: aload 0
      // 0b0: getfield a/ay.w Ljava/lang/StringBuilder;
      // 0b3: invokevirtual java/lang/StringBuilder.length ()I
      // 0b6: iadd
      // 0b7: if_icmpne 0d5
      // 0ba: goto 0c7
      // 0bd: ldc2_w -4812893656315007358
      // 0c0: lload 3
      // 0c1: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/ay.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: bipush 1
      // 0c8: goto 17d
      // 0cb: ldc2_w -4812893656315007358
      // 0ce: lload 3
      // 0cf: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/ay.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: bipush 0
      // 0d6: goto 17d
      // 0d9: iload 2
      // 0da: aload 7
      // 0dc: ifnull 129
      // 0df: ifne 128
      // 0e2: goto 0ef
      // 0e5: ldc2_w -4812893656315007358
      // 0e8: lload 3
      // 0e9: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/ay.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: athrow
      // 0ef: iload 5
      // 0f1: aload 7
      // 0f3: ifnull 129
      // 0f6: goto 103
      // 0f9: ldc2_w -4812893656315007358
      // 0fc: lload 3
      // 0fd: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/ay.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: iload 6
      // 105: iadd
      // 106: aload 0
      // 107: getfield a/ay.b I
      // 10a: if_icmpne 128
      // 10d: goto 11a
      // 110: ldc2_w -4812893656315007358
      // 113: lload 3
      // 114: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/ay.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: athrow
      // 11a: bipush 1
      // 11b: goto 17d
      // 11e: ldc2_w -4812893656315007358
      // 121: lload 3
      // 122: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/ay.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: bipush 0
      // 129: goto 17d
      // 12c: iload 2
      // 12d: aload 7
      // 12f: ifnull 179
      // 132: ifne 178
      // 135: goto 142
      // 138: ldc2_w -4812893656315007358
      // 13b: lload 3
      // 13c: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/ay.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: athrow
      // 142: iload 5
      // 144: aload 7
      // 146: ifnull 179
      // 149: goto 156
      // 14c: ldc2_w -4812893656315007358
      // 14f: lload 3
      // 150: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/ay.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: athrow
      // 156: aload 0
      // 157: getfield a/ay.b I
      // 15a: if_icmpne 178
      // 15d: goto 16a
      // 160: ldc2_w -4812893656315007358
      // 163: lload 3
      // 164: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/ay.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: athrow
      // 16a: bipush 1
      // 16b: goto 17d
      // 16e: ldc2_w -4812893656315007358
      // 171: lload 3
      // 172: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/ay.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: athrow
      // 178: bipush 0
      // 179: goto 17d
      // 17c: bipush 0
      // 17d: ireturn
      // try (34 -> 48): 48 java/lang/MatchException
      // try (52 -> 56): 57 java/lang/MatchException
      // try (55 -> 64): 65 java/lang/MatchException
      // try (61 -> 76): 77 java/lang/MatchException
      // try (69 -> 83): 83 java/lang/MatchException
      // try (89 -> 93): 94 java/lang/MatchException
      // try (92 -> 101): 102 java/lang/MatchException
      // try (98 -> 111): 112 java/lang/MatchException
      // try (106 -> 118): 118 java/lang/MatchException
      // try (124 -> 128): 129 java/lang/MatchException
      // try (127 -> 136): 137 java/lang/MatchException
      // try (133 -> 144): 145 java/lang/MatchException
      // try (141 -> 151): 151 java/lang/MatchException
   }

   void x(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast [I
      // 07: astore 5
      // 09: dup
      // 0a: bipush 1
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: dup
      // 14: bipush 3
      // 15: aaload
      // 16: checkcast java/lang/Integer
      // 19: invokevirtual java/lang/Integer.intValue ()I
      // 1c: istore 4
      // 1e: dup
      // 1f: bipush 2
      // 20: aaload
      // 21: checkcast java/lang/Integer
      // 24: invokevirtual java/lang/Integer.intValue ()I
      // 27: istore 6
      // 29: pop
      // 2a: getstatic a/ay.a J
      // 2d: lload 2
      // 2e: lxor
      // 2f: lstore 2
      // 30: ldc2_w 4016556592472655688
      // 33: lload 2
      // 34: invokedynamic q (JJ)Ljava/lang/String; bsm=a/ay.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: astore 7
      // 3b: iload 6
      // 3d: aload 7
      // 3f: ifnull 64
      // 42: aload 0
      // 43: getfield a/ay.b I
      // 46: if_icmpge 67
      // 49: goto 56
      // 4c: ldc2_w 4016390597916845066
      // 4f: lload 2
      // 50: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/ay.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: bipush 0
      // 57: goto 64
      // 5a: ldc2_w 4016390597916845066
      // 5d: lload 2
      // 5e: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/ay.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: goto 6e
      // 67: aload 0
      // 68: getfield a/ay.s Ljava/lang/StringBuilder;
      // 6b: invokevirtual java/lang/StringBuilder.length ()I
      // 6e: istore 8
      // 70: aload 0
      // 71: aload 0
      // 72: getfield a/ay.b I
      // 75: iload 6
      // 77: invokestatic java/lang/Math.min (II)I
      // 7a: putfield a/ay.b I
      // 7d: bipush 0
      // 7e: istore 9
      // 80: iload 9
      // 82: iload 4
      // 84: if_icmpge a5
      // 87: aload 0
      // 88: getfield a/ay.s Ljava/lang/StringBuilder;
      // 8b: iload 8
      // 8d: iload 9
      // 8f: iadd
      // 90: aload 5
      // 92: iload 6
      // 94: iload 9
      // 96: iadd
      // 97: iaload
      // 98: i2c
      // 99: invokevirtual java/lang/StringBuilder.insert (IC)Ljava/lang/StringBuilder;
      // 9c: pop
      // 9d: aload 7
      // 9f: iinc 9 1
      // a2: ifnonnull 80
      // a5: lload 2
      // a6: ldc2_w 5196042182378166331
      // a9: lcmp
      // aa: ifgt 9d
      // ad: return
      // try (33 -> 39): 40 java/lang/MatchException
      // try (36 -> 45): 46 java/lang/MatchException
   }

   void O(Object[] var1) {
      this.w.append((CharSequence)var1[0]);
   }

   void Y(Object[] var1) {
      this.t = (Integer)var1[0];
      this.Q = (Integer)var1[1];
   }

   int v(Object[] var1) {
      return this.b;
   }

   CharSequence H(Object[] var1) {
      return this.s;
   }

   CharSequence e(Object[] var1) {
      return this.w;
   }

   int t(Object[] var1) {
      return this.D;
   }

   int G(Object[] var1) {
      return this.A;
   }

   int Z(Object[] var1) {
      return this.t;
   }

   int J(Object[] var1) {
      return this.Q;
   }

   public static void A(String var0) {
      q = var0;
   }

   public static String L() {
      return q;
   }

   static {
      long var0 = a ^ 14920665431273L;
      a();
      if (a<"q">(-2929050760911591508L, var0) == null) {
         a<"q">("Ldy7oc", -2929527528601535720L, var0);
      }
   }

   private static MatchException a(MatchException var0) {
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
         case 0 -> 1;
         case 1 -> 39;
         case 2 -> 13;
         case 3 -> 57;
         case 4 -> 20;
         case 5 -> 31;
         case 6 -> 30;
         case 7 -> 21;
         case 8 -> 22;
         case 9 -> 19;
         case 10 -> 25;
         case 11 -> 56;
         case 12 -> 53;
         case 13 -> 33;
         case 14 -> 6;
         case 15 -> 51;
         case 16 -> 47;
         case 17 -> 32;
         case 18 -> 36;
         case 19 -> 61;
         case 20 -> 48;
         case 21 -> 28;
         case 22 -> 63;
         case 23 -> 49;
         case 24 -> 11;
         case 25 -> 2;
         case 26 -> 37;
         case 27 -> 35;
         case 28 -> 42;
         case 29 -> 54;
         case 30 -> 38;
         case 31 -> 10;
         case 32 -> 12;
         case 33 -> 59;
         case 34 -> 55;
         case 35 -> 41;
         case 36 -> 46;
         case 37 -> 60;
         case 38 -> 9;
         case 39 -> 34;
         case 40 -> 29;
         case 41 -> 43;
         case 42 -> 44;
         case 43 -> 3;
         case 44 -> 50;
         case 45 -> 40;
         case 46 -> 8;
         case 47 -> 45;
         case 48 -> 0;
         case 49 -> 27;
         case 50 -> 17;
         case 51 -> 7;
         case 52 -> 52;
         case 53 -> 58;
         case 54 -> 24;
         case 55 -> 14;
         case 56 -> 23;
         case 57 -> 26;
         case 58 -> 15;
         case 59 -> 4;
         case 60 -> 18;
         case 61 -> 16;
         case 62 -> 62;
         default -> 5;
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
      c[0] = "D>\u0003G";
      c[1] = "-\u001e";
      c[2] = "Z\u001e\u001b6";
      c[3] = "`\u0017^\u0014\u001eck\u0018O[c{x\u001fF\u0012";
      c[4] = "\u000bt?\u001bdx\u0000{.T\u0007u\u0015v!?2w\u0004e=\u0013%z";
      c[5] = "\u001dZ%%";
      c[6] = void.class;
      d[6] = "java/lang/Void";
      c[7] = "A<o*\u0015\u0013J3~et\u001dA8z?";
      c[8] = "[lm\\WcUlUb8;\u0004,5L\\;Fdm";
      c[9] = "(\"\u0003S6#k5E\u0003\nq\u0011dF\u0019zxc:Z\u00043\u0018+%L\u0018jju9QQ\n";
      c[10] = "\u001f|<@4\u0005\\ug@L~$<y\u001d/M\u0014\u007fpF/";
      c[11] = "ZI\f\u0007\u0019p\u0019^JW%\u000fc\u000f\bM]\"\u001d\fBECK";
      c[12] = "\u0013\u001a@)cqP\r\u0006y_\u0003*\\Dc'#T_\u000ek9J\u0016\u001c\u0000v./[_\u001eo_";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, ay.class.getClassLoader());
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
            var12 = b(507520247701766L, 0L);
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
            var23 = b(507520247701766L, 0L);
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
            var23 = b(507520247701766L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 218 && var8 != 225 && var8 != 229 && var8 != 193) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 200) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'q') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 218) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 225) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 229) {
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
         throw new RuntimeException("a/ay" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
