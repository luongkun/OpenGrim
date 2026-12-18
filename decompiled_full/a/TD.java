package a;

import java.util.List;

public sealed interface TD permits e_, cu, re {
   Lr properties();

   default List<TD> m() {
      return List.of();
   }
}
