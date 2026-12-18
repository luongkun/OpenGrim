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
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class iV {
   private VR[] c;
   private int K;
   private static final long a = odd.IY(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[12];
   private static final String[] g = new String[12];

   public iV() {
      long var1 = a ^ 120145882749564L;
      super();
      this.c = new VR[a<"b">(27474, 5088186769070770323L ^ var1)];
   }

   boolean J(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      boolean var4 = b<"ª">(7309762993957030869L, var2);

      try {
         if (var4) {
            return (boolean)this.K;
         }

         if (this.K == 0) {
            return true;
         }
      } catch (Pl var5) {
         throw b<"ª">(var5, 7309886567247048754L, var2);
      }

      return false;
   }

   void U(Object[] param1) {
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
      // 004: checkcast a/VR
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic a/iV.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: ldc2_w 2309977531649733849
      // 01d: lload 2
      // 01e: invokedynamic ª (JJ)Z bsm=a/iV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: istore 5
      // 025: aload 0
      // 026: iload 5
      // 028: ifeq 065
      // 02b: getfield a/iV.K I
      // 02e: aload 0
      // 02f: getfield a/iV.c [La/VR;
      // 032: arraylength
      // 033: if_icmpne 064
      // 036: goto 043
      // 039: ldc2_w 2310065014840210765
      // 03c: lload 2
      // 03d: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/iV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: athrow
      // 043: aload 0
      // 044: aload 0
      // 045: getfield a/iV.c [La/VR;
      // 048: bipush 2
      // 049: aload 0
      // 04a: getfield a/iV.K I
      // 04d: imul
      // 04e: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
      // 051: checkcast [La/VR;
      // 054: putfield a/iV.c [La/VR;
      // 057: goto 064
      // 05a: ldc2_w 2310065014840210765
      // 05d: lload 2
      // 05e: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/iV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: athrow
      // 064: aload 0
      // 065: dup
      // 066: getfield a/iV.K I
      // 069: dup_x1
      // 06a: bipush 1
      // 06b: iadd
      // 06c: putfield a/iV.K I
      // 06f: istore 6
      // 071: iload 6
      // 073: ifle 0fe
      // 076: iload 6
      // 078: bipush 1
      // 079: isub
      // 07a: bipush 1
      // 07b: iushr
      // 07c: istore 7
      // 07e: iload 5
      // 080: lconst_0
      // 081: lload 2
      // 082: lcmp
      // 083: ifgt 0fb
      // 086: ifeq 0f9
      // 089: iload 5
      // 08b: ifeq 10d
      // 08e: goto 09b
      // 091: ldc2_w 2310065014840210765
      // 094: lload 2
      // 095: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/iV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: athrow
      // 09b: aload 0
      // 09c: getfield a/iV.c [La/VR;
      // 09f: iload 7
      // 0a1: lload 2
      // 0a2: lconst_0
      // 0a3: lcmp
      // 0a4: iflt 0ed
      // 0a7: aaload
      // 0a8: bipush 0
      // 0a9: anewarray 4
      // 0ac: ldc2_w 2309817833091302656
      // 0af: lload 2
      // 0b0: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/iV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: aload 4
      // 0b7: bipush 0
      // 0b8: anewarray 4
      // 0bb: ldc2_w 2309817833091302656
      // 0be: lload 2
      // 0bf: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/iV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: lcmp
      // 0c5: ifgt 0e7
      // 0c8: goto 0d5
      // 0cb: ldc2_w 2310065014840210765
      // 0ce: lload 2
      // 0cf: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/iV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: iload 5
      // 0d7: ifne 0fe
      // 0da: goto 0e7
      // 0dd: ldc2_w 2310065014840210765
      // 0e0: lload 2
      // 0e1: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/iV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: athrow
      // 0e7: aload 0
      // 0e8: getfield a/iV.c [La/VR;
      // 0eb: iload 6
      // 0ed: aload 0
      // 0ee: getfield a/iV.c [La/VR;
      // 0f1: iload 7
      // 0f3: aaload
      // 0f4: aastore
      // 0f5: iload 7
      // 0f7: istore 6
      // 0f9: iload 5
      // 0fb: ifne 071
      // 0fe: lload 2
      // 0ff: lconst_0
      // 100: lcmp
      // 101: iflt 10d
      // 104: aload 0
      // 105: getfield a/iV.c [La/VR;
      // 108: iload 6
      // 10a: aload 4
      // 10c: aastore
      // 10d: return
      // try (21 -> 29): 30 a/Pl
      // try (24 -> 44): 45 a/Pl
      // try (65 -> 73): 74 a/Pl
      // try (71 -> 99): 100 a/Pl
      // try (78 -> 106): 107 a/Pl
   }

   VR A(Object[] param1) {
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
      // 00c: getstatic a/iV.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: aload 0
      // 013: getfield a/iV.c [La/VR;
      // 016: bipush 0
      // 017: aaload
      // 018: astore 5
      // 01a: ldc2_w 2883438503078758048
      // 01d: lload 2
      // 01e: invokedynamic ª (JJ)Z bsm=a/iV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: aload 0
      // 024: getfield a/iV.c [La/VR;
      // 027: aload 0
      // 028: dup
      // 029: getfield a/iV.K I
      // 02c: bipush 1
      // 02d: isub
      // 02e: dup_x1
      // 02f: putfield a/iV.K I
      // 032: aaload
      // 033: astore 6
      // 035: istore 4
      // 037: aload 0
      // 038: getfield a/iV.c [La/VR;
      // 03b: aload 0
      // 03c: getfield a/iV.K I
      // 03f: aconst_null
      // 040: aastore
      // 041: aload 0
      // 042: getfield a/iV.K I
      // 045: iload 4
      // 047: ifne 05b
      // 04a: ifle 19c
      // 04d: goto 05a
      // 050: ldc2_w 2883598600498298183
      // 053: lload 2
      // 054: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/iV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: bipush 0
      // 05b: istore 7
      // 05d: bipush 2
      // 05e: iload 7
      // 060: imul
      // 061: bipush 1
      // 062: iadd
      // 063: istore 8
      // 065: iload 8
      // 067: aload 0
      // 068: getfield a/iV.K I
      // 06b: if_icmplt 08b
      // 06e: iload 4
      // 070: lload 2
      // 071: lconst_1
      // 072: lcmp
      // 073: ifle 07b
      // 076: ifne 11e
      // 079: iload 4
      // 07b: ifeq 18d
      // 07e: goto 08b
      // 081: ldc2_w 2883598600498298183
      // 084: lload 2
      // 085: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/iV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: iload 8
      // 08d: lconst_1
      // 08e: lload 2
      // 08f: lcmp
      // 090: ifge 142
      // 093: iload 4
      // 095: ifne 142
      // 098: goto 0a5
      // 09b: ldc2_w 2883598600498298183
      // 09e: lload 2
      // 09f: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/iV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: athrow
      // 0a5: bipush 1
      // 0a6: iadd
      // 0a7: aload 0
      // 0a8: getfield a/iV.K I
      // 0ab: if_icmpge 11e
      // 0ae: goto 0bb
      // 0b1: ldc2_w 2883598600498298183
      // 0b4: lload 2
      // 0b5: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/iV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: athrow
      // 0bb: aload 0
      // 0bc: getfield a/iV.c [La/VR;
      // 0bf: iload 8
      // 0c1: bipush 1
      // 0c2: iadd
      // 0c3: aaload
      // 0c4: bipush 0
      // 0c5: anewarray 4
      // 0c8: ldc2_w 2883563074740882698
      // 0cb: lload 2
      // 0cc: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/iV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: aload 0
      // 0d2: getfield a/iV.c [La/VR;
      // 0d5: iload 4
      // 0d7: lconst_0
      // 0d8: lload 2
      // 0d9: lcmp
      // 0da: ifge 133
      // 0dd: ifne 131
      // 0e0: goto 0ed
      // 0e3: ldc2_w 2883598600498298183
      // 0e6: lload 2
      // 0e7: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/iV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: athrow
      // 0ed: iload 8
      // 0ef: aaload
      // 0f0: bipush 0
      // 0f1: anewarray 4
      // 0f4: ldc2_w 2883563074740882698
      // 0f7: lload 2
      // 0f8: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/iV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: lcmp
      // 0fe: ifge 11e
      // 101: goto 10e
      // 104: ldc2_w 2883598600498298183
      // 107: lload 2
      // 108: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/iV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: athrow
      // 10e: iinc 8 1
      // 111: goto 11e
      // 114: ldc2_w 2883598600498298183
      // 117: lload 2
      // 118: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/iV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: athrow
      // 11e: aload 6
      // 120: bipush 0
      // 121: anewarray 4
      // 124: ldc2_w 2883563074740882698
      // 127: lload 2
      // 128: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/iV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: aload 0
      // 12e: getfield a/iV.c [La/VR;
      // 131: iload 8
      // 133: aaload
      // 134: bipush 0
      // 135: anewarray 4
      // 138: ldc2_w 2883563074740882698
      // 13b: lload 2
      // 13c: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/iV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: lcmp
      // 142: iload 4
      // 144: ifne 186
      // 147: ifgt 169
      // 14a: goto 157
      // 14d: ldc2_w 2883598600498298183
      // 150: lload 2
      // 151: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/iV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: athrow
      // 157: iload 4
      // 159: ifeq 18d
      // 15c: goto 169
      // 15f: ldc2_w 2883598600498298183
      // 162: lload 2
      // 163: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/iV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: athrow
      // 169: aload 0
      // 16a: getfield a/iV.c [La/VR;
      // 16d: iload 7
      // 16f: aload 0
      // 170: getfield a/iV.c [La/VR;
      // 173: iload 8
      // 175: aaload
      // 176: aastore
      // 177: iload 8
      // 179: goto 186
      // 17c: ldc2_w 2883598600498298183
      // 17f: lload 2
      // 180: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/iV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: athrow
      // 186: istore 7
      // 188: iload 4
      // 18a: ifeq 05d
      // 18d: aload 0
      // 18e: lconst_1
      // 18f: lload 2
      // 190: lcmp
      // 191: ifge 16a
      // 194: getfield a/iV.c [La/VR;
      // 197: iload 7
      // 199: aload 6
      // 19b: aastore
      // 19c: aload 5
      // 19e: areturn
      // try (32 -> 43): 44 a/Pl
      // try (60 -> 68): 69 a/Pl
      // try (66 -> 80): 81 a/Pl
      // try (73 -> 90): 91 a/Pl
      // try (85 -> 114): 115 a/Pl
      // try (95 -> 128): 129 a/Pl
      // try (119 -> 134): 135 a/Pl
      // try (155 -> 158): 159 a/Pl
      // try (157 -> 165): 166 a/Pl
      // try (163 -> 179): 180 a/Pl
   }

   void D(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      Arrays.fill(this.c, 0, this.K, null);
      this.K = a<"b">(14678, 5389520077158316504L ^ var2);
   }

   static {
      a();
      long var0 = a ^ 22038530330554L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[2];
      int var5 = 0;
      String var6 = "Õ\u001dí¹êÅýÊ\u0083=C\u009fÔ¤¦\u001f";
      int var7 = "Õ\u001dí¹êÅýÊ\u0083=C\u009fÔ¤¦\u001f".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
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
         long var10004 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var14 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      b = var8;
      d = new ConcurrentHashMap();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22330;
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
      Object[] var9 = (Object[])e.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/iV", var15);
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
         throw new RuntimeException("a/iV" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 52;
         case 1 -> 40;
         case 2 -> 34;
         case 3 -> 14;
         case 4 -> 9;
         case 5 -> 35;
         case 6 -> 0;
         case 7 -> 63;
         case 8 -> 61;
         case 9 -> 49;
         case 10 -> 53;
         case 11 -> 2;
         case 12 -> 5;
         case 13 -> 20;
         case 14 -> 25;
         case 15 -> 33;
         case 16 -> 30;
         case 17 -> 38;
         case 18 -> 54;
         case 19 -> 62;
         case 20 -> 4;
         case 21 -> 29;
         case 22 -> 48;
         case 23 -> 6;
         case 24 -> 37;
         case 25 -> 8;
         case 26 -> 7;
         case 27 -> 31;
         case 28 -> 15;
         case 29 -> 44;
         case 30 -> 10;
         case 31 -> 45;
         case 32 -> 11;
         case 33 -> 50;
         case 34 -> 39;
         case 35 -> 60;
         case 36 -> 55;
         case 37 -> 57;
         case 38 -> 43;
         case 39 -> 51;
         case 40 -> 22;
         case 41 -> 26;
         case 42 -> 41;
         case 43 -> 19;
         case 44 -> 46;
         case 45 -> 58;
         case 46 -> 42;
         case 47 -> 36;
         case 48 -> 12;
         case 49 -> 59;
         case 50 -> 16;
         case 51 -> 27;
         case 52 -> 18;
         case 53 -> 13;
         case 54 -> 32;
         case 55 -> 3;
         case 56 -> 17;
         case 57 -> 47;
         case 58 -> 28;
         case 59 -> 56;
         case 60 -> 23;
         case 61 -> 21;
         case 62 -> 24;
         default -> 1;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "j#\u0007-";
      f[1] = "O>N\u001e(\u0017:\u001eE\u00119X[\u0010N\u001a=\u0002/";
      f[2] = long.class;
      g[2] = "java/lang/Long";
      f[3] = "c(\u0016\f";
      f[4] = "s\u0011w&";
      f[5] = "m\u0019\u0001c";
      f[6] = boolean.class;
      g[6] = "java/lang/Boolean";
      f[7] = "Q//Cr\u0016Z >\f\u0013\u0018Q+:V";
      f[8] = "BJDlx=DTU\u0007vS\f\u0004L9a#\u0015]G\u0007(<\u001dIT?/lGU*";
      f[9] = "\\wslv9Z5hcHgg2c1.j]hi`*\u0001";
      f[10] = "\u001b\u001f\u001eB4\u001e\u001d]\u0005M\nK Z\u000e\u001flM\u001a\u0000\u0004Nh&";
      f[11] = "LONIZpNCI\rggv\u001d\u000fH\u0017iH\u001a\u000eL^\u000eM\u001b\r\u0007\u00000J\u001a\tNg";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, iV.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(557033337043474L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(557033337043474L, 0L);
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
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(557033337043474L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 228 && var8 != 203 && var8 != 217 && var8 != 194) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 225) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 170) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 228) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 203) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 217) {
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
         throw new RuntimeException("a/iV" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
