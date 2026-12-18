package a;

import java.util.Objects;

class VC extends Vb {
   final Os this$0;

   private VC(Os var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
   }

   @Override
   protected boolean Z() {
      Os.Z(this.this$0);
      return false;
   }
}
