package com.mati.pesos.util;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.*;
import net.minecraft.util.ResourceLocation;

public class ItemUtils {

    public static Item getItemById(String id) {
        return Item.REGISTRY.getObject(new ResourceLocation(id));
    }

    public static boolean hasItems(EntityPlayer player, Item item, int amount) {
        int count = 0;
        for (ItemStack stack : player.inventory.mainInventory) {
            if (stack.getItem() == item) count += stack.getCount();
        }
        return count >= amount;
    }

    public static void removeItems(EntityPlayer player, Item item, int amount) {
        int remaining = amount;
        for (ItemStack stack : player.inventory.mainInventory) {
            if (stack.getItem() == item) {
                int take = Math.min(stack.getCount(), remaining);
                stack.shrink(take);
                remaining -= take;
                if (remaining <= 0) break;
            }
        }
    }

    public static void giveItem(EntityPlayer player, Item item, int amount) {
        ItemStack stack = new ItemStack(item, amount);
        if (!player.inventory.addItemStackToInventory(stack)) {
            player.dropItem(stack, false);
        }
    }
}