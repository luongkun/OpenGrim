package a;

import java.util.Map;
import native.Loader;

record CFT(DI lv, String ap, Map<String, Integer> m5, jQ eu) {
   CFT(DI lv, String ap, Map<String, Integer> m5, jQ eu) {
      m5 = Map.copyOf(m5);
      this.lv = lv;
      this.ap = ap;
      this.m5 = m5;
      this.eu = eu;
   }

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native DI lv();

   public native String ap();

   public native Map<String, Integer> m5();

   public native jQ eu();

   static {
      Loader.initClass(CFT.class);
   }
}
