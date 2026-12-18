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
import java.util.HashMap;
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

public class BM {
   private final List<wC> I = new ArrayList<>();
   private int U;
   private static final long a = odd.gq(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[7];
   private static final String[] f = new String[7];

   public wC Y(Kl param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/BM.a J
      // 03: ldc2_w 65818703906870
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 1482439899347866458
      // 0b: lload 2
      // 0c: invokedynamic Y (JJ)[I bsm=a/BM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 4
      // 16: ifnonnull 85
      // 19: getfield a/BM.U I
      // 1c: aload 0
      // 1d: getfield a/BM.I Ljava/util/List;
      // 20: invokeinterface java/util/List.size ()I 1
      // 25: if_icmpne 59
      // 28: goto 35
      // 2b: ldc2_w 1482378644217734394
      // 2e: lload 2
      // 2f: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/BM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 0
      // 36: getfield a/BM.I Ljava/util/List;
      // 39: new a/wC
      // 3c: dup
      // 3d: aload 1
      // 3e: invokespecial a/wC.<init> (La/Kl;)V
      // 41: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 46: pop
      // 47: aload 4
      // 49: ifnull b6
      // 4c: goto 59
      // 4f: ldc2_w 1482378644217734394
      // 52: lload 2
      // 53: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/BM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: aload 0
      // 5a: getfield a/BM.I Ljava/util/List;
      // 5d: aload 0
      // 5e: getfield a/BM.U I
      // 61: aload 4
      // 63: ifnonnull c5
      // 66: goto 73
      // 69: ldc2_w 1482378644217734394
      // 6c: lload 2
      // 6d: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/BM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 78: goto 85
      // 7b: ldc2_w 1482378644217734394
      // 7e: lload 2
      // 7f: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/BM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: athrow
      // 85: checkcast a/wC
      // 88: bipush 0
      // 89: anewarray 4
      // 8c: invokevirtual a/wC.k ([Ljava/lang/Object;)La/Kl;
      // 8f: aload 1
      // 90: if_acmpeq b6
      // 93: aload 0
      // 94: getfield a/BM.I Ljava/util/List;
      // 97: aload 0
      // 98: getfield a/BM.U I
      // 9b: new a/wC
      // 9e: dup
      // 9f: aload 1
      // a0: invokespecial a/wC.<init> (La/Kl;)V
      // a3: invokeinterface java/util/List.set (ILjava/lang/Object;)Ljava/lang/Object; 3
      // a8: pop
      // a9: goto b6
      // ac: ldc2_w 1482378644217734394
      // af: lload 2
      // b0: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/BM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: athrow
      // b6: aload 0
      // b7: getfield a/BM.I Ljava/util/List;
      // ba: aload 0
      // bb: dup
      // bc: getfield a/BM.U I
      // bf: dup_x1
      // c0: bipush 1
      // c1: iadd
      // c2: putfield a/BM.U I
      // c5: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // ca: checkcast a/wC
      // cd: areturn
      // try (8 -> 16): 17 a/Pl
      // try (11 -> 31): 32 a/Pl
      // try (21 -> 42): 43 a/Pl
      // try (36 -> 48): 49 a/Pl
      // try (53 -> 69): 70 a/Pl
   }

   public void t() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/BM.a J
      // 03: ldc2_w 1680517080631
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -390804502370435749
      // 0b: lload 1
      // 0c: invokedynamic Y (JJ)[I bsm=a/BM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: getstatic a/BM.u Z
      // 15: aload 3
      // 16: ifnonnull 4b
      // 19: ifne 6d
      // 1c: goto 29
      // 1f: ldc2_w -390883126675387653
      // 22: lload 1
      // 23: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/BM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: aload 0
      // 2a: aload 3
      // 2b: ifnonnull 6e
      // 2e: goto 3b
      // 31: ldc2_w -390883126675387653
      // 34: lload 1
      // 35: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/BM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: getfield a/BM.U I
      // 3e: goto 4b
      // 41: ldc2_w -390883126675387653
      // 44: lload 1
      // 45: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/BM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: ifgt 6d
      // 4e: new java/lang/AssertionError
      // 51: dup
      // 52: sipush 10102
      // 55: ldc2_w 4931959796458831857
      // 58: lload 1
      // 59: lxor
      // 5a: invokedynamic b (IJ)Ljava/lang/String; bsm=a/BM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 62: athrow
      // 63: ldc2_w -390883126675387653
      // 66: lload 1
      // 67: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/BM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: aload 0
      // 6e: dup
      // 6f: getfield a/BM.U I
      // 72: bipush 1
      // 73: isub
      // 74: putfield a/BM.U I
      // 77: return
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 20): 21 a/Pl
      // try (17 -> 26): 27 a/Pl
      // try (31 -> 41): 41 a/Pl
   }

   public void D() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/BM.a J
      // 03: ldc2_w 23854256293297
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 6419179047794810589
      // 0b: lload 1
      // 0c: invokedynamic Y (JJ)[I bsm=a/BM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: getstatic a/BM.u Z
      // 15: aload 3
      // 16: ifnonnull 4b
      // 19: ifne 76
      // 1c: goto 29
      // 1f: ldc2_w 6419135710866401661
      // 22: lload 1
      // 23: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/BM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: aload 0
      // 2a: aload 3
      // 2b: ifnonnull 77
      // 2e: goto 3b
      // 31: ldc2_w 6419135710866401661
      // 34: lload 1
      // 35: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/BM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: getfield a/BM.U I
      // 3e: goto 4b
      // 41: ldc2_w 6419135710866401661
      // 44: lload 1
      // 45: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/BM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: ifeq 76
      // 4e: new java/lang/AssertionError
      // 51: dup
      // 52: aload 0
      // 53: getfield a/BM.U I
      // 56: sipush 12599
      // 59: ldc2_w 2627810346009430583
      // 5c: lload 1
      // 5d: lxor
      // 5e: invokedynamic b (IJ)Ljava/lang/String; bsm=a/BM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: invokedynamic makeConcatWithConstants (ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 68: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 6b: athrow
      // 6c: ldc2_w 6419135710866401661
      // 6f: lload 1
      // 70: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/BM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: aload 0
      // 77: getfield a/BM.I Ljava/util/List;
      // 7a: invokeinterface java/util/List.clear ()V 1
      // 7f: return
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 20): 21 a/Pl
      // try (17 -> 26): 27 a/Pl
      // try (31 -> 44): 44 a/Pl
   }

   static {
      a();
      long var0 = a ^ 121366080713167L;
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
      String var6 = "\u008a{¤Hn\u0003óedd@¼n}Ïe¶²\u008f\u0080õ\u0099T\u008f_í¬¾\u008f\u009b\u0091\u0017`{Â.\u0012]Ãó¤;Âúqï\u001f\n¤ö6ÜßÚ×¾`\u009d\u0097\u0098ï\u007fJ\f8ý \u0000U«\u0018Âì~.ï0$Ó\u000eÛ¸\u008b(\u0005pUÒ\u0012\u000f\u0096\u009f¾\u009eé'\u009d#+È´;ÍyËb\u008f&\u0080b¥æ\u001d#«¦\u009d'6{Ø";
      int var8 = "\u008a{¤Hn\u0003óedd@¼n}Ïe¶²\u008f\u0080õ\u0099T\u008f_í¬¾\u008f\u009b\u0091\u0017`{Â.\u0012]Ãó¤;Âúqï\u001f\n¤ö6ÜßÚ×¾`\u009d\u0097\u0098ï\u007fJ\f8ý \u0000U«\u0018Âì~.ï0$Ó\u000eÛ¸\u008b(\u0005pUÒ\u0012\u000f\u0096\u009f¾\u009eé'\u009d#+È´;ÍyËb\u008f&\u0080b¥æ\u001d#«¦\u009d'6{Ø"
         .length();
      char var5 = '@';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var15 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var15;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new ConcurrentHashMap();

            label25: {
               try {
                  if (!BM.class.desiredAssertionStatus()) {
                     var13 = true;
                     break label25;
                  }
               } catch (Pl var11) {
                  throw a(var11);
               }

               var13 = false;
            }

            u = var13;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 25109;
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
         throw new RuntimeException("a/BM", var11);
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
         throw new RuntimeException("a/BM" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 49;
         case 1 -> 26;
         case 2 -> 10;
         case 3 -> 23;
         case 4 -> 17;
         case 5 -> 1;
         case 6 -> 58;
         case 7 -> 3;
         case 8 -> 37;
         case 9 -> 39;
         case 10 -> 13;
         case 11 -> 8;
         case 12 -> 34;
         case 13 -> 36;
         case 14 -> 5;
         case 15 -> 25;
         case 16 -> 62;
         case 17 -> 24;
         case 18 -> 6;
         case 19 -> 19;
         case 20 -> 7;
         case 21 -> 53;
         case 22 -> 31;
         case 23 -> 61;
         case 24 -> 16;
         case 25 -> 0;
         case 26 -> 38;
         case 27 -> 43;
         case 28 -> 59;
         case 29 -> 12;
         case 30 -> 54;
         case 31 -> 18;
         case 32 -> 11;
         case 33 -> 48;
         case 34 -> 40;
         case 35 -> 46;
         case 36 -> 45;
         case 37 -> 52;
         case 38 -> 9;
         case 39 -> 32;
         case 40 -> 56;
         case 41 -> 63;
         case 42 -> 44;
         case 43 -> 22;
         case 44 -> 33;
         case 45 -> 57;
         case 46 -> 47;
         case 47 -> 4;
         case 48 -> 28;
         case 49 -> 20;
         case 50 -> 15;
         case 51 -> 30;
         case 52 -> 60;
         case 53 -> 14;
         case 54 -> 29;
         case 55 -> 55;
         case 56 -> 21;
         case 57 -> 27;
         case 58 -> 2;
         case 59 -> 35;
         case 60 -> 42;
         case 61 -> 41;
         case 62 -> 51;
         default -> 50;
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
      e[0] = "\n}Pf";
      e[1] = "<+\u0011\u0002";
      e[2] = "\nfB%";
      e[3] = "*\u0002";
      e[4] = "X\u0012\u0000\u0006GkS\u001d\u0011I&eX\u0016\u0015\u0013";
      e[5] = "\u001bz?t\u0017OKu]$-\u001fL(#,JB\u0015i2M\u0014\u001aKm<*IC\n|]";
      e[6] = "J8\u0007\u001bWk\u001e\u007f_\u0019kZp:\u0001\u0003Tj\fmT\u001a\u0006\u0015";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, BM.class.getClassLoader());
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
            var12 = b(288487886569889L, 0L);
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
            var23 = b(288487886569889L, 0L);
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
            var23 = b(288487886569889L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 235 && var8 != 193 && var8 != 202 && var8 != 254) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 226) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'Y') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 235) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 193) {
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
         throw new RuntimeException("a/BM" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
