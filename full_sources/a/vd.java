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
import net.minecraft.world.entity.LivingEntity;
import org.joml.Vector3f;

public class vd implements T {
   private static final float u = 0.7F;
   private static final float M = 0.025F;
   private final List<wT> z;
   private final float D;
   private final float n;
   private final float G;
   private final float F;
   private final float U;
   private final float Z;
   private static int[] H;
   private static final long a = odd.Vt(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[9];
   private static final String[] f = new String[9];

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private vd(long var1, List var3) {
      var1 = a ^ var1;
      super();
      int[] var10000 = b<"Ö">(4890125010068661966L, var1);
      float var5 = Float.POSITIVE_INFINITY;
      int[] var4 = var10000;
      float var6 = Float.POSITIVE_INFINITY;
      float var7 = Float.NEGATIVE_INFINITY;
      float var8 = Float.NEGATIVE_INFINITY;
      float var9 = 0.0F;
      Vector3f var10 = new Vector3f();
      Iterator var11 = var3.iterator();

      while (true) {
         if (var11.hasNext()) {
            wT var12 = (wT)var11.next();

            try {
               if (var4 != null) {
                  break;
               }

               var16 = var9 + var12.uo();
            } catch (Pl var14) {
               throw b<"Ö">(var14, 4890549278193213565L, var1);
            }

            label50:
            while (true) {
               var9 = var16;
               int var13 = 0;

               label48:
               while (true) {
                  if (var13 < a<"b">(9049, 307090468926766545L ^ var1)) {
                     var12.f(var13, var10);
                     var5 = Math.min(var5, var10.x);
                  } else if (1L < var1) {
                     var10000 = var4;
                     break label50;
                  }

                  do {
                     var16 = Math.min(var6, var10.y);
                     if (var4 != null) {
                        continue label50;
                     }

                     var6 = var16;
                     var10000 = var4;
                     if (var1 < 0L) {
                        break label50;
                     }

                     var7 = Math.max(var7, var10.x);
                     var8 = Math.max(var8, var10.y);
                     var13++;
                     if (var4 == null) {
                        continue label48;
                     }
                  } while (1L >= var1);

                  var10000 = var4;
                  break label50;
               }
            }

            if (var10000 == null) {
               continue;
            }
         }

         this.z = var3;
         if (1L < var1) {
            this.D = var9;
            this.n = var5;
            this.G = var6;
            this.F = var7 - var5;
            this.U = var8 - var6;
            this.Z = (float)Math.sqrt(this.F * this.F + this.U * this.U);
         }
         break;
      }
   }

   public static vd D(LivingEntity var0, float var1) {
      long var2 = a ^ 111535573419274L;
      long var4 = var2 ^ 95881273378517L;
      List var6 = C0T.q(new Object[]{var0, var1});

      try {
         if (var6.isEmpty()) {
            return null;
         }
      } catch (Pl var7) {
         throw b<"Ö">(var7, -7905639325627764246L, var2);
      }

      return new vd(var4, var6);
   }

   @Override
   public float g() {
      return this.U;
   }

   @Override
   public float N() {
      return this.Z;
   }

   @Override
   public DY C(mz var1) {
      long var2 = a ^ 45565899362558L;
      long var4 = var2 ^ 76742363754221L;
      long var6 = var2 ^ 87939529407028L;
      long var8 = var2 ^ 13386202696873L;
      wT var10 = this.C(new Object[]{var8});
      Vector3f var11 = var10.C(z(new Object[]{var10, var4}));
      mz var10002 = var1.x(var11.x, var11.y, var11.z);
      float var10003 = var11.x - this.n;
      Object[] var10007 = new Object[]{null, null, this.F};
      var10007[1] = var6;
      var10007[0] = var10003;
      var10003 = z(var10007);
      float var10004 = var11.y - this.G;
      Object[] var10008 = new Object[]{null, null, this.U};
      var10008[1] = var6;
      var10008[0] = var10004;
      return new DY(var10002, var10003, z(var10008));
   }

   private wT C(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      int[] var10000 = b<"Ö">(-7181796850053760698L, var2);
      float var5 = J1.P(0.0F, this.D);
      float var6 = 0.0F;
      Iterator var7 = this.z.iterator();
      int[] var4 = var10000;

      while (true) {
         if (var7.hasNext()) {
            var11 = var7;
            if (0L < var2) {
               if (var4 != null) {
                  break;
               }

               var11 = var7.next();
            }

            wT var8 = (wT)var11;
            var6 += var8.uo();

            try {
               if (var5 <= var6) {
                  return var8;
               }
            } catch (Pl var9) {
               throw b<"Ö">(var9, -7181359380366082059L, var2);
            }

            if (var4 == null) {
               continue;
            }
         }

         var11 = this;
         if (1L <= var2) {
            var11 = this.z.getLast();
         }
         break;
      }

      return (wT)var11;
   }

   private static Vector3f z(Object[] var0) {
      wT var3 = (wT)var0[0];
      long var1 = (Long)var0[1];
      var1 = a ^ var1;
      long var4 = var1 ^ 132893928871824L;

      try {
         if (J1.P(0.0F, 1.0F) < 0.7F) {
            return R(new Object[]{var4, var3});
         }
      } catch (Pl var6) {
         throw b<"Ö">(var6, 9084576657118059953L, var1);
      }

      return new Vector3f(J1.P(var3.uX(), var3.uP()), J1.P(var3.u0(), var3.u4()), J1.P(var3.uZ(), var3.u3()));
   }

   private static Vector3f R(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast a/wT
      // 011: astore 1
      // 012: pop
      // 013: getstatic a/vd.a J
      // 016: lload 2
      // 017: lxor
      // 018: lstore 2
      // 019: aload 1
      // 01a: invokevirtual a/wT.uP ()F
      // 01d: aload 1
      // 01e: invokevirtual a/wT.uX ()F
      // 021: fsub
      // 022: fstore 5
      // 024: aload 1
      // 025: invokevirtual a/wT.u4 ()F
      // 028: aload 1
      // 029: invokevirtual a/wT.u0 ()F
      // 02c: fsub
      // 02d: fstore 6
      // 02f: aload 1
      // 030: invokevirtual a/wT.u3 ()F
      // 033: aload 1
      // 034: invokevirtual a/wT.uZ ()F
      // 037: fsub
      // 038: fstore 7
      // 03a: fload 5
      // 03c: fload 6
      // 03e: fmul
      // 03f: fstore 8
      // 041: fload 5
      // 043: fload 7
      // 045: fmul
      // 046: fstore 9
      // 048: ldc2_w 9134278185762839504
      // 04b: lload 2
      // 04c: invokedynamic Ö (JJ)[I bsm=a/vd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: fload 6
      // 053: fload 7
      // 055: fmul
      // 056: fstore 10
      // 058: astore 4
      // 05a: fconst_0
      // 05b: fconst_2
      // 05c: fload 8
      // 05e: fload 9
      // 060: fadd
      // 061: fload 10
      // 063: fadd
      // 064: fmul
      // 065: invokestatic a/J1.P (FF)F
      // 068: fstore 11
      // 06a: fload 11
      // 06c: fload 8
      // 06e: fcmpg
      // 06f: dup
      // 070: istore 12
      // 072: aload 4
      // 074: ifnonnull 0c1
      // 077: ifge 0a4
      // 07a: goto 087
      // 07d: ldc2_w 9133572708874116451
      // 080: lload 2
      // 081: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/vd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: athrow
      // 087: iload 12
      // 089: sipush 23481
      // 08c: lconst_1
      // 08d: lload 2
      // 08e: lcmp
      // 08f: ifge 0b3
      // 092: ldc2_w 2746576662857054252
      // 095: lload 2
      // 096: lxor
      // 097: invokedynamic b (IJ)I bsm=a/vd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: ixor
      // 09d: istore 13
      // 09f: aload 4
      // 0a1: ifnull 338
      // 0a4: iload 12
      // 0a6: sipush 1553
      // 0a9: ldc2_w 3843099599382291840
      // 0ac: lload 2
      // 0ad: lxor
      // 0ae: invokedynamic b (IJ)I bsm=a/vd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: ixor
      // 0b4: goto 0c1
      // 0b7: ldc2_w 9133572708874116451
      // 0ba: lload 2
      // 0bb: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/vd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: athrow
      // 0c1: istore 13
      // 0c3: lload 2
      // 0c4: lconst_0
      // 0c5: lcmp
      // 0c6: iflt 0ce
      // 0c9: aload 4
      // 0cb: ifnull 338
      // 0ce: new org/joml/Vector3f
      // 0d1: dup
      // 0d2: aload 1
      // 0d3: invokevirtual a/wT.uX ()F
      // 0d6: aload 1
      // 0d7: invokevirtual a/wT.uP ()F
      // 0da: invokestatic a/J1.P (FF)F
      // 0dd: aload 1
      // 0de: invokevirtual a/wT.u0 ()F
      // 0e1: aload 1
      // 0e2: invokevirtual a/wT.u4 ()F
      // 0e5: invokestatic a/J1.P (FF)F
      // 0e8: aload 1
      // 0e9: invokevirtual a/wT.uZ ()F
      // 0ec: fload 7
      // 0ee: bipush 1
      // 0ef: anewarray 4
      // 0f2: dup_x1
      // 0f3: swap
      // 0f4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0f7: bipush 0
      // 0f8: swap
      // 0f9: aastore
      // 0fa: invokestatic a/vd.A ([Ljava/lang/Object;)F
      // 0fd: fadd
      // 0fe: invokespecial org/joml/Vector3f.<init> (FFF)V
      // 101: areturn
      // 102: ldc2_w 9133572708874116451
      // 105: lload 2
      // 106: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/vd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: athrow
      // 10c: fload 11
      // 10e: fload 8
      // 110: lconst_0
      // 111: lload 2
      // 112: lcmp
      // 113: ifgt 123
      // 116: aload 4
      // 118: ifnonnull 17b
      // 11b: fconst_2
      // 11c: lload 2
      // 11d: lconst_1
      // 11e: lcmp
      // 11f: ifle 17a
      // 122: fmul
      // 123: fcmpg
      // 124: ifge 172
      // 127: goto 134
      // 12a: ldc2_w 9133572708874116451
      // 12d: lload 2
      // 12e: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/vd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: athrow
      // 134: new org/joml/Vector3f
      // 137: dup
      // 138: aload 1
      // 139: invokevirtual a/wT.uX ()F
      // 13c: aload 1
      // 13d: invokevirtual a/wT.uP ()F
      // 140: invokestatic a/J1.P (FF)F
      // 143: aload 1
      // 144: invokevirtual a/wT.u0 ()F
      // 147: aload 1
      // 148: invokevirtual a/wT.u4 ()F
      // 14b: invokestatic a/J1.P (FF)F
      // 14e: aload 1
      // 14f: invokevirtual a/wT.u3 ()F
      // 152: fload 7
      // 154: bipush 1
      // 155: anewarray 4
      // 158: dup_x1
      // 159: swap
      // 15a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 15d: bipush 0
      // 15e: swap
      // 15f: aastore
      // 160: invokestatic a/vd.A ([Ljava/lang/Object;)F
      // 163: fsub
      // 164: invokespecial org/joml/Vector3f.<init> (FFF)V
      // 167: areturn
      // 168: ldc2_w 9133572708874116451
      // 16b: lload 2
      // 16c: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/vd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: athrow
      // 172: fload 11
      // 174: fload 8
      // 176: fconst_2
      // 177: fmul
      // 178: fload 9
      // 17a: fadd
      // 17b: fcmpg
      // 17c: lconst_1
      // 17d: lload 2
      // 17e: lcmp
      // 17f: ifgt 1cf
      // 182: dup
      // 183: aload 4
      // 185: ifnonnull 1ce
      // 188: istore 12
      // 18a: lload 2
      // 18b: lconst_1
      // 18c: lcmp
      // 18d: iflt 1b4
      // 190: ifge 1b2
      // 193: iload 12
      // 195: sipush 23789
      // 198: ldc2_w 3743746274076721022
      // 19b: lload 2
      // 19c: lxor
      // 19d: ldc2_w 1330549148202207907
      // 1a0: lload 2
      // 1a1: lcmp
      // 1a2: ifle 345
      // 1a5: invokedynamic b (IJ)I bsm=a/vd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: ixor
      // 1ab: istore 13
      // 1ad: aload 4
      // 1af: ifnull 338
      // 1b2: iload 12
      // 1b4: sipush 4517
      // 1b7: ldc2_w 5871126047992689201
      // 1ba: lload 2
      // 1bb: lxor
      // 1bc: invokedynamic b (IJ)I bsm=a/vd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: goto 1ce
      // 1c4: ldc2_w 9133572708874116451
      // 1c7: lload 2
      // 1c8: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/vd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: athrow
      // 1ce: ixor
      // 1cf: ldc2_w -2852563089535743877
      // 1d2: lload 2
      // 1d3: lcmp
      // 1d4: ifgt 34b
      // 1d7: istore 13
      // 1d9: aload 4
      // 1db: ifnull 338
      // 1de: new org/joml/Vector3f
      // 1e1: dup
      // 1e2: aload 1
      // 1e3: invokevirtual a/wT.uX ()F
      // 1e6: aload 1
      // 1e7: invokevirtual a/wT.uP ()F
      // 1ea: invokestatic a/J1.P (FF)F
      // 1ed: aload 1
      // 1ee: invokevirtual a/wT.u0 ()F
      // 1f1: fload 6
      // 1f3: bipush 1
      // 1f4: anewarray 4
      // 1f7: dup_x1
      // 1f8: swap
      // 1f9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1fc: bipush 0
      // 1fd: swap
      // 1fe: aastore
      // 1ff: invokestatic a/vd.A ([Ljava/lang/Object;)F
      // 202: fadd
      // 203: aload 1
      // 204: invokevirtual a/wT.uZ ()F
      // 207: aload 1
      // 208: invokevirtual a/wT.u3 ()F
      // 20b: invokestatic a/J1.P (FF)F
      // 20e: invokespecial org/joml/Vector3f.<init> (FFF)V
      // 211: areturn
      // 212: ldc2_w 9133572708874116451
      // 215: lload 2
      // 216: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/vd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: athrow
      // 21c: fload 11
      // 21e: fload 8
      // 220: fconst_2
      // 221: fmul
      // 222: fload 9
      // 224: fconst_2
      // 225: fmul
      // 226: fadd
      // 227: fcmpg
      // 228: lconst_0
      // 229: lload 2
      // 22a: lcmp
      // 22b: ifgt 279
      // 22e: dup
      // 22f: aload 4
      // 231: ifnonnull 278
      // 234: istore 12
      // 236: lconst_0
      // 237: lload 2
      // 238: lcmp
      // 239: ifgt 25e
      // 23c: ifge 25c
      // 23f: iload 12
      // 241: sipush 9077
      // 244: ldc2_w 5084035676708667621
      // 247: lload 2
      // 248: lxor
      // 249: lload 2
      // 24a: lconst_1
      // 24b: lcmp
      // 24c: iflt 345
      // 24f: invokedynamic b (IJ)I bsm=a/vd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: ixor
      // 255: istore 13
      // 257: aload 4
      // 259: ifnull 338
      // 25c: iload 12
      // 25e: sipush 9082
      // 261: ldc2_w 6636682836901986536
      // 264: lload 2
      // 265: lxor
      // 266: invokedynamic b (IJ)I bsm=a/vd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26b: goto 278
      // 26e: ldc2_w 9133572708874116451
      // 271: lload 2
      // 272: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/vd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 277: athrow
      // 278: ixor
      // 279: istore 13
      // 27b: aload 4
      // 27d: ifnull 338
      // 280: new org/joml/Vector3f
      // 283: dup
      // 284: aload 1
      // 285: invokevirtual a/wT.uX ()F
      // 288: aload 1
      // 289: invokevirtual a/wT.uP ()F
      // 28c: invokestatic a/J1.P (FF)F
      // 28f: aload 1
      // 290: invokevirtual a/wT.u4 ()F
      // 293: fload 6
      // 295: bipush 1
      // 296: anewarray 4
      // 299: dup_x1
      // 29a: swap
      // 29b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 29e: bipush 0
      // 29f: swap
      // 2a0: aastore
      // 2a1: invokestatic a/vd.A ([Ljava/lang/Object;)F
      // 2a4: fsub
      // 2a5: aload 1
      // 2a6: invokevirtual a/wT.uZ ()F
      // 2a9: aload 1
      // 2aa: invokevirtual a/wT.u3 ()F
      // 2ad: invokestatic a/J1.P (FF)F
      // 2b0: invokespecial org/joml/Vector3f.<init> (FFF)V
      // 2b3: areturn
      // 2b4: fload 11
      // 2b6: fload 8
      // 2b8: fconst_2
      // 2b9: fmul
      // 2ba: fload 9
      // 2bc: fconst_2
      // 2bd: fmul
      // 2be: fadd
      // 2bf: fload 10
      // 2c1: fadd
      // 2c2: fcmpg
      // 2c3: ifge 304
      // 2c6: new org/joml/Vector3f
      // 2c9: dup
      // 2ca: aload 1
      // 2cb: invokevirtual a/wT.uX ()F
      // 2ce: fload 5
      // 2d0: bipush 1
      // 2d1: anewarray 4
      // 2d4: dup_x1
      // 2d5: swap
      // 2d6: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2d9: bipush 0
      // 2da: swap
      // 2db: aastore
      // 2dc: invokestatic a/vd.A ([Ljava/lang/Object;)F
      // 2df: fadd
      // 2e0: aload 1
      // 2e1: invokevirtual a/wT.u0 ()F
      // 2e4: aload 1
      // 2e5: invokevirtual a/wT.u4 ()F
      // 2e8: invokestatic a/J1.P (FF)F
      // 2eb: aload 1
      // 2ec: invokevirtual a/wT.uZ ()F
      // 2ef: aload 1
      // 2f0: invokevirtual a/wT.u3 ()F
      // 2f3: invokestatic a/J1.P (FF)F
      // 2f6: invokespecial org/joml/Vector3f.<init> (FFF)V
      // 2f9: areturn
      // 2fa: ldc2_w 9133572708874116451
      // 2fd: lload 2
      // 2fe: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/vd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 303: athrow
      // 304: new org/joml/Vector3f
      // 307: dup
      // 308: aload 1
      // 309: invokevirtual a/wT.uP ()F
      // 30c: fload 5
      // 30e: bipush 1
      // 30f: anewarray 4
      // 312: dup_x1
      // 313: swap
      // 314: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 317: bipush 0
      // 318: swap
      // 319: aastore
      // 31a: invokestatic a/vd.A ([Ljava/lang/Object;)F
      // 31d: fsub
      // 31e: aload 1
      // 31f: invokevirtual a/wT.u0 ()F
      // 322: aload 1
      // 323: invokevirtual a/wT.u4 ()F
      // 326: invokestatic a/J1.P (FF)F
      // 329: aload 1
      // 32a: invokevirtual a/wT.uZ ()F
      // 32d: aload 1
      // 32e: invokevirtual a/wT.u3 ()F
      // 331: invokestatic a/J1.P (FF)F
      // 334: invokespecial org/joml/Vector3f.<init> (FFF)V
      // 337: areturn
      // 338: iload 13
      // 33a: iload 12
      // 33c: ixor
      // 33d: sipush 9077
      // 340: ldc2_w 5084035676708667621
      // 343: lload 2
      // 344: lxor
      // 345: invokedynamic b (IJ)I bsm=a/vd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34a: ixor
      // 34b: tableswitch 37 0 5 -203 -303 -365 -151 -637 -575
      // 370: aconst_null
      // 371: athrow
      // try (66 -> 69): 70 a/Pl
      // try (86 -> 95): 96 a/Pl
      // try (105 -> 134): 134 a/Pl
      // try (138 -> 154): 155 a/Pl
      // try (146 -> 186): 186 a/Pl
      // try (222 -> 230): 231 a/Pl
      // try (241 -> 270): 270 a/Pl
      // try (308 -> 316): 317 a/Pl
      // try (352 -> 391): 391 a/Pl
   }

   private static float A(Object[] var0) {
      return J1.P(0.0F, Math.min(0.025F, (Float)var0[0]));
   }

   private static float z(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Float
      // 11: invokevirtual java/lang/Float.floatValue ()F
      // 14: fstore 2
      // 15: dup
      // 16: bipush 2
      // 17: aaload
      // 18: checkcast java/lang/Float
      // 1b: invokevirtual java/lang/Float.floatValue ()F
      // 1e: fstore 1
      // 1f: pop
      // 20: getstatic a/vd.a J
      // 23: lload 3
      // 24: lxor
      // 25: lstore 3
      // 26: ldc2_w -6140550307631558693
      // 29: lload 3
      // 2a: invokedynamic Ö (JJ)[I bsm=a/vd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: astore 5
      // 31: fload 1
      // 32: aload 5
      // 34: ifnonnull 60
      // 37: ldc_w 1.0E-4
      // 3a: fcmpl
      // 3b: ifle 63
      // 3e: goto 4b
      // 41: ldc2_w -6139553741551040152
      // 44: lload 3
      // 45: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/vd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: fload 2
      // 4c: fload 1
      // 4d: fdiv
      // 4e: fconst_0
      // 4f: fconst_1
      // 50: invokestatic java/lang/Math.clamp (FFF)F
      // 53: goto 60
      // 56: ldc2_w -6139553741551040152
      // 59: lload 3
      // 5a: invokedynamic Ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/vd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: goto 66
      // 63: ldc_w 0.5
      // 66: freturn
      // try (28 -> 34): 35 a/Pl
      // try (31 -> 45): 46 a/Pl
   }

   public static void W(int[] var0) {
      H = var0;
   }

   public static int[] O() {
      return H;
   }

   static {
      long var11 = a ^ 103960901098716L;
      a();
      b<"Ö">(null, -3774071641968055917L, var11);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[7];
      int var3 = 0;
      String var4 = "\u000e §='©)Õ¤¶ð7ÇÈªt \u008eÎÆÊ\"-òÓàN\u00978G\u001eV&în¸\u0087\u009eZÀ";
      int var5 = "\u000e §='©)Õ¤¶ð7ÇÈªt \u008eÎÆÊ\"-òÓàN\u00978G\u001eV&în¸\u0087\u009eZÀ".length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var14 = var6;
         var10001 = var3++;
         long var17 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var8 = var17;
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
            long var21 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var2 >= var5) {
                     b = var6;
                     c = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "×¸\u0090`\u0086 ±ùÙn{\u0016b\u0004¹~";
                  var5 = "×¸\u0090`\u0086 ±ùÙn{\u0016b\u0004¹~".length();
                  var2 = 0;
            }

            byte var16 = var2;
            var2 += 8;
            var7 = var4.substring(var16, var2).getBytes("ISO-8859-1");
            var14 = var6;
            var10001 = var3++;
            var17 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 23889;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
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
      long var5 = b[var3];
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
      Object[] var9 = (Object[])d.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/vd", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = c.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/vd" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 60;
         case 1 -> 50;
         case 2 -> 24;
         case 3 -> 10;
         case 4 -> 22;
         case 5 -> 47;
         case 6 -> 23;
         case 7 -> 25;
         case 8 -> 62;
         case 9 -> 46;
         case 10 -> 40;
         case 11 -> 44;
         case 12 -> 51;
         case 13 -> 3;
         case 14 -> 0;
         case 15 -> 1;
         case 16 -> 39;
         case 17 -> 30;
         case 18 -> 42;
         case 19 -> 57;
         case 20 -> 35;
         case 21 -> 26;
         case 22 -> 61;
         case 23 -> 36;
         case 24 -> 38;
         case 25 -> 4;
         case 26 -> 53;
         case 27 -> 12;
         case 28 -> 56;
         case 29 -> 55;
         case 30 -> 48;
         case 31 -> 58;
         case 32 -> 59;
         case 33 -> 43;
         case 34 -> 13;
         case 35 -> 63;
         case 36 -> 16;
         case 37 -> 29;
         case 38 -> 5;
         case 39 -> 37;
         case 40 -> 49;
         case 41 -> 11;
         case 42 -> 7;
         case 43 -> 41;
         case 44 -> 17;
         case 45 -> 18;
         case 46 -> 28;
         case 47 -> 9;
         case 48 -> 32;
         case 49 -> 34;
         case 50 -> 31;
         case 51 -> 21;
         case 52 -> 20;
         case 53 -> 2;
         case 54 -> 14;
         case 55 -> 52;
         case 56 -> 54;
         case 57 -> 33;
         case 58 -> 45;
         case 59 -> 8;
         case 60 -> 6;
         case 61 -> 15;
         case 62 -> 19;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "j{\u000f]";
      e[1] = "6|";
      e[2] = ":sc\u0011";
      e[3] = "j?";
      e[4] = void.class;
      f[4] = "java/lang/Void";
      e[5] = "{L<\u0015\n.pC-Zk {H)\u0000";
      e[6] = "<G!;Yl7\n3Q[\u001db\u000fb`^ %Tb>2'a\bm=\u000f`:\b3Q";
      e[7] = "^VdQR\u0003U\u001bv;fr\u0000\u0016fC\u0002\u0018K\u001e&_9HDNy\u000bU\u0002\u0006Cy;";
      e[8] = "3Z\\8{&8\u0017NRWWm\u001a^*+=&\u0012\u001e6\u0010";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, vd.class.getClassLoader());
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
            var12 = b(367607868518139L, 0L);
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
            var23 = b(367607868518139L, 0L);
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
            var23 = b(367607868518139L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'K' && var8 != 245 && var8 != 240 && var8 != 230) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 231) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 214) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'K') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 245) {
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
         throw new RuntimeException("a/vd" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
