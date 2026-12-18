package net.minecraft.client;

import b.b;
import com.google.common.collect.ImmutableList;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import java.util.Objects;
import java.util.function.Function;
import net.minecraft.client.OptionInstance.CaptionBasedToString;
import net.minecraft.client.OptionInstance.Enum;
import net.minecraft.client.OptionInstance.TooltipSupplier;
import net.minecraft.client.OptionInstance.ValueSet;
import net.minecraft.client.OptionInstance.ValueUpdateListener;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import org.slf4j.Logger;

public final class OptionInstance<T> {
   private static final Logger LOGGER = LogUtils.getLogger();
   public static final Enum<Boolean> BOOLEAN_VALUES = new Enum(ImmutableList.of(Boolean.TRUE, Boolean.FALSE), Codec.BOOL);
   public static final CaptionBasedToString<Boolean> BOOLEAN_TO_STRING = (var0, var1) -> var1 ? CommonComponents.OPTION_ON : CommonComponents.OPTION_OFF;
   public static final ValueUpdateListener<Object> NO_ACTION = var0 -> {};
   private final TooltipSupplier<T> tooltip;
   private final Function<T, Component> toString;
   private final ValueSet<T> values;
   private final Codec<T> codec;
   private final T initialValue;
   private final ValueUpdateListener<? super T> onValueUpdate;
   private final Component caption;
   private T value;

   public OptionInstance(String var1, TooltipSupplier<T> var2, CaptionBasedToString<T> var3, ValueSet<T> var4, T var5, ValueUpdateListener<? super T> var6) {
      this(var1, var2, var3, var4, var4.codec(), (T)var5, var6);
   }

   public OptionInstance(
      String var1, TooltipSupplier<T> var2, CaptionBasedToString<T> var3, ValueSet<T> var4, Codec<T> var5, T var6, ValueUpdateListener<? super T> var7
   ) {
      this.caption = Component.translatable(var1);
      this.tooltip = var2;
      this.toString = var2x -> var3.toString(this.caption, var2x);
      this.values = var4;
      this.codec = var5;
      this.initialValue = (T)var6;
      this.onValueUpdate = var7;
      this.value = this.initialValue;
   }

   public T get() {
      return this.value;
   }

   @Override
   public String toString() {
      return this.caption.getString();
   }

   public ValueSet<T> values() {
      return this.values;
   }

   public void set(T var1) {
      b var3 = new b(true);
      var1 = var1;
      if (!Minecraft.getInstance().isRunning()) {
         this.value = (T)var1;
      } else if (!Objects.equals(this.value, var1)) {
         this.value = (T)var1;
         this.onValueUpdate.valueChanged(var1);
      }

      var3.c(true);
      if (!var3.a()) {
         Object var2 = this.values.validateValue(var1).orElseGet(() -> {
            LOGGER.error("Illegal option value {} for {}", var1, this.caption.getString());
            return this.initialValue;
         });
         if (!Minecraft.getInstance().isRunning()) {
            this.value = (T)var2;
         } else {
            if (!Objects.equals(this.value, var2)) {
               this.value = (T)var2;
               this.onValueUpdate.valueChanged(var2);
            }
         }
      }
   }

   public AbstractWidget createButton(Options var1, int var2, int var3, int var4, ValueUpdateListener<? super T> var5) {
      return (AbstractWidget)this.values.createButton(this.tooltip, var1, var2, var3, var4, var5).apply(this);
   }

   public AbstractWidget createButton(Options var1, int var2, int var3, int var4) {
      return this.createButton(var1, var2, var3, var4, NO_ACTION);
   }

   public AbstractWidget createButton(Options var1) {
      return this.createButton(var1, 0, 0, 150);
   }

   public Codec<T> codec() {
      return this.codec;
   }

   public static OptionInstance<Boolean> createBoolean(String var0, boolean var1, ValueUpdateListener<? super Boolean> var2) {
      return createBoolean(var0, noTooltip(), var1, var2);
   }

   public static OptionInstance<Boolean> createBoolean(String var0, TooltipSupplier<Boolean> var1, boolean var2) {
      return createBoolean(var0, var1, var2, NO_ACTION);
   }

   public static OptionInstance<Boolean> createBoolean(String var0, TooltipSupplier<Boolean> var1, boolean var2, ValueUpdateListener<? super Boolean> var3) {
      return createBoolean(var0, var1, BOOLEAN_TO_STRING, var2, var3);
   }

   public static OptionInstance<Boolean> createBoolean(String var0, boolean var1) {
      return createBoolean(var0, noTooltip(), var1, NO_ACTION);
   }

   public static OptionInstance<Boolean> createBoolean(
      String var0, TooltipSupplier<Boolean> var1, CaptionBasedToString<Boolean> var2, boolean var3, ValueUpdateListener<? super Boolean> var4
   ) {
      return new OptionInstance<>(var0, var1, var2, BOOLEAN_VALUES, var3, var4);
   }

   public static <T> TooltipSupplier<T> cachedConstantTooltip(Component var0) {
      return var1 -> Tooltip.create(var0);
   }

   public static <T> TooltipSupplier<T> noTooltip() {
      return var0 -> null;
   }
}
