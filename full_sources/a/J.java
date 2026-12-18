package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.AbstractMap.SimpleImmutableEntry;
import lombok.Generated;

public class J {
   private final wl D;
   private final float Y;
   private final boolean O;
   private List<O3> p;
   private Map<SI, O3> n;
   private Set<CEs> V;
   private static String A;
   private static final long a = odd.EL(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[12];
   private static final String[] c = new String[12];

   private J(wl var1, float var2, boolean var3) {
      this.D = var1;
      this.Y = var2;
      this.O = var3;
   }

   static J N(Object[] param0) {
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
      // 0c: getstatic a/J.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: ldc2_w 4832076983060390203
      // 15: lload 1
      // 16: invokedynamic J (JJ)I bsm=a/J.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: invokestatic a/ia.N ()La/ia;
      // 1e: invokeinterface a/ia.M ()La/jp; 1
      // 23: bipush 1
      // 24: invokeinterface a/jp.x (Z)F 2
      // 29: fstore 4
      // 2b: istore 3
      // 2c: getstatic a/an.L La/mx;
      // 2f: iload 3
      // 30: ifeq 58
      // 33: invokeinterface a/mx.j ()La/CE2; 1
      // 38: ifnull 6e
      // 3b: goto 48
      // 3e: ldc2_w 4831993751491811355
      // 41: lload 1
      // 42: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/J.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: getstatic a/an.L La/mx;
      // 4b: goto 58
      // 4e: ldc2_w 4831993751491811355
      // 51: lload 1
      // 52: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/J.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: invokeinterface a/mx.B ()La/z1; 1
      // 5d: ifnull 6e
      // 60: bipush 1
      // 61: goto 6f
      // 64: ldc2_w 4831993751491811355
      // 67: lload 1
      // 68: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/J.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: bipush 0
      // 6f: istore 5
      // 71: new a/J
      // 74: dup
      // 75: invokestatic a/ia.N ()La/ia;
      // 78: invokeinterface a/ia.R ()La/nf; 1
      // 7d: invokeinterface a/nf.O ()La/wl; 1
      // 82: fload 4
      // 84: iload 5
      // 86: invokespecial a/J.<init> (La/wl;FZ)V
      // 89: areturn
      // try (21 -> 26): 27 a/Pl
      // try (24 -> 32): 33 a/Pl
      // try (37 -> 41): 41 a/Pl
   }

   public List<O3> X() {
      long var1 = a ^ 66207749785735L;
      long var3 = var1 ^ 96980646769516L;
      this.m(new Object[]{var3});
      return this.p;
   }

   public O3 j(SI var1) {
      long var2 = a ^ 128580893675398L;
      long var4 = var2 ^ 18634555946093L;
      this.m(new Object[]{var4});
      return this.n.get(var1);
   }

   public boolean e(CEs var1) {
      long var2 = a ^ 123847224797882L;
      long var4 = var2 ^ 22678731706705L;
      this.m(new Object[]{var4});
      return this.V.contains(var1);
   }

   private void m(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic a/J.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: ldc2_w 8928781340350516448
      // 015: lload 2
      // 016: invokedynamic J (JJ)I bsm=a/J.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: istore 4
      // 01d: aload 0
      // 01e: iload 4
      // 020: ifne 042
      // 023: getfield a/J.p Ljava/util/List;
      // 026: ifnull 041
      // 029: goto 036
      // 02c: ldc2_w 8928838599961387260
      // 02f: lload 2
      // 030: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/J.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: athrow
      // 036: return
      // 037: ldc2_w 8928838599961387260
      // 03a: lload 2
      // 03b: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/J.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: athrow
      // 041: aload 0
      // 042: iload 4
      // 044: ifne 0d0
      // 047: getfield a/J.O Z
      // 04a: ifeq 0b4
      // 04d: goto 05a
      // 050: ldc2_w 8928838599961387260
      // 053: lload 2
      // 054: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/J.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: getstatic a/an.L La/mx;
      // 05d: lload 2
      // 05e: lconst_0
      // 05f: lcmp
      // 060: ifle 09a
      // 063: iload 4
      // 065: ifne 09a
      // 068: goto 075
      // 06b: ldc2_w 8928838599961387260
      // 06e: lload 2
      // 06f: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/J.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: invokeinterface a/mx.j ()La/CE2; 1
      // 07a: ifnull 0b4
      // 07d: goto 08a
      // 080: ldc2_w 8928838599961387260
      // 083: lload 2
      // 084: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/J.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: getstatic a/an.L La/mx;
      // 08d: goto 09a
      // 090: ldc2_w 8928838599961387260
      // 093: lload 2
      // 094: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/J.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: athrow
      // 09a: invokeinterface a/mx.B ()La/z1; 1
      // 09f: iload 4
      // 0a1: ifne 0dd
      // 0a4: ifnonnull 0d7
      // 0a7: goto 0b4
      // 0aa: ldc2_w 8928838599961387260
      // 0ad: lload 2
      // 0ae: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/J.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: aload 0
      // 0b5: invokestatic java/util/List.of ()Ljava/util/List;
      // 0b8: putfield a/J.p Ljava/util/List;
      // 0bb: aload 0
      // 0bc: invokestatic java/util/Map.of ()Ljava/util/Map;
      // 0bf: putfield a/J.n Ljava/util/Map;
      // 0c2: aload 0
      // 0c3: goto 0d0
      // 0c6: ldc2_w 8928838599961387260
      // 0c9: lload 2
      // 0ca: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/J.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: invokestatic java/util/Set.of ()Ljava/util/Set;
      // 0d3: putfield a/J.V Ljava/util/Set;
      // 0d6: return
      // 0d7: invokestatic a/_P.l ()La/dh;
      // 0da: invokevirtual a/dh.N ()La/zr;
      // 0dd: astore 5
      // 0df: new java/util/ArrayList
      // 0e2: dup
      // 0e3: invokespecial java/util/ArrayList.<init> ()V
      // 0e6: astore 6
      // 0e8: getstatic a/an.L La/mx;
      // 0eb: invokeinterface a/mx.j ()La/CE2; 1
      // 0f0: invokeinterface a/CE2.o ()Ljava/lang/Iterable; 1
      // 0f5: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 0fa: astore 7
      // 0fc: aload 7
      // 0fe: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 103: ifeq 14a
      // 106: aload 7
      // 108: ldc2_w 1971217942535592145
      // 10b: lload 2
      // 10c: lcmp
      // 10d: iflt 166
      // 110: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 115: checkcast a/SI
      // 118: astore 8
      // 11a: iload 4
      // 11c: aload 6
      // 11e: new a/O3
      // 121: dup
      // 122: aload 8
      // 124: aload 5
      // 126: invokespecial a/O3.<init> (La/SI;La/SI;)V
      // 129: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 12e: pop
      // 12f: ifne 15f
      // 132: iload 4
      // 134: ifeq 0fc
      // 137: lconst_0
      // 138: lload 2
      // 139: lcmp
      // 13a: ifge 11a
      // 13d: goto 14a
      // 140: ldc2_w 8928838599961387260
      // 143: lload 2
      // 144: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/J.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: athrow
      // 14a: invokestatic a/oR.V ()V
      // 14d: aload 0
      // 14e: new java/util/IdentityHashMap
      // 151: dup
      // 152: aload 6
      // 154: invokeinterface java/util/List.size ()I 1
      // 159: invokespecial java/util/IdentityHashMap.<init> (I)V
      // 15c: putfield a/J.n Ljava/util/Map;
      // 15f: aload 6
      // 161: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 166: astore 7
      // 168: aload 7
      // 16a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 16f: ifeq 1b2
      // 172: aload 7
      // 174: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 179: checkcast a/O3
      // 17c: astore 8
      // 17e: lconst_1
      // 17f: lload 2
      // 180: lcmp
      // 181: ifgt 1e0
      // 184: aload 0
      // 185: iload 4
      // 187: ifne 1d8
      // 18a: getfield a/J.n Ljava/util/Map;
      // 18d: aload 8
      // 18f: invokevirtual a/O3.S ()La/SI;
      // 192: aload 8
      // 194: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 199: pop
      // 19a: iload 4
      // 19c: ifeq 168
      // 19f: lconst_1
      // 1a0: lload 2
      // 1a1: lcmp
      // 1a2: ifgt 184
      // 1a5: goto 1b2
      // 1a8: ldc2_w 8928838599961387260
      // 1ab: lload 2
      // 1ac: invokedynamic J (Ljava/lang/Object;JJ)La/Pl; bsm=a/J.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: athrow
      // 1b2: aload 0
      // 1b3: new java/util/IdentityHashMap
      // 1b6: dup
      // 1b7: invokespecial java/util/IdentityHashMap.<init> ()V
      // 1ba: invokestatic java/util/Collections.newSetFromMap (Ljava/util/Map;)Ljava/util/Set;
      // 1bd: putfield a/J.V Ljava/util/Set;
      // 1c0: aload 0
      // 1c1: getfield a/J.V Ljava/util/Set;
      // 1c4: getstatic a/an.L La/mx;
      // 1c7: invokeinterface a/mx.j ()La/CE2; 1
      // 1cc: invokeinterface a/CE2.d ()Ljava/util/List; 1
      // 1d1: invokeinterface java/util/Set.addAll (Ljava/util/Collection;)Z 2
      // 1d6: pop
      // 1d7: aload 0
      // 1d8: aload 6
      // 1da: invokestatic java/util/Collections.unmodifiableList (Ljava/util/List;)Ljava/util/List;
      // 1dd: putfield a/J.p Ljava/util/List;
      // 1e0: return
      // try (16 -> 21): 22 a/Pl
      // try (19 -> 27): 27 a/Pl
      // try (32 -> 36): 37 a/Pl
      // try (34 -> 48): 49 a/Pl
      // try (41 -> 55): 56 a/Pl
      // try (53 -> 61): 62 a/Pl
      // try (66 -> 70): 71 a/Pl
      // try (69 -> 82): 83 a/Pl
      // try (113 -> 125): 130 a/Pl
      // try (156 -> 167): 172 a/Pl
   }

   @Generated
   public wl x() {
      return this.D;
   }

   @Generated
   public float q() {
      return this.Y;
   }

   public static void O(String var0) {
      A = var0;
   }

   public static String H() {
      return A;
   }

   static {
      long var0 = a ^ 105627481304174L;
      a();
      if (a<"J">(7936442892544818363L, var0) != null) {
         a<"J">("pYr5ob", 7935415184943875798L, var0);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 8;
         case 1 -> 13;
         case 2 -> 27;
         case 3 -> 7;
         case 4 -> 33;
         case 5 -> 61;
         case 6 -> 28;
         case 7 -> 63;
         case 8 -> 42;
         case 9 -> 3;
         case 10 -> 45;
         case 11 -> 6;
         case 12 -> 53;
         case 13 -> 12;
         case 14 -> 51;
         case 15 -> 20;
         case 16 -> 36;
         case 17 -> 30;
         case 18 -> 47;
         case 19 -> 1;
         case 20 -> 60;
         case 21 -> 21;
         case 22 -> 49;
         case 23 -> 26;
         case 24 -> 38;
         case 25 -> 44;
         case 26 -> 17;
         case 27 -> 62;
         case 28 -> 15;
         case 29 -> 55;
         case 30 -> 14;
         case 31 -> 34;
         case 32 -> 40;
         case 33 -> 52;
         case 34 -> 23;
         case 35 -> 57;
         case 36 -> 35;
         case 37 -> 18;
         case 38 -> 41;
         case 39 -> 59;
         case 40 -> 10;
         case 41 -> 31;
         case 42 -> 16;
         case 43 -> 19;
         case 44 -> 9;
         case 45 -> 0;
         case 46 -> 56;
         case 47 -> 37;
         case 48 -> 5;
         case 49 -> 29;
         case 50 -> 46;
         case 51 -> 11;
         case 52 -> 4;
         case 53 -> 24;
         case 54 -> 58;
         case 55 -> 39;
         case 56 -> 32;
         case 57 -> 54;
         case 58 -> 25;
         case 59 -> 48;
         case 60 -> 43;
         case 61 -> 50;
         case 62 -> 2;
         default -> 22;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "\u007f;.u";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = "9\u007f\u0014";
      b[3] = "`\u001d\fx";
      b[4] = "x4\u001d+ous;\fd\u0012m`<\u0005-";
      b[5] = void.class;
      c[5] = "java/lang/Void";
      b[6] = "6XN\u0012\r\u000b=W_]l\u00056\\[\u0007";
      b[7] = "\u001b5f@o\u000f\u001ch8\u0001\u00004\"jnT\u007fN\u001d-`\u0007gt";
      b[8] = "\u0005`wp\u00012\tx\u0016\u0007nr\u0013x*t\fp\r{\u0016";
      b[9] = "na+\rtEi<uL\u001byW>#\u0019d\u0004hy-J|>lz0Of[8`2\u0014\u001b";
      b[10] = "\t\u0005y2\\\u001f\u0005\u001d\u0018H3_\u001f\u001d$6Q]\u0001\u001e\u0018";
      b[11] = "g,\u000f7Gr`qQv(`^r\u0007}Mda1\u0012=N\td%Z(E6'0\u001a+(";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, J.class.getClassLoader());
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(436158998457888L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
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
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(436158998457888L, 0L);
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
                  b[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(436158998457888L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'd' && var8 != 'l' && var8 != 204 && var8 != 228) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 240) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'J') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'd') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'l') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 204) {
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
         throw new RuntimeException("a/J" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
