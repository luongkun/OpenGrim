package net.minecraft.client;

import a.Yb;
import a.lV;
import b.b;
import com.google.common.collect.Maps;
import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.platform.InputConstants.Key;
import com.mojang.blaze3d.platform.InputConstants.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.client.KeyMapping.Category;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.network.chat.Component;

public class KeyMapping implements Comparable<KeyMapping>, ,  {
   private static final Map<String, KeyMapping> ALL = Maps.newHashMap();
   private static final Map<Key, List<KeyMapping>> MAP = Maps.newHashMap();
   private final String name;
   private final Key defaultKey;
   private final Category category;
   public Key key;
   private boolean isDown;
   private int clickCount;
   private final int order;

   public String getName() {
      return this.name;
   }

   public KeyMapping(String var1, int var2, Category var3) {
      this(var1, Type.KEYSYM, var2, var3);
   }

   public KeyMapping(String var1, Type var2, int var3, Category var4, int var5) {
      this.name = var1;
      this.key = var2.getOrCreate(var3);
      this.defaultKey = this.key;
      this.category = var4;
      this.order = var5;
      ALL.put(var1, this);
      this.registerMapping(this.key);
   }

   public KeyMapping(String var1, Type var2, int var3, Category var4) {
      this(var1, var2, var3, var4, 0);
   }

   public static KeyMapping get(String var0) {
      return ALL.get(var0);
   }

   public int compareTo(KeyMapping var1) {
      if (this.category == var1.category) {
         return this.order == var1.order
            ? I18n.get(this.name, new Object[0]).compareTo(I18n.get(var1.name, new Object[0]))
            : Integer.compare(this.order, var1.order);
      } else {
         return Integer.compare(Category.SORT_ORDER.indexOf(this.category), Category.SORT_ORDER.indexOf(var1.category));
      }
   }

   public boolean matches(KeyEvent var1) {
      return var1.key() == InputConstants.UNKNOWN.getValue()
         ? this.key.getType() == Type.SCANCODE && this.key.getValue() == var1.scancode()
         : this.key.getType() == Type.KEYSYM && this.key.getValue() == var1.key();
   }

   public boolean matches(Key var1) {
      return this.key.equals(var1);
   }

   public static void set(Key var0, boolean var1) {
      forAllKeyMappings(var0, var1x -> var1x.setDown(var1));
   }

   public boolean isDefault() {
      return this.key.equals(this.defaultKey);
   }

   protected void release() {
      this.clickCount = 0;
      this.setDown(false);
   }

   public static void setAll() {
      Window var0 = Minecraft.getInstance().getWindow();

      for (KeyMapping var2 : ALL.values()) {
         if (var2.shouldSetOnIngameFocus()) {
            var2.setDown(InputConstants.isKeyDown(var0, var2.key.getValue()));
         }
      }
   }

   public void setKey(Key var1) {
      this.key = var1;
   }

   public Category getCategory() {
      return this.category;
   }

   public Key getDefaultKey() {
      return this.defaultKey;
   }

   public boolean same(KeyMapping var1) {
      return this.key.equals(var1.key);
   }

   public boolean isUnbound() {
      return this.key.equals(InputConstants.UNKNOWN);
   }

   public void setDown(boolean var1) {
      this.isDown = var1;
   }

   public boolean isDown() {
      return this.isDown;
   }

   public String saveString() {
      return this.key.getName();
   }

   public static void releaseAll() {
      for (KeyMapping var1 : ALL.values()) {
         var1.release();
      }
   }

   public static void click(Key var0) {
      b var1 = new b(true);
      var0 = var0;
      Yb var2 = new Yb(lV.P(MAP.getOrDefault(var0, List.of())));
      var2.R();
      if (var2.w()) {
         var1.c(true);
      }

      if (!var1.a()) {
         forAllKeyMappings(var0, var0x -> var0x.clickCount++);
      }
   }

   public static void restoreToggleStatesOnScreenClosed() {
      for (KeyMapping var1 : ALL.values()) {
         if (var1 instanceof ToggleKeyMapping var2 && var2.shouldRestoreStateOnScreenClosed()) {
            var2.setDown(true);
         }
      }
   }

   public int fabric_getTimesPressed() {
      return this.clickCount;
   }

   protected boolean shouldSetOnIngameFocus() {
      return this.key.getType() == Type.KEYSYM && this.key.getValue() != InputConstants.UNKNOWN.getValue();
   }

   public boolean matchesMouse(MouseButtonEvent var1) {
      return this.key.getType() == Type.MOUSE && this.key.getValue() == var1.button();
   }

   public static Supplier<Component> createNameSupplier(String var0) {
      KeyMapping var1 = ALL.get(var0);
      return var1 == null ? () -> Component.translatable(var0) : var1::getTranslatedKeyMessage;
   }

   private void registerMapping(Key var1) {
      MAP.computeIfAbsent(var1, var0 -> new ArrayList<>()).add(this);
   }

   public static void resetMapping() {
      MAP.clear();

      for (KeyMapping var1 : ALL.values()) {
         var1.registerMapping(var1.key);
      }
   }

   public Key fabric_getBoundKey() {
      return this.key;
   }

   public boolean consumeClick() {
      if (this.clickCount == 0) {
         return false;
      }

      this.clickCount--;
      return true;
   }

   private static void forAllKeyMappings(Key var0, Consumer<KeyMapping> var1) {
      List var2 = MAP.get(var0);
      if (var2 != null && !var2.isEmpty()) {
         for (KeyMapping var4 : var2) {
            var1.accept(var4);
         }
      }
   }

   public static void resetToggleKeys() {
      for (KeyMapping var1 : ALL.values()) {
         if (var1 instanceof ToggleKeyMapping var2) {
            var2.reset();
         }
      }
   }

   public Component getTranslatedKeyMessage() {
      return this.key.getDisplayName();
   }
}
