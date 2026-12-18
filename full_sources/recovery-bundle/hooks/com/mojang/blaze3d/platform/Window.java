package com.mojang.blaze3d.platform;

import a.G6;
import a.Y3;
import a._P;
import b.b;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.GLFWErrorCapture;
import com.mojang.blaze3d.GLFWErrorScope;
import com.mojang.blaze3d.GLFWErrorCapture.Error;
import com.mojang.blaze3d.platform.Window.WindowInitFailed;
import com.mojang.blaze3d.platform.cursor.CursorType;
import com.mojang.blaze3d.systems.BackendCreationException;
import com.mojang.blaze3d.systems.GpuBackend;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.logging.LogUtils;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.IntSupplier;
import java.util.function.LongSupplier;
import java.util.function.Supplier;
import net.caffeinemc.mods.sodium.client.compatibility.workarounds.amd.AmdWorkarounds;
import net.caffeinemc.mods.sodium.client.compatibility.workarounds.nvidia.NvidiaWorkarounds;
import net.caffeinemc.mods.sodium.client.services.PlatformRuntimeInformation;
import net.minecraft.CrashReport;
import net.minecraft.CrashReportCategory;
import net.minecraft.ReportedException;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.resources.IoSupplier;
import net.minecraft.util.Util;
import net.minecraft.util.Util.OS;
import org.lwjgl.PointerBuffer;
import org.lwjgl.glfw.Callbacks;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.glfw.GLFWImage;
import org.lwjgl.glfw.GLFWWindowCloseCallback;
import org.lwjgl.glfw.GLFWImage.Buffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;

public final class Window implements AutoCloseable {
   private static final Logger LOGGER = LogUtils.getLogger();
   public static final int BASE_WIDTH = 320;
   public static final int BASE_HEIGHT = 240;
   private final GLFWErrorCallback defaultErrorCallback = GLFWErrorCallback.create(this::defaultErrorCallback);
   private final WindowEventHandler eventHandler;
   private final MonitorManager monitorManager;
   public long handle;
   private int windowedX;
   private int windowedY;
   private int windowedWidth;
   private int windowedHeight;
   private Optional<VideoMode> preferredFullscreenVideoMode;
   private boolean fullscreen;
   private boolean actuallyFullscreen;
   private int x;
   private int y;
   private int width;
   private int height;
   private int framebufferWidth;
   private int framebufferHeight;
   private int guiScaledWidth;
   private int guiScaledHeight;
   private int guiScale;
   private String errorSection = "";
   private boolean dirty;
   private boolean vsync;
   private boolean iconified;
   private boolean focused = true;
   private boolean minimized;
   private boolean allowCursorChanges;
   private CursorType currentCursor = CursorType.DEFAULT;
   private final boolean exclusiveFullscreen;
   private final GpuBackend backend;

   public Window(WindowEventHandler var1, DisplayData var2, String var3, boolean var4, String var5, MonitorManager var6, GpuBackend var7) throws BackendCreationException {
      this.monitorManager = var6;
      this.exclusiveFullscreen = var4;
      this.setBootErrorCallback();
      this.setErrorSection("Pre startup");
      this.eventHandler = var1;
      Optional var8 = VideoMode.read(var3);
      if (var8.isPresent()) {
         this.preferredFullscreenVideoMode = var8;
      } else if (var2.fullscreenWidth().isPresent() && var2.fullscreenHeight().isPresent()) {
         this.preferredFullscreenVideoMode = Optional.of(new VideoMode(var2.fullscreenWidth().getAsInt(), var2.fullscreenHeight().getAsInt(), 8, 8, 8, 60));
      } else {
         this.preferredFullscreenVideoMode = Optional.empty();
      }

      this.actuallyFullscreen = this.fullscreen = var2.isFullscreen();
      Monitor var9 = var6.getMonitor(GLFW.glfwGetPrimaryMonitor());
      this.windowedWidth = this.width = allowedWindowMinSize(var2.width());
      this.windowedHeight = this.height = allowedWindowMinSize(var2.height());
      this.handle = this.createWindow(var7, this.width, this.height, var5, this.fullscreen && var9 != null ? var9.monitor() : 0L);
      this.backend = var7;
      if (var9 != null) {
         VideoMode var10 = var9.getPreferredVidMode(this.fullscreen ? this.preferredFullscreenVideoMode : Optional.empty());
         this.windowedX = this.x = var9.x() + var10.getWidth() / 2 - this.width / 2;
         this.windowedY = this.y = var9.y() + var10.getHeight() / 2 - this.height / 2;
      } else {
         int[] var12 = new int[1];
         int[] var11 = new int[1];
         GLFW.glfwGetWindowPos(this.handle, var12, var11);
         this.windowedX = this.x = var12[0];
         this.windowedY = this.y = var11[0];
      }

      this.setMode();
      this.refreshFramebufferSize();
      GLFW.glfwSetFramebufferSizeCallback(this.handle, this::onFramebufferResize);
      GLFW.glfwSetWindowPosCallback(this.handle, this::onMove);
      GLFW.glfwSetWindowSizeCallback(this.handle, this::onResize);
      GLFW.glfwSetWindowFocusCallback(this.handle, this::onFocus);
      GLFW.glfwSetCursorEnterCallback(this.handle, this::onEnter);
      GLFW.glfwSetWindowIconifyCallback(this.handle, this::onIconify);
   }

