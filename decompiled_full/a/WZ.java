package a;

import java.util.ArrayList;
import java.util.List;

record WZ(float Vr, List<Gh> NI) {
   private WZ(float var1) {
      this(var1, new ArrayList<>());
   }
}
