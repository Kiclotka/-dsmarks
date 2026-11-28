package com.dsmarks;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.List;

@Mod(DSMarks.MODID)
public class DSMarks {
    public static final String MODID = "dsmarks";

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    public static final List<RegistryObject<Item>> MARK_ITEMS = new ArrayList<>();

    static {
        for (int i = 0; i < Marks.COUNT; i++) {
            final int idx = i;
            MARK_ITEMS.add(ITEMS.register("mark_" + (i + 1), () -> new MarkItem(idx)));
        }
    }

    public DSMarks() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ITEMS.register(bus);
        bus.addListener(this::addCreative);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            MARK_ITEMS.forEach(item -> event.accept(item.get()));
        }
    }
}
