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
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

class Sd extends Ss {
   private String t;
   final q1 this$0;
   private static final long a = odd.lM(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[24];
   private static final String[] f = new String[24];

   private Sd(q1 var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
      this.t = "";
   }

   @Override
   protected boolean F(_F param1, ME param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Sd.a J
      // 03: ldc2_w 2852055979013
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 8357312737718455955
      // 0b: lload 3
      // 0c: invokedynamic Ï (JJ)[Ljava/lang/String; bsm=a/Sd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 0
      // 14: aload 5
      // 16: ifnull 66
      // 19: getfield a/Sd.this$0 La/q1;
      // 1c: ldc2_w 8357372386408959739
      // 1f: lload 3
      // 20: invokedynamic G (Ljava/lang/Object;JJ)La/M8; bsm=a/Sd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: ldc2_w 8357194488223431914
      // 28: lload 3
      // 29: invokedynamic q (Ljava/lang/Object;JJ)Z bsm=a/Sd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: ifeq 65
      // 31: goto 3e
      // 34: ldc2_w 8357088337517005278
      // 37: lload 3
      // 38: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: ldc2_w 8357741866654600908
      // 41: lload 3
      // 42: invokedynamic Ï (JJ)La/ia; bsm=a/Sd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: ldc2_w 8357469013171108896
      // 4a: lload 3
      // 4b: invokedynamic q (Ljava/lang/Object;JJ)La/Lb; bsm=a/Sd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: aload 2
      // 51: ldc2_w 8357016566027540446
      // 54: lload 3
      // 55: invokedynamic q (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Sd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: ireturn
      // 5b: ldc2_w 8357088337517005278
      // 5e: lload 3
      // 5f: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: aload 0
      // 66: getfield a/Sd.this$0 La/q1;
      // 69: ldc2_w 8357224524934089973
      // 6c: lload 3
      // 6d: invokedynamic G (Ljava/lang/Object;JJ)La/MY; bsm=a/Sd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: ldc2_w 8357818006947745701
      // 75: lload 3
      // 76: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/CharSequence; bsm=a/Sd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: astore 6
      // 7d: aload 0
      // 7e: getfield a/Sd.t Ljava/lang/String;
      // 81: aload 6
      // 83: invokevirtual java/lang/String.contentEquals (Ljava/lang/CharSequence;)Z
      // 86: aload 5
      // 88: ifnull d3
      // 8b: ifne b3
      // 8e: goto 9b
      // 91: ldc2_w 8357088337517005278
      // 94: lload 3
      // 95: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: athrow
      // 9b: aload 0
      // 9c: aload 6
      // 9e: invokeinterface java/lang/CharSequence.toString ()Ljava/lang/String; 1
      // a3: putfield a/Sd.t Ljava/lang/String;
      // a6: goto b3
      // a9: ldc2_w 8357088337517005278
      // ac: lload 3
      // ad: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: athrow
      // b3: ldc2_w 8357741866654600908
      // b6: lload 3
      // b7: invokedynamic Ï (JJ)La/ia; bsm=a/Sd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: ldc2_w 8357469013171108896
      // bf: lload 3
      // c0: invokedynamic q (Ljava/lang/Object;JJ)La/Lb; bsm=a/Sd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5: aload 0
      // c6: getfield a/Sd.t Ljava/lang/String;
      // c9: aload 2
      // ca: ldc2_w 8357541156725223268
      // cd: lload 3
      // ce: invokedynamic q (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Sd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d3: ireturn
      // try (8 -> 19): 20 a/Pl
      // try (11 -> 35): 35 a/Pl
      // try (48 -> 55): 56 a/Pl
      // try (54 -> 64): 65 a/Pl
   }

   @Override
   public String toString() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Sd.a J
      // 03: ldc2_w 10173513264061
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 883594479160930603
      // 0b: lload 1
      // 0c: invokedynamic Ï (JJ)[Ljava/lang/String; bsm=a/Sd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnull 57
      // 17: getfield a/Sd.this$0 La/q1;
      // 1a: ldc2_w 883640383588593987
      // 1d: lload 1
      // 1e: invokedynamic G (Ljava/lang/Object;JJ)La/M8; bsm=a/Sd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: ldc2_w 883466128796713810
      // 26: lload 1
      // 27: invokedynamic q (Ljava/lang/Object;JJ)Z bsm=a/Sd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: ifeq 56
      // 2f: goto 3c
      // 32: ldc2_w 883369941446604390
      // 35: lload 1
      // 36: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: sipush 9155
      // 3f: ldc2_w 8654542339515570691
      // 42: lload 1
      // 43: lxor
      // 44: invokedynamic r (IJ)Ljava/lang/String; bsm=a/Sd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: goto 6d
      // 4c: ldc2_w 883369941446604390
      // 4f: lload 1
      // 50: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/Sd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: aload 0
      // 57: getfield a/Sd.t Ljava/lang/String;
      // 5a: sipush 21047
      // 5d: ldc2_w 4191478544006228982
      // 60: lload 1
      // 61: lxor
      // 62: invokedynamic r (IJ)Ljava/lang/String; bsm=a/Sd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: swap
      // 68: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 6d: areturn
      // try (8 -> 19): 20 a/Pl
      // try (11 -> 30): 30 a/Pl
   }

