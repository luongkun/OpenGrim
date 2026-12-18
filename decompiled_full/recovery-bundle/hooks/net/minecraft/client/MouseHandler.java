package net.minecraft.client;

import a.Ar;
import a.CNx;
import a.Cq;
import a.ER;
import a.LD;
import a.YL;
import a.YT;
import a.Yh;
import a._P;
import a.aW;
import a.fS;
import a.ia;
import a.wN;
import b.b;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperationRuntime;
import com.llamalad7.mixinextras.sugar.impl.ref.generated.LocalDoubleRefImpl;
import com.llamalad7.mixinextras.sugar.ref.LocalDoubleRef;
import com.mojang.blaze3d.Blaze3D;
import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.platform.InputConstants.Key;
import com.mojang.blaze3d.platform.InputConstants.Type;
import com.mojang.logging.LogUtils;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents.AfterMouseClick;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents.AfterMouseDrag;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents.AfterMouseRelease;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents.AfterMouseScroll;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents.AllowMouseClick;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents.AllowMouseDrag;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents.AllowMouseRelease;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents.AllowMouseScroll;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents.BeforeMouseClick;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents.BeforeMouseDrag;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents.BeforeMouseRelease;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents.BeforeMouseScroll;
import net.fabricmc.fabric.api.event.client.player.ClientHotbarScrollEvents;
import net.fabricmc.fabric.api.event.client.player.ClientHotbarScrollEvents.After;
import net.fabricmc.fabric.api.event.client.player.ClientHotbarScrollEvents.Allow;
import net.fabricmc.fabric.api.event.client.player.ClientHotbarScrollEvents.Before;
import net.minecraft.CrashReport;
import net.minecraft.CrashReportCategory;
import net.minecraft.ReportedException;
import net.minecraft.client.MouseHandler.LastClick;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.toasts.SystemToast;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.InputQuirks;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.input.MouseButtonInfo;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.util.SmoothDouble;
import net.minecraft.util.Util;
import net.minecraft.world.entity.player.Inventory;
import org.joml.Vector2i;
import org.lwjgl.glfw.GLFWDropCallback;
import org.slf4j.Logger;

public class MouseHandler {
   private static final Logger LOGGER = LogUtils.getLogger();
   public static final long DOUBLE_CLICK_THRESHOLD_MS = 250L;
   private final Minecraft minecraft;
   private boolean isLeftPressed;
   private boolean isMiddlePressed;
   private boolean isRightPressed;
   public double xpos;
   public double ypos;
   private LastClick lastClick;
   protected int lastClickButton;
   private int fakeRightMouse;
   private MouseButtonInfo activeButton = null;
   private boolean ignoreFirstMove = true;
   private double mousePressedTime;
   private final SmoothDouble smoothTurnX = new SmoothDouble();
   private final SmoothDouble smoothTurnY = new SmoothDouble();
   private double accumulatedDX;
   private double accumulatedDY;
   private final ScrollWheelHandler scrollWheelHandler;
   private double lastHandleMovementTime = Double.MIN_VALUE;
   private boolean mouseGrabbed;

   public MouseHandler(Minecraft var1) {
      this.minecraft = var1;
      this.scrollWheelHandler = new ScrollWheelHandler();
   }

   public void setup(Window var1) {
      InputConstants.setupMouseCallbacks(
         var1, (var1x, var3, var5) -> this.minecraft.execute(() -> this.onMove(var1x, var3, var5)), (var1x, var3, var4, var5) -> {
            MouseButtonInfo var6 = new MouseButtonInfo(var3, var5);
            this.minecraft.execute(() -> this.onButton(var1x, var6, var4));
         }, (var1x, var3, var5) -> this.minecraft.execute(() -> this.onScroll(var1x, var3, var5)), (var1x, var3, var4) -> {
            ArrayList var6 = new ArrayList(var3);
            int var7 = 0;

            for (int var8 = 0; var8 < var3; var8++) {
               String var9 = GLFWDropCallback.getName(var4, var8);

               try {
                  var6.add(Paths.get(var9));
               } catch (InvalidPathException var11) {
                  var7++;
                  LOGGER.error("Failed to parse path '{}'", var9, var11);
               }
            }

            if (!var6.isEmpty()) {
               int var12 = var7;
               this.minecraft.execute(() -> this.onDrop(var1x, var6, var12));
            }
         }
      );
   }

