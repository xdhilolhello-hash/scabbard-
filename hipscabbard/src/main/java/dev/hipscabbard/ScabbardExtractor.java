package dev.hipscabbard;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.ItemTags;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Runs while the render state is being filled (before rendering). Picks which
 * sword to show and prepares its ItemRenderState.
 *
 * Local player: first non-selected sword in the hotbar.
 * Other players: the client never receives their hotbars, so we remember the
 * last sword we saw them hold and show it on the hip while they hold something else.
 */
public final class ScabbardExtractor {
    private static final Map<UUID, ItemStack> LAST_SWORD = new HashMap<>();
    private static Object lastWorld = null;

    private ScabbardExtractor() {
    }

    private static boolean isSword(ItemStack stack) {
        return !stack.isEmpty() && stack.isIn(ItemTags.SWORDS);
    }

    public static void extract(LivingEntity entity, ScabbardHolder holder) {
        holder.hipscabbard$setActive(false);

        ScabbardConfig config = ScabbardConfig.get();
        if (!config.enabled) {
            return;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        if (!(entity instanceof PlayerEntity player) || entity.isInvisible()) {
            return;
        }

        // Forget remembered swords when the world changes.
        if (client.world != lastWorld) {
            lastWorld = client.world;
            LAST_SWORD.clear();
        }

        ItemStack sword = ItemStack.EMPTY;

        if (entity == client.player) {
            PlayerInventory inventory = player.getInventory();
            int selected = inventory.getSelectedSlot();
            for (int slot = 0; slot < 9; slot++) {
                if (slot == selected) {
                    continue;
                }
                ItemStack candidate = inventory.getStack(slot);
                if (isSword(candidate)) {
                    sword = candidate;
                    break;
                }
            }
        } else {
            UUID id = player.getUuid();
            ItemStack main = player.getMainHandStack();
            ItemStack off = player.getOffHandStack();
            if (isSword(main)) {
                if (LAST_SWORD.size() > 256) {
                    LAST_SWORD.clear();
                }
                LAST_SWORD.put(id, main.copy());
            } else if (isSword(off)) {
                LAST_SWORD.put(id, off.copy());
            } else {
                ItemStack remembered = LAST_SWORD.get(id);
                if (remembered != null) {
                    sword = remembered;
                }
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
