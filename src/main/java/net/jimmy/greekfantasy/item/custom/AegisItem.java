package net.jimmy.greekfantasy.item.custom;

import net.minecraft.block.DispenserBlock;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.UseAction;


public class AegisItem extends Item {
    public AegisItem(Settings settings) {
        super(settings);
        DispenserBlock.registerBehavior(this, ArmorItem.DISPENSER_BEHAVIOR);
    }

    public EquipmentSlot getSlotType() {
        return EquipmentSlot.OFFHAND;
    }

    public UseAction getUseAction(ItemStack stack) {
        return UseAction.BLOCK;
    }
}