   public double xpos() {
      return this.xpos;
   }

   public double ypos() {
      return this.ypos;
   }

   public void handleAccumulatedMovement() {
      double var1 = Blaze3D.getTime();
      double var3 = var1 - this.lastHandleMovementTime;
      this.lastHandleMovementTime = var1;
      if (this.minecraft.isWindowActive()) {
         Screen var5 = this.minecraft.gui.screen();
         boolean var6 = this.accumulatedDX != 0.0 || this.accumulatedDY != 0.0;
         if (var6) {
            this.minecraft.getFramerateLimitTracker().onInputReceived();
         }

         if (var5 != null && this.minecraft.gui.overlay() == null && var6) {
            Window var7 = this.minecraft.getWindow();
            double var8 = this.getScaledXPos(var7);
            double var10 = this.getScaledYPos(var7);

            try {
               var5.mouseMoved(var8, var10);
            } catch (Throwable var26) {
               CrashReport var13 = CrashReport.forThrowable(var26, "mouseMoved event handler");
               var5.fillCrashDetails(var13);
               CrashReportCategory var14 = var13.addCategory("Mouse");
               this.fillMousePositionDetails(var14, var7);
               throw new ReportedException(var13);
            }

            if (this.activeButton != null && this.mousePressedTime > 0.0) {
               double var12 = getScaledXPos(var7, this.accumulatedDX);
               double var27 = getScaledYPos(var7, this.accumulatedDY);

               try {
                  MouseButtonEvent var10001 = new MouseButtonEvent(var8, var10, this.activeButton);
                  double var23 = var27;
                  double var21 = var12;
                  MouseButtonEvent var20 = var10001;
                  Screen var19 = var5;
                  this.wrapOperation$bdd000$fabric_screen_api_v1$invokeMouseDragEvents/* $VF was: wrapOperation$bdd000$fabric-screen-api-v1$invokeMouseDragEvents */(
                     var19,
                     var20,
                     var21,
                     var23,
                     var0 -> {
                        WrapOperationRuntime.checkArgumentCount(
                           var0, 4, "[net.minecraft.client.gui.screens.Screen, net.minecraft.client.input.MouseButtonEvent, double, double]"
                        );
                        return ((Screen)var0[0]).mouseDragged((MouseButtonEvent)var0[1], (Double)var0[2], (Double)var0[3]);
                     }
                  );
               } catch (Throwable var25) {
                  CrashReport var17 = CrashReport.forThrowable(var25, "mouseDragged event handler");
                  var5.fillCrashDetails(var17);
                  CrashReportCategory var18 = var17.addCategory("Mouse");
                  this.fillMousePositionDetails(var18, var7);
                  throw new ReportedException(var17);
               }
            }

            var5.afterMouseMove();
         }

         if (this.isMouseGrabbed() && this.minecraft.player != null) {
            this.turnPlayer(var3);
         }
      }

      this.accumulatedDX = 0.0;
      this.accumulatedDY = 0.0;
   }

   public void setIgnoreFirstMove() {
      this.ignoreFirstMove = true;
   }

   public void cursorEntered() {
      this.ignoreFirstMove = true;
   }

   public boolean isMouseGrabbed() {
      return this.mouseGrabbed;
   }

   public boolean isLeftPressed() {
      return this.isLeftPressed;
   }

   public void releaseMouse() {
      if (this.mouseGrabbed) {
         this.mouseGrabbed = false;
         this.xpos = this.minecraft.getWindow().getScreenWidth() / 2;
         this.ypos = this.minecraft.getWindow().getScreenHeight() / 2;
         InputConstants.grabOrReleaseMouse(this.minecraft.getWindow(), 212993, this.xpos, this.ypos);
      }
   }

