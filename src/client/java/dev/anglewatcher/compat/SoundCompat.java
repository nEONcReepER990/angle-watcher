package dev.anglewatcher.compat;

import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;

/**
 * Version-neutral UI sound instances for Minecraft 26.3 and 26.4.
 *
 * <p>26.3 builds UI sounds with {@code SimpleSoundInstance.forUI(SoundEvent, pitch)},
 * while 26.4 removed the {@code SoundEvent} overloads and takes a {@code Holder} and
 * an explicit volume. The public constructor both versions share produces the exact
 * same instance as {@code forUI}: UI sound source, volume 0.25, attenuation off.</p>
 */
public final class SoundCompat {
	private SoundCompat() {
	}

	/** The 26.3/26.4 equivalent of {@code SimpleSoundInstance.forUI(sound, 1.0f)}. */
	public static SimpleSoundInstance uiSound(SoundEvent sound) {
		return new SimpleSoundInstance(
				sound.location(),
				SoundSource.UI,
				0.25f,
				1.0f,
				SoundInstance.createUnseededRandom(),
				false,
				0,
				SoundInstance.Attenuation.NONE,
				0.0,
				0.0,
				0.0,
				true);
	}
}
