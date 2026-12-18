package a;

import java.util.Objects;

public record Qv(CPD dv, TB SP, iC i6, Kl c6) implements Rn {
   public Qv(CPD dv, TB SP, iC i6, Kl c6) {
      Objects.requireNonNull(dv, null);
      Objects.requireNonNull(SP, null);
      Objects.requireNonNull(c6, null);
      i6 = new iC(i6);
      this.dv = dv;
      this.SP = SP;
      this.i6 = i6;
      this.c6 = c6;
   }

   @Override
   public void k() {
      wC var1 = gW.T.Y(this.c6);

      try {
         var1.e(this.dv, this.SP, this.i6, cy.r);
         var1.r();
      } finally {
         gW.T.t();
      }
   }
}
