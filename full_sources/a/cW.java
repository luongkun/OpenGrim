package a;

import java.util.function.UnaryOperator;
import org.jspecify.annotations.Nullable;

public record cW(String cZ, CFy QQ, long T6, double Xi, LQ _k, @Nullable String ci) {
   public cW a(UnaryOperator<String> var1) {
      if (this.ci == null) {
         return this;
      }

      String var2 = op.z(this.ci);
      String var3 = this.cZ.startsWith(var2) ? this.cZ.substring(var2.length()) : "";
      return new cW(op.z(var1.apply(this.ci)) + var3, this.QQ, this.T6, this.Xi, this._k, this.ci);
   }
}
