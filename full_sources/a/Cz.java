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
import java.util.BitSet;
import java.util.List;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class Cz {
   private final ih D;
   private final List<w4> F = new ArrayList<>();
   private final BitSet m = new BitSet();
   private w4[] Z = new w4[0];
   private @Nullable CJi r;
   private static String[] g;
   private static final long a = odd.qn(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final Object[] c = new Object[31];
   private static final String[] d = new String[31];

   public Cz(ih var1) {
      this.D = Objects.requireNonNull(var1, null);
   }

   public void q(int param1, float param2, float param3, fD param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Cz.a J
      // 003: ldc2_w 91122045582475
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w 3766734520656770833
      // 00c: lload 5
      // 00e: invokedynamic Ú (JJ)[Ljava/lang/String; bsm=a/Cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 7
      // 015: iload 1
      // 016: aload 7
      // 018: ifnull 05d
      // 01b: ifge 042
      // 01e: goto 02c
      // 021: ldc2_w 3766580420568173604
      // 024: lload 5
      // 026: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: athrow
      // 02c: new java/lang/IllegalArgumentException
      // 02f: dup
      // 030: iload 1
      // 031: pop
      // 032: aconst_null
      // 033: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 036: athrow
      // 037: ldc2_w 3766580420568173604
      // 03a: lload 5
      // 03c: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: athrow
      // 042: aload 0
      // 043: aload 7
      // 045: ifnull 062
      // 048: getfield a/Cz.m Ljava/util/BitSet;
      // 04b: iload 1
      // 04c: invokevirtual java/util/BitSet.get (I)Z
      // 04f: goto 05d
      // 052: ldc2_w 3766580420568173604
      // 055: lload 5
      // 057: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: athrow
      // 05d: ifeq 061
      // 060: return
      // 061: aload 0
      // 062: aload 7
      // 064: ifnull 0af
      // 067: getfield a/Cz.m Ljava/util/BitSet;
      // 06a: iload 1
      // 06b: invokevirtual java/util/BitSet.set (I)V
      // 06e: iload 1
      // 06f: aload 0
      // 070: getfield a/Cz.Z [La/w4;
      // 073: arraylength
      // 074: if_icmplt 0ae
      // 077: goto 085
      // 07a: ldc2_w 3766580420568173604
      // 07d: lload 5
      // 07f: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: athrow
      // 085: aload 0
      // 086: aload 0
      // 087: getfield a/Cz.Z [La/w4;
      // 08a: iload 1
      // 08b: bipush 1
      // 08c: iadd
      // 08d: aload 0
      // 08e: getfield a/Cz.Z [La/w4;
      // 091: arraylength
      // 092: bipush 2
      // 093: imul
      // 094: invokestatic java/lang/Math.max (II)I
      // 097: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
      // 09a: checkcast [La/w4;
      // 09d: putfield a/Cz.Z [La/w4;
      // 0a0: goto 0ae
      // 0a3: ldc2_w 3766580420568173604
      // 0a6: lload 5
      // 0a8: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: athrow
      // 0ae: aload 0
      // 0af: getfield a/Cz.Z [La/w4;
      // 0b2: iload 1
      // 0b3: aaload
      // 0b4: astore 8
      // 0b6: aload 7
      // 0b8: ifnull 197
      // 0bb: aload 8
      // 0bd: ifnull 171
      // 0c0: goto 0ce
      // 0c3: ldc2_w 3766580420568173604
      // 0c6: lload 5
      // 0c8: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: athrow
      // 0ce: aload 8
      // 0d0: aload 7
      // 0d2: ifnull 195
      // 0d5: goto 0e3
      // 0d8: ldc2_w 3766580420568173604
      // 0db: lload 5
      // 0dd: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: ldc2_w 3766816890087526167
      // 0e6: lload 5
      // 0e8: invokedynamic ô (Ljava/lang/Object;JJ)F bsm=a/Cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: fload 2
      // 0ee: fcmpl
      // 0ef: ifne 171
      // 0f2: goto 100
      // 0f5: ldc2_w 3766580420568173604
      // 0f8: lload 5
      // 0fa: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: aload 8
      // 102: aload 7
      // 104: ifnull 195
      // 107: goto 115
      // 10a: ldc2_w 3766580420568173604
      // 10d: lload 5
      // 10f: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: ldc2_w 3767033108927739424
      // 118: lload 5
      // 11a: invokedynamic ô (Ljava/lang/Object;JJ)F bsm=a/Cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: fload 3
      // 120: fcmpl
      // 121: ifne 171
      // 124: goto 132
      // 127: ldc2_w 3766580420568173604
      // 12a: lload 5
      // 12c: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: athrow
      // 132: aload 8
      // 134: ldc2_w 3766390652368348245
      // 137: lload 5
      // 139: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/Cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: aload 4
      // 140: ldc2_w 3766692624398184036
      // 143: lload 5
      // 145: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/Cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 14d: aload 7
      // 14f: ifnull 1aa
      // 152: goto 160
      // 155: ldc2_w 3766580420568173604
      // 158: lload 5
      // 15a: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: athrow
      // 160: ifne 19f
      // 163: goto 171
      // 166: ldc2_w 3766580420568173604
      // 169: lload 5
      // 16b: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: athrow
      // 171: new a/w4
      // 174: dup
      // 175: iload 1
      // 176: fload 2
      // 177: fload 3
      // 178: aload 4
      // 17a: ldc2_w 3766692624398184036
      // 17d: lload 5
      // 17f: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/Cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: invokespecial a/w4.<init> (IFFLjava/lang/String;)V
      // 187: goto 195
      // 18a: ldc2_w 3766580420568173604
      // 18d: lload 5
      // 18f: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: athrow
      // 195: astore 8
      // 197: aload 0
      // 198: getfield a/Cz.Z [La/w4;
      // 19b: iload 1
      // 19c: aload 8
      // 19e: aastore
      // 19f: aload 0
      // 1a0: getfield a/Cz.F Ljava/util/List;
      // 1a3: aload 8
      // 1a5: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1aa: pop
      // 1ab: return
      // try (8 -> 12): 13 java/lang/IllegalArgumentException
      // try (11 -> 24): 24 java/lang/IllegalArgumentException
      // try (28 -> 34): 35 java/lang/IllegalArgumentException
      // try (42 -> 52): 53 java/lang/IllegalArgumentException
      // try (44 -> 72): 73 java/lang/IllegalArgumentException
      // try (82 -> 86): 87 java/lang/IllegalArgumentException
      // try (84 -> 94): 95 java/lang/IllegalArgumentException
      // try (91 -> 105): 106 java/lang/IllegalArgumentException
      // try (99 -> 113): 114 java/lang/IllegalArgumentException
      // try (110 -> 124): 125 java/lang/IllegalArgumentException
      // try (118 -> 140): 141 java/lang/IllegalArgumentException
      // try (129 -> 146): 147 java/lang/IllegalArgumentException
      // try (145 -> 161): 162 java/lang/IllegalArgumentException
   }

   public void L(_F param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Cz.a J
      // 03: ldc2_w 36216383600946
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 127497416340529
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -5620682521957682520
      // 14: lload 2
      // 15: invokedynamic Ú (JJ)[Ljava/lang/String; bsm=a/Cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 6
      // 1c: aload 6
      // 1e: aload 0
      // 1f: getfield a/Cz.r La/CJi;
      // 22: astore 7
      // 24: ifnull e5
      // 27: aload 7
      // 29: ifnonnull aa
      // 2c: goto 39
      // 2f: ldc2_w -5621364247806228067
      // 32: lload 2
      // 33: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: aload 0
      // 3a: aload 6
      // 3c: ifnull a5
      // 3f: goto 4c
      // 42: ldc2_w -5621364247806228067
      // 45: lload 2
      // 46: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: getfield a/Cz.F Ljava/util/List;
      // 4f: invokeinterface java/util/List.isEmpty ()Z 1
      // 54: ifeq 6f
      // 57: goto 64
      // 5a: ldc2_w -5621364247806228067
      // 5d: lload 2
      // 5e: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: return
      // 65: ldc2_w -5621364247806228067
      // 68: lload 2
      // 69: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: new a/CJi
      // 72: dup
      // 73: aload 0
      // 74: getfield a/Cz.D La/ih;
      // 77: ldc2_w -5620824668108686226
      // 7a: lload 2
      // 7b: invokedynamic ô (Ljava/lang/Object;JJ)La/Pe; bsm=a/Cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: ldc2_w -5620889770638004408
      // 83: lload 2
      // 84: invokedynamic ô (Ljava/lang/Object;JJ)La/Uj; bsm=a/Cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: lload 4
      // 8b: dup2_x1
      // 8c: pop2
      // 8d: invokespecial a/CJi.<init> (JLa/Uj;)V
      // 90: astore 7
      // 92: aload 0
      // 93: getfield a/Cz.D La/ih;
      // 96: getstatic a/Cz.b Ljava/lang/String;
      // 99: aload 7
      // 9b: ldc2_w -5621261520443577013
      // 9e: lload 2
      // 9f: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: aload 0
      // a5: aload 7
      // a7: putfield a/Cz.r La/CJi;
      // aa: aload 7
      // ac: ldc2_w -5621326558729470000
      // af: lload 2
      // b0: invokedynamic Æ (Ljava/lang/Object;JJ)La/LM; bsm=a/Cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: aload 0
      // b6: getfield a/Cz.F Ljava/util/List;
      // b9: invokedynamic applyAsInt ()Ljava/util/function/ToIntFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)I, a/w4._e ()I, (La/w4;)I ]
      // be: ldc2_w -5621096431781910772
      // c1: lload 2
      // c2: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c7: aload 0
      // c8: getfield a/Cz.F Ljava/util/List;
      // cb: invokeinterface java/util/List.clear ()V 1
      // d0: aload 0
      // d1: getfield a/Cz.m Ljava/util/BitSet;
      // d4: invokevirtual java/util/BitSet.clear ()V
      // d7: aload 0
      // d8: getfield a/Cz.D La/ih;
      // db: aload 1
      // dc: ldc2_w -5620989212548499068
      // df: lload 2
      // e0: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Cz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e5: return
      // try (18 -> 21): 22 java/lang/IllegalArgumentException
      // try (19 -> 29): 30 java/lang/IllegalArgumentException
      // try (26 -> 37): 38 java/lang/IllegalArgumentException
      // try (34 -> 43): 43 java/lang/IllegalArgumentException
   }

   public static void W(String[] var0) {
      g = var0;
   }

   public static String[] P() {
      return g;
   }

   static {
      long var3 = a ^ 126660228666314L;
      a();
      if (a<"Ú">(-7275845828861421488L, var3) == null) {
         a<"Ú">(new String[1], -7275668711607057630L, var3);
      }

      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var3 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var3 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var2 = var0.doFinal("ùT\u0017%æO\u0016/\u007fs\u001c\u000eÇöw3".getBytes("ISO-8859-1"));
      String var5 = a(var2).intern();
      byte var10001 = -1;
      b = var5;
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
         case 1 -> 60;
         case 2 -> 59;
         case 3 -> 30;
         case 4 -> 22;
         case 5 -> 51;
         case 6 -> 19;
         case 7 -> 53;
         case 8 -> 16;
         case 9 -> 61;
         case 10 -> 28;
         case 11 -> 58;
         case 12 -> 3;
         case 13 -> 52;
         case 14 -> 25;
         case 15 -> 32;
         case 16 -> 36;
         case 17 -> 27;
         case 18 -> 12;
         case 19 -> 34;
         case 20 -> 40;
         case 21 -> 8;
         case 22 -> 38;
         case 23 -> 41;
         case 24 -> 35;
         case 25 -> 43;
         case 26 -> 7;
         case 27 -> 47;
         case 28 -> 50;
         case 29 -> 24;
         case 30 -> 9;
         case 31 -> 18;
         case 32 -> 62;
         case 33 -> 57;
         case 34 -> 31;
         case 35 -> 45;
         case 36 -> 42;
         case 37 -> 17;
         case 38 -> 15;
         case 39 -> 13;
         case 40 -> 55;
         case 41 -> 29;
         case 42 -> 37;
         case 43 -> 0;
         case 44 -> 46;
         case 45 -> 39;
         case 46 -> 49;
         case 47 -> 4;
         case 48 -> 20;
         case 49 -> 5;
         case 50 -> 11;
         case 51 -> 23;
         case 52 -> 21;
         case 53 -> 63;
         case 54 -> 6;
         case 55 -> 44;
         case 56 -> 10;
         case 57 -> 56;
         case 58 -> 54;
         case 59 -> 48;
         case 60 -> 14;
         case 61 -> 2;
         case 62 -> 26;
         default -> 33;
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
      c[0] = "2U\u0011i";
      c[1] = " \rJ89N+\u0002[w^N&\t[8{c8\u000bI4rL>)D:rR>\u0005S7";
      c[2] = "V0Mq";
      c[3] = ">d?-\u0004\u00075k.by\u001f&l'+";
      c[4] = "\"Cgg";
      c[5] = float.class;
      d[5] = "java/lang/Float";
      c[6] = "X{u4k5-[~;zzPCm<s38";
      c[7] = "v1\u000e5\u0004d\u0003\u0011\u0005:\u0015+~\t\u0016=\u001cb\u0016";
      c[8] = void.class;
      d[8] = "java/lang/Void";
      c[9] = "V\u0003\u001e\u001b";
      c[10] = "-\u001cK\u001eas&\u0013ZQ\u0000}-\u0018^\u000b";
      c[11] = "\u0014'\b=a";
      c[12] = "\u001fo\u0016i";
      c[13] = "\u0006Z\u0010\u0012\u001c_\u0018R\n]~C\u001fO";
      c[14] = "E\u0000A@#X[\b[\u000fkXA\u0002CHbC\u00015XhcYi\u0014YByD@\u000f";
      c[15] = "5oyb";
      c[16] = "\u0000)4\u0005";
      c[17] = "@\u007f\u0001C";
      c[18] = "\u0018L\u0013n\u0002\u0012\u0011\u0014\b\u0001\u0011mH\u0015\u0010=C\u0017\u0014PJyxTLJN:\u0002\b\t\u0010\n\u0001";
      c[19] = "\u0016w\u000b:\u0019fVo\u0010n(u/7\u001a+\u0013r\u0010rL;U";
      c[20] = ";RT~b,x\u0012Er\u0013Z\u0005\u0013]c(v:V\u000bsn\u001d:\u0012V&.}zWJ%\u0013#;\u0018\n\u007f|\"nBJ\u001d";
      c[21] = "]q\u0006rK<[y\u0017qppb1\u00153\u0013g[`\u001e6M";
      c[22] = "rYn\u000e`{#RkP\u000b\u0004B\u0003v\fu9'\u000e*\u0012iB+\u0003)\u0012jy<\fr\u0003\u000b||\u0003.\u000fd})Ynm";
      c[23] = "kk\u0005Ax\rl)B\\\u0003\u0006\u0012\u0019\u0004E}L:&A\u0013m\nQ";
      c[24] = "\u0007\b[a:T\u0000J\u001c|Amdz\\59\u0016T\u001a\u001eb{J=";
      c[25] = ":~$D\u0001]y>5Hp\u0015\u0004l5\u001d\u0019\\8\u007f5W\u001fl:;u\u0019\u0012\u0003;n/Yp";
      c[26] = "4U\u0005Eu>w\u0015\u0014I\u0004K\nD\nW9c:\\^[4\u000f";
      c[27] = ")@O-u<1\u0014C \u0019aCEC{s2~\u001fO}u\f";
      c[28] = "RNf(\u0001J[\u0016}G#5\u0006\u0011\u007f5B\tIEu {";
      c[29] = "n9\u0012Z\u001d<i{UGf\u0005\u000bK\u0015\u000e\u001e~=+WY\\\"T";
      c[30] = "Us\u0000s\r\u0006\\+\u001b\u001c(y\u0001,\u0019nNENx\u0013{wG\u0002&_~\u0018FW|\u001f\u001c";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, Cz.class.getClassLoader());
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
            var12 = b(720878808284748L, 0L);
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
            var23 = b(720878808284748L, 0L);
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
            var23 = b(720878808284748L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 198 && var8 != 'Q' && var8 != 211 && var8 != 192) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 244) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 218) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 198) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Q') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 211) {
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
         throw new RuntimeException("a/Cz" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
