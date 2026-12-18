package a;

import net.minecraft.world.item.Item;

class GQ extends ClassValue<Boolean> {
   final String val$name;
   final Class[] val$parameters;

   GQ(String var1, Class[] var2) {
      this.val$name = var1;
      this.val$parameters = var2;
   }

   protected Boolean C(Class<?> var1) {
      try {
         try {
            Class[] var10001 = this.val$parameters;
            if (var1.getMethod(jzz.b(this.val$name, var1, this.val$parameters), var10001).getDeclaringClass() != Item.class) {
               return true;
            }
         } catch (NoSuchMethodException var3) {
            throw a(var3);
         }

         return false;
      } catch (NoSuchMethodException var4) {
         throw new IllegalStateException(null, var4);
      }
   }

   private static NoSuchMethodException a(NoSuchMethodException var0) {
      return var0;
   }
}
