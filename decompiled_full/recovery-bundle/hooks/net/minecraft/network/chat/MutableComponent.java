package net.minecraft.network.chat;

import a.Li;
import b.b;
import com.google.common.collect.Lists;
import java.util.List;
import java.util.function.UnaryOperator;
import net.minecraft.ChatFormatting;
import net.minecraft.locale.Language;
import net.minecraft.util.FormattedCharSequence;

public final class MutableComponent implements Component {
   private final ComponentContents contents;
   private final List<Component> siblings;
   private Style style;
   private FormattedCharSequence visualOrderText = FormattedCharSequence.EMPTY;
   private Language decomposedWith;

   MutableComponent(ComponentContents var1, List<Component> var2, Style var3) {
      this.contents = var1;
      this.siblings = var2;
      this.style = var3;
   }

   @Override
   public boolean equals(Object var1) {
      return this == var1
         ? true
         : var1 instanceof MutableComponent var2 && this.contents.equals(var2.contents) && this.style.equals(var2.style) && this.siblings.equals(var2.siblings);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder(this.contents.toString());
      boolean var2 = !this.style.isEmpty();
      boolean var3 = !this.siblings.isEmpty();
      if (var2 || var3) {
         var1.append('[');
         if (var2) {
            var1.append("style=");
            var1.append(this.style);
         }

         if (var2 && var3) {
            var1.append(", ");
         }

         if (var3) {
            var1.append("siblings=");
            var1.append(this.siblings);
         }

         var1.append(']');
      }

      return var1.toString();
   }

   public MutableComponent append(String var1) {
      return var1.isEmpty() ? this : this.append(Component.literal(var1));
   }

   public MutableComponent append(Component var1) {
      this.siblings.add(var1);
      return this;
   }

   @Override
   public int hashCode() {
      int var1 = 1;
      var1 = 31 * var1 + this.contents.hashCode();
      var1 = 31 * var1 + this.style.hashCode();
      return 31 * var1 + this.siblings.hashCode();
   }

   public static MutableComponent create(ComponentContents var0) {
      return new MutableComponent(var0, Lists.newArrayList(), Style.EMPTY);
   }

   public ComponentContents getContents() {
      return this.contents;
   }

   public MutableComponent withStyle(Style var1) {
      this.setStyle(var1.applyTo(this.getStyle()));
      return this;
   }

   public MutableComponent withStyle(ChatFormatting... var1) {
      this.setStyle(this.getStyle().applyFormats(var1));
      return this;
   }

   public MutableComponent withStyle(ChatFormatting var1) {
      this.setStyle(this.getStyle().applyFormat(var1));
      return this;
   }

   public MutableComponent withStyle(UnaryOperator<Style> var1) {
      this.setStyle(var1.apply(this.getStyle()));
      return this;
   }

   public Style getStyle() {
      return this.style;
   }

   public List<Component> getSiblings() {
      return this.siblings;
   }

   public FormattedCharSequence getVisualOrderText() {
      b var2 = new b(true);
      Component var3 = this;
      FormattedText var4 = Li.a(var3);
      if (var4 != var3) {
         var2.d(Language.getInstance().getVisualOrder(var4));
      }

      if (var2.a()) {
         return (FormattedCharSequence)var2.b();
      }

      Language var1 = Language.getInstance();
      if (this.decomposedWith != var1) {
         this.visualOrderText = var1.getVisualOrder(this);
         this.decomposedWith = var1;
      }

      return this.visualOrderText;
   }

   public MutableComponent withoutShadow() {
      this.setStyle(this.getStyle().withoutShadow());
      return this;
   }

   public MutableComponent withColor(int var1) {
      this.setStyle(this.getStyle().withColor(var1));
      return this;
   }

   public MutableComponent withColor(TextColor var1) {
      this.setStyle(this.getStyle().withColor(var1));
      return this;
   }

   public MutableComponent setStyle(Style var1) {
      this.style = var1;
      return this;
   }
}
