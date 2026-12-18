package net.minecraft.client.gui.components.events;

import a.C0B;
import a.G6;
import a.J3;
import a.Ja;
import a.Je;
import a.aW;
import a.nW;
import b.b;
import com.mojang.datafixers.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.ListIterator;
import java.util.Optional;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import net.minecraft.client.gui.ComponentPath;
import net.minecraft.client.gui.navigation.FocusNavigationEvent;
import net.minecraft.client.gui.navigation.ScreenAxis;
import net.minecraft.client.gui.navigation.ScreenDirection;
import net.minecraft.client.gui.navigation.ScreenPosition;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.navigation.FocusNavigationEvent.ArrowNavigation;
import net.minecraft.client.gui.navigation.FocusNavigationEvent.TabNavigation;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.input.PreeditEvent;
import org.joml.Vector2i;

public interface ContainerEventHandler extends GuiEventListener {
   List<? extends GuiEventListener> children();

   boolean isDragging();

   void setFocused(GuiEventListener var1);

   default void setFocused(boolean var1) {
      if (!var1) {
         this.setFocused(null);
      }
   }

   default ComponentPath nextFocusPath(FocusNavigationEvent var1) {
      GuiEventListener var2 = this.getFocused();
      if (var2 != null) {
         ComponentPath var3 = var2.nextFocusPath(var1);
         if (var3 != null) {
            return ComponentPath.path(this, var3);
         }
      }

      if (var1 instanceof TabNavigation var5) {
         return this.handleTabNavigation(var5);
      } else {
         return var1 instanceof ArrowNavigation var4 ? this.handleArrowNavigation(var4) : null;
      }
   }

   default ComponentPath getCurrentFocusPath() {
      GuiEventListener var1 = this.getFocused();
      return var1 != null ? ComponentPath.path(this, var1.getCurrentFocusPath()) : null;
   }

   void setDragging(boolean var1);

   default boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      Optional var3 = this.getChildAt(var1.x(), var1.y());
      if (var3.isEmpty()) {
         return false;
      }

      GuiEventListener var4 = (GuiEventListener)var3.get();
      if (var4.mouseClicked(var1, var2) && var4.shouldTakeFocusAfterInteraction()) {
         this.setFocused(var4);
         if (var1.button() == 0) {
            this.setDragging(true);
         }
      }

