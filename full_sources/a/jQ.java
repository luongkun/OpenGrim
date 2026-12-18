package a;

import java.util.Map;
import native.Loader;

record jQ(Map<String, Integer> Hq, Map<String, Integer> Hc, Map<String, Integer> HB) {
   jQ(Map<String, Integer> Hq, Map<String, Integer> Hc, Map<String, Integer> HB) {
      Hq = Map.copyOf(Hq);
      Hc = Map.copyOf(Hc);
      HB = Map.copyOf(HB);
      this.Hq = Hq;
      this.Hc = Hc;
      this.HB = HB;
   }

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native Map<String, Integer> Hq();

   public native Map<String, Integer> Hc();

   public native Map<String, Integer> HB();

   static {
      Loader.initClass(jQ.class);
   }
}
