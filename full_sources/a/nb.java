package a;

import net.minecraft.client.CameraType;
import net.minecraft.client.Options;

class nb implements QK {
   @Override
   public double y() {
      return (Double)V3.p.options.sensitivity().get();
   }

   @Override
   public boolean O() {
      return (Boolean)V3.p.options.invertMouseX().get();
   }

   @Override
   public boolean d() {
      return (Boolean)V3.p.options.invertMouseY().get();
   }

   @Override
   public int h() {
      return (Integer)V3.p.options.fov().get();
   }

   @Override
   public void M(int var1) {
      V3.p.options.fov().set(var1);
   }

   @Override
   public double t() {
      return (Double)V3.p.options.gamma().get();
   }

   @Override
   public void Y(double var1) {
      V3.p.options.gamma().set(var1);
   }

   @Override
   public boolean C() {
      return (Boolean)V3.p.options.bobView().get();
   }

   @Override
   public void u(boolean var1) {
      V3.p.options.bobView().set(var1);
   }

   @Override
   public BG e() {
      try {
         switch (Ru.M[V3.p.options.getCameraType().ordinal()]) {
            case 1:
               return BG.n;
            case 2:
               return BG.r;
            case 3:
               return BG.z;
            default:
               throw new MatchException(null, null);
         }
      } catch (MatchException var1) {
         throw a(var1);
      }
   }

   @Override
   public void P(BG var1) {
      Options var10000;
      CameraType var10001;
      label24: {
         label23: {
            label22: {
               try {
                  var10000 = V3.p.options;
                  switch (Ru.p[var1.ordinal()]) {
                     case 1:
                        break label23;
                     case 2:
                        break label22;
                     case 3:
                        break;
                     default:
                        throw new MatchException(null, null);
                  }
               } catch (MatchException var2) {
                  throw a(var2);
               }

               var10001 = CameraType.THIRD_PERSON_FRONT;
               break label24;
            }

            var10001 = CameraType.THIRD_PERSON_BACK;
            break label24;
         }

         var10001 = CameraType.FIRST_PERSON;
      }

      var10000.setCameraType(var10001);
   }

   @Override
   public int H() {
      return (Integer)V3.p.options.guiScale().get();
   }

   @Override
   public int f() {
      return V3.p.options.getEffectiveRenderDistance();
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }
}
