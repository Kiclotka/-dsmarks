package com.dsmarks.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public final class Keys {
    public static final String CATEGORY = "key.categories.dsmarks";

    public static final KeyMapping TOGGLE = new KeyMapping(
            "key.dsmarks.toggle", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_V, CATEGORY);
    public static final KeyMapping NEXT = new KeyMapping(
            "key.dsmarks.next", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_B, CATEGORY);

    private Keys() {}
}