   private MouseButtonInfo simulateRightClick(MouseButtonInfo var1, boolean var2) {
      if (InputQuirks.SIMULATE_RIGHT_CLICK_WITH_LONG_LEFT_CLICK && var1.button() == 0) {
         if (var2) {
            if ((var1.modifiers() & 2) == 2) {
               this.fakeRightMouse++;
               return new MouseButtonInfo(1, var1.modifiers());
            }
         } else if (this.fakeRightMouse > 0) {
            this.fakeRightMouse--;
            return new MouseButtonInfo(1, var1.modifiers());
         }
      }

      return var1;
   }

   public boolean isMiddlePressed() {
      return this.isMiddlePressed;
   }

   public static double getScaledYPos(Window var0, double var1) {
      return var1 * var0.getGuiScaledHeight() / var0.getScreenHeight();
   }

   public double getScaledYPos(Window var1) {
      return getScaledYPos(var1, this.ypos);
   }

   public void drawDebugMouseInfo(Font var1, GuiGraphicsExtractor var2) {
      Window var3 = this.minecraft.getWindow();
      double var4 = this.getScaledXPos(var3);
      double var6 = this.getScaledYPos(var3) - 8.0;
      String var8 = String.format(Locale.ROOT, "%.0f,%.0f", var4, var6);
      var2.text(var1, var8, (int)var4, (int)var6, -1);
   }

   public static double getScaledXPos(Window var0, double var1) {
      return var1 * var0.getGuiScaledWidth() / var0.getScreenWidth();
   }

   public double getScaledXPos(Window var1) {
      return getScaledXPos(var1, this.xpos);
   }

   public boolean isRightPressed() {
      return this.isRightPressed;
   }

   public void fillMousePositionDetails(CrashReportCategory var1, Window var2) {
      var1.setDetail(
         "Mouse location",
         () -> String.format(
            Locale.ROOT, "Scaled: (%f, %f). Absolute: (%f, %f)", getScaledXPos(var2, this.xpos), getScaledYPos(var2, this.ypos), this.xpos, this.ypos
         )
      );
      var1.setDetail(
         "Screen size",
         () -> String.format(
            Locale.ROOT,
            "Scaled: (%d, %d). Absolute: (%d, %d). Scale factor of %d",
            var2.getGuiScaledWidth(),
            var2.getGuiScaledHeight(),
            var2.getWidth(),
            var2.getHeight(),
            var2.getGuiScale()
         )
      );
   }

   public final void onMove(long var1, double var3, double var5) {
      b var7 = new b(true);
      if (Cq.W()) {
         var7.c(true);
      } else {
         wN var8 = _P.A();
         if (var8 != null && var8.d()) {
            if (Math.abs(var3 - this.xpos) >= 1.0 || Math.abs(var5 - this.ypos) >= 1.0) {
               ia.N().J().n(this.xpos, this.ypos);
            }

            var7.c(true);
         }
      }

      if (!var7.a()) {
         if (var1 == this.minecraft.getWindow().handle()) {
            if (this.ignoreFirstMove) {
               this.xpos = var3;
               this.ypos = var5;
               this.ignoreFirstMove = false;
            } else {
               if (this.minecraft.isWindowActive()) {
                  this.accumulatedDX = this.accumulatedDX + (var3 - this.xpos);
                  this.accumulatedDY = this.accumulatedDY + (var5 - this.ypos);
               }

               this.xpos = var3;
               this.ypos = var5;
            }
         }
      }
   }

   private boolean wrapOperation$bdd000$fabric_screen_api_v1$invokeMouseDragEvents/* $VF was: wrapOperation$bdd000$fabric-screen-api-v1$invokeMouseDragEvents */(
      Screen var1, MouseButtonEvent var2, double var3, double var5, Operation var7
   ) {
      if (var1 != null) {
         if (!((AllowMouseDrag)ScreenMouseEvents.allowMouseDrag(var1).invoker()).allowMouseDrag(var1, var2, var3, var5)) {
            return true;
         }

         ((BeforeMouseDrag)ScreenMouseEvents.beforeMouseDrag(var1).invoker()).beforeMouseDrag(var1, var2, var3, var5);
      }

      boolean var8 = (Boolean)var7.call(new Object[]{var1, var2, var3, var5});
      if (var1 != null) {
         var8 |= ((AfterMouseDrag)ScreenMouseEvents.afterMouseDrag(var1).invoker()).afterMouseDrag(var1, var2, var3, var5, var8);
      }

      return var8;
   }

