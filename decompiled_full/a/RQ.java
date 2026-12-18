package a;

import java.util.List;

public class RQ<E extends Enum<E>> extends R7<E> {
   @SafeVarargs
   RQ(String var1, Class<E> var2, E... var3) {
      super(var1, var2, List.of((E[])var3));
   }
}
