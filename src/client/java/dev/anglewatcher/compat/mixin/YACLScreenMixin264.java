package dev.anglewatcher.compat.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.isxander.yacl3.api.YetAnotherConfigLib;
import dev.isxander.yacl3.gui.YACLScreen;
import dev.isxander.yacl3.gui.tab.TabExt;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.tabs.Tab;
import net.minecraft.client.gui.components.tabs.TabManager;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

/**
 * Minecraft 26.4 variant of {@link YACLScreenMixin}.
 *
 * <p>26.4 replaced {@code Screen#extractBackground(GuiGraphicsExtractor, int, int,
 * float)} with {@code extractBackground(GuiGraphicsExtractor)}, and YACL's 26.4 build
 * follows. Same Custom Block Highlight workaround as the 26.3 mixin: on a foreign
 * YACL screen (and only with CBH installed) reproduce YACL's unmodified background
 * &mdash; vanilla screen background, then the active tab's background &mdash; and skip
 * the rest of the wrap chain. {@link AngleWatcherMixinPlugin} applies this mixin only
 * on 26.4+.</p>
 */
@Mixin(value = YACLScreen.class, priority = 2000)
public abstract class YACLScreenMixin264 extends Screen {
	@Shadow(aliases = "config")
	public YetAnotherConfigLib config;

	@Shadow(aliases = "tabManager")
	public TabManager tabManager;

	private YACLScreenMixin264(Component title) {
		super(title);
	}

	@WrapMethod(method = "extractBackground")
	private void anglewatcher$ownBackground(GuiGraphicsExtractor graphics, Operation<Void> original) {
		if (!FabricLoader.getInstance().isModLoaded("custom-block-highlight")
			|| this.config.title().equals(Component.translatable("cbh.config.title"))) {
			// No CBH, or CBH's own screen: run the chain unchanged.
			original.call(graphics);
			return;
		}

		// Foreign YACL screen with CBH installed: reproduce YACL's unmodified
		// background (vanilla screen background, then the active tab's background)
		// and skip the rest of the wrap chain entirely.
		super.extractBackground(graphics);
		Tab currentTab = this.tabManager.getCurrentTab();
		if (currentTab instanceof TabExt tabExt) {
			tabExt.renderBackground(graphics);
		}
	}
}
