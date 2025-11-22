package com.suddenlyscream.eternalsigil;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = EternalSigilMod.MOD_ID, value = Dist.CLIENT)
public class ClientEventHandler {
    
    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        if (event.getItemStack().is(EternalSigilMod.ETERNAL_SIGIL.get())) {
            event.getToolTip().add(Component.translatable("tooltip.eternalsigil.eternal_sigil.use")
                .withStyle(ChatFormatting.GRAY));
            event.getToolTip().add(Component.translatable("tooltip.eternalsigil.eternal_sigil.effect")
                .withStyle(ChatFormatting.BLUE));
        }
    }
}