   private void wrapOperation$zga000$fabric_events_interaction_v0$wrapSelectedSlot/* $VF was: wrapOperation$zga000$fabric-events-interaction-v0$wrapSelectedSlot */(
      Inventory var1, int var2, Operation var3, double var4, double var6
   ) {
      int var8 = var1.getSelectedSlot();
      boolean var9 = ((Allow)ClientHotbarScrollEvents.ALLOW.invoker()).allowScroll(var1, var8, var2, var4, var6);
      if (var9) {
         ((Before)ClientHotbarScrollEvents.BEFORE.invoker()).beforeScroll(var1, var8, var2, var4, var6);
         var3.call(new Object[]{var1, var2});
         ((After)ClientHotbarScrollEvents.AFTER.invoker()).afterScroll(var1, var8, var2, var4, var6);
      }
   }

   private boolean wrapOperation$bdd000$fabric_screen_api_v1$invokeMousePressedEvents/* $VF was: wrapOperation$bdd000$fabric-screen-api-v1$invokeMousePressedEvents */(
      Screen var1, MouseButtonEvent var2, Operation var3
   ) {
      if (var1 != null) {
         if (!((AllowMouseRelease)ScreenMouseEvents.allowMouseRelease(var1).invoker()).allowMouseRelease(var1, var2)) {
            return true;
         }

         ((BeforeMouseRelease)ScreenMouseEvents.beforeMouseRelease(var1).invoker()).beforeMouseRelease(var1, var2);
      }

      boolean var4 = (Boolean)var3.call(new Object[]{var1, var2});
      if (var1 != null) {
         var4 |= ((AfterMouseRelease)ScreenMouseEvents.afterMouseRelease(var1).invoker()).afterMouseRelease(var1, var2, var4);
      }

      return var4;
   }

   private boolean wrapOperation$bdd000$fabric_screen_api_v1$invokeMouseClickedEvents/* $VF was: wrapOperation$bdd000$fabric-screen-api-v1$invokeMouseClickedEvents */(
      Screen var1, MouseButtonEvent var2, boolean var3, Operation var4
   ) {
      if (var1 != null) {
         if (!((AllowMouseClick)ScreenMouseEvents.allowMouseClick(var1).invoker()).allowMouseClick(var1, var2)) {
            return true;
         }

         ((BeforeMouseClick)ScreenMouseEvents.beforeMouseClick(var1).invoker()).beforeMouseClick(var1, var2);
      }

      boolean var5 = (Boolean)var4.call(new Object[]{var1, var2, var3});
      if (var1 != null) {
         var5 |= ((AfterMouseClick)ScreenMouseEvents.afterMouseClick(var1).invoker()).afterMouseClick(var1, var2, var5);
      }

      return var5;
   }

   private boolean wrapOperation$bdd000$fabric_screen_api_v1$invokeMouseScrollEvents/* $VF was: wrapOperation$bdd000$fabric-screen-api-v1$invokeMouseScrollEvents */(
      Screen var1, double var2, double var4, double var6, double var8, Operation var10
   ) {
      if (var1 != null) {
         if (!((AllowMouseScroll)ScreenMouseEvents.allowMouseScroll(var1).invoker()).allowMouseScroll(var1, var2, var4, var6, var8)) {
            return true;
         }

         ((BeforeMouseScroll)ScreenMouseEvents.beforeMouseScroll(var1).invoker()).beforeMouseScroll(var1, var2, var4, var6, var8);
      }

      boolean var11 = (Boolean)var10.call(new Object[]{var1, var2, var4, var6, var8});
      if (var1 != null) {
         var11 |= ((AfterMouseScroll)ScreenMouseEvents.afterMouseScroll(var1).invoker()).afterMouseScroll(var1, var2, var4, var6, var8, var11);
      }

      return var11;
   }

   public void grabMouse() {
      if (this.minecraft.isWindowActive()) {
         if (!this.mouseGrabbed) {
            if (InputQuirks.RESTORE_KEY_STATE_AFTER_MOUSE_GRAB) {
               KeyMapping.setAll();
            }

            this.mouseGrabbed = true;
            this.xpos = this.minecraft.getWindow().getScreenWidth() / 2;
            this.ypos = this.minecraft.getWindow().getScreenHeight() / 2;
            InputConstants.grabOrReleaseMouse(this.minecraft.getWindow(), 212995, this.xpos, this.ypos);
            this.minecraft.gui.setScreen(null);
            this.minecraft.missTime = 10000;
            this.ignoreFirstMove = true;
         }
      }
   }

