package a;

public record N8(float BH, float Bp, float BR, float BP) {
   public static final N8 K = M(0.0F);
   public static final N8 i = M(10000.0F);

   public static N8 M(float var0) {
      return new N8(var0, var0, var0, var0);
   }

   public static N8 K(N8 var0, N8 var1, N8 var2, N8 var3) {
      return new N8(var0.BH, var1.Bp, var2.BR, var3.BP);
   }

   public static N8 x(N8 var0) {
      return new N8(var0.BH, var0.Bp, var0.BR, var0.BP);
   }

   public static N8 u(float var0) {
      return new N8(var0, 0.0F, 0.0F, 0.0F);
   }

   public static N8 k(float var0) {
      return new N8(0.0F, var0, 0.0F, 0.0F);
   }

   public static N8 W(float var0) {
      return new N8(0.0F, 0.0F, 0.0F, var0);
   }

   public static N8 m(float var0) {
      return new N8(0.0F, 0.0F, var0, 0.0F);
   }

   public static N8 x(float var0, float var1) {
      return new N8(var0, var1, 0.0F, 0.0F);
   }

   public static N8 Q(float var0, float var1) {
      return new N8(0.0F, 0.0F, var0, var1);
   }

   public static N8 l(N8 var0, N8 var1) {
      return new N8(0.0F, 0.0F, var0.BR, var1.BP);
   }

   public static N8 h(float var0, float var1) {
      return new N8(var0, 0.0F, var1, 0.0F);
   }

   public static N8 L(N8 var0, N8 var1) {
      return new N8(var0.BH, 0.0F, var1.BR, 0.0F);
   }

   public static N8 m(float var0, float var1) {
      return new N8(0.0F, var0, 0.0F, var1);
   }

   public static N8 o(N8 var0, N8 var1) {
      return new N8(0.0F, var0.Bp, 0.0F, var1.BP);
   }

   public static N8 c(N8 var0) {
      return new N8(0.0F, var0.Bp, 0.0F, var0.BP);
   }

   public N8 X(float var1) {
      return new N8(this.BH + var1, this.Bp + var1, this.BR + var1, this.BP + var1);
   }

   public float Br() {
      return this.BH;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return !(var1 instanceof N8 var2)
            ? false
            : Float.compare(this.BH, var2.BH) == 0
               && Float.compare(this.Bp, var2.Bp) == 0
               && Float.compare(this.BR, var2.BR) == 0
               && Float.compare(this.BP, var2.BP) == 0;
      }
   }
}