   static {
      b();
      long var0 = a ^ 111314247692799L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "tsI\u008c>d÷æ#P\u008fûÔ\u009aøÀøa9Ìc¹¦Ã'\u0007\u0006ëd ±A=\u001bmLÛ\u008bª1y\u008e`£\u0005\u0015\u008dr\u0018OË\u008cùFL\u0015]Zø \u0005´\u0084\u00ad\u0012\u0019Éy\u008209³\u009f";
      int var8 = "tsI\u008c>d÷æ#P\u008fûÔ\u009aøÀøa9Ìc¹¦Ã'\u0007\u0006ëd ±A=\u001bmLÛ\u008bª1y\u008e`£\u0005\u0015\u008dr\u0018OË\u008cùFL\u0015]Zø \u0005´\u0084\u00ad\u0012\u0019Éy\u008209³\u009f"
         .length();
      char var5 = '0';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new ConcurrentHashMap();
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static Pl a(Pl var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 30087;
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
         throw new RuntimeException("a/Sd", var11);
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
         throw new RuntimeException("a/Sd" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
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
         case 0 -> 51;
         case 1 -> 15;
         case 2 -> 47;
         case 3 -> 31;
         case 4 -> 9;
         case 5 -> 29;
         case 6 -> 35;
         case 7 -> 44;
         case 8 -> 36;
         case 9 -> 20;
         case 10 -> 54;
         case 11 -> 46;
         case 12 -> 12;
         case 13 -> 34;
         case 14 -> 18;
         case 15 -> 30;
         case 16 -> 43;
         case 17 -> 63;
         case 18 -> 53;
         case 19 -> 3;
         case 20 -> 49;
         case 21 -> 28;
         case 22 -> 8;
         case 23 -> 13;
         case 24 -> 17;
         case 25 -> 23;
         case 26 -> 39;
         case 27 -> 37;
         case 28 -> 21;
         case 29 -> 1;
         case 30 -> 38;
         case 31 -> 59;
         case 32 -> 0;
         case 33 -> 62;
         case 34 -> 19;
         case 35 -> 25;
         case 36 -> 27;
         case 37 -> 11;
         case 38 -> 42;
         case 39 -> 24;
         case 40 -> 16;
         case 41 -> 56;
         case 42 -> 32;
         case 43 -> 58;
         case 44 -> 7;
         case 45 -> 41;
         case 46 -> 48;
         case 47 -> 6;
         case 48 -> 60;
         case 49 -> 4;
         case 50 -> 40;
         case 51 -> 10;
         case 52 -> 55;
         case 53 -> 50;
         case 54 -> 2;
         case 55 -> 57;
         case 56 -> 26;
         case 57 -> 61;
         case 58 -> 52;
         case 59 -> 14;
         case 60 -> 5;
         case 61 -> 45;
         case 62 -> 22;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      e[0] = "\u0001\u001bd\u0016";
      e[1] = "kFJ\u0000";
      e[2] = "\b;\u0016\u001e";
      e[3] = "-\u001b8` oX;3o1 %# h8iM";
      e[4] = "6v\u000fU";
      e[5] = "|<5y";
      e[6] = boolean.class;
      f[6] = "java/lang/Boolean";
      e[7] = ":/\u0007U";
      e[8] = "\u0013\u0001\u001b\u0010";
      e[9] = ".\\hq";
      e[10] = "ud\u0012c";
      e[11] = "\u0016,k\u0017H\u0000\u001d#zX%\u0004\u001d?N\u0013\u0017\u0019\u0019#~\u0013";
      e[12] = "R03i9\u0012Y?\"&D\nJ8+o";
      e[13] = "\u0005hF\u001e;N\u000egWQZ@\u0005lS\u000b";
      e[14] = "!GV)OKe\u0001\u001f~6e\u001eD\u0017%FQo\u0001\u0019dO(";
      e[15] = "`\f.K<\u0018m\u0005jON1\\@$Q.\u00053M-\u0015*w";
      e[16] = "P9j+\"\u0011\t7uP'\u000fo$h=9\u0016\u00105*+";
      e[17] = "\u0000\u0010 \\\u0013,KV \u001da29P7[Z1R\u0017%\t\u0002S";
      e[18] = "f#\u0007\u0000_s0.\u001e\u0016:G[c\u0005\u0002]b4?P\u0016Z\u001ce5\u001b\u001dBs\"l\u0003\u001b: ;6\u0002\u0002\u0005aj?[y";
      e[19] = ">i&A`=3`bE\u0012\u0011\u0002$,Gk7mr!^}R";
      e[20] = "\u0015\u001f*fnv\u0012\u0012f#_e/^bv8aK\u0004)!?\f\u0013[0z2hI\u0010g}_";
      e[21] = "ViimAb\u0000dp{$Lk'in@u\u0004`0vF\rWyjw_2\u0016(c.$";
      e[22] = "wT\u001bQ\u0016\u001f.Z\u0004*\u0013[H\n^\u001bV\u001e+N\u0018R\u0001";
      e[23] = "khVj\u007f\bz*@\f]w+s^o{Hj\"W6\u0000";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, Sd.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(931908152232997L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(931908152232997L, 0L);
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
            var23 = f(931908152232997L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'G' && var8 != 'x' && var8 != 'O' && var8 != 'l') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'q') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 207) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'G') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'x') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'O') {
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
         throw new RuntimeException("a/Sd" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