   @Override
   public void close() {
      new b(false);
      new Y3().R();
      RenderSystem.assertOnRenderThread();
      Callbacks.glfwFreeCallbacks(this.handle);
      GLFW.glfwSetErrorCallback(null);
      this.defaultErrorCallback.close();
      GLFW.glfwDestroyWindow(this.handle);
   }

   public long handle() {
      return this.handle;
   }

   private void setMode() {
      boolean var1 = GLFW.glfwGetWindowMonitor(this.handle) != 0L;
      if (this.fullscreen) {
         Monitor var2 = this.monitorManager.findBestMonitor(this);
         if (var2 == null) {
            LOGGER.warn("Failed to find suitable monitor for fullscreen mode");
            this.fullscreen = false;
         } else {
            if (MacosUtil.IS_MACOS) {
               MacosUtil.exitNativeFullscreen(this);
            }

            VideoMode var3 = var2.getPreferredVidMode(this.preferredFullscreenVideoMode);
            if (!var1) {
               this.windowedX = this.x;
               this.windowedY = this.y;
               this.windowedWidth = allowedWindowMinSize(this.width);
               this.windowedHeight = allowedWindowMinSize(this.height);
            }

            this.x = 0;
            this.y = 0;
            this.width = allowedWindowMinSize(var3.getWidth());
            this.height = allowedWindowMinSize(var3.getHeight());
            GLFW.glfwSetWindowMonitor(this.handle, var2.monitor(), this.x, this.y, this.width, this.height, var3.getRefreshRate());
            if (MacosUtil.IS_MACOS) {
               MacosUtil.clearResizableBit(this);
            }
         }
      } else {
         this.x = this.windowedX;
         this.y = this.windowedY;
         this.width = allowedWindowMinSize(this.windowedWidth);
         this.height = allowedWindowMinSize(this.windowedHeight);
         GLFW.glfwSetWindowMonitor(this.handle, 0L, this.x, this.y, this.width, this.height, -1);
      }
   }

   public static String getPlatform() {
      int var0 = GLX.getGlfwPlatform();

      return switch (var0) {
         case 0 -> "<error>";
         case 393217 -> "win32";
         case 393218 -> "cocoa";
         case 393219 -> "wayland";
         case 393220 -> "x11";
         case 393221 -> "null";
         default -> String.format(Locale.ROOT, "unknown (%08X)", var0);
      };
   }

   public GpuBackend backend() {
      return this.backend;
   }

   public int getY() {
      return this.y;
   }

   public void setTitle(String var1) {
      GLFW.glfwSetWindowTitle(this.handle, var1);
   }

   public boolean isFullscreen() {
      return this.fullscreen;
   }

   public int getX() {
      return this.x;
   }

   public Monitor findBestMonitor() {
      return this.monitorManager.findBestMonitor(this);
   }

   public void changeFullscreenVideoMode() {
      if (this.fullscreen && this.dirty) {
         this.dirty = false;
         this.setMode();
         this.eventHandler.framebufferSizeChanged();
      }
   }

