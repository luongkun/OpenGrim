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
import java.util.Collection;
import java.util.Comparator;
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

public class bu extends bP<rR, List<rR>, bu> {
   private int C;
   private boolean z;
   private static AY[] H;
   private static final long a = odd.pD(MethodHandles.lookup().lookupClass());
   private static final long[] i;
   private static final ConcurrentMap j;
   private static final Map k = new HashMap(13);
   private static final Object[] w = new Object[13];
   private static final String[] x = new String[13];

   public bu(N9 var1) {
      super(var1, List.of());
   }

   public bu(xr var1, N9 var2) {
      super(var1, var2, List.of());
   }

   public <T extends bu> T K(boolean var1) {
      this.z = var1;
      return (T)this;
   }

   public <T extends bu> T C(int var1) {
      this.C = var1;
      return (T)this;
   }

   public List<rR> S() {
      return this.f();
   }

   public boolean k(rR var1) {
      return this.f().contains(var1);
   }

   public void M(rR param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/bu.a J
      // 003: ldc2_w 81647135338164
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 3566725271126166630
      // 00b: lload 2
      // 00c: invokedynamic Ð (JJ)[La/AY; bsm=a/bu.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 1
      // 014: ifnull 0cc
      // 017: aload 0
      // 018: invokevirtual a/bu.s ()Ljava/util/List;
      // 01b: aload 1
      // 01c: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 021: dup
      // 022: istore 9
      // 024: aload 4
      // 026: ifnull 06d
      // 029: ifeq 050
      // 02c: goto 039
      // 02f: ldc2_w 3566632091547559686
      // 032: lload 2
      // 033: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/bu.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: athrow
      // 039: iload 9
      // 03b: sipush 31447
      // 03e: ldc2_w 173814377273996228
      // 041: lload 2
      // 042: lxor
      // 043: invokedynamic y (IJ)I bsm=a/bu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: ixor
      // 049: istore 10
      // 04b: aload 4
      // 04d: ifnonnull 172
      // 050: iload 9
      // 052: sipush 8089
      // 055: ldc2_w 276313061934683785
      // 058: lload 2
      // 059: lxor
      // 05a: invokedynamic y (IJ)I bsm=a/bu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: ixor
      // 060: goto 06d
      // 063: ldc2_w 3566632091547559686
      // 066: lload 2
      // 067: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/bu.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: athrow
      // 06d: istore 10
      // 06f: aload 4
      // 071: ifnonnull 172
      // 074: aload 0
      // 075: aload 1
      // 076: invokevirtual a/bu.k (La/rR;)Z
      // 079: dup
      // 07a: aload 4
      // 07c: ifnull 0c4
      // 07f: goto 08c
      // 082: ldc2_w 3566632091547559686
      // 085: lload 2
      // 086: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/bu.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: athrow
      // 08c: istore 9
      // 08e: ifeq 0a8
      // 091: iload 9
      // 093: sipush 15428
      // 096: ldc2_w 5079111825431393622
      // 099: lload 2
      // 09a: lxor
      // 09b: invokedynamic y (IJ)I bsm=a/bu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: ixor
      // 0a1: istore 10
      // 0a3: aload 4
      // 0a5: ifnonnull 172
      // 0a8: iload 9
      // 0aa: sipush 8638
      // 0ad: ldc2_w 6463606405587593391
      // 0b0: lload 2
      // 0b1: lxor
      // 0b2: invokedynamic y (IJ)I bsm=a/bu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: goto 0c4
      // 0ba: ldc2_w 3566632091547559686
      // 0bd: lload 2
      // 0be: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/bu.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: athrow
      // 0c4: ixor
      // 0c5: istore 10
      // 0c7: aload 4
      // 0c9: ifnonnull 172
      // 0cc: return
      // 0cd: new java/util/ArrayList
      // 0d0: dup
      // 0d1: aload 0
      // 0d2: invokevirtual a/bu.f ()Ljava/lang/Object;
      // 0d5: checkcast java/util/Collection
      // 0d8: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
      // 0db: astore 5
      // 0dd: aload 0
      // 0de: aload 1
      // 0df: invokevirtual a/bu.N (La/rK;)I
      // 0e2: istore 6
      // 0e4: aload 5
      // 0e6: invokeinterface java/util/List.size ()I 1
      // 0eb: istore 7
      // 0ed: bipush 0
      // 0ee: istore 8
      // 0f0: iload 8
      // 0f2: aload 5
      // 0f4: invokeinterface java/util/List.size ()I 1
      // 0f9: if_icmpge 160
      // 0fc: aload 0
      // 0fd: aload 4
      // 0ff: ifnull 170
      // 102: aload 5
      // 104: iload 8
      // 106: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 10b: checkcast a/rR
      // 10e: invokevirtual a/bu.N (La/rK;)I
      // 111: aload 4
      // 113: ifnull 144
      // 116: goto 123
      // 119: ldc2_w 3566632091547559686
      // 11c: lload 2
      // 11d: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/bu.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: athrow
      // 123: iload 6
      // 125: if_icmple 14b
      // 128: goto 135
      // 12b: ldc2_w 3566632091547559686
      // 12e: lload 2
      // 12f: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/bu.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: athrow
      // 135: iload 8
      // 137: goto 144
      // 13a: ldc2_w 3566632091547559686
      // 13d: lload 2
      // 13e: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/bu.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: athrow
      // 144: istore 7
      // 146: aload 4
      // 148: ifnonnull 160
      // 14b: iinc 8 1
      // 14e: aload 4
      // 150: ifnonnull 0f0
      // 153: goto 160
      // 156: ldc2_w 3566632091547559686
      // 159: lload 2
      // 15a: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/bu.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: athrow
      // 160: aload 5
      // 162: iload 7
      // 164: aload 1
      // 165: invokeinterface java/util/List.add (ILjava/lang/Object;)V 3
      // 16a: aload 0
      // 16b: aload 5
      // 16d: invokevirtual a/bu.A (Ljava/lang/Object;)La/A7;
      // 170: pop
      // 171: return
      // 172: iload 10
      // 174: iload 9
      // 176: ixor
      // 177: sipush 8638
      // 17a: ldc2_w 6463606405587593391
      // 17d: lload 2
      // 17e: lxor
      // 17f: invokedynamic y (IJ)I bsm=a/bu.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: ixor
      // 185: tableswitch 31 0 3 -184 -185 -185 -273
      // 1a4: aconst_null
      // 1a5: athrow
      // try (16 -> 19): 20 a/Pl
      // try (32 -> 41): 42 a/Pl
      // try (47 -> 55): 56 a/Pl
      // try (70 -> 78): 79 a/Pl
      // try (108 -> 118): 119 a/Pl
      // try (111 -> 125): 126 a/Pl
      // try (123 -> 131): 132 a/Pl
      // try (137 -> 142): 143 a/Pl
   }

