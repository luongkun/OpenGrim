package a;

import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;

class KF {
   static final GU<EntityType<?>, CND> H;
   static final List<CND> L;
   static final Map<EntityType<?>, Class<?>> e;
   private static final long a = odd.ho(MethodHandles.lookup().lookupClass());

   private KF() {
   }

   private static List X(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      ArrayList var3 = new ArrayList(BuiltInRegistries.ENTITY_TYPE.size());
      Iterator var4 = BuiltInRegistries.ENTITY_TYPE.iterator();

      List var10000;
      while (true) {
         if (var4.hasNext()) {
            EntityType var5 = (EntityType)var4.next();
            var10000 = var3;
            if (1L > var1) {
               break;
            }

            var3.add((CND)H.u(new Object[]{var5}));
            if (var1 >= 0L) {
               continue;
            }
         }

         var10000 = List.copyOf(var3);
         break;
      }

      return var10000;
   }

   static {
      long var4 = a ^ 98818367227682L;
      long var6 = var4 ^ 23038863001949L;
      long var8 = var4 ^ 75259969593530L;
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var4 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var4 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var3 = var1.doFinal("]°\u0093ìÍë\\ªtù1\u0013\u001a\u00adÑ\u0080".getBytes("ISO-8859-1"));
      String var10 = a(var3).intern();
      byte var10001 = -1;
      String var0 = var10;
      H = new GU<>(BuiltInRegistries.ENTITY_TYPE, CND::d, var0);
      L = X(new Object[]{var6});
      e = C0g.M(new Object[]{var8});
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
}