   private void wrapOperation$zga000$fabric_events_interaction_v0$wrapSelectedSlot$mixinextras$bridge$41/* $VF was: wrapOperation$zga000$fabric-events-interaction-v0$wrapSelectedSlot$mixinextras$bridge$41 */(
      Inventory var1, int var2, Operation var3, LocalDoubleRef var4, LocalDoubleRef var5
   ) {
      this.wrapOperation$zga000$fabric_events_interaction_v0$wrapSelectedSlot/* $VF was: wrapOperation$zga000$fabric-events-interaction-v0$wrapSelectedSlot */(
         var1, var2, var3, var4.get(), var5.get()
      );
   }

   public final void onButton(long var1, MouseButtonInfo var3, int var4) {
      b var20 = new b(true);
      var3 = var3;
      if (Cq.W()) {
         var20.c(true);
      } else {
         int var21 = var3.button();
         int var22 = var3.modifiers();
         double var23 = this.xpos * this.minecraft.getWindow().getGuiScaledWidth() / this.minecraft.getWindow().getScreenWidth();
         double var25 = this.ypos * this.minecraft.getWindow().getGuiScaledHeight() / this.minecraft.getWindow().getScreenHeight();
         YL var27 = new YL(aW.s(var21), LD.k(var4), var22, this.xpos, this.ypos, var23, var25);
         var27.R();
         if (var27.w()) {
            var20.c(true);
         }

         Yh var28 = new Yh(fS.O(var21), LD.k(var4), 0, var22);
         CNx var29 = _P.N();
         if (var29 != null && var29.m(var28)) {
            var20.c(true);
         } else if (!Ar.w()) {
            var28.R();
            if (var28.w()) {
               var20.c(true);
            }
         }
      }

      if (!var20.a()) {
         Window var5 = this.minecraft.getWindow();
         if (var1 == var5.handle()) {
            this.minecraft.getFramerateLimitTracker().onInputReceived();
            if (this.minecraft.gui.screen() != null) {
               this.minecraft.setLastInputType(InputType.MOUSE);
            }

            boolean var6 = var4 == 1;
            MouseButtonInfo var7 = this.simulateRightClick(var3, var6);
            if (var6) {
               this.activeButton = var7;
               this.mousePressedTime = Blaze3D.getTime();
            } else if (this.activeButton != null) {
               this.activeButton = null;
            }

            if (this.minecraft.gui.overlay() == null) {
               if (var6 && this.minecraft.handleGlobalKeyPress(Type.MOUSE.getOrCreate(var7.button()), var7.hasControlDownWithQuirk())) {
                  return;
               }

               if (this.minecraft.gui.screen() == null) {
                  if (!this.mouseGrabbed && var6) {
                     this.grabMouse();
                  }
               } else {
                  double var8 = this.getScaledXPos(var5);
                  double var10 = this.getScaledYPos(var5);
                  Screen var12 = this.minecraft.gui.screen();
                  MouseButtonEvent var13 = new MouseButtonEvent(var8, var10, var7);
                  if (var6) {
                     var12.afterMouseAction();

                     try {
                        long var14 = Util.getMillis();
                        boolean var35 = this.lastClick != null
                           && var14 - this.lastClick.time() < 250L
                           && this.lastClick.screen() == var12
                           && this.lastClickButton == var13.button();
                        boolean var19 = var35;
                        MouseButtonEvent var18 = var13;
                        Screen var17 = var12;
                        if (this.wrapOperation$bdd000$fabric_screen_api_v1$invokeMouseClickedEvents/* $VF was: wrapOperation$bdd000$fabric-screen-api-v1$invokeMouseClickedEvents */(
                           var17,
                           var18,
                           var19,
                           var0 -> {
                              WrapOperationRuntime.checkArgumentCount(
                                 var0, 3, "[net.minecraft.client.gui.screens.Screen, net.minecraft.client.input.MouseButtonEvent, boolean]"
                              );
                              return ((Screen)var0[0]).mouseClicked((MouseButtonEvent)var0[1], (Boolean)var0[2]);
                           }
                        )) {
                           this.lastClick = new LastClick(var14, var12);
                           this.lastClickButton = var7.button();
                           return;
                        }
                     } catch (Throwable var31) {
                        CrashReport var15 = CrashReport.forThrowable(var31, "mouseClicked event handler");
                        var12.fillCrashDetails(var15);
                        CrashReportCategory var16 = var15.addCategory("Mouse");
                        this.fillMousePositionDetails(var16, var5);
                        var16.setDetail("Button", var13.button());
                        throw new ReportedException(var15);
                     }
                  } else {
                     try {
                        MouseButtonEvent var38 = var13;
                        Screen var37 = var12;
                        if (this.wrapOperation$bdd000$fabric_screen_api_v1$invokeMousePressedEvents/* $VF was: wrapOperation$bdd000$fabric-screen-api-v1$invokeMousePressedEvents */(
                           var37,
                           var38,
                           var0 -> {
                              WrapOperationRuntime.checkArgumentCount(
                                 var0, 2, "[net.minecraft.client.gui.screens.Screen, net.minecraft.client.input.MouseButtonEvent]"
                              );
                              return ((Screen)var0[0]).mouseReleased((MouseButtonEvent)var0[1]);
                           }
                        )) {
                           return;
                        }
                     } catch (Throwable var30) {
                        CrashReport var34 = CrashReport.forThrowable(var30, "mouseReleased event handler");
                        var12.fillCrashDetails(var34);
                        CrashReportCategory var36 = var34.addCategory("Mouse");
                        this.fillMousePositionDetails(var36, var5);
                        var36.setDetail("Button", var13.button());
                        throw new ReportedException(var34);
                     }
                  }
               }
            }

            if (this.minecraft.gui.screen() == null && this.minecraft.gui.overlay() == null) {
               if (var7.button() == 0) {
                  this.isLeftPressed = var6;
               } else if (var7.button() == 2) {
                  this.isMiddlePressed = var6;
               } else if (var7.button() == 1) {
                  this.isRightPressed = var6;
               }

               Key var33 = Type.MOUSE.getOrCreate(var7.button());
               KeyMapping.set(var33, var6);
               if (var6) {
                  KeyMapping.click(var33);
               }
            }
         }
      }
   }

