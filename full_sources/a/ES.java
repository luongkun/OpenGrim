package a;

import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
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

public class ES {
   private static final long a = odd.Tc(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map g;
   private static final Object[] h = new Object[11];
   private static final String[] i = new String[11];

   public static List<byte[]> H(byte[] param0) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/ES.a J
      // 003: ldc2_w 49158492167008
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -7353780968282737705
      // 00b: lload 1
      // 00c: invokedynamic g (JJ)Z bsm=a/ES.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: new java/util/TreeMap
      // 014: dup
      // 015: invokespecial java/util/TreeMap.<init> ()V
      // 018: astore 4
      // 01a: istore 3
      // 01b: new java/util/zip/ZipInputStream
      // 01e: dup
      // 01f: new java/io/ByteArrayInputStream
      // 022: dup
      // 023: aload 0
      // 024: invokespecial java/io/ByteArrayInputStream.<init> ([B)V
      // 027: invokespecial java/util/zip/ZipInputStream.<init> (Ljava/io/InputStream;)V
      // 02a: astore 5
      // 02c: aload 5
      // 02e: invokevirtual java/util/zip/ZipInputStream.getNextEntry ()Ljava/util/zip/ZipEntry;
      // 031: dup
      // 032: astore 6
      // 034: ifnull 0b5
      // 037: iload 3
      // 038: ifeq 0ba
      // 03b: aload 6
      // 03d: iload 3
      // 03e: ifeq 063
      // 041: goto 04e
      // 044: ldc2_w -7353735568241338848
      // 047: lload 1
      // 048: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ES.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: athrow
      // 04e: invokevirtual java/util/zip/ZipEntry.isDirectory ()Z
      // 051: ifne 02c
      // 054: goto 061
      // 057: ldc2_w -7353735568241338848
      // 05a: lload 1
      // 05b: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ES.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: athrow
      // 061: aload 6
      // 063: invokevirtual java/util/zip/ZipEntry.getName ()Ljava/lang/String;
      // 066: getstatic java/util/Locale.ROOT Ljava/util/Locale;
      // 069: invokevirtual java/lang/String.toLowerCase (Ljava/util/Locale;)Ljava/lang/String;
      // 06c: sipush 3624
      // 06f: ldc2_w 7757385686894760106
      // 072: lload 1
      // 073: lxor
      // 074: invokedynamic j (IJ)Ljava/lang/String; bsm=a/ES.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: invokevirtual java/lang/String.endsWith (Ljava/lang/String;)Z
      // 07c: ifne 090
      // 07f: iload 3
      // 080: ifne 02c
      // 083: goto 090
      // 086: ldc2_w -7353735568241338848
      // 089: lload 1
      // 08a: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ES.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: athrow
      // 090: new java/io/ByteArrayOutputStream
      // 093: dup
      // 094: invokespecial java/io/ByteArrayOutputStream.<init> ()V
      // 097: astore 7
      // 099: iload 3
      // 09a: aload 5
      // 09c: aload 7
      // 09e: invokevirtual java/util/zip/ZipInputStream.transferTo (Ljava/io/OutputStream;)J
      // 0a1: pop2
      // 0a2: aload 4
      // 0a4: aload 6
      // 0a6: invokevirtual java/util/zip/ZipEntry.getName ()Ljava/lang/String;
      // 0a9: aload 7
      // 0ab: invokevirtual java/io/ByteArrayOutputStream.toByteArray ()[B
      // 0ae: invokevirtual java/util/TreeMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 0b1: pop
      // 0b2: ifne 02c
      // 0b5: aload 5
      // 0b7: invokevirtual java/util/zip/ZipInputStream.close ()V
      // 0ba: goto 0d3
      // 0bd: astore 6
      // 0bf: aload 5
      // 0c1: invokevirtual java/util/zip/ZipInputStream.close ()V
      // 0c4: goto 0d0
      // 0c7: astore 7
      // 0c9: aload 6
      // 0cb: aload 7
      // 0cd: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 0d0: aload 6
      // 0d2: athrow
      // 0d3: aload 4
      // 0d5: invokevirtual java/util/TreeMap.isEmpty ()Z
      // 0d8: ifeq 0fa
      // 0db: new java/io/IOException
      // 0de: dup
      // 0df: sipush 16039
      // 0e2: ldc2_w 504301580646801444
      // 0e5: lload 1
      // 0e6: lxor
      // 0e7: invokedynamic j (IJ)Ljava/lang/String; bsm=a/ES.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 0ef: athrow
      // 0f0: ldc2_w -7353735568241338848
      // 0f3: lload 1
      // 0f4: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ES.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: athrow
      // 0fa: new java/util/ArrayList
      // 0fd: dup
      // 0fe: aload 4
      // 100: invokevirtual java/util/TreeMap.values ()Ljava/util/Collection;
      // 103: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
      // 106: ldc2_w -7353914656056598090
      // 109: lload 1
      // 10a: invokedynamic g (JJ)Z bsm=a/ES.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: ifne 13b
      // 112: iload 3
      // 113: ifeq 131
      // 116: goto 123
      // 119: ldc2_w -7353735568241338848
      // 11c: lload 1
      // 11d: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ES.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: athrow
      // 123: bipush 0
      // 124: goto 132
      // 127: ldc2_w -7353735568241338848
      // 12a: lload 1
      // 12b: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ES.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: athrow
      // 131: bipush 1
      // 132: ldc2_w -7353566328187316463
      // 135: lload 1
      // 136: invokedynamic g (ZJJ)V bsm=a/ES.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: areturn
      // try (43 -> 55): 56 java/lang/Throwable
      // try (27 -> 37): 38 java/lang/Throwable
      // try (25 -> 30): 31 java/lang/Throwable
      // try (20 -> 77): 80 java/lang/Throwable
      // try (81 -> 83): 84 java/lang/Throwable
      // try (90 -> 102): 102 java/lang/Throwable
      // try (106 -> 117): 118 java/lang/Throwable
      // try (115 -> 124): 124 java/lang/Throwable
   }

