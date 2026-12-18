package a;

import java.lang.invoke.MethodHandles;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Objects;

class cv extends AbstractCollection<V> {
   final j4 this$0;
   private static final long a = odd.Cc(MethodHandles.lookup().lookupClass());

   cv(j4 var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
   }

   @Override
   public Iterator<V> iterator() {
      long var1 = a ^ 103901967330935L;
      long var10001 = var1 ^ 102862599632840L;
      int var3 = (int)((var1 ^ 102862599632840L) >>> 32);
      int var4 = (int)((var1 ^ 102862599632840L) << 32 >>> 48);
      int var5 = (int)(var10001 << 48 >>> 48);
      return new my(var3, var4, (short)var5, this);
   }

   @Override
   public int size() {
      return this.this$0.N();
   }
}
