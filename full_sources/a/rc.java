package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class rc {
   private static iq[] O;
   private static iq[] Z;
   private static long a;
   private static Object[] b;
   private static String[] c;

   static @Nullable wX c(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast a/wX
      // 007: astore 4
      // 009: dup
      // 00a: bipush 4
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast a/bf
      // 019: astore 1
      // 01a: dup
      // 01b: bipush 3
      // 01c: aaload
      // 01d: checkcast a/i9
      // 020: astore 8
      // 022: dup
      // 023: bipush 1
      // 024: aaload
      // 025: checkcast a/tt
      // 028: astore 6
      // 02a: dup
      // 02b: bipush 6
      // 02d: aaload
      // 02e: checkcast java/lang/Boolean
      // 031: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 034: istore 5
      // 036: pop
      // 037: getstatic a/rc.a J
      // 03a: lload 2
      // 03b: lxor
      // 03c: lstore 2
      // 03d: lload 2
      // 03e: dup2
      // 03f: ldc2_w 80837986270665
      // 042: lxor
      // 043: lstore 9
      // 045: dup2
      // 046: ldc2_w 113550158703684
      // 049: lxor
      // 04a: dup2
      // 04b: bipush 32
      // 04d: lushr
      // 04e: l2i
      // 04f: istore 11
      // 051: dup2
      // 052: bipush 32
      // 054: lshl
      // 055: bipush 48
      // 057: lushr
      // 058: l2i
      // 059: istore 12
      // 05b: dup2
      // 05c: bipush 48
      // 05e: lshl
      // 05f: bipush 48
      // 061: lushr
      // 062: l2i
      // 063: istore 13
      // 065: pop2
      // 066: dup2
      // 067: ldc2_w 133481103398021
      // 06a: lxor
      // 06b: lstore 14
      // 06d: dup2
      // 06e: ldc2_w 114464072648695
      // 071: lxor
      // 072: lstore 16
      // 074: dup2
      // 075: ldc2_w 114159942436049
      // 078: lxor
      // 079: lstore 18
      // 07b: pop2
      // 07c: ldc2_w 5769453928383616386
      // 07f: lload 2
      // 080: invokedynamic L (JJ)[Ljava/lang/String; bsm=a/rc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: astore 20
      // 087: aload 1
      // 088: aload 4
      // 08a: lload 9
      // 08c: aload 8
      // 08e: bipush 4
      // 08f: anewarray 4
      // 092: dup_x1
      // 093: swap
      // 094: bipush 3
      // 095: swap
      // 096: aastore
      // 097: dup_x2
      // 098: dup_x2
      // 099: pop
      // 09a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09d: bipush 2
      // 09e: swap
      // 09f: aastore
      // 0a0: dup_x1
      // 0a1: swap
      // 0a2: bipush 1
      // 0a3: swap
      // 0a4: aastore
      // 0a5: dup_x1
      // 0a6: swap
      // 0a7: bipush 0
      // 0a8: swap
      // 0a9: aastore
      // 0aa: invokestatic a/rc.K ([Ljava/lang/Object;)Z
      // 0ad: ifeq 0c0
      // 0b0: getstatic a/rc.Z [La/iq;
      // 0b3: goto 0c3
      // 0b6: ldc2_w 5772606714695536903
      // 0b9: lload 2
      // 0ba: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/rc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: athrow
      // 0c0: getstatic a/rc.O [La/iq;
      // 0c3: astore 21
      // 0c5: aload 21
      // 0c7: arraylength
      // 0c8: istore 22
      // 0ca: bipush 0
      // 0cb: istore 23
      // 0cd: iload 23
      // 0cf: iload 22
      // 0d1: if_icmpge 282
      // 0d4: aload 21
      // 0d6: iload 23
      // 0d8: aaload
      // 0d9: astore 24
      // 0db: aload 20
      // 0dd: aload 4
      // 0df: aload 24
      // 0e1: ldc2_w 5769252752906461793
      // 0e4: lload 2
      // 0e5: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)La/wX; bsm=a/rc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: astore 25
      // 0ec: lconst_0
      // 0ed: lload 2
      // 0ee: lcmp
      // 0ef: ifge 27f
      // 0f2: ifnonnull 27d
      // 0f5: aload 8
      // 0f7: aload 24
      // 0f9: lload 16
      // 0fb: bipush 3
      // 0fc: anewarray 4
      // 0ff: dup_x2
      // 100: dup_x2
      // 101: pop
      // 102: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 105: bipush 2
      // 106: swap
      // 107: aastore
      // 108: dup_x1
      // 109: swap
      // 10a: bipush 1
      // 10b: swap
      // 10c: aastore
      // 10d: dup_x1
      // 10e: swap
      // 10f: bipush 0
      // 110: swap
      // 111: aastore
      // 112: invokestatic a/rc.o ([Ljava/lang/Object;)Z
      // 115: ifne 27a
      // 118: goto 125
      // 11b: ldc2_w 5772606714695536903
      // 11e: lload 2
      // 11f: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/rc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: athrow
      // 125: aload 6
      // 127: aload 25
      // 129: ldc2_w 5769532199347173329
      // 12c: lload 2
      // 12d: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i9; bsm=a/rc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: ifnonnull 27a
      // 135: goto 142
      // 138: ldc2_w 5772606714695536903
      // 13b: lload 2
      // 13c: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/rc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: athrow
      // 142: aload 0
      // 143: bipush 5
      // 144: aaload
      // 145: checkcast java/util/function/Predicate
      // 148: aload 25
      // 14a: invokeinterface java/util/function/Predicate.test (Ljava/lang/Object;)Z 2
      // 14f: aload 20
      // 151: ifnonnull 1b5
      // 154: goto 161
      // 157: ldc2_w 5772606714695536903
      // 15a: lload 2
      // 15b: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/rc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: athrow
      // 161: ifne 27a
      // 164: goto 171
      // 167: ldc2_w 5772606714695536903
      // 16a: lload 2
      // 16b: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/rc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: athrow
      // 171: aload 1
      // 172: lconst_1
      // 173: lload 2
      // 174: lcmp
      // 175: ifgt 1b9
      // 178: aload 20
      // 17a: ifnonnull 1b9
      // 17d: goto 18a
      // 180: ldc2_w 5772606714695536903
      // 183: lload 2
      // 184: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/rc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: athrow
      // 18a: aload 25
      // 18c: lload 18
      // 18e: bipush 3
      // 18f: anewarray 4
      // 192: dup_x2
      // 193: dup_x2
      // 194: pop
      // 195: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 198: bipush 2
      // 199: swap
      // 19a: aastore
      // 19b: dup_x1
      // 19c: swap
      // 19d: bipush 1
      // 19e: swap
      // 19f: aastore
      // 1a0: dup_x1
      // 1a1: swap
      // 1a2: bipush 0
      // 1a3: swap
      // 1a4: aastore
      // 1a5: invokestatic a/rc.A ([Ljava/lang/Object;)Z
      // 1a8: goto 1b5
      // 1ab: ldc2_w 5772606714695536903
      // 1ae: lload 2
      // 1af: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/rc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: athrow
      // 1b5: ifeq 27a
      // 1b8: aload 1
      // 1b9: aload 6
      // 1bb: aload 25
      // 1bd: lload 14
      // 1bf: bipush 4
      // 1c0: anewarray 4
      // 1c3: dup_x2
      // 1c4: dup_x2
      // 1c5: pop
      // 1c6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c9: bipush 3
      // 1ca: swap
      // 1cb: aastore
      // 1cc: dup_x1
      // 1cd: swap
      // 1ce: bipush 2
      // 1cf: swap
      // 1d0: aastore
      // 1d1: dup_x1
      // 1d2: swap
      // 1d3: bipush 1
      // 1d4: swap
      // 1d5: aastore
      // 1d6: dup_x1
      // 1d7: swap
      // 1d8: bipush 0
      // 1d9: swap
      // 1da: aastore
      // 1db: invokestatic a/rc.j ([Ljava/lang/Object;)Z
      // 1de: lconst_1
      // 1df: lload 2
      // 1e0: lcmp
      // 1e1: ifge 1fb
      // 1e4: aload 20
      // 1e6: ifnonnull 1fb
      // 1e9: ifne 27a
      // 1ec: goto 1f9
      // 1ef: ldc2_w 5772606714695536903
      // 1f2: lload 2
      // 1f3: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/rc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: athrow
      // 1f9: iload 5
      // 1fb: aload 20
      // 1fd: ifnonnull 258
      // 200: ifeq 26d
      // 203: goto 210
      // 206: ldc2_w 5772606714695536903
      // 209: lload 2
      // 20a: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/rc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20f: athrow
      // 210: aload 1
      // 211: iload 11
      // 213: iload 12
      // 215: i2c
      // 216: aload 25
      // 218: iload 13
      // 21a: aload 4
      // 21c: bipush 6
      // 21e: anewarray 4
      // 221: dup_x1
      // 222: swap
      // 223: bipush 5
      // 224: swap
      // 225: aastore
      // 226: dup_x1
      // 227: swap
      // 228: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 22b: bipush 4
      // 22c: swap
      // 22d: aastore
      // 22e: dup_x1
      // 22f: swap
      // 230: bipush 3
      // 231: swap
      // 232: aastore
      // 233: dup_x1
      // 234: swap
      // 235: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 238: bipush 2
      // 239: swap
      // 23a: aastore
      // 23b: dup_x1
      // 23c: swap
      // 23d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 240: bipush 1
      // 241: swap
      // 242: aastore
      // 243: dup_x1
      // 244: swap
      // 245: bipush 0
      // 246: swap
      // 247: aastore
      // 248: invokestatic a/rc.C ([Ljava/lang/Object;)Z
      // 24b: goto 258
      // 24e: ldc2_w 5772606714695536903
      // 251: lload 2
      // 252: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/rc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 257: athrow
      // 258: ifne 26d
      // 25b: aload 20
      // 25d: ifnull 27a
      // 260: goto 26d
      // 263: ldc2_w 5772606714695536903
      // 266: lload 2
      // 267: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/rc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26c: athrow
      // 26d: aload 25
      // 26f: areturn
      // 270: ldc2_w 5772606714695536903
      // 273: lload 2
      // 274: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/rc.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: athrow
      // 27a: iinc 23 1
      // 27d: aload 20
      // 27f: ifnull 0cd
      // 282: aconst_null
      // 283: areturn
      // try (83 -> 115): 115 a/Pl
      // try (144 -> 169): 170 a/Pl
      // try (145 -> 180): 181 a/Pl
      // try (174 -> 193): 194 a/Pl
      // try (185 -> 199): 200 a/Pl
      // try (198 -> 211): 212 a/Pl
      // try (204 -> 238): 239 a/Pl
      // try (245 -> 280): 281 a/Pl
      // try (286 -> 289): 290 a/Pl
      // try (288 -> 337): 338 a/Pl
      // try (342 -> 345): 346 a/Pl
      // try (343 -> 352): 352 a/Pl
   }

   private static native boolean K(Object[] var0);

   static native boolean t(Object[] var0);

   private static native boolean j(Object[] var0);

   private static native boolean o(Object[] var0);

   private static native boolean A(Object[] var0);

   private static native boolean C(Object[] var0);

   static {
      Loader.initClass(rc.class);
      _b6f547cf69979c3ad1151a77e2115f50();
   }

   private static native Pl a(Pl var0);

   private static native int a(long var0, long var2);

   private static native void a();

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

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
            var12 = b(787164625979533L, 0L);
         }
      }
   }

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _b6f547cf69979c3ad1151a77e2115f50();
}