   public static int[] v(int[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ES.a J
      // 03: ldc2_w 138906355348932
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -5235911978723336845
      // 0b: lload 1
      // 0c: invokedynamic g (JJ)Z bsm=a/ES.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 28
      // 17: ifnull 3d
      // 1a: goto 27
      // 1d: ldc2_w -5235968283625064316
      // 20: lload 1
      // 21: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ES.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: athrow
      // 27: aload 0
      // 28: arraylength
      // 29: iload 3
      // 2a: ifeq 4a
      // 2d: ifne 49
      // 30: goto 3d
      // 33: ldc2_w -5235968283625064316
      // 36: lload 1
      // 37: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ES.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aconst_null
      // 3e: areturn
      // 3f: ldc2_w -5235968283625064316
      // 42: lload 1
      // 43: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ES.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: bipush 0
      // 4a: istore 4
      // 4c: aload 0
      // 4d: arraylength
      // 4e: newarray 10
      // 50: astore 5
      // 52: bipush 0
      // 53: istore 6
      // 55: iload 6
      // 57: aload 0
      // 58: arraylength
      // 59: if_icmpge de
      // 5c: iload 3
      // 5d: ifeq f2
      // 60: iload 4
      // 62: aload 0
      // 63: iload 6
      // 65: iaload
      // 66: iload 3
      // 67: ifeq 88
      // 6a: goto 77
      // 6d: ldc2_w -5235968283625064316
      // 70: lload 1
      // 71: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ES.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: ifle 8b
      // 7a: goto 87
      // 7d: ldc2_w -5235968283625064316
      // 80: lload 1
      // 81: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ES.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: bipush 1
      // 88: goto 8c
      // 8b: bipush 0
      // 8c: ior
      // 8d: istore 4
      // 8f: aload 5
      // 91: iload 6
      // 93: aload 0
      // 94: iload 3
      // 95: ifeq d3
      // 98: iload 6
      // 9a: iaload
      // 9b: sipush 19719
      // 9e: ldc2_w 2688688006469125702
      // a1: lload 1
      // a2: lxor
      // a3: invokedynamic g (IJ)I bsm=a/ES.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: if_icmpgt d2
      // ab: goto b8
      // ae: ldc2_w -5235968283625064316
      // b1: lload 1
      // b2: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ES.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: athrow
      // b8: sipush 12146
      // bb: ldc2_w 5307730833493746738
      // be: lload 1
      // bf: lxor
      // c0: invokedynamic g (IJ)I bsm=a/ES.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5: goto d6
      // c8: ldc2_w -5235968283625064316
      // cb: lload 1
      // cc: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ES.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d1: athrow
      // d2: aload 0
      // d3: iload 6
      // d5: iaload
      // d6: iastore
      // d7: iload 3
      // d8: iinc 6 1
      // db: ifne 55
      // de: iload 4
      // e0: ifeq f2
      // e3: aload 5
      // e5: goto f3
      // e8: ldc2_w -5235968283625064316
      // eb: lload 1
      // ec: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ES.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f1: athrow
      // f2: aconst_null
      // f3: areturn
      // try (8 -> 12): 13 a/Pl
      // try (18 -> 22): 23 a/Pl
      // try (21 -> 29): 29 a/Pl
      // try (45 -> 53): 54 a/Pl
      // try (47 -> 59): 60 a/Pl
      // try (69 -> 82): 83 a/Pl
      // try (74 -> 93): 93 a/Pl
      // try (104 -> 108): 108 a/Pl
   }

   public static int S(long param0, int[] param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ES.a J
      // 03: ldc2_w 79915309864794
      // 06: lxor
      // 07: lstore 3
      // 08: lconst_0
      // 09: lstore 6
      // 0b: ldc2_w 1569639920465887213
      // 0e: lload 3
      // 0f: invokedynamic g (JJ)Z bsm=a/ES.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14: aload 2
      // 15: astore 8
      // 17: aload 8
      // 19: arraylength
      // 1a: istore 9
      // 1c: bipush 0
      // 1d: istore 10
      // 1f: istore 5
      // 21: iload 10
      // 23: iload 9
      // 25: if_icmpge 44
      // 28: aload 8
      // 2a: iload 10
      // 2c: iaload
      // 2d: istore 11
      // 2f: lload 6
      // 31: iload 5
      // 33: ifeq 4a
      // 36: iload 11
      // 38: i2l
      // 39: ladd
      // 3a: lstore 6
      // 3c: iload 5
      // 3e: iinc 10 1
      // 41: ifne 21
      // 44: lload 0
      // 45: lload 6
      // 47: invokestatic java/lang/Math.floorMod (JJ)J
      // 4a: lstore 8
      // 4c: bipush 0
      // 4d: istore 10
      // 4f: iload 10
      // 51: aload 2
      // 52: arraylength
      // 53: if_icmpge a0
      // 56: lload 8
      // 58: aload 2
      // 59: iload 10
      // 5b: iaload
      // 5c: i2l
      // 5d: lsub
      // 5e: lstore 8
      // 60: iload 5
      // 62: ifeq 9b
      // 65: lload 8
      // 67: lconst_0
      // 68: lcmp
      // 69: iload 5
      // 6b: ifeq a4
      // 6e: goto 7b
      // 71: ldc2_w 1569553317926754842
      // 74: lload 3
      // 75: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ES.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: ifge 98
      // 7e: goto 8b
      // 81: ldc2_w 1569553317926754842
      // 84: lload 3
      // 85: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ES.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: athrow
      // 8b: iload 10
      // 8d: ireturn
      // 8e: ldc2_w 1569553317926754842
      // 91: lload 3
      // 92: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/ES.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: athrow
      // 98: iinc 10 1
      // 9b: iload 5
      // 9d: ifne 4f
      // a0: aload 2
      // a1: arraylength
      // a2: bipush 1
      // a3: isub
      // a4: ireturn
      // try (51 -> 58): 59 a/Pl
      // try (53 -> 64): 65 a/Pl
      // try (63 -> 71): 71 a/Pl
   }

   public static int v(long var0, int var2, int var3) {
      long var4 = a ^ 1734677098164L;
      boolean var6 = c<"g">(-1430400797446519293L, var4);

      label30: {
         try {
            if (!var6) {
               return var3;
            }

            if (var3 > 0) {
               break label30;
            }
         } catch (Pl var9) {
            throw c<"g">(var9, -1430344436928699404L, var4);
         }

         return 0;
      }

      long var7 = Math.max(1L, var2);
      return (int)(var0 / var7 % var3);
   }

   static {
      a();
      long var11 = a ^ 68807940926079L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[2];
      int var18 = 0;
      String var17 = "qbÃÒÆÊÅôIjî$_\t¹íPà4R\u0099µ½\u0096ï*7²\u008a^\u0098P ¡gN?\u0018]Ë*Þ¿Bæi}ì½¤ö/¬×Ù\u008a5`³¼¢}Ý\u0001ÅþË*\u0081úå\u0095,\u0019Â}\u009bºÔÃ¿Î\"ç-\u0082NQ{{&W\u0014\u009eÓ/¡";
      int var19 = "qbÃÒÆÊÅôIjî$_\t¹íPà4R\u0099µ½\u0096ï*7²\u008a^\u0098P ¡gN?\u0018]Ë*Þ¿Bæi}ì½¤ö/¬×Ù\u008a5`³¼¢}Ý\u0001ÅþË*\u0081úå\u0095,\u0019Â}\u009bºÔÃ¿Î\"ç-\u0082NQ{{&W\u0014\u009eÓ/¡"
         .length();
      char var16 = 16;
      int var15 = -1;

      while (true) {
         byte[] var21 = var13.doFinal(var17.substring(++var15, var15 + var16).getBytes("ISO-8859-1"));
         String var27 = a(var21).intern();
         int var10001 = -1;
         var20[var18++] = var27;
         if ((var15 += var16) >= var19) {
            b = var20;
            c = new ConcurrentHashMap();
            g = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[2];
            int var3 = 0;
            String var4 = "\u001bn\u0006¡iä,ô/\u0081¶Q3Ô[\u009e";
            int var5 = "\u001bn\u0006¡iä,ô/\u0081¶Q3Ô[\u009e".length();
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
               byte var31 = -1;
               var6[var10001] = var10004;
            } while (var2 < var5);

            e = var6;
            f = new ConcurrentHashMap();
            return;
         }

         var16 = var17.charAt(var15);
      }
   }

