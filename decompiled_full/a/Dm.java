package a;

import java.util.List;
import java.util.Map;
import native.Loader;

public record Dm(String sP, List<LO> Vf, Map<String, Integer> I3) {
   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native String sP();

   public native List<LO> Vf();

   public native Map<String, Integer> I3();

   static {
      Loader.initClass(Dm.class);
   }
}
