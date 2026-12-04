package dev.hipscabbard;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.ItemTags;

/**
 * Runs while the render state is being filled (before rendering). Picks which
 * sword to show and prepares its ItemRenderState.
 *
 * Only the local player is supported: the client does not receive other
 * players' hotbars, so there is nothing to show for them.
 */
public final class ScabbardExtractor {
    private ScabbardExtractor() {
    }

    public static void extract(LivingEntity entity, ScabbardHolder holder) {
        holder.hipscabbard$setActive(false);

        ScabbardConfig config = ScabbardConfig.get();
        if (!config.enabled) {
            return;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        if (!(entity instanceof PlayerEntity player) || entity != client.player || entity.isInvisible()) {
            return;
        }

        // First sword in the hotbar that is not the currently selected slot
        // (the selected one is already in your hand).
        PlayerInventory inventory = player.getInventory();
        int selected = inventory.getSelectedSlot();
        ItemStack sword = ItemStack.EMPTY;
        for (int slot = 0; slot < 9; slot++) {
            if (slot == selected) {
                continue;
            }
            ItemStack candidate = inventory.getStack(slot);
            if (!candidate.isEmpty() && candidate.isIn(ItemTags.SWORDS)) {
                sword = candidate;
                break;
            }
        }
        if (sword.isEmpty()) {
            return;
        }

        client.getItemModelManager().updateForLivingEntity(
                holder.hipscabbard$getItemState(), sword, ItemDisplayContext.NONE, entity);
        holder.hipscabbard$setActive(true);
    }
}