   public void defaultErrorCallback(int var1, long var2) {
      if (!RenderSystem.isOnRenderThread()) {
         LOGGER.error("Error callback from invalid thread ({})", Thread.currentThread().getName());
      }

      String var4 = MemoryUtil.memUTF8(var2);
      LOGGER.error("########## GL ERROR ##########");
      LOGGER.error("@ {}", this.errorSection);
      LOGGER.error("{}: {}", var1, var4);
   }

   private void setBootErrorCallback() {
      GLFW.glfwSetErrorCallback(Window::bootCrash);
   }

   public static void checkGlfwError(BiConsumer<Integer, String> var0) {
      MemoryStack var1 = MemoryStack.stackPush();

      try {
         PointerBuffer var2 = var1.mallocPointer(1);
         int var3 = GLFW.glfwGetError(var2);
         if (var3 != 0) {
            long var4 = var2.get();
            String var6 = var4 == 0L ? "" : MemoryUtil.memUTF8(var4);
            var0.accept(var3, var6);
         }
      } catch (Throwable var8) {
         if (var1 != null) {
            try {
               var1.close();
            } catch (Throwable var7) {
               var8.addSuppressed(var7);
            }
         }

         throw var8;
      }

      if (var1 != null) {
         var1.close();
      }
   }

   public float getAppropriateLineWidth() {
      return Math.max(2.5F, this.getWidth() / 1920.0F * 2.5F);
   }

   public int getRefreshRate() {
      RenderSystem.assertOnRenderThread();
      return GLX._getRefreshRate(this);
   }

   private long createWindow(GpuBackend var1, int var2, int var3, String var4, long var5) throws BackendCreationException {
      return createGlfwWindow(var2, var3, var4, var5, var1);
   }

   private boolean isSoftScreen() {
      return Util.getPlatform() == OS.WINDOWS && this.fullscreen && !this.exclusiveFullscreen;
   }

   public int getScreenWidth() {
      return this.width;
   }

   public static long createGlfwWindow(int var0, int var1, String var2, long var3, GpuBackend var5) throws BackendCreationException {
      GLFWErrorCapture var6 = new GLFWErrorCapture();
      GLFWErrorScope var9 = new GLFWErrorScope(var6);

      long var7;
      try {
         var5.setWindowHints();
         GLFW.glfwWindowHint(131076, 0);
         long var17 = 0L;
         long var15 = var3;
         String var14 = var2;
         int var13 = var1;
         int var12 = var0;
         var7 = redirect$bhk000$sodium$wrapGlfwCreateWindow(var12, var13, var14, var15, var17);
         if (var7 == 0L) {
            var5.handleWindowCreationErrors(var6.firstError());
         }
      } catch (Throwable var20) {
         try {
            var9.close();
         } catch (Throwable var19) {
            var20.addSuppressed(var19);
         }

         throw var20;
      }

      var9.close();

      for (Error var10 : var6) {
         LOGGER.error("GLFW error collected during GL backend initialization: {}", var10);
      }

      return var7;
   }

   public int getScreenHeight() {
      return this.height;
   }

   private static int allowedWindowMinSize(int var0) {
      return Math.max(var0, 1);
   }

   public int getGuiScale() {
      return this.guiScale;
   }

   public boolean isIconified() {
      return this.iconified;
   }

   public void selectCursor(CursorType var1) {
      CursorType var2 = this.allowCursorChanges ? var1 : CursorType.DEFAULT;
      if (this.currentCursor != var2) {
         this.currentCursor = var2;
         var2.select(this);
      }
   }

   private void refreshFramebufferSize() {
      int[] var1 = new int[1];
      int[] var2 = new int[1];
      GLFW.glfwGetFramebufferSize(this.handle, var1, var2);
      var2[0] = this.isSoftScreen() ? var2[0] - 1 : var2[0];
      this.framebufferWidth = var1[0] > 0 ? var1[0] : 1;
      this.framebufferHeight = var2[0] > 0 ? var2[0] : 1;
   }

