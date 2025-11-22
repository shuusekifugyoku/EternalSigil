package com.suddenlyscream.eternalsigil;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.AnvilUpdateEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = EternalSigilMod.MOD_ID)
public class AnvilEventHandler {
    
    @SubscribeEvent
    public static void onAnvilUpdate(AnvilUpdateEvent event) {
        ItemStack leftItem = event.getLeft();
        ItemStack rightItem = event.getRight();
        
        // check right item is Eternal Sigil
        if (!rightItem.is(EternalSigilMod.ETERNAL_SIGIL.get())) {
            return;
        }
        
        // check left item is damageable
        if (leftItem.isEmpty() || !leftItem.isDamageableItem()) {
            return;
        }
        
        // check if already has "Unbreakable" tag
        CompoundTag tag = leftItem.getTag();
        if (tag != null && tag.getBoolean("Unbreakable")) {
            return;
        }
        
        // create output item
        ItemStack output = leftItem.copy();
        CompoundTag outputTag = output.getOrCreateTag();
        outputTag.putBoolean("Unbreakable", true);
        
        // set output
        event.setOutput(output);
        event.setCost(30); // exp level cost:30
        event.setMaterialCost(1); // spend 1 Eternal Sigil
    }
}