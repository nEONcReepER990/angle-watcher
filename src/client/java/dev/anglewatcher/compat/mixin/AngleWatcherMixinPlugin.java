package dev.anglewatcher.compat.mixin;

import net.fabricmc.loader.api.FabricLoader;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Set;

/**
 * Picks the YACL screen mixin that matches the running game's screen API.
 *
 * <p>Minecraft 26.3 calls {@code Screen#extractBackground(GuiGraphicsExtractor, int,
 * int, float)} and 26.4 replaced it with
 * {@code Screen#extractBackground(GuiGraphicsExtractor)}. Each mixin's handler
 * signature must match the running version's method, so only the matching one is
 * applied.</p>
 */
public final class AngleWatcherMixinPlugin implements IMixinConfigPlugin {
	private static final String LEGACY_YACL_MIXIN = "dev.anglewatcher.compat.mixin.YACLScreenMixin";
	private static final String MODERN_YACL_MIXIN = "dev.anglewatcher.compat.mixin.YACLScreenMixin264";

	@Override
	public void onLoad(String mixinPackage) {
	}

	@Override
	public String getRefMapperConfig() {
		return null;
	}

	@Override
	public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
		if (LEGACY_YACL_MIXIN.equals(mixinClassName)) {
			return isLegacyScreenApi();
		}
		if (MODERN_YACL_MIXIN.equals(mixinClassName)) {
			return !isLegacyScreenApi();
		}
		return true;
	}

	@Override
	public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
	}

	@Override
	public List<String> getMixins() {
		return null;
	}

	@Override
	public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
	}

	@Override
	public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
	}

	/** @return true on 26.3 (4-argument screen render methods), false on 26.4+ (extractor-only methods). */
	private static boolean isLegacyScreenApi() {
		String version = FabricLoader.getInstance().getModContainer("minecraft")
				.map(container -> container.getMetadata().getVersion().getFriendlyString())
				.orElse("");
		return version.startsWith("26.3") || version.startsWith("26.2");
	}
}