   private void turnPlayer(double var1) {
      new b(false);
      YT var26 = new YT(this.accumulatedDX, this.accumulatedDY);
      var26.R();
      double var7 = (Double)this.minecraft.options.sensitivity().get() * 0.6F + 0.2F;
      double var9 = var7 * var7 * var7;
      double var11 = var9 * 8.0;
      double var3;
      double var5;
      if (this.minecraft.options.smoothCamera) {
         double var13 = this.smoothTurnX.getNewDeltaValue(this.accumulatedDX * var11, var1 * var11);
         double var15 = this.smoothTurnY.getNewDeltaValue(this.accumulatedDY * var11, var1 * var11);
         var3 = var13;
         var5 = var15;
      } else if (this.minecraft.options.getCameraType().isFirstPerson() && this.minecraft.player.isScoping()) {
         this.smoothTurnX.reset();
         this.smoothTurnY.reset();
         var3 = this.accumulatedDX * var9;
         var5 = this.accumulatedDY * var9;
      } else {
         this.smoothTurnX.reset();
         this.smoothTurnY.reset();
         var3 = this.accumulatedDX * var11;
         var5 = this.accumulatedDY * var11;
      }

      this.minecraft.getTutorial().onMouse(var3, var5);
      if (this.minecraft.player != null) {
         LocalPlayer var10000 = this.minecraft.player;
         double var10001 = this.minecraft.options.invertMouseX().get() ? -var3 : var3;
         double var10002 = this.minecraft.options.invertMouseY().get() ? -var5 : var5;
         Object var22 = null;
         double var20 = var10002;
         double var18 = var10001;
         LocalPlayer var17 = var10000;
         ER var23 = _P.n();
         if (var23 != null) {
            var23.z(var18, var20);
         }

         Object[] var24 = new Object[]{var17, var18, var20};
         ((LocalPlayer)var24[0]).turn((Double)var24[1], (Double)var24[2]);
         var10000 = null;
      }
   }

