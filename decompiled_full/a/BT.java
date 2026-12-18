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
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import lombok.Generated;
import org.jspecify.annotations.Nullable;

public class BT {
   private bN z;
   private bN x;
   private @Nullable bN B;
   private static AY[] K;
   private static final long a = odd.fE(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[15];
   private static final String[] f = new String[15];

   public BT(boolean var1) {
      this(null, var1);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public BT(xr var1, boolean var2) {
      long var3;
      label30: {
         label29: {
            var3 = a ^ 21539493049850L;
            int[] var5 = b<"U">(-977533334528819086L, var3);
            super();
            if (var5 == null) {
               try {
                  if (!var2) {
                     break label29;
                  }

                  this.e(var1);
               } catch (Pl var9) {
                  throw b<"U">(var9, -977604765608516016L, var3);
               }
            }

            try {
               if (var5 == null) {
                  break label30;
               }
            } catch (Pl var8) {
               throw b<"U">(var8, -977604765608516016L, var3);
            }
         }

         try {
            this.E(var1);
         } catch (Pl var7) {
            throw b<"U">(var7, -977604765608516016L, var3);
         }
      }

      try {
         ;
      } catch (Pl var6) {
         throw b<"U">(var6, -977604765608516016L, var3);
      }
   }

   public AY[] U() {
      try {
         if (this.B == null) {
            return new AY[]{this.z, this.x};
         }
      } catch (Pl var1) {
         throw a(var1);
      }

      return new AY[]{this.z, this.x, this.B};
   }

   public void E(xr var1) {
      long var2 = a ^ 7519558212935L;
      int[] var10004 = new int[a<"u">(24917, 6577582957933427035L ^ var2)];
      var10004[0] = a<"u">(3772, 7296247228348733099L ^ var2);
      var10004[1] = a<"u">(4310, 8914203964814198995L ^ var2);
      var10004[2] = a<"u">(22899, 1085904448280150368L ^ var2);
      var10004[3] = a<"u">(22899, 1085904448280150368L ^ var2);
      var10004[4] = a<"u">(25184, 501432888763349631L ^ var2);
      var10004[5] = a<"u">(30820, 880213943494828157L ^ var2);
      var10004[a<"u">(26016, 6157528697852755366L ^ var2)] = a<"u">(1773, 4365980613052866297L ^ var2);
      var10004[a<"u">(25016, 6731350181448284602L ^ var2)] = a<"u">(6371, 169797209428197627L ^ var2);
      var10004[a<"u">(10636, 703267045917864320L ^ var2)] = a<"u">(22088, 6701716195056012864L ^ var2);
      var10004[a<"u">(31450, 2320755640700560071L ^ var2)] = a<"u">(29599, 4175720819630631829L ^ var2);
      this.z = new bN(var1, N9.N(var10004)).N(0.01).j(1.0).B(4.0).F(3.0);
      var10004 = new int[a<"u">(17029, 4650339816568806047L ^ var2)];
      var10004[0] = a<"u">(3772, 7296247228348733099L ^ var2);
      var10004[1] = a<"u">(4310, 8914203964814198995L ^ var2);
      var10004[2] = a<"u">(22899, 1085904448280150368L ^ var2);
      var10004[3] = a<"u">(22899, 1085904448280150368L ^ var2);
      var10004[4] = a<"u">(25184, 501432888763349631L ^ var2);
      var10004[5] = a<"u">(30820, 880213943494828157L ^ var2);
      var10004[a<"u">(26016, 6157528697852755366L ^ var2)] = a<"u">(12121, 6885559988472231774L ^ var2);
      var10004[a<"u">(25016, 6731350181448284602L ^ var2)] = a<"u">(25184, 501432888763349631L ^ var2);
      var10004[a<"u">(10636, 703267045917864320L ^ var2)] = a<"u">(22899, 1085904448280150368L ^ var2);
      var10004[a<"u">(31450, 2320755640700560071L ^ var2)] = a<"u">(4194, 7573872358366480489L ^ var2);
      var10004[a<"u">(24917, 6577582957933427035L ^ var2)] = a<"u">(4468, 4661493172627179901L ^ var2);
      var10004[a<"u">(11663, 4681405567413040527L ^ var2)] = a<"u">(6005, 9199466518226636660L ^ var2);
      this.x = new bN(var1, N9.N(var10004)).N(1.0).j(1.0).B(5.0).F(5.0);
   }

   public void e(xr var1) {
      long var2 = a ^ 105412797734960L;
      b<"U">(2856785010907108792L, var2);
      int[] var10005 = new int[a<"u">(24917, 6577540036383556652L ^ var2)];
      var10005[0] = a<"u">(3772, 7296151611718642652L ^ var2);
      var10005[1] = a<"u">(4310, 8914246882489054628L ^ var2);
      var10005[2] = a<"u">(22899, 1085844003515333655L ^ var2);
      var10005[3] = a<"u">(22899, 1085844003515333655L ^ var2);
      var10005[4] = a<"u">(25184, 501354795054548744L ^ var2);
      var10005[5] = a<"u">(30820, 880309564839255306L ^ var2);
      var10005[a<"u">(26016, 6157465997961642193L ^ var2)] = a<"u">(1773, 4366043257235809166L ^ var2);
      var10005[a<"u">(25016, 6731428279308895437L ^ var2)] = a<"u">(6371, 169840049634393484L ^ var2);
      var10005[a<"u">(10636, 703362739747785975L ^ var2)] = a<"u">(22088, 6701671078895186743L ^ var2);
      var10005[a<"u">(31450, 2320660010909392816L ^ var2)] = a<"u">(29599, 4175816518284400354L ^ var2);
      this.z = new bN(var1, N9.N(var10005)).N(0.01).j(0.05).B(1.0).F(0.5);
      var10005 = new int[a<"u">(4936, 5761573069967078953L ^ var2)];
      var10005[0] = a<"u">(3772, 7296151611718642652L ^ var2);
      var10005[1] = a<"u">(4310, 8914246882489054628L ^ var2);
      var10005[2] = a<"u">(22899, 1085844003515333655L ^ var2);
      var10005[3] = a<"u">(22899, 1085844003515333655L ^ var2);
      var10005[4] = a<"u">(25184, 501354795054548744L ^ var2);
      var10005[5] = a<"u">(30820, 880309564839255306L ^ var2);
      var10005[a<"u">(26016, 6157465997961642193L ^ var2)] = a<"u">(6493, 2562357122451586100L ^ var2);
      var10005[a<"u">(25016, 6731428279308895437L ^ var2)] = a<"u">(4468, 4661412936535749642L ^ var2);
      var10005[a<"u">(10636, 703362739747785975L ^ var2)] = a<"u">(6005, 9199529157962904067L ^ var2);
      var10005[a<"u">(31450, 2320660010909392816L ^ var2)] = a<"u">(29599, 4175816518284400354L ^ var2);
      var10005[a<"u">(24917, 6577540036383556652L ^ var2)] = a<"u">(4468, 4661412936535749642L ^ var2);
      var10005[a<"u">(11663, 4681466003856886008L ^ var2)] = a<"u">(31236, 5435829505246519152L ^ var2);
      var10005[a<"u">(17029, 4650259519945172968L ^ var2)] = a<"u">(6371, 169840049634393484L ^ var2);
      var10005[a<"u">(26287, 3168826121525511112L ^ var2)] = a<"u">(6005, 9199529157962904067L ^ var2);
      var10005[a<"u">(31003, 9126138482169502817L ^ var2)] = a<"u">(2759, 3128754095803707301L ^ var2);
      this.x = new bN(var1, N9.N(var10005)).N(0.1).j(0.1).B(6.0).F(1.2);

      try {
         int[] var10004 = new int[a<"u">(4928, 4558598376721233464L ^ var2)];
         var10004[0] = a<"u">(3772, 7296151611718642652L ^ var2);
         var10004[1] = a<"u">(4310, 8914246882489054628L ^ var2);
         var10004[2] = a<"u">(22899, 1085844003515333655L ^ var2);
         var10004[3] = a<"u">(22899, 1085844003515333655L ^ var2);
         var10004[4] = a<"u">(25184, 501354795054548744L ^ var2);
         var10004[5] = a<"u">(30820, 880309564839255306L ^ var2);
         var10004[a<"u">(26016, 6157465997961642193L ^ var2)] = a<"u">(32311, 3004329720922823516L ^ var2);
         var10004[a<"u">(25016, 6731428279308895437L ^ var2)] = a<"u">(22899, 1085844003515333655L ^ var2);
         var10004[a<"u">(10636, 703362739747785975L ^ var2)] = a<"u">(3652, 6808609608523262775L ^ var2);
         var10004[a<"u">(31450, 2320660010909392816L ^ var2)] = a<"u">(4468, 4661412936535749642L ^ var2);
         var10004[a<"u">(24917, 6577540036383556652L ^ var2)] = a<"u">(31236, 5435829505246519152L ^ var2);
         var10004[a<"u">(11663, 4681466003856886008L ^ var2)] = a<"u">(15043, 7978185487095963557L ^ var2);
         var10004[a<"u">(17029, 4650259519945172968L ^ var2)] = a<"u">(25184, 501354795054548744L ^ var2);
         var10004[a<"u">(26287, 3168826121525511112L ^ var2)] = a<"u">(26962, 7773477593379556407L ^ var2);
         var10004[a<"u">(31003, 9126138482169502817L ^ var2)] = a<"u">(4310, 8914246882489054628L ^ var2);
         var10004[a<"u">(4936, 5761573069967078953L ^ var2)] = a<"u">(29599, 4175816518284400354L ^ var2);
         this.B = new bN(var1, N9.N(var10004)).N(1.0).j(1.0).B(4.0).F(1.0);
         if (!b<"U">(2856624862932606782L, var2)) {
            b<"U">(new int[1], 2856856415464460597L, var2);
         }
      } catch (Pl var5) {
         throw b<"U">(var5, 2856572910790063002L, var2);
      }
   }

   public void x(Supplier<Boolean> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/BT.a J
      // 03: ldc2_w 101228435428735
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 5974681428476371191
      // 0b: lload 2
      // 0c: invokedynamic U (JJ)[I bsm=a/BT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/BT.z La/bN;
      // 15: aload 1
      // 16: invokevirtual a/bN.P (Ljava/util/function/Supplier;)La/AY;
      // 19: pop
      // 1a: astore 4
      // 1c: aload 0
      // 1d: getfield a/BT.x La/bN;
      // 20: aload 1
      // 21: invokevirtual a/bN.P (Ljava/util/function/Supplier;)La/AY;
      // 24: aload 4
      // 26: ifnonnull 53
      // 29: pop
      // 2a: aload 0
      // 2b: getfield a/BT.B La/bN;
      // 2e: ifnull 54
      // 31: goto 3e
      // 34: ldc2_w 5975034408612611797
      // 37: lload 2
      // 38: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/BT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 0
      // 3f: getfield a/BT.B La/bN;
      // 42: aload 1
      // 43: invokevirtual a/bN.P (Ljava/util/function/Supplier;)La/AY;
      // 46: goto 53
      // 49: ldc2_w 5975034408612611797
      // 4c: lload 2
      // 4d: invokedynamic U (Ljava/lang/Object;JJ)La/Pl; bsm=a/BT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: pop
      // 54: return
      // try (13 -> 23): 24 a/Pl
      // try (19 -> 32): 33 a/Pl
   }

   @Generated
   public bN j() {
      return this.z;
   }

   @Generated
   public bN R() {
      return this.x;
   }

   @Generated
   public @Nullable bN F() {
      return this.B;
   }

   public static void Y(AY[] var0) {
      K = var0;
   }

   public static AY[] D() {
      return K;
   }

   static {
      long var11 = a ^ 91886547805446L;
      a();
      AY[] var10000 = new AY[1];
      b<"U">(var10000, -6731980443790263732L, var11);
      Cipher var0;
      Cipher var14 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var14.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[31];
      int var3 = 0;
      String var4 = "CÐÝÅ\u009b¹0ËÅR\u0097¤N,èF*ê§Þ§ií,\u0013<ý× ¹«ßy\u0097Ç~¤lú¼^|¯tüË\u009eL\u0081\u0015\u0014âúdã\r¯àª\u0097\u0090\u008eMh·Âåt\u0090¦ßÀOg\u009bóÿÁ\u0004ìI\u007fJ\u001cxëÊ«\u0090í\u0012ÐY.\b\u007ffæo\f»ñ.P¢\u0086Ð°ioù5A.ì¼Öî{ðËQÃô¿\u0098\u0084-\n\u000b\u0084Ûw9å³\u001d\u0010\u001d×Ò\fIþvæ\u0082Ëõ\u0091«\u0006R\u0089C\u008dÀ°éó¹\u0086¿`ûxÜQY¬p\u0002\u001c\u0005\u008e0¨Ð~\u001eíÔ}\u00822\u0094,q\u008eôÒ|\u0011Ú\"\u0012\u008f\u0097_T@¬\u000fNÕïIS\u0000T½2ÆÜô\\¿^\"y¤§%Ù{òdgÞÐ¼Ü";
      int var5 = "CÐÝÅ\u009b¹0ËÅR\u0097¤N,èF*ê§Þ§ií,\u0013<ý× ¹«ßy\u0097Ç~¤lú¼^|¯tüË\u009eL\u0081\u0015\u0014âúdã\r¯àª\u0097\u0090\u008eMh·Âåt\u0090¦ßÀOg\u009bóÿÁ\u0004ìI\u007fJ\u001cxëÊ«\u0090í\u0012ÐY.\b\u007ffæo\f»ñ.P¢\u0086Ð°ioù5A.ì¼Öî{ðËQÃô¿\u0098\u0084-\n\u000b\u0084Ûw9å³\u001d\u0010\u001d×Ò\fIþvæ\u0082Ëõ\u0091«\u0006R\u0089C\u008dÀ°éó¹\u0086¿`ûxÜQY¬p\u0002\u001c\u0005\u008e0¨Ð~\u001eíÔ}\u00822\u0094,q\u008eôÒ|\u0011Ú\"\u0012\u008f\u0097_T@¬\u000fNÕïIS\u0000T½2ÆÜô\\¿^\"y¤§%Ù{òdgÞÐ¼Ü"
         .length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var15 = var6;
         var10001 = var3++;
         long var18 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var20 = -1;

         while (true) {
            long var8 = var18;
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
            long var22 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var20) {
               case 0:
                  var15[var10001] = var22;
                  if (var2 >= var5) {
                     b = var6;
                     c = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var15[var10001] = var22;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = ",\u009fõ½Î\u0007>§=°4r¬òËu";
                  var5 = ",\u009fõ½Î\u0007>§=°4r¬òËu".length();
                  var2 = 0;
            }

            byte var17 = var2;
            var2 += 8;
            var7 = var4.substring(var17, var2).getBytes("ISO-8859-1");
            var15 = var6;
            var10001 = var3++;
            var18 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var20 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 725;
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
         throw new RuntimeException("a/BT", var15);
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
         throw new RuntimeException("a/BT" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 55;
         case 1 -> 22;
         case 2 -> 52;
         case 3 -> 32;
         case 4 -> 48;
         case 5 -> 58;
         case 6 -> 33;
         case 7 -> 40;
         case 8 -> 26;
         case 9 -> 63;
         case 10 -> 49;
         case 11 -> 27;
         case 12 -> 23;
         case 13 -> 39;
         case 14 -> 13;
         case 15 -> 61;
         case 16 -> 8;
         case 17 -> 6;
         case 18 -> 1;
         case 19 -> 41;
         case 20 -> 16;
         case 21 -> 4;
         case 22 -> 36;
         case 23 -> 53;
         case 24 -> 2;
         case 25 -> 34;
         case 26 -> 35;
         case 27 -> 54;
         case 28 -> 3;
         case 29 -> 5;
         case 30 -> 47;
         case 31 -> 29;
         case 32 -> 25;
         case 33 -> 38;
         case 34 -> 44;
         case 35 -> 45;
         case 36 -> 60;
         case 37 -> 51;
         case 38 -> 24;
         case 39 -> 62;
         case 40 -> 28;
         case 41 -> 56;
         case 42 -> 50;
         case 43 -> 20;
         case 44 -> 12;
         case 45 -> 17;
         case 46 -> 37;
         case 47 -> 15;
         case 48 -> 46;
         case 49 -> 14;
         case 50 -> 9;
         case 51 -> 7;
         case 52 -> 57;
         case 53 -> 59;
         case 54 -> 43;
         case 55 -> 42;
         case 56 -> 0;
         case 57 -> 30;
         case 58 -> 21;
         case 59 -> 19;
         case 60 -> 18;
         case 61 -> 10;
         case 62 -> 31;
         default -> 11;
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
      e[0] = "|>\t|";
      e[1] = "*RT;\u0015:J";
      e[2] = void.class;
      f[2] = "java/lang/Void";
      e[3] = "\"Qi\"";
      e[4] = "j!";
      e[5] = "/j";
      e[6] = "\u000e2mo";
      e[7] = "\u0005k}\\";
      e[8] = boolean.class;
      f[8] = "java/lang/Boolean";
      e[9] = "<k{z\\\u00107dj5=\u001e<ono";
      e[10] = "60?-\u007fK&&u\u0011x%j!{t\u007fE&<}\u007f\u0011\u0019:3`\u007fqU'5k\u0011";
      e[11] = "WzR'?k\u00131BmVDj}M{-h\u000f9Qt6\r";
      e[12] = "\u0015.C\u0018\u0011D\u00058\t$.*L:\u001fJ\u001cF\u0014b\u0015\u0018\u007f\u0013\u00171@\u001fNZ\u0012j\u0000$";
      e[13] = "_\u0004&h.d\u001bD,sO`e\u00023`#0ZTs~r\t";
      e[14] = "+a\u000e\u00197ao!\u0004\u0002VA\u0011g\u001b\u0011:5.1[\u000fk\f(>\u0000Dm=a;[\u0004V";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, BT.class.getClassLoader());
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
            var12 = b(654422617800972L, 0L);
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
            var23 = b(654422617800972L, 0L);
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
            var23 = b(654422617800972L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'V' && var8 != 'B' && var8 != 243 && var8 != 233) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'j') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'U') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'V') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'B') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 243) {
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
         throw new RuntimeException("a/BT" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
