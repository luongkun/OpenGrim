package net.minecraft.client.gui;

import a.Li;
import com.ibm.icu.text.ArabicShaping;
import com.ibm.icu.text.ArabicShapingException;
import com.ibm.icu.text.Bidi;
import java.util.List;
import net.minecraft.client.StringSplitter;
import net.minecraft.client.gui.Font.PreparedText;
import net.minecraft.client.gui.Font.PreparedTextBuilder;
import net.minecraft.client.gui.Font.Provider;
import net.minecraft.client.gui.font.glyphs.BakedGlyph;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.FontDescription;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringDecomposer;

public class Font {
   private static final float EFFECT_DEPTH = 0.01F;
   private static final float OVER_EFFECT_DEPTH = 0.01F;
   private static final float UNDER_EFFECT_DEPTH = -0.01F;
   public static final float SHADOW_DEPTH = 0.03F;
   public final int lineHeight = 9;
   private final RandomSource random = RandomSource.create();
   private final Provider provider;
   private final StringSplitter splitter;

   public Font(Provider var1) {
      this.provider = var1;
      this.splitter = new StringSplitter((var1x, var2) -> this.getGlyphSource(var2.getFont()).getGlyph(var1x).info().getAdvance(var2.isBold()));
   }

   public List<FormattedCharSequence> split(FormattedText var1, int var2) {
      return Language.getInstance().getVisualOrder(this.splitter.splitLines(var1, var2, Style.EMPTY));
   }

   public int width(String var1) {
      return Mth.ceil(this.splitter.stringWidth(var1));
   }

   public int width(FormattedText var1) {
      FormattedText var2 = var1;
      var1 = Li.a(var2);
      return Mth.ceil(this.splitter.stringWidth(var1));
   }

   public int width(FormattedCharSequence var1) {
      return Mth.ceil(this.splitter.stringWidth(var1));
   }

   private GlyphSource getGlyphSource(FontDescription var1) {
      return this.provider.glyphs(var1);
   }

   public boolean isBidirectional() {
      return Language.getInstance().isDefaultRightToLeft();
   }

   public String bidirectionalShaping(String var1) {
      try {
         Bidi var2 = new Bidi(new ArabicShaping(8).shape(var1), 127);
         var2.setReorderingMode(0);
         return var2.writeReordered(2);
      } catch (ArabicShapingException var3) {
         return var1;
      }
   }

   public PreparedText prepareText(FormattedCharSequence var1, float var2, float var3, int var4, boolean var5, boolean var6, int var7) {
      PreparedTextBuilder var8 = new PreparedTextBuilder(this, var2, var3, var4, var7, var5, var6);
      var1.accept(var8);
      return var8;
   }

   public PreparedText prepareText(String var1, float var2, float var3, int var4, boolean var5, int var6) {
      if (this.isBidirectional()) {
         var1 = this.bidirectionalShaping(var1);
      }

      PreparedTextBuilder var7 = new PreparedTextBuilder(this, var2, var3, var4, var6, var5, false);
      StringDecomposer.iterateFormatted(var1, Style.EMPTY, var7);
      return var7;
   }

   public PreparedText prepare8xTextOutline(FormattedCharSequence var1, float var2, float var3, int var4) {
      PreparedTextBuilder var5 = new PreparedTextBuilder(this, 0.0F, 0.0F, var4, false, false);

      for (int var6 = -1; var6 <= 1; var6++) {
         for (int var7 = -1; var7 <= 1; var7++) {
            if (var6 != 0 || var7 != 0) {
               float[] var8 = new float[]{var2};
               int var9 = var6;
               int var10 = var7;
               var1.accept((var7x, var8x, var9x) -> {
                  boolean var10x = var8x.isBold();
                  BakedGlyph var11 = this.getGlyph(var9x, var8x);
                  var5.x = var8[0] + var9 * var11.info().getShadowOffset();
                  var5.y = var3 + var10 * var11.info().getShadowOffset();
                  var8[0] += var11.info().getAdvance(var10x);
                  return var5.accept(var7x, var8x.withColor(var4), var11);
               });
            }
         }
      }

      var5.discardEffects();
      return var5;
   }

   public StringSplitter getSplitter() {
      return this.splitter;
   }

   public List<FormattedText> splitIgnoringLanguage(FormattedText var1, int var2) {
      return this.splitter.splitLines(var1, var2, Style.EMPTY);
   }

   public int wordWrapHeight(FormattedText var1, int var2) {
      return 9 * this.splitter.splitLines(var1, var2, Style.EMPTY).size();
   }

   public FormattedText substrByWidth(FormattedText var1, int var2) {
      return this.splitter.headByWidth(var1, var2, Style.EMPTY);
   }

   public String plainSubstrByWidth(String var1, int var2, boolean var3) {
      return var3 ? this.splitter.plainTailByWidth(var1, var2, Style.EMPTY) : this.splitter.plainHeadByWidth(var1, var2, Style.EMPTY);
   }

   public String plainSubstrByWidth(String var1, int var2) {
      return this.splitter.plainHeadByWidth(var1, var2, Style.EMPTY);
   }

   private BakedGlyph getGlyph(int var1, Style var2) {
      GlyphSource var3 = this.getGlyphSource(var2.getFont());
      BakedGlyph var4 = var3.getGlyph(var1);
      if (var2.isObfuscated() && var1 != 32) {
         int var5 = Mth.ceil(var4.info().getAdvance(false));
         var4 = var3.getRandomGlyph(this.random, var5);
      }

      return var4;
   }
}