      return true;
   }

   default boolean mouseReleased(MouseButtonEvent var1) {
      b var2 = new b(true);
      var1 = var1;
      if (this instanceof ChatScreen) {
         C0B var3 = G6.f(1.0);
         Ja var4 = new Ja(var3.nk(), var3.nL(), aW.s(var1.button()));
         var4.R();
         if (var4.w()) {
            var2.d(true);
         }
      }

      if (var2.a()) {
         return (Boolean)var2.b();
      }

      if (var1.button() == 0 && this.isDragging()) {
         this.setDragging(false);
         if (this.getFocused() != null) {
            return this.getFocused().mouseReleased(var1);
         }
      }

      return false;
   }

   default boolean mouseDragged(MouseButtonEvent var1, double var2, double var4) {
      b var6 = new b(true);
      var1 = var1;
      if (this instanceof ChatScreen var7) {
         C0B var16 = G6.f(1.0);
         nW var9 = G6.L();
         double var10 = var7.width == 0 ? 0.0 : var2 * var9.sY() / var7.width;
         double var12 = var7.height == 0 ? 0.0 : var4 * var9.s8() / var7.height;
         J3 var14 = new J3(var16.nk(), var16.nL(), aW.s(var1.button()), var10, var12);
         var14.R();
         if (var14.w()) {
            var6.d(true);
         }
      }

      if (var6.a()) {
         return (Boolean)var6.b();
      } else {
         return this.getFocused() != null && this.isDragging() && var1.button() == 0 ? this.getFocused().mouseDragged(var1, var2, var4) : false;
      }
   }

   default boolean keyReleased(KeyEvent var1) {
      return this.getFocused() != null && this.getFocused().keyReleased(var1);
   }

   default boolean preeditUpdated(PreeditEvent var1) {
      return this.getFocused() != null && this.getFocused().preeditUpdated(var1);
   }

   private ComponentPath handleTabNavigation(TabNavigation var1) {
      boolean var2 = var1.forward();
      GuiEventListener var3 = this.getFocused();
      ArrayList var4 = new ArrayList<>(this.children());
      Collections.sort(var4, Comparator.comparingInt(var0 -> var0.getTabOrderGroup()));
      int var6 = var4.indexOf(var3);
      int var5;
      if (var3 != null && var6 >= 0) {
         var5 = var6 + (var2 ? 1 : 0);
      } else if (var2) {
         var5 = 0;
      } else {
         var5 = var4.size();
      }

      ListIterator var7 = var4.listIterator(var5);
      BooleanSupplier var8 = var2 ? var7::hasNext : var7::hasPrevious;
      Supplier var9 = var2 ? var7::next : var7::previous;

      while (var8.getAsBoolean()) {
         GuiEventListener var10 = (GuiEventListener)var9.get();
         ComponentPath var11 = var10.nextFocusPath(var1);
         if (var11 != null) {
            return ComponentPath.path(this, var11);
         }
      }

      return null;
   }

   private ComponentPath handleArrowNavigation(ArrowNavigation var1) {
      GuiEventListener var2 = this.getFocused();
      ScreenDirection var3 = var1.direction();
      if (var2 == null) {
         if (var1.previousFocus() != null) {
            return ComponentPath.path(this, this.nextFocusPathInDirection(var1.previousFocus(), var1.direction(), null, var1));
         }

         ScreenRectangle var5 = this.getBorderForArrowNavigation(var3.getOpposite());
         return ComponentPath.path(this, this.nextFocusPathInDirection(var5, var3, null, var1));
      } else {
         ScreenRectangle var4 = var2.getBorderForArrowNavigation(var3);
         return ComponentPath.path(this, this.nextFocusPathInDirection(var4, var1.direction(), var2, var1.with(var4)));
      }
   }

   private ComponentPath nextFocusPathInDirection(ScreenRectangle var1, ScreenDirection var2, GuiEventListener var3, ArrowNavigation var4) {
      ScreenAxis var5 = var2.getAxis();
      ScreenAxis var6 = var5.orthogonal();
      ScreenDirection var7 = var6.getPositive();
      int var8 = var1.getBoundInDirection(var2.getOpposite());
      ArrayList var9 = new ArrayList();

      for (GuiEventListener var11 : this.children()) {
         if (var11 != var3) {
            ScreenRectangle var12 = var11.getRectangle();
            if (var12.overlapsInAxis(var1, var6)) {
               int var13 = var12.getBoundInDirection(var2.getOpposite());
               if (var2.isAfter(var13, var8)) {
                  var9.add(var11);
               } else if (var13 == var8 && var2.isAfter(var12.getBoundInDirection(var2), var1.getBoundInDirection(var2))) {
                  var9.add(var11);
               }
            }
         }
      }

      Comparator var15 = Comparator.comparing(var1x -> var1x.getRectangle().getBoundInDirection(var2.getOpposite()), var2.coordinateValueComparator());
      Comparator var16 = Comparator.comparing(var1x -> var1x.getRectangle().getBoundInDirection(var7.getOpposite()), var7.coordinateValueComparator());
      var9.sort(var15.thenComparing(var16));

      for (GuiEventListener var18 : var9) {
         ComponentPath var14 = var18.nextFocusPath(var4);
         if (var14 != null) {
            return var14;
         }
      }

      return this.nextFocusPathVaguelyInDirection(var1, var2, var3, var4);
   }

   default boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      return this.getChildAt(var1, var3).filter(var8 -> var8.mouseScrolled(var1, var3, var5, var7)).isPresent();
   }

   default boolean isFocused() {
      return this.getFocused() != null;
   }

   default Optional<GuiEventListener> getChildAt(double var1, double var3) {
      for (GuiEventListener var6 : this.children()) {
         if (var6.isMouseOver(var1, var3)) {
            return Optional.of(var6);
         }
      }

      return Optional.empty();
   }

   default boolean charTyped(CharacterEvent var1) {
      b var2 = new b(true);
      var1 = var1;
      if (this instanceof ChatScreen) {
         Je var3 = new Je((char)var1.codepoint());
         var3.R();
         if (var3.w()) {
            var2.d(true);
         }
      }

      return var2.a() ? (Boolean)var2.b() : this.getFocused() != null && this.getFocused().charTyped(var1);
   }

   GuiEventListener getFocused();

   default boolean keyPressed(KeyEvent var1) {
      return this.getFocused() != null && this.getFocused().keyPressed(var1);
   }

   private ComponentPath nextFocusPathVaguelyInDirection(ScreenRectangle var1, ScreenDirection var2, GuiEventListener var3, FocusNavigationEvent var4) {
      ScreenAxis var5 = var2.getAxis();
      ScreenAxis var6 = var5.orthogonal();
      ArrayList var7 = new ArrayList();
      ScreenPosition var8 = ScreenPosition.of(var5, var1.getBoundInDirection(var2), var1.getCenterInAxis(var6));

      for (GuiEventListener var10 : this.children()) {
         if (var10 != var3) {
            ScreenRectangle var11 = var10.getRectangle();
            ScreenPosition var12 = ScreenPosition.of(var5, var11.getBoundInDirection(var2.getOpposite()), var11.getCenterInAxis(var6));
            if (var2.isAfter(var12.getCoordinate(var5), var8.getCoordinate(var5))) {
               long var13 = Vector2i.distanceSquared(var8.x(), var8.y(), var12.x(), var12.y());
               var7.add(Pair.of(var10, var13));
            }
         }
      }

      var7.sort(Comparator.comparingDouble(Pair::getSecond));

      for (Pair var16 : var7) {
         ComponentPath var17 = ((GuiEventListener)var16.getFirst()).nextFocusPath(var4);
         if (var17 != null) {
            return var17;
         }
      }

      return null;
   }

   default ScreenRectangle getBorderForArrowNavigation(ScreenDirection var1) {
      GuiEventListener var2 = this.getFocused();
      return var2 != null ? var2.getBorderForArrowNavigation(var1) : super.getBorderForArrowNavigation(var1);
   }
}
