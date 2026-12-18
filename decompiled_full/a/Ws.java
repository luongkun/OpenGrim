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
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class Ws {
   private static final Set<Ko> v;
   private static final Set<Ko> z;
   private final i2 K;
   private final i2 n;
   private final i2 F;
   private final i2 X;
   private final boolean o;
   private final CEI M;
   private final CEI H;
   private final @Nullable t p;
   private final @Nullable t R;
   private static final long a = odd.oZ(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map g;
   private static final Object[] h = new Object[45];
   private static final String[] i = new String[45];

   public Ws(i2 param1, i2 param2, i2 param3, i2 param4, boolean param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Ws.a J
      // 003: ldc2_w 50076011407139
      // 006: lxor
      // 007: lstore 6
      // 009: lload 6
      // 00b: dup2
      // 00c: ldc2_w 98431262366361
      // 00f: lxor
      // 010: lstore 8
      // 012: pop2
      // 013: aload 0
      // 014: invokespecial java/lang/Object.<init> ()V
      // 017: aload 0
      // 018: aload 1
      // 019: lload 8
      // 01b: getstatic a/Ws.v Ljava/util/Set;
      // 01e: sipush 8451
      // 021: ldc2_w 8082303311818791772
      // 024: lload 6
      // 026: lxor
      // 027: invokedynamic k (IJ)Ljava/lang/String; bsm=a/Ws.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: bipush 4
      // 02d: anewarray 4
      // 030: dup_x1
      // 031: swap
      // 032: bipush 3
      // 033: swap
      // 034: aastore
      // 035: dup_x1
      // 036: swap
      // 037: bipush 2
      // 038: swap
      // 039: aastore
      // 03a: dup_x2
      // 03b: dup_x2
      // 03c: pop
      // 03d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 040: bipush 1
      // 041: swap
      // 042: aastore
      // 043: dup_x1
      // 044: swap
      // 045: bipush 0
      // 046: swap
      // 047: aastore
      // 048: ldc2_w -6177190232068223650
      // 04b: lload 6
      // 04d: invokedynamic ó (Ljava/lang/Object;JJ)La/i2; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: putfield a/Ws.K La/i2;
      // 055: aload 0
      // 056: aload 2
      // 057: lload 8
      // 059: getstatic a/Ws.v Ljava/util/Set;
      // 05c: sipush 8451
      // 05f: ldc2_w 8082303311818791772
      // 062: lload 6
      // 064: lxor
      // 065: invokedynamic k (IJ)Ljava/lang/String; bsm=a/Ws.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: bipush 4
      // 06b: anewarray 4
      // 06e: dup_x1
      // 06f: swap
      // 070: bipush 3
      // 071: swap
      // 072: aastore
      // 073: dup_x1
      // 074: swap
      // 075: bipush 2
      // 076: swap
      // 077: aastore
      // 078: dup_x2
      // 079: dup_x2
      // 07a: pop
      // 07b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07e: bipush 1
      // 07f: swap
      // 080: aastore
      // 081: dup_x1
      // 082: swap
      // 083: bipush 0
      // 084: swap
      // 085: aastore
      // 086: ldc2_w -6177190232068223650
      // 089: lload 6
      // 08b: invokedynamic ó (Ljava/lang/Object;JJ)La/i2; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: putfield a/Ws.n La/i2;
      // 093: aload 0
      // 094: aload 3
      // 095: lload 8
      // 097: getstatic a/Ws.z Ljava/util/Set;
      // 09a: sipush 22481
      // 09d: ldc2_w 8181708361464507785
      // 0a0: lload 6
      // 0a2: lxor
      // 0a3: invokedynamic k (IJ)Ljava/lang/String; bsm=a/Ws.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: bipush 4
      // 0a9: anewarray 4
      // 0ac: dup_x1
      // 0ad: swap
      // 0ae: bipush 3
      // 0af: swap
      // 0b0: aastore
      // 0b1: dup_x1
      // 0b2: swap
      // 0b3: bipush 2
      // 0b4: swap
      // 0b5: aastore
      // 0b6: dup_x2
      // 0b7: dup_x2
      // 0b8: pop
      // 0b9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bc: bipush 1
      // 0bd: swap
      // 0be: aastore
      // 0bf: dup_x1
      // 0c0: swap
      // 0c1: bipush 0
      // 0c2: swap
      // 0c3: aastore
      // 0c4: ldc2_w -6177190232068223650
      // 0c7: lload 6
      // 0c9: invokedynamic ó (Ljava/lang/Object;JJ)La/i2; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: putfield a/Ws.F La/i2;
      // 0d1: ldc2_w -6176738361430095698
      // 0d4: lload 6
      // 0d6: invokedynamic ó (JJ)Ljava/lang/String; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: aload 0
      // 0dc: aload 4
      // 0de: lload 8
      // 0e0: getstatic a/Ws.z Ljava/util/Set;
      // 0e3: sipush 22481
      // 0e6: ldc2_w 8181708361464507785
      // 0e9: lload 6
      // 0eb: lxor
      // 0ec: invokedynamic k (IJ)Ljava/lang/String; bsm=a/Ws.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: bipush 4
      // 0f2: anewarray 4
      // 0f5: dup_x1
      // 0f6: swap
      // 0f7: bipush 3
      // 0f8: swap
      // 0f9: aastore
      // 0fa: dup_x1
      // 0fb: swap
      // 0fc: bipush 2
      // 0fd: swap
      // 0fe: aastore
      // 0ff: dup_x2
      // 100: dup_x2
      // 101: pop
      // 102: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 105: bipush 1
      // 106: swap
      // 107: aastore
      // 108: dup_x1
      // 109: swap
      // 10a: bipush 0
      // 10b: swap
      // 10c: aastore
      // 10d: ldc2_w -6177190232068223650
      // 110: lload 6
      // 112: invokedynamic ó (Ljava/lang/Object;JJ)La/i2; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: putfield a/Ws.X La/i2;
      // 11a: astore 10
      // 11c: aload 0
      // 11d: iload 5
      // 11f: putfield a/Ws.o Z
      // 122: new a/MQ
      // 125: dup
      // 126: invokespecial a/MQ.<init> ()V
      // 129: astore 11
      // 12b: aload 11
      // 12d: aload 1
      // 12e: bipush 0
      // 12f: ldc2_w -6176965823596488008
      // 132: lload 6
      // 134: invokedynamic Q (Ljava/lang/Object;Ljava/lang/Object;IJJ)J bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: pop2
      // 13a: aload 0
      // 13b: aload 11
      // 13d: ldc2_w -6175888789960154184
      // 140: lload 6
      // 142: invokedynamic ó (Ljava/lang/Object;JJ)La/CEI; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: putfield a/Ws.M La/CEI;
      // 14a: aload 11
      // 14c: aload 2
      // 14d: bipush 0
      // 14e: ldc2_w -6176965823596488008
      // 151: lload 6
      // 153: invokedynamic Q (Ljava/lang/Object;Ljava/lang/Object;IJJ)J bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: pop2
      // 159: aload 0
      // 15a: aload 11
      // 15c: ldc2_w -6175888789960154184
      // 15f: lload 6
      // 161: invokedynamic ó (Ljava/lang/Object;JJ)La/CEI; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: putfield a/Ws.H La/CEI;
      // 169: aload 11
      // 16b: aload 3
      // 16c: bipush 0
      // 16d: ldc2_w -6176965823596488008
      // 170: lload 6
      // 172: invokedynamic Q (Ljava/lang/Object;Ljava/lang/Object;IJJ)J bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: pop2
      // 178: aload 0
      // 179: aload 11
      // 17b: ldc2_w -6177690863109560041
      // 17e: lload 6
      // 180: invokedynamic Q (Ljava/lang/Object;JJ)La/t; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: putfield a/Ws.p La/t;
      // 188: aload 11
      // 18a: aload 4
      // 18c: bipush 0
      // 18d: ldc2_w -6176965823596488008
      // 190: lload 6
      // 192: invokedynamic Q (Ljava/lang/Object;Ljava/lang/Object;IJJ)J bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: pop2
      // 198: aload 0
      // 199: aload 11
      // 19b: ldc2_w -6177690863109560041
      // 19e: lload 6
      // 1a0: invokedynamic Q (Ljava/lang/Object;JJ)La/t; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: putfield a/Ws.R La/t;
      // 1a8: aload 10
      // 1aa: ifnull 1e2
      // 1ad: ldc2_w -6176509629200248574
      // 1b0: lload 6
      // 1b2: invokedynamic ó (JJ)Z bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: ifeq 1d7
      // 1ba: goto 1c8
      // 1bd: ldc2_w -6177119193728733861
      // 1c0: lload 6
      // 1c2: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: athrow
      // 1c8: bipush 0
      // 1c9: goto 1d8
      // 1cc: ldc2_w -6177119193728733861
      // 1cf: lload 6
      // 1d1: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: athrow
      // 1d7: bipush 1
      // 1d8: ldc2_w -6176658519619416092
      // 1db: lload 6
      // 1dd: invokedynamic ó (ZJJ)V bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: return
      // try (171 -> 229): 230 java/lang/IllegalArgumentException
      // try (225 -> 236): 236 java/lang/IllegalArgumentException
   }

   public i2 j() {
      return this.K;
   }

   public i2 K() {
      return this.n;
   }

   public i2 b() {
      return this.F;
   }

   public i2 J() {
      return this.X;
   }

   public boolean Z() {
      return this.o;
   }

   public float O(float var1) {
      float var10000;
      label16: {
         try {
            if (this.o) {
               var10000 = 2.0F * var1 - 1.0F;
               break label16;
            }
         } catch (IllegalArgumentException var3) {
            throw a(var3);
         }

         var10000 = var1;
      }

      float var2 = var10000;
      return Math.clamp(var2, 0.0F, 1.0F);
   }

   public CEI t(boolean var1) {
      try {
         if (var1) {
            return this.M;
         }
      } catch (IllegalArgumentException var2) {
         throw a(var2);
      }

      return this.H;
   }

   public @Nullable t x(boolean var1) {
      try {
         if (var1) {
            return this.p;
         }
      } catch (IllegalArgumentException var2) {
         throw a(var2);
      }

      return this.R;
   }

   @Override
   public boolean equals(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Ws.a J
      // 003: ldc2_w 48806994856638
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -4045691760626227917
      // 00b: lload 2
      // 00c: invokedynamic ó (JJ)Ljava/lang/String; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 1
      // 014: aload 4
      // 016: ifnonnull 03a
      // 019: instanceof a/Ws
      // 01c: ifeq 131
      // 01f: goto 02c
      // 022: ldc2_w -4045508745851748154
      // 025: lload 2
      // 026: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: athrow
      // 02c: aload 1
      // 02d: goto 03a
      // 030: ldc2_w -4045508745851748154
      // 033: lload 2
      // 034: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: athrow
      // 03a: checkcast a/Ws
      // 03d: astore 5
      // 03f: aload 5
      // 041: getfield a/Ws.K La/i2;
      // 044: aload 0
      // 045: getfield a/Ws.K La/i2;
      // 048: aload 4
      // 04a: ifnonnull 07c
      // 04d: ldc2_w -4047194373686654916
      // 050: lload 2
      // 051: invokedynamic Q (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: ifeq 131
      // 059: goto 066
      // 05c: ldc2_w -4045508745851748154
      // 05f: lload 2
      // 060: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: aload 5
      // 068: getfield a/Ws.n La/i2;
      // 06b: aload 0
      // 06c: getfield a/Ws.n La/i2;
      // 06f: goto 07c
      // 072: ldc2_w -4045508745851748154
      // 075: lload 2
      // 076: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: athrow
      // 07c: aload 4
      // 07e: ifnonnull 0b5
      // 081: ldc2_w -4047194373686654916
      // 084: lload 2
      // 085: invokedynamic Q (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: ifeq 131
      // 08d: goto 09a
      // 090: ldc2_w -4045508745851748154
      // 093: lload 2
      // 094: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: athrow
      // 09a: aload 5
      // 09c: getfield a/Ws.F La/i2;
      // 09f: aload 0
      // 0a0: getfield a/Ws.F La/i2;
      // 0a3: aload 4
      // 0a5: ifnonnull 0e9
      // 0a8: goto 0b5
      // 0ab: ldc2_w -4045508745851748154
      // 0ae: lload 2
      // 0af: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: ldc2_w -4047194373686654916
      // 0b8: lload 2
      // 0b9: invokedynamic Q (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: ifeq 131
      // 0c1: aload 5
      // 0c3: aload 4
      // 0c5: ifnonnull 104
      // 0c8: goto 0d5
      // 0cb: ldc2_w -4045508745851748154
      // 0ce: lload 2
      // 0cf: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: getfield a/Ws.X La/i2;
      // 0d8: aload 0
      // 0d9: getfield a/Ws.X La/i2;
      // 0dc: goto 0e9
      // 0df: ldc2_w -4045508745851748154
      // 0e2: lload 2
      // 0e3: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: athrow
      // 0e9: ldc2_w -4047194373686654916
      // 0ec: lload 2
      // 0ed: invokedynamic Q (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: ifeq 131
      // 0f5: aload 5
      // 0f7: goto 104
      // 0fa: ldc2_w -4045508745851748154
      // 0fd: lload 2
      // 0fe: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: athrow
      // 104: getfield a/Ws.o Z
      // 107: aload 4
      // 109: ifnonnull 12e
      // 10c: aload 0
      // 10d: getfield a/Ws.o Z
      // 110: if_icmpne 131
      // 113: goto 120
      // 116: ldc2_w -4045508745851748154
      // 119: lload 2
      // 11a: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: athrow
      // 120: bipush 1
      // 121: goto 12e
      // 124: ldc2_w -4045508745851748154
      // 127: lload 2
      // 128: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: goto 132
      // 131: bipush 0
      // 132: ireturn
      // try (8 -> 13): 14 java/lang/IllegalArgumentException
      // try (11 -> 19): 20 java/lang/IllegalArgumentException
      // try (26 -> 36): 37 java/lang/IllegalArgumentException
      // try (32 -> 45): 46 java/lang/IllegalArgumentException
      // try (50 -> 56): 57 java/lang/IllegalArgumentException
      // try (52 -> 67): 68 java/lang/IllegalArgumentException
      // try (72 -> 79): 80 java/lang/IllegalArgumentException
      // try (76 -> 87): 88 java/lang/IllegalArgumentException
      // try (92 -> 97): 98 java/lang/IllegalArgumentException
      // try (102 -> 108): 109 java/lang/IllegalArgumentException
      // try (105 -> 114): 115 java/lang/IllegalArgumentException
   }

   @Override
   public int hashCode() {
      long var1 = a ^ 138093967337644L;
      String var3 = c<"ó">(-1889117948523641055L, var1);

      try {
         int var10000 = Objects.hash(this.K, this.n, this.F, this.X, this.o);
         if (c<"ó">(-1889276378436854131L, var1)) {
            c<"ó">("hKn03", -1889370938694558799L, var1);
         }

         return var10000;
      } catch (IllegalArgumentException var4) {
         throw c<"ó">(var4, -1888935956026989868L, var1);
      }
   }

   @Override
   public String toString() {
      long var1 = a ^ 78303800278748L;
      String var10000 = c<"Q">(this.K, -5495616216749107452L, var1);
      String var10001 = c<"Q">(this.n, -5495616216749107452L, var1);
      String var10002 = c<"Q">(this.F, -5495616216749107452L, var1);
      String var10003 = c<"Q">(this.X, -5495616216749107452L, var1);
      boolean var3 = this.o;
      String var4 = var10003;
      String var5 = var10002;
      String var6 = var10001;
      String var7 = var10000;
      return a<"k">(8002, 677995662124793063L ^ var1)
         + var7
         + a<"k">(27498, 6235021938800937164L ^ var1)
         + var6
         + a<"k">(4572, 1996454116086559358L ^ var1)
         + var5
         + a<"k">(14022, 7291034669154407783L ^ var1)
         + var4
         + a<"k">(19343, 9203673198730733611L ^ var1)
         + var3
         + "]";
   }

   private static i2 r(Object[] param0) {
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
      // 004: checkcast a/i2
      // 007: astore 4
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast java/util/Set
      // 00f: astore 1
      // 010: dup
      // 011: bipush 1
      // 012: aaload
      // 013: checkcast java/lang/Long
      // 016: invokevirtual java/lang/Long.longValue ()J
      // 019: lstore 2
      // 01a: pop
      // 01b: getstatic a/Ws.a J
      // 01e: lload 2
      // 01f: lxor
      // 020: lstore 2
      // 021: lload 2
      // 022: dup2
      // 023: ldc2_w 136956999217557
      // 026: lxor
      // 027: lstore 5
      // 029: pop2
      // 02a: ldc2_w -4777265638944055462
      // 02d: lload 2
      // 02e: invokedynamic ó (JJ)Ljava/lang/String; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: aload 4
      // 035: aconst_null
      // 036: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 039: checkcast a/i2
      // 03c: ldc2_w -4774512291966016183
      // 03f: lload 2
      // 040: invokedynamic Q (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 04a: astore 8
      // 04c: astore 7
      // 04e: aload 8
      // 050: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 055: ifeq 14e
      // 058: aload 8
      // 05a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 05f: checkcast a/Fr
      // 062: astore 9
      // 064: aload 9
      // 066: lload 2
      // 067: lconst_1
      // 068: lcmp
      // 069: iflt 099
      // 06c: aload 7
      // 06e: ifnonnull 099
      // 071: ldc2_w -4777593433097791027
      // 074: lload 2
      // 075: invokedynamic Q (Ljava/lang/Object;JJ)I bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: ifne 0a5
      // 07d: goto 08a
      // 080: ldc2_w -4777727890925274449
      // 083: lload 2
      // 084: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: aload 9
      // 08c: goto 099
      // 08f: ldc2_w -4777727890925274449
      // 092: lload 2
      // 093: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: ldc2_w -4773934838046850148
      // 09c: lload 2
      // 09d: invokedynamic Q (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: ifnull 0c6
      // 0a5: new java/lang/IllegalArgumentException
      // 0a8: dup
      // 0a9: aconst_null
      // 0aa: aload 4
      // 0ac: ldc2_w -4778139367794927345
      // 0af: lload 2
      // 0b0: invokedynamic Q (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: pop
      // 0b6: pop
      // 0b7: aconst_null
      // 0b8: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0bb: athrow
      // 0bc: ldc2_w -4777727890925274449
      // 0bf: lload 2
      // 0c0: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: aload 1
      // 0c7: aload 9
      // 0c9: ldc2_w -4777253980830476345
      // 0cc: lload 2
      // 0cd: invokedynamic Q (Ljava/lang/Object;JJ)La/Ko; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 0d7: ifne 149
      // 0da: new java/lang/IllegalArgumentException
      // 0dd: dup
      // 0de: aconst_null
      // 0df: lload 5
      // 0e1: aload 1
      // 0e2: bipush 2
      // 0e3: anewarray 4
      // 0e6: dup_x1
      // 0e7: swap
      // 0e8: bipush 1
      // 0e9: swap
      // 0ea: aastore
      // 0eb: dup_x2
      // 0ec: dup_x2
      // 0ed: pop
      // 0ee: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f1: bipush 0
      // 0f2: swap
      // 0f3: aastore
      // 0f4: ldc2_w -4773838585347335957
      // 0f7: lload 2
      // 0f8: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: aload 4
      // 0ff: ldc2_w -4778139367794927345
      // 102: lload 2
      // 103: invokedynamic Q (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: aload 9
      // 10a: ldc2_w -4777253980830476345
      // 10d: lload 2
      // 10e: invokedynamic Q (Ljava/lang/Object;JJ)La/Ko; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: invokevirtual a/Ko.name ()Ljava/lang/String;
      // 116: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 119: sipush 29760
      // 11c: ldc2_w 606121576116212064
      // 11f: lload 2
      // 120: lxor
      // 121: invokedynamic o (IJ)I bsm=a/Ws.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: sipush 139
      // 129: ldc2_w 904052970619807146
      // 12c: lload 2
      // 12d: lxor
      // 12e: invokedynamic o (IJ)I bsm=a/Ws.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: invokevirtual java/lang/String.replace (CC)Ljava/lang/String;
      // 136: pop
      // 137: pop
      // 138: pop
      // 139: pop
      // 13a: aconst_null
      // 13b: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 13e: athrow
      // 13f: ldc2_w -4777727890925274449
      // 142: lload 2
      // 143: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ws.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: athrow
      // 149: aload 7
      // 14b: ifnull 04e
      // 14e: aload 4
      // 150: lload 2
      // 151: lconst_0
      // 152: lcmp
      // 153: iflt 05f
      // 156: areturn
      // try (48 -> 59): 60 java/lang/IllegalArgumentException
      // try (55 -> 65): 66 java/lang/IllegalArgumentException
      // try (70 -> 86): 86 java/lang/IllegalArgumentException
      // try (90 -> 147): 147 java/lang/IllegalArgumentException
   }

   private static String C(Object[] var0) {
      Set var3 = (Set)var0[1];
      long var1 = (Long)var0[0];
      var1 = a ^ var1;

      try {
         if (var3 == v) {
            return a<"k">(11797, 6172692212819771209L ^ var1);
         }
      } catch (IllegalArgumentException var4) {
         throw c<"ó">(var4, -9130393106629720489L, var1);
      }

      return a<"k">(30607, 5451594671298045663L ^ var1);
   }

   static {
      long var20 = a ^ 55674999137189L;
      a();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[9];
      int var16 = 0;
      String var15 = "÷t(Ýª1ôNºv\u0086ªc\u0014»A{N~N{ay\u008d¸G¼KÄÆsB+\u0003\u009dWp\u0007F:é\u009aÕ\u0097\u0086Ú¨ÂX¤Ý=í²Ö§\u0089\u009bê\u0007³j\u0095d\u0010ä'Ub\u0097Þ!\u0017ÉËçÕ\u0098©ù\u000e(Í\u0011Ú\\_Ú^\u0089Î\bÉR$\u001c\u0093\u0015ge&«)6Å+Õ\u000b\u001cþ4be\u008b«cq!ÎÈÈ8\u0018\u0090kÙbÊÇ\u001fü±O©T/\u0017Ä\u0093\u0005x|\u0091vZúwHº3\u0004\u0018\u008c°\u000brOozÚæì@Vg\u0081Ö\u0016¥b?±\u0000\u009fí¿¢lF>ÎZVïÀ&Á\u0003w\u0002:âg\u008d\u0010tO\u0005Ô~Ñ\u0014D\u0080\u0013\u008c\u0014\u001a¬·¹7Ç{'\u000e\u009ag\u000e¢ \u0091é\u0018\u0095¸\u0099ã%ö\u009bÜÉ\u0019M7^\u000f-è20\u0011+Ó,pI\u000eX!Ì¯ jkØJ.\u00163bYÐN¢\r\rCÚ·q\u0011yý\u001bÒr\u0015\u0012A\u00839rËd";
      int var17 = "÷t(Ýª1ôNºv\u0086ªc\u0014»A{N~N{ay\u008d¸G¼KÄÆsB+\u0003\u009dWp\u0007F:é\u009aÕ\u0097\u0086Ú¨ÂX¤Ý=í²Ö§\u0089\u009bê\u0007³j\u0095d\u0010ä'Ub\u0097Þ!\u0017ÉËçÕ\u0098©ù\u000e(Í\u0011Ú\\_Ú^\u0089Î\bÉR$\u001c\u0093\u0015ge&«)6Å+Õ\u000b\u001cþ4be\u008b«cq!ÎÈÈ8\u0018\u0090kÙbÊÇ\u001fü±O©T/\u0017Ä\u0093\u0005x|\u0091vZúwHº3\u0004\u0018\u008c°\u000brOozÚæì@Vg\u0081Ö\u0016¥b?±\u0000\u009fí¿¢lF>ÎZVïÀ&Á\u0003w\u0002:âg\u008d\u0010tO\u0005Ô~Ñ\u0014D\u0080\u0013\u008c\u0014\u001a¬·¹7Ç{'\u000e\u009ag\u000e¢ \u0091é\u0018\u0095¸\u0099ã%ö\u009bÜÉ\u0019M7^\u000f-è20\u0011+Ó,pI\u000eX!Ì¯ jkØJ.\u00163bYÐN¢\r\rCÚ·q\u0011yý\u001bÒr\u0015\u0012A\u00839rËd"
         .length();
      char var14 = '@';
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var15.substring(++var23, var23 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var33;
                  if ((var23 += var14) >= var17) {
                     b = var18;
                     c = new ConcurrentHashMap();
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = ".ÌqLô%/øÐ\u0005SØ¾N\u0080}";
                     int var5 = ".ÌqLô%/øÐ\u0005SØ¾N\u0080}".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
                        long var8 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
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
                        long var10004 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     e = var6;
                     f = new ConcurrentHashMap();
                     v = Set.of(
                        c<"p">(7984726720941481053L, var20),
                        c<"p">(7984147907317483487L, var20),
                        c<"p">(7980543490762859815L, var20),
                        c<"p">(7984634368629296335L, var20),
                        c<"p">(7981277524724409289L, var20),
                        c<"p">(7980773835412489751L, var20),
                        c<"p">(7981125235059558330L, var20)
                     );
                     z = Set.of(c<"p">(7984777914801120019L, var20), c<"p">(7984057419728637128L, var20), c<"p">(7980945835956232608L, var20));
                     return;
                  }

                  var14 = var15.charAt(var23);
                  break;
               default:
                  var18[var16++] = var33;
                  if ((var23 += var14) < var17) {
                     var14 = var15.charAt(var23);
                     continue label45;
                  }

                  var15 = "Ä\u0015b%4ø\u0001Ê5è\u0084t¼MÕnèQ`àc\u001a.³)g\u008fè\u0017tL\u000bç_ºÛB\u0082DÇ\r¥\u001fvøæ\u0003ÿQ\u0002|«ó\u0099ní\u00ad\u0018\u008cÈ\u0017¸ä)\u0087OS7\t.§AhJD¼z\u001eß\\ýéê\u0099·S~ôa\u008b\u0003mÝ\u00ad[Ë!ªN%K/vf$Æm5¬\"\u000e\"\u0000CrÂðÂ\u008f\u0013p\"j³p\u0094²\"\u001f÷\u001aB¦G\u0011ÕÊ¦\n\u008aWnÔ/úçð*\u009b\u0002gâ\u0086\u008c³\u000b\u00892ð\bå\u009eN\u0010µ\u0082\u0086üD³\u008b\u009b\u0005\u001eÑ\u0097À";
                  var17 = "Ä\u0015b%4ø\u0001Ê5è\u0084t¼MÕnèQ`àc\u001a.³)g\u008fè\u0017tL\u000bç_ºÛB\u0082DÇ\r¥\u001fvøæ\u0003ÿQ\u0002|«ó\u0099ní\u00ad\u0018\u008cÈ\u0017¸ä)\u0087OS7\t.§AhJD¼z\u001eß\\ýéê\u0099·S~ôa\u008b\u0003mÝ\u00ad[Ë!ªN%K/vf$Æm5¬\"\u000e\"\u0000CrÂðÂ\u008f\u0013p\"j³p\u0094²\"\u001f÷\u001aB¦G\u0011ÕÊ¦\n\u008aWnÔ/úçð*\u009b\u0002gâ\u0086\u008c³\u000b\u00892ð\bå\u009eN\u0010µ\u0082\u0086üD³\u008b\u009b\u0005\u001eÑ\u0097À"
                     .length();
                  var14 = 'H';
                  var23 = -1;
            }

            var24 = var15.substring(++var23, var23 + var14);
            var10001 = 0;
         }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 4118;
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
         throw new RuntimeException("a/Ws", var11);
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
         throw new RuntimeException("a/Ws" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6298;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = f.get(var14);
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
      long var5 = e[var3];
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
         throw new RuntimeException("a/Ws", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = f.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/Ws" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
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
         case 0 -> 45;
         case 1 -> 44;
         case 2 -> 51;
         case 3 -> 57;
         case 4 -> 28;
         case 5 -> 22;
         case 6 -> 14;
         case 7 -> 13;
         case 8 -> 16;
         case 9 -> 8;
         case 10 -> 53;
         case 11 -> 9;
         case 12 -> 47;
         case 13 -> 30;
         case 14 -> 3;
         case 15 -> 6;
         case 16 -> 15;
         case 17 -> 32;
         case 18 -> 26;
         case 19 -> 20;
         case 20 -> 62;
         case 21 -> 18;
         case 22 -> 50;
         case 23 -> 24;
         case 24 -> 33;
         case 25 -> 42;
         case 26 -> 56;
         case 27 -> 5;
         case 28 -> 17;
         case 29 -> 37;
         case 30 -> 52;
         case 31 -> 34;
         case 32 -> 27;
         case 33 -> 19;
         case 34 -> 60;
         case 35 -> 49;
         case 36 -> 48;
         case 37 -> 41;
         case 38 -> 7;
         case 39 -> 0;
         case 40 -> 35;
         case 41 -> 1;
         case 42 -> 31;
         case 43 -> 21;
         case 44 -> 12;
         case 45 -> 43;
         case 46 -> 63;
         case 47 -> 36;
         case 48 -> 38;
         case 49 -> 46;
         case 50 -> 55;
         case 51 -> 25;
         case 52 -> 40;
         case 53 -> 11;
         case 54 -> 10;
         case 55 -> 61;
         case 56 -> 39;
         case 57 -> 54;
         case 58 -> 59;
         case 59 -> 2;
         case 60 -> 58;
         case 61 -> 4;
         case 62 -> 23;
         default -> 29;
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

   private static void a() {
      h[0] = "\u0019C|;";
      h[1] = "w\u00046YE8|\u000b'\u0016\"8q\u0000'Y\u0007\u0015o\u00025U\u000e:i 8[\u000e$i\f/V";
      h[2] = "s''/";
      h[3] = "{\u0016h\u001c@yp\u0019yS!w{\u0012}\t";
      h[4] = boolean.class;
      i[4] = "java/lang/Boolean";
      h[5] = "01\rD";
      h[6] = "Kp(\u0019!(@\u007f9V\\0Sx0\u001f";
      h[7] = "\r_`*";
      h[8] = "RgrheA'Gygt\u000eFIrlpT2";
      h[9] = "z\u00107z";
      h[10] = int.class;
      i[10] = "java/lang/Integer";
      h[11] = "w`9s#kih#<Awnu";
      h[12] = "zSX|V|\u000fsSsG3n}XxCi\u001a";
      h[13] = "\u0019\\4*o";
      h[14] = "~\u001bc\u007f";
      h[15] = "\u000fW/W";
      h[16] = void.class;
      i[16] = "java/lang/Void";
      h[17] = long.class;
      i[17] = "java/lang/Long";
      h[18] = "\"$q";
      h[19] = "y 9t\r:'\u007f1lr%Hr1aN4(v9j\bUy 9t\r:'\u007f1lr";
      h[20] = "\u0011/\u001e3\u0018\u000eRpG\u007f&\u0002,#\u0016{W\\@`I\"\u001b";
      h[21] = "j~PZ\u0007\u0012)!\t\u00169\u0006WrX\u0012H@;1\u0007K\u0004";
      h[22] = "\u0005L-t='\u0011\u0000|\u0004\tYZ\u001fw<-b\u0005\u0013vcBeT\u001c~o&&S\u0017u\u0004";
      h[23] = "\f:z\u0002(\u001e]}-\u0007N\u001a~B}F#\u0011Y&>A(\u001a2";
      h[24] = "O\u001f\u0014({\nI\rN+\u0016\r&F\u00038v\u0017^L\u0003o{uL\u0005K%d\u0005T\u0010\u000b+\u0016";
      h[25] = "H4Hw\f-\u00134Bqv+\b$Oh\rFKbG0\u0010:\r=Lrv|\u00005Fn\u000ev\u0000bK\f";
      h[26] = "d-\n\bRzb?P\u000b?e\rt\u001d\u0018_gu~\u001dOR\u0005";
      h[27] = "o\fz\u0003&':\u001a7C\\\"TVy^5+0\u0015~U>@>\u0013~B.0&\u0006>L\\";
      h[28] = "p5s\u000f\u0000\u001d3j*C>\u001eM9{GOO!z$\u001e\u0003";
      h[29] = "\u001b5hjv\u0014Xj1&H\u001c&9`\"9FJz?{u";
      h[30] = "\u0015\u0001J\f,>V^\u0013@\u00120(\rBDclDN\u001d\u001d/";
      h[31] = "!\u0013\u0018g\u0005Zz\u0013\u0012a\u007fx\u0018A\u0011a\u0002Iq\u0006\tvG1";
      h[32] = "|8K\u001f2qht\u001ao7\u000f#k\u0011W\"4|g\u0010\bM6~k\n\u0015&m~a\fo";
      h[33] = "Tyw\r~f@5&}h\u0018Iu#\u001d\u007feE <}s)U$3\u0000\u007f|JD";
      h[34] = "\"?f3Q[a`?\u007foh\u001f3n{\u001e\tsp1\"R";
      h[35] = "j|h\u001fO>;;?\u001a)\u0002\u000b\u0004l^M*,v3\u001b\u0019)T";
      h[36] = "|\u0013<^:\u0000x\u001b7\u0018[\u001c\u0015F?\f \u001a~\u001d?\u0006&`*D6\u0010#\u0012u\u0001b\u0013[\u000b%\u0011*\u0013:\u001d%\u00100b";
      h[37] = "c;\u007f:\u0006Z d&v8h^7wrI\b2t(+\u0005";
      h[38] = "A1LA^7\u0010v\u001bD8\u001b\rIJ\n\u0001 A%\tUXl\u007f";
      h[39] = "#?\u0013x|Fv)^8\u0006a\u0018e\u0010%oJ|&\u0017.d!";
      h[40] = "x\u001e\u0017\u0007DX;ANKzdE\u0012\u001fO\u000b\n)Q@\u0016G";
      h[41] = "xi|g\b\\|aw!i{\u0011i*=\u000e\u0000{>h5\u0016<";
      h[42] = "t(?\u0001\u0019+7wfM' \f\u0019;A\u001e6wux\u001eGz";
      h[43] = "Tn\u00024LI\u000fn\b26xm?R\"_I\t|U)T\"";
      h[44] = "#C\u0007\u0005J\u0007`\u001c^It\u001b\u001eO\u000fM\u0005Ur\fP\u0014I";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, Ws.class.getClassLoader());
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            h[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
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
            var12 = b(213003945953851L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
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
            h[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(213003945953851L, 0L);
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
            var23 = b(213003945953851L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 228 && var8 != 'c' && var8 != 'p' && var8 != 'h') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Q') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 243) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 228) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'c') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'p') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Ws" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
