package com.dsmarks;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Equipable;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** Предмет, который надевается в слот нагрудника. Сам ничего не делает: метку рисует клиентский слой. */
public class MarkItem extends Item implements Equipable {
    private final int index;

    public MarkItem(int index) {
        super(new Item.Properties().stacksTo(1));
        this.index = index;
    }

    public int getIndex() {
        return index;
    }

    @Override
    public EquipmentSlot getEquipmentSlot() {
        return EquipmentSlot.CHEST;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        return this.swapWithEquipmentSlot(this, level, player, hand);
    }
}
