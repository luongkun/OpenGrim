package a;

import org.joml.Matrix4f;
import org.joml.Vector3f;

record wT(Matrix4f nb, float uX, float u0, float uZ, float uP, float u4, float u3, float uo) {
   Vector3f f(int var1, Vector3f var2) {
      var2.set((var1 & 1) == 0 ? this.uX : this.uP, (var1 & 2) == 0 ? this.u0 : this.u4, (var1 & 4) == 0 ? this.uZ : this.u3);
      return this.nb.transformPosition(var2);
   }

   Vector3f C(Vector3f var1) {
      return this.nb.transformPosition(var1);
   }
}