   public void k(rR var1) {
      try {
         if (!this.k(var1)) {
            return;
         }
      } catch (Pl var3) {
         throw b(var3);
      }

      ArrayList var2 = new ArrayList<>(this.f());
      var2.remove(var1);
      this.A(var2);
   }

   public List<Integer> e() {
      long var1 = a ^ 25795565366092L;
      List var4 = this.f();
      AY[] var10000 = g<"Ð">(3785223296897730974L, var1);
      ArrayList var5 = new ArrayList(var4.size());
      AY[] var3 = var10000;
      Iterator var6 = var4.iterator();

      while (true) {
         if (var6.hasNext()) {
            rR var7 = (rR)var6.next();

            try {
               var9 = var5;
               if (var3 == null) {
                  break;
               }

               var5.add(this.N(var7));
               if (var3 != null) {
                  continue;
               }
            } catch (Pl var8) {
               throw g<"Ð">(var8, 3785105928052695806L, var1);
            }
         }

         var9 = var5;
         break;
      }

      return var9;
   }

   public void S(Comparator<? super rR> var1) {
      this.Y(var1);
      this.A(this.s().stream().filter(this::k).toList());
   }

   protected List<rR> b(List<rR> var1) {
      return List.copyOf(var1);
   }

   @Override
   protected CJQ j() {
      return kd.l((Collection<Integer>)this.e());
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
      // 00: getstatic a/bu.a J
      // 03: ldc2_w 22788076368315
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: invokevirtual a/bu.s ()Ljava/util/List;
      // 0c: astore 5
      // 0e: new java/util/ArrayList
      // 11: dup
      // 12: invokespecial java/util/ArrayList.<init> ()V
      // 15: astore 6
      // 17: ldc2_w -1265279203399462039
      // 1a: lload 2
      // 1b: invokedynamic Ð (JJ)[La/AY; bsm=a/bu.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: aload 1
      // 21: invokevirtual a/CJQ.n ()La/CJG;
      // 24: invokevirtual a/CJG.iterator ()Ljava/util/Iterator;
      // 27: astore 7
      // 29: astore 4
      // 2b: aload 7
      // 2d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 32: ifeq d9
      // 35: aload 7
      // 37: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 3c: checkcast a/CJQ
      // 3f: astore 8
      // 41: aload 4
      // 43: aload 8
      // 45: invokevirtual a/CJQ.Q ()I
      // 48: istore 9
      // 4a: ifnull e0
      // 4d: iload 9
      // 4f: aload 4
      // 51: ifnull 73
      // 54: goto 61
      // 57: ldc2_w -1265399320501372919
      // 5a: lload 2
      // 5b: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/bu.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: iflt b0
      // 64: goto 71
      // 67: ldc2_w -1265399320501372919
      // 6a: lload 2
      // 6b: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/bu.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: athrow
      // 71: iload 9
      // 73: aload 4
      // 75: ifnull af
      // 78: aload 5
      // 7a: invokeinterface java/util/List.size ()I 1
      // 7f: if_icmpge b0
      // 82: goto 8f
      // 85: ldc2_w -1265399320501372919
      // 88: lload 2
      // 89: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/bu.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: athrow
      // 8f: aload 6
      // 91: aload 5
      // 93: iload 9
      // 95: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 9a: checkcast a/rR
      // 9d: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // a2: goto af
      // a5: ldc2_w -1265399320501372919
      // a8: lload 2
      // a9: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/bu.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: athrow
      // af: pop
      // b0: aload 4
      // b2: ifnonnull 2b
      // b5: ldc2_w -1265153585728802913
      // b8: lload 2
      // b9: invokedynamic Ð (JJ)Z bsm=a/bu.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: ifeq cf
      // c1: bipush 0
      // c2: goto d0
      // c5: ldc2_w -1265399320501372919
      // c8: lload 2
      // c9: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/bu.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce: athrow
      // cf: bipush 1
      // d0: ldc2_w -1265472867049458771
      // d3: lload 2
      // d4: invokedynamic Ð (ZJJ)V bsm=a/bu.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d9: aload 0
      // da: aload 6
      // dc: invokevirtual a/bu.A (Ljava/lang/Object;)La/A7;
      // df: pop
      // e0: return
      // try (30 -> 34): 35 a/Pl
      // try (31 -> 40): 41 a/Pl
      // try (46 -> 51): 52 a/Pl
      // try (48 -> 62): 63 a/Pl
      // try (70 -> 76): 76 a/Pl
   }