   private void onScroll(long var1, double var3, double var5) {
      if (var1 == this.minecraft.getWindow().handle()) {
         this.minecraft.getFramerateLimitTracker().onInputReceived();
         boolean var7 = (Boolean)this.minecraft.options.discreteMouseScroll().get();
         double var8 = (Double)this.minecraft.options.mouseWheelSensitivity().get();
         double var10 = (var7 ? Math.signum(var3) : var3) * var8;
         double var12 = (var7 ? Math.signum(var5) : var5) * var8;
         if (this.minecraft.gui.overlay() == null) {
            if (this.minecraft.gui.screen() != null) {
               double var14 = this.getScaledXPos(this.minecraft.getWindow());
               double var16 = this.getScaledYPos(this.minecraft.getWindow());
               Screen var10000 = this.minecraft.gui.screen();
               double var28 = var12;
               double var26 = var10;
               double var24 = var16;
               double var22 = var14;
               Screen var18 = var10000;
               this.wrapOperation$bdd000$fabric_screen_api_v1$invokeMouseScrollEvents/* $VF was: wrapOperation$bdd000$fabric-screen-api-v1$invokeMouseScrollEvents */(
                  var18, var22, var24, var26, var28, var0 -> {
                     WrapOperationRuntime.checkArgumentCount(var0, 5, "[net.minecraft.client.gui.screens.Screen, double, double, double, double]");
                     return ((Screen)var0[0]).mouseScrolled((Double)var0[1], (Double)var0[2], (Double)var0[3], (Double)var0[4]);
                  }
               );
               this.minecraft.gui.screen().afterMouseAction();
            } else if (this.minecraft.player != null) {
               Vector2i var32 = this.scrollWheelHandler.onMouseScroll(var10, var12);
               if (var32.x == 0 && var32.y == 0) {
                  return;
               }

               int var15 = var32.y == 0 ? -var32.x : var32.y;
               if (this.minecraft.player.isSpectator()) {
                  if (this.minecraft.gui.hud.getSpectatorGui().isMenuActive()) {
                     this.minecraft.gui.hud.getSpectatorGui().onMouseScrolled(-var15);
                  } else {
                     float var33 = Mth.clamp(this.minecraft.player.getAbilities().getFlyingSpeed() + var32.y * 0.005F, 0.0F, 0.2F);
                     this.minecraft.player.getAbilities().setFlyingSpeed(var33);
                  }
               } else {
                  Inventory var34 = this.minecraft.player.getInventory();
                  int var19 = ScrollWheelHandler.getNextScrollWheelSelection(var15, var34.getSelectedSlot(), Inventory.getSelectionSize());
                  Inventory var35 = var34;
                  Operation var10003 = var0 -> {
                     WrapOperationRuntime.checkArgumentCount(var0, 2, "[net.minecraft.world.entity.player.Inventory, int]");
                     ((Inventory)var0[0]).setSelectedSlot((Integer)var0[1]);
                     return (Void)null;
                  };
                  LocalDoubleRefImpl var20 = new LocalDoubleRefImpl();
                  LocalDoubleRefImpl var21 = new LocalDoubleRefImpl();
                  var20.init(var10);
                  var21.init(var12);
                  this.wrapOperation$zga000$fabric_events_interaction_v0$wrapSelectedSlot$mixinextras$bridge$41/* $VF was: wrapOperation$zga000$fabric-events-interaction-v0$wrapSelectedSlot$mixinextras$bridge$41 */(
                     var35, var19, var10003, var20, var21
                  );
                  var12 = var21.dispose();
                  var10 = var20.dispose();
               }
            }
         }
      }
   }

   private void onDrop(long var1, List<Path> var3, int var4) {
      this.minecraft.getFramerateLimitTracker().onInputReceived();
      if (this.minecraft.gui.screen() != null) {
         this.minecraft.gui.screen().onFilesDrop(var3);
      }

      if (var4 > 0) {
         SystemToast.onFileDropFailure(this.minecraft, var4);
      }
   }
}
