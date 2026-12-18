package a;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.lang.foreign.Arena;
import java.lang.foreign.SymbolLookup;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.AclEntry;
import java.nio.file.attribute.AclEntryPermission;
import java.nio.file.attribute.AclEntryType;
import java.nio.file.attribute.AclFileAttributeView;
import java.nio.file.attribute.PosixFileAttributeView;
import java.nio.file.attribute.PosixFilePermissions;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;
import java.time.Instant;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class Hy {
   private static final Path C;
   private static final Duration s;
   private static final int L;
   private static final Pattern z;
   private static final long a = odd.Gn(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map g;
   private static final long[] h;
   private static final ConcurrentMap i;
   private static final Map j;
   private static final Object[] k = new Object[7];
   private static final String[] l = new String[7];

   public static SymbolLookup B(String var0) {
      long var1 = a ^ 13414010218670L;
      long var3 = var1 ^ 69571364961065L;
      String var5 = System.mapLibraryName(var0);

      try {
         return SymbolLookup.libraryLookup(var5, Arena.global());
      } catch (IllegalArgumentException var9) {
         try {
            return G(new Object[]{var5, var3});
         } catch (IOException var8) {
            throw new UncheckedIOException(var8);
         }
      }
   }

   private static SymbolLookup G(Object[] var0) throws IOException {
      long var1 = (Long)var0[1];
      String var3 = (String)var0[0];
      var1 = a ^ var1;
      long var4 = var1 ^ 120480987479383L;
      long var6 = var1 ^ 62567079835937L;
      long var8 = var1 ^ 97497849496415L;
      long var10 = var1 ^ 62031321006701L;
      long var12 = var1 ^ 15128377582480L;
      byte[] var14 = t(new Object[]{var12, var3});
      byte[] var15 = R(new Object[]{var14, var4});
      Path var16 = C.resolve(HexFormat.of().formatHex(var15, 0, b<"f">(5824, 81244349404823304L ^ var1)));
      Path var17 = var16.resolve(var3);
      g(new Object[]{var17, var14, var6, var15});
      J(new Object[]{var16, var10});
      FileChannel var18 = FileChannel.open(var17, StandardOpenOption.READ);

      SymbolLookup var20;
      try {
         label75: {
            FileLock var19 = var18.lock(0L, c<"l">(11701, 4250254096815223257L ^ var1), true);

            try {
               try {
                  Object[] var10005 = new Object[]{null, null, var14.length, var15};
                  var10005[1] = var8;
                  var10005[0] = var17;
                  if (!E(var10005)) {
                     throw new IOException(var17 + a<"w">(2348, 8512242767697233893L ^ var1));
                  }
               } catch (Throwable var25) {
                  throw d<"ÿ">(var25, -3204775343754719539L, var1);
               }

               var20 = SymbolLookup.libraryLookup(var17, Arena.global());
               if (-2440296572365878369L > var1) {
                  break label75;
               }
            } catch (Throwable var27) {
               if (0L < var1 && var19 != null) {
                  try {
                     var19.close();
                  } catch (Throwable var23) {
                     var27.addSuppressed(var23);
                  }
               }

               throw var27;
            }

            try {
               if (var19 != null) {
                  var19.close();
               }
            } catch (Throwable var24) {
               throw d<"ÿ">(var24, -3204775343754719539L, var1);
            }
         }
      } catch (Throwable var28) {
         if (var1 < 4721796683221187139L && var18 != null) {
            try {
               var18.close();
            } catch (Throwable var22) {
               var28.addSuppressed(var22);
            }
         }

         throw var28;
      }

      try {
         FileChannel var10000 = var18;
         if (var1 > 0L) {
            if (var18 == null) {
               return var20;
            }

            var10000 = var18;
         }

         var10000.close();
         return var20;
      } catch (Throwable var26) {
         throw d<"ÿ">(var26, -3204775343754719539L, var1);
      }
   }

   private static byte[] t(Object[] var0) throws IOException {
      String var1 = (String)var0[1];
      long var2 = (Long)var0[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 33114750263033L;
      String var6 = a<"w">(14196, 4272458185880786443L ^ var2) + a(new Object[]{var4}) + "/" + var1;
      InputStream var7 = Hy.class.getResourceAsStream(var6);

      byte[] var8;
      try {
         try {
            if (var7 == null) {
               throw new IOException(a<"w">(14166, 9010391698315269665L ^ var2) + var6);
            }
         } catch (Throwable var12) {
            throw d<"ÿ">(var12, 8952047248391627127L, var2);
         }

         var8 = var7.readAllBytes();
         if (var2 < 0L) {
            return var8;
         }
      } catch (Throwable var13) {
         if (var2 >= 0L && var7 != null) {
            try {
               var7.close();
            } catch (Throwable var10) {
               var13.addSuppressed(var10);
            }
         }

         throw var13;
      }

      try {
         if (var7 != null) {
            var7.close();
         }
      } catch (Throwable var11) {
         throw d<"ÿ">(var11, 8952047248391627127L, var2);
      }

      return var8;
   }

   private static String a(Object[] param0) {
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
      // 00a: lstore 1
      // 00b: pop
      // 00c: getstatic a/Hy.a J
      // 00f: lload 1
      // 010: lxor
      // 011: lstore 1
      // 012: sipush 25760
      // 015: ldc2_w 5413810484552292101
      // 018: lload 1
      // 019: lxor
      // 01a: invokedynamic w (IJ)Ljava/lang/String; bsm=a/Hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f: ldc_w ""
      // 022: invokestatic java/lang/System.getProperty (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
      // 025: getstatic java/util/Locale.ROOT Ljava/util/Locale;
      // 028: invokevirtual java/lang/String.toLowerCase (Ljava/util/Locale;)Ljava/lang/String;
      // 02b: astore 3
      // 02c: sipush 22533
      // 02f: ldc2_w 1832508815168400319
      // 032: lload 1
      // 033: lxor
      // 034: invokedynamic w (IJ)Ljava/lang/String; bsm=a/Hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: ldc_w ""
      // 03c: invokestatic java/lang/System.getProperty (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
      // 03f: getstatic java/util/Locale.ROOT Ljava/util/Locale;
      // 042: invokevirtual java/lang/String.toLowerCase (Ljava/util/Locale;)Ljava/lang/String;
      // 045: astore 4
      // 047: aload 3
      // 048: sipush 10958
      // 04b: ldc2_w 8855772514459916663
      // 04e: lload 1
      // 04f: lxor
      // 050: invokedynamic w (IJ)Ljava/lang/String; bsm=a/Hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 058: ifne 082
      // 05b: aload 3
      // 05c: sipush 27653
      // 05f: ldc2_w 9191653441801248679
      // 062: lconst_0
      // 063: lload 1
      // 064: lcmp
      // 065: ifge 0a5
      // 068: lload 1
      // 069: lxor
      // 06a: invokedynamic w (IJ)Ljava/lang/String; bsm=a/Hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 072: ifeq 09c
      // 075: goto 082
      // 078: ldc2_w -5841368752453667932
      // 07b: lload 1
      // 07c: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Hy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: sipush 6867
      // 085: ldc2_w 2644022250620627317
      // 088: lload 1
      // 089: lxor
      // 08a: invokedynamic w (IJ)Ljava/lang/String; bsm=a/Hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: goto 0dd
      // 092: ldc2_w -5841368752453667932
      // 095: lload 1
      // 096: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Hy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: aload 3
      // 09d: sipush 8939
      // 0a0: ldc2_w 7216424369689792835
      // 0a3: lload 1
      // 0a4: lxor
      // 0a5: invokedynamic w (IJ)Ljava/lang/String; bsm=a/Hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 0ad: lconst_0
      // 0ae: lload 1
      // 0af: lcmp
      // 0b0: ifge 0d3
      // 0b3: ifeq 0d0
      // 0b6: sipush 1729
      // 0b9: ldc2_w 7445459423050282351
      // 0bc: lload 1
      // 0bd: lxor
      // 0be: invokedynamic w (IJ)Ljava/lang/String; bsm=a/Hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: goto 0dd
      // 0c6: ldc2_w -5841368752453667932
      // 0c9: lload 1
      // 0ca: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Hy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: sipush 17829
      // 0d3: ldc2_w 5874581805862974982
      // 0d6: lload 1
      // 0d7: lxor
      // 0d8: invokedynamic w (IJ)Ljava/lang/String; bsm=a/Hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: astore 5
      // 0df: lconst_1
      // 0e0: lload 1
      // 0e1: aload 4
      // 0e3: astore 7
      // 0e5: bipush -1
      // 0e6: istore 8
      // 0e8: lcmp
      // 0e9: ifgt 1b3
      // 0ec: aload 7
      // 0ee: invokevirtual java/lang/String.hashCode ()I
      // 0f1: lookupswitch 194 4 -1221096139 128 -806050265 92 92926582 43 93084186 164
      // 11c: aload 7
      // 11e: sipush 8699
      // 121: ldc2_w 1218001630172877402
      // 124: lload 1
      // 125: lxor
      // 126: invokedynamic w (IJ)Ljava/lang/String; bsm=a/Hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 12e: lconst_1
      // 12f: lload 1
      // 130: lcmp
      // 131: ifgt 1b5
      // 134: ifeq 1b3
      // 137: goto 144
      // 13a: ldc2_w -5841368752453667932
      // 13d: lload 1
      // 13e: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Hy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: athrow
      // 144: bipush 0
      // 145: istore 8
      // 147: lconst_0
      // 148: lload 1
      // 149: lcmp
      // 14a: iflt 1b3
      // 14d: aload 7
      // 14f: sipush 6461
      // 152: ldc2_w 6228402212021906066
      // 155: lload 1
      // 156: lxor
      // 157: invokedynamic w (IJ)Ljava/lang/String; bsm=a/Hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 15f: lload 1
      // 160: lconst_0
      // 161: lcmp
      // 162: iflt 1b5
      // 165: ifeq 1b3
      // 168: bipush 1
      // 169: istore 8
      // 16b: lload 1
      // 16c: lconst_0
      // 16d: lcmp
      // 16e: ifge 1b3
      // 171: aload 7
      // 173: sipush 6072
      // 176: ldc2_w 8166310009217819651
      // 179: lload 1
      // 17a: lxor
      // 17b: invokedynamic w (IJ)Ljava/lang/String; bsm=a/Hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 183: lload 1
      // 184: lconst_1
      // 185: lcmp
      // 186: iflt 1b5
      // 189: ifeq 1b3
      // 18c: bipush 2
      // 18d: istore 8
      // 18f: lconst_0
      // 190: lload 1
      // 191: lcmp
      // 192: ifle 1b3
      // 195: aload 7
      // 197: sipush 712
      // 19a: ldc2_w 4332911691759399280
      // 19d: lload 1
      // 19e: lxor
      // 19f: invokedynamic w (IJ)Ljava/lang/String; bsm=a/Hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1a7: lconst_0
      // 1a8: lload 1
      // 1a9: lcmp
      // 1aa: ifgt 1b5
      // 1ad: ifeq 1b3
      // 1b0: bipush 3
      // 1b1: istore 8
      // 1b3: iload 8
      // 1b5: lload 1
      // 1b6: lconst_0
      // 1b7: lcmp
      // 1b8: iflt 1db
      // 1bb: tableswitch 71 0 3 29 29 55 55
      // 1d8: sipush 6461
      // 1db: ldc2_w 6228402212021906066
      // 1de: lload 1
      // 1df: lxor
      // 1e0: invokedynamic w (IJ)Ljava/lang/String; bsm=a/Hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: goto 204
      // 1e8: ldc2_w -5841368752453667932
      // 1eb: lload 1
      // 1ec: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Hy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: athrow
      // 1f2: sipush 6072
      // 1f5: ldc2_w 8166310009217819651
      // 1f8: lload 1
      // 1f9: lxor
      // 1fa: invokedynamic w (IJ)Ljava/lang/String; bsm=a/Hy.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ff: goto 204
      // 202: aload 4
      // 204: astore 6
      // 206: aload 5
      // 208: aload 6
      // 20a: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001-\u0001" ]
      // 20f: areturn
      // try (32 -> 52): 53 java/lang/IllegalArgumentException
      // try (40 -> 63): 63 java/lang/IllegalArgumentException
      // try (67 -> 85): 85 java/lang/IllegalArgumentException
      // try (103 -> 118): 119 java/lang/IllegalArgumentException
      // try (179 -> 191): 191 java/lang/IllegalArgumentException
   }

   static void g(Object[] var0) throws IOException {
      Path var1 = (Path)var0[0];
      long var2 = (Long)var0[2];
      byte[] var5 = (byte[])var0[3];
      byte[] var4 = (byte[])var0[1];
      var2 = a ^ var2;
      long var6 = var2 ^ 79466188187927L;
      long var8 = var2 ^ 114130193647416L;
      long var10 = var2 ^ 65758161286740L;

      try {
         Object[] var10005 = new Object[]{null, null, var4.length, var5};
         var10005[1] = var10;
         var10005[0] = var1;
         if (E(var10005)) {
            return;
         }
      } catch (IOException var16) {
         throw d<"ÿ">(var16, 7389627087111748550L, var2);
      }

      Path var12 = Files.createTempFile(Files.createDirectories(var1.getParent()), null, null);

      try {
         y(new Object[]{var12, var8});
         Files.write(var12, var4);
         Files.move(var12, var1, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
      } catch (IOException var15) {
         IOException var13 = var15;

         try {
            F(var6, var12);
            Object[] var18 = new Object[]{null, null, var4.length, var5};
            var18[1] = var10;
            var18[0] = var1;
            if (!E(var18)) {
               throw var13;
            }
         } catch (IOException var14) {
            throw d<"ÿ">(var14, 7389627087111748550L, var2);
         }
      }
   }

   static void J(Object[] var0) {
      long var2 = (Long)var0[1];
      Path var1 = (Path)var0[0];
      var2 = a ^ var2;
      int var4 = (int)((var2 ^ 38896702617530L) >>> 32);
      long var5 = (var2 ^ 38896702617530L) << 32 >>> 32;
      long var7 = var2 ^ 80038521262683L;
      Instant var9 = Instant.now().minus(s);

      try {
         Stream var10 = Files.list(var1.getParent());

         try {
            var10.filter(var4x -> {
               long var5x = ((long)var4 << 32 | var5 << 32 >>> 32) ^ a;
               int var7x = d<"ÿ">(2761179206826030207L, var5x);

               try {
                  boolean var10000 = var4x.equals(var1);
                  if (var7x == 0) {
                     return var10000;
                  }

                  if (!var10000) {
                     return true;
                  }
               } catch (IllegalArgumentException var8) {
                  throw d<"ÿ">(var8, 2761061470638652186L, var5x);
               }

               return false;
            }).filter(var0x -> z.matcher(var0x.getFileName().toString()).matches()).filter(var1x -> P(new Object[]{var1x, var9})).forEach(Hy::F);
         } catch (Throwable var14) {
            if (1L < var2 && var10 != null) {
               try {
                  var10.close();
               } catch (Throwable var13) {
                  var14.addSuppressed(var13);
               }
            }

            throw var14;
         }

         if (var10 != null) {
            var10.close();
         }
      } catch (IOException var15) {
      }
   }

   private static void F(long var0, Path var2) {
      var0 = a ^ var0;

      try {
         if (Files.isDirectory(var2)) {
            Stream var3 = Files.list(var2);

            try {
               for (Path var5 : var3.toList()) {
                  Files.deleteIfExists(var5);
                  if (var0 < 1L || 1L >= var0) {
                     break;
                  }
               }
            } catch (Throwable var8) {
               if (var0 >= 0L && var3 != null) {
                  try {
                     var3.close();
                  } catch (Throwable var6) {
                     var8.addSuppressed(var6);
                  }
               }

               throw var8;
            }

            try {
               label41: {
                  Stream var10000 = var3;
                  if (var0 > 0L) {
                     if (var3 == null) {
                        break label41;
                     }

                     var10000 = var3;
                  }

                  var10000.close();
               }
            } catch (Throwable var7) {
               throw d<"ÿ">(var7, -8957614113598759173L, var0);
            }
         }

         Files.deleteIfExists(var2);
      } catch (IOException var9) {
      }
   }

   private static void y(Object[] var0) {
      Path var3 = (Path)var0[0];
      long var1 = (Long)var0[1];
      var1 = a ^ var1;

      try {
         AclFileAttributeView var4 = Files.getFileAttributeView(var3, AclFileAttributeView.class);
         if (var4 != null) {
            var4.setAcl(
               List.of(
                  AclEntry.newBuilder()
                     .setType(AclEntryType.ALLOW)
                     .setPrincipal(var4.getOwner())
                     .setPermissions(EnumSet.allOf(AclEntryPermission.class))
                     .build()
               )
            );
            return;
         }

         PosixFileAttributeView var5 = Files.getFileAttributeView(var3, PosixFileAttributeView.class);
         if (var1 >= 1L) {
            try {
               if (var5 != null) {
                  var5.setPermissions(PosixFilePermissions.fromString(a<"w">(9187, 4930667225470473016L ^ var1)));
               }
            } catch (IOException var6) {
               throw d<"ÿ">(var6, 3287353844285452500L, var1);
            }
         }
      } catch (IOException | RuntimeException var7) {
      }
   }

   private static boolean P(Object[] var0) {
      try {
         return Files.getLastModifiedTime((Path)var0[0]).toInstant().isBefore((Instant)var0[1]);
      } catch (IOException var4) {
         return false;
      }
   }

   private static boolean E(Object[] param0) {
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
      // 0a: lstore 1
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/nio/file/Path
      // 11: astore 5
      // 13: dup
      // 14: bipush 2
      // 15: aaload
      // 16: checkcast java/lang/Integer
      // 19: invokevirtual java/lang/Integer.intValue ()I
      // 1c: istore 4
      // 1e: pop
      // 1f: getstatic a/Hy.a J
      // 22: lload 1
      // 23: lxor
      // 24: lstore 1
      // 25: lload 1
      // 26: dup2
      // 27: ldc2_w 121747848081954
      // 2a: lxor
      // 2b: lstore 6
      // 2d: pop2
      // 2e: aload 5
      // 30: invokestatic java/nio/file/Files.size (Ljava/nio/file/Path;)J
      // 33: iload 4
      // 35: i2l
      // 36: lcmp
      // 37: ifne 7d
      // 3a: aload 5
      // 3c: invokestatic java/nio/file/Files.readAllBytes (Ljava/nio/file/Path;)[B
      // 3f: lload 6
      // 41: bipush 2
      // 42: anewarray 4
      // 45: dup_x2
      // 46: dup_x2
      // 47: pop
      // 48: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4b: bipush 1
      // 4c: swap
      // 4d: aastore
      // 4e: dup_x1
      // 4f: swap
      // 50: bipush 0
      // 51: swap
      // 52: aastore
      // 53: invokestatic a/Hy.R ([Ljava/lang/Object;)[B
      // 56: aload 0
      // 57: bipush 3
      // 58: aaload
      // 59: checkcast [B
      // 5c: invokestatic java/security/MessageDigest.isEqual ([B[B)Z
      // 5f: ifeq 7d
      // 62: goto 6f
      // 65: ldc2_w -7137261044961345096
      // 68: lload 1
      // 69: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Hy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: bipush 1
      // 70: goto 7e
      // 73: ldc2_w -7137261044961345096
      // 76: lload 1
      // 77: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Hy.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: bipush 0
      // 7e: ireturn
      // 7f: astore 8
      // 81: bipush 0
      // 82: ireturn
      // try (35 -> 66): 66 java/io/IOException
      // try (29 -> 59): 60 java/io/IOException
      // try (29 -> 71): 72 java/io/IOException
   }

   private static byte[] R(Object[] var0) {
      long var2 = (Long)var0[1];
      var2 = a ^ var2;

      try {
         return MessageDigest.getInstance(a<"w">(23141, 2763912880668386780L ^ var2)).digest((byte[])var0[0]);
      } catch (NoSuchAlgorithmException var5) {
         throw new IllegalStateException(var5);
      }
   }

   static {
      long var31 = a ^ 93772179904894L;
      a();
      Cipher var22;
      Cipher var10000 = var22 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var23 = 1; var23 < 8; var23++) {
         var10003[var23] = (byte)(var31 << var23 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var29 = new String[20];
      int var27 = 0;
      String var26 = "ö\u0081J3L\u001e\u0081®!\u0012\u0082\u008fxþ/g \u0003â\u0090|\u0006\u0093qÔ\u001c\n\u0093¶:NéåÛÄT\u0080\u000b\n\\Ýì!±£ü+\u000f¶\u0010û\u0098\u001cø\u001e*ârrå\u0011\u00ad\u0012]!¼ TñÓÇ¤=Zveb\u0086BY\n\u0006\u0011«L\u0097=s\u0096.°{\u008fw°8\u009eÌ\u0011 \u008b\u0092Z\u000eC\u0098Þ\u007f\u0012þ\u0007\u0082é\u0014ò¢4eÙtFp@`\u0013³IbÉ8\u0000]\u0010YR\u0014KK.¶ÁÂ\u0014\f}\u0085\f[\n\u0010]u?÷(\u008d·¦ÙJ*ýÓÄX\u0090\u0010üÏÄ,ì\u0083Øa\u0097\u008d®o±¡±Q@ü¥\u0087Ñïi#\r]\u008fóðÀÉùf0 åµ\u0011oÚ\u009c'îà±Åí[û=\u0096y\u0001\u007fWÉ#u{È\u009aÊ2-(Õï;±á¾gªVä\r<ødYD\u0010M\u0011/¾j¾z,Ì¾\u0098¹b\u00adï©\u0010eü:\u001c\u0002\u001dReçñ@n\u0010\u0004m\u0093\u0010%2\u0081½Kä\u0081ù\u009c$\u0092]ñÌñw83¥ú1Ñ¦\u008bþ\u0083ïÁz%\u0085âü¥y>2û2{;FÕù»¹ÒV®F\\x\u0093óêVÐ\u00824uX\u0017«\u0019\u0005`Kfuo\u008aIÑ\u0010\u0088\u008fMOkØ\u0093\u0000$úm³\u000b\u0000ÉB\u0010ò\u0085|\u0098w\u0085¬\nË\u0005Íþß\u0090\u001c3\u0018\u0011\u0085TSÅ|\u0094\u0092¡.½\u0090?\u008d{¹\u0005\u009d\u008c\u00005\u001cl\u008c\u0010§ù \u008eÌ\u0098\u000fkO\u0087<\u000eOÛM\u001c\u0010¸\u0096\u0094Ð×¨yß\u009d\u000f:\u0004´Å\\á";
      int var28 = "ö\u0081J3L\u001e\u0081®!\u0012\u0082\u008fxþ/g \u0003â\u0090|\u0006\u0093qÔ\u001c\n\u0093¶:NéåÛÄT\u0080\u000b\n\\Ýì!±£ü+\u000f¶\u0010û\u0098\u001cø\u001e*ârrå\u0011\u00ad\u0012]!¼ TñÓÇ¤=Zveb\u0086BY\n\u0006\u0011«L\u0097=s\u0096.°{\u008fw°8\u009eÌ\u0011 \u008b\u0092Z\u000eC\u0098Þ\u007f\u0012þ\u0007\u0082é\u0014ò¢4eÙtFp@`\u0013³IbÉ8\u0000]\u0010YR\u0014KK.¶ÁÂ\u0014\f}\u0085\f[\n\u0010]u?÷(\u008d·¦ÙJ*ýÓÄX\u0090\u0010üÏÄ,ì\u0083Øa\u0097\u008d®o±¡±Q@ü¥\u0087Ñïi#\r]\u008fóðÀÉùf0 åµ\u0011oÚ\u009c'îà±Åí[û=\u0096y\u0001\u007fWÉ#u{È\u009aÊ2-(Õï;±á¾gªVä\r<ødYD\u0010M\u0011/¾j¾z,Ì¾\u0098¹b\u00adï©\u0010eü:\u001c\u0002\u001dReçñ@n\u0010\u0004m\u0093\u0010%2\u0081½Kä\u0081ù\u009c$\u0092]ñÌñw83¥ú1Ñ¦\u008bþ\u0083ïÁz%\u0085âü¥y>2û2{;FÕù»¹ÒV®F\\x\u0093óêVÐ\u00824uX\u0017«\u0019\u0005`Kfuo\u008aIÑ\u0010\u0088\u008fMOkØ\u0093\u0000$úm³\u000b\u0000ÉB\u0010ò\u0085|\u0098w\u0085¬\nË\u0005Íþß\u0090\u001c3\u0018\u0011\u0085TSÅ|\u0094\u0092¡.½\u0090?\u008d{¹\u0005\u009d\u008c\u00005\u001cl\u008c\u0010§ù \u008eÌ\u0098\u000fkO\u0087<\u000eOÛM\u001c\u0010¸\u0096\u0094Ð×¨yß\u009d\u000f:\u0004´Å\\á"
         .length();
      char var25 = 16;
      int var34 = -1;

      label64:
      while (true) {
         String var35 = var26.substring(++var34, var34 + var25);
         int var10001 = -1;

         while (true) {
            byte[] var30 = var22.doFinal(var35.getBytes("ISO-8859-1"));
            String var47 = a(var30).intern();
            switch (var10001) {
               case 0:
                  var29[var27++] = var47;
                  if ((var34 += var25) >= var28) {
                     b = var29;
                     c = new ConcurrentHashMap();
                     g = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var31 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[2];
                     int var14 = 0;
                     String var15 = "`ú\u007f\u0093à\u0004<ª®ê[>\u0019\u0097\u0082\u0002";
                     int var16 = "`ú\u007f\u0093à\u0004<ª®ê[>\u0019\u0097\u0082\u0002".length();
                     byte var13 = 0;

                     do {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        var10001 = var14++;
                        long var19 = (var18[0] & 255L) << 56
                           | (var18[1] & 255L) << 48
                           | (var18[2] & 255L) << 40
                           | (var18[3] & 255L) << 32
                           | (var18[4] & 255L) << 24
                           | (var18[5] & 255L) << 16
                           | (var18[6] & 255L) << 8
                           | var18[7] & 255L;
                        byte[] var21 = var11.doFinal(
                           new byte[]{
                              (byte)(var19 >>> 56),
                              (byte)(var19 >>> 48),
                              (byte)(var19 >>> 40),
                              (byte)(var19 >>> 32),
                              (byte)(var19 >>> 24),
                              (byte)(var19 >>> 16),
                              (byte)(var19 >>> 8),
                              (byte)var19
                           }
                        );
                        long var10004 = (var21[0] & 255L) << 56
                           | (var21[1] & 255L) << 48
                           | (var21[2] & 255L) << 40
                           | (var21[3] & 255L) << 32
                           | (var21[4] & 255L) << 24
                           | (var21[5] & 255L) << 16
                           | (var21[6] & 255L) << 8
                           | var21[7] & 255L;
                        byte var53 = -1;
                        var17[var10001] = var10004;
                     } while (var13 < var16);

                     e = var17;
                     f = new ConcurrentHashMap();
                     L = b<"f">(29773, var31 ^ 5413960648233278295L);
                     j = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var31 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "]Å\u0082q\u0089ZÔî,Ñ\u0004Pa³\u0019?";
                     int var5 = "]Å\u0082q\u0089ZÔî,Ñ\u0004Pa³\u0019?".length();
                     byte var2 = 0;

                     do {
                        int var44 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var44, var2).getBytes("ISO-8859-1");
                        var44 = var3++;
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
                        long var56 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var55 = -1;
                        var6[var44] = var56;
                     } while (var2 < var5);

                     h = var6;
                     i = new ConcurrentHashMap();
                     C = Path.of(System.getProperty(a<"w">(24836, 736793141783898393L ^ var31)), a<"w">(16304, 6035847546703443872L ^ var31));
                     s = Duration.ofHours(c<"l">(28155, 6812724961966176069L ^ var31));
                     z = Pattern.compile(a<"w">(396, 8897024067659942303L ^ var31));
                     return;
                  }

                  var25 = var26.charAt(var34);
                  break;
               default:
                  var29[var27++] = var47;
                  if ((var34 += var25) < var28) {
                     var25 = var26.charAt(var34);
                     continue label64;
                  }

                  var26 = "\u009cÓv\u008c1\u008dÜ\u000b!8¬C±[vÎ\u0010Q£±Ë¡&ÿÄ¥j\u0095+æ\u0084Ís";
                  var28 = "\u009cÓv\u008c1\u008dÜ\u000b!8¬C±[vÎ\u0010Q£±Ë¡&ÿÄ¥j\u0095+æ\u0084Ís".length();
                  var25 = 16;
                  var34 = -1;
            }

            var35 = var26.substring(++var34, var34 + var25);
            var10001 = 0;
         }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7494;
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
         throw new RuntimeException("a/Hy", var11);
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
         throw new RuntimeException("a/Hy" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31311;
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
         throw new RuntimeException("a/Hy", var15);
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
         throw new RuntimeException("a/Hy" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 4075;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = i.get(var14);
      if (var10000 != null) {
         return (Long)var10000;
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
      long var5 = h[var3];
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
      Object[] var9 = (Object[])j.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            j.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Hy", var15);
      }

      long var16 = (var10[0] & 255L) << 56
         | (var10[1] & 255L) << 48
         | (var10[2] & 255L) << 40
         | (var10[3] & 255L) << 32
         | (var10[4] & 255L) << 24
         | (var10[5] & 255L) << 16
         | (var10[6] & 255L) << 8
         | var10[7] & 255L;
      Long var17 = var16;
      var10000 = i.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Long)var10000;
   }

   private static long a(int var0, long var1, long var3, int var5, long var6) {
      if (var0 == var5 && var1 == var6) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static long c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = c(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Hy" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      }

      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 33;
         case 1 -> 10;
         case 2 -> 39;
         case 3 -> 5;
         case 4 -> 48;
         case 5 -> 44;
         case 6 -> 56;
         case 7 -> 22;
         case 8 -> 37;
         case 9 -> 9;
         case 10 -> 31;
         case 11 -> 4;
         case 12 -> 59;
         case 13 -> 14;
         case 14 -> 29;
         case 15 -> 27;
         case 16 -> 16;
         case 17 -> 24;
         case 18 -> 19;
         case 19 -> 40;
         case 20 -> 1;
         case 21 -> 11;
         case 22 -> 38;
         case 23 -> 53;
         case 24 -> 0;
         case 25 -> 45;
         case 26 -> 49;
         case 27 -> 47;
         case 28 -> 51;
         case 29 -> 25;
         case 30 -> 50;
         case 31 -> 41;
         case 32 -> 52;
         case 33 -> 61;
         case 34 -> 54;
         case 35 -> 30;
         case 36 -> 2;
         case 37 -> 18;
         case 38 -> 36;
         case 39 -> 17;
         case 40 -> 43;
         case 41 -> 6;
         case 42 -> 21;
         case 43 -> 7;
         case 44 -> 28;
         case 45 -> 46;
         case 46 -> 63;
         case 47 -> 15;
         case 48 -> 8;
         case 49 -> 32;
         case 50 -> 26;
         case 51 -> 60;
         case 52 -> 12;
         case 53 -> 13;
         case 54 -> 23;
         case 55 -> 34;
         case 56 -> 58;
         case 57 -> 42;
         case 58 -> 62;
         case 59 -> 57;
         case 60 -> 20;
         case 61 -> 55;
         case 62 -> 3;
         default -> 35;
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

      l[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      k[0] = "Dp}g";
      k[1] = "\u0001\u0010,b\u0006!\n\u001f=-|%\u0019\u001e-bJ!\u000e";
      k[2] = "}=k_";
      k[3] = int.class;
      l[3] = "java/lang/Integer";
      k[4] = "v9V)H_}6Gf)Qv=C<";
      k[5] = "A>D|<u\u00149FCh\u0011\u0017j]rljL D;\u0001(\u0014)\u0015.zs^0\\C";
      k[6] = "E3\u00155\u000b\u0017C6\r9o#\u007f1Rx\u000b\u001dOm\u00120\u0017z";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4], false, Hy.class.getClassLoader());
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            k[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  k[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(287205089392701L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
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
            k[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(287205089392701L, 0L);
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
                  k[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(287205089392701L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'r' && var8 != 'L' && var8 != 'E' && var8 != 230) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 195) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 255) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'r') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'L') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'E') {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Hy" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