   private void onFramebufferResize(long var1, int var3, int var4) {
      if (var1 == this.handle) {
         int var5 = this.getWidth();
         int var6 = this.getHeight();
         if (var3 != 0 && var4 != 0) {
            int var7 = this.isSoftScreen() ? var4 - 1 : var4;
            if (var3 != var5 || var7 != var6 || this.minimized) {
               this.minimized = false;
               this.framebufferWidth = var3;
               this.framebufferHeight = var7;

               try {
                  this.eventHandler.framebufferSizeChanged();
               } catch (Exception var11) {
                  CrashReport var9 = CrashReport.forThrowable(var11, "Window resize");
                  CrashReportCategory var10 = var9.addCategory("Window Dimensions");
                  var10.setDetail("Old", var5 + "x" + var6);
                  var10.setDetail("New", var3 + "x" + var4);
                  throw new ReportedException(var9);
               }
            }
         } else {
            this.minimized = true;
         }
      }
   }

   private static void bootCrash(int var0, long var1) {
      String var3 = "GLFW error " + var0 + ": " + MemoryUtil.memUTF8(var1);
      MessageBox.error(var3 + ".\n\nPlease make sure you have up-to-date drivers (see aka.ms/mcdriver for instructions).");
      throw new WindowInitFailed(var3);
   }

   private void onResize(long var1, int var3, int var4) {
      this.width = var3;
      this.height = var4;
   }

   private void onFocus(long var1, boolean var3) {
      if (var1 == this.handle) {
         this.focused = var3;
      }
   }

   private void onIconify(long var1, boolean var3) {
      this.iconified = var3;
      b var4 = new b(false);
      _P.f().K(var3);
      if (!var4.a()) {
         ;
      }
   }

   private long wrapOperation$bhk000$sodium$wrapGlfwCreateWindowForge(IntSupplier var1, IntSupplier var2, Supplier var3, LongSupplier var4, Operation var5) {
      boolean var6 = !PlatformRuntimeInformation.getInstance().platformHasEarlyLoadingScreen();
      if (var6) {
         NvidiaWorkarounds.applyEnvironmentChanges();
         AmdWorkarounds.applyEnvironmentChanges();
      }

      try {
         return (Long)var5.call(new Object[]{var1, var2, var3, var4});
      } finally {
         if (var6) {
            NvidiaWorkarounds.undoEnvironmentChanges();
            AmdWorkarounds.undoEnvironmentChanges();
         }
      }
   }

   private static long redirect$bhk000$sodium$wrapGlfwCreateWindow(int var0, int var1, CharSequence var2, long var3, long var5) {
      NvidiaWorkarounds.applyEnvironmentChanges();
      AmdWorkarounds.applyEnvironmentChanges();

      long var7;
      try {
         var7 = GLFW.glfwCreateWindow(var0, var1, var2, var3, var5);
      } finally {
         NvidiaWorkarounds.undoEnvironmentChanges();
         AmdWorkarounds.undoEnvironmentChanges();
      }

      return var7;
   }

   public void setWindowCloseCallback(Runnable var1) {
      GLFWWindowCloseCallback var2 = GLFW.glfwSetWindowCloseCallback(this.handle, var1x -> var1.run());
      if (var2 != null) {
         var2.free();
      }
   }

   public void toggleFullScreen() {
      this.fullscreen = !this.fullscreen;
   }

   public void setDefaultErrorCallback() {
      GLFWErrorCallback var1 = GLFW.glfwSetErrorCallback(this.defaultErrorCallback);
      if (var1 != null) {
         var1.free();
      }
   }

   public void setWindowed(int var1, int var2) {
      this.windowedWidth = allowedWindowMinSize(var1);
      this.windowedHeight = allowedWindowMinSize(var2);
      this.fullscreen = false;
      this.setMode();
   }

   public void updateRawMouseInput(boolean var1) {
      InputConstants.updateRawMouseInput(this, var1);
   }

   public void setErrorSection(String var1) {
      this.errorSection = var1;
   }

   public void setAllowCursorChanges(boolean var1) {
      this.allowCursorChanges = var1;
   }

   public int getGuiScaledWidth() {
      return this.guiScaledWidth;
   }

   public boolean shouldClose() {
      return GLX._shouldClose(this);
   }

   public boolean isMinimized() {
      return this.minimized;
   }

   public void updateFullscreenIfChanged() {
      if (this.fullscreen != this.actuallyFullscreen) {
         this.actuallyFullscreen = this.fullscreen;

         try {
            this.setMode();
            this.eventHandler.framebufferSizeChanged();
         } catch (Exception var2) {
            LOGGER.error("Couldn't toggle fullscreen", var2);
         }
      }
   }

