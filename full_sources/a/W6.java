package a;

public record W6(double oB, double oP, double o3, double or, double om, boolean FM) {
   W6 w(double var1) {
      return new W6(var1, this.oP, this.o3, this.or, this.om, this.FM);
   }

   W6 f(double var1) {
      return new W6(this.oB, var1, this.o3, this.or, this.om, this.FM);
   }

   W6 Y(double var1) {
      return new W6(this.oB, this.oP, var1, this.or, this.om, this.FM);
   }

   W6 M(double var1) {
      return new W6(this.oB, this.oP, this.o3, var1, this.om, this.FM);
   }

   W6 O(double var1) {
      return new W6(this.oB, this.oP, this.o3, this.or, var1, this.FM);
   }

   W6 r(boolean var1) {
      return new W6(this.oB, this.oP, this.o3, this.or, this.om, var1);
   }
}
