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

public class Pd extends PC<c_> {
   public static final Pd y;
   private static final long a = odd.dF(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map h;
   private static final Object[] i = new Object[7];
   private static final String[] k = new String[7];

   private Pd(long var1) {
      var1 = a ^ var1;
      String var10003 = a<"f">(30713, 3075889261778956096L ^ var1);
      CNr[] var10004 = new CNr[b<"b">(3304, 38297681934753887L ^ var1)];
      var10004[0] = new CNr(a<"f">(14608, 6330747092604887463L ^ var1), new lR(f9.g, null, false), true);
      var10004[1] = new CNr(a<"f">(7726, 3719094365552707228L ^ var1), new lR(f9.q, null, false), true);
      var10004[2] = new CNr(a<"f">(26361, 246087535294021187L ^ var1), new lR(f9.g, null, false), true);
      var10004[3] = new CNr(a<"f">(11110, 6848397124027167703L ^ var1), new lR(f9.K, null, false), true);
      var10004[4] = new CNr(a<"f">(19413, 960331714465157987L ^ var1), new lR(f9.q, null, false), true);
      var10004[5] = new CNr(a<"f">(11719, 4755014445342471540L ^ var1), new lR(f9.U, null, false), true);
      var10004[b<"b">(24247, 3511020836358156807L ^ var1)] = new CNr(a<"f">(275, 4571891057835678119L ^ var1), new lR(f9.q, null, false), true);
      var10004[b<"b">(26931, 1731679323458717058L ^ var1)] = new CNr(a<"f">(21249, 3092314423899802558L ^ var1), new lR(f9.K, null, false), true);
      var10004[b<"b">(15300, 2017965152939906935L ^ var1)] = new CNr(
         a<"f">(31656, 6159688281868362518L ^ var1), new lR(f9.c, a<"f">(31680, 4575321841300202360L ^ var1), false), false
      );
      var10004[b<"b">(20332, 3107111085556851674L ^ var1)] = new CNr(a<"f">(1883, 3950461600243228651L ^ var1), new lR(f9.g, null, false), true);
      var10004[b<"b">(3425, 6623252637730480595L ^ var1)] = new CNr(a<"f">(11450, 1387302819881333775L ^ var1), new lR(f9.q, null, false), true);
      super(
         new ma(
            var10003,
            List.of(var10004),
            List.of(new Fn(a<"f">(28406, 851787684539135565L ^ var1), List.of(new lR(f9.B, a<"f">(31680, 4575321841300202360L ^ var1), false)))),
            List.of()
         ),
         c_.class
      );
   }

   @Override
   public List<_A<?>> s() {
      return List.of(_W.H);
   }

   public HQ n(c_ var1, int var2) {
      try {
         switch (var2) {
            case 0:
               return var1.h;
            case 1:
               return var1.F;
            case 2:
               return var1.Q;
            case 3:
               return var1.H;
            case 4:
               return var1.c;
            case 5:
               return var1.A;
            case 6:
               return var1.O;
            case 7:
               return var1.g;
            case 8:
               return var1.n;
            case 9:
               return var1.w;
            case 10:
               return var1.x;
            default:
               throw this.b(var2);
         }
      } catch (Pl var3) {
         throw a(var3);
      }
   }

   public void M(c_ param1, int param2, DA param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Pd.a J
      // 03: ldc2_w 78679274576293
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -7059797967991462736
      // 0c: lload 4
      // 0e: invokedynamic x (JJ)Z bsm=a/Pd.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: istore 6
      // 15: iload 2
      // 16: lookupswitch 60 1 0 18
      // 28: aload 1
      // 29: aload 3
      // 2a: bipush 0
      // 2b: invokeinterface a/DA.U (I)Ljava/lang/Object; 2
      // 30: checkcast a/M0
      // 33: bipush 1
      // 34: anewarray 214
      // 37: dup_x1
      // 38: swap
      // 39: bipush 0
      // 3a: swap
      // 3b: aastore
      // 3c: invokevirtual a/c_.B ([Ljava/lang/Object;)V
      // 3f: iload 6
      // 41: ifne 63
      // 44: goto 52
      // 47: ldc2_w -7059842325772801983
      // 4a: lload 4
      // 4c: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/Pd.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: aload 0
      // 53: iload 2
      // 54: invokevirtual a/Pd.F (I)Ljava/lang/IndexOutOfBoundsException;
      // 57: athrow
      // 58: ldc2_w -7059842325772801983
      // 5b: lload 4
      // 5d: invokedynamic x (Ljava/lang/Object;JJ)La/Pl; bsm=a/Pd.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: return
      // try (8 -> 25): 26 a/Pl
      // try (10 -> 34): 34 a/Pl
   }

   public Object V(c_ var1, int var2) {
      throw this.P(var2);
   }

   static {
      long var20 = a ^ 88652882044256L;
      long var22 = var20 ^ 38666372300804L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[14];
      int var16 = 0;
      String var15 = "K;¬\u001c·Ásèd\u000fe\u000e\u0000\u0018¸<83\u0013?\u001bgóSÅjÈãU|Gl\u0010d^Á\u0010§\u0013Ò%EQó\u0084\\!ûQ\u0010Z\u000b\u008dF\rmû\u0083íÐ\u009ccãÜ\u0093Æ\u0010íh_l\u0097\u00885ý|\u0088dÀ\u0085\u001bð¸\u0010\u0089\u009eêá\u0097s+~½És¸dC\u0012\u0005\u0010^ä\u0095¦\u0091\u001c\u0000â\u000f\u001a\u0000i\u0099\u0096\u0019_\u0010ê\n;\u00065Àê\u0088¶×âOÍt\u009e\u008d\u0010ÙÂê\u001b§\u000emàQWÑéF£X}\u0010 bs¾\u0098t+ë?\u00ad²ì\u0013ù\u0003â\u0010Þw¸Ì J©\u001d¾xL$Ø¢i5\u0010¸\u009eµÏ:0íÏ(þ\u0092µ\u001fÕ\u0095O(éQ\u0087*|%S\u0017?Òý/\u000e²oàL\u0013\u0081n}Ö0G\\rn\u008d\u0088åßr*\u000b\u001anî§Ï2";
      int var17 = "K;¬\u001c·Ásèd\u000fe\u000e\u0000\u0018¸<83\u0013?\u001bgóSÅjÈãU|Gl\u0010d^Á\u0010§\u0013Ò%EQó\u0084\\!ûQ\u0010Z\u000b\u008dF\rmû\u0083íÐ\u009ccãÜ\u0093Æ\u0010íh_l\u0097\u00885ý|\u0088dÀ\u0085\u001bð¸\u0010\u0089\u009eêá\u0097s+~½És¸dC\u0012\u0005\u0010^ä\u0095¦\u0091\u001c\u0000â\u000f\u001a\u0000i\u0099\u0096\u0019_\u0010ê\n;\u00065Àê\u0088¶×âOÍt\u009e\u008d\u0010ÙÂê\u001b§\u000emàQWÑéF£X}\u0010 bs¾\u0098t+ë?\u00ad²ì\u0013ù\u0003â\u0010Þw¸Ì J©\u001d¾xL$Ø¢i5\u0010¸\u009eµÏ:0íÏ(þ\u0092µ\u001fÕ\u0095O(éQ\u0087*|%S\u0017?Òý/\u000e²oàL\u0013\u0081n}Ö0G\\rn\u008d\u0088åßr*\u000b\u001anî§Ï2"
         .length();
      char var14 = ' ';
      int var26 = -1;

      label54:
      while (true) {
         String var27 = var15.substring(++var26, var26 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var27.getBytes("ISO-8859-1"));
            String var38 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var38;
                  if ((var26 += var14) >= var17) {
                     b = var18;
                     c = new ConcurrentHashMap();
                     h = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[6];
                     int var3 = 0;
                     String var4 = "Kh\u0097<\u0097\u0001\u0089>Ø\u0012\u001b-\u0097õÃ@<KÄ\u001fTÁÏÆ×ÐL¦Ð\u009a\u0095\u0087";
                     int var5 = "Kh\u0097<\u0097\u0001\u0089>Ø\u0012\u001b-\u0097õÃ@<KÄ\u001fTÁÏÆ×ÐL¦Ð\u009a\u0095\u0087".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var30 = var6;
                        var10001 = var3++;
                        long var42 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var45 = -1;

                        while (true) {
                           long var8 = var42;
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
                           long var47 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var45) {
                              case 0:
                                 var30[var10001] = var47;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new ConcurrentHashMap();
                                    y = new Pd(var22);
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "i\u0012I7ê¾{3d[!jvàÈ\u0087";
                                 var5 = "i\u0012I7ê¾{3d[!jvàÈ\u0087".length();
                                 var2 = 0;
                           }

                           byte var36 = var2;
                           var2 += 8;
                           var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                           var30 = var6;
                           var10001 = var3++;
                           var42 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var45 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var26);
                  break;
               default:
                  var18[var16++] = var38;
                  if ((var26 += var14) < var17) {
                     var14 = var15.charAt(var26);
                     continue label54;
                  }

                  var15 = "[$Ô®cH¯jõh+ôñ\u000f£a\u0010\u0011N\u001cÜ\u00884\u001dZ\u0097&t\u001aàb;C";
                  var17 = "[$Ô®cH¯jõh+ôñ\u000f£a\u0010\u0011N\u001cÜ\u00884\u001dZ\u0097&t\u001aàb;C".length();
                  var14 = 16;
                  var26 = -1;
            }

            var27 = var15.substring(++var26, var26 + var14);
            var10001 = 0;
         }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 15830;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])e.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/Pd", var11);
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
         throw new RuntimeException("a/Pd" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2519;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = g.get(var14);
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
      long var5 = f[var3];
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
      Object[] var9 = (Object[])h.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            h.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Pd", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = g.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/Pd" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 58;
         case 1 -> 43;
         case 2 -> 7;
         case 3 -> 5;
         case 4 -> 0;
         case 5 -> 51;
         case 6 -> 23;
         case 7 -> 29;
         case 8 -> 28;
         case 9 -> 53;
         case 10 -> 49;
         case 11 -> 35;
         case 12 -> 21;
         case 13 -> 26;
         case 14 -> 52;
         case 15 -> 56;
         case 16 -> 22;
         case 17 -> 8;
         case 18 -> 57;
         case 19 -> 48;
         case 20 -> 1;
         case 21 -> 27;
         case 22 -> 42;
         case 23 -> 20;
         case 24 -> 47;
         case 25 -> 55;
         case 26 -> 14;
         case 27 -> 63;
         case 28 -> 2;
         case 29 -> 6;
         case 30 -> 37;
         case 31 -> 41;
         case 32 -> 33;
         case 33 -> 25;
         case 34 -> 4;
         case 35 -> 13;
         case 36 -> 40;
         case 37 -> 54;
         case 38 -> 24;
         case 39 -> 30;
         case 40 -> 15;
         case 41 -> 17;
         case 42 -> 9;
         case 43 -> 50;
         case 44 -> 38;
         case 45 -> 19;
         case 46 -> 61;
         case 47 -> 12;
         case 48 -> 31;
         case 49 -> 32;
         case 50 -> 44;
         case 51 -> 46;
         case 52 -> 16;
         case 53 -> 3;
         case 54 -> 10;
         case 55 -> 36;
         case 56 -> 45;
         case 57 -> 11;
         case 58 -> 62;
         case 59 -> 34;
         case 60 -> 39;
         case 61 -> 59;
         case 62 -> 60;
         default -> 18;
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

      k[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      i[0] = "DqC/";
      i[1] = ";Gm\u0011";
      i[2] = "+\u0005c|";
      i[3] = boolean.class;
      k[3] = "java/lang/Boolean";
      i[4] = "[D\u0000`\u001e*PK\u0011/\u007f$[@\u0015u";
      i[5] = "\u001b\u0010\u0019w&\u000eG\u001b_\u0005?0[\u001f\u0000<;A\u001a\u000b]\u0005-YGO\ntlM\u001av";
      i[6] = "[\t|E<\u007f\u0000Y X\\pb\\cD>!\u001f\u0014y_2\u001e";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, Pd.class.getClassLoader());
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            i[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  i[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(336672309224155L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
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
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(336672309224155L, 0L);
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
                  i[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(336672309224155L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 244 && var8 != 221 && var8 != 250 && var8 != 'e') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 219) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'x') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 244) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 221) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 250) {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Pd" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
