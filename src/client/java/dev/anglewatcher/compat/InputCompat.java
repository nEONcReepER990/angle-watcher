package dev.anglewatcher.compat;

import com.mojang.blaze3d.platform.InputConstants;

/**
 * Keyboard-code compatibility between Minecraft 26.2 and 26.3.
 *
 * <p>26.2 feeds GLFW key codes in through {@code InputConstants.Type.KEYSYM}; 26.3
 * replaced GLFW with SDL, renamed that input type to {@code KEYBOARD} and uses
 * completely different numeric codes (Z is 90 on 26.2 but 29 on 26.3). Baking either
 * set of constants into the jar would break the other version, so the input type and
 * every key code are resolved from the running game by name instead.</p>
 */
public final class InputCompat {
	/**
	 * The running game's keyboard input type: {@code KEYSYM} on 26.2,
	 * {@code KEYBOARD} on 26.3. Taken from {@link InputConstants#UNKNOWN}, which every
	 * version builds with its own keyboard type, so no name lookup or reflection is
	 * involved.
	 */
	public static final InputConstants.Type KEYBOARD = InputConstants.UNKNOWN.getType();

	private InputCompat() {
	}

	/**
	 * Numeric code of a named key ({@code "key.keyboard.z"}, …) in the running game's
	 * key scale, comparable with {@code KeyEvent#key()} and usable as a keybind value.
	 */
	public static int key(String name) {
		return InputConstants.getKey(name).getValue();
	}
}
