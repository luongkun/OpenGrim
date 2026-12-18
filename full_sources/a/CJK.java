package a;

import java.lang.ref.WeakReference;

class CJK<K, V> {
   private final WeakReference<K> x;
   private final WeakReference<V> o;

   CJK(K var1, V var2) {
      this.x = new WeakReference<>((K)var1);
      this.o = new WeakReference<>((V)var2);
   }
}
