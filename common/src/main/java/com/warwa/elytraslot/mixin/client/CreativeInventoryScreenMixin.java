package com.warwa.elytraslot.mixin.client;

import com.warwa.elytraslot.host.ElytraArmorSlot;
import com.warwa.elytraslot.host.PanelSlots;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.CreativeModeTab;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Position the creative elytra widget and draw its recessed frame. */
@Mixin(CreativeModeInventoryScreen.class)
public abstract class CreativeInventoryScreenMixin
    extends AbstractContainerScreen<CreativeModeInventoryScreen.ItemPickerMenu> {

    @Unique
    private static final Identifier ELYTRASLOT$TAB_INVENTORY_TEXTURE =
        Identifier.fromNamespaceAndPath("minecraft", "textures/gui/container/creative_inventory/tab_inventory.png");

    @Shadow
    private static CreativeModeTab selectedTab;

    private CreativeInventoryScreenMixin(CreativeModeInventoryScreen.ItemPickerMenu menu,
                                         Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    // showTab also runs when the inventory is reopened or refreshed.
    @ModifyArgs(method = "showTab", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/gui/screens/inventory/CreativeModeInventoryScreen$SlotWrapper;<init>(Lnet/minecraft/world/inventory/Slot;III)V"))
    private void elytraslot$positionWrapper(Args args) {
        if (args.get(0) instanceof ElytraArmorSlot) {
            args.set(2, 127);
            args.set(3, 20);
        }
    }

    @Inject(method = "extractBackground", at = @At("TAIL"))
    private void elytraslot$drawSlotFrame(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        if (selectedTab == null || selectedTab.getType() != CreativeModeTab.Type.INVENTORY) {
            return;
        }
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        ElytraArmorSlot elytraSlot = PanelSlots.find(player.inventoryMenu);
        if (elytraSlot == null || !elytraSlot.isActive()) {
            return;
        }
        graphics.blit(GuiPipeline.TEXTURED, ELYTRASLOT$TAB_INVENTORY_TEXTURE,
            this.leftPos + 126, this.topPos + 19, 34.0F, 19.0F, 18, 18, 256, 256);
    }
}
