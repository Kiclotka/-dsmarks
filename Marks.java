package com.dsmarks;

import net.minecraft.resources.ResourceLocation;

public final class Marks {
    public static final int COUNT = 3;

    private static final ResourceLocation[] TEXTURES = new ResourceLocation[COUNT];

    static {
        for (int i = 0; i < COUNT; i++) {
            TEXTURES[i] = new ResourceLocation(DSMarks.MODID, "textures/entity/mark_" + (i + 1) + ".png");
        }
    }

    public static ResourceLocation texture(int index) {
        return TEXTURES[Math.floorMod(index, COUNT)];
    }

    private Marks() {}
}