   @Generated
   public int X() {
      return this.C;
   }

   @Generated
   public boolean f() {
      return this.z;
   }

   public static void t(AY[] var0) {
      H = var0;
   }

   public static AY[] E() {
      return H;
   }

   static {
      long var11 = a ^ 50144418763601L;
      b();
      AY[] var10000 = new AY[5];
      g<"Ð">(var10000, 908195379100808847L, var11);
      Cipher var0;
      Cipher var14 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var14.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "\u000f}-¬\u001d'ì\u009af\u008c\u0093óa\u001f%\u0086";
      int var5 = "\u000f}-¬\u001d'ì\u009af\u008c\u0093óa\u001f%\u0086".length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var15 = var6;
         var10001 = var3++;
         long var18 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var20 = -1;

         while (true) {
            long var8 = var18;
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
            long var22 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var20) {
               case 0:
                  var15[var10001] = var22;
                  if (var2 >= var5) {
                     i = var6;
                     j = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var15[var10001] = var22;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "U¨ó¸±\u0093ïèôÔ´Ó¨¥4°";
                  var5 = "U¨ó¸±\u0093ïèôÔ´Ó¨¥4°".length();
                  var2 = 0;
            }

            byte var17 = var2;
            var2 += 8;
            var7 = var4.substring(var17, var2).getBytes("ISO-8859-1");
            var15 = var6;
            var10001 = var3++;
            var18 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var20 = 0;
         }
      }
   }

   private static Pl b(Pl var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 30828;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = j.get(var14);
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
      long var5 = i[var3];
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
         throw new RuntimeException("a/bu", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = j.putIfAbsent(var14, var17);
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

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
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
         throw new RuntimeException("a/bu" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (x[var4] != null) {
         return var4;
      }

      Object var5 = w[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 7;
         case 1 -> 0;
         case 2 -> 51;
         case 3 -> 29;
         case 4 -> 36;
         case 5 -> 13;
         case 6 -> 52;
         case 7 -> 3;
         case 8 -> 62;
         case 9 -> 57;
         case 10 -> 20;
         case 11 -> 43;
         case 12 -> 46;
         case 13 -> 53;
         case 14 -> 32;
         case 15 -> 5;
         case 16 -> 47;
         case 17 -> 56;
         case 18 -> 30;
         case 19 -> 25;
         case 20 -> 63;
         case 21 -> 23;
         case 22 -> 48;
         case 23 -> 19;
         case 24 -> 45;
         case 25 -> 24;
         case 26 -> 50;
         case 27 -> 54;
         case 28 -> 40;
         case 29 -> 8;
         case 30 -> 33;
         case 31 -> 34;
         case 32 -> 15;
         case 33 -> 59;
         case 34 -> 6;
         case 35 -> 16;
         case 36 -> 38;
         case 37 -> 55;
         case 38 -> 17;
         case 39 -> 35;
         case 40 -> 26;
         case 41 -> 60;
         case 42 -> 42;
         case 43 -> 27;
         case 44 -> 12;
         case 45 -> 61;
         case 46 -> 37;
         case 47 -> 41;
         case 48 -> 2;
         case 49 -> 21;
         case 50 -> 4;
         case 51 -> 39;
         case 52 -> 11;
         case 53 -> 18;
         case 54 -> 58;
         case 55 -> 14;
         case 56 -> 1;
         case 57 -> 9;
         case 58 -> 22;
         case 59 -> 31;
         case 60 -> 10;
         case 61 -> 44;
         case 62 -> 49;
         default -> 28;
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

      x[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      w[0] = "}\u001b9a";
      w[1] = "D<Z$\u0007!$";
      w[2] = void.class;
      x[2] = "java/lang/Void";
      w[3] = "TF\u001a{";
      w[4] = "sa\u001f\u0006\u0010W\u0013";
      w[5] = "GLh;";
      w[6] = boolean.class;
      x[6] = "java/lang/Boolean";
      w[7] = "Wd;\u0017@\u0019\\k*X!\u0017W`.\u0002";
      w[8] = "MJL\u0001\u001b?\u0019\u0005Vh\u0015N\u0013@M\u0005B>U\u0015JQ\u007ft\u0012\u001aAU\u000f2G\u001d\u0015h";
      w[9] = "y-x\u0013!Q%,o\u0002\u001bGBrd[zX%-s_!?xt\"\fy\u000f!sg\u001c\u001b";
      w[10] = "\u0003\u0013 #\u0007uW\\:J.\u0004]R)0\u000eu\u0018\u001d+ c";
      w[11] = "\tW]=\u0007w]\u0018GT\u001f\u0006W\u0016T.\u000ew\u0012YV>c<WZR6SeP\u001fBT";
      w[12] = "*B\u0015`D\u0006vC\u0002q~\b\u0011\u001d\t(\u001f\u000fvB\u001e,Dh";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = w[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(x[var4], false, bu.class.getClassLoader());
            w[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = h(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = w[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = x[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = g(var12, var10, var11);
         if (var13 != null) {
            w[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = h(var14[var15], var10, var11);
               if (var13 != null) {
                  w[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = n(499803939324298L, 0L);
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = h(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = w[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = x[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = g(var23, var10, var15, var13, var14);
         if (var26 != null) {
            w[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = n(499803939324298L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = h(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  w[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = n(499803939324298L, 0L);
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'T' && var8 != 241 && var8 != 202 && var8 != 203) {
            var11 = p(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)w[m(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'S') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 208) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)w[m(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'T') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 241) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 202) {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite g(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/bu" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