   public int calculateScale(int var1, boolean var2) {
      int var3 = 1;

      while (
         var3 != var1
            && var3 < this.framebufferWidth
            && var3 < this.framebufferHeight
            && this.framebufferWidth / (var3 + 1) >= 320
            && this.framebufferHeight / (var3 + 1) >= 240
      ) {
         var3++;
      }

      if (var2 && var3 % 2 != 0) {
         var3++;
      }

      return var3;
   }

   public void setGuiScale(int var1) {
      this.guiScale = var1;
      double var2 = var1;
      int var4 = (int)(this.framebufferWidth / var2);
      this.guiScaledWidth = this.framebufferWidth / var2 > var4 ? var4 + 1 : var4;
      int var5 = (int)(this.framebufferHeight / var2);
      this.guiScaledHeight = this.framebufferHeight / var2 > var5 ? var5 + 1 : var5;
      b var6 = new b(false);
      G6.Q();
      if (!var6.a()) {
         ;
      }
   }

   public int getGuiScaledHeight() {
      return this.guiScaledHeight;
   }

   public boolean isFocused() {
      return this.focused;
   }

   private void onMove(long var1, int var3, int var4) {
      this.x = var3;
      this.y = var4;
   }

   public int getWidth() {
      return this.framebufferWidth;
   }

   public int getHeight() {
      return this.framebufferHeight;
   }

   private void onEnter(long var1, boolean var3) {
      if (var3) {
         this.eventHandler.cursorEntered();
      }
   }

   public void setWidth(int var1) {
      this.framebufferWidth = var1;
      b var2 = new b(false);
      G6.Q();
      if (!var2.a()) {
         ;
      }
   }

   public void setHeight(int var1) {
      this.framebufferHeight = var1;
      b var2 = new b(false);
      G6.Q();
      if (!var2.a()) {
         ;
      }
   }

   public void setIcon(PackResources var1, IconSet var2) throws IOException {
      int var3 = GLX.getGlfwPlatform();
      switch (var3) {
         case 393217:
         case 393220:
            List var4 = var2.getStandardIcons(var1);
            ArrayList var5 = new ArrayList(var4.size());

            try {
               MemoryStack var6 = MemoryStack.stackPush();

               try {
                  Buffer var7 = GLFWImage.malloc(var4.size(), var6);

                  for (int var8 = 0; var8 < var4.size(); var8++) {
                     NativeImage var9 = NativeImage.read((InputStream)((IoSupplier)var4.get(var8)).get());

                     try {
                        ByteBuffer var10 = MemoryUtil.memAlloc(var9.getWidth() * var9.getHeight() * 4);
                        var5.add(var10);
                        var10.asIntBuffer().put(var9.getPixelsABGR());
                        var7.position(var8);
                        var7.width(var9.getWidth());
                        var7.height(var9.getHeight());
                        var7.pixels(var10);
                     } catch (Throwable var20) {
                        if (var9 != null) {
                           try {
                              var9.close();
                           } catch (Throwable var19) {
                              var20.addSuppressed(var19);
                           }
                        }

                        throw var20;
                     }

                     if (var9 != null) {
                        var9.close();
                     }
                  }

                  GLFW.glfwSetWindowIcon(this.handle, (Buffer)var7.position(0));
               } catch (Throwable var21) {
                  if (var6 != null) {
                     try {
                        var6.close();
                     } catch (Throwable var18) {
                        var21.addSuppressed(var18);
                     }
                  }

                  throw var21;
               }

               if (var6 != null) {
                  var6.close();
               }
               break;
            } finally {
               var5.forEach(MemoryUtil::memFree);
            }
         case 393218:
            MacosUtil.loadIcon(var2.getMacIcon(var1));
         case 393219:
         case 393221:
            break;
         default:
            LOGGER.warn("Not setting icon for unrecognized platform: {}", var3);
      }
   }

   public void setPreferredFullscreenVideoMode(Optional<VideoMode> var1) {
      boolean var2 = !var1.equals(this.preferredFullscreenVideoMode);
      this.preferredFullscreenVideoMode = var1;
      if (var2) {
         this.dirty = true;
      }
   }

   public Optional<VideoMode> getPreferredFullscreenVideoMode() {
      return this.preferredFullscreenVideoMode;
   }
}
