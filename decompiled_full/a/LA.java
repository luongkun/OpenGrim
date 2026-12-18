package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public non-sealed class LA extends HQ {
   private final CharSequence f;
   private int[] J;
   private int o;
   private static final long a = odd.WY(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[26];
   private static final String[] i = new String[26];

   LA(int var1, yT var2, short var3, int var4, int var5) {
      long var6 = ((long)var1 << 32 | (long)var3 << 48 >>> 32 | (long)var5 << 48 >>> 48) ^ a;
      long var10001 = var6 ^ 72126074243519L;
      int var8 = (int)((var6 ^ 72126074243519L) >>> 48);
      int var9 = (int)((var6 ^ 72126074243519L) << 16 >>> 32);
      int var10 = (int)(var10001 << 48 >>> 48);
      super(var2);
      this.f = new CP5(this);
      short var11 = (short)var8;
      Object[] var10006 = new Object[]{null, null, null, Integer.valueOf((char)var10)};
      var10006[2] = var9;
      var10006[1] = var4;
      var10006[0] = Integer.valueOf(var11);
      this.J = new int[b<"ø">(var10006, 7721374737869041365L, var6)];
   }

   public CharSequence F() {
      long var1 = a ^ 88415217019564L;
      long var3 = var1 ^ 24089186668802L;
      b<"y">(this, new Object[]{var3}, 3638097867001651263L, var1);
      return this.f;
   }

   public int Z() {
      long var1 = a ^ 65188389004368L;
      long var3 = var1 ^ 139400347738110L;
      b<"y">(this, new Object[]{var3}, 8971581245907676867L, var1);
      return this.o;
   }

   public int L() {
      return this.J.length;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void M(CharSequence var1) {
      long var2 = a ^ 124248911088424L;
      long var4 = var2 ^ 79029423385697L;
      long var6 = var2 ^ 11534963079827L;
      long var8 = var2 ^ 70353995530950L;
      int var10000 = b<"ø">(-3172263903543700809L, var2);
      b<"y">(b<"þ">(this, -3172306952828230136L, var2), new Object[]{var4}, -3171822880149171778L, var2);
      boolean var10 = (boolean)var10000;
      Objects.requireNonNull(var1, null);
      int var11 = var1.length();
      Object[] var10005 = new Object[]{null, var1, var11};
      var10005[0] = var6;
      int var13;
      var10000 = var13 = b<"y">(this, var10005, -3172631595917047699L, var2);

      label108: {
         int var14;
         label109: {
            label101: {
               label110: {
                  try {
                     if (!var10) {
                        break label101;
                     }

                     if (var10000 == 0) {
                        break label110;
                     }
                  } catch (Pl var23) {
                     throw b<"ø">(var23, -3172650768142109579L, var2);
                  }

                  var14 = var13 ^ a<"f">(1390, 1826877616150944543L ^ var2);

                  try {
                     if (var10) {
                        break label109;
                     }
                  } catch (Pl var22) {
                     throw b<"ø">(var22, -3172650768142109579L, var2);
                  }
               }

               try {
                  var10000 = var13 ^ a<"f">(32566, 6309948220506071366L ^ var2);
               } catch (Pl var17) {
                  throw b<"ø">(var17, -3172650768142109579L, var2);
               }
            }

            var14 = var10000;

            try {
               if (!var10) {
                  break label108;
               }
            } catch (Pl var20) {
               throw b<"ø">(var20, -3172650768142109579L, var2);
            }
         }

         label88:
         while (true) {
            switch (var14 ^ var13 ^ a<"f">(1390, 1826877616150944543L ^ var2)) {
               case 0:
                  break label108;
               case 1:
                  break label88;
               case 3:
                  var10000 = var11;
                  int var10001 = this.J.length;
                  if (var10) {
                     if ((var13 = var11) > var10001) {
                        var14 = var13 ^ a<"f">(5536, 8773749127581895634L ^ var2);

                        try {
                           if (var10) {
                              break;
                           }
                        } catch (Pl var21) {
                           throw b<"ø">(var21, -3172650768142109579L, var2);
                        }
                     }

                     try {
                        var10000 = var13;
                        var10001 = a<"f">(22862, 8108963508179355453L ^ var2);
                     } catch (Pl var16) {
                        throw b<"ø">(var16, -3172650768142109579L, var2);
                     }
                  }

                  var14 = var10000 ^ var10001;
                  if (var10) {
                     break;
                  }
               case 2:
                  b<"y">(this, new Object[]{Math.max(var11, 2 * this.J.length)}, -3172517875130968555L, var2);
                  break label88;
               default:
                  throw null;
            }
         }

         int var12 = 0;

         while (true) {
            if (var12 < var11) {
               try {
                  var26 = this;
                  if (!var10) {
                     break;
                  }

                  this.J[var12] = var1.charAt(var12);
                  var12++;
                  if (var10) {
                     continue;
                  }
               } catch (Pl var19) {
                  throw b<"ø">(var19, -3172650768142109579L, var2);
               }
            }

            try {
               if (var11 < this.o) {
                  Arrays.fill(this.J, var11, this.o, 0);
               }
            } catch (Pl var18) {
               throw b<"ø">(var18, -3172650768142109579L, var2);
            }

            this.o = var11;
            var26 = this;
            break;
         }

         b<"y">(var26, new Object[]{var8}, -3172748155979911993L, var2);
         return;
      }

      try {
         ;
      } catch (Pl var15) {
         throw b<"ø">(var15, -3172650768142109579L, var2);
      }
   }

   public void W(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/LA.a J
      // 03: ldc2_w 76347425235022
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 71185806714218
      // 0d: lxor
      // 0e: lstore 4
      // 10: dup2
      // 11: ldc2_w 47525725264384
      // 14: lxor
      // 15: dup2
      // 16: bipush 48
      // 18: lushr
      // 19: l2i
      // 1a: istore 6
      // 1c: dup2
      // 1d: bipush 16
      // 1f: lshl
      // 20: bipush 32
      // 22: lushr
      // 23: l2i
      // 24: istore 7
      // 26: dup2
      // 27: bipush 48
      // 29: lshl
      // 2a: bipush 48
      // 2c: lushr
      // 2d: l2i
      // 2e: istore 8
      // 30: pop2
      // 31: pop2
      // 32: ldc2_w 8691765319350868668
      // 35: lload 2
      // 36: invokedynamic ø (JJ)Z bsm=a/LA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: istore 9
      // 3d: aload 0
      // 3e: iload 9
      // 40: ifne bd
      // 43: ldc2_w 8691815145069301102
      // 46: lload 2
      // 47: invokedynamic þ (Ljava/lang/Object;JJ)La/yT; bsm=a/LA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: lload 4
      // 4e: bipush 1
      // 4f: anewarray 39
      // 52: dup_x2
      // 53: dup_x2
      // 54: pop
      // 55: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 58: bipush 0
      // 59: swap
      // 5a: aastore
      // 5b: ldc2_w 8691163496831015685
      // 5e: lload 2
      // 5f: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: iload 6
      // 66: i2s
      // 67: iload 1
      // 68: iload 7
      // 6a: iload 8
      // 6c: i2c
      // 6d: bipush 4
      // 6e: anewarray 39
      // 71: dup_x1
      // 72: swap
      // 73: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 76: bipush 3
      // 77: swap
      // 78: aastore
      // 79: dup_x1
      // 7a: swap
      // 7b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7e: bipush 2
      // 7f: swap
      // 80: aastore
      // 81: dup_x1
      // 82: swap
      // 83: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 86: bipush 1
      // 87: swap
      // 88: aastore
      // 89: dup_x1
      // 8a: swap
      // 8b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 8e: bipush 0
      // 8f: swap
      // 90: aastore
      // 91: ldc2_w 8689906356467793258
      // 94: lload 2
      // 95: invokedynamic ø (Ljava/lang/Object;JJ)I bsm=a/LA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: aload 0
      // 9b: getfield a/LA.J [I
      // 9e: arraylength
      // 9f: if_icmple d3
      // a2: goto af
      // a5: ldc2_w 8691470777315778323
      // a8: lload 2
      // a9: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/LA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: athrow
      // af: aload 0
      // b0: goto bd
      // b3: ldc2_w 8691470777315778323
      // b6: lload 2
      // b7: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/LA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: athrow
      // bd: iload 1
      // be: bipush 1
      // bf: anewarray 39
      // c2: dup_x1
      // c3: swap
      // c4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // c7: bipush 0
      // c8: swap
      // c9: aastore
      // ca: ldc2_w 8691603948926238067
      // cd: lload 2
      // ce: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d3: return
      // try (37 -> 95): 96 a/Pl
      // try (40 -> 101): 102 a/Pl
   }

   private void s(Object[] var1) {
      int[] var3 = Arrays.copyOf(this.J, (Integer)var1[0]);
      Arrays.fill(this.J, 0);
      this.J = var3;
   }

   private boolean m(Object[] param1) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 4
      // 0c: dup
      // 0d: bipush 2
      // 0e: aaload
      // 0f: checkcast java/lang/Integer
      // 12: invokevirtual java/lang/Integer.intValue ()I
      // 15: istore 3
      // 16: pop
      // 17: getstatic a/LA.a J
      // 1a: lload 4
      // 1c: lxor
      // 1d: lstore 4
      // 1f: ldc2_w -1026849444434087695
      // 22: lload 4
      // 24: invokedynamic ø (JJ)Z bsm=a/LA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: istore 6
      // 2b: iload 3
      // 2c: iload 6
      // 2e: ifeq 54
      // 31: aload 0
      // 32: getfield a/LA.o I
      // 35: if_icmpeq 53
      // 38: goto 46
      // 3b: ldc2_w -1027306733450701261
      // 3e: lload 4
      // 40: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/LA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: bipush 0
      // 47: ireturn
      // 48: ldc2_w -1027306733450701261
      // 4b: lload 4
      // 4d: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/LA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: bipush 0
      // 54: istore 7
      // 56: iload 7
      // 58: iload 3
      // 59: if_icmpge ba
      // 5c: aload 0
      // 5d: getfield a/LA.J [I
      // 60: iload 7
      // 62: iaload
      // 63: iload 6
      // 65: lload 4
      // 67: ldc2_w 3020113900249218238
      // 6a: lcmp
      // 6b: ifge 73
      // 6e: ifeq c2
      // 71: iload 6
      // 73: ifeq b1
      // 76: goto 84
      // 79: ldc2_w -1027306733450701261
      // 7c: lload 4
      // 7e: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/LA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: aload 1
      // 85: bipush 1
      // 86: aaload
      // 87: checkcast java/lang/CharSequence
      // 8a: iload 7
      // 8c: invokeinterface java/lang/CharSequence.charAt (I)C 2
      // 91: if_icmpeq b2
      // 94: goto a2
      // 97: ldc2_w -1027306733450701261
      // 9a: lload 4
      // 9c: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/LA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: athrow
      // a2: bipush 0
      // a3: goto b1
      // a6: ldc2_w -1027306733450701261
      // a9: lload 4
      // ab: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/LA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: athrow
      // b1: ireturn
      // b2: iinc 7 1
      // b5: iload 6
      // b7: ifne 56
      // ba: lconst_1
      // bb: lload 4
      // bd: lcmp
      // be: ifge 5c
      // c1: bipush 1
      // c2: ireturn
      // try (22 -> 28): 29 a/Pl
      // try (25 -> 35): 35 a/Pl
      // try (44 -> 56): 57 a/Pl
      // try (54 -> 68): 69 a/Pl
      // try (61 -> 74): 75 a/Pl
   }

   static {
      b();
      long var0 = a ^ 77009777457957L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[4];
      int var5 = 0;
      String var6 = "\u000b\u008d^_â®;\u009bÜ\u0086Ï\u0090\u00991&\"";
      int var7 = "\u000b\u008d^_â®;\u009bÜ\u0086Ï\u0090\u00991&\"".length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
               new byte[]{
                  (byte)(var10 >>> 56),
                  (byte)(var10 >>> 48),
                  (byte)(var10 >>> 40),
                  (byte)(var10 >>> 32),
                  (byte)(var10 >>> 24),
                  (byte)(var10 >>> 16),
                  (byte)(var10 >>> 8),
                  (byte)var10
               }
            );
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     c = var8;
                     d = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "}\u001c\u0014¶{MP\u0088\u009d\u0014\t¨\u008fNÎO";
                  var7 = "}\u001c\u0014¶{MP\u0088\u009d\u0014\t¨\u008fNÎO".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 19852;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = d.get(var14);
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
      long var5 = c[var3];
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
      Object[] var9 = (Object[])g.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            g.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/LA", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = d.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/LA" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 15;
         case 1 -> 5;
         case 2 -> 31;
         case 3 -> 35;
         case 4 -> 39;
         case 5 -> 38;
         case 6 -> 34;
         case 7 -> 17;
         case 8 -> 13;
         case 9 -> 11;
         case 10 -> 23;
         case 11 -> 41;
         case 12 -> 45;
         case 13 -> 26;
         case 14 -> 44;
         case 15 -> 27;
         case 16 -> 21;
         case 17 -> 14;
         case 18 -> 42;
         case 19 -> 56;
         case 20 -> 20;
         case 21 -> 40;
         case 22 -> 7;
         case 23 -> 32;
         case 24 -> 43;
         case 25 -> 24;
         case 26 -> 30;
         case 27 -> 62;
         case 28 -> 50;
         case 29 -> 2;
         case 30 -> 3;
         case 31 -> 59;
         case 32 -> 54;
         case 33 -> 16;
         case 34 -> 49;
         case 35 -> 1;
         case 36 -> 6;
         case 37 -> 47;
         case 38 -> 58;
         case 39 -> 10;
         case 40 -> 33;
         case 41 -> 8;
         case 42 -> 0;
         case 43 -> 55;
         case 44 -> 28;
         case 45 -> 51;
         case 46 -> 12;
         case 47 -> 29;
         case 48 -> 57;
         case 49 -> 37;
         case 50 -> 25;
         case 51 -> 36;
         case 52 -> 19;
         case 53 -> 60;
         case 54 -> 52;
         case 55 -> 9;
         case 56 -> 53;
         case 57 -> 63;
         case 58 -> 22;
         case 59 -> 48;
         case 60 -> 4;
         case 61 -> 46;
         case 62 -> 18;
         default -> 61;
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
      h[0] = "Pt}\u0000";
      h[1] = "\u0015}\u001eTT\u0003`]\u0015[EL\u0001S\u001ePA\u0016u";
      h[2] = void.class;
      i[2] = "java/lang/Void";
      h[3] = "f..\u0003\u0007q\u0013\u000e%\f\u0016>r\u0000.\u0007\u0012d\u0006";
      h[4] = boolean.class;
      i[4] = "java/lang/Boolean";
      h[5] = "z\u007f5[";
      h[6] = "\u0013\\HS";
      h[7] = "\u0001*\b3";
      h[8] = "_\u0012\u0012F\u001dM*2\u0019I\f\u0002K<\u0012B\bX?";
      h[9] = "pE\u000b:Qk\u0005e\u00005@$dk\u000b>D~\u0010";
      h[10] = "\u0018l$1g(mL/>vg\fB$5r=x";
      h[11] = "jAz,s\b\u001faq#bG~oz(f\u001d\n";
      h[12] = int.class;
      i[12] = "java/lang/Integer";
      h[13] = ")t.*\u0003D\\T%%\u0012\u000b=Z..\u0016QI";
      h[14] = "\u000e`\u0012M=!\u0005o\u0003\u0002\\/\u000ed\u0007X";
      h[15] = "3\u0010wcR''[t\u0002.Eo\u000e|k\u0006:gWq9ou?\u0010\u007fl\b9\"\u0001q\u0002";
      h[16] = "\u000fQ (_}SHp1%~4\u001531\u001d%VO s@\u0018";
      h[17] = "\u0011\t\u001b_\u0014)\u0005B\u0018>cKM\u0017\u0010W@4EN\u001d\u0005)r\u000e\tZ[R:\u0000L]>";
      h[18] = "yF\u0011}\n-%_Adp%B\u0002\u0002dHu X\u0011&\u0015H";
      h[19] = ".)5G\b-:b6&uO\u007f5%OHrs93F";
      h[20] = "PK\u0017,\u0001\u0007D\u0000\u0014MUe\u0000\u0000U4\u0003\u000eAPP <X\f\t\u0014rW\u0019\\\f\u0000M";
      h[21] = "K<\u0006(SH_w\u0005I%*\u0017\"\r \u0007U\u001f{\u0000rn\u0013T<G,\u0015[Zy@I";
      h[22] = "$>(8m_0u+Y+=x #09Bpy.bP\u0004;>i<+L5{nY";
      h[23] = "\b3\u000e_+\u001d\u001cx\r>s\u007fT-\u0005W\u007f\u0000\\t\b\u0005\u0016E\u001a7L\u0003t\u001f\tu\u0011>";
      h[24] = "|>\u000f)./p2\u0019 Su@i\u00011:{?aX<h\u0012y*\u001f{6i1$Z|S";
      h[25] = "m+\u001b#L%a'\r*1AQ|\u0015;Xq.tL6\n\u0018h?\u000bqTc 1Nv1";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, LA.class.getClassLoader());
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
            var12 = f(1006398838967507L, 0L);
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
            var23 = f(1006398838967507L, 0L);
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
            var23 = f(1006398838967507L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 254 && var8 != 227 && var8 != 240 && var8 != 'i') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'y') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 248) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 254) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 227) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 240) {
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
         throw new RuntimeException("a/LA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