   private static Throwable a(Throwable var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18290;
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
         throw new RuntimeException("a/ES", var11);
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
         throw new RuntimeException("a/ES" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31764;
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
         throw new RuntimeException("a/ES", var15);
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
         throw new RuntimeException("a/ES" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 14;
         case 1 -> 37;
         case 2 -> 39;
         case 3 -> 44;
         case 4 -> 30;
         case 5 -> 59;
         case 6 -> 47;
         case 7 -> 45;
         case 8 -> 0;
         case 9 -> 24;
         case 10 -> 53;
         case 11 -> 48;
         case 12 -> 52;
         case 13 -> 19;
         case 14 -> 7;
         case 15 -> 8;
         case 16 -> 34;
         case 17 -> 55;
         case 18 -> 36;
         case 19 -> 57;
         case 20 -> 1;
         case 21 -> 4;
         case 22 -> 61;
         case 23 -> 28;
         case 24 -> 50;
         case 25 -> 49;
         case 26 -> 11;
         case 27 -> 23;
         case 28 -> 60;
         case 29 -> 22;
         case 30 -> 9;
         case 31 -> 62;
         case 32 -> 26;
         case 33 -> 20;
         case 34 -> 27;
         case 35 -> 54;
         case 36 -> 43;
         case 37 -> 35;
         case 38 -> 5;
         case 39 -> 13;
         case 40 -> 51;
         case 41 -> 16;
         case 42 -> 32;
         case 43 -> 29;
         case 44 -> 33;
         case 45 -> 17;
         case 46 -> 12;
         case 47 -> 58;
         case 48 -> 56;
         case 49 -> 25;
         case 50 -> 40;
         case 51 -> 2;
         case 52 -> 63;
         case 53 -> 6;
         case 54 -> 10;
         case 55 -> 21;
         case 56 -> 42;
         case 57 -> 18;
         case 58 -> 3;
         case 59 -> 31;
         case 60 -> 38;
         case 61 -> 15;
         case 62 -> 46;
         default -> 41;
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
      h[0] = "\u0003X.-";
      h[1] = "Uf\u001aT\u00042^i\u000b\u001b~6Mh\u001bTH2Z";
      h[2] = "Cy\u0005`";
      h[3] = boolean.class;
      i[3] = "java/lang/Boolean";
      h[4] = "\u0016}vD";
      h[5] = void.class;
      i[5] = "java/lang/Void";
      h[6] = "\u0017)\u0005]~2\u001c&\u0014\u0012\u001f<\u0017-\u0010H";
      h[7] = "lMq\u0015:~8X0\u0019JYW\u0019p\u0017:.m\u0018.N+\u0010";
      h[8] = "\u0014\u0003Y\u0017\u0003l\u001eB[*\u0005\u001dG\u0002ARQxB_P\u0016l$DCB\u0017\t!\u0019R\u0006*";
      h[9] = "\t~\n<\nhJm\u00058:\u007f0<ZyJ3\n=\u0004 [\r";
      h[10] = "\b\u001de^[JK\u000ejZkV1_5\u001b\u001b\u0011\u000b^kB\n/\n\u00146\u001c\u0015MJZhZk";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, ES.class.getClassLoader());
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
            var12 = b(423029074408824L, 0L);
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
            var23 = b(423029074408824L, 0L);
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
            var23 = b(423029074408824L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 224 && var8 != 200 && var8 != 'M' && var8 != 237) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 240) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'g') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 224) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 200) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'M') {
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
         throw new RuntimeException("a/ES" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
